package com.allthemodium.tools;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.Unbreakable;

@Mod(AllthemodiumTools.MODID)
public class AllthemodiumTools {
    public static final String MODID = "allthemodium_tools";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Tier definitions matching Allthemodium, Vibranium, and Unobtainium pickaxes
    public static final Tier ALLTHEMODIUM_PAXEL_TIER = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            9999, // High durability value (indestructible handled by Unbreakable component)
            15.0F, // Speed
            14.0F, // Attack damage bonus (+1 base player = 15 total)
            20, // Enchantability
            () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse("allthemodium:allthemodium_ingot")))
    );

    public static final Tier VIBRANIUM_PAXEL_TIER = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            9999,
            16.0F,
            29.0F,
            25,
            () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse("allthemodium:vibranium_ingot")))
    );

    public static final Tier UNOBTAINIUM_PAXEL_TIER = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            9999,
            18.0F,
            41.0F,
            30,
            () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse("allthemodium:unobtainium_ingot")))
    );

    // Paxels registration
    public static final DeferredItem<PaxelItem> ALLTHEMODIUM_PAXEL = ITEMS.register("allthemodium_paxel",
            () -> new PaxelItem(ALLTHEMODIUM_PAXEL_TIER, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ALLTHEMODIUM_PAXEL_TIER, 0.0F, -1.0F)) // 15 Attack Damage, 3.0 Attack Speed
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(true)) // Makes the item indestructible
            )
    );

    public static final DeferredItem<PaxelItem> VIBRANIUM_PAXEL = ITEMS.register("vibranium_paxel",
            () -> new PaxelItem(VIBRANIUM_PAXEL_TIER, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(VIBRANIUM_PAXEL_TIER, 0.0F, -0.8F)) // 30 Attack Damage, 3.2 Attack Speed
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(true))
            )
    );

    public static final DeferredItem<PaxelItem> UNOBTAINIUM_PAXEL = ITEMS.register("unobtainium_paxel",
            () -> new PaxelItem(UNOBTAINIUM_PAXEL_TIER, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(UNOBTAINIUM_PAXEL_TIER, 0.0F, -0.6F)) // 42 Attack Damage, 3.4 Attack Speed
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(true))
            )
    );

    // Custom Creative Mode Tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ATM_PAXELS_TAB = CREATIVE_MODE_TABS.register("atm_paxels_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.allthemodium_tools"))
                    .icon(() -> new ItemStack(ALLTHEMODIUM_PAXEL.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ALLTHEMODIUM_PAXEL.get());
                        output.accept(VIBRANIUM_PAXEL.get());
                        output.accept(UNOBTAINIUM_PAXEL.get());
                    })
                    .build()
    );

    public AllthemodiumTools(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        TinkersCompat.register(modEventBus);
    }
}
