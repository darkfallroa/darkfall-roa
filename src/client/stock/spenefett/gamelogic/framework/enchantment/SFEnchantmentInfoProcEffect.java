// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="EnchantmentProcEffect")
public class SFEnchantmentInfoProcEffect
extends azm {
    @Override
    public float getEnchantmentMagnitude() {
        return 0.0f;
    }

    @Override
    public boolean needsPrefixOrPostfixName() {
        return false;
    }
}

