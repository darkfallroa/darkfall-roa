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
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class qze
extends qyi {
    private static final int ckfw = 116;
    private static final int ckfx = 104;
    private static final int ckfy = 122;
    private static final int ckfz = 32;
    private static final int ckga = 4;
    private static final int ckgb = 6;
    private static final int ckgc = 6;
    private static final SimpleDateFormat ckgd = new SimpleDateFormat("HH:mm");
    private static final nkh ckge = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private final List ckgf = new ArrayList();
    private final List ckgg = new ArrayList();

    public qze(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string, 484);
    }

    @Override
    public int vxv() {
        return this.yis() * this.fof(116) + 20;
    }

    private int yis() {
        int n = 0;
        boolean bl = false;
        if (this.ckbo != null && this.ckbo.ceyz != null) {
            n = this.ckbo.ceyz.uxr().length;
        }
        if (this.ckbo != null && this.ckbo.cjxh != null) {
            bl = this.ckbo.cjxh.vwi();
        }
        return Math.max(bl ? 2 : 1, Math.min(4, n));
    }

    @Override
    protected boolean ydl() {
        return true;
    }

    @Override
    protected int ydm() {
        return this.yis() * 116 + 20;
    }

    @Override
    protected float foe(int n) {
        return (float)(n - 20) / (float)(this.yis() * 116);
    }

    @Override
    protected void ydn() {
        if (this.ckbo.cjxf != null) {
            this.ckbo.cjxf.vxp();
        }
    }

    @Override
    protected int vxu() {
        this.ckgf.clear();
        this.ckgg.clear();
        Integer[] integerArray = this.ckbo.ceyz.uxr();
        int n = 10;
        int n2 = this.fof(116);
        int n3 = this.fof(32);
        kbp kbp2 = this.aai(this.ckbo.awtk.awim);
        kbp kbp3 = this.aai(this.ckbo.awtk.awil);
        if (integerArray.length == 0) {
            kxa kxa2 = new kxa(kbp2, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
            SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10, n), new SFSize(this.vxv() - 20, this.fof(20)), kxa2, nfb.ckio.fjh());
            this.aal(sFComponentText);
            this.ckbr.add(sFComponentText);
            return n + this.fof(24);
        }
        boolean bl = this.ckbo.cjxh.vwi();
        int n4 = this.fof(bl ? 122 : 104);
        kxa kxa3 = new kxa(kbp3, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        kxa kxa4 = new kxa(kbp3, sjj.cwby, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        kxa kxa5 = new kxa(kbp3, sjj.cwcg, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        int n5 = this.yis();
        int n6 = (n5 - Math.min(n5, integerArray.length)) * n2 / 2;
        int n7 = 0;
        for (int i = 0; i < integerArray.length; ++i) {
            hsa hsa2 = hsa.cxo(integerArray[i]);
            if (hsa2 == null) continue;
            int n8 = 10 + n6 + n7 * n2;
            nkh nkh2 = hsa2.fja();
            kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(n8 + (n2 - n3) / 2, n), new SFSize(n3, n3), nkh2);
            if (nkh2 != null && nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
                kvo2.abi((float)n3 / (float)nkh2.btxx.W, (float)n3 / (float)nkh2.btxx.H);
            }
            this.aal(kvo2);
            this.ckbr.add(kvo2);
            SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(n8 + this.fof(2), n + n3 + this.fof(3)), new SFSize(n2 - this.fof(4), this.fof(14)), kxa3, hsa2.miq().fjh());
            this.aal(sFComponentText);
            this.ckbr.add(sFComponentText);
            hsf hsf2 = this.ckbo.mfz().aofz.aag(hsa2);
            SFComponentText sFComponentText2 = new SFComponentText(this.ckbo, null, new SFPoint(n8 + this.fof(2), n + n3 + this.fof(19)), new SFSize(n2 - this.fof(4), this.fof(14)), kxa4, hsf2 == null ? nfb.ckip.fjh() : String.format("%.2f / 100", Float.valueOf(hsf2.mkr())));
            this.aal(sFComponentText2);
            this.ckbr.add(sFComponentText2);
            ium ium2 = new ium(ckge, sjj.cwcx, ckge, this.ckbo.annr.amyv);
            iuk iuk2 = new iuk(this.ckbo, null, new SFPoint(n8 + this.fof(10), n + n3 + this.fof(35)), new SFSize(n2 - this.fof(20), this.fof(6)), ium2, 0.0f, 1.0f, 0.0f, new nmc("Progress"));
            this.aal(iuk2);
            iuk2.abh(0.0f, 1.0f);
            iuk2.ahn(hsf2 == null ? 0.0 : (double)((float)((double)hsf2.mkr() / 100.0)));
            this.ckbr.add(iuk2);
            if (bl) {
                float f = qxv.cjyn.ept(integerArray[i]);
                SFComponentText sFComponentText3 = new SFComponentText(this.ckbo, null, new SFPoint(n8 + this.fof(2), n + n3 + this.fof(45)), new SFSize(n2 - this.fof(4), this.fof(14)), kxa5, (String)(f > 0.0f ? String.format("%.2f", Float.valueOf(f)) + " " + nfb.ckin.fjh() : ""));
                this.aal(sFComponentText3);
                this.ckbr.add(sFComponentText3);
            }
            this.ckgf.add(new SFRectangle(n8, n, n2, n4 - this.fof(8)));
            this.ckgg.add(integerArray[i]);
            if (++n7 < n5) continue;
            n7 = 0;
            n += n4;
        }
        if (n7 != 0) {
            n += n4;
        }
        return this.eqe(n);
    }

    private int eqe(int n) {
        int n2;
        if (!this.ckbo.cjxh.vwi()) {
            return n;
        }
        List list = qxv.cjyn.vwt();
        if (list.isEmpty()) {
            return n;
        }
        kxa kxa2 = new kxa(this.aai(this.ckbo.awtk.awil), sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(10, n), new SFSize(this.vxv() - 20, 1), this.ckbo.annr.awhl);
        kvo2.abw(sjj.cwbu);
        this.aal(kvo2);
        this.ckbr.add(kvo2);
        n += this.fof(6);
        ArrayList<qxw> arrayList = new ArrayList<qxw>();
        for (n2 = 0; n2 < list.size() && arrayList.size() < 6; ++n2) {
            arrayList.add((qxw)list.get(n2));
        }
        Collections.reverse(arrayList);
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            qxw qxw2 = (qxw)arrayList.get(n2);
            String string = ckgd.format(new Date(qxw2.cjyt)) + "   " + qxw2.cjyr + "   +" + String.format("%.2f", Float.valueOf(qxw2.bdlm)) + "   (" + String.format("%.2f", Float.valueOf(qxw2.cjys)) + ")";
            SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10, n), new SFSize(this.vxv() - 20, this.fof(14)), kxa2, string);
            this.aal(sFComponentText);
            this.ckbr.add(sFComponentText);
            n += this.fof(15);
        }
        return n;
    }

    @Override
    public void lyq() {
        if (this.ydp()) {
            return;
        }
        SFPoint sFPoint = this.ovk();
        for (int i = 0; i < this.ckgf.size(); ++i) {
            SFRectangle sFRectangle = (SFRectangle)this.ckgf.get(i);
            if (sFPoint.X < sFRectangle.X || sFPoint.X >= sFRectangle.X + sFRectangle.W || sFPoint.Y < sFRectangle.Y || sFPoint.Y >= sFRectangle.Y + sFRectangle.H) continue;
            this.ckbo.ceyz.ejd((Integer)this.ckgg.get(i));
            this.vxx();
            return;
        }
        super.lyq();
    }
}

