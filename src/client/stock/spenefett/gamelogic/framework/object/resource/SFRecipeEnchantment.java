// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="RecipeEnchantment")
public class SFRecipeEnchantment
extends dej {
    public int EnchantmentType = 0;
    public String EnchantmentName = null;

    public azm getEnchantmentInfo() {
        return (azm)SFGamelogicInfo.scf().get(this.EnchantmentType);
    }

    public String getEnchantmentName() {
        return this.EnchantmentName;
    }

    public String getResourceGroupName() {
        return this.ResourceGroupName;
    }

    @Override
    public void validate() {
        super.validate();
        if (this.EnchantmentType <= 0) {
            throw new acf("EnchantmentType is invalid.");
        }
    }
}

