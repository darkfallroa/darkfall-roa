// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;

public class ftu
extends ftr
implements ekp {
    public int nhn;
    private int aifg = 0;

    public void aaa(SFOwnedVendorError sFOwnedVendorError) {
        this.aifg = sFOwnedVendorError == null ? SFOwnedVendorError.InternalError.ordinal() : sFOwnedVendorError.ordinal();
    }

    public SFOwnedVendorError lej() {
        if (this.aifg >= 0 && this.aifg < SFOwnedVendorError.values().length) {
            return SFOwnedVendorError.values()[this.aifg];
        }
        return SFOwnedVendorError.InternalError;
    }

    ftu() {
        super(11800);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

