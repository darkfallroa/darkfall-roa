// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class awq
extends awo {
    public awk ema;
    public final int gzy;

    public awq(awk awk2, int n) {
        assert (awk2 != null);
        assert (n < 159);
        assert (n > 0);
        this.ema = awk2;
        this.gzy = n;
    }

    @Override
    public final awk ccx() {
        return this.ema;
    }

    @Override
    public final void aam(awk awk2) {
        this.ema = awk2;
    }

    public final boolean equals(Object object) {
        if (object instanceof awq) {
            awq awq2 = (awq)object;
            if (!this.ema.cci().equals(awq2.ema.cci())) {
                return false;
            }
            return this.gzy == awq2.gzy;
        }
        return false;
    }

    public final String ccy() {
        return this.ema.ald(this.gzy);
    }

    @Override
    public final void aax(List list) {
        asq asq2 = this.ema.abi(this.gzy, -1);
        if (asq2 == null) {
            return;
        }
        list.add(asq2);
    }

    @Override
    public final void aac(int n, List list) {
        int[] nArray = this.ema.ccn();
        if (nArray[this.gzy] > this.gzt) {
            asq asq2 = this.ema.abi(this.gzy, this.gzt);
            if (asq2 == null) {
                return;
            }
            list.add(asq2);
            this.gzt = n;
        }
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectLinkToFixedProperty: SO=");
        stringBuilder.append(this.ema.cci());
        stringBuilder.append(" Property='");
        stringBuilder.append(this.ccy());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

