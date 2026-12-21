// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fuy {
    SFVector3[] gUP = new SFVector3[3];
    private float gUQ = 5.0f;
    private float gUR = 0.0f;

    public float aWI() {
        return this.gUR;
    }

    public void gm(float f2) {
        this.gUR = f2;
    }

    public float aWJ() {
        return this.gUQ;
    }

    public void gn(float f2) {
        this.gUQ = f2;
    }

    public SFVector3 aWK() {
        int n2 = (int)(Math.random() * 100.0 % 2.0);
        return this.gUP[n2];
    }

    public fuy() {
        this.gUP[0] = new SFVector3(34255.0f, 1080.0f, 37058.688f);
        this.gUP[1] = new SFVector3(28387.0f, 1070.0f, 40409.0f);
        this.gUP[2] = new SFVector3(18787.0f, 1080.0f, 42451.0f);
    }

    public boolean go(float f2) {
        return !(this.gUR + this.gUQ > f2);
    }
}

