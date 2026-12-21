// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class jad {
    public SFGUID GUID = null;
    public SFGUID ada = null;
    public boolean jse = false;
    public boolean awP = false;
    public int jsf;
    protected boolean jsg = true;
    protected boolean jsh = false;

    public SFGUID GC() {
        return this.ada;
    }

    public void e(jad jad2) {
        this.ada = jad2.ada;
        this.GUID = jad2.GUID;
        this.jsf = jad2.jsf;
        this.jsg = jad2.jsg;
        this.awP = jad2.awP;
        this.jse = jad2.jse;
        this.jsh = jad2.jsh;
    }

    public void i(SFGUID sFGUID) {
        this.ada = sFGUID;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public int getRequestType() {
        return this.jsf;
    }

    protected void cd(int n2) {
        this.jsf = n2;
    }

    public boolean bMU() {
        return this.jsh;
    }

    public void mN(boolean bl2) {
        this.jsh = bl2;
    }

    public void ey(boolean bl2) {
        this.awP = bl2;
    }

    public boolean bMV() {
        return this.awP;
    }

    public void mO(boolean bl2) {
        this.jsg = bl2;
    }

    public boolean bMW() {
        return this.jsg;
    }

    public void clear() {
    }

    public boolean bMX() {
        return this.jse;
    }

    public void mP(boolean bl2) {
        this.jse = bl2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("[SFRequestBase:");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(",");
        stringBuilder.append("ReqType=");
        stringBuilder.append(this.lD(this.jsf));
        stringBuilder.append(",");
        stringBuilder.append("RequestingObjectGUID=");
        stringBuilder.append(this.ada.toString());
        stringBuilder.append(",");
        stringBuilder.append("Receipt=");
        stringBuilder.append(this.awP);
        stringBuilder.append(",");
        stringBuilder.append("ConditionalReceipt=");
        stringBuilder.append(this.jse);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public String lD(int n2) {
        return this.getClass().getSimpleName();
    }

    public static final String EF(int n2) {
        return null;
    }

    public final int bMY() {
        return this.jsf & 0xFF;
    }

    protected static final int a(StringBuilder stringBuilder, int n2, int n3, String string) {
        if ((n2 & n3) != 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append('+');
            }
            stringBuilder.append(string);
            n2 &= ~n3;
        }
        return n2;
    }
}

