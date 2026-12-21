// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class flz
extends fmc {
    private SFGUID eer = null;
    private float jhb = 0.0f;
    private float MaxHealth = 0.0f;
    private bst[] ahsb = null;
    private bsu[] ahjj = null;

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public float cto() {
        return this.jhb;
    }

    public void arq(float f) {
        this.jhb = f;
    }

    public float lbn() {
        return this.MaxHealth;
    }

    public void arr(float f) {
        this.MaxHealth = f;
    }

    public bst[] lbo() {
        return this.ahsb;
    }

    public void aab(bst[] bstArray) {
        this.ahsb = bstArray;
    }

    public bsu[] lbp() {
        return this.ahjj;
    }

    public void aaa(bsu[] bsuArray) {
        this.ahjj = bsuArray;
    }

    public flz() {
        super(12550);
    }
}

