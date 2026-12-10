package net.kyronis.better_mcdonalds_mod.datagen.provider;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.kyronis.better_mcdonalds_mod.common.BetterMcDonaldsMod;
import net.kyronis.better_mcdonalds_mod.common.registry.BMMBlocks;
import net.kyronis.better_mcdonalds_mod.common.registry.BMMItems;
import net.kyronis.better_mcdonalds_mod.common.tags.BMMTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class BMMRecipeProvider extends FabricRecipeProvider {
    public BMMRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.BUILDING_BLOCKS, BMMBlocks.SALT_BLOCK, 1)
                        .define('#', BMMTags.Items.DUSTS_SALT)
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .save(output, registerRecipe(BMMBlocks.SALT_BLOCK));

                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.DECORATIONS, BMMItems.ITEM_DISPLAY, 8)
                        .define('1', ConventionalItemTags.IRON_INGOTS)
                        .define('2', ConventionalItemTags.REDSTONE_DUSTS)
                        .define('3', Items.CONCRETE.black())
                        .pattern("121")
                        .pattern("131")
                        .pattern("111")
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(ConventionalItemTags.IRON_INGOTS))
                        .unlockedBy(getHasName(Items.REDSTONE), has(ConventionalItemTags.REDSTONE_DUSTS))
                        .unlockedBy(getHasName(Items.CONCRETE.black()), has(Items.CONCRETE.black()))
                        .save(output, registerRecipe(BMMItems.ITEM_DISPLAY));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.TOMATO_SEEDS, 2)
                        .requires(BMMTags.Items.CROPS_TOMATO)
                        .unlockedBy(getHasName(BMMItems.TOMATO), has(BMMTags.Items.CROPS_TOMATO))
                        .save(output, registerRecipe(BMMItems.TOMATO_SEEDS));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.LETTUCE_SEEDS, 2)
                        .requires(BMMTags.Items.CROPS_LETTUCE)
                        .unlockedBy(getHasName(BMMItems.LETTUCE), has(BMMTags.Items.CROPS_LETTUCE))
                        .save(output, registerRecipe(BMMItems.LETTUCE_SEEDS));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.CHEESE, 2)
                        .requires(Items.MILK_BUCKET)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .save(output, registerRecipe(BMMItems.CHEESE));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.TORTILLA, 2)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.WHEAT, 2)
                        .requires(Items.EGG)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.WHEAT), has(Items.WHEAT))
                        .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .save(output, registerRecipe(BMMItems.TORTILLA));

                SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.BEEF), RecipeCategory.FOOD, BMMItems.BEEF_PATTY, 2)
                        .unlockedBy(getHasName(Items.BEEF), has(Items.BEEF))
                        .save(output, registerRecipe(BMMItems.BEEF_PATTY));

                SimpleCookingRecipeBuilder.smelting(Ingredient.of(BMMItems.BEEF_PATTY), RecipeCategory.FOOD, CookingBookCategory.FOOD, BMMItems.COOKED_BEEF_PATTY, 1.0f, 200)
                        .unlockedBy(getHasName(BMMItems.BEEF_PATTY), has(BMMItems.BEEF_PATTY))
                        .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, getItemName(BMMItems.COOKED_BEEF_PATTY) + "_smelting")));

                SimpleCookingRecipeBuilder.smoking(Ingredient.of(BMMItems.BEEF_PATTY), RecipeCategory.FOOD, BMMItems.COOKED_BEEF_PATTY, 1.0f, 100)
                        .unlockedBy(getHasName(BMMItems.BEEF_PATTY), has(BMMItems.BEEF_PATTY))
                        .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, getItemName(BMMItems.COOKED_BEEF_PATTY) + "_smoking")));

                SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(BMMItems.BEEF_PATTY), RecipeCategory.FOOD, BMMItems.COOKED_BEEF_PATTY, 1.0f, 600)
                        .unlockedBy(getHasName(BMMItems.BEEF_PATTY), has(BMMItems.BEEF_PATTY))
                        .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, getItemName(BMMItems.COOKED_BEEF_PATTY) + "_campfire_cooking")));

                SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.PORKCHOP), RecipeCategory.FOOD, BMMItems.RAW_BACON, 2)
                        .unlockedBy(getHasName(Items.PORKCHOP), has(Items.PORKCHOP))
                        .save(output, registerRecipe(BMMItems.RAW_BACON));

                SimpleCookingRecipeBuilder.smelting(Ingredient.of(BMMItems.RAW_BACON), RecipeCategory.FOOD, CookingBookCategory.FOOD, BMMItems.COOKED_BACON, 1.0f, 200)
                        .unlockedBy(getHasName(BMMItems.RAW_BACON), has(BMMItems.RAW_BACON))
                        .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, getItemName(BMMItems.COOKED_BACON) + "_smelting")));

                SimpleCookingRecipeBuilder.smoking(Ingredient.of(BMMItems.RAW_BACON), RecipeCategory.FOOD, BMMItems.COOKED_BACON, 1.0f, 100)
                        .unlockedBy(getHasName(BMMItems.RAW_BACON), has(BMMItems.RAW_BACON))
                        .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, getItemName(BMMItems.COOKED_BACON) + "_smoking")));

                SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(BMMItems.RAW_BACON), RecipeCategory.FOOD, BMMItems.COOKED_BACON, 1.0f, 600)
                        .unlockedBy(getHasName(BMMItems.RAW_BACON), has(BMMItems.RAW_BACON))
                        .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, getItemName(BMMItems.COOKED_BACON) + "_campfire_cooking")));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.MAYONNAISE, 2)
                        .requires(Items.MILK_BUCKET)
                        .requires(Items.EGG)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                        .save(output, registerRecipe(BMMItems.MAYONNAISE));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.SWEET_SOUR_SAUCE, 2)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.SUGAR)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .requires(Items.HONEY_BOTTLE)
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .unlockedBy(getHasName(Items.HONEY_BOTTLE), has(Items.HONEY_BOTTLE))
                        .save(output, registerRecipe(BMMItems.SWEET_SOUR_SAUCE));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.KETCHUP, 2)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.SUGAR)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .requires(BMMTags.Items.CROPS_TOMATO)
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .unlockedBy(getHasName(BMMItems.TOMATO), has(BMMTags.Items.CROPS_TOMATO))
                        .save(output, registerRecipe(BMMItems.KETCHUP));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.MUSTARD, 2)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.SUGAR)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .requires(Items.PUMPKIN_SEEDS)
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .unlockedBy(getHasName(Items.PUMPKIN_SEEDS), has(Items.PUMPKIN_SEEDS))
                        .save(output, registerRecipe(BMMItems.MUSTARD));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.HAMBURGER)
                        .requires(Items.BREAD)
                        .requires(BMMItems.COOKED_BEEF_PATTY)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .unlockedBy(getHasName(BMMItems.COOKED_BEEF_PATTY), has(BMMItems.COOKED_BEEF_PATTY))
                        .save(output, registerRecipe(BMMItems.HAMBURGER));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.CHEESEBURGER)
                        .requires(Items.BREAD)
                        .requires(BMMItems.COOKED_BEEF_PATTY)
                        .requires(BMMTags.Items.FOODS_CHEESE)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .unlockedBy(getHasName(BMMItems.COOKED_BEEF_PATTY), has(BMMItems.COOKED_BEEF_PATTY))
                        .unlockedBy(getHasName(BMMItems.CHEESE), has(BMMTags.Items.FOODS_CHEESE))
                        .save(output, registerRecipe(BMMItems.CHEESEBURGER));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.MCBACON)
                        .requires(Items.BREAD)
                        .requires(BMMItems.COOKED_BEEF_PATTY)
                        .requires(BMMTags.Items.FOODS_CHEESE)
                        .requires(BMMTags.Items.FOODS_COOKED_BACON)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .unlockedBy(getHasName(BMMItems.COOKED_BEEF_PATTY), has(BMMItems.COOKED_BEEF_PATTY))
                        .unlockedBy(getHasName(BMMItems.CHEESE), has(BMMTags.Items.FOODS_CHEESE))
                        .unlockedBy(getHasName(BMMItems.COOKED_BACON), has(BMMTags.Items.FOODS_COOKED_BACON))
                        .save(output, registerRecipe(BMMItems.MCBACON));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.BIG_MAC)
                        .requires(Items.BREAD)
                        .requires(BMMItems.COOKED_BEEF_PATTY, 2)
                        .requires(BMMTags.Items.FOODS_CHEESE)
                        .requires(BMMTags.Items.CROPS_LETTUCE)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .unlockedBy(getHasName(BMMItems.COOKED_BEEF_PATTY), has(BMMItems.COOKED_BEEF_PATTY))
                        .unlockedBy(getHasName(BMMItems.CHEESE), has(BMMTags.Items.FOODS_CHEESE))
                        .unlockedBy(getHasName(BMMItems.LETTUCE), has(BMMTags.Items.CROPS_LETTUCE))
                        .save(output, registerRecipe(BMMItems.BIG_MAC));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.CHICKENBURGER)
                        .requires(Items.BREAD)
                        .requires(Items.COOKED_CHICKEN)
                        .requires(BMMTags.Items.FOODS_SAUCES_KETCHUP)
                        .requires(BMMTags.Items.CROPS_LETTUCE)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .unlockedBy(getHasName(Items.COOKED_CHICKEN), has(Items.COOKED_CHICKEN))
                        .unlockedBy(getHasName(BMMItems.KETCHUP), has(BMMTags.Items.FOODS_SAUCES_KETCHUP))
                        .unlockedBy(getHasName(BMMItems.LETTUCE), has(BMMTags.Items.CROPS_LETTUCE))
                        .save(output, registerRecipe(BMMItems.CHICKENBURGER));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.MCCHICKEN)
                        .requires(Items.BREAD)
                        .requires(Items.COOKED_CHICKEN)
                        .requires(BMMTags.Items.FOODS_SAUCES_MAYONNAISE)
                        .requires(BMMTags.Items.CROPS_LETTUCE)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .unlockedBy(getHasName(Items.COOKED_CHICKEN), has(Items.COOKED_CHICKEN))
                        .unlockedBy(getHasName(BMMItems.MAYONNAISE), has(BMMTags.Items.FOODS_SAUCES_MAYONNAISE))
                        .unlockedBy(getHasName(BMMItems.LETTUCE), has(BMMTags.Items.CROPS_LETTUCE))
                        .save(output, registerRecipe(BMMItems.MCCHICKEN));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.FILET_O_FISH)
                        .requires(Items.BREAD)
                        .requires(BMMTags.Items.FOODS_CHEESE)
                        .requires(Items.COOKED_SALMON)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .unlockedBy(getHasName(BMMItems.CHEESE), has(BMMTags.Items.FOODS_CHEESE))
                        .unlockedBy(getHasName(Items.COOKED_SALMON), has(Items.COOKED_SALMON))
                        .save(output, registerRecipe(BMMItems.FILET_O_FISH));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.MCWRAP)
                        .requires(BMMItems.TORTILLA)
                        .requires(Items.COOKED_CHICKEN)
                        .requires(BMMTags.Items.FOODS_SAUCES_MAYONNAISE)
                        .requires(BMMTags.Items.CROPS_LETTUCE)
                        .unlockedBy(getHasName(BMMItems.TORTILLA), has(BMMItems.TORTILLA))
                        .unlockedBy(getHasName(Items.COOKED_CHICKEN), has(Items.COOKED_CHICKEN))
                        .unlockedBy(getHasName(BMMItems.MAYONNAISE), has(BMMTags.Items.FOODS_SAUCES_MAYONNAISE))
                        .unlockedBy(getHasName(BMMItems.LETTUCE), has(BMMTags.Items.CROPS_LETTUCE))
                        .save(output, registerRecipe(BMMItems.MCWRAP));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.SNACK_SALAD)
                        .requires(BMMTags.Items.CROPS_TOMATO)
                        .requires(BMMTags.Items.CROPS_LETTUCE)
                        .requires(Items.CARROT)
                        .unlockedBy(getHasName(BMMItems.TOMATO), has(BMMTags.Items.CROPS_TOMATO))
                        .unlockedBy(getHasName(BMMItems.LETTUCE), has(BMMTags.Items.CROPS_LETTUCE))
                        .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                        .save(output, registerRecipe(BMMItems.SNACK_SALAD));

                SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.COOKED_CHICKEN), RecipeCategory.FOOD, BMMItems.CHICKEN_MCNUGGETS, 2)
                        .unlockedBy(getHasName(Items.COOKED_CHICKEN), has(Items.COOKED_CHICKEN))
                        .save(output, registerRecipe(BMMItems.CHICKEN_MCNUGGETS));

                SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.BAKED_POTATO), RecipeCategory.FOOD, BMMItems.FRIES, 2)
                        .unlockedBy(getHasName(Items.BAKED_POTATO), has(Items.BAKED_POTATO))
                        .save(output, registerRecipe(BMMItems.FRIES));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.HAPPY_MEAL)
                        .requires(BMMTags.Items.BURGER)
                        .requires(BMMTags.Items.SIDE_DISHES)
                        .requires(BMMTags.Items.DRINKS)
                        .requires(Items.APPLE)
                        .unlockedBy("has_burger", has(BMMTags.Items.BURGER))
                        .unlockedBy("has_side_dish", has(BMMTags.Items.SIDE_DISHES))
                        .unlockedBy("has_drink", has(BMMTags.Items.DRINKS))
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .save(output, registerRecipe(BMMItems.HAPPY_MEAL));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.COCA_COLA)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.SUGAR)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .requires(Items.DYE.brown())
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .unlockedBy(getHasName(Items.DYE.brown()), has(Items.DYE.brown()))
                        .save(output, registerRecipe(BMMItems.COCA_COLA));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.FANTA)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.SUGAR)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .requires(Items.DYE.yellow())
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .unlockedBy(getHasName(Items.DYE.yellow()), has(Items.DYE.yellow()))
                        .save(output, registerRecipe(BMMItems.FANTA));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.SPRITE)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.SUGAR)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .requires(Items.DYE.green())
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .unlockedBy(getHasName(Items.DYE.green()), has(Items.DYE.green()))
                        .save(output, registerRecipe(BMMItems.SPRITE));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.LIPTON_ICE_TEA_PEACH)
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.SUGAR)
                        .requires(BMMTags.Items.DUSTS_SALT)
                        .requires(Items.DYE.pink())
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(BMMItems.SALT), has(BMMTags.Items.DUSTS_SALT))
                        .unlockedBy(getHasName(Items.DYE.pink()), has(Items.DYE.pink()))
                        .save(output, registerRecipe(BMMItems.LIPTON_ICE_TEA_PEACH));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.MCFLURRY)
                        .requires(Items.MILK_BUCKET)
                        .requires(Items.SNOWBALL)
                        .requires(Items.SUGAR)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .unlockedBy(getHasName(Items.SNOWBALL), has(Items.SNOWBALL))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .save(output, registerRecipe(BMMItems.MCFLURRY));

                ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.FOOD, BMMItems.MCFLURRY_CHOCOLATE)
                        .requires(Items.MILK_BUCKET)
                        .requires(Items.SNOWBALL)
                        .requires(Items.SUGAR)
                        .requires(Items.COCOA_BEANS)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .unlockedBy(getHasName(Items.SNOWBALL), has(Items.SNOWBALL))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(Items.COCOA_BEANS), has(Items.COCOA_BEANS))
                        .save(output, registerRecipe(BMMItems.MCFLURRY_CHOCOLATE));
            }

            public static ResourceKey<Recipe<?>> registerRecipe(ItemLike item) {
                return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, getItemName(item)));
            }
        };
    }
}