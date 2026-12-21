// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kta
extends kay {
    private final int baaz;
    final int baba;
    private final boolean babb;
    final List babc;
    int babd;
    private float babe;
    private float babf;
    private final int babg;
    private final float babh;
    private final float babi;
    final int babj;
    private kwa babk;
    private kwa babl;
    private kwa babm;
    private SFComponentText babn;
    private SFComponentText babo;
    private SFComponentText babp;
    private SFComponentText babq;
    private kgb babr;
    private final List babs;
    private lev babt;
    private laz babu;
    private leg babv;
    private leg babw;
    private SFComponentText babx;
    private SFComponentText baby;
    private SFComponentText babz;
    private kwa baca;
    private kwa bacb;
    private static final int bacc = 12;
    private static final int bacd = 8;
    private static final int bace = 30;
    private static final int bacf = 28;
    private static final int bacg = 18;
    private static final int bach = 80;
    private static final int baci = 150;
    private static final int bacj = 26;
    private static final int back = 90;
    private static final int bacl = 30;
    private static final int bacm = 14;
    final /* synthetic */ krv bacn;

    kta(krv krv2, int n, cet cet2, int n2, int n3, SFPoint sFPoint) {
        this.bacn = krv2;
        super(krv2.azvv, null, sFPoint, new SFSize(480, 500));
        this.babs = new ArrayList();
        this.baaz = n;
        this.baba = n3 == 2 ? 2 : 1;
        this.babb = krv.dhc(n2);
        this.babj = cet2.orv;
        if (this.baba == 1) {
            this.babd = cet2.orv;
            this.babe = cet2.orw;
            this.babf = cet2.orx;
            this.babg = cet2.ory;
            this.babh = cet2.orz;
            this.babi = cet2.osa;
        } else {
            this.babd = cet2.ory;
            this.babe = cet2.orz;
            this.babf = cet2.osa;
            this.babg = cet2.orv;
            this.babh = cet2.orw;
            this.babi = cet2.orx;
        }
        this.aaa(krv2.azvv.awyn);
        this.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.babc = krv2.dhd(n2);
        this.pms();
    }

    private void pms() {
        int n;
        int n2 = 480;
        int n3 = 12;
        String string = this.baba == 1 ? nfb.bsob.fjh() : nfb.bsoc.fjh();
        SFComponentText sFComponentText = new SFComponentText(this.bacn.azvv, null, new SFPoint(12, n3), new SFSize(432, 20), this.bacn.azvv.awvu, string);
        this.aal(sFComponentText);
        kwa kwa2 = new kwa(this.bacn.azvv, null, 0, new SFPoint(446, n3 - 2), new SFSize(22, 24), this.bacn.azvv.awvu, "X");
        kwa2.ppt().aaa(true, new ktb(this));
        this.aal(kwa2);
        n3 += 34;
        if (this.baba == 2) {
            this.babn = new SFComponentText(this.bacn.azvv, null, new SFPoint(12, n3), new SFSize(456, 20), this.bacn.azvv.awvu, nfb.bsod.fjh());
            this.babn.bew(this.babj > 0);
            this.aal(this.babn);
            if (this.babj <= 0) {
                n3 += 34;
            }
        }
        SFComponentText sFComponentText2 = new SFComponentText(this.bacn.azvv, null, new SFPoint(12, n3), new SFSize(456, 18), this.bacn.azvv.awvu, nfb.bsoe.fjh());
        this.aal(sFComponentText2);
        int n4 = this.baba == 1 ? 3 : 2;
        int n5 = (456 - 8 * (n4 - 1)) / n4;
        String string2 = nfb.bsnw.fjh();
        this.babk = new kwa(this.bacn.azvv, null, 0, new SFPoint(12, n3 += 20), new SFSize(n5, 30), this.bacn.azvv.awvu, string2);
        this.babk.ppt().aaa(true, new ktc(this));
        this.aal(this.babk);
        int n6 = 12 + n5 + 8;
        if (this.baba == 1) {
            this.babl = new kwa(this.bacn.azvv, null, 0, new SFPoint(n6, n3), new SFSize(n5, 30), this.bacn.azvv.awvu, nfb.bsof.fjh());
            this.babl.ppt().aaa(true, new ktd(this));
            this.aal(this.babl);
            n6 += n5 + 8;
        }
        this.babm = new kwa(this.bacn.azvv, null, 0, new SFPoint(n6, n3), new SFSize(n5, 30), this.bacn.azvv.awvu, nfb.bsog.fjh());
        this.babm.ppt().aaa(true, new kte(this));
        this.aal(this.babm);
        this.babo = new SFComponentText(this.bacn.azvv, null, new SFPoint(12, n3 += 44), new SFSize(456, 18), this.bacn.azvv.awvu, nfb.bsoh.fjh());
        this.aal(this.babo);
        this.babq = new SFComponentText(this.bacn.azvv, null, new SFPoint(12, n3 += 20), new SFSize(456, 18), this.bacn.azvv.awvu, "");
        this.aal(this.babq);
        this.babr = new kgb(this.bacn.azvv, null, new SFPoint(12, n3 += 20), new SFSize(456, 26));
        this.babr.pen().aaa(true, new ktf(this));
        this.aal(this.babr);
        this.babt = new lev((kbr)this.bacn.azvv, null, new SFPoint(12, n3 += 30), new SFSize(456, 150), this.bacn.azvv.axad);
        this.aal(this.babt);
        int n7 = 24;
        int n8 = 432;
        this.babu = new laz(this.bacn.azvv, null, SFPoint.ZERO, new SFSize(n8, Math.max(150, this.babc.size() * n7)), this.bacn.azvv.axac);
        this.babt.pvk().ouf().aaa(this.babu);
        this.babs.clear();
        int n9 = 0;
        for (n = 0; n < this.babc.size(); ++n) {
            azm azm2 = (azm)this.babc.get(n);
            kwa kwa3 = new kwa(this.bacn.azvv, null, n, new SFPoint(0, n9), new SFSize(n8, n7), this.bacn.azvv.awvu, azm2.Name);
            kwa3.ppt().aaa(true, new ktg(this, azm2));
            this.babu.aal(kwa3);
            this.babs.add(kwa3);
            n9 += n7;
        }
        this.babu.ahm(n8, Math.max(150, n9));
        this.babp = new SFComponentText(this.bacn.azvv, null, new SFPoint(12, n3 += 164), new SFSize(456, 18), this.bacn.azvv.awvu, nfb.bsoi.fjh());
        this.aal(this.babp);
        n = 12;
        int n10 = n + 38;
        int n11 = n10 + 80 + 16;
        int n12 = n11 + 38;
        this.babx = new SFComponentText(this.bacn.azvv, null, new SFPoint(n, (n3 += 20) + 4), new SFSize(36, 18), this.bacn.azvv.awvu, nfb.bsoj.fjh());
        this.aal(this.babx);
        this.babv = new leg(this.bacn.azvv, null, new SFPoint(n10, n3), new SFSize(80, 28), this.bacn.azvv.axbz, 0.0, 6.0, this.babe, 2, 0.01);
        this.aal(this.babv);
        this.baby = new SFComponentText(this.bacn.azvv, null, new SFPoint(n11, n3 + 4), new SFSize(36, 18), this.bacn.azvv.awvu, nfb.bsok.fjh());
        this.aal(this.baby);
        this.babw = new leg(this.bacn.azvv, null, new SFPoint(n12, n3), new SFSize(80, 28), this.bacn.azvv.axbz, 0.0, 6.0, this.babf, 2, 0.01);
        this.aal(this.babw);
        this.babz = new SFComponentText(this.bacn.azvv, null, new SFPoint(12, n3 += 30), new SFSize(456, 18), this.bacn.azvv.awvu, nfb.bsol.fjh());
        this.aal(this.babz);
        this.baca = new kwa(this.bacn.azvv, null, 0, new SFPoint(0, 0), new SFSize(90, 30), this.bacn.azvv.awvu, "OK");
        this.baca.ppt().aaa(true, new kth(this));
        this.aal(this.baca);
        this.bacb = new kwa(this.bacn.azvv, null, 0, new SFPoint(0, 0), new SFSize(90, 30), this.bacn.azvv.awvu, nfb.bsny.fjh());
        this.bacb.ppt().aaa(true, new kti(this));
        this.aal(this.bacb);
        this.pmt();
    }

    void pmt() {
        boolean bl = this.babd > 0;
        this.aaa(this.babk, this.babd == -1);
        if (this.babl != null) {
            this.aaa(this.babl, this.babd == 0);
        }
        this.aaa(this.babm, this.babd > 0);
        if (this.babt != null) {
            this.babt.bew(!bl);
        }
        if (this.babo != null) {
            this.babo.bew(!bl);
        }
        if (this.babr != null) {
            this.babr.bew(!bl);
        }
        if (this.babq != null) {
            this.babq.bdx(nfb.bsom.aad(new nly(this.dhe(this.babd))).fjh());
            this.babq.bew(!bl);
        }
        if (this.babp != null) {
            this.babp.bew(!bl);
        }
        if (this.babv != null) {
            this.babv.bew(!bl);
        }
        if (this.babw != null) {
            this.babw.bew(!bl);
        }
        if (this.babx != null) {
            this.babx.bew(!bl);
        }
        if (this.baby != null) {
            this.baby.bew(!bl);
        }
        if (this.babz != null) {
            this.babz.bew(!bl);
        }
        int n = 458;
        int n2 = 280;
        int n3 = 378;
        if (this.baca != null) {
            this.baca.abk(new SFPoint(n2, n));
        }
        if (this.bacb != null) {
            this.bacb.abk(new SFPoint(n3, n));
        }
    }

    void pmu() {
        if (this.babu == null) {
            return;
        }
        String string = this.babr != null ? this.babr.getText() : null;
        String string2 = string == null ? "" : string.trim().toLowerCase();
        int n = 24;
        int n2 = 432;
        int n3 = 0;
        for (int i = 0; i < this.babs.size() && i < this.babc.size(); ++i) {
            SFComponent sFComponent = (SFComponent)this.babs.get(i);
            azm azm2 = (azm)this.babc.get(i);
            boolean bl = string2.length() == 0 || azm2.Name.toLowerCase().contains(string2);
            sFComponent.bew(!bl);
            if (!bl) continue;
            sFComponent.abk(new SFPoint(0, n3));
            n3 += n;
        }
        this.babu.ahm(n2, Math.max(150, n3));
    }

    private void aaa(kwa kwa2, boolean bl) {
        if (kwa2 == null) {
            return;
        }
        if (bl) {
            kwa2.abo(new SFColorRGBA(50, 70, 100, 255));
        } else {
            kwa2.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        }
    }

    private String dhe(int n) {
        if (n <= 0) {
            return nfb.bsnx.fjh();
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n);
        return azm2 != null ? azm2.Name : nfb.bsoq.aad(new nls(n)).fjh();
    }

    void pmr() {
        float f;
        float f2;
        int n;
        float f3;
        float f4;
        int n2;
        float f5;
        if (this.bacn.azuh == null) {
            this.close();
            return;
        }
        float f6 = this.babv != null && this.babd > 0 ? (float)this.babv.pvh().oub() : 0.0f;
        float f7 = f5 = this.babw != null && this.babd > 0 ? (float)this.babw.pvh().oub() : 0.0f;
        if (this.baba == 1) {
            n2 = this.babd;
            f4 = f6;
            f3 = f5;
            n = n2 > 0 && this.babb ? this.babg : -1;
            f2 = n > 0 ? this.babh : 0.0f;
            f = n > 0 ? this.babi : 0.0f;
        } else {
            n2 = this.babg;
            f4 = this.babg > 0 ? this.babh : 0.0f;
            f3 = this.babg > 0 ? this.babi : 0.0f;
            n = this.babg > 0 && this.babb && this.babd > 0 ? this.babd : -1;
            f2 = n > 0 ? f6 : 0.0f;
            f = n > 0 ? f5 : 0.0f;
        }
        this.bacn.azuh.aaa(this.baaz, n2, f4, f3, n, f2, f);
        this.close();
    }

    void close() {
        this.bacn.azws = null;
        this.bacn.pmq();
        this.ous();
    }
}

