package dev.lpsmods.canned.datafixer;

import dev.lpsmods.canned.Constants;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.stream.Stream;

public class LegacyIds {
    public static final List<String> BLOCKS = List.of(
        "can",
        "apple_can",
        "baked_potato_can",
        "beetroot_can",
        "beetroot_soup_can",
        "bread_can",
        "cake_can",
        "carrot_can",
        "chorus_fruit_can",
        "cooked_beef_can",
        "cooked_chicken_can",
        "cooked_cod_can",
        "cooked_mutton_can",
        "cooked_porkchop_can",
        "cooked_rabbit_can",
        "cooked_salmon_can",
        "cookie_can",
        "dried_kelp_can",
        "enchanted_golden_apple_can",
        "glow_berries_can",
        "golden_apple_can",
        "golden_carrot_can",
        "honey_can",
        "melon_can",
        "mushroom_stew_can",
        "poisonous_potato_can",
        "potato_can",
        "pufferfish_can",
        "pumpkin_pie_can",
        "rabbit_stew_can",
        "rotten_flesh_can",
        "spider_eye_can",
        "suspicious_stew_can",
        "sweet_berries_can",
        "tropical_fish_can"
    );
    private static final List<String> STANDALONE_ITEMS = List.of("can_opener");
    public static final List<String> ITEMS = Stream.concat(BLOCKS.stream(), STANDALONE_ITEMS.stream()).toList();

    public static ResourceLocation oldId(String path) {
        return ResourceLocation.fromNamespaceAndPath("canned", path);
    }

    public static ResourceLocation newId(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }

    private LegacyIds() {}
}
