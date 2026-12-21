// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.util.SFGUID;

public class fgu
extends bbj {
    public SFGUID gce;
    private int bBy = 0;
    public int gcf;
    public String[] gcg;
    public ixa[] gch;
    public wb[] gci;

    public void a(SFOwnedVendorError sFOwnedVendorError) {
        this.bBy = sFOwnedVendorError == null ? SFOwnedVendorError.InternalError.ordinal() : sFOwnedVendorError.ordinal();
    }

    public SFOwnedVendorError Jp() {
        if (this.bBy >= 0 && this.bBy < SFOwnedVendorError.values().length) {
            return SFOwnedVendorError.values()[this.bBy];
        }
        return SFOwnedVendorError.InternalError;
    }

    fgu() {
        super(11797);
    }
}

