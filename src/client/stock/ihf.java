// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class ihf
extends kay {
    private final lev aqge;
    private final laz aqgf;
    final List aqgg;
    private final ndk aqgh;
    final /* synthetic */ ihb aqgi;

    ihf(ihb ihb2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, List list) {
        this.aqgi = ihb2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aqgg = new ArrayList();
        this.aqgh = new ihg(this);
        this.aqge = new lev((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.axaf);
        this.aal(this.aqge);
        int n = 504;
        int n2 = Math.max(1, list.size() * 32);
        this.aqgf = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n, n2), laz.bbdj);
        this.aqge.pvk().ouf().aaa(this.aqgf);
        for (int i = 0; i < list.size(); ++i) {
            ihh ihh2 = new ihh(ihb2, sFGuiDarkfall, (nfm)list.get(i), new SFPoint(0, i * 32), new SFSize(n, 30));
            this.aqgg.add(ihh2);
            this.aqgf.aal(ihh2);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.aqgi.aqfw.sqw().aaa(true, this.aqgh);
        rcq.cljf.aaa(true, this.aqgh);
        for (ihh ihh2 : this.aqgg) {
            ihh2.mzv();
        }
    }

    @Override
    public void cne() {
        this.aqgi.aqfw.sqw().aaa(false, this.aqgh);
        rcq.cljf.aaa(false, this.aqgh);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.aqge.aak(this.ovl());
    }
}

