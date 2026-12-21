// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kgm
extends aci {
    public static final int bqH = 1;
    public static final int bqI = 2;
    public static final int bqJ = 4;
    public static final int bqK = 8;
    public static final int bqL = 16;
    private SFGUID pt;
    private int bqM;
    private String bqN;
    private String bqO;
    private String bqP;
    private String bqQ;
    private String bqR;
    private String[] bqS;
    private jzf[] bqT = null;
    private boolean bqU;
    private String bqV;
    private boolean bqW = true;
    private boolean bqX;
    private boolean bqY;
    float Scale;

    kgm() {
        this.flA = 7;
        this.bqT = new jzf[1];
        this.bqT[0] = new jzf();
        this.bqT[0].pX("Dummy Anim Map entry");
        this.bqT[0].d(new String[]{"Dummy Anim Map entry"});
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public float getScale() {
        return this.Scale;
    }

    public SFGUID gJ() {
        return this.pt;
    }

    public void y(SFGUID sFGUID) {
        this.pt = sFGUID;
    }

    public int GL() {
        return this.bqM;
    }

    public void gE(int n2) {
        this.bqM = n2;
    }

    public String GM() {
        return this.bqN;
    }

    public void cX(String string) {
        this.bqN = string;
    }

    public String GN() {
        return this.bqO;
    }

    public void cY(String string) {
        this.bqO = string;
    }

    public String GO() {
        return this.bqR;
    }

    public void cZ(String string) {
        this.bqR = string;
    }

    public String[] GP() {
        return this.bqS;
    }

    public void g(String[] stringArray) {
        this.bqS = stringArray;
    }

    public String GQ() {
        return this.bqP;
    }

    public void da(String string) {
        this.bqP = string;
    }

    public String GR() {
        return this.bqQ;
    }

    public void db(String string) {
        this.bqQ = string;
    }

    public jzf[] GS() {
        return this.bqT;
    }

    public void a(jzf[] jzfArray) {
        this.bqT = jzfArray;
    }

    public boolean GT() {
        return this.bqW;
    }

    public void bU(boolean bl2) {
        this.bqW = bl2;
    }

    public final boolean GU() {
        return this.bqU;
    }

    public final void bV(boolean bl2) {
        this.bqU = bl2;
    }

    public final String GV() {
        return this.bqV;
    }

    public final void dc(String string) {
        this.bqV = string;
    }

    public boolean GX() {
        return this.bqX;
    }

    public void bX(boolean bl2) {
        this.bqX = bl2;
    }

    public boolean GY() {
        return this.bqY;
    }

    public void bY(boolean bl2) {
        this.bqY = bl2;
    }
}

