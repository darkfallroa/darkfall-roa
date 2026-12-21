// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drj {
    public int hjo = 0;
    public SFGUID yzh = null;
    public int nhn = -1;
    public drn yzi = null;
    public dsw yzj = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFTransactionSession: SessionID=");
        stringBuilder.append(this.hjo);
        stringBuilder.append(" RequestorClientGUID=");
        stringBuilder.append(this.yzh);
        stringBuilder.append(" TransactionType='");
        stringBuilder.append(this.yzi.jna());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

