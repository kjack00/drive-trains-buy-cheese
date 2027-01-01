package com.rowan.drivetrainsbuycheese.datagen;


import com.rowan.drivetrainsbuycheese.DriveTrainsBuyCheese;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DriveTrainsBuyCheese.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        //basicItem(ModItems.ITEM.get());
    }
}
