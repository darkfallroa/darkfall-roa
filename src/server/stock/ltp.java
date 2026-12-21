// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo$LocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ltp {
    public static final int ltY = 0;
    public static final int aan = 1;
    public static final int aao = 2;
    public static final int aap = 3;
    public static final int hva = 4;
    public static int ca = 0;
    public static SFClientStateInfo$LocationTypes cb = SFClientStateInfo$LocationTypes.CHARACTER_CREATOR;
    private static final ltp ltZ = new ltp();
    private boolean lua = false;
    private boolean lub = false;
    private boolean luc = false;
    private boolean lud = false;
    private boolean lue = false;
    private SFVector3 luf = null;
    private SFVector3 lug = null;
    private SFVector3 luh = null;
    private String ehR = null;
    private String cV = null;
    private int ecW = 0;
    private SFVector3 lui = null;
    private jei luj = null;
    private float luk = 10.0f;
    private SFGUID fv = null;
    private SFGUID cBh = null;
    private int fw = 0;

    private ltp() {
    }

    public static ltp cqN() {
        return ltZ;
    }

    public boolean cqO() {
        return this.lua;
    }

    public void pq(boolean bl2) {
        this.lua = bl2;
    }

    public boolean cqP() {
        return this.lub;
    }

    public void pr(boolean bl2) {
        this.lub = bl2;
    }

    public SFVector3 cqQ() {
        return this.lug;
    }

    public void dc(SFVector3 sFVector3) {
        this.lug = sFVector3;
    }

    public SFVector3 cqR() {
        return this.luh;
    }

    public void dd(SFVector3 sFVector3) {
        this.luh = sFVector3;
    }

    public SFVector3 cqS() {
        return this.luf;
    }

    public void de(SFVector3 sFVector3) {
        this.luf = sFVector3;
    }

    public String getUserName() {
        return this.ehR;
    }

    public void oT(String string) {
        this.ehR = string;
    }

    public String kQ() {
        return this.cV;
    }

    public void al(String string) {
        this.cV = string;
    }

    public int bQU() {
        return this.ecW;
    }

    public void Fm(int n2) {
        this.ecW = n2;
    }

    public jei cqT() {
        return this.luj;
    }

    public void Y(jei jei2) {
        this.luj = jei2;
    }

    public float cqU() {
        return this.luk;
    }

    public void kl(float f2) {
        this.luk = f2;
    }

    public SFVector3 cqV() {
        return this.lui;
    }

    public void df(SFVector3 sFVector3) {
        this.lui = sFVector3;
    }

    public SFGUID QC() {
        return this.fv;
    }

    public void hZ(SFGUID sFGUID) {
        this.fv = sFGUID;
    }

    public SFGUID QD() {
        return this.cBh;
    }

    public void mW(SFGUID sFGUID) {
        this.cBh = sFGUID;
    }

    public boolean cqW() {
        return this.luc;
    }

    public void ps(boolean bl2) {
        this.luc = bl2;
    }

    public boolean cqX() {
        return this.lud;
    }

    public void pt(boolean bl2) {
        this.lud = bl2;
    }

    public boolean cqY() {
        return this.lue;
    }

    public void pu(boolean bl2) {
        this.lue = bl2;
    }

    public int bgQ() {
        return this.fw;
    }

    public void wK(int n2) {
        this.fw = n2;
    }
}

