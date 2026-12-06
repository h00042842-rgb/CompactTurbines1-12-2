package ru.mrbrein.ctiridium;

import ic2.api.item.IC2Items;
import ic2.api.recipe.Recipes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(modid = CompactTurbinesAddon.MODID,
     name = CompactTurbinesAddon.NAME,
     version = CompactTurbinesAddon.VERSION,
     dependencies = "required-after:ic2;required-after:ckg")
public class CompactTurbinesAddon {
    public static final String MODID = "ctiridium";
    public static final String NAME = "CompactTurbines Addon";
    public static final String VERSION = "1.0.1";

    public static final Item IRIDIUM_ROD = new Item()
            .setRegistryName(MODID, "iridium_rod")
            .setTranslationKey(MODID + ".iridium_rod")
            .setMaxStackSize(64);

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        ItemStack iridiumOre = IC2Items.getItem("misc_resource", "iridium_ore");
        if (iridiumOre == null || iridiumOre.isEmpty()) {
            throw new IllegalStateException("IC2 2.8.222 did not provide misc_resource#iridium_ore");
        }
        iridiumOre.setCount(9);
        ItemStack output = new ItemStack(IRIDIUM_ROD, 1);
        if (Recipes.inputFactory == null || Recipes.metalformerExtruding == null) {
            throw new IllegalStateException("IC2 Metal Former Extruding API is not initialized");
        }
        boolean added = Recipes.metalformerExtruding.addRecipe(
                Recipes.inputFactory.forStack(iridiumOre), null, false, output);
        if (!added) {
            throw new IllegalStateException("Could not register the Iridium Rod metal former recipe");
        }
    }

    @Mod.EventBusSubscriber(modid = MODID)
    public static class RegistryHandler {
        @SubscribeEvent
        public static void registerItems(RegistryEvent.Register<Item> event) {
            event.getRegistry().register(IRIDIUM_ROD);
        }
    }

    @Mod.EventBusSubscriber(modid = MODID, value = net.minecraftforge.fml.relauncher.Side.CLIENT)
    public static class ClientRegistryHandler {
        @SubscribeEvent
        @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
        public static void registerModels(net.minecraftforge.client.event.ModelRegistryEvent event) {
            net.minecraftforge.client.model.ModelLoader.setCustomModelResourceLocation(
                    IRIDIUM_ROD, 0,
                    new net.minecraft.client.renderer.block.model.ModelResourceLocation(
                            MODID + ":iridium_rod", "inventory"));
        }
    }
}
