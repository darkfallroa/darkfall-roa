// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class adf
extends egv {
    public static final int ajh = 1;
    public static final int aji = 2;
    public static final int ajj = 1;
    public static final int ajk = 2;
    public static final int ajl = 4;
    public static final int ajm = 8;
    public static final int ajn = 16;
    public static final int ajo = 32;
    public static final int ajp = 64;
    public static final int ajq = 128;
    protected int ajr = 0;
    protected int ajs = 0;
    protected boolean ajt;
    protected SFGUID bT = null;
    protected String aeI = null;
    protected String aju = null;
    protected String ajv = null;
    protected SFVector3 Position = null;
    protected jei Rotation = null;
    protected int ObjectType = 0;
    protected SFGUID eQ = null;
    protected boolean Visible = true;

    adf() {
        this.flA = 1;
    }

    public int tN() {
        return this.ajr;
    }

    public void dh(int n2) {
        this.ajr = n2;
    }

    public int tO() {
        return this.ajs;
    }

    public void di(int n2) {
        this.ajs = n2;
    }

    public boolean tP() {
        return this.ajt;
    }

    public void aH(boolean bl2) {
        this.ajt = bl2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public String sg() {
        return this.aeI;
    }

    public void bt(String string) {
        this.aeI = string;
    }

    public String tQ() {
        return this.aju;
    }

    public void bC(String string) {
        this.aju = string;
    }

    public String tR() {
        return this.ajv;
    }

    public void bD(String string) {
        this.ajv = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public int getObjectType() {
        return this.ObjectType;
    }

    public void setObjectType(int n2) {
        this.ObjectType = n2;
    }

    public SFGUID bR() {
        return this.eQ;
    }

    @Override
    public void i(SFGUID sFGUID) {
        super.i(sFGUID);
        this.eQ = this.ada;
    }

    public void j(SFGUID sFGUID) {
        this.eQ = sFGUID;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }
}

