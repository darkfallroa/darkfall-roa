// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class lfd {
    private double kWQ = 0.0;
    private final int kWR;
    private final ArrayList kWS = new ArrayList();
    private final List kWT = new LinkedList();
    static final /* synthetic */ boolean s;
    final /* synthetic */ bpw kWU;

    public lfd(bpw bpw2, int n2, int n3) {
        this.kWU = bpw2;
        this.kWR = n2;
        this.kWS.add(new bdo(this, 0, n3));
    }

    public void cc(int n2, int n3) {
        if (!this.kWS.isEmpty() && !s && n3 <= ((bdo)this.kWS.get((int)(this.kWS.size() - 1))).Sequence) {
            throw new AssertionError();
        }
        this.kWS.add(new bdo(this, n2 - this.kWR, n3));
    }

    public double ckM() {
        this.ckN();
        this.ckO();
        this.ckP();
        if (this.kWT.isEmpty()) {
            return 0.0;
        }
        double d2 = 0.0;
        for (bdo bdo2 : this.kWT) {
            d2 += this.a(bdo2);
        }
        if (d2 <= 0.0) {
            return 0.0;
        }
        if (!s && !(d2 > 0.0)) {
            throw new AssertionError();
        }
        double d3 = 0.0;
        for (bdo bdo3 : this.kWT) {
            d3 += this.a(bdo3) * ((double)bdo3.Value / d2);
        }
        if (bpw.a(this.kWU)) {
            double d4 = d3 - this.kWQ;
            this.kWQ = d3;
            return d4;
        }
        double d5 = (double)((bdo)this.kWT.get((int)(this.kWT.size() - 1))).Value - this.kWQ;
        this.kWQ = ((bdo)this.kWT.get((int)(this.kWT.size() - 1))).Value;
        return d5;
    }

    private void ckN() {
        double d2 = this.kWU.JP.aul();
        for (bdo bdo2 : this.kWT) {
            bdo2.clF += d2;
        }
    }

    private void ckO() {
        if (this.kWS.isEmpty()) {
            return;
        }
        int n2 = this.kWS.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            bdo bdo2 = (bdo)this.kWS.get(i2);
            double d2 = (double)(n2 - i2 - 1) / (double)n2;
            bdo2.clF = d2 * this.kWU.JP.aul();
            this.kWT.add(bdo2);
        }
        this.kWS.clear();
    }

    private void ckP() {
        LinkedList<bdo> linkedList = new LinkedList<bdo>();
        for (bdo bdo2 : this.kWT) {
            if (!(bdo2.clF > bpw.b(this.kWU))) continue;
            linkedList.add(bdo2);
        }
        this.kWT.removeAll(linkedList);
    }

    private double a(bdo bdo2) {
        if (!s && !(bdo2.clF >= 0.0)) {
            throw new AssertionError();
        }
        if (!s && !(bdo2.clF <= bpw.b(this.kWU))) {
            throw new AssertionError();
        }
        double d2 = izc.d(bdo2.clF / bpw.b(this.kWU), 0.0, 1.0);
        double d3 = izc.d(0.5 * (1.0 + Math.cos(Math.PI * d2)), 0.0, 1.0);
        return d3;
    }

    static {
        s = !bpw.class.desiredAssertionStatus();
    }
}

