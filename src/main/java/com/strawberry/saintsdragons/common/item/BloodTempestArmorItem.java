package com.strawberry.saintsdragons.common.item;

import com.google.common.collect.Multimap;
import com.strawberry.saintsdragons.client.renderer.armor.BloodTempestRenderProvider;
import com.strawberry.saintsdragons.common.config.ToolsArmorConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static net.minecraft.world.item.ArmorItem.Type.*;

public class BloodTempestArmorItem extends ArmorItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final Supplier<Object> renderProvider = this::createFabricRenderProvider;

    public BloodTempestArmorItem(Holder<ArmorMaterial> armorMaterial, Type type, Properties properties) {
        super(armorMaterial, type, properties);
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        ItemAttributeModifiers.Builder builder =
                ItemAttributeModifiers.builder();

        EquipmentSlotGroup group =
                EquipmentSlotGroup.bySlot(getType().getSlot());

        ResourceLocation id =
                ResourceLocation.fromNamespaceAndPath(
                        "saintsdragons",
                        "blood_tempest_armor"
                );

        builder.add(
                Attributes.ARMOR,
                new AttributeModifier(
                        id,
                        configuredDefense(),
                        AttributeModifier.Operation.ADD_VALUE
                ),
                group
        );

        builder.add(
                Attributes.ARMOR_TOUGHNESS,
                new AttributeModifier(
                        id,
                        ToolsArmorConfig.BLOOD_TEMPEST_TOUGHNESS.get(),
                        AttributeModifier.Operation.ADD_VALUE
                ),
                group
        );

        double knockback =
                ToolsArmorConfig.BLOOD_TEMPEST_KNOCKBACK_RESISTANCE.get();

        if (knockback > 0) {
            builder.add(
                    Attributes.KNOCKBACK_RESISTANCE,
                    new AttributeModifier(
                            id,
                            knockback,
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    group
            );
        }

        return builder.build();
    }

    @Override
    public int getDefense() {
        return (int) Math.round(configuredDefense());
    }

    @Override
    public float getToughness() {
        return (float) ToolsArmorConfig.BLOOD_TEMPEST_TOUGHNESS.get();
    }

    private double configuredDefense() {
        return switch (getType()) {
            case HELMET -> ToolsArmorConfig.BLOOD_TEMPEST_HELMET_ARMOR.get();
            case CHESTPLATE -> ToolsArmorConfig.BLOOD_TEMPEST_CHESTPLATE_ARMOR.get();
            case LEGGINGS -> ToolsArmorConfig.BLOOD_TEMPEST_LEGGINGS_ARMOR.get();
            case BOOTS -> ToolsArmorConfig.BLOOD_TEMPEST_BOOTS_ARMOR.get();
            default -> throw new IllegalStateException("Unexpected value: " + getType());
        };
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
        tooltip.add(Component.empty()
                .append(Component.translatable("item.saintsdragons.blood_tempest_armor.tooltip.title")
                        .withStyle(ChatFormatting.DARK_RED))
                .append(Component.literal(" "))
                .append(Component.translatable("item.saintsdragons.blood_tempest_armor.tooltip.full_set")
                        .withStyle(ChatFormatting.GRAY)));
        tooltip.add(Component.translatable("item.saintsdragons.blood_tempest_armor.tooltip.description")
                .withStyle(ChatFormatting.GRAY));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

//    @Override
//    public void createRenderer(Consumer<Object> consumer) {
//        Object provider = createFabricRenderProvider();
//        if (provider != null) {
//            consumer.accept(provider);
//        }
//    }

    @Override
    public Supplier<Object> getRenderProvider() {
        return renderProvider;
    }

    private Object createFabricRenderProvider() {
        try {
            Class<?> renderProviderClass = Class.forName("software.bernie.geckolib.animatable.client.RenderProvider");
            return Proxy.newProxyInstance(
                    BloodTempestArmorItem.class.getClassLoader(),
                    new Class<?>[]{renderProviderClass},
                    (proxyInstance, method, args) -> {
                        if ("getHumanoidArmorModel".equals(method.getName()) || "getGenericArmorModel".equals(method.getName())) {
                            return getHumanoidArmorModel(args);
                        }
                        return null;
                    });
        } catch (ClassNotFoundException ignored) {
            return null;
        }
    }
    
//    @Override
//    @OnlyIn(Dist.CLIENT)
//    public void initializeClient(
//            java.util.function.Consumer<net.neoforged.neoforge.client.extensions.common.IClientItemExtensions> consumer
//    ) {
//        consumer.accept(new net.neoforged.neoforge.client.extensions.common.IClientItemExtensions() {
//
//            @Override
//            public net.minecraft.client.model.HumanoidModel<?> getHumanoidArmorModel(
//                    LivingEntity entity,
//                    ItemStack stack,
//                    EquipmentSlot slot,
//                    net.minecraft.client.model.HumanoidModel<?> original
//            ) {
//                return BloodTempestRenderProvider.getHumanoidArmorModel(
//                        entity,
//                        stack,
//                        slot,
//                        original
//                );
//            }
//        });
//    }

    private Object getHumanoidArmorModel(Object[] args) {
        if (args == null || args.length < 4) {
            return null;
        }
        try {
            Class<?> provider = Class.forName("com.strawberry.saintsdragons.client.renderer.armor.BloodTempestRenderProvider");
            return provider.getMethod("getHumanoidArmorModel", Object.class, Object.class, Object.class, Object.class)
                    .invoke(null, args[0], args[1], args[2], args[3]);
        } catch (ReflectiveOperationException ignored) {
            return args[3];
        }
    }

    private static Object defaultForgeExtensionValue(Class<?> returnType) {
        if (returnType == Boolean.TYPE) {
            return false;
        }
        if (returnType == Byte.TYPE) {
            return (byte) 0;
        }
        if (returnType == Short.TYPE) {
            return (short) 0;
        }
        if (returnType == Integer.TYPE) {
            return 0;
        }
        if (returnType == Long.TYPE) {
            return 0L;
        }
        if (returnType == Float.TYPE) {
            return 0.0F;
        }
        if (returnType == Double.TYPE) {
            return 0.0D;
        }
        if (returnType == Character.TYPE) {
            return '\0';
        }
        return null;
    }
}
