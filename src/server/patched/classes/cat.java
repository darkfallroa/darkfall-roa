// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGameTime;

public class cat
implements DfRoa64Food.SprintRegen {
    private static final double dvF = 1.0;
    private static final float dvG = -5.0f;
    private static final float dvH = 10.0f;
    private static final float dvI = -5.0f;
    private final drx aZn;
    private Map dvJ = kvs.cgz();
    private boolean dvK = true;
    private double Xe = 0.0;
    private boolean dfFoodSprinting;

    public cat(drx drx2) {
        assert (drx2.isServerObject());
        this.aZn = drx2;
    }

    public boolean aaT() {
        return this.dvK;
    }

    public void ee(boolean bl) {
        this.dvK = bl;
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

    public boolean kL(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)"isRegenerationActive() AttributeType is invalid.");
            return false;
        }
        jqd jqd2 = (jqd)this.dvJ.get(n);
        if (jqd2 == null) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("isRegenerationActive() Attribute '" + nc.bg(n) + "' is not registered."));
            return false;
        }
        return jqd2.Active;
    }

    public void du(float f) {
        ifd ifd2 = (ifd)this.dvJ.get(1504);
        ifd2.hN(f);
    }

    public void X(int n, int n2) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)"registerAttribute() AttributeType is invalid.");
            return;
        }
        if (n2 <= 0) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)"registerAttribute() RateAttributeType is invalid.");
            return;
        }
        if (!nc.bl(n)) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("registerAttribute() Attribute '" + nc.bg(n) + "' has no related types."));
            return;
        }
        if (this.dvJ.containsKey(n)) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("registerAttribute() Attribute '" + nc.bg(n) + "' is already registered."));
            return;
        }
        bka bka2 = (bka)this.aZn.aup().jt(n);
        if (bka2 == null) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("registerAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + nc.bg(n) + "'"));
            return;
        }
        efr efr2 = this.aZn.aup().jt(n2);
        if (efr2 == null) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("registerAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + nc.bg(n2) + "'"));
            return;
        }
        lqb lqb2 = new lqb(this);
        lqb2.jNV = bka2;
        lqb2.lqW = efr2;
        this.dvJ.put(bka2.getType(), lqb2);
    }

    public void aaU() {
        int n = 1504;
        assert (nc.bl(n));
        if (this.dvJ.containsKey(n)) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("registerBreathAttribute() Attribute '" + nc.bg(n) + "' is already registered."));
            return;
        }
        bka bka2 = (bka)this.aZn.aup().jt(n);
        if (bka2 == null) {
            String string = nc.bg(n);
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("registerBreathAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + string + "'"));
            return;
        }
        n = 1520;
        bka bka3 = (bka)this.aZn.aup().jt(n);
        if (bka3 == null) {
            String string = nc.bg(n);
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("registerBreathAttribute() CreatureObject " + this.aZn.getGUID() + " does not contain attribute '" + string + "'"));
            return;
        }
        ifd ifd2 = new ifd(this);
        ifd2.jNV = bka2;
        ifd2.hN(bka3.OX());
        ifd2.iNS = 10.0f;
        this.dvJ.put(bka2.getType(), ifd2);
    }

    public void l(int n, boolean bl) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)"setRegenerationActive() AttributeType is invalid.");
            return;
        }
        jqd jqd2 = (jqd)this.dvJ.get(n);
        if (jqd2 == null) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("setRegenerationActive() Attribute '" + nc.bg(n) + "' is not registered."));
            return;
        }
        jqd2.nl(bl);
    }

    public void R(double d) {
        this.Xe = d;
    }

    public void kM(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)"unregisterAttribute() AttributeType is invalid.");
            return;
        }
        jqd jqd2 = (jqd)this.dvJ.remove(n);
        if (jqd2 == null) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("unregisterAttribute() Attribute '" + nc.bg(n) + "'"));
            return;
        }
    }

    public void g(int n, float f) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)"updateRegenerationRate() AttributeType is invalid.");
            return;
        }
        if (f < 0.0f) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)"updateRegenerationRate() RegenerationRate is invalid.");
            return;
        }
        lqb lqb2 = (lqb)this.dvJ.get(n);
        if (lqb2 == null) {
            dkh.c((int)5, (String)"SFAttributeRegenerationManager", (String)("updateRegenerationRate() Attribute '" + nc.bg(n) + "' is not registered."));
            return;
        }
        lqb2.jXq = f;
    }

    private void a(ifd ifd2) {
        if (this.aZn.iH().LI().bYc()) {
            if (ifd2.iNT) {
                if (this.aZn.bbg()) {
                    ((beo)((Object)this.aZn)).atU().yS(arc.aTe);
                }
            } else {
                ifd2.iNT = true;
            }
            if (ifd2.bCw()) {
                int n = 352;
                int n2 = mk.uo;
                int n3 = arc.aRd;
                this.aZn.a(n, n2, this.aZn.br(), n3, -5.0f, null);
                return;
            }
            float f = ifd2.iNR;
            ifd2.jNV.fw(f);
        } else {
            ifd2.iNT = false;
            if (ifd2.abm()) {
                return;
            }
            float f = ifd2.iNS;
            ifd2.jNV.fw(f);
        }
    }

    private void a(lqb lqb2) {
        if (lqb2.abm()) {
            return;
        }
        float f = DfRoa64Food.tickRate(lqb2.bWe(), this.aZn, lqb2, this.dfFoodSprinting);
        if (f == 0.0f) {
            return;
        }
        lqb2.jNV.fw(f);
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

    @Override
    public void dfFoodSprint(boolean bl) {
        this.dfFoodSprinting = bl;
    }
}

