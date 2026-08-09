package net.caiocesarmods.caiogrocerymod.item;

import net.caiocesarmods.caiogrocerymod.CaioGroceryMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CaioGroceryMod.MOD_ID);

    public static final RegistryObject<Item> JAR = ITEMS.register("jar",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ICE_CREAM_CONE = ITEMS.register("ice_cream_cone",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> JUJUBE = ITEMS.register("jujube",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CARAMEL = ITEMS.register("caramel",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MILK_SKIN = ITEMS.register("milk_skin",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BUTTER_PIECE = ITEMS.register("butter_piece",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_TOAST = ITEMS.register("raw_toast",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TOAST = ITEMS.register("toast",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
