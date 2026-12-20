package com.mrblack.autocombo;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class AutoComboAddon extends MeteorAddon {
    public static final Category CATEGORY = new Category("MRBLACK");

    @Override
    public void onInitialize() {
        Modules.get().add(new AutoComboModule());
    }

    @Override public String getName() { return "MRBLACK AutoCombo"; }
    @Override public String getPackage() { return "com.mrblack.autocombo"; }
}
