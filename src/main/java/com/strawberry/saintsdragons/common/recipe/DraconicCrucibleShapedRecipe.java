//package com.strawberry.saintsdragons.common.recipe;
//
//import com.google.gson.JsonElement;
//import com.google.gson.JsonObject;
//import com.mojang.serialization.Codec;
//import com.mojang.serialization.MapCodec;
//import com.mojang.serialization.codecs.RecordCodecBuilder;
//import com.strawberry.saintsdragons.common.registry.ModItems;
//import com.strawberry.saintsdragons.common.registry.ModRecipes;
//import net.minecraft.core.HolderLookup;
//import net.minecraft.core.NonNullList;
//import net.minecraft.network.RegistryFriendlyByteBuf;
//import net.minecraft.network.codec.ByteBufCodecs;
//import net.minecraft.network.codec.StreamCodec;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.util.GsonHelper;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.crafting.*;
//import net.minecraft.world.level.Level;
//import org.jetbrains.annotations.NotNull;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public final class DraconicCrucibleShapedRecipe implements Recipe<RecipeInput> {
//
//    public static final int GRID_SIZE = 9;
//
//    private final ResourceLocation id;
//    private final int width;
//    private final int height;
//    private final NonNullList<Ingredient> ingredients;
//    private final ItemStack result;
//
//    private final int requiredHeatLevel;
//    private final int processingTime;
//    private final int priority;
//
//
//    public DraconicCrucibleShapedRecipe(
//            ResourceLocation id,
//            int width,
//            int height,
//            NonNullList<Ingredient> ingredients,
//            ItemStack result,
//            int requiredHeatLevel,
//            int processingTime,
//            int priority
//    ) {
//        this.id = id;
//        this.width = width;
//        this.height = height;
//        this.ingredients = ingredients;
//        this.result = result;
//        this.requiredHeatLevel = requiredHeatLevel;
//        this.processingTime = processingTime;
//        this.priority = priority;
//    }
//
//
//    @Override
//    public boolean matches(RecipeInput input, Level level) {
//        if (input.size() < GRID_SIZE) {
//            return false;
//        }
//
//        return findMatch(input) != null;
//    }
//
//
//    @Override
//    public ItemStack assemble(
//            RecipeInput input,
//            HolderLookup.Provider registries
//    ) {
//        return result.copy();
//    }
//
//
//    public boolean consumeInputs(RecipeInput input) {
//
//        Match match = findMatch(input);
//
//        if (match == null)
//            return false;
//
//
//        for (int row = 0; row < height; row++) {
//            for (int column = 0; column < width; column++) {
//
//                int ingredientColumn =
//                        match.mirrored ? width - column - 1 : column;
//
//
//                Ingredient ingredient =
//                        ingredients.get(
//                                ingredientColumn + row * width
//                        );
//
//
//                if (!ingredient.isEmpty()) {
//
//                    int slot =
//                            match.offsetX
//                                    + column
//                                    + (match.offsetY + row) * 3;
//
//
//                    ItemStack stack = input.getItem(slot);
//
//                    if (!stack.isEmpty()) {
//                        stack.shrink(1);
//                    }
//                }
//            }
//        }
//
//        return true;
//    }
//
//
//    private Match findMatch(RecipeInput input) {
//
//        for (int y = 0; y <= 3 - height; y++) {
//            for (int x = 0; x <= 3 - width; x++) {
//
//                if (matchesAt(input, x, y, false))
//                    return new Match(x,y,false);
//
//                if (matchesAt(input, x, y, true))
//                    return new Match(x,y,true);
//            }
//        }
//
//        return null;
//    }
//
//
//    private boolean matchesAt(
//            RecipeInput input,
//            int offsetX,
//            int offsetY,
//            boolean mirrored
//    ) {
//
//        for(int row = 0; row < 3; row++) {
//            for(int column = 0; column < 3; column++) {
//
//
//                int recipeX = column - offsetX;
//                int recipeY = row - offsetY;
//
//
//                Ingredient expected = Ingredient.EMPTY;
//
//
//                if(recipeX >= 0 &&
//                        recipeX < width &&
//                        recipeY >=0 &&
//                        recipeY < height) {
//
//
//                    int ingredientX =
//                            mirrored
//                                    ? width - recipeX - 1
//                                    : recipeX;
//
//
//                    expected =
//                            ingredients.get(
//                                    ingredientX + recipeY * width
//                            );
//                }
//
//
//                ItemStack actual =
//                        input.getItem(column + row * 3);
//
//
//                if(expected.isEmpty()
//                        ? !actual.isEmpty()
//                        : !expected.test(actual)) {
//
//                    return false;
//                }
//            }
//        }
//
//
//        return true;
//    }
//
//
//
//    public int requiredHeatLevel() {
//        return requiredHeatLevel;
//    }
//
//    public int processingTime() {
//        return processingTime;
//    }
//
//    public int priority() {
//        return priority;
//    }
//
//
//    @Override
//    public NonNullList<Ingredient> getIngredients() {
//        return ingredients;
//    }
//
//
//    @Override
//    public boolean canCraftInDimensions(int width, int height) {
//        return width >= this.width &&
//                height >= this.height;
//    }
//
//
//    @Override
//    public ItemStack getResultItem(
//            HolderLookup.Provider provider
//    ) {
//        return result;
//    }
//
//
//    @Override
//    public RecipeSerializer<?> getSerializer() {
//        return ModRecipes.DRACONIC_CRUCIBLE_SHAPED_SERIALIZER.get();
//    }
//
//
//    @Override
//    public RecipeType<?> getType() {
//        return ModRecipes.DRACONIC_CRUCIBLE_SHAPED_TYPE.get();
//    }
//
//
//    @Override
//    public ItemStack getToastSymbol() {
//        return new ItemStack(
//                ModItems.DRACONIC_CRUCIBLE.get()
//        );
//    }
//
//
//
//    public static class Serializer
//            implements RecipeSerializer<DraconicCrucibleShapedRecipe> {
//
//
//        private static final MapCodec<DraconicCrucibleShapedRecipe> CODEC =
//                RecordCodecBuilder.mapCodec(instance ->
//                        instance.group(
//
//                                ResourceLocation.CODEC.fieldOf("id")
//                                        .forGetter(r -> r.id),
//
//                                Codec.INT.fieldOf("width")
//                                        .forGetter(r -> r.width),
//
//                                Codec.INT.fieldOf("height")
//                                        .forGetter(r -> r.height),
//
//                                Ingredient.CODEC.listOf()
//                                        .xmap(
//                                                list -> {
//                                                    NonNullList<Ingredient> result =
//                                                            NonNullList.withSize(
//                                                                    list.size(),
//                                                                    Ingredient.EMPTY
//                                                            );
//                                                    for(int i=0;i<list.size();i++)
//                                                        result.set(i,list.get(i));
//                                                    return result;
//                                                },
//                                                list -> list
//                                        )
//                                        .fieldOf("ingredients")
//                                        .forGetter(r -> r.ingredients),
//
//                                ItemStack.CODEC.fieldOf("result")
//                                        .forGetter(r -> r.result),
//
//                                Codec.INT.fieldOf("heat")
//                                        .forGetter(r -> r.requiredHeatLevel),
//
//                                Codec.INT.fieldOf("time")
//                                        .forGetter(r -> r.processingTime),
//
//                                Codec.INT.fieldOf("priority")
//                                        .forGetter(r -> r.priority)
//
//                        ).apply(instance,
//                                DraconicCrucibleShapedRecipe::new)
//                );
//
//
//
//        @Override
//        public MapCodec<DraconicCrucibleShapedRecipe> codec() {
//            return CODEC;
//        }
//
//
//
//        @Override
//        public StreamCodec<RegistryFriendlyByteBuf, DraconicCrucibleShapedRecipe> streamCodec() {
//
//            return StreamCodec.composite(
//
//                    ByteBufCodecs.VAR_INT,
//                    r -> r.width,
//
//                    ByteBufCodecs.VAR_INT,
//                    r -> r.height,
//
//
//                    Ingredient.CONTENTS_STREAM_CODEC
//                            .apply(ByteBufCodecs.list()),
//                    r -> r.ingredients,
//
//
//                    ItemStack.STREAM_CODEC,
//                    r -> r.result,
//
//
//                    ByteBufCodecs.VAR_INT,
//                    r -> r.requiredHeatLevel,
//
//
//                    ByteBufCodecs.VAR_INT,
//                    r -> r.processingTime,
//
//
//                    ByteBufCodecs.VAR_INT,
//                    r -> r.priority,
//
//
//                    (width,height,ingredients,result,heat,time,priority) ->
//                            new DraconicCrucibleShapedRecipe(
//                                    ResourceLocation.withDefaultNamespace("unknown"),
//                                    width,
//                                    height,
//                                    NonNullList.copyOf(ingredients),
//                                    result,
//                                    heat,
//                                    time,
//                                    priority
//                            )
//            );
//        }
//
//
//
//        public static DraconicCrucibleShapedRecipe fromJson(
//                ResourceLocation id,
//                JsonObject json
//        ) {
//
//            String[] pattern = readPattern(json);
//
//            Map<Character, Ingredient> key =
//                    readKey(json);
//
//
//            int width = pattern[0].length();
//            int height = pattern.length;
//
//
//            NonNullList<Ingredient> ingredients =
//                    NonNullList.withSize(
//                            width * height,
//                            Ingredient.EMPTY
//                    );
//
//
//            for(int y=0;y<height;y++) {
//                for(int x=0;x<width;x++) {
//
//                    char symbol =
//                            pattern[y].charAt(x);
//
//                    if(symbol != ' ') {
//
//                        Ingredient ingredient =
//                                key.get(symbol);
//
//                        if(ingredient == null)
//                            throw new IllegalArgumentException(
//                                    "Missing ingredient " + symbol
//                            );
//
//
//                        ingredients.set(
//                                x+y*width,
//                                ingredient
//                        );
//                    }
//                }
//            }
//
//
//            return new DraconicCrucibleShapedRecipe(
//                    id,
//                    width,
//                    height,
//                    ingredients,
//                    ShapedRecipe.itemStackFromJson(
//                            GsonHelper.getAsJsonObject(
//                                    json,
//                                    "result"
//                            )
//                    ),
//                    DraconicCrucibleSmeltingRecipe.readHeatLevel(json),
//                    DraconicCrucibleSmeltingRecipe.readProcessingTime(json),
//                    DraconicCrucibleSmeltingRecipe.readPriority(json)
//            );
//        }
//
//
//        private static String[] readPattern(JsonObject json) {
//            var array =
//                    GsonHelper.getAsJsonArray(json,"pattern");
//
//            String[] result =
//                    new String[array.size()];
//
//            for(int i=0;i<array.size();i++)
//                result[i] =
//                        GsonHelper.convertToString(
//                                array.get(i),
//                                "pattern"
//                        );
//
//            return result;
//        }
//
//
//        private static Map<Character,Ingredient> readKey(
//                JsonObject json
//        ){
//
//            Map<Character,Ingredient> map =
//                    new HashMap<>();
//
//            for(Map.Entry<String,JsonElement> entry :
//                    GsonHelper.getAsJsonObject(json,"key")
//                            .entrySet()) {
//
//                map.put(
//                        entry.getKey().charAt(0),
//                        Ingredient.fromJson(entry.getValue())
//                );
//            }
//
//            return map;
//        }
//    }
//
//
//    private record Match(
//            int offsetX,
//            int offsetY,
//            boolean mirrored
//    ){}
//}