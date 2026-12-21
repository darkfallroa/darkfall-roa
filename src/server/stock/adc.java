// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class adc {
    private int aiU;
    private List aiV = kvs.cgy();
    private float aiW;
    private float aiX;
    private float aiY;
    private float aiZ;
    private List aja = kvs.cgy();
    private float ajb;
    private float ajc;

    public int tD() {
        if (this.aiV.isEmpty()) {
            return 0;
        }
        int n2 = izc.bJ(0, this.aiV.size());
        assert (n2 < this.aiV.size());
        if (n2 >= this.aiV.size()) {
            n2 = this.aiV.size() - 1;
        }
        return (Integer)this.aiV.get(n2);
    }

    public float tE() {
        return this.aiZ;
    }

    public void aE(float f2) {
        this.aiZ = f2;
    }

    public float tF() {
        return this.aiY;
    }

    public void aF(float f2) {
        this.aiY = f2;
    }

    public float tG() {
        return this.aiW;
    }

    public void aG(float f2) {
        this.aiW = f2;
    }

    public float tH() {
        return this.ajc;
    }

    public void aH(float f2) {
        this.ajc = f2;
    }

    public List tI() {
        return this.aja;
    }

    public void p(List list) {
        this.aja = list;
    }

    public float tJ() {
        return this.ajb;
    }

    public void aI(float f2) {
        this.ajb = f2;
    }

    public float tK() {
        return this.aiX;
    }

    public void aJ(float f2) {
        this.aiX = f2;
    }

    public int tL() {
        return this.aiU;
    }

    public void dg(int n2) {
        this.aiU = n2;
    }

    public List tM() {
        return this.aiV;
    }

    public void q(List list) {
        this.aiV = list;
    }
}

