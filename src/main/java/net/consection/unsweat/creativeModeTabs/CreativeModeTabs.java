package net.consection.unsweat.creativeModeTabs;

import net.consection.unsweat.UnsweatHeat;
import net.consection.unsweat.block.ModBlocks;
import net.consection.unsweat.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class CreativeModeTabs {

    // copy this block if you want to build more tabs for the mod
    public static final CreativeModeTab UNSWEAT_HEAT_ITEMS = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(UnsweatHeat.MOD_ID, "unsweat_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.PEAT))
                    .title(Component.translatable("creativemodetab.unsweatheat.items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PEAT);
                        output.accept(ModItems.COLLUMINIUM);
                        output.accept(ModItems.FOOLS_GOLD);
                        output.accept(ModItems.BUTTER);
                        output.accept(ModItems.CHEESE);
                        output.accept(ModItems.CHEESECAKE);
                        output.accept(ModItems.FLOUR);
                        output.accept(ModItems.FORK);
                        output.accept(ModItems.COLLUMINIUM_PICKAXE);
                        output.accept(ModItems.COLLUMINIUM_AXE);
                        output.accept(ModItems.COLLUMINIUM_SHOVEL);
                        output.accept(ModItems.COLLUMINIUM_HOE);
                        // add more items appropriately
                    })


                    .build());

    public static final CreativeModeTab UNSWEAT_HEAT_BLOCKS = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(UnsweatHeat.MOD_ID, "unsweat_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.COMPACTED_PEAT))
                    .title(Component.translatable("creativemodetab.unsweatheat.blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.COMPACTED_PEAT);
                        // add more items appropriately
                    })


                    .build());
    public static void registerCreativeModeTabs() {

    }
}
