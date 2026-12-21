// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class anh
extends iqx {
    public static final int aJA = 1;
    public static final int aJB = 2;
    public static final int aJC = 3;
    private boolean ServerObject = true;
    private boolean aJD = false;
    private int ObjectType = -1;
    private int bu = -1;
    private int aJE = -1;
    private int aJF = -1;
    private SFGUID bT = null;
    private String aJG = null;

    anh() {
        super(11526);
    }

    @Override
    public boolean isServerObject() {
        return this.ServerObject;
    }

    @Override
    public void setServerObject(boolean bl2) {
        this.ServerObject = bl2;
    }

    public boolean Ad() {
        return this.aJD;
    }

    public void bm(boolean bl2) {
        this.aJD = bl2;
    }

    public int getObjectType() {
        return this.ObjectType;
    }

    public void setObjectType(int n2) {
        this.ObjectType = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int Ae() {
        return this.aJE;
    }

    public void er(int n2) {
        this.aJE = n2;
    }

    public int Af() {
        return this.aJF;
    }

    public void es(int n2) {
        this.aJF = n2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public String getDirectoryName() {
        return this.aJG;
    }

    public void setDirectoryName(String string) {
        this.aJG = string;
    }
}

