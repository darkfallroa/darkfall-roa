// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="EnchantmentArmorEffect")
public class SFEnchantmentInfoArmorEffect
extends azm {
    public int SkillType = 0;
    public String SkillName = null;

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    @Override
    public boolean needsPrefixOrPostfixName() {
        return false;
    }

    @Override
    public float getEnchantmentMagnitude() {
        return 1.0f;
    }

    @Override
    public void validate() {
        super.validate();
        if (this.SkillType <= 0) {
            throw new acf("SkillType is invalid");
        }
    }
}

