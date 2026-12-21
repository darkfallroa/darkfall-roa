// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class gkl {
    private final int hnB;
    public SFGUID hqw;
    public SFGUID ada = null;
    public int hqx = 0;
    public int hqy = 0;

    public gkl(int n2) {
        this.hnB = n2;
    }

    public final int bfh() {
        return this.hnB;
    }

    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": TransactionType='");
        stringBuilder.append(this.bfi());
        stringBuilder.append("' TransactionGUID=");
        stringBuilder.append(this.hqw);
        stringBuilder.append(" RequestingObjectGUID=");
        stringBuilder.append(this.ada);
        stringBuilder.append(" ObjectAResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.hqx));
        stringBuilder.append("' ObjectBResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.hqy));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public final String bfi() {
        return hyk.Bp(this.hnB);
    }

    public final boolean wr(int n2) {
        assert (n2 > 0);
        return hsj.bvJ().isDescendant(n2, lft.let);
    }

    public final boolean bfj() {
        assert (this.hqx > 0);
        assert (this.hqy > 0);
        boolean bl2 = this.wr(this.hqx);
        if (hyk.Bq(this.hnB)) {
            return bl2;
        }
        boolean bl3 = this.wr(this.hqy);
        if (bl2 == bl3) {
            return false;
        }
        return bl2 || bl3;
    }

    public boolean validate() {
        assert (this.hnB > 0);
        if (this.hqw == null) {
            dkh.c(5, "SFTransactionInfo", "validate() TransactionGUID is null.");
            return false;
        }
        if (this.ada == null) {
            dkh.c(5, "SFTransactionInfo", "validate() RequestingObjectGUID is null.");
            return false;
        }
        if (this.hqx <= 0) {
            dkh.c(5, "SFTransactionInfo", "validate() ObjectAResourceType is invalid.");
            return false;
        }
        if (this.hqy <= 0) {
            dkh.c(5, "SFTransactionInfo", "validate() ObjectBResourceType is invalid.");
            return false;
        }
        return true;
    }
}

