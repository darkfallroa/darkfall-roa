// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGameTime;

public class cat {
    private static final double dvF = 1.0;
    private static final float dvG = -5.0f;
    private static final float dvH = 10.0f;
    private static final float dvI = -5.0f;
    private final drx aZn;
    private Map dvJ = kvs.cgz();
    private boolean dvK = true;
    private double Xe = 0.0;

    public cat(drx drx2) {
        assert (drx2.isServerObject());
        this.aZn = drx2;
    }

    public boolean aaT() {
        return this.dvK;
    }

    public void ee(boolean bl2) {
        this.dvK = bl2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime > this.Xe) {
            this.Xe += 1.0;
            if (!this.aZn.atE()) {
                return;
            }
            if (knm.kBL && this.dvK) {
                this.aaV();
            }
        }
    }

    public boolean kL(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeRegenerationManager", "isRegenerationActive() AttributeType is invalid.");
            return false;
        }
        jqd jqd2 = (jqd)this.dvJ.get(n2);
        if (jqd2 == null) {
            dkh.c(5, "SFAttributeRegenerationManager", "isRegenerationActive() Attribute '" + nc.bg(n2) + "' is not registered.");
            return false;
        }
        return jqd2.Active;
    }

    public void du(float f2) {
        ifd ifd2 = (ifd)this.dvJ.get(1504);
        ifd2.hN(f2);
    }

    public void X(int n2, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeRegenerationManager", "registerAttribute() AttributeType is invalid.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFAttributeRegenerationManager", "registerAttribute() RateAttributeType is invalid.");
            return;
        }
        if (!nc.bl(n2)) {
            dkh.c(5, "SFAttributeRegenerationManager", "registerAttribute() Attribute '" + nc.bg(n2) + "' has no related types.");
            return;
        }
        if (this.dvJ.containsKey(n2)) {
            dkh.c(5, "SFAttributeRegenerationManager", "registerAttribute() Attribute '" + nc.bg(n2) + "' is already registered.");
            return;
        }
        bka bka2 = (bka)this.aZn.aup().jt(n2);
        if (bka2 == null) {
            dkh.c(5, "SFAttributeRegenerationManager", "registerAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + nc.bg(n2) + "'");
            return;
        }
        efr efr2 = this.aZn.aup().jt(n3);
        if (efr2 == null) {
            dkh.c(5, "SFAttributeRegenerationManager", "registerAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + nc.bg(n3) + "'");
            return;
        }
        lqb lqb2 = new lqb(this);
        lqb2.jNV = bka2;
        lqb2.lqW = efr2;
        this.dvJ.put(bka2.getType(), lqb2);
    }

    public void aaU() {
        int n2 = 1504;
        assert (nc.bl(n2));
        if (this.dvJ.containsKey(n2)) {
            dkh.c(5, "SFAttributeRegenerationManager", "registerBreathAttribute() Attribute '" + nc.bg(n2) + "' is already registered.");
            return;
        }
        bka bka2 = (bka)this.aZn.aup().jt(n2);
        if (bka2 == null) {
            String string = nc.bg(n2);
            dkh.c(5, "SFAttributeRegenerationManager", "registerBreathAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + string + "'");
            return;
        }
        n2 = 1520;
        bka bka3 = (bka)this.aZn.aup().jt(n2);
        if (bka3 == null) {
            String string = nc.bg(n2);
            dkh.c(5, "SFAttributeRegenerationManager", "registerBreathAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + string + "'");
            return;
        }
        ifd ifd2 = new ifd(this);
        ifd2.jNV = bka2;
        ifd2.hN(bka3.OX());
        ifd2.iNS = 10.0f;
        this.dvJ.put(bka2.getType(), ifd2);
    }

    public void l(int n2, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeRegenerationManager", "setRegenerationActive() AttributeType is invalid.");
            return;
        }
        jqd jqd2 = (jqd)this.dvJ.get(n2);
        if (jqd2 == null) {
            dkh.c(5, "SFAttributeRegenerationManager", "setRegenerationActive() Attribute '" + nc.bg(n2) + "' is not registered.");
            return;
        }
        jqd2.nl(bl2);
    }

    public void R(double d2) {
        this.Xe = d2;
    }

    public void kM(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeRegenerationManager", "unregisterAttribute() AttributeType is invalid.");
            return;
        }
        jqd jqd2 = (jqd)this.dvJ.remove(n2);
        if (jqd2 == null) {
            dkh.c(5, "SFAttributeRegenerationManager", "unregisterAttribute() Attribute '" + nc.bg(n2) + "'");
            return;
        }
    }

    public void g(int n2, float f2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeRegenerationManager", "updateRegenerationRate() AttributeType is invalid.");
            return;
        }
        if (f2 < 0.0f) {
            dkh.c(5, "SFAttributeRegenerationManager", "updateRegenerationRate() RegenerationRate is invalid.");
            return;
        }
        lqb lqb2 = (lqb)this.dvJ.get(n2);
        if (lqb2 == null) {
            dkh.c(5, "SFAttributeRegenerationManager", "updateRegenerationRate() Attribute '" + nc.bg(n2) + "' is not registered.");
            return;
        }
        lqb2.jXq = f2;
    }

    private void a(ifd ifd2) {
        if (this.aZn.iH().LI().bYc()) {
            if (ifd2.iNT) {
                if (this.aZn.bbg()) {
                    ((beo)this.aZn).atU().yS(arc.aTe);
                }
            } else {
                ifd2.iNT = true;
            }
            if (ifd2.bCw()) {
                int n2 = 352;
                int n3 = mk.uo;
                int n4 = arc.aRd;
                this.aZn.a(n2, n3, this.aZn.br(), n4, -5.0f, null);
                return;
            }
            float f2 = ifd2.iNR;
            ifd2.jNV.fw(f2);
        } else {
            ifd2.iNT = false;
            if (ifd2.abm()) {
                return;
            }
            float f3 = ifd2.iNS;
            ifd2.jNV.fw(f3);
        }
    }

    private void a(lqb lqb2) {
        if (lqb2.abm()) {
            return;
        }
        float f2 = lqb2.bWe();
        if (f2 == 0.0f) {
            return;
        }
        lqb2.jNV.fw(f2);
    }

    private void aaV() {
        if (this.dvJ.isEmpty()) {
            return;
        }
        for (jqd jqd2 : this.dvJ.values()) {
            if (!jqd2.Active) continue;
            if (jqd2 instanceof ifd) {
                this.a((ifd)jqd2);
                continue;
            }
            if (!(jqd2 instanceof lqb)) continue;
            this.a((lqb)jqd2);
        }
    }
}

