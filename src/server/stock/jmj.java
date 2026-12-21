// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;

public class jmj
extends SFResourceResponseBase {
    private String rX;
    private int cW;

    public jmj() {
        this.fuk = 7;
    }

    public final String getErrorString() {
        return this.rX;
    }

    public final void S(String string) {
        this.rX = string;
    }

    public final int getResult() {
        return this.cW;
    }

    public final void aM(int n2) {
        this.cW = n2;
    }

    public String toString() {
        return "SFResourceLevelPreProcessResponse: Result = " + this.cW + ", ErrorString = " + this.rX;
    }
}

