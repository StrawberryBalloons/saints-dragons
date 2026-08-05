package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.item.*;
import com.strawberry.saintsdragons.common.item.dragonfood.HeartyDragonMealItem;
import com.strawberry.saintsdragons.common.item.tools.DragonheartWeaponTier;
import com.strawberry.saintsdragons.common.item.tools.ConfiguredWorldrootItems;
import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.platform.RegistryHelper;
import com.strawberry.saintsdragons.platform.Services;
import com.strawberry.saintsdragons.server.entity.dragons.Mossback;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.*;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.function.Supplier;

public class ModItems {

    public static final DeferredHolder<Item, Item> RAEVYX_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("raevyx_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.RAEVYX.get(),
                            0x000000, 0x8B0000,
                            new Item.Properties()
                    ));

//    public static final DeferredHolder<Item, Item>  STEGONAUT_SPAWN_EGG =
//            SaintsDragonsCommon.ITEMS.register("stegonaut_spawn_egg",
//                    () -> new SpawnEggItem(
//                            ModEntities.STEGONAUT,
//                            0x9E8B70, 0x7148AC,
//                            new Item.Properties()
//                    ));
    public static final DeferredHolder<Item, Item>  STEGONAUT_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("stegonaut_spawn_egg",
                    () -> new SpawnEggItem(ModEntities.STEGONAUT.get(), 0x9E8B70, 0x7148AC, new Item.Properties()));

    public static final DeferredHolder<Item, Item>  CINDERVANE_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("cindervane_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.CINDERVANE.get(),
                            0xF88017, 0x414F49,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  VARASUCHUS_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("varasuchus_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.VARASUCHUS.get(),
                            0x849B59, 0xE8CE74,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  IGNIVORUS_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("ignivorus_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.IGNIVORUS.get(),
                            0x0A0A0A, 0x5A5A5A,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  VOLITANS_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("volitans_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.VOLITANS.get(),
                            0x2E6B7A, 0x9AD0D9,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  NULLJAW_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("nulljaw_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.NULLJAW.get(),
                            0x121118, 0x7E8BA6,
                            new Item.Properties()
                    ));
    public static final DeferredHolder<Item, Item>  ATROXIIA_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("atroxiia_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.ATROXIIA.get(),
                            0xFFFFFF, 0x808080,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  MOOP_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("moop_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.MOOP.get(),
                            0x8CC7C8, 0xF2E5B8,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  MOSSBACK_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("mossback_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.MOSSBACK.get(),
                            0x4F6F3A, 0xB7C46A,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  LATCHER_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("latcher_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.LATCHER.get(),
                            0x000000, 0xFFFFFF,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  WINGED_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("winged_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.WINGED.get(),
                            0x000000, 0xFFFFFF,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  WHETTLED_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("whettled_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.WHETTLED.get(),
                            0x000000, 0xFFFFFF,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  DRACONIAN_SWARM_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("draconian_swarm_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.LATCHER.get(),
                            0x000000, 0xFFFFFF,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  DRACONIAN_FLESH =
            SaintsDragonsCommon.ITEMS.register("draconian_flesh", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGON_SEAL_STONE =
            SaintsDragonsCommon.ITEMS.register("dragon_seal_stone", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGON_BINDER_CORE =
            SaintsDragonsCommon.ITEMS.register("dragon_binder_core", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  RAW_WORLDROOT =
            SaintsDragonsCommon.ITEMS.register("raw_worldroot", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGONHEART_CHUNK =
            SaintsDragonsCommon.ITEMS.register("dragonheart_chunk", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGONHEART_ALLOY =
            SaintsDragonsCommon.ITEMS.register("dragonheart_alloy", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  WORLDROOT_INGOT =
            SaintsDragonsCommon.ITEMS.register("worldroot_ingot", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  WORLDROOT_SWORD =
            SaintsDragonsCommon.ITEMS.register("worldroot_sword",
                    () -> new ConfiguredWorldrootItems.Sword(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  BLOOD_TEMPEST_KATANA =
            SaintsDragonsCommon.ITEMS.register("blood_tempest_katana",
                    () -> new SwordItem(
                            DragonheartWeaponTier.CHUNK,
                            new Item.Properties().rarity(Rarity.RARE)));

    public static final DeferredHolder<Item, Item>  DRAGONLORD_SWORD =
            SaintsDragonsCommon.ITEMS.register("dragonlord_sword",
                    () -> new SwordItem(
                            DragonheartWeaponTier.ALLOY,
                            new Item.Properties().rarity(Rarity.EPIC).fireResistant()));

    public static final DeferredHolder<Item, Item>  WORLDROOT_PICKAXE =
            SaintsDragonsCommon.ITEMS.register("worldroot_pickaxe",
                    () -> new ConfiguredWorldrootItems.Pickaxe(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  WORLDROOT_AXE =
            SaintsDragonsCommon.ITEMS.register("worldroot_axe",
                    () -> new ConfiguredWorldrootItems.Axe(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  WORLDROOT_SHOVEL =
            SaintsDragonsCommon.ITEMS.register("worldroot_shovel",
                    () -> new ConfiguredWorldrootItems.Shovel(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  WORLDROOT_HOE =
            SaintsDragonsCommon.ITEMS.register("worldroot_hoe",
                    () -> new ConfiguredWorldrootItems.Hoe(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  IVY_THE_MERCHANT_SPAWN_EGG =
            SaintsDragonsCommon.ITEMS.register("ivy_the_merchant_spawn_egg",
                    () -> new SpawnEggItem(
                            ModEntities.IVY_THE_DRAGON_MERCHANT.get(),
                            0x6B5B4B, 0xC2A27A,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  IVY_OCTOPUS_PLUSHIE =
            SaintsDragonsCommon.ITEMS.register("ivy_octopus_plushie",
                    () -> new IvyOctopusPlushieItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .rarity(Rarity.RARE)
                    ));

    // Block Items
    public static final DeferredHolder<Item, Item>  DRACONIAN_PELLUCIDA =
            SaintsDragonsCommon.ITEMS.register("draconian_pellucida",
                    () -> new BlockItem(ModBlocks.DRACONIAN_PELLUCIDA.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRACONIAN_NUCLEUS =
            SaintsDragonsCommon.ITEMS.register("draconian_nucleus",
                    () -> new BlockItem(ModBlocks.DRACONIAN_NUCLEUS.get(), new Item.Properties()));

//    public static final DeferredHolder<Item, Item>  DRACONIC_CRUCIBLE =
//            SaintsDragonsCommon.ITEMS.register("draconic_crucible",
//                    () -> new BlockItem(ModBlocks.DRACONIC_CRUCIBLE.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGONHEART_ORE =
            SaintsDragonsCommon.ITEMS.register("dragonheart_ore",
                    () -> new BlockItem(ModBlocks.DRAGONHEART_ORE.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGONHEART_ALLOY_BLOCK =
            SaintsDragonsCommon.ITEMS.register("dragonheart_alloy_block",
                    () -> new BlockItem(ModBlocks.DRAGONHEART_ALLOY_BLOCK.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGONHEART_BLOCK =
            SaintsDragonsCommon.ITEMS.register("dragonheart_block",
                    () -> new BlockItem(ModBlocks.DRAGONHEART_BLOCK.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DEEPSLATE_WORLDROOT_ORE =
            SaintsDragonsCommon.ITEMS.register("deepslate_worldroot_ore",
                    () -> new BlockItem(ModBlocks.DEEPSLATE_WORLDROOT_ORE.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  WORLDROOT_BLOCK =
            SaintsDragonsCommon.ITEMS.register("worldroot_block",
                    () -> new BlockItem(ModBlocks.WORLDROOT_BLOCK.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  RAW_WORLDROOT_BLOCK =
            SaintsDragonsCommon.ITEMS.register("raw_worldroot_block",
                    () -> new BlockItem(ModBlocks.RAW_WORLDROOT_BLOCK.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  IGNIVORUS_INCUBATOR_BLOCK =
            SaintsDragonsCommon.ITEMS.register("ignivorus_incubator_block",
                    () -> new BlockItem(ModBlocks.IGNIVORUS_INCUBATOR_BLOCK.get(), new Item.Properties()));

    public static final DeferredHolder<Item, Item>  RAEVYX_EGG =
            SaintsDragonsCommon.ITEMS.register("raevyx_egg",
                    () -> new BlockItem(ModBlocks.RAEVYX_EGG.get(),
                            new Item.Properties()));

    public static final DeferredHolder<Item, Item>  IGNIVORUS_EGG =
            SaintsDragonsCommon.ITEMS.register("ignivorus_egg",
                    () -> new BlockItem(ModBlocks.IGNIVORUS_EGG.get(),
                            new Item.Properties()));

    public static final DeferredHolder<Item, Item>  CINDERVANE_EGG =
            SaintsDragonsCommon.ITEMS.register("cindervane_egg",
                    () -> new BlockItem(ModBlocks.CINDERVANE_EGG.get(),
                            new Item.Properties()));

    public static final DeferredHolder<Item, Item>  VARASUCHUS_EGG =
            SaintsDragonsCommon.ITEMS.register("varasuchus_egg",
                    () -> new BlockItem(ModBlocks.VARASUCHUS_EGG.get(),
                            new Item.Properties()));

    public static final DeferredHolder<Item, Item>  STEGONAUT_EGG =
            SaintsDragonsCommon.ITEMS.register("stegonaut_egg",
                    () -> new BlockItem(ModBlocks.STEGONAUT_EGG.get(),
                            new Item.Properties()));

    public static final DeferredHolder<Item, Item>  VOLITANS_EGG =
            SaintsDragonsCommon.ITEMS.register("volitans_egg",
                    () -> new BlockItem(ModBlocks.VOLITANS_EGG.get(),
                            new Item.Properties()));

    public static final DeferredHolder<Item, Item>  ATROXIIA_EGG =
            SaintsDragonsCommon.ITEMS.register("atroxiia_egg",
                    () -> new BlockItem(ModBlocks.ATROXIIA_EGG.get(),
                            new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRACONIC_CODEX =
            SaintsDragonsCommon.ITEMS.register("draconic_codex",
                    () -> new DragonAllyBookItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

    //it's unused but important
    public static final DeferredHolder<Item, Item>  DRAGON_ENCOUNTER_ICON =
            SaintsDragonsCommon.ITEMS.register("dragon_encounter_icon",
                    () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRACONIAN_NUCLEUS_PARTICLE_ICON =
            SaintsDragonsCommon.ITEMS.register("draconian_nucleus_particle_icon",
                    () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGON_BINDER_ICON =
            SaintsDragonsCommon.ITEMS.register("dragon_binder_icon",
                    () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGON_SCALE_ICON =
            SaintsDragonsCommon.ITEMS.register("dragon_scale_icon",
                    () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  WATER_SPLASH_ICON =
            SaintsDragonsCommon.ITEMS.register("water_splash_icon",
                    () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  BLOOD_TEMPEST_ARMOR_SET_ICON =
            SaintsDragonsCommon.ITEMS.register("blood_tempest_armor_set_icon",
                    () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGONLORD_ARMOR_SET_ICON =
            SaintsDragonsCommon.ITEMS.register("dragonlord_armor_set_icon",
                    () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item>  DRAGON_BRUSH =
            SaintsDragonsCommon.ITEMS.register("dragon_brush",
                    () -> new DragonBrushItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(256)
                    ));
    //end

    public static final DeferredHolder<Item, Item>  GOLDEN_DRAGON_BRUSH =
            SaintsDragonsCommon.ITEMS.register("golden_dragon_brush",
                    () -> new DragonBrushItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(256)
                    ));

    public static final DeferredHolder<Item, Item>  SCALE_PLUCKER =
            SaintsDragonsCommon.ITEMS.register("scale_plucker",
                    () -> new Item(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(64)
                    ));

    public static final DeferredHolder<Item, Item>  RAW_MOOP =
            SaintsDragonsCommon.ITEMS.register("raw_moop",
                    () -> new Item(
                            new Item.Properties()
                                    .food(new FoodProperties.Builder()
                                            .nutrition(2)
                                            .saturationModifier(0.1F)
                                            .build())
                    ));

    public static final DeferredHolder<Item, Item>  COOKED_MOOP =
            SaintsDragonsCommon.ITEMS.register("cooked_moop",
                    () -> new Item(
                            new Item.Properties()
                                    .food(new FoodProperties.Builder()
                                            .nutrition(5)
                                            .saturationModifier(0.6F)
                                            .build())
                    ));

    public static final DeferredHolder<Item, Item>  BUCKET_OF_MOOP =
            SaintsDragonsCommon.ITEMS.register("bucket_of_moop",
                    () -> new MobBucketItem(
                            ModEntities.MOOP.get(),
                            Fluids.WATER,
                            SoundEvents.BUCKET_EMPTY_FISH,
                            new Item.Properties()
                                    .stacksTo(1)
                    ));

    public static final DeferredHolder<Item, Item>  MOSSBACK =
            SaintsDragonsCommon.ITEMS.register("mossback",
                    () -> new MossbackItem(
                            new Item.Properties()
                                    .stacksTo(16)
                    ));

    public static final DeferredHolder<Item, Item>  RAW_MOSSBACK =
            SaintsDragonsCommon.ITEMS.register("raw_mossback",
                    () -> new Item(
                            new Item.Properties()
                                    .food(new FoodProperties.Builder()
                                            .nutrition(4)
                                            .saturationModifier(0.3F)
                                            .effect(Mossback.createToxinEffect(MobEffects.POISON), 1.0F)
                                            .effect(Mossback.createToxinEffect(MobEffects.CONFUSION), 1.0F)
                                            .effect(Mossback.createToxinEffect(MobEffects.BLINDNESS), 1.0F)
                                            .build())
                    ));

    public static final DeferredHolder<Item, Item>  COOKED_MOSSBACK =
            SaintsDragonsCommon.ITEMS.register("cooked_mossback",
                    () -> new Item(
                            new Item.Properties()
                                    .food(new FoodProperties.Builder()
                                            .nutrition(8)
                                            .saturationModifier(0.5F)
                                            .build())
                    ));

    public static final DeferredHolder<Item, Item>  RAEVYX_SCALE =
            SaintsDragonsCommon.ITEMS.register("raevyx_scale",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  RAEVYX_WING_HIDE =
            SaintsDragonsCommon.ITEMS.register("raevyx_wing_hide",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  RAEVYX_WINGTALON =
            SaintsDragonsCommon.ITEMS.register("raevyx_wingtalon",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  CINDERVANE_SCALE =
            SaintsDragonsCommon.ITEMS.register("cindervane_scale",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  SEARING_COAL =
            SaintsDragonsCommon.ITEMS.register("searing_coal",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  ANCIENT_DRAGONITE_FRAGMENT =
            SaintsDragonsCommon.ITEMS.register("ancient_dragonite_fragment",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  IGNIVORUS_SCALE =
            SaintsDragonsCommon.ITEMS.register("ignivorus_scale",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  IGNIVORUS_WING_HIDE =
            SaintsDragonsCommon.ITEMS.register("ignivorus_wing_hide",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  IGNIVORUS_HEART =
            SaintsDragonsCommon.ITEMS.register("ignivorus_heart",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  IGNIVORUS_TOOTH =
            SaintsDragonsCommon.ITEMS.register("ignivorus_tooth",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  VARASUCHUS_SCALE =
            SaintsDragonsCommon.ITEMS.register("varasuchus_scale",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  VOLITANS_SCALE =
            SaintsDragonsCommon.ITEMS.register("volitans_scale",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  VOLITANS_SPINE =
            SaintsDragonsCommon.ITEMS.register("volitans_spine",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  ARROW_OF_VENOM =
            SaintsDragonsCommon.ITEMS.register("arrow_of_venom",
                    () -> new ArrowOfVenomItem(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  STEGONAUT_SCALE =
            SaintsDragonsCommon.ITEMS.register("stegonaut_scale",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  ATROXIIA_SCALE =
            SaintsDragonsCommon.ITEMS.register("atroxiia_scale",
                    () -> new Item(
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item>  STEGONAUT_BINDER =
            SaintsDragonsCommon.ITEMS.register("stegonaut_binder",
                    () -> new StegonautBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

    public static final DeferredHolder<Item, Item>  ATROXIIA_BINDER =
            SaintsDragonsCommon.ITEMS.register("atroxiia_binder",
                    () -> new AtroxiiaBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

    public static final DeferredHolder<Item, Item>  RAEVYX_BINDER =
            SaintsDragonsCommon.ITEMS.register("raevyx_binder",
                    () -> new RaevyxBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

    public static final DeferredHolder<Item, Item>  CINDERVANE_BINDER =
            SaintsDragonsCommon.ITEMS.register("cindervane_binder",
                    () -> new CindervaneBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

    public static final DeferredHolder<Item, Item>  VARASUCHUS_BINDER =
            SaintsDragonsCommon.ITEMS.register("varasuchus_binder",
                    () -> new VarasuchusBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));
    public static final DeferredHolder<Item, Item>  IGNIVORUS_BINDER =
            SaintsDragonsCommon.ITEMS.register("ignivorus_binder",
                    () -> new IgnivorusBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));
    public static final DeferredHolder<Item, Item>  VOLITANS_BINDER =
            SaintsDragonsCommon.ITEMS.register("volitans_binder",
                    () -> new VolitansBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

    public static final DeferredHolder<Item, Item>  NULLJAW_BINDER =
            SaintsDragonsCommon.ITEMS.register("nulljaw_binder",
                    () -> new NulljawBinderItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

    public static final DeferredHolder<Item, Item>  HEARTY_DRAGON_MEAL =
            SaintsDragonsCommon.ITEMS.register("hearty_dragon_meal",
                    () -> new HeartyDragonMealItem(
                            new Item.Properties()
                                    .stacksTo(16)
                                    .food(new FoodProperties.Builder()
                                            .nutrition(10)
                                            .saturationModifier(1.2f)
                                            .build())
                    ));
    public static final DeferredHolder<Item, Item>  DRACONIAN_CONTROLLER =
            SaintsDragonsCommon.ITEMS.register("draconian_controller",
                    () -> new DraconianControllerItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(0)
                    ));

//    public static final DeferredHolder<Item, Item>  BLEEDING_BOLT_MUSIC_DISC =
//            SaintsDragonsCommon.ITEMS.register("bleeding_bolt_music_disc",
//                    () -> new Record(
//                            1,
//                            ModSounds.BLEEDING_BOLT.get(),
//                            new Item.Properties()
//                                    .stacksTo(1)
//                                    .rarity(Rarity.RARE),
//                            20 * 104
//                    ));

    public static boolean isDragonBrush(ItemStack stack) {
        return stack.is(ModTags.Items.DRAGON_BRUSHES);
    }

    public static boolean isScalePlucker(ItemStack stack) {
        return stack.is(SCALE_PLUCKER.get());
    }

    public static void register() {
        ModArmors.init();
        ModPotionItems.init();
//        SaintsDragonsCommon.ITEMS.register(this);
    }
}
