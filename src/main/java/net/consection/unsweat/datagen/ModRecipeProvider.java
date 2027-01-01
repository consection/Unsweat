package net.consection.unsweat.datagen;

import net.consection.unsweat.block.ModBlocks;
import net.consection.unsweat.food.ModFoodItems;
import net.consection.unsweat.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                List<ItemLike> SMELTABLES = List.of(Items.MILK_BUCKET);
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                // shapeless recipes
                shapeless(RecipeCategory.FOOD, ModItems.BUTTER)
                        .requires(Items.MILK_BUCKET, 3)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.FOOLS_GOLD)
                        .requires(Items.SULFUR, 2)
                        .requires(Items.IRON_INGOT)
                        .unlockedBy(getHasName(ModItems.FOOLS_GOLD), has(ModItems.FOOLS_GOLD))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.PEAT)
                        .requires(Items.POTION)
                        .requires(Items.DIRT)
                        .unlockedBy(getHasName(ModItems.PEAT), has(ModItems.PEAT))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModBlocks.COMPACTED_PEAT)
                        .requires(ModItems.PEAT, 9)
                        .unlockedBy(getHasName(ModBlocks.COMPACTED_PEAT), has(ModBlocks.COMPACTED_PEAT))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.FLOUR)
                        .requires(Items.WHEAT, 1)
                        .unlockedBy(getHasName(ModItems.FLOUR), has(ModItems.FLOUR))
                        .save(output);
                // shaped recipes
                shaped(RecipeCategory.MISC, ModItems.COLLUMINIUM)
                        .pattern(" C ")
                        .pattern("CIC")
                        .pattern(" C ")
                        .define('C', Items.COPPER_INGOT)
                        .define('I', Items.IRON_INGOT)
                        .unlockedBy(getHasName(ModItems.COLLUMINIUM), has(ModItems.COLLUMINIUM))
                        .save(output);
                shaped(RecipeCategory.FOOD, ModItems.CHEESECAKE)
                        .pattern("CC")
                        .pattern("BB")
                        .define('C', ModItems.CHEESE)
                        .define('B', Items.BREAD)
                        .unlockedBy(getHasName(ModItems.CHEESECAKE), has(ModItems.CHEESECAKE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.FORK)
                        .pattern("C C")
                        .pattern("CCC")
                        .pattern(" C ")
                        .define('C', ModItems.COLLUMINIUM)
                        .unlockedBy(getHasName(ModItems.FORK), has(ModItems.FORK))
                        .save(output);
                
                shaped(RecipeCategory.MISC, ModItems.COLLUMINIUM_PICKAXE)
                .pattern("CCC")
                .pattern(" S ")
                .pattern(" S ")
                .define('C', ModItems.COLLUMINIUM)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.COLLUMINIUM_PICKAXE), has(ModItems.COLLUMINIUM_PICKAXE))
                .save(output);
                
                shaped(RecipeCategory.MISC, ModItems.COLLUMINIUM_AXE)
                .pattern("CC")
                .pattern("CS")
                .pattern(" S")
                .define('C', ModItems.COLLUMINIUM)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.COLLUMINIUM_AXE), has(ModItems.COLLUMINIUM_AXE))
                .save(output);
                
                shaped(RecipeCategory.MISC, ModItems.COLLUMINIUM_HOE)
                .pattern("CC")
                .pattern(" S")
                .pattern(" S")
                .define('C', ModItems.COLLUMINIUM)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.COLLUMINIUM_HOE), has(ModItems.COLLUMINIUM_HOE))
                .save(output);
               
                shaped(RecipeCategory.MISC, ModItems.COLLUMINIUM_SHOVEL)
                .pattern("C")
                .pattern("S")
                .pattern("S")
                .define('C', ModItems.COLLUMINIUM)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.COLLUMINIUM_SHOVEL), has(ModItems.COLLUMINIUM_SHOVEL))
                .save(output);

                // Smelting / Blasting recipes
                oreSmelting(
                        SMELTABLES,
                        RecipeCategory.MISC,
                        CookingBookCategory.FOOD,
                        ModItems.CHEESE,
                        1.5f,
                        100,
                        "unsweat"
                        );
            }
        };
    }

    @Override
    public String getName() {
        return "ExampleModRecipeProvider";
    }
}