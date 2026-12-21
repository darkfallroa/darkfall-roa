// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.util.SFGUID;

public class hsb
extends hsc {
    public hsb(hry hry2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        super(null, SFGUID.DUMMY_GUID, hry2);
        this.hha = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.aoeo = huh.aooy;
        this.aobw = false;
    }

    public boolean aaa(hsb hsb2) {
        return this.aobs.aac(hsb2.aobs) && this.hha == hsb2.hha;
    }

    @Override
    protected nlg mil() {
        return this.aobs.miq();
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof hsb) {
            return this.aaa((hsb)object);
        }
        assert (false);
        return super.equals(object);
    }

    @Override
    protected void adj(List list) {
        assert (nfe.ahn(list));
    }
}

