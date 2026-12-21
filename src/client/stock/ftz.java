// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.util.SFGUID;

public class ftz
extends ftx {
    public SFGUID nvw;
    private int aifg = 0;
    public int zhb;
    public String[] zhc;
    public duf[] aifm;
    public duh[] aifn;

    public void aaa(SFOwnedVendorError sFOwnedVendorError) {
        this.aifg = sFOwnedVendorError == null ? SFOwnedVendorError.InternalError.ordinal() : sFOwnedVendorError.ordinal();
    }

    public SFOwnedVendorError lej() {
        if (this.aifg >= 0 && this.aifg < SFOwnedVendorError.values().length) {
            return SFOwnedVendorError.values()[this.aifg];
        }
        return SFOwnedVendorError.InternalError;
    }

    ftz() {
        super(11797);
    }
}

