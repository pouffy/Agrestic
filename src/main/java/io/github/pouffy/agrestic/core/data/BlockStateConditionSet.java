/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import lombok.NoArgsConstructor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record BlockStateConditionSet(List<BlockStateCondition> blockStateConditions) {

    public static final Codec<BlockStateConditionSet> CODEC = Codec.STRING.comapFlatMap(BlockStateConditionSet::parse, BlockStateConditionSet::toString).stable();

    public static DataResult<BlockStateConditionSet> parse(final String value) {
        final String[] parts = value.split(",");
        final List<BlockStateCondition> conditions = new ArrayList<>();
        try {
            for (final String part : parts) {
                conditions.add(BlockStateCondition.parse(part));
            }
        } catch (final IllegalArgumentException exception) {
            return DataResult.error(exception::getMessage);
        }
        return DataResult.success(new BlockStateConditionSet(conditions));
    }

    @Override
    public String toString() {
        return String.join(",", this.blockStateConditions.stream().map(BlockStateCondition::toString).toList());
    }

    public boolean matches(final StateDefinition<Block, BlockState> stateDefinition, final BlockState state) {
        for (final BlockStateCondition condition : this.blockStateConditions) {
            final Property<?> property = stateDefinition.getProperty(condition.property());
            if (property == null) {
                return false;
            }

            final Comparable<?> expectedValue = property.getValue(condition.value()).orElse(null);
            if (expectedValue == null) {
                return false;
            }

            if (!state.getValue(property).equals(expectedValue)) {
                return false;
            }
        }
        return true;
    }

    public record BlockStateCondition(String property, String value) {
        public static BlockStateCondition parse(final String value) {
            final String[] parts = value.split("=");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid block state condition: " + value);
            }
            return new BlockStateCondition(parts[0], parts[1]);
        }

        @Override
        public String toString() {
            return this.property + "=" + this.value;
        }
    }

    @NoArgsConstructor
    public static class Builder {
        private final Map<String, String> conditions = new HashMap<>();

        public Builder with(String key, String value) {
            this.conditions.put(key, value);
            return this;
        }

        public Builder _false(String key) {
            return with(key, "false");
        }

        public Builder _true(String key) {
            return with(key, "true");
        }

        public Builder _int(String key, int value) {
            return with(key, String.valueOf(value));
        }

        public BlockStateConditionSet build() {
            return new BlockStateConditionSet(new ArrayList<>(this.conditions.entrySet().stream().map(entry -> new BlockStateCondition(entry.getKey(), entry.getValue())).toList()));
        }
    }
}
