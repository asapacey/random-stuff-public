package items;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import ramodstuff.modid.RandomStuff;


public class ModPotionIds {
    public static final ResourceKey<Potion> TATER_POTION = create("tater");




    //helper method
    public static ResourceKey<Potion> create(String name){
        Identifier id = RandomStuff.id(name);
        return ResourceKey.create(Registries.POTION, id);
    }

}
