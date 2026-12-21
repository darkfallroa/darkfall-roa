// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="EnchantmentBaneful")
public class SFEnchantmentInfoBaneful
extends hek {
    public float Magnitude = 0.0f;
    public int[] ResourceTypes = null;
    public String[] ResourceNames = null;

    @Override
    public final float getEnchantmentMagnitude() {
        return this.Magnitude;
    }

    @Override
    public void validate() {
        super.validate();
        if (this.Magnitude <= 0.0f || this.Magnitude > 55.0f) {
            throw new iyg("Magnitude is invalid.");
        }
        if (this.ResourceTypes == null) {
            throw new iyg("ResourceTypes array is null.");
        }
        int n2 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.ResourceTypes[i2] > 0) continue;
            throw new iyg("ResourceType " + i2 + " is invalid.");
        }
    }
}

