// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ctx {
    protected boolean rji = false;
    protected SFGUID rhr = null;
    protected String Name = null;
    protected SFGUID GUID = null;

    protected ctx(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        this.Name = string;
        this.GUID = sFGUID;
        this.rhr = sFGUID2;
    }

    public boolean hda() {
        return this.rji;
    }

    public SFGUID hcy() {
        return this.rhr;
    }

    public String awc() {
        return this.Name;
    }

    public SFGUID auz() {
        return this.GUID;
    }

    public String toString() {
        return "Complete: " + this.rji;
    }

    public abstract String[] hdg();
}

