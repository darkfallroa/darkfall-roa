// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qhs
extends kpb
implements kpg {
    final hyl alrl;
    kpf alrm;
    private final kpe cexd;
    private static final int cexe = 24;
    private static final int cexf = 6;
    private static final int cexg = 30;
    private static final int cexh = 180;
    private static final int cexi = 110;
    private static final int cexj = 10;
    private final Map cexk = new LinkedHashMap();

    public qhs(hyl hyl2, kpf kpf2, SFPoint sFPoint, int n) {
        super((kbr)hyl2.apde, null, sFPoint, new SFSize(n, qhs.uxl()), hyl2.apde.axau);
        this.alrl = hyl2;
        this.alrm = kpf2;
        this.cexd = this.alrl.apde.axat;
        int n2 = this.cexd.aznh.Y;
        this.aal(new SFComponentText(this.alrl.apde, null, new SFPoint(this.cexd.aznh.X, n2), new SFSize(this.ovt() - this.cexd.aznh.X * 2, 24), this.alrl.apde.awwe, "Category / Channel"));
        n2 += 30;
        for (String string : qjt.uza()) {
            qhu qhu2 = new qhu(string);
            this.cexk.put(string, qhu2);
            this.aal(new SFComponentText(this.alrl.apde, null, new SFPoint(this.cexd.aznh.X, n2), new SFSize(180, 24), this.alrl.apde.awvu, qjt.ccr(string)));
            int n3 = this.cexd.aznh.X + 180 + 10;
            String string2 = qjs.cfjb.ccl(string);
            if (string2 == null) {
                string2 = qjt.ccs(string);
            }
            qhu2.cexo = new ldc(this.alrl.apde, null, new SFPoint(n3, n2), new SFSize(110, 24), this.alrl.apde.axcm, this.alrl.apde.axci, 110, new qht(this, qhu2));
            for (hyi hyi2 : SFGamelogicInfo.btdi) {
                qhu2.cexo.bbll.bef(hyi2.apcl);
            }
            qhu2.cexo.bbks.dem(this.ayw(string2));
            this.aal(qhu2.cexo);
            n2 += 30;
        }
    }

    private static int uxl() {
        return 60 + (qjt.uza().size() + 1) * 30;
    }

    private int ayw(String string) {
        for (int i = 0; i < SFGamelogicInfo.btdi.size(); ++i) {
            if (!((hyi)SFGamelogicInfo.btdi.get((int)i)).apcl.equalsIgnoreCase(string)) continue;
            return i;
        }
        return 0;
    }

    @Override
    public void mak() {
        for (qhu qhu2 : this.cexk.values()) {
            String string = ((hyi)SFGamelogicInfo.btdi.get((int)qhu2.cexo.bbks.pca())).apcl;
            if (string.equalsIgnoreCase(qjt.ccs(qhu2.cexn))) {
                qjs.cfjb.ccn(qhu2.cexn);
                continue;
            }
            qjs.cfjb.aah(qhu2.cexn, null, string);
        }
        qjs.cfjb.hkh();
        this.alrm.psm();
    }

    @Override
    public void mal() {
        for (qhu qhu2 : this.cexk.values()) {
            qhu2.cexo.bbks.dem(this.ayw(qjt.ccs(qhu2.cexn)));
        }
        this.alrm.psm();
    }

    @Override
    public void mam() {
        for (qhu qhu2 : this.cexk.values()) {
            String string = qjs.cfjb.ccl(qhu2.cexn);
            if (string == null) {
                string = qjt.ccs(qhu2.cexn);
            }
            qhu2.cexo.bbks.dem(this.ayw(string));
        }
        this.alrm.psm();
    }

    @Override
    public boolean man() {
        for (qhu qhu2 : this.cexk.values()) {
            String string = ((hyi)SFGamelogicInfo.btdi.get((int)qhu2.cexo.bbks.pca())).apcl;
            if (string.equalsIgnoreCase(qjt.ccs(qhu2.cexn))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean mao() {
        for (qhu qhu2 : this.cexk.values()) {
            String string;
            String string2 = qjs.cfjb.ccl(qhu2.cexn);
            if (string2 == null) {
                string2 = qjt.ccs(qhu2.cexn);
            }
            if ((string = ((hyi)SFGamelogicInfo.btdi.get((int)qhu2.cexo.bbks.pca())).apcl).equalsIgnoreCase(string2)) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean isValid() {
        return true;
    }
}

