// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import spenefett.util.SFVector3;

public class hqa
extends kln
implements icb {
    private List akp = new ArrayList();

    public hqa(fju fju2) {
        super(fju2);
    }

    @Override
    public void Ad(int n2) {
        while (n2 < this.akp.size()) {
            this.akp.remove(this.akp.size() - 1);
        }
        while (n2 > this.akp.size()) {
            isc isc2 = new isc(this, null);
            this.a(isc2);
            this.akp.add(isc2);
        }
    }

    @Override
    public int bud() {
        return this.akp.size();
    }

    @Override
    public void b(int n2, float f2, SFVector3 sFVector3) {
        float f3 = f2 * this.fWz / (2.0f * this.kzK);
        isc isc2 = (isc)this.akp.get(n2);
        isc2.jfs += f3;
        if (isc2.jfs > 1.0f) {
            isc2.jfs = 0.0f;
            SFVector3 sFVector32 = isc2.jfr;
            isc2.jfr = isc2.jfq;
            isc2.jfq = sFVector32;
        }
        SFVector3.lerpOut(isc2.jfq, isc2.jfr, isc2.jfs, sFVector3);
        sFVector3.x = izc.r(16384.0f * sFVector3.x, -16383.0f, 16383.0f);
        sFVector3.z = izc.r(16384.0f * sFVector3.z, -16383.0f, 16383.0f);
        sFVector3.y = this.fWx.gfA.I(sFVector3.x, sFVector3.z);
    }

    private void a(isc isc2) {
        assert (this.fWx.gfB.size() != 0);
        Random random = new Random();
        int n2 = random.nextInt(this.fWx.gfB.size());
        SFVector3 sFVector3 = (SFVector3)((gms)this.fWx.gfB.get((int)n2)).fGI;
        SFVector3 sFVector32 = (SFVector3)((gms)this.fWx.gfB.get((int)n2)).fGJ;
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.subtract(sFVector3);
        SFVector3 sFVector34 = new SFVector3(sFVector33);
        sFVector34.multiply(random.nextFloat());
        sFVector34.add(sFVector3);
        SFVector3 sFVector35 = new SFVector3(sFVector33.z, 0.0f, -sFVector33.x);
        sFVector35.normalize();
        sFVector35.multiply(this.kzK / 16384.0f);
        isc2.jfq = new SFVector3(sFVector34);
        isc2.jfq.add(sFVector35);
        isc2.jfr = new SFVector3(sFVector34);
        isc2.jfr.subtract(sFVector35);
        isc2.jfs = random.nextFloat();
    }
}

