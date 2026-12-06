package ic2.api.recipe;

import net.minecraft.nbt.NBTTagCompound;

/** Compile-time stub only. Excluded from the produced JAR; IC2 supplies the real API. */
public interface IMachineRecipeManager<RI, RO, I> {
    boolean addRecipe(RI input, RO output, NBTTagCompound metadata, boolean allowOverwrite);
}
