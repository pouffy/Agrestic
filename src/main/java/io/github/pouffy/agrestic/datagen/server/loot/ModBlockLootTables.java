/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.loot;

import io.github.pouffy.agrestic.common.block.AppleLeavesBlock;
import io.github.pouffy.agrestic.common.block.ChilliPepperBlock;
import io.github.pouffy.agrestic.common.block.HerbBlock;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import io.github.pouffy.agrestic.init.AgresticItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jspecify.annotations.NonNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

@ParametersAreNonnullByDefault
public class ModBlockLootTables extends BlockLootSubProvider {
    private final Set<Block> generatedLootTables = new HashSet<>();

    public ModBlockLootTables(HolderLookup.Provider pRegistries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), pRegistries);
    }

    @Override
    protected void generate() {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        // Leaves
        bearingLeaves(AgresticBlocks.OLIVE.leaves().get(), AgresticBlocks.OLIVE_SAPLING.get(), AgresticItems.OLIVES.asItem(), new float[]{0.2f, 0.3f, 0.15f}, 0.05f, 0.0625f, 0.083333336f, 0.1f);
        bearingLeaves(AgresticBlocks.IRONWOOD.leaves().get(), AgresticBlocks.IRONWOOD_SAPLING.get(), AgresticItems.IRONBERRIES.asItem(), new float[]{0.12f, 0.05f, 0.1f}, 0.05f, 0.0625f, 0.083333336f, 0.1f);
        appleLeaves();

        // Chilli
        add(AgresticBlocks.CHILLI_PEPPERS.get(), block -> this.applyExplosionDecay(block, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(AgresticItems.CHILLI_PEPPER.get()))
                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ChilliPepperBlock.AGE, 7)))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                        .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 1)))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(AgresticItems.CHILLI_PEPPER_SEEDS.get()))))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(AgresticItems.GHOST_PEPPER.get()))
                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ChilliPepperBlock.AGE, 7)))
                        .when(LootItemRandomChanceCondition.randomChance(0.05F))));

        // Herbs
        herbCrop(AgresticBlocks.ALOE_VERA, AgresticBlocks.ALOE_VERA::asItem, AgresticBlocks.ALOE_VERA::asItem);
        herbCrop(AgresticBlocks.HORSETAIL, AgresticBlocks.HORSETAIL::asItem, AgresticBlocks.HORSETAIL::asItem);
        herbCrop(AgresticBlocks.COHOSH, AgresticBlocks.COHOSH::asItem, AgresticBlocks.COHOSH::asItem);
        herbCrop(AgresticBlocks.CHAMOMILE, AgresticBlocks.CHAMOMILE::asItem, AgresticBlocks.CHAMOMILE::asItem);
        herbCrop(AgresticBlocks.CLOUDSBLUFF, AgresticItems.CLOUDSBLUFF::get, AgresticItems.CLOUDSBLUFF::get);
        herbCrop(AgresticBlocks.BLOOD_ORCHID, AgresticBlocks.BLOOD_ORCHID::asItem, AgresticBlocks.BLOOD_ORCHID::asItem);
        herbCrop(AgresticBlocks.GINSENG, AgresticBlocks.GINSENG::asItem, AgresticBlocks.GINSENG::asItem);
        herbCrop(AgresticBlocks.MARSH_MALLOW, AgresticItems.MARSH_MALLOW::get, AgresticItems.MARSH_MALLOW::get);
        herbCrop(AgresticBlocks.VANTA_LILY, AgresticBlocks.VANTA_LILY::asItem, AgresticBlocks.VANTA_LILY::asItem);
        herbCrop(AgresticBlocks.WIND_THISTLE, AgresticBlocks.WIND_THISTLE::asItem, AgresticBlocks.WIND_THISTLE::asItem);
        herbCrop(AgresticBlocks.MOONCAP, AgresticBlocks.MOONCAP::asItem, AgresticBlocks.MOONCAP::asItem);
        herbCrop(AgresticBlocks.DEATHSTALK, AgresticBlocks.DEATHSTALK::asItem, AgresticBlocks.DEATHSTALK::asItem);
        herbCrop(AgresticBlocks.CORE_ROOT, AgresticItems.CORE_ROOT::get, AgresticItems.CORE_ROOT::get);

        //Containers
        dropNamedContainer(AgresticBlocks.BREWING_BARREL.get());
        dropNamedContainer(AgresticBlocks.BASIC_CONDENSER.get());
        dropNamedContainer(AgresticBlocks.ADVANCED_CONDENSER.get());

        // Everything else
        for(DeferredHolder<Block, ? extends Block> holder : AgresticBlocks.getBlocks()) {
            Block block = holder.get();
            if (generatedLootTables.contains(block)) continue;
            if (block instanceof SlabBlock) {
                this.add(block, this.createSlabItemTable(block));
                continue;
            }
            if (block instanceof DoorBlock) {
                this.add(block, this.createDoorTable(block));
                continue;
            }

            this.dropSelf(block);
        }
    }

    @SuppressWarnings("SameParameterValue")
    private void bearingLeaves(Block leaves, Block sapling, Item fruit, float[] fruitChances, float... chances) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        this.add(leaves, this.createSilkTouchOrShearsDispatchTable(leaves, this.applyExplosionCondition(leaves, LootItem.lootTableItem(sapling)).when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE), chances))).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).when(HAS_SHEARS.or(this.hasSilkTouch()).invert()).add(this.applyExplosionDecay(leaves, LootItem.lootTableItem(fruit))).when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE), fruitChances))));
    }

    private static final float[] NORMAL_LEAVES_STICK_CHANCES = new float[]{0.02F, 0.022222223F, 0.025F, 0.033333335F, 0.1F};

    private void appleLeaves() {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        LootItemCondition.Builder fruitCondition = LootItemBlockStatePropertyCondition.hasBlockStateProperties(AgresticBlocks.APPLE_LEAVES.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(AppleLeavesBlock.AGE, AgresticBlocks.APPLE_LEAVES.get().getMaxAge()));
        this.add(AgresticBlocks.APPLE_LEAVES.get(), this.createSilkTouchOrShearsDispatchTable(Blocks.OAK_LEAVES, this.applyExplosionCondition(AgresticBlocks.APPLE_LEAVES.get(),
                LootItem.lootTableItem(AgresticBlocks.APPLE_SAPLING)
                        .when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE), NORMAL_LEAVES_SAPLING_CHANCES))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .when(HAS_SHEARS.or(this.hasSilkTouch()).invert())
                        .when(fruitCondition)
                        .add(this.applyExplosionDecay(Blocks.OAK_LEAVES, LootItem.lootTableItem(Items.APPLE))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .when(HAS_SHEARS.or(this.hasSilkTouch()).invert())
                        .add((this.applyExplosionDecay(AgresticBlocks.APPLE_LEAVES.get(), LootItem.lootTableItem(Items.STICK).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))))
                                .when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE), NORMAL_LEAVES_STICK_CHANCES)))));
    }

    private <T extends HerbBlock> void herbCrop(Supplier<T> crop, Supplier<Item> item, Supplier<Item> seeds) {
        LootItemCondition.Builder dropCondition = LootItemBlockStatePropertyCondition.hasBlockStateProperties(crop.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(crop.get().getAgeProperty(), crop.get().getMaxAge()));
        this.add(crop.get(), this.createCropDrops(crop.get(), item.get(), seeds.get(), dropCondition));
    }

    protected void dropNamedContainer(Block block) {
        add(block, this::createNameableBlockEntityTable);
    }

    @SafeVarargs
    protected final void dropSelf(Supplier<Block>... block) {
        for (Supplier<Block> b : block) {
            dropSelf(b.get());
        }
    }

    @Override
    protected void add(Block block, LootTable.Builder builder) {
        this.generatedLootTables.add(block);
        this.map.put(block.getLootTable(), builder);
    }

    protected void otherWhenSilkTouch(Block pBlock, Block pOther) {
        this.add(pBlock, createSilkTouchOnlyTable(pOther));
    }

    @Override
    protected @NonNull Iterable<Block> getKnownBlocks() {
        return generatedLootTables;
    }
}
