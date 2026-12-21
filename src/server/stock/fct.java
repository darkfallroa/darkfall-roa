// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fct {
    private fju fWx = null;
    private float fWy = 5.0f;
    private float fWz = 50.0f;
    private List fWA = null;
    private Random fWB = new Random();
    private fge[] fWC = null;

    public fct(fju fju2, int n2, float f2, float f3) {
        this.fWx = fju2;
        this.fWz = f2;
        this.fWy = f3;
        this.init();
        for (fge fge2 : this.fWC = new fge[n2]) {
            fge2 = new fge(this, null);
            fge2.gbL = this.fWB.nextInt(this.fWA.size());
            this.a(fge2);
        }
    }

    public List a(SFGameTime sFGameTime, Set set, SFVector3[] sFVector3Array) {
        LinkedList<Integer> linkedList = new LinkedList<Integer>();
        assert (sFVector3Array.length == this.fWC.length);
        float f2 = (float)sFGameTime.FrameTime * this.fWz;
        for (int i2 = 0; i2 < this.fWC.length; ++i2) {
            fge fge2 = this.fWC[i2];
            if (set.contains(i2)) {
                this.a(fge2);
            }
            sFVector3Array[i2].set((SFVector3)this.fWA.get(fge2.gbL));
            if (fge2.gbM >= 1.0 && fge2.gbN != -1.0f) {
                fge2.gbN = (float)((double)fge2.gbN - sFGameTime.FrameTime);
                if (!(fge2.gbN <= 0.0f)) continue;
                fge2.gbN = -1.0f;
                linkedList.add(i2);
                continue;
            }
            double d2 = SFVector3.distance((SFVector3)this.fWA.get(fge2.gbK), (SFVector3)this.fWA.get(fge2.gbL));
            assert (d2 > 0.0);
            fge2.gbM += (double)f2 / d2;
            if (!(fge2.gbM < 1.0)) continue;
            SFVector3.lerpOut((SFVector3)this.fWA.get(fge2.gbK), (SFVector3)this.fWA.get(fge2.gbL), (float)fge2.gbM, sFVector3Array[i2]);
            sFVector3Array[i2].x = izc.r(16384.0f * sFVector3Array[i2].x, -16384.0f, 16384.0f);
            sFVector3Array[i2].z = izc.r(16384.0f * sFVector3Array[i2].z, -16384.0f, 16384.0f);
            sFVector3Array[i2].y = this.fWx.gfA.I(sFVector3Array[i2].x, sFVector3Array[i2].z);
        }
        return linkedList;
    }

    public final List aMZ() {
        return this.fWA;
    }

    private void init() {
        ArrayList<SFVector3> arrayList = new ArrayList<SFVector3>();
        for (Object object : this.fWx.gfB) {
            SFVector3 sFVector3 = (SFVector3)((gms)object).fGI;
            SFVector3 sFVector32 = (SFVector3)((gms)object).fGJ;
            arrayList.add(new SFVector3(sFVector3));
            arrayList.add(SFVector3.avg(sFVector3, sFVector32));
            arrayList.add(new SFVector3(sFVector32));
        }
        for (Object object : this.fWx.gfC) {
            arrayList.add(new SFVector3((SFVector3)object));
        }
    }

    private void a(fge fge2) {
        float f2;
        assert (fge2.gbM >= 1.0);
        assert (fge2.gbN == -1.0f);
        fge2.gbM = 0.0;
        fge2.gbN = this.fWy;
        fge2.gbK = fge2.gbL;
        do {
            fge2.gbL = this.fWB.nextInt(this.fWA.size());
        } while (fge2.gbL == fge2.gbK || !((f2 = SFVector3.distance((SFVector3)this.fWA.get(fge2.gbK), (SFVector3)this.fWA.get(fge2.gbL))) > 1.0E-6f));
    }

    static /* synthetic */ float a(fct fct2) {
        return fct2.fWy;
    }
}

