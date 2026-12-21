// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ww {
    protected boolean VA = false;
    protected SFGUID wO = null;
    protected String Name = null;
    protected SFGUID GUID = null;

    protected ww(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        this.Name = string;
        this.GUID = sFGUID;
        this.wO = sFGUID2;
    }

    public boolean isComplete() {
        return this.VA;
    }

    public SFGUID jP() {
        return this.wO;
    }

    public String oP() {
        return this.Name;
    }

    public SFGUID nu() {
        return this.GUID;
    }

    public String toString() {
        return "Complete: " + this.VA;
    }

    public abstract String[] oQ();
}

