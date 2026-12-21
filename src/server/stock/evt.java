// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;

public class evt
extends ave {
    private int bBy = 0;

    @Override
    public void a(ave ave2) {
        super.a(ave2);
        if (ave2 instanceof evt) {
            this.bBy = ((evt)ave2).bBy;
        }
    }

    public void a(SFOwnedVendorError sFOwnedVendorError) {
        this.bBy = sFOwnedVendorError == null ? SFOwnedVendorError.InternalError.ordinal() : sFOwnedVendorError.ordinal();
    }

    public SFOwnedVendorError Jp() {
        if (this.bBy >= 0 && this.bBy < SFOwnedVendorError.values().length) {
            return SFOwnedVendorError.values()[this.bBy];
        }
        return SFOwnedVendorError.InternalError;
    }

    evt() {
        super(11793);
    }
}

