// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hgk
extends hge {
    public static final int akqs = 1;
    public static final int akqt = 2;
    protected SFGUID gym = null;
    protected SFGUID gyn = null;
    protected int RelationType = 0;
    protected int akqu = 0;

    hgk() {
        super(4103);
    }

    public int lsr() {
        return this.akqu;
    }

    public void cvp(int n) {
        this.akqu = n;
    }

    public SFGUID ccb() {
        return this.gym;
    }

    public void aiq(SFGUID sFGUID) {
        this.gym = sFGUID;
    }

    public SFGUID ccc() {
        return this.gyn;
    }

    public void air(SFGUID sFGUID) {
        this.gyn = sFGUID;
    }

    public int getRelationType() {
        return this.RelationType;
    }

    public void setRelationType(int n) {
        this.RelationType = n;
    }
}

