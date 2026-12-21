// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jpd
extends alc {
    private final hcz cIH = new bcx(this);
    private final hcz cII = new bda(this);
    private final jat jNg;
    private att cIJ;
    private boolean jNh = true;
    private final ArrayList jNi;
    private ArrayList jNj = kvs.cgy();
    private final SFPoint jNk = new SFPoint(0, 0);

    public jpd(bcs bcs2, String string, SFPoint sFPoint, hcz hcz2) {
        super(bcs2, string, sFPoint, SFSize.llm);
        amh amh2 = bcs2.cN();
        this.jNi = new ArrayList();
        kcc kcc2 = this.cM().byg;
        this.jNi.add(new enf(eab.eVk, amh2.aHN.kNW.aEF, kcc2.jZz));
        this.jNi.add(new enf(eab.eVq, amh2.aHN.kNV.aEF, kcc2.jZq));
        this.jNi.add(new enf(eab.eVs, bcs2.bAd.fwf, kcc2.jZC));
        this.jNi.add(new enf(eab.eVu, bcs2.bAe.fwf, kcc2.jZD));
        this.jNi.add(new enf(eab.eVw, bcs2.bzR.fwf, kcc2.jZw));
        this.jNi.add(new enf(eab.eVy, bcs2.bzJ.fwf, kcc2.jZt));
        this.jNi.add(new enf(eab.eVm, bcs2.bAj.fwf, kcc2.jZF));
        this.jNi.add(new enf(eab.eVo, bcs2.bzT.fwf, kcc2.jZx));
        this.jNi.add(new enf(eab.eVA, bcs2.bAo.fwf, kcc2.jZA));
        this.jNi.add(new enf(eab.eVn, bcs2.bAh.fwf, kcc2.jZE));
        this.jNi.add(new enf(eab.eVp, bcs2.bAB.aEF, kcc2.jZs));
        this.jNi.add(new enf(eab.eVt, bcs2.bzP.fwf, kcc2.jZv));
        this.jNi.add(new enf(eab.eVx, bcs2.bzU.fwf, kcc2.jZy));
        this.jNi.add(new enf(eab.eVr, bcs2.bzK.fwf, kcc2.jZu));
        this.jNi.add(new enf(eab.eVz, this.cII, kcc2.jZB));
        if ((this.jNi.size() & 1) != 0) {
            this.jNi.add(new enf(lns.loC, this.cIH, kcc2.jZq));
        }
        bjl bjl2 = this.cM().Tm;
        kcc kcc3 = this.cM().byg;
        int n2 = this.jNk.X + 12;
        int n3 = this.jNk.Y + 0;
        this.cIJ = new att((hnf)this.cM(), (String)null, new SFPoint(n2, n3), kcc3.jZo.ang, lzk.lEn);
        this.c(this.cIJ);
        n2 = this.jNk.X + 0;
        n3 = this.jNk.Y + 9;
        this.jNg = new jat(this.fvt, null, new SFPoint(n2, n3), kcc3.jZp.ang, SFControlButton$Mode.Click, bjl2, kcc3.jZp);
        this.jNg.eB().a(true, hcz2);
        this.c(this.jNg);
        if (this.jNh) {
            this.bTm();
        } else {
            this.bTn();
        }
    }

    public void bTl() {
        if (this.jNh) {
            this.bTn();
        } else {
            this.bTm();
        }
    }

    private void bTm() {
        this.jNh = true;
        int n2 = 8;
        int n3 = 2;
        SFSize sFSize = new SFSize(32, 32);
        this.e(new SFSize(100 + sFSize.W * n2, 15 + sFSize.H * n3));
        if (!this.jNj.isEmpty()) {
            assert (this.cIJ != null);
            this.cIJ.b(this.cM().byg.jZo);
            for (jat jat2 : this.jNj) {
                jat2.ht(false);
            }
            return;
        }
        this.cIJ.b(this.cM().byg.jZo);
        bjl bjl2 = this.cM().Tm;
        int n4 = 0;
        n4 = 0;
        int n5 = this.jNk.Y + 5;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n6 = this.jNk.X + 56;
            for (int i3 = 0; i3 < n2; ++i3) {
                enf enf2 = (enf)this.jNi.get(n4);
                if (n4 >= this.jNi.size()) break;
                jat jat3 = new jat(this.fvt, null, new SFPoint(n6, n5), sFSize, SFControlButton$Mode.Click, bjl2, enf2.ftk);
                jat3.eB().a(true, enf2.buG);
                this.jNj.add(jat3);
                this.c(jat3);
                n6 += sFSize.W + 1;
                ++n4;
            }
            n5 += sFSize.H + 1;
        }
    }

    private void bTn() {
        this.jNh = false;
        if (!this.jNj.isEmpty()) {
            this.cIJ.b(lzk.lEn);
            for (jat jat2 : this.jNj) {
                jat2.ht(true);
            }
        }
        this.e(new SFSize(64, 74));
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    public boolean isExpanded() {
        return this.jNh;
    }

    @Override
    protected void cK() {
        SFPoint sFPoint = this.aFW();
        if (this.a((eqi)this.jNg, sFPoint)) {
            LinkedList<az> linkedList = new LinkedList<az>();
            linkedList.add(new az(this.cM().dED, eab.eVB.h()));
            this.fvt.a(null, linkedList);
            return;
        }
        int n2 = this.jNj.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jat jat2 = (jat)this.jNj.get(i2);
            if (!this.a((eqi)jat2, sFPoint)) continue;
            LinkedList<az> linkedList = new LinkedList<az>();
            linkedList.add(new az(this.cM().dED, ((enf)this.jNi.get((int)i2)).bkL.h()));
            this.fvt.a(null, linkedList);
            return;
        }
        super.cK();
    }
}

