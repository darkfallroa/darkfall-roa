// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class exp
extends ewy
implements ekp {
    public static final int agji = 1;
    public static final int agjj = 2;
    public static final int agjk = 3;
    public static final int agjl = 4;
    public static final int agjm = 5;
    private int nhn = -1;
    private int agis = -1;
    private int agit = -1;
    private int rjq = -1;
    private int agjn = 0;
    private int ResourceType = -1;
    private SFGUID esj = null;
    private SFGUID ablw = null;
    private SFGUID esz = null;
    private int jtn = -1;

    exp() {
        super(18690);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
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

    public int ava() {
        return this.jtn;
    }

    public void cjr(int n) {
        this.jtn = n;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public SFGUID kle() {
        return this.ablw;
    }

    public void bgp(SFGUID sFGUID) {
        this.ablw = sFGUID;
    }

    public int kkn() {
        return this.rjq;
    }

    public void chy(int n) {
        this.rjq = n;
    }

    public int ktx() {
        return this.agjn;
    }

    public void cko(int n) {
        this.agjn = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public boolean kty() {
        return this.rjq == 5;
    }

    public SFGUID dyq() {
        return this.esj;
    }

    public void ajz(SFGUID sFGUID) {
        this.esj = sFGUID;
    }
}

