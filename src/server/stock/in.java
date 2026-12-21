// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class in
extends egv {
    public static final int nQ = 1;
    public static final int nR = 2;
    public static final int nS = 4;
    public static final int nT = 8;
    public static final int nU = 16;
    public static final int nV = 32;
    private int nW;
    private float nX;
    private SFGUID bT;
    private boolean nY;
    private boolean nZ;
    private String oa;
    private String ev;
    private String XMLFileName;
    private String ob;
    private String oc;
    private String od;
    private boolean oe;
    private float Scale = 1.0f;

    in() {
        this.flA = 4;
    }

    public int ge() {
        return this.nW;
    }

    public void ao(int n2) {
        this.nW = n2;
    }

    public float gf() {
        return this.nX;
    }

    public void H(float f2) {
        this.nX = f2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public boolean gg() {
        return this.nY;
    }

    public void A(boolean bl2) {
        this.nY = bl2;
    }

    public boolean gh() {
        return this.nZ;
    }

    public void B(boolean bl2) {
        this.nZ = bl2;
    }

    public String gi() {
        return this.oa;
    }

    public void F(String string) {
        this.oa = string;
    }

    public String bv() {
        return this.ev;
    }

    public void o(String string) {
        this.ev = string;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }

    public String getVersion() {
        return this.ob;
    }

    public void setVersion(String string) {
        this.ob = string;
    }

    public String gj() {
        return this.oc;
    }

    public void G(String string) {
        this.oc = string;
    }

    public String gk() {
        return this.od;
    }

    public void H(String string) {
        this.od = string;
    }

    public boolean gl() {
        return this.oe;
    }

    public void C(boolean bl2) {
        this.oe = bl2;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }
}

