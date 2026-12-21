// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.response;

import spenefett.util.SFGUID;

public class SFResponseBase {
    protected int fdI = 0;
    public SFGUID ada = null;
    public SFGUID pt = null;
    public SFGUID ckF = null;
    public int cW = -1;

    public int azW() {
        return this.fdI;
    }

    protected void pQ(int n2) {
        this.fdI = n2;
    }

    public SFGUID GC() {
        return this.ada;
    }

    public void i(SFGUID sFGUID) {
        this.ada = sFGUID;
    }

    public SFGUID gJ() {
        return this.pt;
    }

    public void y(SFGUID sFGUID) {
        this.pt = sFGUID;
    }

    public SFGUID Jr() {
        return this.ckF;
    }

    public void fT(SFGUID sFGUID) {
        this.ckF = sFGUID;
    }

    public void reset() {
    }

    public int getResult() {
        return this.cW;
    }

    public void aM(int n2) {
        this.cW = n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("[SFResponseBase:");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("RequestingObjectGUID=");
        stringBuilder.append(this.ada);
        stringBuilder.append(",");
        stringBuilder.append("RequestGUID=");
        stringBuilder.append(this.gJ());
        stringBuilder.append(",");
        stringBuilder.append("EngineGUID=");
        stringBuilder.append(this.Jr());
        stringBuilder.append(",");
        stringBuilder.append("Result=");
        stringBuilder.append(cnw.getName(this.cW));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

