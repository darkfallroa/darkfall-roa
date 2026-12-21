// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;

public class bcz
extends fda
implements hbm {
    public int bu;
    private int bBy = 0;

    public void a(SFOwnedVendorError sFOwnedVendorError) {
        this.bBy = sFOwnedVendorError == null ? SFOwnedVendorError.InternalError.ordinal() : sFOwnedVendorError.ordinal();
    }

    public SFOwnedVendorError Jp() {
        if (this.bBy >= 0 && this.bBy < SFOwnedVendorError.values().length) {
            return SFOwnedVendorError.values()[this.bBy];
        }
        return SFOwnedVendorError.InternalError;
    }

    bcz() {
        super(11802);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

