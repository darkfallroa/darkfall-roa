// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.util.SFGUID;

public class imu {
    private final SFStateObjectConstants$CompositeStateObjectTypes iXU;
    private int Lh = 0;
    private SFGUID GUID = null;
    private List iXV = kvs.Il(2);
    private List iXW = kvs.Il(2);
    private boolean iXX = false;
    private boolean iXY = false;

    public imu(SFStateObjectConstants$CompositeStateObjectTypes sFStateObjectConstants$CompositeStateObjectTypes) {
        assert (sFStateObjectConstants$CompositeStateObjectTypes != null);
        this.iXU = sFStateObjectConstants$CompositeStateObjectTypes;
    }

    public final SFStateObjectConstants$CompositeStateObjectTypes bGy() {
        return this.iXU;
    }

    public final int bGz() {
        return this.Lh;
    }

    public final void Dr(int n2) {
        assert (n2 > 0);
        this.Lh = n2;
    }

    public final SFGUID getGUID() {
        return this.GUID;
    }

    public final void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final List bGA() {
        return this.iXW;
    }

    public final boolean bGB() {
        return this.iXX;
    }

    public final void mi(boolean bl2) {
        this.iXX = bl2;
    }

    public final boolean bGC() {
        return this.iXY;
    }

    public final void mj(boolean bl2) {
        this.iXY = bl2;
    }

    public final void ka(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        djn djn2 = this.kc(sFGUID);
        if (djn2 != null) {
            return;
        }
        djn2 = new djn(sFGUID);
        djn2.esQ = false;
        this.iXW.add(djn2);
        this.iXX = true;
    }

    public final void a(gmv gmv2, int n2) {
        assert (gmv2 != null);
        assert (n2 > 160);
        assert (gmv2.wD(n2));
        bdz bdz2 = new bdz(gmv2, n2);
        if (this.iXV.contains(bdz2)) {
            return;
        }
        this.iXV.add(bdz2);
    }

    public final void a(gct gct2, int n2) {
        assert (gct2 != null);
        assert (n2 < 159);
        assert (n2 > 0);
        assert (gct2.vq(n2));
        dgr dgr2 = new dgr(gct2, n2);
        if (this.iXV.contains(dgr2)) {
            return;
        }
        this.iXV.add(dgr2);
    }

    public final void aS(List list) {
        assert (!this.iXV.isEmpty());
        int n2 = this.iXV.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            axw axw2 = (axw)this.iXV.get(i2);
            axw2.E(list);
        }
    }

    public final void g(int n2, List list) {
        assert (!this.iXV.isEmpty());
        int n3 = this.iXV.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            axw axw2 = (axw)this.iXV.get(i2);
            axw2.b(n2, list);
        }
    }

    public final void kb(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        djn djn2 = this.kc(sFGUID);
        if (djn2 == null) {
            return;
        }
        this.iXW.remove(djn2);
    }

    public final void f(gct gct2) {
        assert (gct2 != null);
        int n2 = this.iXV.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            axw axw2 = (axw)this.iXV.get(i2);
            if (!(axw2 instanceof dgr)) continue;
            dgr dgr2 = (dgr)axw2;
            if (dgr2.tj != 5 || !axw2.Gf().getGUID().equalsObjectSpace(gct2.getGUID())) continue;
            assert (axw2.Gf().baN() == gct2.baN());
            axw2.d(gct2);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCompositeStateObject: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" NumberOfLinks=");
        stringBuilder.append(this.iXV.size());
        stringBuilder.append(" UpdateReceiverCount=");
        stringBuilder.append(this.iXW.size());
        return stringBuilder.toString();
    }

    private djn kc(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n2 = this.iXW.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            djn djn2 = (djn)this.iXW.get(i2);
            if (!djn2.bT.equals(sFGUID)) continue;
            return djn2;
        }
        return null;
    }
}

