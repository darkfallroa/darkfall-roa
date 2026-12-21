// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fcm {
    final String ffm;
    final fgs fWg;
    final long blX;
    int fWh = -1;
    int fWi = -1;
    int fWj = -1;
    afe fWk = null;
    ecv aoR;
    final /* synthetic */ byd fWl;

    fcm(byd byd2, String string, dhe dhe2, SFColorRGBA sFColorRGBA, long l2) {
        this.fWl = byd2;
        this.ffm = string;
        this.fWg = new fgs(dhe2, sFColorRGBA);
        this.blX = l2;
        this.aoR = new ecv(byd2.del.ffv.aK.bAB.aoQ, string, dhe2, sFColorRGBA, false, l2);
    }

    int sy(int n2) {
        if (n2 == this.fWj) {
            return this.fWi;
        }
        this.fWj = n2;
        this.aoR.aC(n2, n2 / 2);
        this.fWi = this.aoR.aAJ();
        return this.fWi;
    }

    ecv sz(int n2) {
        this.sy(n2);
        return this.aoR;
    }

    afe c(SFPoint sFPoint, SFSize sFSize) {
        this.sy(sFSize.W);
        if (this.fWk == null) {
            this.fWk = new afe(this.fWl.del.ffv.aK, "Chat Entry", sFPoint, sFSize, this.aoR, true);
            this.fWl.c(this.fWk);
        } else {
            this.fWk.x(sFPoint);
            this.fWk.e(sFSize);
        }
        return this.fWk;
    }

    void aMT() {
        if (this.fWk != null) {
            this.fWk.remove();
            this.fWk = null;
        }
    }
}

