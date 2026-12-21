// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class djv
extends djy {
    private int xgd = 0;
    private float wze = 0.0f;
    private float xge = 0.0f;
    private float xgf = 0.0f;
    private float xgc = 0.0f;
    private float xgg = 0.0f;
    private float xgh = 0.0f;
    private float wzt = 0.0f;
    private float wzg = 0.0f;
    private float wzh = 0.0f;
    private float xgi = 0.0f;

    public int iux() {
        return this.xgd;
    }

    public void cam(int n) {
        this.xgd = n;
    }

    public float irc() {
        return this.wze;
    }

    public void ali(float f) {
        this.wze = f;
    }

    public float iuy() {
        return this.xge;
    }

    public void amg(float f) {
        this.xge = f;
    }

    public float iuz() {
        return this.xgf;
    }

    public void amh(float f) {
        this.xgf = f;
    }

    public float iva() {
        return this.xgc;
    }

    public void amf(float f) {
        this.xgc = f;
    }

    public float ivb() {
        return this.xgg;
    }

    public void ami(float f) {
        this.xgg = f;
    }

    public float ivc() {
        return this.xgh;
    }

    public void amj(float f) {
        this.xgh = f;
    }

    public float irt() {
        return this.wzt;
    }

    public void alq(float f) {
        this.wzt = f;
    }

    public float ire() {
        return this.wzg;
    }

    public void alk(float f) {
        this.wzg = f;
    }

    public float irf() {
        return this.wzh;
    }

    public void all(float f) {
        this.wzh = f;
    }

    public float ivd() {
        return this.xgi;
    }

    public void amk(float f) {
        this.xgi = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 1: {
                return this.rcs.isy().gvx().adf(this.xgd);
            }
            case 2: {
                return this.wze;
            }
            case 14: {
                return this.xge;
            }
            case 22: {
                return this.xgf;
            }
            case 9: {
                return this.xgc;
            }
            case 15: {
                return this.xgg;
            }
            case 16: {
                return this.xgh;
            }
            case 19: {
                return this.wzt;
            }
            case 23: {
                return this.wzg;
            }
            case 13: {
                return this.wzh;
            }
            case 17: {
                return this.xgi;
            }
        }
        return super.bwk(n);
    }

    @Override
    protected void aac(dnq dnq2) {
        float f;
        dnq2.SourcePosition = this.rcs.isy().gdz() != null ? this.rcs.isy().gdz().gav() : dnq2.TargetPosition;
        dnq2.hjk = this.rcs.isy().getGUID();
        dnq2.xsv = this.rcs.isy().getObjectType();
        dnq2.hjm = this.SkillType;
        dnq2.xsw = dhk.aad((dhf)this, 515);
        if (kps.adz(this.SkillType, SFSkillConstants.wap)) {
            dnq2.Magnitude = dhk.aad((dhf)this, 514);
            int n = this.rcs.isy().gvx().adj(10400);
            if (n == 4 && SFResourceConstants.bul(dnq2.TargetResourceType)) {
                dnq2.Magnitude = this.rcs.isy().hah().goy().goe() ? (dnq2.Magnitude *= 1.2f) : (dnq2.Magnitude *= 1.3f);
            }
            if (this.rcs.isy().hah().goy().goe()) {
                dnq2.Magnitude = kps.adz(this.SkillType, SFSkillConstants.wam) ? (dnq2.Magnitude *= 2.0f) : (dnq2.Magnitude *= 1.5f);
                if (dnq2.Magnitude > 70.0f) {
                    dnq2.Magnitude = 70.0f;
                }
            }
        } else if (kps.adz(this.SkillType, SFSkillConstants.war)) {
            dnq2.Magnitude = dhk.aad((dhf)this, 524);
        } else {
            nhv.aav(5, "SFContainerMeleeSkill", "configureSubSkillParams() Unhandled melee skill '" + this.ioq() + "'");
            dnq2.Magnitude = 0.0f;
        }
        dnq2.Duration = 0.0f;
        if (this.ive()) {
            float f2 = dhk.aad((dhf)this, 513);
            dnq2.Magnitude += f2;
        }
        if ((f = this.ivm()) > 0.0f) {
            dnq2.Magnitude *= f;
        }
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        djv djv2 = (djv)dhf2;
        djv2.cam(this.xgd);
        djv2.ali(this.wze);
        djv2.amg(this.xge);
        djv2.amh(this.xgf);
        djv2.amf(this.xgc);
        djv2.ami(this.xgg);
        djv2.amj(this.xgh);
        djv2.alq(this.wzt);
        djv2.alk(this.wzg);
        djv2.all(this.wzh);
        djv2.amk(this.xgi);
    }

    protected final boolean ive() {
        return false;
    }
}

