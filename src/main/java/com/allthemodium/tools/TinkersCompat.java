package com.allthemodium.tools;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import slimeknights.tconstruct.library.tools.definition.ToolDefinition;
import slimeknights.tconstruct.library.tools.item.ModifiableItem;
import slimeknights.tconstruct.library.tools.part.PartCastItem;
import slimeknights.tconstruct.library.tools.part.ToolPartItem;
import slimeknights.tconstruct.tools.stats.HeadMaterialStats;

public class TinkersCompat {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AllthemodiumTools.MODID);

    public static final DeferredItem<ToolPartItem> PAXEL_HEAD = ITEMS.register("paxel_head",
            () -> new ToolPartItem(new Item.Properties(), HeadMaterialStats.ID)
    );

    public static final DeferredItem<ModifiableItem> TINKERS_PAXEL = ITEMS.register("paxel",
            () -> new ModifiableItem(new Item.Properties().stacksTo(1), ToolDefinition.create(ResourceLocation.fromNamespaceAndPath(AllthemodiumTools.MODID, "paxel")))
    );

    public static final DeferredItem<PartCastItem> PAXEL_HEAD_CAST = ITEMS.register("paxel_head_gold_cast",
            () -> new PartCastItem(new Item.Properties(), PAXEL_HEAD)
    );

    public static void register(IEventBus modEventBus) {
        if (ModList.get().isLoaded("tconstruct")) {
            ITEMS.register(modEventBus);
            modEventBus.addListener(TinkersCompat::addCreativeTabItems);
        }
    }

    private static void addCreativeTabItems(BuildCreativeModeTabContentsEvent event) {
        String tabId = event.getTabKey().location().toString();
        if (tabId.equals("allthemodium_tools:atm_paxels_tab")) {
            // Show all TC paxel items in our own creative tab
            event.accept(TINKERS_PAXEL.get());
            event.accept(PAXEL_HEAD.get());
            event.accept(PAXEL_HEAD_CAST.get());
        } else if (tabId.equals("tconstruct:tools")) {
            event.accept(TINKERS_PAXEL.get());
        } else if (tabId.equals("tconstruct:tool_parts")) {
            event.accept(PAXEL_HEAD.get());
        } else if (tabId.equals("tconstruct:smeltery")) {
            event.accept(PAXEL_HEAD_CAST.get());
        }
    }
}
