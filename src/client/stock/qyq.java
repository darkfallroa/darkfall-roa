// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qyq
extends qyi {
    private static final int ckel = 440;
    private static final int ckdm = 3;
    private static final int ckdn = 12;
    private static final int ckdo = 46;
    private static final SimpleDateFormat ckdp = new SimpleDateFormat("HH:mm");
    private int ckdq = 0;

    public qyq(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string, 440);
    }

    @Override
    public int vxv() {
        return this.fof(440);
    }

    @Override
    protected boolean ydl() {
        return true;
    }

    @Override
    protected int ydm() {
        return 440;
    }

    @Override
    protected void ydn() {
        if (this.ckbo.cjxe != null) {
            this.ckbo.cjxe.vxp();
        }
    }

    @Override
    public void vxw() {
        this.ckdq = 0;
    }

    @Override
    protected int vxu() {
        SFComponentText sFComponentText;
        int n;
        List list = qxs.cjxw.vwn();
        int n2 = 10;
        int n3 = this.vxv();
        int n4 = this.fof(46);
        int n5 = this.fof(3);
        kbp kbp2 = this.aai(this.ckbo.awtk.awim);
        int n6 = n3 - 20 - n4;
        if (list.isEmpty()) {
            kxa kxa2 = new kxa(kbp2, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
            SFComponentText sFComponentText2 = new SFComponentText(this.ckbo, null, new SFPoint(10, n2), new SFSize(n3 - 20, this.fof(20)), kxa2, nfb.ckis.fjh());
            this.aal(sFComponentText2);
            this.ckbr.add(sFComponentText2);
            return n2 + this.fof(20);
        }
        int n7 = Math.max(0, list.size() - 12);
        if (this.ckdq > n7) {
            this.ckdq = n7;
        }
        kxa kxa3 = new kxa(kbp2, sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        ArrayList<qxt> arrayList = new ArrayList<qxt>();
        for (n = this.ckdq; n < list.size() && arrayList.size() < 12; ++n) {
            arrayList.add((qxt)list.get(n));
        }
        Collections.reverse(arrayList);
        for (n = 0; n < arrayList.size(); ++n) {
            qxt qxt2 = (qxt)arrayList.get(n);
            hkc hkc2 = new hkc(this.ckbo.anur.anyk, "", kbp2, SFColorRGBA.BRIGHT_WHITE, false, 0L);
            hkc2.aah(qxt2.cjya, n6, n6 / 2);
            sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10, n2), new SFSize(n4, this.fof(16)), kxa3, ckdp.format(new Date(qxt2.cjyc)));
            this.aal(sFComponentText);
            this.ckbr.add(sFComponentText);
            icc icc2 = new icc(this.ckbo, null, new SFPoint(10 + n4, n2), SFSize.btwg, hkc2, true);
            this.aal(icc2);
            this.ckbr.add(icc2);
            int n8 = hkc2.lzt();
            icc2.aaj(10 + n4, n2, n6, n8);
            n2 += n8 + n5;
        }
        if (list.size() > 12) {
            kxa kxa4 = new kxa(kbp2, sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
            int n9 = this.ckdq + 1;
            int n10 = Math.min(this.ckdq + 12, list.size());
            sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10, n2 + 2), new SFSize(this.fof(220), this.fof(20)), kxa4, n9 + "-" + n10 + " of " + list.size() + "  (scroll to see more)");
            this.aal(sFComponentText);
            this.ckbr.add(sFComponentText);
        }
        return list.size() > 12 ? n2 + this.fof(24) : n2;
    }

    @Override
    public boolean cww(int n) {
        int n2 = this.ckdq;
        this.ckdq = Math.max(0, this.ckdq - (n > 0 ? 1 : -1));
        if (this.ckdq != n2) {
            this.vxx();
        }
        return true;
    }
}

