// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sjh {
    private final lev cwbd;
    private final laz cwbe;
    private final List cwbf = new ArrayList();
    private final int cwbg;
    private final int cwbh;
    private final int cwbi;
    private final kwy cwbj;
    private String cwbk = null;
    final /* synthetic */ qss cwbl;

    sjh(qss qss2, int n, int n2, int n3, int n4, int n5, kwy kwy2) {
        this.cwbl = qss2;
        this.cwbg = n4;
        this.cwbh = n3 - 16;
        this.cwbi = n5;
        this.cwbj = kwy2;
        this.cwbd = new lev((kbr)qss2.chno, null, new SFPoint(n, n2), new SFSize(n3, n4), qss2.chno.cwfd);
        this.cwbe = new laz(qss2.chno, null, SFPoint.ZERO, new SFSize(this.cwbh, n4), laz.bbdj);
        this.cwbd.pvk().ouf().aaa(this.cwbe);
        qss2.aah(this.cwbd);
    }

    void aaa(List list, List list2, String string) {
        String string2;
        String string3 = string2 = list.isEmpty() ? "empty:" + string : list.toString() + list2.toString();
        if (string2.equals(this.cwbk)) {
            return;
        }
        this.cwbk = string2;
        for (SFComponentText sFComponentText : this.cwbf) {
            sFComponentText.ous();
        }
        this.cwbf.clear();
        if (list.isEmpty()) {
            this.aab(new SFComponentText(this.cwbl.chno, null, SFPoint.ZERO, new SFSize(this.cwbh, 18), this.cwbl.choe, string));
            this.cwbe.ddx(this.cwbg);
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            this.aab(new SFComponentText(this.cwbl.chno, null, new SFPoint(0, i * 18), new SFSize(this.cwbh - this.cwbi - 6, 18), this.cwbl.chog, (String)list.get(i)));
            this.aab(new SFComponentText(this.cwbl.chno, null, new SFPoint(this.cwbh - this.cwbi, i * 18), new SFSize(this.cwbi, 18), this.cwbj, i < list2.size() ? (String)list2.get(i) : ""));
        }
        this.cwbe.ddx(Math.max(this.cwbg, list.size() * 18));
    }

    private void aab(SFComponentText sFComponentText) {
        this.cwbe.aal(sFComponentText);
        this.cwbf.add(sFComponentText);
    }
}

