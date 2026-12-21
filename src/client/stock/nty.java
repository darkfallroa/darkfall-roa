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

public class nty {
    private nuf bvrx = null;
    float bvry = 5.0f;
    private float bvrz = 50.0f;
    private List bvsa = null;
    private Random bvsb = new Random();
    private ntz[] bvsc = null;

    public nty(nuf nuf2, int n, float f, float f2) {
        this.bvrx = nuf2;
        this.bvrz = f;
        this.bvry = f2;
        this.ack();
        for (ntz ntz2 : this.bvsc = new ntz[n]) {
            ntz2 = new ntz(this);
            ntz2.bvsf = this.bvsb.nextInt(this.bvsa.size());
            this.aaa(ntz2);
        }
    }

    public List aaa(SFGameTime sFGameTime, Set set2, SFVector3[] sFVector3Array) {
        LinkedList<Integer> linkedList = new LinkedList<Integer>();
        assert (sFVector3Array.length == this.bvsc.length);
        float f = (float)sFGameTime.FrameTime * this.bvrz;
        for (int i = 0; i < this.bvsc.length; ++i) {
            ntz ntz2 = this.bvsc[i];
            if (set2.contains(i)) {
                this.aaa(ntz2);
            }
            sFVector3Array[i].set((SFVector3)this.bvsa.get(ntz2.bvsf));
            if (ntz2.bvsg >= 1.0 && ntz2.bvsh != -1.0f) {
                ntz2.bvsh = (float)((double)ntz2.bvsh - sFGameTime.FrameTime);
                if (!(ntz2.bvsh <= 0.0f)) continue;
                ntz2.bvsh = -1.0f;
                linkedList.add(i);
                continue;
            }
            double d = SFVector3.distance((SFVector3)this.bvsa.get(ntz2.bvse), (SFVector3)this.bvsa.get(ntz2.bvsf));
            assert (d > 0.0);
            ntz2.bvsg += (double)f / d;
            if (!(ntz2.bvsg < 1.0)) continue;
            SFVector3.lerpOut((SFVector3)this.bvsa.get(ntz2.bvse), (SFVector3)this.bvsa.get(ntz2.bvsf), (float)ntz2.bvsg, sFVector3Array[i]);
            sFVector3Array[i].x = nhd.aax(16384.0f * sFVector3Array[i].x, -16384.0f, 16384.0f);
            sFVector3Array[i].z = nhd.aax(16384.0f * sFVector3Array[i].z, -16384.0f, 16384.0f);
            sFVector3Array[i].y = this.bvrx.bvsp.abz(sFVector3Array[i].x, sFVector3Array[i].z);
        }
        return linkedList;
    }

    public final List sxi() {
        return this.bvsa;
    }

    private void ack() {
        ArrayList<SFVector3> arrayList = new ArrayList<SFVector3>();
        for (Object object : this.bvrx.bvsq) {
            SFVector3 sFVector3 = (SFVector3)((nhz)object).bszv;
            SFVector3 sFVector32 = (SFVector3)((nhz)object).bszw;
            arrayList.add(new SFVector3(sFVector3));
            arrayList.add(SFVector3.avg(sFVector3, sFVector32));
            arrayList.add(new SFVector3(sFVector32));
        }
        for (Object object : this.bvrx.bvsr) {
            arrayList.add(new SFVector3((SFVector3)object));
        }
    }

    private void aaa(ntz ntz2) {
        float f;
        assert (ntz2.bvsg >= 1.0);
        assert (ntz2.bvsh == -1.0f);
        ntz2.bvsg = 0.0;
        ntz2.bvsh = this.bvry;
        ntz2.bvse = ntz2.bvsf;
        do {
            ntz2.bvsf = this.bvsb.nextInt(this.bvsa.size());
        } while (ntz2.bvsf == ntz2.bvse || !((f = SFVector3.distance((SFVector3)this.bvsa.get(ntz2.bvse), (SFVector3)this.bvsa.get(ntz2.bvsf))) > 1.0E-6f));
    }
}

