// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.util.SFGUID;

public class hso
extends clk {
    public hso(aur aur2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        super(null, SFGUID.DUMMY_GUID, aur2);
        this.sa = sFEnchantmentConstants$EnchantmentSlotTypes;
        this.dJe = fho.gcI;
        this.lrc = false;
    }

    public boolean a(hso hso2) {
        return this.hWb.d(hso2.hWb) && this.sa == hso2.sa;
    }

    @Override
    protected hbe kY() {
        return this.hWb.aDl();
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof hso) {
            return this.a((hso)object);
        }
        assert (false);
        return super.equals(object);
    }

    @Override
    protected void G(List list) {
        assert (kax.bz(list));
    }
}

