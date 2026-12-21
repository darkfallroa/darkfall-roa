// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bol
extends alc {
    private final hcz cIH = new cae(this);
    private final hcz cII = new cal(this);
    private final att cIJ;

    public bol(bcs bcs2, String string, SFPoint sFPoint) {
        super(bcs2, string, sFPoint, SFSize.llm);
        int n2;
        amh amh2 = bcs2.cN();
        ArrayList<kvf> arrayList = new ArrayList<kvf>();
        arrayList.add(new kvf(eab.eVk, amh2.aHN.kNW.aEF));
        arrayList.add(new kvf(eab.eVA, bcs2.bAo.fwf));
        arrayList.add(new kvf(eab.eVm, bcs2.bAj.fwf));
        arrayList.add(new kvf(eab.eVn, bcs2.bAh.fwf));
        arrayList.add(new kvf(eab.eVo, bcs2.bzT.fwf));
        arrayList.add(new kvf(eab.eVp, bcs2.bAB.aEF));
        arrayList.add(new kvf(eab.eVq, amh2.aHN.kNV.aEF));
        arrayList.add(new kvf(eab.eVr, bcs2.bzK.fwf));
        arrayList.add(new kvf(eab.eVs, bcs2.bAd.fwf));
        arrayList.add(new kvf(eab.eVt, bcs2.bzP.fwf));
        arrayList.add(new kvf(eab.eVu, bcs2.bAe.fwf));
        arrayList.add(new kvf(eab.eVw, bcs2.bzR.fwf));
        arrayList.add(new kvf(eab.eVx, bcs2.bzU.fwf));
        arrayList.add(new kvf(eab.eVy, bcs2.bzJ.fwf));
        arrayList.add(new kvf(eab.eVz, this.cII));
        if ((arrayList.size() & 1) != 0) {
            arrayList.add(new kvf(lns.loC, this.cIH));
        }
        int n3 = 2;
        int n4 = (arrayList.size() + (n3 - 1)) / n3;
        duq duq2 = bcs2.kEa;
        int n5 = 0;
        int n6 = 0;
        String[][] stringArray = new String[n4][n3];
        int n7 = 0;
        for (int i2 = 0; i2 < n4; ++i2) {
            for (n2 = 0; n2 < n3 && n7 < arrayList.size(); ++n2) {
                String string2;
                stringArray[i2][n2] = string2 = ((kvf)arrayList.get((int)n7++)).bkL.h();
                SFSize sFSize = this.fvt.b(duq2.eqb.axJ, string2);
                n5 = Math.max(n5, sFSize.W);
                n6 = Math.max(n6, sFSize.H);
            }
        }
        SFSize sFSize = duq2.d(new SFSize(n5, n6));
        this.aJ(sFSize.W * n3, sFSize.H * n4);
        this.cIJ = new att((hnf)bcs2, (String)null, SFPoint.ZERO, this.getSize(), this.cM().kCZ.aqT);
        this.c(this.cIJ);
        n7 = 0;
        n2 = 0;
        for (int i3 = 0; i3 < n4; ++i3) {
            int n8 = 0;
            for (int i4 = 0; i4 < n3 && n7 < arrayList.size(); ++i4) {
                bua bua2 = new bua(this.fvt, null, new SFPoint(n8, n2), sFSize, SFControlButton$Mode.Click, duq2, stringArray[i3][i4]);
                bua2.eB().a(true, ((kvf)arrayList.get((int)n7++)).buG);
                this.c(bua2);
                n8 += sFSize.W;
            }
            n2 += sFSize.H;
        }
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }
}

