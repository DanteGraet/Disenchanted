package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.entity.EchoArrow;
import net.midget807.disenchanted.entity.ExplosiveArrow;
import net.midget807.disenchanted.entity.FrostArrow;
import net.midget807.disenchanted.entity.MagicArrow;
import net.midget807.disenchanted.entity.RicochetArrow;
import net.midget807.disenchanted.entity.WarpArrow;
import net.midget807.disenchanted.item.arrow.RicochetArrowItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class DisenchantedEntities {
    public static final ResourceKey<EntityType<?>> FROST_ARROW_ID = createId("frost_arrow");
    public static final ResourceKey<EntityType<?>> EXPLOSIVE_ARROW_ID = createId("explosive_arrow");
    public static final ResourceKey<EntityType<?>> WARP_ARROW_ID = createId("warp_arrow");
    public static final ResourceKey<EntityType<?>> RICOCHET_ARROW_ID = createId("ricochet_arrow");
    public static final ResourceKey<EntityType<?>> MAGIC_ARROW_ID = createId("magic_arrow");
    public static final ResourceKey<EntityType<?>> ECHO_ARROW_ID = createId("echo_arrow");

    public static final EntityType<FrostArrow> FROST_ARROW = register(
            FROST_ARROW_ID,
            EntityType.Builder.<FrostArrow>of(FrostArrow::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
    );
    public static final EntityType<ExplosiveArrow> EXPLOSIVE_ARROW = register(
            EXPLOSIVE_ARROW_ID,
            EntityType.Builder.<ExplosiveArrow>of(ExplosiveArrow::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
    );
    public static final EntityType<WarpArrow> WARP_ARROW = register(
            WARP_ARROW_ID,
            EntityType.Builder.<WarpArrow>of(WarpArrow::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
    );
    public static final EntityType<RicochetArrow> RICOCHET_ARROW = register(
            RICOCHET_ARROW_ID,
            EntityType.Builder.<RicochetArrow>of(RicochetArrow::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
    );
    public static final EntityType<MagicArrow> MAGIC_ARROW = register(
            MAGIC_ARROW_ID,
            EntityType.Builder.<MagicArrow>of(MagicArrow::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
    );
    public static final EntityType<EchoArrow> ECHO_ARROW = register(
            ECHO_ARROW_ID,
            EntityType.Builder.<EchoArrow>of(EchoArrow::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
    );

    private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> entityId, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, entityId, builder.build(entityId));
    }

    private static ResourceKey<EntityType<?>> createId(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, DisenchantedMain.id(name));
    }
    public static void registerModEntities() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Entities");
    }
}
