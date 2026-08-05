package com.strawberry.saintsdragons.common.item;

import com.strawberry.saintsdragons.common.config.ToolsArmorConfig;
import com.strawberry.saintsdragons.common.registry.ModAttributes;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;
import java.util.function.Consumer;

import static com.strawberry.saintsdragons.common.registry.ModAttributes.FIRE_RESISTANCE;


public class DragonlordArmorItem extends ArmorItem implements GeoItem {

    public static final String FLIGHT_CONTROLLER = "dragonlord_flight";
    public static final String FLAP_TRIGGER = "flap";

    private static final RawAnimation GLIDE =
            RawAnimation.begin()
                    .thenLoop("animation.dragonlord_armor.glide");

    private static final RawAnimation FLAP =
            RawAnimation.begin()
                    .thenPlay("animation.dragonlord_armor.flap");


    private static final ResourceLocation HELMET_MAX_HEALTH_ID =
            id("dragonlord_helmet_health");

    private static final ResourceLocation CHESTPLATE_MAX_HEALTH_ID =
            id("dragonlord_chestplate_health");

    private static final ResourceLocation LEGGINGS_MAX_HEALTH_ID =
            id("dragonlord_leggings_health");

    private static final ResourceLocation BOOTS_MAX_HEALTH_ID =
            id("dragonlord_boots_health");


    private static final ResourceLocation HELMET_FIRE_RESISTANCE_ID =
            id("dragonlord_helmet_fire_resistance");

    private static final ResourceLocation CHESTPLATE_FIRE_RESISTANCE_ID =
            id("dragonlord_chestplate_fire_resistance");

    private static final ResourceLocation LEGGINGS_FIRE_RESISTANCE_ID =
            id("dragonlord_leggings_fire_resistance");

    private static final ResourceLocation BOOTS_FIRE_RESISTANCE_ID =
            id("dragonlord_boots_fire_resistance");


    private static final ResourceLocation HELMET_BLAST_RESISTANCE_ID =
            id("dragonlord_helmet_blast_resistance");

    private static final ResourceLocation CHESTPLATE_BLAST_RESISTANCE_ID =
            id("dragonlord_chestplate_blast_resistance");

    private static final ResourceLocation LEGGINGS_BLAST_RESISTANCE_ID =
            id("dragonlord_leggings_blast_resistance");

    private static final ResourceLocation BOOTS_BLAST_RESISTANCE_ID =
            id("dragonlord_boots_blast_resistance");


    private final AnimatableInstanceCache cache =
            GeckoLibUtil.createInstanceCache(this);


