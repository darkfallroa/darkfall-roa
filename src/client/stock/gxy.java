// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gxy
extends gxv {
    public static final int akce = 1;
    public static final int akcf = 2;
    public static final int akcg = 3;
    public static final int akch = 4;
    public int ahrv = 0;
    public int akci = 0;
    public int akcj = -1;
    public SFGUID akck = null;
    public SFGUID akcl = null;

    gxy() {
        super(11034);
        this.avf(false);
    }

    public final int lpa() {
        return this.ahrv;
    }

    public final void cuc(int n) {
        this.ahrv = n;
    }

    public final int lpb() {
        return this.akci;
    }

    public final void cud(int n) {
        this.akci = n;
    }

    public int lpc() {
        return this.akcj;
    }

    public void cue(int n) {
        this.akcj = n;
    }

    public final SFGUID lpd() {
        return this.akck;
    }

    public final void bjc(SFGUID sFGUID) {
        this.akck = sFGUID;
    }

    public final SFGUID lpe() {
        return this.akcl;
    }

    public final void bjd(SFGUID sFGUID) {
        this.akcl = sFGUID;
    }

    public static final String cuf(int n) {
        switch (n) {
            case 1: {
                return "Receiving Object Not Found";
            }
            case 2: {
                return "Receiving OS Not Found";
            }
            case 3: {
                return "Outgoing Check Returned Null";
            }
            case 4: {
                return "Incoming Check Returned Null";
            }
        }
        return "Unknown ErrorType: " + n;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(gxy.cuf(this.ahrv));
        stringBuilder.append("' FailedMessageType=");
        stringBuilder.append(this.akci);
        stringBuilder.append(" FailedMessageTag=");
        stringBuilder.append(this.akcj);
        stringBuilder.append(" FailedFromGUID=");
        stringBuilder.append(this.akck);
        stringBuilder.append(" FailedToGUID=");
        stringBuilder.append(this.akcl);
        return stringBuilder.toString();
    }
}

