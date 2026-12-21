// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class ahr {
    Integer dlq;
    SFGUID dlr;
    boolean dls;
    String aai;
    String aoo;

    ahr(ahn ahn2) {
    }

    public String toString() {
        return "CharacterID: " + this.dlq + ", LoginManagerGUID: " + String.valueOf(this.dlr) + ", Connected: " + this.dls + ", AccountName = " + this.aoo;
    }
}

