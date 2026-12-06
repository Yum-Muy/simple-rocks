package com.yummuy.items;

import com.yummuy.blocks.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

import static com.yummuy.SimpleRocks.LOGGER;

public class ModItems {

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static final Item ROCK = register(
        ModBlockItemIds.ROCK.item(),
        (p) -> new RockBlockItem(
            ModBlocks.ROCK,
            p
        ),
        new Item.Properties()
                .attributes(RockBlockItem.createAttributes())
                .useBlockDescriptionPrefix()
    );

    public static void initialize(){
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(
                (creativeTab) -> {
                    creativeTab.accept(ModItems.ROCK.asItem());
                }
        );


        LOGGER.info("moditems init");
    }

}
