package net.consection.unsweat.item;

import net.consection.unsweat.UnsweatHeat;
import net.consection.unsweat.food.ModFoodItems;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

import com.sun.jna.platform.win32.WinCrypt.CERT_PUBLIC_KEY_INFO;

public class ModItems {

    public static final TagKey<Block> INCORRECT_FOR_UNSWEAT_TOOLS = TagKey.create(Registries.BLOCK, UnsweatHeat.id("incorrect_for_unsweat_tool"));
    public static final TagKey<Item> REPAIRS_UNSWEAT_ITEMS = TagKey.create(BuiltInRegistries.ITEM.key(), UnsweatHeat.id("repairs_unsweat_tool"));

    public static ToolMaterial FORK_TOOL = new ToolMaterial(
            INCORRECT_FOR_UNSWEAT_TOOLS,
            6942,
            4F,
            9204195F,
            97,
            REPAIRS_UNSWEAT_ITEMS
    );
    
    public static ToolMaterial COLLUMINIUM_TOOL = new ToolMaterial(
    		INCORRECT_FOR_UNSWEAT_TOOLS,
    		4096,
    		12.0F,
    		3.0F,
    		22,
    		REPAIRS_UNSWEAT_ITEMS
    		);

    public static final Item PEAT = registerItem("peat", Item::new);
    public static final Item BUTTER = registerItem("butter", properties -> new Item(properties
            .food(ModFoodItems.BUTTER, ModFoodItems.BUTTER_CONSUMABLE)));
    public static final Item COLLUMINIUM = registerItem("colluminium", Item::new);
    public static final Item FOOLS_GOLD = registerItem("fools_gold", Item::new);

    public static final Item CHEESE = registerItem("cheese", Item::new);
    public static final Item FLOUR = registerItem("flour", Item::new);
    public static final Item CHEESECAKE = registerItem("cheesecake", properties -> new Item(properties.food(ModFoodItems.CHEESECAKE, ModFoodItems.CHEESECAKE_CONSUMABLE)));
//    public static final Item FORK = registerItem("fork", Item::new);
    public static final Item FORK = registerItem(
            "fork",
        properties -> new Item(properties.sword(FORK_TOOL, 1f, -2.4f))
        );
    
    public static final Item COLLUMINIUM_PICKAXE = registerItem("colluminium_pickaxe", properties -> new Item(properties.pickaxe(COLLUMINIUM_TOOL, 4.0f, 32.0f)));
    public static final Item COLLUMINIUM_AXE = registerItem("colluminium_axe", properties -> new Item(properties.axe(COLLUMINIUM_TOOL, 16.0f, 32.0f)));
    public static final Item COLLUMINIUM_HOE = registerItem("colluminium_hoe", properties -> new Item(properties.hoe(COLLUMINIUM_TOOL, 4.0f, 32.0f)));
    public static final Item COLLUMINIUM_SHOVEL = registerItem("colluminium_shovel", properties -> new Item(properties.shovel(COLLUMINIUM_TOOL, 4.0f, 32.0f)));
    public static Item registerItem(String name, Function<Item.Properties, Item> function) { // register items function
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(UnsweatHeat.MOD_ID,
                name), function.apply(new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, Identifier.
                        fromNamespaceAndPath(UnsweatHeat.MOD_ID, name)
                )
                )
        )
        );
    }
    
    

    public static void registerModItems() {
        UnsweatHeat.LOGGER.info("Initializing items for " + UnsweatHeat.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(PEAT);
        });
    }
}
