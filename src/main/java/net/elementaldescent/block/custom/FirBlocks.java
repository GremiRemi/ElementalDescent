package net.elementaldescent.block.custom;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import static net.elementaldescent.block.ElementalDescentBlocks.registerBlock;

public class FirBlocks {
    public static final Block FIR_LOG = registerBlock(
            "fir_log", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block FIR_WOOD = registerBlock(
            "fir_wood", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
            
    );

    public static final Block STRIPPED_FIR_LOG = registerBlock(
            "stripped_fir_log", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block STRIPPED_FIR_WOOD = registerBlock(
            "stripped_fir_wood", properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.WOOD)
                    .ignitedByLava())
    );

    public static final Block FIR_PLANKS = registerBlock(
            "fir_planks", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_STAIRS = registerBlock(
            "fir_stairs", properties -> new StairBlock(FIR_PLANKS.defaultBlockState(), properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_SLAB = registerBlock(
            "fir_slab", properties -> new SlabBlock(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_FENCE = registerBlock(
            "fir_fence", properties -> new FenceBlock(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_FENCE_GATE = registerBlock(
            "fir_fence_gate", properties -> new FenceGateBlock(WoodType.OAK, properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_DOOR = registerBlock(
            "fir_door", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_TRAPDOOR = registerBlock(
            "fir_trapdoor", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_BUTTON = registerBlock(
            "fir_button", properties -> new ButtonBlock(BlockSetType.OAK, 30, properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_PRESSURE_PLATE = registerBlock(
            "fir_pressure_plate", properties -> new PressurePlateBlock(BlockSetType.OAK, properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_SHELF =  registerBlock(
            "fir_shelf", properties -> new Block(properties
                    .sound(SoundType.SHELF))
    );

    public static final Block FIR_SIGN = registerBlock(
            "fir_sign", properties -> new Block(properties
                    .sound(SoundType.WOOD))
    );

    public static final Block FIR_HANGING_SIGN = registerBlock(
            "fir_hanging_sign", properties -> new Block(properties
                    .sound(SoundType.HANGING_SIGN))
    );

    public static void registerBlocks() {}
}
