// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class adv {
    SFVector3[] aui = new SFVector3[3];
    private float auj = 5.0f;
    private float auk = 0.0f;

    public float ahl() {
        return this.auk;
    }

    public void aaa(float f) {
        this.auk = f;
    }

    public float ahm() {
        return this.auj;
    }

    public void aab(float f) {
        this.auj = f;
    }

    public SFVector3 ahn() {
        int n = (int)(Math.random() * 100.0 % 2.0);
        return this.aui[n];
    }

    public adv() {
        this.aui[0] = new SFVector3(34255.0f, 1080.0f, 37058.688f);
        this.aui[1] = new SFVector3(28387.0f, 1070.0f, 40409.0f);
        this.aui[2] = new SFVector3(18787.0f, 1080.0f, 42451.0f);
    }

    public boolean aac(float f) {
        return !(this.auk + this.auj > f);
    }
}

