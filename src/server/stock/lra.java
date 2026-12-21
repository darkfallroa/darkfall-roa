// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class lra
extends alc {
    private List lsB = kvs.cgy();
    private att lsC;
    private att lsD;
    private SFVector3 kjs;
    private final bcs aK;
    private static final float Scale = 1.0f;
    private static SFColorRGBA lsE = new SFColorRGBA(1.0f, 0.6901961f, 0.06666667f, 1.0f);
    private static SFColorRGBA lsF = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);

    public lra(bcs bcs2, SFPoint sFPoint) {
        super(bcs2, null, sFPoint, bcs2.byg.kcL);
        this.aK = bcs2;
    }

    public final void db(SFVector3 sFVector3) {
        for (att att2 : this.lsB) {
            att2.remove();
        }
        this.lsB.clear();
        if (this.lsC != null) {
            this.lsC.remove();
        }
        if (this.lsD != null) {
            this.lsD.remove();
        }
        int n2 = ((lzk)this.aK.byg.kiB.bz((int)1, (int)1)).ang.W;
        int n3 = ((lzk)this.aK.byg.kiB.bz((int)1, (int)1)).ang.H;
        this.kjs = new SFVector3(sFVector3);
        float f2 = hip.idN.x / ((float)n2 * 1.0f);
        float f3 = hip.idN.z / ((float)n3 * 1.0f);
        float f4 = (float)this.getSize().W * f2;
        float f5 = (float)this.getSize().H * f3;
        SFVector3 sFVector32 = new SFVector3(this.kjs.x - f4 / 2.0f, 0.0f, this.kjs.z + f5 / 2.0f);
        SFVector3 sFVector33 = new SFVector3(this.kjs.x + f4 / 2.0f, 0.0f, this.kjs.z - f5 / 2.0f);
        o o2 = hip.bX(sFVector32);
        o o3 = hip.bX(sFVector33);
        for (int i2 = o2.getX(); i2 <= o3.getX(); ++i2) {
            for (int i3 = o2.getY(); i3 <= o3.getY(); ++i3) {
                o o4 = new o(i2, i3);
                lzk lzk2 = lra.b(this.aK, o4.getX(), o4.getY());
                SFVector3 sFVector34 = hip.g(o4);
                int n4 = (int)((float)(this.getSize().W / 2) - (this.kjs.x - sFVector34.x) / f2);
                int n5 = (int)((float)(this.getSize().H / 2) + (this.kjs.z - sFVector34.z) / f2);
                SFSize sFSize = new SFSize((int)((float)lzk2.ang.W * 1.0f), (int)((float)lzk2.ang.H * 1.0f));
                att att3 = new att((hnf)this.aK, (String)null, new SFPoint(n4, n5), sFSize, lzk2);
                att3.d(1.0f, 1.0f);
                att3.b(lsE);
                this.c(att3);
                this.lsB.add(att3);
            }
        }
        if (this.lsD == null) {
            this.lsD = new att((hnf)this.aK, (String)null, SFPoint.ZERO, this.getSize(), this.aK.byg.kcN);
            this.lsD.b(lsF);
        }
        this.c(this.lsD);
        if (this.lsC == null) {
            SFSize sFSize = this.aK.byg.kcM.ang;
            SFPoint sFPoint = new SFPoint((this.getSize().W - sFSize.W) / 2, (this.getSize().H - sFSize.H) / 2);
            this.lsC = new att((hnf)this.aK, (String)null, sFPoint, sFSize, this.aK.byg.kcM);
        }
        this.c(this.lsC);
    }

    private static lzk b(bcs bcs2, int n2, int n3) {
        if (n2 < 0) {
            if (n3 < 0) {
                return bcs2.byg.kdg;
            }
            if (n3 >= hip.idM.H) {
                return bcs2.byg.kdb;
            }
            return bcs2.byg.kdd;
        }
        if (n2 >= hip.idM.W) {
            if (n3 < 0) {
                return bcs2.byg.kde;
            }
            if (n3 >= hip.idM.H) {
                return bcs2.byg.kcZ;
            }
            return bcs2.byg.kdc;
        }
        if (n3 < 0) {
            return bcs2.byg.kdf;
        }
        if (n3 >= hip.idM.H) {
            return bcs2.byg.kda;
        }
        return (lzk)bcs2.byg.kiB.bz(n3, n2);
    }
}