    public DragonlordArmorItem(
            Holder<ArmorMaterial> material,
            Type type,
            Properties properties
    ) {
        super(material, type, properties);

        GeoItem.registerSyncedAnimatable(this);
    }


    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(
                "saintsdragons",
                name
        );
    }


    /*
     * NeoForge 1.21.1 attribute system
     */
    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {

        ItemAttributeModifiers.Builder builder =
                ItemAttributeModifiers.builder();


        EquipmentSlotGroup slot =
                EquipmentSlotGroup.bySlot(
                        getType().getSlot()
                );


        builder.add(
                Attributes.ARMOR,
                new AttributeModifier(
                        id("dragonlord_armor"),
                        configuredDefense(),
                        AttributeModifier.Operation.ADD_VALUE
                ),
                slot
        );


        builder.add(
                Attributes.ARMOR_TOUGHNESS,
                new AttributeModifier(
                        id("dragonlord_toughness"),
                        ToolsArmorConfig.DRAGONLORD_TOUGHNESS.get(),
                        AttributeModifier.Operation.ADD_VALUE
                ),
                slot
        );


        builder.add(
                Attributes.MAX_HEALTH,
                new AttributeModifier(
                        maxHealthId(),
                        maxHealthMultiplier(),
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                ),
                slot
        );


        builder.add(
                FIRE_RESISTANCE,
                new AttributeModifier(
                        fireResistanceId(),
                        ToolsArmorConfig.DRAGONLORD_FIRE_RESISTANCE.get(),
                        AttributeModifier.Operation.ADD_VALUE
                ),
                slot
        );


        builder.add(
                ModAttributes.BLAST_RESISTANCE,
                new AttributeModifier(
                        blastResistanceId(),
                        ToolsArmorConfig.DRAGONLORD_BLAST_RESISTANCE.get(),
                        AttributeModifier.Operation.ADD_VALUE
                ),
                slot
        );


        return builder.build();
    }


    private double configuredDefense() {

        return switch (getType()) {

            case HELMET ->
                    ToolsArmorConfig.DRAGONLORD_HELMET_ARMOR.get();

            case CHESTPLATE ->
                    ToolsArmorConfig.DRAGONLORD_CHESTPLATE_ARMOR.get();

            case LEGGINGS ->
                    ToolsArmorConfig.DRAGONLORD_LEGGINGS_ARMOR.get();

            case BOOTS ->
                    ToolsArmorConfig.DRAGONLORD_BOOTS_ARMOR.get();

            default -> 0;
        };
    }


    private double configuredKnockbackResistance() {

        return switch (getType()) {

            case HELMET ->
                    ToolsArmorConfig.DRAGONLORD_HELMET_KNOCKBACK_RESISTANCE.get();

            case CHESTPLATE ->
                    ToolsArmorConfig.DRAGONLORD_CHESTPLATE_KNOCKBACK_RESISTANCE.get();

            case LEGGINGS ->
                    ToolsArmorConfig.DRAGONLORD_LEGGINGS_KNOCKBACK_RESISTANCE.get();

            case BOOTS ->
                    ToolsArmorConfig.DRAGONLORD_BOOTS_KNOCKBACK_RESISTANCE.get();

            default -> 0;
        };
    }


    private double maxHealthMultiplier() {

        return switch (getType()) {

            case HELMET ->
                    ToolsArmorConfig.DRAGONLORD_HELMET_MAX_HEALTH_BONUS.get() / 100D;

            case CHESTPLATE ->
                    ToolsArmorConfig.DRAGONLORD_CHESTPLATE_MAX_HEALTH_BONUS.get() / 100D;

            case LEGGINGS ->
                    ToolsArmorConfig.DRAGONLORD_LEGGINGS_MAX_HEALTH_BONUS.get() / 100D;

            case BOOTS ->
                    ToolsArmorConfig.DRAGONLORD_BOOTS_MAX_HEALTH_BONUS.get() / 100D;

            default -> 0;
        };
    }


    private ResourceLocation maxHealthId() {

        return switch (getType()) {

            case HELMET -> HELMET_MAX_HEALTH_ID;
            case CHESTPLATE -> CHESTPLATE_MAX_HEALTH_ID;
            case LEGGINGS -> LEGGINGS_MAX_HEALTH_ID;
            case BOOTS -> BOOTS_MAX_HEALTH_ID;

            default -> id("dragonlord_health");
        };
    }


    private ResourceLocation fireResistanceId() {

        return switch (getType()) {

            case HELMET -> HELMET_FIRE_RESISTANCE_ID;
            case CHESTPLATE -> CHESTPLATE_FIRE_RESISTANCE_ID;
            case LEGGINGS -> LEGGINGS_FIRE_RESISTANCE_ID;
            case BOOTS -> BOOTS_FIRE_RESISTANCE_ID;

            default -> id("dragonlord_fire_resistance");
        };
    }


    private ResourceLocation blastResistanceId() {

        return switch (getType()) {

            case HELMET -> HELMET_BLAST_RESISTANCE_ID;
            case CHESTPLATE -> CHESTPLATE_BLAST_RESISTANCE_ID;
            case LEGGINGS -> LEGGINGS_BLAST_RESISTANCE_ID;
            case BOOTS -> BOOTS_BLAST_RESISTANCE_ID;

            default -> id("dragonlord_blast_resistance");
        };
    }
    @Override
    public int getDefense() {
        return (int) Math.round(configuredDefense());
    }


    @Override
    public float getToughness() {
        return (float) ToolsArmorConfig.DRAGONLORD_TOUGHNESS.get();
    }


    @Override
    @OnlyIn(Dist.CLIENT)
    public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull List<Component> tooltip,
            @NotNull TooltipFlag flag
    ) {

        super.appendHoverText(stack, context, tooltip, flag);


        tooltip.add(Component.empty());

        tooltip.add(
                Component.translatable(
                                "item.saintsdragons.dragonlord_armor.tooltip.double_jump.title"
                        )
                        .withStyle(ChatFormatting.GOLD)
        );

        tooltip.add(
                Component.translatable(
                                "item.saintsdragons.dragonlord_armor.tooltip.double_jump.description"
                        )
                        .withStyle(ChatFormatting.GRAY)
        );


        tooltip.add(Component.empty());


        tooltip.add(
                Component.translatable(
                                "item.saintsdragons.dragonlord_armor.tooltip.dragonfall.title"
                        )
                        .withStyle(ChatFormatting.GOLD)
        );

        tooltip.add(
                Component.translatable(
                                "item.saintsdragons.dragonlord_armor.tooltip.dragonfall.description"
                        )
                        .withStyle(ChatFormatting.GRAY)
        );


        tooltip.add(Component.empty());


        tooltip.add(
                Component.translatable(
                                "item.saintsdragons.dragonlord_armor.tooltip.aerial_dominion.title"
                        )
                        .withStyle(ChatFormatting.GOLD)
        );

        tooltip.add(
                Component.translatable(
                                "item.saintsdragons.dragonlord_armor.tooltip.aerial_dominion.enter"
                        )
                        .withStyle(ChatFormatting.GRAY)
        );

        tooltip.add(
                Component.translatable(
                                "item.saintsdragons.dragonlord_armor.tooltip.aerial_dominion.boost"
                        )
                        .withStyle(ChatFormatting.GRAY)
        );
    }


    @Override
    public void registerControllers(
            AnimatableManager.ControllerRegistrar controllers
    ) {

        AnimationController<DragonlordArmorItem> flightController =
                new AnimationController<>(
                        this,
                        FLIGHT_CONTROLLER,
                        3,
                        state -> {

                            Entity entity =
                                    state.getData(DataTickets.ENTITY);


                            if (!(entity instanceof LivingEntity living)
                                    || !living.isFallFlying()
                                    || !DragonlordArmorSetBonus.isWearingFullSet(living)) {

                                return PlayState.STOP;
                            }


                            state.setAndContinue(GLIDE);

                            return PlayState.CONTINUE;
                        }
                );


        flightController.triggerableAnim(
                FLAP_TRIGGER,
                FLAP
        );


        controllers.add(flightController);
    }


    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }


    @OnlyIn(Dist.CLIENT)
    public IClientItemExtensions getClientExtensions() {
        return new IClientItemExtensions() {

            @Override
            public net.minecraft.client.model.HumanoidModel<?> getHumanoidArmorModel(
                    LivingEntity entity,
                    ItemStack stack,
                    EquipmentSlot slot,
                    net.minecraft.client.model.HumanoidModel<?> original
            ) {
                return getArmorModel(entity, stack, slot, original);
            }
        };
    }


    @OnlyIn(Dist.CLIENT)
    private net.minecraft.client.model.HumanoidModel<?> getArmorModel(
            LivingEntity entity,
            ItemStack stack,
            EquipmentSlot slot,
            net.minecraft.client.model.HumanoidModel<?> original
    ) {
        try {
            Class<?> provider =
                    Class.forName(
                            "com.strawberry.saintsdragons.client.renderer.armor.DragonlordArmorRenderProvider"
                    );

            return (net.minecraft.client.model.HumanoidModel<?>) provider
                    .getMethod(
                            "getHumanoidArmorModel",
                            LivingEntity.class,
                            ItemStack.class,
                            EquipmentSlot.class,
                            net.minecraft.client.model.HumanoidModel.class
                    )
                    .invoke(
                            null,
                            entity,
                            stack,
                            slot,
                            original
                    );

        } catch (Exception ignored) {
            return original;
        }
    }
}