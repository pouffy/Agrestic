/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.block.entity;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.AgresticClient;
import io.github.pouffy.agrestic.client.ui.AdvancedCondenserMenu;
import io.github.pouffy.agrestic.client.ui.CondenserMenu;
import io.github.pouffy.agrestic.common.block.AdvancedCondenserBlock;
import io.github.pouffy.agrestic.common.block.AdvancedRetortBlock;
import io.github.pouffy.agrestic.common.block.CondenserBlock;
import io.github.pouffy.agrestic.common.block.RetortBlock;
import io.github.pouffy.agrestic.common.recipe.AdvancedCondensingRecipe;
import io.github.pouffy.agrestic.common.recipe.AdvancedCondensingRecipeInput;
import io.github.pouffy.agrestic.common.recipe.BasicCondensingRecipe;
import io.github.pouffy.agrestic.common.recipe.CondensingRecipeInput;
import io.github.pouffy.agrestic.core.block.AgresticBlockEntity;
import io.github.pouffy.agrestic.core.block.AgresticContainerBlockEntity;
import io.github.pouffy.agrestic.core.fluid.AgresticFluidTank;
import io.github.pouffy.agrestic.core.item.AgresticItemContainer;
import io.github.pouffy.agrestic.init.AgresticBlockEntities;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import io.github.pouffy.agrestic.init.AgresticRecipeTypes;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import lombok.Getter;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeCraftingHolder;
import net.minecraft.world.inventory.StackedContentsCompatible;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.items.wrapper.CombinedInvWrapper;
import org.apache.commons.lang3.tuple.Triple;
import oshi.util.tuples.Triplet;
import slimeknights.mantle.fluid.FluidTransferHelper;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class AdvancedCondenserBlockEntity extends AgresticBlockEntity implements RecipeCraftingHolder, StackedContentsCompatible, Container, MenuProvider, Nameable {

    @Getter
    protected final AgresticFluidTank tank;

    @Getter
    protected final AgresticItemContainer bottomInv;
    @Getter
    protected final AgresticItemContainer backInv;
    @Getter
    protected final AgresticItemContainer topInv;
    @Getter
    protected final AgresticItemContainer sideInv;

    protected boolean updateCapability;
    protected IFluidHandler fluidCapability;
    protected IItemHandlerModifiable bottomCap;
    protected IItemHandlerModifiable backCap;
    protected IItemHandlerModifiable topCap;
    protected IItemHandlerModifiable sideCap;
    protected CombinedInvWrapper combinedCap;

    private Component customName;
    protected final ContainerData data;

    protected BlockPos controller;

    @Getter
    protected int progress;
    @Getter
    protected int progressTotal;
    @Getter
    int litTime;
    @Getter
    int litDuration;

    private final Object2IntOpenHashMap<ResourceLocation> recipesUsed;
    private final RecipeManager.CachedCheck<AdvancedCondensingRecipeInput, AdvancedCondensingRecipe> quickCheck;
    @Getter
    private Triple<Boolean, Boolean, Boolean> retorts;

    public AdvancedCondenserBlockEntity(BlockPos pos, BlockState blockState) {
        super(AgresticBlockEntities.ADVANCED_CONDENSER.get(), pos, blockState);
        this.tank = new AgresticFluidTank(8000, this::onTankChanged);
        this.bottomInv = new AgresticItemContainer(1, this::onItemsChanged).forbidInsertion();
        this.backInv = new AgresticItemContainer(2, this::onBackItemsChanged);
        this.topInv = new AgresticItemContainer(1, this::onTopItemsChanged);
        this.sideInv = new AgresticItemContainer(3, this::onSideItemsChanged);
        updateCapability = false;
        refreshCapability();
        this.recipesUsed = new Object2IntOpenHashMap<>();
        this.quickCheck = RecipeManager.createCheck(AgresticRecipeTypes.ADVANCED_CONDENSING.get());
        this.retorts = Triple.of(false, false, false);
        this.data = createContainerData();
    }

    public ContainerData createContainerData() {
        return new ContainerData() {

            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> AdvancedCondenserBlockEntity.this.progress;
                    case 1 -> AdvancedCondenserBlockEntity.this.progressTotal;
                    case 2 -> {
                        if (AdvancedCondenserBlockEntity.this.litDuration > 32767) {
                            yield Mth.floor((float) AdvancedCondenserBlockEntity.this.litTime / AdvancedCondenserBlockEntity.this.litDuration * 32767.0F);
                        }
                        yield AdvancedCondenserBlockEntity.this.litTime;
                    }
                    case 3 -> Math.min(AdvancedCondenserBlockEntity.this.litDuration, 32767);
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> AdvancedCondenserBlockEntity.this.progress = value;
                    case 1 -> AdvancedCondenserBlockEntity.this.progressTotal = value;
                    case 2 -> AdvancedCondenserBlockEntity.this.litTime = value;
                    case 3 -> AdvancedCondenserBlockEntity.this.litDuration = value;
                }
            }

            @Override
            public int getCount() {
                return 4;
            }
        };
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, AgresticBlockEntities.ADVANCED_CONDENSER.get(), (be, context) -> be.getNewFluidCapability());
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AgresticBlockEntities.ADVANCED_CONDENSER.get(), AdvancedCondenserBlockEntity::getNewItemCapability);
    }

    private void refreshCapability() {
        fluidCapability = getNewFluidCapability();
        bottomCap = bottomInv;
        backCap = backInv;
        topCap = topInv;
        sideCap = sideInv;
        combinedCap = new CombinedInvWrapper(bottomCap, backCap, topCap, sideCap);
        invalidateCapabilities();
    }

    private static IItemHandlerModifiable getNewItemCapability(AdvancedCondenserBlockEntity be, @Nullable Direction direction) {
        BlockState originalState = be.getBlockState();
        if (be.isController()) {
            if (direction == null) {
                return be.combinedCap;
            } else if (direction == Direction.DOWN) {
                return be.bottomCap;
            } else if (direction == Direction.UP) {
                return be.topCap;
            } else if (direction == originalState.getValue(AdvancedCondenserBlock.FACING).getOpposite()) {
                return be.backCap;
            } else if (direction == originalState.getValue(AdvancedCondenserBlock.FACING).getOpposite()) {
                return be.sideCap;
            }
            return be.combinedCap;
        } else if(be.getControllerBE() != null) {
            return getNewItemCapability(be.getControllerBE(), direction);
        }
        return be.combinedCap;
    }

    private IFluidHandler getNewFluidCapability() {
        return isController() ? tank : getControllerBE() != null ? getControllerBE().getNewFluidCapability() : fluidCapability;
    }

    protected void onTankChanged(FluidStack newFluids) {
        if (!isController()) return;
        if (tank != null) {
            tank.setCapacity(8000);
            if (tank.getSpace() < 0) tank.drain(-tank.getSpace(), IFluidHandler.FluidAction.EXECUTE);
            FluidStack fluidStack = this.tank.getFluid();
            boolean flag = !newFluids.isEmpty() && FluidStack.isSameFluidSameComponents(fluidStack, newFluids);
            if (!flag) {
                this.progressTotal = getTotalCookTime(this.level);
                this.progress = 0;
            }
        }
        markUpdated();
    }

    public void onBackItemsChanged(int slot, ItemStack stack) {
        if (!isController()) return;
        ItemStack itemstack = backInv.getStackInSlot(slot);
        boolean flag = !stack.isEmpty() && ItemStack.isSameItemSameComponents(itemstack, stack);
        if (slot == 1 && !flag) {
            this.progressTotal = getTotalCookTime(this.level);
            this.progress = 0;
        }
        this.markUpdated();
    }

    public void onSideItemsChanged(int slot, ItemStack stack) {
        if (!isController()) return;
        ItemStack itemstack = sideInv.getStackInSlot(slot);
        boolean flag = !stack.isEmpty() && ItemStack.isSameItemSameComponents(itemstack, stack);
        if (!flag) {
            this.progressTotal = getTotalCookTime(this.level);
            this.progress = 0;
        }
        this.markUpdated();
    }

    public void onTopItemsChanged(int slot, ItemStack stack) {
        if (!isController()) return;
        ItemStack itemstack = topInv.getStackInSlot(slot);
        boolean flag = !stack.isEmpty() && ItemStack.isSameItemSameComponents(itemstack, stack);
        if (!flag) {
            this.progressTotal = getTotalCookTime(this.level);
            this.progress = 0;
        }
        this.markUpdated();
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        controller = null;
        if (NbtUtils.readBlockPos(tag, "Controller").isPresent())
            controller = NbtUtils.readBlockPos(tag, "Controller").get();

        if (isController()) {
            this.tank.readFromNBT(registries, tag.getCompound("Tank"));
            this.bottomInv.deserializeNBT(registries, tag.getCompound("Results"));
            this.topInv.deserializeNBT(registries, tag.getCompound("Modifier"));
            this.backInv.deserializeNBT(registries, tag.getCompound("Fuel"));
            this.sideInv.deserializeNBT(registries, tag.getCompound("Ingredients"));
            this.progress = tag.getInt("Progress");
            this.progressTotal = tag.getInt("ProgressTotal");
            this.litTime = tag.getInt("LitTime");
            this.litDuration = tag.getInt("LitDuration");
            CompoundTag usedRecipes = tag.getCompound("RecipesUsed");
            for(String s : usedRecipes.getAllKeys()) {
                this.recipesUsed.put(ResourceLocation.parse(s), usedRecipes.getInt(s));
            }
            CompoundTag retortsTag = tag.getCompound("Retorts");
            this.retorts = Triple.of(retortsTag.getBoolean("Left"), retortsTag.getBoolean("Middle"), retortsTag.getBoolean("Right"));
            if (customName != null) {
                tag.putString("CustomName", Component.Serializer.toJson(customName, registries));
            }
        }
        updateCapability = true;
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (isController()) {
            tag.put("Tank", this.tank.writeToNBT(registries, new CompoundTag()));
            tag.put("Results", this.bottomInv.serializeNBT(registries));
            tag.put("Modifier", this.topInv.serializeNBT(registries));
            tag.put("Fuel", this.backInv.serializeNBT(registries));
            tag.put("Ingredients", this.sideInv.serializeNBT(registries));
            tag.putInt("Progress", this.progress);
            tag.putInt("ProgressTotal", this.progressTotal);
            tag.putInt("LitTime", this.litTime);
            tag.putInt("LitDuration", this.litDuration);
            CompoundTag usedRecipes = new CompoundTag();
            this.recipesUsed.forEach((key, amount) -> usedRecipes.putInt(key.toString(), amount));
            tag.put("RecipesUsed", usedRecipes);
            CompoundTag retortsTag = new CompoundTag();
            retortsTag.putBoolean("Left", this.retorts.getLeft());
            retortsTag.putBoolean("Middle", this.retorts.getMiddle());
            retortsTag.putBoolean("Right", this.retorts.getRight());
            tag.put("Retorts", retortsTag);
            if (tag.contains("CustomName", 8)) {
                customName = Component.Serializer.fromJson(tag.getString("CustomName"), registries);
            }
        } else {
            tag.put("Controller", NbtUtils.writeBlockPos(controller));
        }
    }

    public List<ItemStack> getInputStacks() {
        if (!isController()) return List.of();
        List<ItemStack> stacks = new ArrayList<>();
        stacks.add(sideInv.getStackInSlot(0));
        stacks.add(sideInv.getStackInSlot(1));
        stacks.add(sideInv.getStackInSlot(2));
        return stacks;
    }

    public boolean hasInputStacks() {
        if (!isController()) return false;
        List<ItemStack> stacks = new ArrayList<>(getInputStacks());
        stacks.removeIf(ItemStack::isEmpty);
        return !stacks.isEmpty();
    }

    public ItemStack getContainerStack() {
        if (!isController()) return ItemStack.EMPTY;
        return backInv.getStackInSlot(1);
    }

    public ItemStack getModifierStack() {
        if (!isController()) return ItemStack.EMPTY;
        return topInv.getStackInSlot(0);
    }

    public List<ItemStack> getAllStacks() {
        List<ItemStack> stacks = new ArrayList<>();
        for (int i = 0; i < combinedCap.getSlots(); i++) {
            ItemStack contained = combinedCap.getStackInSlot(i);
            if (!contained.isEmpty()) {
                stacks.add(contained);
            }
        }
        return stacks;
    }

    private int getTotalCookTime(Level level) {
        AdvancedCondensingRecipeInput recipeInput = new AdvancedCondensingRecipeInput(getTank().getFluid(), getInputStacks(), getContainerStack(), getModifierStack());
        return quickCheck.getRecipeFor(recipeInput, level).map((holder) -> (holder.value()).getTime()).orElse(400);
    }

    @Override
    public int getContainerSize() {
        return combinedCap.getSlots();
    }

    @Override
    public boolean isEmpty() {
        return bottomInv.isEmpty() && backInv.isEmpty() && topInv.isEmpty() && sideInv.isEmpty();
    }

    @Override
    public ItemStack getItem(int index) {
        return combinedCap.getStackInSlot(index);
    }

    @Override
    public ItemStack removeItem(int index, int count) {
        ItemStack itemstack = combinedCap.extractItem(index, count, false);
        if (!itemstack.isEmpty()) {
            this.markUpdated();
        }

        return itemstack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int index) {
        return combinedCap.extractItem(index, combinedCap.getStackInSlot(index).getMaxStackSize(), false);
    }

    public void setItem(int index, ItemStack stack) {
        if (!isController()) return;
        ItemStack itemstack = this.combinedCap.getStackInSlot(index);
        boolean flag = !stack.isEmpty() && ItemStack.isSameItemSameComponents(itemstack, stack);
        this.combinedCap.setStackInSlot(index, stack);
        stack.limitSize(this.getMaxStackSize(stack));
        if ((index == 0 || index == 1) && !flag) {
            this.progressTotal = getTotalCookTime(this.level);
            this.progress = 0;
            markUpdated();
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    public InteractionResult interactEmpty(Player player) {
        if (level == null) return InteractionResult.PASS;
        if (!level.isClientSide) {
            if (hasRetorts()) {
                player.openMenu(this, worldPosition);
                return InteractionResult.SUCCESS;
            } else {
                player.displayClientMessage(Component.translatable("ui.agrestic.missing_retorts").withStyle(ChatFormatting.DARK_RED), true);
                return InteractionResult.PASS;
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    public ItemInteractionResult interact(Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level == null) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (!hasRetorts()) {
            player.displayClientMessage(Component.translatable("ui.agrestic.missing_retorts").withStyle(ChatFormatting.DARK_RED), true);
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!FluidTransferHelper.interactWithTank(level, worldPosition, player, hand, hitResult)) {
            player.openMenu(this, worldPosition);
        }
        return ItemInteractionResult.SUCCESS;
    }

    public boolean hasRetorts() {
        if (level == null) return false;
        evaluate();
        return retorts.getLeft() && retorts.getMiddle() && retorts.getRight();
    }

    private void evaluate() {
        if (level == null) return;
        boolean left = false;
        boolean middle = false;
        boolean right = false;
        Direction facing = getBlockState().getValue(CondenserBlock.FACING);
        Direction leftDir = facing.getClockWise();
        Direction middleDir = facing.getOpposite();
        Direction rightDir = facing.getCounterClockWise();
        if (level.getBlockState(worldPosition.relative(leftDir)).getBlock() == AgresticBlocks.ADVANCED_RETORT.block() && level.getBlockState(worldPosition.relative(leftDir)).getValue(AdvancedRetortBlock.FACING) == leftDir) {
            left = true;
        }
        if (level.getBlockState(worldPosition.relative(middleDir)).getBlock() == AgresticBlocks.ADVANCED_RETORT.block() && level.getBlockState(worldPosition.relative(middleDir)).getValue(AdvancedRetortBlock.FACING) == middleDir) {
            middle = true;
        }
        if (level.getBlockState(worldPosition.relative(rightDir)).getBlock() == AgresticBlocks.ADVANCED_RETORT.block() && level.getBlockState(worldPosition.relative(rightDir)).getValue(AdvancedRetortBlock.FACING) == rightDir) {
            right = true;
        }
        retorts = Triple.of(left, middle, right);
        markUpdated();
    }

    private boolean isLit() {
        return this.litTime > 0;
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        //Global shit
        if (updateCapability) {
            updateCapability = false;
            refreshCapability();
        }

        //Everything under here is only done by the controller
        if (!isController()) return;
        if (!hasRetorts()) return;

        boolean update = false;

        if (isLit()) {
            --litTime;
        }

        ItemStack fuel = backInv.getStackInSlot(0);
        boolean hasFuel = !fuel.isEmpty();

        if (isLit() || hasFuel && hasInputStacks()) {
            RecipeHolder<AdvancedCondensingRecipe> recipeholder;
            if (hasInputStacks()) {
                recipeholder = quickCheck.getRecipeFor(new AdvancedCondensingRecipeInput(getTank().getFluid(), getInputStacks(), getContainerStack(), getModifierStack()), level).orElse(null);
            } else {
                recipeholder = null;
            }

            if (!isLit() && canBurn(level.registryAccess(), recipeholder)) {
                litTime = getBurnDuration(fuel);
                litDuration = litTime;
                if (isLit()) {
                    if (fuel.hasCraftingRemainingItem()) {
                        backInv.setStackInSlot(0, fuel.getCraftingRemainingItem());
                    } else if (!fuel.isEmpty()) {
                        if (!backInv.getStackInSlot(0).isEmpty()) {
                            backInv.getStackInSlot(0).shrink(1);
                            if (backInv.getStackInSlot(0).isEmpty()) {
                                backInv.setStackInSlot(0, backInv.getStackInSlot(0).getCraftingRemainingItem());
                            }
                        }
                    }
                }
            }

            if (isLit() && canBurn(level.registryAccess(), recipeholder)) {
                ++progress;
                if (progress == progressTotal) {
                    progress = 0;
                    progressTotal = getTotalCookTime(level);
                    if (condense(level.registryAccess(), recipeholder)) {
                        setRecipeUsed(recipeholder);
                    }
                }
                update = true;
            } else {
                progress = 0;
            }
        } else if (!isLit() && progress > 0) {
            progress = Mth.clamp(progress - 2, 0, progressTotal);
        }

        if (update) {
            markUpdated();
        }
    }

    @Override
    public void clientTick() {
        if (level == null) return;
        if (!isController()) return;
        if (progress <= 0 || !hasRetorts()) return;
        if (level.getBlockState(worldPosition).getBlock() == AgresticBlocks.ADVANCED_CONDENSER.block()) {
            Direction blockFacing = level.getBlockState(worldPosition).getValue(AdvancedCondenserBlock.FACING);
            double yVel = 0.125;
            switch (blockFacing) {
                case NORTH:
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() - 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 0.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 1.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 0.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 1.5D, 0, yVel, 0);
                    break;
                case SOUTH:
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() - 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 0.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 1.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 0.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() - 0.5D, 0, yVel, 0);
                    break;
                case WEST:
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() - 0.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 1.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 1.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 0.5D, 0, yVel, 0);
                    break;
                case EAST:
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() - 0.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() + 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 1.5D, 0, yVel, 0);
                    AgresticClient.spawnAlchemySmokeFX(this.progress, this.worldPosition.getX() - 0.5D, this.worldPosition.getY() + 1.0625D, this.worldPosition.getZ() + 0.5D, 0, yVel, 0);
                    break;
                default:
                    break;
            }
        }
    }

    private boolean canBurn(RegistryAccess registryAccess, @Nullable RecipeHolder<AdvancedCondensingRecipe> recipe) {
        if (hasInputStacks() && recipe != null) {
            ItemStack resultStack = recipe.value().assemble(new AdvancedCondensingRecipeInput(getTank().getFluid(), getInputStacks(), getContainerStack(), getModifierStack()), registryAccess);
            if (resultStack.isEmpty()) {
                return false;
            } else {
                return bottomInv.canForceInsert(0, resultStack);
            }
        } else {
            return false;
        }
    }

    private boolean condense(RegistryAccess registryAccess, @Nullable RecipeHolder<AdvancedCondensingRecipe> recipe) {
        if (recipe != null && canBurn(registryAccess, recipe)) {
            ItemStack resultStack = recipe.value().assemble(new AdvancedCondensingRecipeInput(getTank().getFluid(), getInputStacks(), getContainerStack(), getModifierStack()), registryAccess);
            ItemStack existingResult = bottomInv.getStackInSlot(0);
            if (existingResult.isEmpty()) {
                bottomInv.setStackInSlot(0, resultStack.copy());
            } else if (bottomInv.canForceInsert(0, resultStack)) {
                bottomInv.getStackInSlot(0).grow(resultStack.getCount());
            }

            sideInv.getStackInSlot(0).shrink(1);
            if (recipe.value().getIngredients().size() > 1) {
                sideInv.getStackInSlot(1).shrink(1);
            }
            if (recipe.value().getIngredients().size() > 2) {
                sideInv.getStackInSlot(2).shrink(1);
            }
            getTank().drain(recipe.value().getBase().amount(), IFluidHandler.FluidAction.EXECUTE);
            if (recipe.value().getContainer().isPresent()) {
                backInv.getStackInSlot(1).shrink(1);
            }
            if (recipe.value().getModifier().isPresent()) {
                topInv.getStackInSlot(0).shrink(1);
            }
            return true;
        } else {
            return false;
        }
    }

    protected int getBurnDuration(ItemStack fuel) {
        return fuel.isEmpty() ? 0 : fuel.getBurnTime(AgresticRecipeTypes.ADVANCED_CONDENSING.get());
    }

    public void awardUsedRecipes(ServerPlayer player) {
        if (!isController()) return;
        List<RecipeHolder<?>> list = this.getRecipesToAward(player.serverLevel());
        player.awardRecipes(list);

        for(RecipeHolder<?> recipeholder : list) {
            if (recipeholder != null) {
                player.triggerRecipeCrafted(recipeholder, this.bottomInv.getStacks());
            }
        }

        this.recipesUsed.clear();
    }

    public List<RecipeHolder<?>> getRecipesToAward(ServerLevel level) {
        List<RecipeHolder<?>> list = Lists.newArrayList();

        for (Object2IntMap.Entry<ResourceLocation> entry : this.recipesUsed.object2IntEntrySet()) {
            level.getRecipeManager().byKey(entry.getKey()).ifPresent(list::add);
        }

        return list;
    }

    @Override
    public void fillStackedContents(StackedContents stackedContents) {
        if (!isController()) return;
        this.bottomInv.getStacks().forEach(stackedContents::accountStack);
        this.backInv.getStacks().forEach(stackedContents::accountStack);
        this.topInv.getStacks().forEach(stackedContents::accountStack);
        this.sideInv.getStacks().forEach(stackedContents::accountStack);
    }

    @Override
    public void clearContent() {
        if (!isController()) return;
        this.bottomInv.clear();
        this.backInv.clear();
        this.topInv.clear();
        this.sideInv.clear();
        this.markUpdated();
    }

    public boolean isController() {
        return controller == null || worldPosition.getX() == controller.getX()
                && worldPosition.getY() == controller.getY() && worldPosition.getZ() == controller.getZ();
    }

    @Nullable
    public AdvancedCondenserBlockEntity getControllerBE() {
        if (level == null || isController()) return this;
        return level.getBlockEntity(controller) instanceof AdvancedCondenserBlockEntity blockEntity ? blockEntity : null;
    }

    public BlockPos getController() {
        return isController() ? worldPosition : controller;
    }

    public void setController(BlockPos controller) {
        if (level == null || level.isClientSide)
            return;
        if (controller.equals(this.controller))
            return;
        this.controller = controller;
        refreshCapability();
        markUpdated();
        if (level instanceof ServerLevel serverLevel)
            serverLevel.getChunkSource().blockChanged(getBlockPos());
    }

    @Override
    public void setRecipeUsed(@Nullable RecipeHolder<?> recipe) {
        if (!isController()) return;
        if (recipe != null) {
            ResourceLocation resourcelocation = recipe.id();
            this.recipesUsed.addTo(resourcelocation, 1);
        }
    }

    @Override
    public @Nullable RecipeHolder<?> getRecipeUsed() {
        return null;
    }

    @Override
    public Component getName() {
        return customName != null ? customName : Component.translatable(Agrestic.location("advanced_condenser").toLanguageKey("container"));
    }

    @Override
    public Component getDisplayName() {
        return getName();
    }

    @Override
    @Nullable
    public Component getCustomName() {
        return customName;
    }

    @Override
    protected void applyImplicitComponents(BlockEntity.DataComponentInput componentInput) {
        super.applyImplicitComponents(componentInput);
        this.customName = componentInput.get(DataComponents.CUSTOM_NAME);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        components.set(DataComponents.CUSTOM_NAME, this.customName);
    }

    @Override
    public void removeComponentsFromTag(CompoundTag tag) {
        tag.remove("CustomName");
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int syncId, Inventory inventory, Player player) {
        if (!isController()) return null;
        return new AdvancedCondenserMenu(syncId, inventory, this, this.data);
    }
}
