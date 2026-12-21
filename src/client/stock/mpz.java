// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mpz
extends mpt {
    public static final int bmwp = 1;
    public static final int bmwq = 2;
    public static final int bmwr = 4;
    public static final int bmws = 8;
    public static final int bmwt = 16;
    private SFGUID agm;
    private int akui;
    private String akuj;
    private String akuk;
    private String akul;
    private String akum;
    private String akun;
    private String[] akuo;
    private njh[] akup = null;
    private boolean akuq;
    private String akur;
    private boolean akus = true;
    private boolean akut;
    private boolean akuu;
    float Scale;

    mpz() {
        this.bmvd = 7;
        this.akup = new njh[1];
        this.akup[0] = new njh();
        this.akup[0].bsv("Dummy Anim Map entry");
        this.akup[0].aca(new String[]{"Dummy Anim Map entry"});
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public float getScale() {
        return this.Scale;
    }

    public SFGUID qvs() {
        return this.agm;
    }

    public void blt(SFGUID sFGUID) {
        this.agm = sFGUID;
    }

    public int luz() {
        return this.akui;
    }

    public void cwd(int n) {
        this.akui = n;
    }

    public String lva() {
        return this.akuj;
    }

    public void axw(String string) {
        this.akuj = string;
    }

    public String lvb() {
        return this.akuk;
    }

    public void axx(String string) {
        this.akuk = string;
    }

    public String lvc() {
        return this.akun;
    }

    public void axy(String string) {
        this.akun = string;
    }

    public String[] lvd() {
        return this.akuo;
    }

    public void abm(String[] stringArray) {
        this.akuo = stringArray;
    }

    public String lve() {
        return this.akul;
    }

    public void axz(String string) {
        this.akul = string;
    }

    public String lvf() {
        return this.akum;
    }

    public void aya(String string) {
        this.akum = string;
    }

    public njh[] lvg() {
        return this.akup;
    }

    public void aaa(njh[] njhArray) {
        this.akup = njhArray;
    }

    public boolean lvh() {
        return this.akus;
    }

    public void bad(boolean bl) {
        this.akus = bl;
    }

    public final boolean rnf() {
        return this.akuq;
    }

    public final void bnu(boolean bl) {
        this.akuq = bl;
    }

    public final String rng() {
        return this.akur;
    }

    public final void bmq(String string) {
        this.akur = string;
    }

    public boolean lvl() {
        return this.akut;
    }

    public void bag(boolean bl) {
        this.akut = bl;
    }

    public boolean lvm() {
        return this.akuu;
    }

    public void bah(boolean bl) {
        this.akuu = bl;
    }
}

