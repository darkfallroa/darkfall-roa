// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class aci
extends egv {
    protected SFGUID bT = null;
    protected String aeI = null;

    aci() {
        this.flA = 8;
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

    public String toString() {
        return "SFResourceRequest: XMLFilename=[" + this.aeI + "], ObjectGUID=[" + this.bT + "]";
    }
}

