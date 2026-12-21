// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;

public class fue
extends fub {
    private int aifg = 0;

    @Override
    public void aaa(fub fub2) {
        super.aaa(fub2);
        if (fub2 instanceof fue) {
            this.aifg = ((fue)fub2).aifg;
        }
    }

    public void aaa(SFOwnedVendorError sFOwnedVendorError) {
        this.aifg = sFOwnedVendorError == null ? SFOwnedVendorError.InternalError.ordinal() : sFOwnedVendorError.ordinal();
    }

    public SFOwnedVendorError lej() {
        if (this.aifg >= 0 && this.aifg < SFOwnedVendorError.values().length) {
            return SFOwnedVendorError.values()[this.aifg];
        }
        return SFOwnedVendorError.InternalError;
    }

    fue() {
        super(11793);
    }
}

