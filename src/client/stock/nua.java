// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import spenefett.util.SFVector3;

public class nua
extends nud
implements nue {
    private List ahy = new ArrayList();

    public nua(nuf nuf2) {
        super(nuf2);
    }

    @Override
    public void ebi(int n) {
        while (n < this.ahy.size()) {
            this.ahy.remove(this.ahy.size() - 1);
        }
        while (n > this.ahy.size()) {
            nub nub2 = new nub(this);
            this.aaa(nub2);
            this.ahy.add(nub2);
        }
    }

    @Override
    public int sxj() {
        return this.ahy.size();
    }

    @Override
    public void aab(int n, float f, SFVector3 sFVector3) {
        float f2 = f * this.bvrz / (2.0f * this.bvso);
        nub nub2 = (nub)this.ahy.get(n);
        nub2.bvsk += f2;
        if (nub2.bvsk > 1.0f) {
            nub2.bvsk = 0.0f;
            SFVector3 sFVector32 = nub2.bvou;
            nub2.bvou = nub2.bvot;
            nub2.bvot = sFVector32;
        }
        SFVector3.lerpOut(nub2.bvot, nub2.bvou, nub2.bvsk, sFVector3);
        sFVector3.x = nhd.aax(16384.0f * sFVector3.x, -16383.0f, 16383.0f);
        sFVector3.z = nhd.aax(16384.0f * sFVector3.z, -16383.0f, 16383.0f);
        sFVector3.y = this.bvrx.bvsp.abz(sFVector3.x, sFVector3.z);
    }

    private void aaa(nub nub2) {
        assert (this.bvrx.bvsq.size() != 0);
        Random random = new Random();
        int n = random.nextInt(this.bvrx.bvsq.size());
        SFVector3 sFVector3 = (SFVector3)((nhz)this.bvrx.bvsq.get((int)n)).bszv;
        SFVector3 sFVector32 = (SFVector3)((nhz)this.bvrx.bvsq.get((int)n)).bszw;
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.subtract(sFVector3);
        SFVector3 sFVector34 = new SFVector3(sFVector33);
        sFVector34.multiply(random.nextFloat());
        sFVector34.add(sFVector3);
        SFVector3 sFVector35 = new SFVector3(sFVector33.z, 0.0f, -sFVector33.x);
        sFVector35.normalize();
        sFVector35.multiply(this.bvso / 16384.0f);
        nub2.bvot = new SFVector3(sFVector34);
        nub2.bvot.add(sFVector35);
        nub2.bvou = new SFVector3(sFVector34);
        nub2.bvou.subtract(sFVector35);
        nub2.bvsk = random.nextFloat();
    }
}

