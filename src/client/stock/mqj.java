// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;

public class mqj
extends SFResourceResponseBase {
    private String ajso;
    private int agn;

    public mqj() {
        this.bmya = 7;
    }

    public final String rns() {
        return this.ajso;
    }

    public final void bmv(String string) {
        this.ajso = string;
    }

    public final int rnt() {
        return this.agn;
    }

    public final void dul(int n) {
        this.agn = n;
    }

    public String toString() {
        return "SFResourceLevelPreProcessResponse: Result = " + this.agn + ", ErrorString = " + this.ajso;
    }
}

