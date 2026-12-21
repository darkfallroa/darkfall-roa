// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bnw {
    public float Period = 1.0f;
    public float cHQ = 0.1f;
    public int cHR = -20;
    public int cHS = 45;
    public List cHT = kvs.cgy();
    public List cHU = kvs.cgy();
    public double cHV = 0.0;
    final /* synthetic */ guf cHW;

    public bnw(guf guf2) {
        this.cHW = guf2;
    }

    public ixy TR() {
        if (this.cHU.size() == 0) {
            this.cHU.addAll(this.cHT);
        }
        int n2 = (int)(Math.random() * (double)this.cHU.size());
        ixy ixy2 = (ixy)this.cHU.get(n2);
        this.cHU.remove(n2);
        return ixy2;
    }
}

