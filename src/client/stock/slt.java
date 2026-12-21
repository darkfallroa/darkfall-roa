// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class slt
extends lfb {
    private final List cwyu;
    private final String cwyv;
    final /* synthetic */ ktr cwyw;

    slt(ktr ktr2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, npu npu2, String string2, String string3) {
        this.cwyw = ktr2;
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.awys, npu2, string2);
        this.cwyv = string2;
        this.cwyu = ktr.aae(sFGuiDarkfall, string3);
    }

    @Override
    public void lzu() {
        if (!this.cwyw.aak(this.cwyu, this.cwyv)) {
            super.lzu();
        }
    }
}

