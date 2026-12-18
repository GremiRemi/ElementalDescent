package net.elementaldescent.block.custom;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import static net.elementaldescent.block.ElementalDescentBlocks.registerBlock;


public class RedwoodBlocks {
    public static final Block REDWOOD_LOG = registerBlock(
            "redwood_log", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block REDWOOD_WOOD = registerBlock(
            "redwood_wood", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block STRIPPED_REDWOOD_LOG = registerBlock(
            "stripped_redwood_log", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block STRIPPED_REDWOOD_WOOD = registerBlock(
            "stripped_redwood_wood", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block REDWOOD_PLANKS = registerBlock(
            "redwood_planks", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_STAIRS = registerBlock(
            "redwood_stairs", properties -> new StairBlock(REDWOOD_PLANKS.defaultBlockState(), properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_SLAB = registerBlock(
            "redwood_slab", properties -> new SlabBlock(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_FENCE = registerBlock(
            "redwood_fence", properties -> new FenceBlock(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_FENCE_GATE = registerBlock(
            "redwood_fence_gate", properties -> new FenceGateBlock(WoodType.OAK, properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_DOOR = registerBlock(
            "redwood_door", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_TRAPDOOR = registerBlock(
            "redwood_trapdoor", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_BUTTON = registerBlock(
            "redwood_button", properties -> new ButtonBlock(BlockSetType.OAK, 30, properties
                    .sound(SoundType.WOOD)
                    .noCollision())
    );

    public static final Block REDWOOD_PRESSURE_PLATE = registerBlock(
            "redwood_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.OAK, properties
                    .sound(SoundType.WOOD)
                    .noCollision())
    );

    public static final Block REDWOOD_SHELF =  registerBlock(
            "redwood_shelf", properties -> new Block(properties
                    .sound(SoundType.SHELF))
    );

    public static final Block REDWOOD_SIGN = registerBlock(
            "redwood_sign", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block REDWOOD_HANGING_SIGN = registerBlock(
            "redwood_hanging_sign", properties -> new Block(properties
                    .sound(SoundType.HANGING_SIGN))
    );

    public static void registerBlocks() {}
}
