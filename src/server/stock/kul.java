// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFGUID;

public class kul
extends esw {
    private static final boolean Xi = false;
    private hpe kxq = null;
    private ArrayList kKX;

    public final void a(SFGUID sFGUID, boolean bl2, int n2, String string, boolean bl3) {
        assert (sFGUID != null);
        assert (string != null);
        gfd gfd2 = (gfd)this.MessageDelegator.a(7430, this.GUID, sFGUID);
        gfd2.hhS = bl2 ? 1 : 1;
        gfd2.hhR = n2;
        gfd2.hhT = string;
        gfd2.hhU = bl3;
        this.MessageDelegator.w(gfd2);
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n2, dqc dqc2, double d2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (n2 >= 0);
        assert (dqc2 != null);
        if (d2 > 0.0) {
            aea aea2 = new aea(this, null);
            aea2.amt = this.MessageDelegator.yx().TotalTime + d2;
            aea2.amu = true;
            aea2.RelationGUID = sFGUID;
            aea2.amv = sFGUID2;
            aea2.amw = sFGUID3;
            aea2.lh = n2;
            aea2.amx = dqc2;
            aea2.Name = dqc2.getName();
            this.a(aea2);
            return;
        }
        if (this.kKX != null && !this.kKX.isEmpty()) {
            int n3 = 0;
            while (n3 < this.kKX.size()) {
                aea aea3 = (aea)this.kKX.get(n3);
                if (!aea3.Name.equals(dqc2.getName())) {
                    ++n3;
                    continue;
                }
                if (aea3.amu) {
                    this.kKX.remove(n3);
                    continue;
                }
                this.kKX.remove(n3);
                this.kxq.jg(aea3.RelationGUID);
            }
        }
        gp gp2 = new gp();
        gp2.RelationType = 1281;
        gp2.GUID = sFGUID;
        gp2.gO = sFGUID2;
        gp2.vj = sFGUID3;
        gp2.qH = false;
        gp2.lh = n2;
        gp2.li = dqc2.oo();
        gp2.lj = dqc2.kD();
        gp2.lk = dqc2.getRotation();
        gp2.ll = false;
        this.kxq.a(gp2);
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (hip.bqA()) {
            SFGUID sFGUID = bvd.i(bvd.cXm, this.GUID.getNodeID());
            this.kxq = (hpe)this.MessageDelegator.aKm().bkz().br(sFGUID);
        } else {
            assert (bvd.cXm.getNodeID() == this.GUID.getNodeID()) : "NODES NOT THE SAME!";
            this.kxq = (hpe)this.MessageDelegator.aKm().bkz().br(bvd.cXm);
        }
    }

    public final void o(SFGUID sFGUID, String string) {
        assert (sFGUID != null);
        aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID);
        this.MessageDelegator.w(aon2);
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, String string, double d2) {
        if (d2 > 0.0) {
            aea aea2 = new aea(this, null);
            aea2.amt = this.MessageDelegator.yx().TotalTime + d2;
            aea2.amu = false;
            aea2.RelationGUID = sFGUID;
            aea2.amv = sFGUID2;
            aea2.amw = sFGUID3;
            aea2.Name = string;
            this.a(aea2);
            return;
        }
        if (this.kKX != null && !this.kKX.isEmpty()) {
            int n2 = 0;
            while (n2 < this.kKX.size()) {
                aea aea3 = (aea)this.kKX.get(n2);
                if (!aea3.Name.equals(string)) {
                    ++n2;
                    continue;
                }
                if (aea3.amu) {
                    this.kKX.remove(n2);
                    continue;
                }
                this.kKX.remove(n2);
                this.kxq.jg(aea3.RelationGUID);
            }
        }
        this.kxq.jg(sFGUID);
    }

    public void cgt() {
        if (this.kKX == null || this.kKX.isEmpty()) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime;
        while (!this.kKX.isEmpty() && ((aea)this.kKX.get((int)0)).amt <= d2) {
            aea aea2 = (aea)this.kKX.get(0);
            if (aea2.amu) {
                gp gp2 = new gp();
                gp2.RelationType = 1281;
                gp2.GUID = aea2.RelationGUID;
                gp2.gO = aea2.amv;
                gp2.vj = aea2.amw;
                gp2.qH = false;
                gp2.lh = aea2.lh;
                gp2.li = aea2.amx.oo();
                gp2.lj = aea2.amx.kD();
                gp2.lk = aea2.amx.getRotation();
                gp2.ll = false;
                this.kxq.a(gp2);
            } else {
                this.kxq.jg(aea2.RelationGUID);
            }
            this.kKX.remove(0);
        }
    }

    private void a(aea aea2) {
        if (this.kKX == null) {
            this.kKX = kvs.cgy();
        }
        for (int i2 = 0; i2 < this.kKX.size(); ++i2) {
            if (!(((aea)this.kKX.get((int)i2)).amt > aea2.amt)) continue;
            this.kKX.add(i2, aea2);
            return;
        }
        this.kKX.add(aea2);
    }

    public final void a(SFGUID sFGUID, cyw[] cywArray) {
        assert (sFGUID != null);
        assert (cywArray != null);
        dze dze2 = (dze)this.MessageDelegator.a(6918, this.GUID, sFGUID);
        dze2.eLf = cywArray;
        this.MessageDelegator.w(dze2);
    }

    public final void a(SFGUID sFGUID, int n2, int n3, aca aca2) {
        assert (sFGUID != null);
        assert (aca2 != null);
        jqh jqh2 = (jqh)this.MessageDelegator.a(6919, this.GUID, sFGUID);
        jqh2.lh = n2;
        jqh2.dh = n3;
        jqh2.NK = aca2;
        this.MessageDelegator.w(jqh2);
    }

    public final void a(SFGUID sFGUID, bqx[] bqxArray) {
        assert (sFGUID != null);
        assert (bqxArray != null);
        dyy dyy2 = (dyy)this.MessageDelegator.a(6917, this.GUID, sFGUID);
        dyy2.eKU = bqxArray;
        this.MessageDelegator.w(dyy2);
    }
}

