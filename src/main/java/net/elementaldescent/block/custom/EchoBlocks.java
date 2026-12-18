package net.elementaldescent.block.custom;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import static net.elementaldescent.block.ElementalDescentBlocks.registerBlock;

public class EchoBlocks {
    public static final Block ECHO_LOG = registerBlock(
            "echo_log", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block ECHO_WOOD = registerBlock(
            "echo_wood", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block STRIPPED_ECHO_LOG = registerBlock(
            "stripped_echo_log", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block STRIPPED_ECHO_WOOD = registerBlock(
            "stripped_echo_wood", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block ECHO_PLANKS = registerBlock(
            "echo_planks", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block ECHO_STAIRS = registerBlock(
            "echo_stairs", properties -> new StairBlock(ECHO_PLANKS.defaultBlockState(), properties
                    .sound(SoundType.WOOD))
    );

    public static final Block ECHO_SLAB = registerBlock(
            "echo_slab", properties -> new SlabBlock(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block ECHO_FENCE = registerBlock(
            "echo_fence", properties -> new FenceBlock(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block ECHO_FENCE_GATE = registerBlock(
            "echo_fence_gate", properties -> new FenceGateBlock(WoodType.OAK, properties
                    .sound(SoundType.WOOD))
    );

    public static final Block ECHO_DOOR = registerBlock(
            "echo_door", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block ECHO_TRAPDOOR = registerBlock(
            "echo_trapdoor", properties -> new Block(properties
                .sound(SoundType.WOOD))
    );

    public static final Block ECHO_BUTTON = registerBlock(
            "echo_button", properties -> new ButtonBlock(BlockSetType.OAK, 30, properties
                    .sound(SoundType.WOOD)
                    .noCollision())
    );

    public static final Block ECHO_PRESSURE_PLATE = registerBlock(
            "echo_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.OAK, properties
                    .sound(SoundType.WOOD)
                    .noCollision())
    );

    public static final Block ECHO_SHELF =  registerBlock(
            "echo_shelf", properties -> new Block(properties
                .sound(SoundType.SHELF))
    );

    public static final Block ECHO_SIGN = registerBlock(
            "echo_sign", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block ECHO_HANGING_SIGN = registerBlock(
            "echo_hanging_sign", properties -> new Block(properties
                    .sound(SoundType.HANGING_SIGN))
    );

    public static void registerBlocks() {}
}
