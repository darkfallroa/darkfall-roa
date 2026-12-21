// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="EnchantmentCreatureAlteration")
public class SFEnchantmentInfoCreatureAlteration
extends azm {
    public int AttributeType = 0;
    public int EffectType = 0;
    public float Magnitude = 0.0f;
    public String AttributeName = null;
    public String EffectName = null;

    public String getAttributeName() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    public String getEffectName() {
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    @Override
    public final float getEnchantmentMagnitude() {
        return this.Magnitude;
    }

    @Override
    public void validate() {
        super.validate();
        if (this.AttributeType <= 0) {
            throw new acf("AttributeType is invalid.");
        }
        if (this.EffectType <= 0) {
            throw new acf("EffectType is invalid.");
        }
        if (this.Magnitude <= 0.0f || this.Magnitude > 55.0f) {
            throw new acf("Magnitude is invalid.");
        }
    }
}

