package items;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import ramodstuff.modid.RandomStuff;

import java.util.Random;

public class ModPotion implements ModInitializer{
    public static final Holder<Potion> TATER_POTION =
            Registry.registerForHolder(
                    BuiltInRegistries.POTION,
                    ModPotionIds.TATER_POTION,
                    new Potion("tater",
                            new MobEffectInstance(
                                //need to create a mod effect here!

                            )
                    )
            )
    @Override
    public void onInitialize() {}
}
