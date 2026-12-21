// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.response;

import spenefett.util.SFGUID;

public class SFResponseBase {
    protected int bmzb = 0;
    public SFGUID afs = null;
    public SFGUID agm = null;
    public SFGUID ple = null;
    public int agn = -1;

    public int roa() {
        return this.bmzb;
    }

    protected void dun(int n) {
        this.bmzb = n;
    }

    public SFGUID qvt() {
        return this.afs;
    }

    public void blu(SFGUID sFGUID) {
        this.afs = sFGUID;
    }

    public SFGUID qvs() {
        return this.agm;
    }

    public void blt(SFGUID sFGUID) {
        this.agm = sFGUID;
    }

    public SFGUID gau() {
        return this.ple;
    }

    public void bdt(SFGUID sFGUID) {
        this.ple = sFGUID;
    }

    public void reset() {
    }

    public int kph() {
        return this.agn;
    }

    public void cib(int n) {
        this.agn = n;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("[SFResponseBase:");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("RequestingObjectGUID=");
        stringBuilder.append(this.afs);
        stringBuilder.append(",");
        stringBuilder.append("RequestGUID=");
        stringBuilder.append(this.qvs());
        stringBuilder.append(",");
        stringBuilder.append("EngineGUID=");
        stringBuilder.append(this.gau());
        stringBuilder.append(",");
        stringBuilder.append("Result=");
        stringBuilder.append(nfn.dww(this.agn));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

