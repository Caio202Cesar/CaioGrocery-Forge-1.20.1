package net.caiocesarmods.caiogrocerymod.item;

import net.caiocesarmods.caiogrocerymod.CaioGroceryMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CaioGroceryMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CAIO_GROCERY_TAB = CREATIVE_MODE_TABS.register("caio_grocery_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.JAR.get()))
                    .title(Component.translatable("creativetab.caio_grocery_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.JAR.get());
                        pOutput.accept(ModItems.ICE_CREAM_CONE.get());
                        pOutput.accept(ModItems.MILK_SKIN.get());
                        pOutput.accept(ModItems.BUTTER_PIECE.get());
                        pOutput.accept(ModItems.CARAMEL.get());
                        pOutput.accept(ModItems.RAW_TOAST.get());
                        pOutput.accept(ModItems.TOAST.get());

                        //pOutput.accept(Items.DIAMOND);

                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
