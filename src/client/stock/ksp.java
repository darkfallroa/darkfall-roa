// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ksp
extends kvo {
    final /* synthetic */ SFGuiDarkfall ceru;
    final /* synthetic */ hry cerv;
    final /* synthetic */ nkh cerw;

    ksp(krv krv2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, SFGuiDarkfall sFGuiDarkfall, hry hry2, nkh nkh3) {
        this.ceru = sFGuiDarkfall;
        this.cerv = hry2;
        this.cerw = nkh3;
        super(kbr2, string, sFPoint, sFSize, nkh2);
    }

    @Override
    public void lzu() {
        LinkedList linkedList = new LinkedList();
        this.ceru.aaa(null, this.cerv, linkedList);
        this.ceru.aaa(this.cerw, linkedList);
    }
}

