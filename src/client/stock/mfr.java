// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mfr {
    public SFGUID GUID = null;
    public SFGUID afs = null;
    public boolean acom = false;
    public boolean ajnu = false;
    public int bjvl;
    protected boolean bjvm = true;
    protected boolean bjvn = false;

    public SFGUID qvt() {
        return this.afs;
    }

    public void aae(mfr mfr2) {
        this.afs = mfr2.afs;
        this.GUID = mfr2.GUID;
        this.bjvl = mfr2.bjvl;
        this.bjvm = mfr2.bjvm;
        this.ajnu = mfr2.ajnu;
        this.acom = mfr2.acom;
        this.bjvn = mfr2.bjvn;
    }

    public void blu(SFGUID sFGUID) {
        this.afs = sFGUID;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public int getRequestType() {
        return this.bjvl;
    }

    protected void clt(int n) {
        this.bjvl = n;
    }

    public boolean qzk() {
        return this.bjvn;
    }

    public void bls(boolean bl) {
        this.bjvn = bl;
    }

    public void bjk(boolean bl) {
        this.ajnu = bl;
    }

    public boolean qzl() {
        return this.ajnu;
    }

    public void blt(boolean bl) {
        this.bjvm = bl;
    }

    public boolean qzm() {
        return this.bjvm;
    }

    public void clear() {
    }

    public boolean kos() {
        return this.acom;
    }

    public void avf(boolean bl) {
        this.acom = bl;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("[SFRequestBase:");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(",");
        stringBuilder.append("ReqType=");
        stringBuilder.append(this.dny(this.bjvl));
        stringBuilder.append(",");
        stringBuilder.append("RequestingObjectGUID=");
        stringBuilder.append(this.afs);
        stringBuilder.append(",");
        stringBuilder.append("Receipt=");
        stringBuilder.append(this.ajnu);
        stringBuilder.append(",");
        stringBuilder.append("ConditionalReceipt=");
        stringBuilder.append(this.acom);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public String dny(int n) {
        return this.getClass().getSimpleName();
    }

    public static final String dnz(int n) {
        return null;
    }

    public final int qzn() {
        return this.bjvl & 0xFF;
    }

    protected static final int aaa(StringBuilder stringBuilder, int n, int n2, String string) {
        if ((n & n2) != 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append('+');
            }
            stringBuilder.append(string);
            n &= ~n2;
        }
        return n;
    }
}

