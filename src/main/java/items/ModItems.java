package items;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import ramodstuff.modid.RandomStuff;

public class ModItems {


    public static final Item SUSPICIOUS_SUBSTANCE = register(ModItemsIds.SUSPICIOUS_SUBSTANCE, //register
            SuspiciousSubstance::new, //create new item
            new Item.Properties()); // properties


    public static final Consumable BAD_APPLE_CONSUMABLE_COMPONENT = Consumables.defaultFood()
            //20 ticks = 1 second
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.POISON, 6 * 20, 1), 1.0F))
            .build();

    public static final FoodProperties BAD_APPLE_COMPONENT = new FoodProperties.Builder()
            .alwaysEdible()
            .nutrition(2)
            .build();

    public static final Item BAD_APPLE = register(ModItemsIds.BAD_APPLE,
            Item::new,
            new Item.Properties()
            .food(BAD_APPLE_COMPONENT, BAD_APPLE_CONSUMABLE_COMPONENT));

    public static final Item QUARK_GLUON_PLASMA = register(
            ModItemsIds.QUARK_GLUON_PLASMA,
            Item::new,
            new Item.Properties()
                    .cookingFuel(ContextIntProviders.COOKING_TIME_COAL_BLOCK) //time it takes to cook
    );

    public static final Item BONE_MARROW = register(
            ModItemsIds.BONE_MARROW,
            Item::new,
            new Item.Properties()
                    .compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
    );



    //register helper method
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        //create item instance
        Item item = itemFactory.apply(settings.setId(itemKey));

        //register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

//initialize (currently there is nothing to initialize lol)
    public static void initialize() {
        //adding items to creative tab
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> { creativeTab.accept(ModItems.SUSPICIOUS_SUBSTANCE);
                    creativeTab.accept(ModItems.QUARK_GLUON_PLASMA);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> {
                    creativeTab.accept(ModItems.BAD_APPLE);
                });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab) -> { creativeTab.accept(ModItems.SUSPICIOUS_SUBSTANCE);
                    creativeTab.accept(ModItems.BONE_MARROW);
                });


        //modifying compostable rate
//        DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
//                    modifyContext.modify(ModItems.BONE_MARROW,
//                            (builder, lookupProvider, item) -> builder.set(
//                            DataComponents.COMPOSTABLE,
//                            new Compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
//                            )
//                    );
//                }
//        );
    }
}
