// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class jhx
extends kvo {
    final /* synthetic */ hry cvgr;
    final /* synthetic */ SFGuiDarkfall cvgs;
    final /* synthetic */ nkh cvgt;

    jhx(jhv jhv2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, hry hry2, SFGuiDarkfall sFGuiDarkfall, nkh nkh3) {
        this.cvgr = hry2;
        this.cvgs = sFGuiDarkfall;
        this.cvgt = nkh3;
        super(kbr2, string, sFPoint, sFSize, nkh2);
    }

    @Override
    public void lzu() {
        if (this.cvgr == null) {
            super.lzu();
            return;
        }
        LinkedList linkedList = new LinkedList();
        this.cvgs.aaa(null, this.cvgr, linkedList);
        this.cvgs.aaa(this.cvgt, linkedList);
    }
}

