// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="RecipeEnchantment")
public class SFRecipeEnchantment
extends kop {
    public int EnchantmentType = 0;
    public String EnchantmentName = null;

    public hek getEnchantmentInfo() {
        return (hek)hsj.bvR().get(this.EnchantmentType);
    }

    public String getEnchantmentName() {
        return ((hek)hsj.bvR().get((Object)Integer.valueOf((int)this.EnchantmentType))).Name;
    }

    @Override
    public void validate() {
        super.validate();
        if (this.EnchantmentType <= 0) {
            throw new iyg("EnchantmentType is invalid.");
        }
    }
}

