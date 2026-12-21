// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIPetTacticBase;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFVector3;

public class qbn
extends SFAIPetTacticBase {
    private static final float cdex = 1.0E-4f;
    private final SFVector3 cdey = new SFVector3();
    private final SFVector3 cdez = new SFVector3();
    private final SFVector3 cdfa = new SFVector3();
    private final SFVector3 cdfb = new SFVector3();
    private boolean cdfc = false;
    private boolean cdfd = false;
    private boolean cdfe = false;
    private boolean cdff = false;
    private float cdfg = 0.0f;
    private float cdfh = 0.0f;
    private boolean cdfi = false;
    private float cdfj = 0.0f;
    private float cdfk = 0.0f;
    private float jgy = 0.0f;
    private float cdfl = 0.0f;
    private boolean cdfm = false;
    private boolean cdfn = false;
    private int hal = 0;
    private double cdfo = 0.0;

    public qbn(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvl();
        if (!this.ikg.cte().cye()) {
            return false;
        }
        if (this.ikg.ifq == null) {
            return false;
        }
        this.dfw();
        SFVector3 sFVector3 = this.ikg.cte().cbw();
        if (sFVector3 == null) {
            return false;
        }
        double d = this.ikg.ctu().TotalTime;
        int n = nsl.ajp(d);
        if (n == this.hal) {
            return true;
        }
        double d2 = this.cdfo > 0.0 && d > this.cdfo ? d - this.cdfo : 0.0;
        this.hal = n;
        this.cdfo = d;
        float f = this.ikg.cte().cyk();
        this.aad(sFVector3, d2);
        this.aaa(sFVector3, f, d2);
        SFVector3 sFVector32 = this.ali(sFVector3);
        if (!this.cdfc) {
            SFVector3 sFVector33 = this.ikg.getPosition();
            this.cdey.copyFrom(sFVector33 != null ? sFVector33 : sFVector32);
            this.cdfc = true;
        }
        this.aae(sFVector32, d2);
        float f2 = this.aas(sFVector3, f);
        float f3 = this.aac(f2 + qbt.egg(this.ikg.getResourceType()), d2);
        this.ikg.ifq.aaa(this.cdey, f3, n);
        if (this.ikg.ctq() != null) {
            this.ikg.ctq().afg(f3);
            this.ikg.ctq().acd(this.cdey.createCopy());
        }
        if (!this.cdfn) {
            this.cdfn = true;
            this.ikg.arj(590185);
        }
        this.ikg.ifq.umz();
        return true;
    }

    private void aad(SFVector3 sFVector3, double d) {
        if (!this.cdfd) {
            this.cdez.copyFrom(sFVector3);
            this.cdfd = true;
            return;
        }
        this.cdfb.x = sFVector3.x - this.cdez.x;
        this.cdfb.y = 0.0f;
        this.cdfb.z = sFVector3.z - this.cdez.z;
        this.cdez.copyFrom(sFVector3);
        float f = this.cdfb.length();
        double d2 = d > 0.0 ? d : nsl.svb();
        float f2 = (float)((double)f / d2);
        if (this.cdff) {
            if (f2 < 0.15f) {
                this.cdff = false;
            }
        } else if (f2 > 0.4f) {
            this.cdff = true;
        }
        if (f2 > 0.05f && f > 0.0f) {
            float f3 = this.cdfb.x / f;
            float f4 = this.cdfb.z / f;
            if (!this.cdfi) {
                this.cdfg = f3;
                this.cdfh = f4;
                this.cdfi = true;
            } else {
                this.cdfg += (f3 - this.cdfg) * 0.15f;
                this.cdfh += (f4 - this.cdfh) * 0.15f;
            }
        }
    }

    private void aaa(SFVector3 sFVector3, float f, double d) {
        if (!this.cdfe) {
            this.cdfj = f;
            this.cdfk = f;
            this.cdfa.copyFrom(sFVector3);
            this.cdfe = true;
            return;
        }
        this.cdfb.x = sFVector3.x - this.cdfa.x;
        this.cdfb.y = 0.0f;
        this.cdfb.z = sFVector3.z - this.cdfa.z;
        if (this.cdfb.length() >= 0.75f && this.cdfi) {
            this.cdfb.x = this.cdfg;
            this.cdfb.y = 0.0f;
            this.cdfb.z = this.cdfh;
            float f2 = SFAIConstants.aci(this.cdfb);
            if (Math.abs(qbn.ajv(f2 - this.cdfk)) > 1.0471975511965976) {
                this.cdfk = f2;
            }
            this.cdfa.copyFrom(sFVector3);
        }
        double d2 = d > 0.0 ? 1.5707963267948966 * d : 0.0;
        double d3 = qbn.ajv(this.cdfk - this.cdfj);
        if (d3 > d2) {
            d3 = d2;
        }
        if (d3 < -d2) {
            d3 = -d2;
        }
        this.cdfj = (float)qbn.ajv((double)this.cdfj + d3);
    }

    private SFVector3 ali(SFVector3 sFVector3) {
        float f = this.cdfj + 0.35f;
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.x += (float)Math.sin(f) * 5.0f;
        sFVector32.z += (float)Math.cos(f) * 5.0f;
        sFVector32.y += qbt.egf(this.ikg.getResourceType());
        return sFVector32;
    }

    private float aas(SFVector3 sFVector3, float f) {
        if (this.cdff && this.cdfi) {
            this.cdfb.x = this.cdfg;
            this.cdfb.y = 0.0f;
            this.cdfb.z = this.cdfh;
            this.jgy = SFAIConstants.aci(this.cdfb);
            return this.jgy;
        }
        this.cdfb.x = sFVector3.x - this.cdey.x;
        this.cdfb.y = 0.0f;
        this.cdfb.z = sFVector3.z - this.cdey.z;
        if (this.cdfb.length() > 0.05f) {
            this.jgy = SFAIConstants.aci(this.cdfb);
        } else if (!this.cdfm) {
            this.jgy = f;
        }
        return this.jgy;
    }

    private float aac(float f, double d) {
        if (!this.cdfm) {
            this.cdfl = (float)qbn.ajv(f);
            this.cdfm = true;
            return this.cdfl;
        }
        double d2 = d > 0.0 ? Math.PI * d : 0.0;
        double d3 = qbn.ajv(f - this.cdfl);
        if (d3 > d2) {
            d3 = d2;
        }
        if (d3 < -d2) {
            d3 = -d2;
        }
        this.cdfl = (float)qbn.ajv((double)this.cdfl + d3);
        return this.cdfl;
    }

    private static double ajv(double d) {
        double d2 = d % (Math.PI * 2);
        if (d2 > Math.PI) {
            return d2 - Math.PI * 2;
        }
        if (d2 < -Math.PI) {
            return d2 + Math.PI * 2;
        }
        return d2;
    }

    private void aae(SFVector3 sFVector3, double d) {
        float f = SFVector3.distance(this.cdey, sFVector3);
        if (f <= 1.0E-4f) {
            return;
        }
        if (f > 40.0f) {
            this.cdey.copyFrom(sFVector3);
            return;
        }
        boolean bl = f > 10.5f;
        float f2 = bl ? 14.0f : 6.0f;
        float f3 = (float)((double)f2 * d);
        if (f3 <= 0.0f) {
            return;
        }
        if (f <= f3) {
            this.cdey.copyFrom(sFVector3);
            return;
        }
        float f4 = f3 / f;
        this.cdey.x += (sFVector3.x - this.cdey.x) * f4;
        this.cdey.y += (sFVector3.y - this.cdey.y) * f4;
        this.cdey.z += (sFVector3.z - this.cdey.z) * f4;
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.una();
        this.dfv();
    }

    @Override
    public String ddw() {
        return "PET_HOVER";
    }
}

