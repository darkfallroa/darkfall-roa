// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sbw
extends kay {
    private final int cugd;
    private final int cuge;
    final /* synthetic */ sbs cugf;

    sbw(sbs sbs2, int n, int n2, SFPoint sFPoint, int n3) {
        this.cugf = sbs2;
        super(sbs2.cufk, null, sFPoint, new SFSize(n3, 20));
        this.cugd = n;
        this.cuge = n2;
        SFGuiDarkfall sFGuiDarkfall = sbs2.cufk;
        sbs2.aaa((kay)this, n, 0, 2, 16);
        sbs2.aaa(this, 24, 0, n3 - 16 - 8, 20, sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, sbs.cufh[n].fjh());
        sbs2.aaa(this, 0, 0, n3, 20, sFGuiDarkfall.awtk.awit, n2 > 0 ? sjj.cwby : sjj.cwcf, SFComponentText$ALIGNMENT_X.RIGHT, sbs.fon(n2));
    }

    @Override
    public void lzu() {
        super.lzu();
        SFGuiDarkfall sFGuiDarkfall = this.cugf.cufk;
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(sFGuiDarkfall.axbn, sbs.cufh[this.cugd].fjh() + " " + sbs.fon(this.cuge)));
        arrayList.add(new kdu(sFGuiDarkfall.cfun, sbs.cufi[this.cugd].fjh()));
        sFGuiDarkfall.aaa(null, arrayList);
    }
}

