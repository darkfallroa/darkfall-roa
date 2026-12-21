// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class rmg {
    public static final float cocp = 600.0f;
    public static final float cocq = 30.0f;
    public final rmq cocr;
    public final SFVector3 cocs;
    public final SFVector3 coct;
    public final SFVector3[] blir;
    public final float yol;
    public final boolean cocu;

    private rmg(rmq rmq2, SFVector3 sFVector3, SFVector3 sFVector32, SFVector3[] sFVector3Array, float f, boolean bl) {
        this.cocr = rmq2;
        this.cocs = sFVector3;
        this.coct = sFVector32;
        this.blir = sFVector3Array;
        this.yol = f;
        this.cocu = bl;
    }

    public static rmg aaa(rmq rmq2, SFVector3 sFVector3, SFVector3 sFVector32, int n) {
        float f;
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        SFVector3 sFVector34 = new SFVector3(sFVector32.x * rmq2.cofg, sFVector32.y * rmq2.cofg, sFVector32.z * rmq2.cofg);
        float f2 = rmq2.xcn();
        float f3 = f = rmq2.cofi > 0.0f ? rmk.aaw(sFVector34, rmq2.cofi) : Float.POSITIVE_INFINITY;
        float f4 = f2 > 1.0E-6f ? (float)(((double)sFVector34.y + Math.sqrt((double)sFVector34.y * (double)sFVector34.y + 2.0 * (double)f2 * 600.0)) / (double)f2) : (sFVector34.y < -1.0E-4f ? 600.0f / -sFVector34.y : Float.POSITIVE_INFINITY);
        float f5 = Math.min(30.0f, Math.min(f, f4));
        boolean bl = f <= f4 && f <= 30.0f;
        int n2 = Math.max(1, n);
        SFVector3[] sFVector3Array = new SFVector3[n2 + 1];
        for (int i = 0; i <= n2; ++i) {
            sFVector3Array[i] = rmk.aab(sFVector33, sFVector34, f2, f5 * (float)i / (float)n2);
        }
        return new rmg(rmq2, sFVector33, sFVector34, sFVector3Array, f5, bl);
    }

    public SFVector3 bfo(float f) {
        return rmk.aab(this.cocs, this.coct, this.cocr.xcn(), f);
    }

    public ngy[] xcf() {
        ngy[] ngyArray = new ngy[this.blir.length - 1];
        for (int i = 0; i < ngyArray.length; ++i) {
            SFVector3 sFVector3 = this.blir[i];
            SFVector3 sFVector32 = this.blir[i + 1];
            SFVector3 sFVector33 = new SFVector3(sFVector32.x - sFVector3.x, sFVector32.y - sFVector3.y, sFVector32.z - sFVector3.z);
            float f = sFVector33.length();
            ngy ngy2 = new ngy();
            ngy2.avv = new SFVector3(sFVector3);
            if (f < 1.0E-4f) {
                ngy2.Direction = new SFVector3(0.0f, -1.0f, 0.0f);
                ngy2.Length = 0.01f;
            } else {
                ngy2.Direction = new SFVector3(sFVector33.x / f, sFVector33.y / f, sFVector33.z / f);
                ngy2.Length = f;
            }
            ngyArray[i] = ngy2;
        }
        return ngyArray;
    }

    public rmh aab(neu[] neuArray) {
        if (neuArray == null) {
            return null;
        }
        neu neu2 = null;
        int n = this.blir.length - 1;
        for (neu neu3 : neuArray) {
            if (neu3 == null || neu3.bpgz < 0 || neu3.bpgz >= n || neu2 != null && neu3.bpgz >= neu2.bpgz && (neu3.bpgz != neu2.bpgz || !(neu3.avy < neu2.avy))) continue;
            neu2 = neu3;
        }
        if (neu2 == null) {
            return null;
        }
        ngy ngy2 = this.xcf()[neu2.bpgz];
        float f = Math.max(0.0f, Math.min(ngy2.Length, neu2.avy));
        float f2 = ((float)neu2.bpgz + f / ngy2.Length) * this.yol / (float)n;
        SFVector3 sFVector3 = neu2.WorldPosition != null ? new SFVector3(neu2.WorldPosition) : new SFVector3(ngy2.avv.x + ngy2.Direction.x * f, ngy2.avv.y + ngy2.Direction.y * f, ngy2.avv.z + ngy2.Direction.z * f);
        return new rmh(sFVector3, f2);
    }
}

