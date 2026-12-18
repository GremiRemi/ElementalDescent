package net.elementaldescent.entity;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.entity.boss.ElementalGuardian;
import net.elementaldescent.entity.boss.Ignivar;
import net.elementaldescent.entity.boss.void_dragon.VoidDragon;
import net.elementaldescent.entity.boss.void_drake.VoidDrake;
import net.elementaldescent.entity.boss.pegasus.PegasusBoss;
import net.elementaldescent.entity.boss.phoenix.PhoenixBoss;
import net.elementaldescent.entity.boss.hydra.ChasmHydra;
import net.elementaldescent.entity.boss.leviathan.DrownedLeviathan;
import net.elementaldescent.entity.boss.lich.StormGraveLich;
import net.elementaldescent.entity.mobs.piglins.*;
import net.elementaldescent.entity.mobs.pirates.*;
import net.elementaldescent.entity.mobs.sea.*;
import net.elementaldescent.entity.boss.world.*;
import net.elementaldescent.entity.meteor.Meteor;
import net.elementaldescent.gate.GatePortal;
import net.elementaldescent.entity.mobs.stormgrave.StormGraveArcher;
import net.elementaldescent.entity.mobs.stormgrave.StormGraveKnight;
import net.elementaldescent.entity.mobs.stormgrave.StormGraveReaper;
import net.elementaldescent.entity.mobs.CrystalGolem;
import net.elementaldescent.entity.mobs.DuneSerpent;
import net.elementaldescent.entity.mobs.GrizzlyBear;
import net.elementaldescent.entity.mobs.PrairieBison;
import net.elementaldescent.entity.mobs.SoulWraith;
import net.elementaldescent.entity.mobs.TideCrab;
import net.elementaldescent.entity.mobs.dinosaurs.Brachiosaurus;
import net.elementaldescent.entity.mobs.dinosaurs.Stegosaurus;
import net.elementaldescent.entity.mobs.dinosaurs.Triceratops;
import net.elementaldescent.entity.mobs.dinosaurs.Tyrannosaurus;
import net.elementaldescent.entity.mobs.dinosaurs.Velociraptor;
import net.elementaldescent.entity.pets.pegasus.Pegasus;
import net.elementaldescent.entity.pets.pheonix.Pheonix;
import net.elementaldescent.entity.pets.dragon.VoidMount;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ElementalDescentEntities {
    public static final EntityType<VoidDragon> VOID_DRAGON = register("void_dragon",
            EntityType.Builder.of(VoidDragon::new, MobCategory.MONSTER)
                    .sized(8.25f, 6.75f)        // hitbox in blocks (width, height)
                    .clientTrackingRange(16)    // big mobs need a longer render range
                    .fireImmune());

    public static final EntityType<VoidDrake> VOID_DRAKE = register("void_drake",
            EntityType.Builder.of(VoidDrake::new, MobCategory.MONSTER)
                    .sized(5.5f, 4.5f)
                    .clientTrackingRange(16)
                    .fireImmune());

    public static final EntityType<PegasusBoss> PEGASUS_BOSS = register("pegasus_boss",
            EntityType.Builder.of(PegasusBoss::new, MobCategory.MONSTER)
                    .sized(3.5f, 5.0f)
                    .clientTrackingRange(12));

    public static final EntityType<PhoenixBoss> PHOENIX_BOSS = register("phoenix_boss",
            EntityType.Builder.of(PhoenixBoss::new, MobCategory.MONSTER)
                    .sized(3.0f, 6.5f)
                    .clientTrackingRange(12)
                    .fireImmune());

    // Mounts: passengerAttachments is the seat height in blocks
    public static final EntityType<Pegasus> PEGASUS = register("pegasus",
            EntityType.Builder.of(Pegasus::new, MobCategory.CREATURE)
                    .sized(1.4f, 1.6f)
                    .passengerAttachments(1.4f)
                    .clientTrackingRange(10));

    public static final EntityType<Pheonix> PHOENIX = register("phoenix",
            EntityType.Builder.of(Pheonix::new, MobCategory.CREATURE)
                    .sized(1.3f, 2.2f)
                    .passengerAttachments(1.35f)
                    .clientTrackingRange(10)
                    .fireImmune());

    public static final EntityType<VoidMount> VOID_MOUNT = register("void_mount",
            EntityType.Builder.of(VoidMount::new, MobCategory.CREATURE)
                    .sized(1.4f, 1.7f)
                    .passengerAttachments(1.55f)
                    .clientTrackingRange(10));

    // ---------- Animals (neutral) ----------
    public static final EntityType<GrizzlyBear> GRIZZLY_BEAR = register("grizzly_bear",
            EntityType.Builder.of(GrizzlyBear::new, MobCategory.CREATURE).sized(1.8f, 2.2f).clientTrackingRange(10));

    public static final EntityType<PrairieBison> PRAIRIE_BISON = register("prairie_bison",
            EntityType.Builder.of(PrairieBison::new, MobCategory.CREATURE).sized(2.2f, 2.6f).clientTrackingRange(10));

    public static final EntityType<TideCrab> TIDE_CRAB = register("tide_crab",
            EntityType.Builder.of(TideCrab::new, MobCategory.CREATURE).sized(1.6f, 1.2f).clientTrackingRange(8));

    // ---------- Dinosaurs ----------
    public static final EntityType<Tyrannosaurus> TYRANNOSAURUS = register("tyrannosaurus",
            EntityType.Builder.of(Tyrannosaurus::new, MobCategory.MONSTER).sized(3.0f, 4.2f).clientTrackingRange(12));

    public static final EntityType<Velociraptor> VELOCIRAPTOR = register("velociraptor",
            EntityType.Builder.of(Velociraptor::new, MobCategory.MONSTER).sized(0.9f, 1.8f).clientTrackingRange(10));

    public static final EntityType<Triceratops> TRICERATOPS = register("triceratops",
            EntityType.Builder.of(Triceratops::new, MobCategory.CREATURE).sized(2.5f, 2.6f).clientTrackingRange(10));

    public static final EntityType<Brachiosaurus> BRACHIOSAURUS = register("brachiosaurus",
            EntityType.Builder.of(Brachiosaurus::new, MobCategory.CREATURE).sized(3.5f, 8.5f).clientTrackingRange(16));

    public static final EntityType<Stegosaurus> STEGOSAURUS = register("stegosaurus",
            EntityType.Builder.of(Stegosaurus::new, MobCategory.CREATURE).sized(2.2f, 3.2f).clientTrackingRange(10));

    // ---------- Hostile mobs ----------
    public static final EntityType<DuneSerpent> DUNE_SERPENT = register("dune_serpent",
            EntityType.Builder.of(DuneSerpent::new, MobCategory.MONSTER).sized(2.0f, 1.8f).clientTrackingRange(10));

    public static final EntityType<SoulWraith> SOUL_WRAITH = register("soul_wraith",
            EntityType.Builder.of(SoulWraith::new, MobCategory.MONSTER).sized(1.0f, 2.8f).clientTrackingRange(10).fireImmune());

    public static final EntityType<CrystalGolem> CRYSTAL_GOLEM = register("crystal_golem",
            EntityType.Builder.of(CrystalGolem::new, MobCategory.MONSTER).sized(2.6f, 3.4f).clientTrackingRange(10));

    // ---------- Abyss bosses ----------
    public static final EntityType<DrownedLeviathan> DROWNED_LEVIATHAN = register("drowned_leviathan",
            EntityType.Builder.of(DrownedLeviathan::new, MobCategory.MONSTER).sized(4.5f, 3.0f).clientTrackingRange(16));

    public static final EntityType<ChasmHydra> CHASM_HYDRA = register("chasm_hydra",
            EntityType.Builder.of(ChasmHydra::new, MobCategory.MONSTER).sized(4.0f, 4.0f).clientTrackingRange(16).fireImmune());

    public static final EntityType<StormGraveLich> STORM_GRAVE_LICH = register("storm_grave_lich",
            EntityType.Builder.of(StormGraveLich::new, MobCategory.MONSTER).sized(1.0f, 3.2f).clientTrackingRange(12));

    // Storm Grave minions
    public static final EntityType<StormGraveKnight> STORM_GRAVE_KNIGHT = register("storm_grave_knight",
            EntityType.Builder.of(StormGraveKnight::new, MobCategory.MONSTER).sized(1.1f, 2.7f).clientTrackingRange(10));
    public static final EntityType<StormGraveReaper> STORM_GRAVE_REAPER = register("storm_grave_reaper",
            EntityType.Builder.of(StormGraveReaper::new, MobCategory.MONSTER).sized(1.0f, 3.1f).clientTrackingRange(10));
    public static final EntityType<StormGraveArcher> STORM_GRAVE_ARCHER = register("storm_grave_archer",
            EntityType.Builder.of(StormGraveArcher::new, MobCategory.MONSTER).sized(0.7f, 2.2f).clientTrackingRange(10));

    // Piglin faction
    public static final EntityType<PiglinKing> PIGLIN_KING = register("piglin_king",
            EntityType.Builder.of(PiglinKing::new, MobCategory.MONSTER).sized(1.5f, 3.4f).clientTrackingRange(12));
    public static final EntityType<PiglinKnight> PIGLIN_KNIGHT = register("piglin_knight",
            EntityType.Builder.of(PiglinKnight::new, MobCategory.MONSTER).sized(1.2f, 2.75f).clientTrackingRange(10));
    public static final EntityType<PiglinArcher> PIGLIN_ARCHER = register("piglin_archer",
            EntityType.Builder.of(PiglinArcher::new, MobCategory.MONSTER).sized(0.9f, 2.3f).clientTrackingRange(10));
    public static final EntityType<PiglinScientist> PIGLIN_SCIENTIST = register("piglin_scientist",
            EntityType.Builder.of(PiglinScientist::new, MobCategory.MONSTER).sized(0.9f, 2.2f).clientTrackingRange(10));
    public static final EntityType<PiglinGeneral> PIGLIN_GENERAL = register("piglin_general",
            EntityType.Builder.of(PiglinGeneral::new, MobCategory.MONSTER).sized(1.2f, 2.9f).clientTrackingRange(10));
    public static final EntityType<PiglinSlave> PIGLIN_SLAVE = register("piglin_slave",
            EntityType.Builder.of(PiglinSlave::new, MobCategory.MONSTER).sized(0.9f, 2.1f).clientTrackingRange(10));

    // Pirate crew
    public static final EntityType<PirateCaptain> PIRATE_CAPTAIN = register("pirate_captain",
            EntityType.Builder.of(PirateCaptain::new, MobCategory.MONSTER).sized(1.0f, 2.8f).clientTrackingRange(12));
    public static final EntityType<PirateFirstMate> PIRATE_FIRST_MATE = register("pirate_first_mate",
            EntityType.Builder.of(PirateFirstMate::new, MobCategory.MONSTER).sized(1.0f, 2.8f).clientTrackingRange(10));
    public static final EntityType<PirateSecondMate> PIRATE_SECOND_MATE = register("pirate_second_mate",
            EntityType.Builder.of(PirateSecondMate::new, MobCategory.MONSTER).sized(0.9f, 2.8f).clientTrackingRange(10));
    public static final EntityType<PirateThirdMate> PIRATE_THIRD_MATE = register("pirate_third_mate",
            EntityType.Builder.of(PirateThirdMate::new, MobCategory.MONSTER).sized(1.0f, 2.8f).clientTrackingRange(10));
    public static final EntityType<Pirate> PIRATE = register("pirate",
            EntityType.Builder.of(Pirate::new, MobCategory.MONSTER).sized(0.8f, 2.1f).clientTrackingRange(10));

    // Sea creatures
    public static final EntityType<Whale> WHALE = register("whale",
            EntityType.Builder.of(Whale::new, MobCategory.WATER_CREATURE).sized(4.0f, 2.0f).clientTrackingRange(10));
    public static final EntityType<Shark> SHARK = register("shark",
            EntityType.Builder.of(Shark::new, MobCategory.WATER_CREATURE).sized(1.6f, 1.3f).clientTrackingRange(10));
    public static final EntityType<Piranha> PIRANHA = register("piranha",
            EntityType.Builder.of(Piranha::new, MobCategory.WATER_AMBIENT).sized(0.5f, 0.6f).clientTrackingRange(8));
    public static final EntityType<Alligator> ALLIGATOR = register("alligator",
            EntityType.Builder.of(Alligator::new, MobCategory.CREATURE).sized(1.4f, 0.8f).clientTrackingRange(10));

    // World bosses (server-wide events, see WorldBossEvents)
    public static final EntityType<EclipseBeast> ECLIPSE_BEAST = register("eclipse_beast",
            EntityType.Builder.of(EclipseBeast::new, MobCategory.MONSTER).sized(2.6f, 4.0f).clientTrackingRange(12));
    public static final EntityType<DragonKing> DRAGON_KING = register("dragon_king",
            EntityType.Builder.of(DragonKing::new, MobCategory.MONSTER).sized(5.0f, 6.0f).fireImmune().clientTrackingRange(12));
    public static final EntityType<GiantSandWorm> GIANT_SAND_WORM = register("giant_sand_worm",
            EntityType.Builder.of(GiantSandWorm::new, MobCategory.MONSTER).sized(3.5f, 13.0f).fireImmune().clientTrackingRange(12));
    public static final EntityType<Colossus> COLOSSUS = register("colossus",
            EntityType.Builder.of(Colossus::new, MobCategory.MONSTER).sized(4.5f, 12.4f).clientTrackingRange(12));
    public static final EntityType<FallenAngel> FALLEN_ANGEL = register("fallen_angel",
            EntityType.Builder.of(FallenAngel::new, MobCategory.MONSTER).sized(1.8f, 5.4f).fireImmune().clientTrackingRange(12));
    public static final EntityType<Meteor> METEOR = register("meteor",
            EntityType.Builder.<Meteor>of(Meteor::new, MobCategory.MISC).sized(2.0f, 2.0f).fireImmune().clientTrackingRange(16).updateInterval(1));
    public static final EntityType<GatePortal> GATE_PORTAL = register("gate_portal",
            EntityType.Builder.<GatePortal>of(GatePortal::new, MobCategory.MISC).sized(3.0f, 4.0f).fireImmune().clientTrackingRange(16).updateInterval(20));

    public static final EntityType<Ignivar> IGNIVAR = register("ignivar",
            EntityType.Builder.of(Ignivar::new, MobCategory.MONSTER)
                    .sized(1.4f, 2.7f)
                    .fireImmune());

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, ElementalDescent.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerElementalDescentEntities() {
        ElementalDescent.LOGGER.info("Registering Entities for " + ElementalDescent.MOD_ID);
        FabricDefaultAttributeRegistry.register(IGNIVAR, ElementalGuardian.createGuardianAttributes());
        FabricDefaultAttributeRegistry.register(VOID_DRAGON, VoidDragon.createAttributes());
        FabricDefaultAttributeRegistry.register(VOID_DRAKE, VoidDrake.createAttributes());
        FabricDefaultAttributeRegistry.register(PEGASUS_BOSS, PegasusBoss.createAttributes());
        FabricDefaultAttributeRegistry.register(PHOENIX_BOSS, PhoenixBoss.createAttributes());
        FabricDefaultAttributeRegistry.register(PEGASUS, Pegasus.createAttributes());
        FabricDefaultAttributeRegistry.register(PHOENIX, Pheonix.createAttributes());
        FabricDefaultAttributeRegistry.register(VOID_MOUNT, VoidMount.createAttributes());
        FabricDefaultAttributeRegistry.register(GRIZZLY_BEAR, GrizzlyBear.createAttributes());
        FabricDefaultAttributeRegistry.register(PRAIRIE_BISON, PrairieBison.createAttributes());
        FabricDefaultAttributeRegistry.register(TIDE_CRAB, TideCrab.createAttributes());
        FabricDefaultAttributeRegistry.register(DUNE_SERPENT, DuneSerpent.createAttributes());
        FabricDefaultAttributeRegistry.register(SOUL_WRAITH, SoulWraith.createAttributes());
        FabricDefaultAttributeRegistry.register(CRYSTAL_GOLEM, CrystalGolem.createAttributes());
        FabricDefaultAttributeRegistry.register(DROWNED_LEVIATHAN, DrownedLeviathan.createAttributes());
        FabricDefaultAttributeRegistry.register(CHASM_HYDRA, ChasmHydra.createAttributes());
        FabricDefaultAttributeRegistry.register(STORM_GRAVE_LICH, StormGraveLich.createAttributes());
        FabricDefaultAttributeRegistry.register(STORM_GRAVE_KNIGHT, StormGraveKnight.createAttributes());
        FabricDefaultAttributeRegistry.register(STORM_GRAVE_REAPER, StormGraveReaper.createAttributes());
        FabricDefaultAttributeRegistry.register(STORM_GRAVE_ARCHER, StormGraveArcher.createAttributes());
        FabricDefaultAttributeRegistry.register(PIGLIN_KING, PiglinKing.createAttributes());
        FabricDefaultAttributeRegistry.register(PIGLIN_KNIGHT, PiglinKnight.createAttributes());
        FabricDefaultAttributeRegistry.register(PIGLIN_ARCHER, PiglinArcher.createAttributes());
        FabricDefaultAttributeRegistry.register(PIGLIN_SCIENTIST, PiglinScientist.createAttributes());
        FabricDefaultAttributeRegistry.register(PIGLIN_GENERAL, PiglinGeneral.createAttributes());
        FabricDefaultAttributeRegistry.register(PIGLIN_SLAVE, PiglinSlave.createAttributes());
        FabricDefaultAttributeRegistry.register(PIRATE_CAPTAIN, PirateCaptain.createAttributes());
        FabricDefaultAttributeRegistry.register(PIRATE_FIRST_MATE, PirateFirstMate.createAttributes());
        FabricDefaultAttributeRegistry.register(PIRATE_SECOND_MATE, PirateSecondMate.createAttributes());
        FabricDefaultAttributeRegistry.register(PIRATE_THIRD_MATE, PirateThirdMate.createAttributes());
        FabricDefaultAttributeRegistry.register(PIRATE, Pirate.createAttributes());
        FabricDefaultAttributeRegistry.register(WHALE, Whale.createAttributes());
        FabricDefaultAttributeRegistry.register(SHARK, Shark.createAttributes());
        FabricDefaultAttributeRegistry.register(PIRANHA, Piranha.createAttributes());
        FabricDefaultAttributeRegistry.register(ALLIGATOR, Alligator.createAttributes());
        FabricDefaultAttributeRegistry.register(ECLIPSE_BEAST, EclipseBeast.createAttributes());
        FabricDefaultAttributeRegistry.register(DRAGON_KING, DragonKing.createAttributes());
        FabricDefaultAttributeRegistry.register(GIANT_SAND_WORM, GiantSandWorm.createAttributes());
        FabricDefaultAttributeRegistry.register(COLOSSUS, Colossus.createAttributes());
        FabricDefaultAttributeRegistry.register(FALLEN_ANGEL, FallenAngel.createAttributes());
        FabricDefaultAttributeRegistry.register(TYRANNOSAURUS, Tyrannosaurus.createAttributes());
        FabricDefaultAttributeRegistry.register(VELOCIRAPTOR, Velociraptor.createAttributes());
        FabricDefaultAttributeRegistry.register(TRICERATOPS, Triceratops.createAttributes());
        FabricDefaultAttributeRegistry.register(BRACHIOSAURUS, Brachiosaurus.createAttributes());
        FabricDefaultAttributeRegistry.register(STEGOSAURUS, Stegosaurus.createAttributes());
    }
}