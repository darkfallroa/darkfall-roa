// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class aua
implements aps {
    ArrayList bhy = new ArrayList();
    kki fq;

    public void a(aqp aqp2) {
        this.bhy.add(aqp2);
    }

    public void b(aqp aqp2) {
        this.bhy.remove(aqp2);
    }

    public void Ek() {
        if (this.bhy.size() == 0) {
            return;
        }
        dkk dkk2 = (dkk)this.fq.kyT.bR(2327);
        dkk2.hD(bvd.cXO);
        this.fq.kyU.l(dkk2);
    }

    public void El() {
        lyp lyp2 = (lyp)this.fq.kyT.bR(2310);
        lyp2.hD(bvd.cXO);
        this.fq.kyU.l(lyp2);
    }

    public aua(kki kki2) {
        this.fq = kki2;
        this.fq.dIH.a(true, ayk.class, this);
    }

    public void dispose() {
        this.fq.dIH.a(false, ayk.class, this);
    }

    public void a(ayk ayk2) {
        for (aqp aqp2 : this.bhy) {
            aqp2.b(false, ayk2.bpL);
        }
    }
}

