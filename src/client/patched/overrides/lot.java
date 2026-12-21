// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class lot {
    private double beeh = 0.0;
    private final int beei;
    private final ArrayList beej = new ArrayList();
    private final List beek = new LinkedList();
    static final /* synthetic */ boolean beel;
    final /* synthetic */ los beem;

    public lot(los los2, int n, int n2) {
        this.beem = los2;
        this.beei = n;
        this.beej.add(new lou(this, 0, n2));
    }

    public void ajd(int n, int n2) {
        if (!this.beej.isEmpty() && !beel && n2 <= ((lou)this.beej.get((int)(this.beej.size() - 1))).Sequence) {
            throw new AssertionError();
        }
        this.beej.add(new lou(this, n - this.beei, n2));
    }

    public double qkb() {
        if (!this.beem.beee) {
            double d;
            double d2 = this.beeh;
            this.beeh = d = LocalRawMouse.latest(this.beej, this.beek, d2);
            return d - d2;
        }
        this.qkc();
        this.qkd();
        this.qke();
        if (this.beek.isEmpty()) {
            return 0.0;
        }
        double d = 0.0;
        for (lou lou2 : this.beek) {
            d += this.aaa(lou2);
        }
        if (d <= 0.0) {
            return 0.0;
        }
        if (!beel && !(d > 0.0)) {
            throw new AssertionError();
        }
        double d3 = 0.0;
        for (lou lou3 : this.beek) {
            d3 += this.aaa(lou3) * ((double)lou3.Value / d);
        }
        if (this.beem.beee) {
            double d4 = d3 - this.beeh;
            this.beeh = d3;
            return d4;
        }
        double d5 = (double)((lou)this.beek.get((int)(this.beek.size() - 1))).Value - this.beeh;
        this.beeh = ((lou)this.beek.get((int)(this.beek.size() - 1))).Value;
        return d5;
    }

    private void qkc() {
        double d = this.beem.bedv.ryk();
        for (lou lou2 : this.beek) {
            lou2.been += d;
        }
    }

    private void qkd() {
        if (this.beej.isEmpty()) {
            return;
        }
        int n = this.beej.size();
        for (int i = 0; i < n; ++i) {
            lou lou2 = (lou)this.beej.get(i);
            double d = (double)(n - i - 1) / (double)n;
            lou2.been = d * this.beem.bedv.ryk();
            this.beek.add(lou2);
        }
        this.beej.clear();
    }

    private void qke() {
        LinkedList<lou> linkedList = new LinkedList<lou>();
        for (lou lou2 : this.beek) {
            if (!(lou2.been > this.beem.beef)) continue;
            linkedList.add(lou2);
        }
        this.beek.removeAll(linkedList);
    }

    private double aaa(lou lou2) {
        if (!beel && !(lou2.been >= 0.0)) {
            throw new AssertionError();
        }
        if (!beel && !(lou2.been <= this.beem.beef)) {
            throw new AssertionError();
        }
        double d = nhd.aae((double)(lou2.been / this.beem.beef), (double)0.0, (double)1.0);
        double d2 = nhd.aae((double)(0.5 * (1.0 + Math.cos(Math.PI * d))), (double)0.0, (double)1.0);
        return d2;
    }

    static {
        beel = !los.class.desiredAssertionStatus();
    }
}

