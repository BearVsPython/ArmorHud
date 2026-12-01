package com.nrojb.armorhud;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public interface IArmor {

    public int getMaxDamage();
    public int getDamageValue();
    public int getBarColor();
    public boolean isBarVisible();
    public void render(GuiGraphicsExtractor g, int x, int y);
    public ItemStack getStack();
}
