// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="EnchantmentCreatureAlteration")
public class SFEnchantmentInfoCreatureAlteration
extends hek {
    public int AttributeType = 0;
    public int EffectType = 0;
    public float Magnitude = 0.0f;
    public String AttributeName = null;
    public String EffectName = null;

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    public String getEffectName() {
        return hsj.bvG().getName(this.EffectType);
    }

    @Override
    public final float getEnchantmentMagnitude() {
        return this.Magnitude;
    }

    @Override
    public void validate() {
        super.validate();
        if (this.AttributeType <= 0) {
            throw new iyg("AttributeType is invalid.");
        }
        if (this.EffectType <= 0) {
            throw new iyg("EffectType is invalid.");
        }
        if (this.Magnitude <= 0.0f || this.Magnitude > 55.0f) {
            throw new iyg("Magnitude is invalid.");
        }
    }
}

