// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class dvj {
    public float Period = 1.0f;
    public float zoz = 0.1f;
    public int zpa = -20;
    public int qan = 45;
    public List zpb = ner.rzj();
    public List zpc = ner.rzj();
    public double zpd = 0.0;

    public dvj(dvg dvg2) {
    }

    public dvh jtl() {
        if (this.zpc.size() == 0) {
            this.zpc.addAll(this.zpb);
        }
        int n = (int)(Math.random() * (double)this.zpc.size());
        dvh dvh2 = (dvh)this.zpc.get(n);
        this.zpc.remove(n);
        return dvh2;
    }
}

