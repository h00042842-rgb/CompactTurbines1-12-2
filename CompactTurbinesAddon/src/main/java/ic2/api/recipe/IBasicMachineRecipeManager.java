package ic2.api.recipe;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
/** Compile-time stub only. Excluded from the produced JAR; IC2 supplies the real API. */
public interface IBasicMachineRecipeManager {
 boolean addRecipe(IRecipeInput input, NBTTagCompound metadata, boolean allowOverwrite, ItemStack... outputs);
}
