// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class exr
extends ewy {
    public static final int agkk = 5;
    private int agis = -1;
    private int agit = -1;
    private int rjq = 5;
    private int ResourceType = -1;
    private SFGUID dbz = null;
    private SFGUID lms = null;
    private SFGUID esj = null;

    exr() {
        super(18750);
    }

    public int ktt() {
        return this.agis;
    }

    public void ckl(int n) {
        this.agis = n;
    }

    public int ktu() {
        return this.agit;
    }

    public void ckm(int n) {
        this.agit = n;
    }

    public int kkn() {
        return this.rjq;
    }

    public void chy(int n) {
        this.rjq = n;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    public SFGUID boo() {
        return this.dbz;
    }

    public void avt(SFGUID sFGUID) {
        this.dbz = sFGUID;
    }

    public SFGUID dyq() {
        return this.esj;
    }

    public void ajz(SFGUID sFGUID) {
        this.esj = sFGUID;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }
}

