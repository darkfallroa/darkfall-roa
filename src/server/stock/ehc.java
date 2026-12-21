// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ehc
extends dbt {
    public static final int flK = 1;
    public static final int flL = 2;
    public static final int flM = 3;
    public static final int flN = 4;
    public static final int flO = 5;
    public static final int flP = 6;
    private int flQ = 0;
    private SFGUID flR = null;
    private SFVector3 Position = null;
    private SFVector3 Rotation = null;
    private n flS = null;
    private n flT = null;
    private n flU = null;
    private n flV = null;

    ehc() {
        super(9474);
    }

    public int aCG() {
        return this.flQ;
    }

    public void qu(int n2) {
        this.flQ = n2;
    }

    public SFGUID aCH() {
        return this.flR;
    }

    public void gc(SFGUID sFGUID) {
        this.flR = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public n aCI() {
        return this.flT;
    }

    public void b(n n2) {
        this.flT = n2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public n aCJ() {
        return this.flS;
    }

    public void c(n n2) {
        this.flS = n2;
    }

    public n aCK() {
        return this.flU;
    }

    public void d(n n2) {
        this.flU = n2;
    }

    public n aCL() {
        return this.flV;
    }

    public void e(n n2) {
        this.flV = n2;
    }
}

