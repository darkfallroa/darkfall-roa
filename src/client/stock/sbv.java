// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sbv
extends kay {
    private final int cuga;
    private final int cugb;
    final /* synthetic */ sbs cugc;

    sbv(sbs sbs2, int n, int n2, SFPoint sFPoint, SFSize sFSize, boolean bl, kbp kbp2) {
        this.cugc = sbs2;
        super(sbs2.cufk, null, sFPoint, sFSize);
        this.cuga = n;
        this.cugb = n2;
        if (bl) {
            sbs2.aaa((kay)this, n, (sFSize.W - 16) / 2, 2, 16);
            sbs2.aaa(this, 0, 17, sFSize.W, 12, kbp2, n2 > 0 ? sjj.cwcg : sjj.cwcf, SFComponentText$ALIGNMENT_X.CENTER, sbs.fon(n2));
        } else {
            sbs2.aaa((kay)this, n, 1, 6, 18);
        }
    }

    @Override
    public void lzu() {
        super.lzu();
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.cugc.cufk.axbn, sbs.cufh[this.cuga].fjh() + " " + sbs.fon(this.cugb)));
        arrayList.add(new kdu(this.cugc.cufk.cfun, sbs.cufi[this.cuga].fjh()));
        this.cugc.cufk.aaa(null, arrayList);
    }
}

