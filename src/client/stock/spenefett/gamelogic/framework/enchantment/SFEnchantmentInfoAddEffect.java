// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="EnchantmentAddEffect")
public class SFEnchantmentInfoAddEffect
extends azm {
    public int SkillType = 0;
    public int EffectType = 0;
    public float Magnitude = 0.0f;
    public String EffectName = null;
    public String SkillName = null;

    public String getEffectName() {
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    @Override
    public final float getEnchantmentMagnitude() {
        return this.Magnitude;
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    @Override
    public void validate() {
        super.validate();
        if (this.SkillType <= 0) {
            throw new acf("SkillType is invalid.");
        }
        if (this.EffectType <= 0) {
            throw new acf("EffectType is invalid.");
        }
        if (this.Magnitude <= 0.0f || this.Magnitude > 2.0f) {
            throw new acf("Magnitude is invalid.");
        }
    }

    @Override
    public boolean needsPrefixOrPostfixName() {
        return false;
    }
}

