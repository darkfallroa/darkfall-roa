// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ize
extends gky {
    public static final int jpA = 1;
    public static final int jpB = 2;
    protected SFGUID wc = null;
    protected SFGUID wd = null;
    protected int RelationType = 0;
    protected int jpC = 0;

    ize() {
        super(4103);
    }

    public int bLR() {
        return this.jpC;
    }

    public void Ey(int n2) {
        this.jpC = n2;
    }

    public SFGUID rG() {
        return this.wc;
    }

    public void aI(SFGUID sFGUID) {
        this.wc = sFGUID;
    }

    public SFGUID rH() {
        return this.wd;
    }

    public void aJ(SFGUID sFGUID) {
        this.wd = sFGUID;
    }

    public int getRelationType() {
        return this.RelationType;
    }

    public void setRelationType(int n2) {
        this.RelationType = n2;
    }
}

