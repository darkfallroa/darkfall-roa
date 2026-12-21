// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gws
extends egv {
    public static final int ajh = 1;
    public static final int aji = 2;
    public static final int ajn = 16;
    public static final int ajo = 32;
    protected int hLr = 0;
    protected int hLs = 0;
    protected boolean ajt;
    protected SFGUID bT = null;
    protected String aeI = null;
    protected String aju = null;
    protected String ajv = null;
    protected int ObjectType = 0;
    protected boolean V = false;
    protected SFGUID eQ = null;
    protected gng cvc = null;

    gws() {
        this.flA = 10;
    }

    public int ble() {
        return this.hLr;
    }

    public void xS(int n2) {
        this.hLr = n2;
    }

    public int blf() {
        return this.hLs;
    }

    public void xT(int n2) {
        this.hLs = n2;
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

    public int getObjectType() {
        return this.ObjectType;
    }

    public void setObjectType(int n2) {
        this.ObjectType = n2;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public gng blg() {
        return this.cvc;
    }

    public void b(gng gng2) {
        this.cvc = gng2;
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
}

