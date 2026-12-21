// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGameTime;

public class csk {
    private static final double rbo = 1.0;
    private static final float rbp = -5.0f;
    private static final float rbq = 10.0f;
    private static final float rbr = -5.0f;
    final css rbs;
    private Map rbt = ner.rzk();
    private boolean rbu = true;
    private double cbd = 0.0;

    public csk(css css2) {
        assert (css2.gvu());
        this.rbs = css2;
    }

    public boolean gzo() {
        return this.rbu;
    }

    public void aog(boolean bl) {
        this.rbu = bl;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime > this.cbd) {
            this.cbd += 1.0;
            if (!this.rbs.gwi()) {
                return;
            }
            if (ddt.txb && this.rbu) {
                this.gzq();
            }
        }
    }

    public boolean big(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeRegenerationManager", "isRegenerationActive() AttributeType is invalid: " + n + " Name: " + SFAttributeTypes.adx(n));
            return false;
        }
        csl csl2 = (csl)this.rbt.get(n);
        if (csl2 == null) {
            nhv.aav(5, "SFAttributeRegenerationManager", "isRegenerationActive() Attribute '" + SFAttributeTypes.adx(n) + "' is not registered.");
            return false;
        }
        return csl2.Active;
    }

    public void ajh(float f) {
        csm csm2 = (csm)this.rbt.get(1504);
        csm2.aji(f);
    }

    public void adh(int n, int n2) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeRegenerationManager", "registerAttribute() AttributeType is invalid.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFAttributeRegenerationManager", "registerAttribute() RateAttributeType is invalid.");
            return;
        }
        if (!SFAttributeTypes.aec(n)) {
            nhv.aav(5, "SFAttributeRegenerationManager", "registerAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' has no related types.");
            return;
        }
        if (this.rbt.containsKey(n)) {
            nhv.aav(5, "SFAttributeRegenerationManager", "registerAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' is already registered.");
            return;
        }
        aga aga2 = (aga)this.rbs.gvx().adb(n);
        if (aga2 == null) {
            nhv.aav(5, "SFAttributeRegenerationManager", "registerAttribute() CreatureObject " + String.valueOf(this.rbs.getGUID()) + " does not contain attribute '" + SFAttributeTypes.adx(n) + "'");
            return;
        }
        afu afu2 = this.rbs.gvx().adb(n2);
        if (afu2 == null) {
            nhv.aav(5, "SFAttributeRegenerationManager", "registerAttribute() CreatureObject " + String.valueOf(this.rbs.getGUID()) + " does not contain attribute '" + SFAttributeTypes.adx(n2) + "'");
            return;
        }
        csn csn2 = new csn(this);
        csn2.rbw = aga2;
        csn2.rcc = afu2;
        this.rbt.put(aga2.getType(), csn2);
    }

    public void gzp() {
        int n = 1504;
        assert (SFAttributeTypes.aec(n));
        if (this.rbt.containsKey(n)) {
            nhv.aav(5, "SFAttributeRegenerationManager", "registerBreathAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' is already registered.");
            return;
        }
        aga aga2 = (aga)this.rbs.gvx().adb(n);
        if (aga2 == null) {
            String string = SFAttributeTypes.adx(n);
            nhv.aav(5, "SFAttributeRegenerationManager", "registerBreathAttribute() CreatureObject " + String.valueOf(this.rbs.getGUID()) + " does not contain attribute '" + string + "'");
            return;
        }
        n = 1520;
        aga aga3 = (aga)this.rbs.gvx().adb(n);
        if (aga3 == null) {
            String string = SFAttributeTypes.adx(n);
            nhv.aav(5, "SFAttributeRegenerationManager", "registerBreathAttribute() CreatureObject " + String.valueOf(this.rbs.getGUID()) + " does not contain attribute '" + string + "'");
            return;
        }
        csm csm2 = new csm(this);
        csm2.rbw = aga2;
        csm2.aji(aga3.aom());
        csm2.rbz = 10.0f;
        this.rbt.put(aga2.getType(), csm2);
    }

    public float bih(int n) {
        if (n <= 0) {
            return 0.0f;
        }
        csl csl2 = (csl)this.rbt.get(n);
        if (csl2 == null) {
            return 0.0f;
        }
        if (csl2 instanceof csn) {
            return ((csn)csl2).orj;
        }
        if (csl2 instanceof csm) {
            return ((csm)csl2).rbz;
        }
        return 0.0f;
    }

    public void aab(int n, boolean bl, String string) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeRegenerationManager", "setRegenerationActive() AttributeType is invalid.");
            return;
        }
        csl csl2 = (csl)this.rbt.get(n);
        if (csl2 == null) {
            nhv.aav(5, "SFAttributeRegenerationManager", "setRegenerationActive() Attribute '" + SFAttributeTypes.adx(n) + "' is not registered.");
            return;
        }
        csl2.aaa(bl, string);
    }

    public void aeq(double d) {
        this.cbd = d;
    }

    public void bii(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeRegenerationManager", "unregisterAttribute() AttributeType is invalid.");
            return;
        }
        csl csl2 = (csl)this.rbt.remove(n);
        if (csl2 == null) {
            nhv.aav(5, "SFAttributeRegenerationManager", "unregisterAttribute() Attribute '" + SFAttributeTypes.adx(n) + "'");
            return;
        }
    }

    public void aar(int n, float f) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeRegenerationManager", "updateRegenerationRate() AttributeType is invalid.");
            return;
        }
        if (n != 400 && f < 0.0f) {
            nhv.aav(5, "SFAttributeRegenerationManager", "updateRegenerationRate() RegenerationRate is invalid: " + f + " Attribute: " + SFAttributeTypes.adx(n));
            return;
        }
        csn csn2 = (csn)this.rbt.get(n);
        if (csn2 == null) {
            nhv.aav(5, "SFAttributeRegenerationManager", "updateRegenerationRate() Attribute '" + SFAttributeTypes.adx(n) + "' is not registered.");
            return;
        }
        csn2.orj = f;
    }

    private void aaa(csm csm2) {
        if (this.rbs.hah().goy().goi()) {
            csm2.rca = true;
            if (csm2.gzt()) {
                int n = 352;
                int n2 = bsb.mqb;
                int n3 = SFSkillConstants.vzb;
                this.rbs.aaa(n, n2, this.rbs.getResourceType(), n3, -5.0f, null);
                return;
            }
            float f = csm2.rby;
            csm2.rbw.aaj(f);
        } else {
            csm2.rca = false;
            if (csm2.gzr()) {
                return;
            }
            float f = csm2.rbz;
            csm2.rbw.aaj(f);
        }
    }

    private void aaa(csn csn2) {
        float f = csn2.fsh();
        if (f == 0.0f) {
            return;
        }
        if (f > 0.0f && csn2.gzr()) {
            return;
        }
        csn2.rbw.aaj(f);
    }

    private void gzq() {
        if (this.rbt.isEmpty()) {
            return;
        }
        for (csl csl2 : this.rbt.values()) {
            if (!csl2.Active) continue;
            if (csl2 instanceof csm) {
                this.aaa((csm)csl2);
                continue;
            }
            if (!(csl2 instanceof csn)) continue;
            this.aaa((csn)csl2);
        }
    }
}

