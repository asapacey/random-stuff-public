package items;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import ramodstuff.modid.RandomStuff;


//helper method to create registry for custom items
public class ModItemsIds {

    //create actual ids :)
    public static final ResourceKey<Item> SUSPICIOUS_SUBSTANCE = create("suspicious_substance");
    public static final ResourceKey<Item> BAD_APPLE = create("bad_apple");
    public static final ResourceKey<Item> QUARK_GLUON_PLASMA = create("quark_gluon_plasma");
    public static final ResourceKey<Item> BONE_MARROW = create("bone_marrow");

    public static ResourceKey<Item> create(String name){

        return ResourceKey.create(Registries.ITEM, RandomStuff.id(name));
    }


}
