// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dei
extends deg {
    public int EnchantmentType = 0;
    public String EnchantmentName = null;

    public String getEnchantmentName() {
        return ((azm)SFGamelogicInfo.scf().get((Object)Integer.valueOf((int)this.EnchantmentType))).Name;
    }
}

