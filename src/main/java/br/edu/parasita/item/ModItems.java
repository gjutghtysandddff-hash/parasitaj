package br.edu.parasita.item;

import br.edu.parasita.ParasitaMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ParasitaMod.MODID);

    public static final RegistryObject<Item> PARASITE_SPORE =
            ITEMS.register("parasite_spore", () -> new ParasiteSporeItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> SYMBIOTE_CLAW =
            ITEMS.register("symbiote_claw", () -> new SymbioteClawItem(new Item.Properties().durability(350)));
    public static final RegistryObject<Item> TENDRIL_FOCUS =
            ITEMS.register("tendril_focus", () -> new TendrilFocusItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ROAR_CHARM =
            ITEMS.register("roar_charm", () -> new RoarCharmItem(new Item.Properties().stacksTo(1)));

    private ModItems() {}
}
