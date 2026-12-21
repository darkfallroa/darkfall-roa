// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lpv
extends lnv {
    public static final int lqK = 1;
    public static final int lqL = 2;
    public static final int lqM = 3;
    public static final int lqN = 4;
    public int aXI = 0;
    public int lqO = 0;
    public int lqP = -1;
    public SFGUID lqQ = null;
    public SFGUID lqR = null;

    lpv() {
        super(11034);
        this.mP(false);
    }

    public final int bkN() {
        return this.aXI;
    }

    public final void xH(int n2) {
        this.aXI = n2;
    }

    public final int cpa() {
        return this.lqO;
    }

    public final void LB(int n2) {
        this.lqO = n2;
    }

    public int cpb() {
        return this.lqP;
    }

    public void LC(int n2) {
        this.lqP = n2;
    }

    public final SFGUID cpc() {
        return this.lqQ;
    }

    public final void mU(SFGUID sFGUID) {
        this.lqQ = sFGUID;
    }

    public final SFGUID cpd() {
        return this.lqR;
    }

    public final void mV(SFGUID sFGUID) {
        this.lqR = sFGUID;
    }

    public static final String LD(int n2) {
        switch (n2) {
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
        return "Unknown ErrorType: " + n2;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(lpv.LD(this.aXI));
        stringBuilder.append("' FailedMessageType=");
        stringBuilder.append(this.lqO);
        stringBuilder.append(" FailedMessageTag=");
        stringBuilder.append(this.lqP);
        stringBuilder.append(" FailedFromGUID=");
        stringBuilder.append(this.lqQ);
        stringBuilder.append(" FailedToGUID=");
        stringBuilder.append(this.lqR);
        return stringBuilder.toString();
    }
}

