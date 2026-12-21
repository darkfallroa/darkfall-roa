// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class dgr
extends axw {
    public gct eqI;
    public final int tj;

    public dgr(gct gct2, int n2) {
        assert (gct2 != null);
        assert (n2 < 159);
        assert (n2 > 0);
        this.eqI = gct2;
        this.tj = n2;
    }

    @Override
    public final gct Gf() {
        return this.eqI;
    }

    @Override
    public final void d(gct gct2) {
        this.eqI = gct2;
    }

    public final boolean equals(Object object) {
        if (object instanceof dgr) {
            dgr dgr2 = (dgr)object;
            if (!this.eqI.getGUID().equals(dgr2.eqI.getGUID())) {
                return false;
            }
            return this.tj == dgr2.tj;
        }
        return false;
    }

    public final String getPropertyName() {
        return this.eqI.av(this.tj);
    }

    @Override
    public final void E(List list) {
        enm enm2 = this.eqI.h(this.tj, -1);
        if (enm2 == null) {
            return;
        }
        list.add(enm2);
    }

    @Override
    public final void b(int n2, List list) {
        int[] nArray = this.eqI.baR();
        if (nArray[this.tj] > this.bor) {
            enm enm2 = this.eqI.h(this.tj, this.bor);
            if (enm2 == null) {
                return;
            }
            list.add(enm2);
            this.bor = n2;
        }
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectLinkToFixedProperty: SO=");
        stringBuilder.append(this.eqI.getGUID());
        stringBuilder.append(" Property='");
        stringBuilder.append(this.getPropertyName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

