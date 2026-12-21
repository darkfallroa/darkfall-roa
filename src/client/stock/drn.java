// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public abstract class drn {
    private final int yzq;
    public SFGUID yzr;
    public SFGUID afs = null;
    public int yzs = 0;
    public int yzt = 0;

    public drn(int n) {
        this.yzq = n;
    }

    public final int jmy() {
        return this.yzq;
    }

    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": TransactionType='");
        stringBuilder.append(this.jna());
        stringBuilder.append("' TransactionGUID=");
        stringBuilder.append(this.yzr);
        stringBuilder.append(" RequestingObjectGUID=");
        stringBuilder.append(this.afs);
        stringBuilder.append(" ObjectAResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.yzs));
        stringBuilder.append("' ObjectBResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.yzt));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public final String jna() {
        return drg.cdp(this.yzq);
    }

    public final boolean cds(int n) {
        assert (n > 0);
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.uxj);
    }

    public final boolean jnb() {
        assert (this.yzs > 0);
        assert (this.yzt > 0);
        boolean bl = this.cds(this.yzs);
        if (drg.cdq(this.yzq)) {
            return bl;
        }
        boolean bl2 = this.cds(this.yzt);
        if (bl == bl2) {
            return false;
        }
        return bl || bl2;
    }

    public boolean dwj() {
        assert (this.yzq > 0);
        if (this.yzr == null) {
            nhv.aav(5, "SFTransactionInfo", "validate() TransactionGUID is null.");
            return false;
        }
        if (this.afs == null) {
            nhv.aav(5, "SFTransactionInfo", "validate() RequestingObjectGUID is null.");
            return false;
        }
        if (this.yzs <= 0) {
            nhv.aav(5, "SFTransactionInfo", "validate() ObjectAResourceType is invalid.");
            return false;
        }
        if (this.yzt <= 0) {
            nhv.aav(5, "SFTransactionInfo", "validate() ObjectBResourceType is invalid.");
            return false;
        }
        return true;
    }
}

