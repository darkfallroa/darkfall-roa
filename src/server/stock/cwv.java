// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cwv {
    public int hQ = 0;
    public SFGUID efv = null;
    public int bu = -1;
    public gkl efw = null;
    public cb efx = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFTransactionSession: SessionID=");
        stringBuilder.append(this.hQ);
        stringBuilder.append(" RequestorClientGUID=");
        stringBuilder.append(this.efv);
        stringBuilder.append(" TransactionType='");
        stringBuilder.append(this.efw.bfi());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

