// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class djz
extends djy {
    private float wze = 0.0f;
    private float wzi = 0.0f;
    private float xga = 0.0f;
    private float wzq = 0.0f;
    private float xhe = 0.0f;
    private float xgb = 0.0f;
    private float xgc = 0.0f;
    private float wzf = 0.0f;
    private float xhf = 0.0f;
    private int xhg = 0;

    public float irc() {
        return this.wze;
    }

    public void ali(float f) {
        this.wze = f;
    }

    public float irg() {
        return this.wzi;
    }

    public void alm(float f) {
        this.wzi = f;
    }

    public float ivt() {
        return this.xga;
    }

    public void amd(float f) {
        this.xga = f;
    }

    public float irq() {
        return this.wzq;
    }

    public void aln(float f) {
        this.wzq = f;
    }

    public float ivu() {
        return this.xhe;
    }

    public void amm(float f) {
        this.xhe = f;
    }

    public float ivv() {
        return this.xgb;
    }

    public void ame(float f) {
        this.xgb = f;
    }

    public float iva() {
        return this.xgc;
    }

    public void amf(float f) {
        this.xgc = f;
    }

    public float ird() {
        return this.wzf;
    }

    public void alj(float f) {
        this.wzf = f;
    }

    public float ivw() {
        return this.xhf;
    }

    public void amn(float f) {
        this.xhf = f;
    }

    public int ivx() {
        return this.xhg;
    }

    public void caq(int n) {
        this.xhg = n;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 2: {
                return this.wze;
            }
            case 3: {
                return this.wzi;
            }
            case 4: {
                return this.xga;
            }
            case 5: {
                return this.wzq;
            }
            case 7: {
                return this.xhe;
            }
            case 8: {
                return this.xgb;
            }
            case 9: {
                return this.xgc;
            }
            case 10: {
                return this.wzf;
            }
            case 11: {
                return this.xhf;
            }
        }
        return super.bwk(n);
    }

    @Override
    protected void aac(dnq dnq2) {
        dnq2.SourcePosition = this.rcs.isy().gdz() != null ? this.rcs.isy().gdz().gav() : dnq2.TargetPosition;
        dnq2.hjk = this.rcs.isy().getGUID();
        dnq2.xsv = this.rcs.isy().getObjectType();
        dnq2.hjm = this.SkillType;
        dnq2.xsw = dhk.aad((dhf)this, 1285);
        dnq2.Magnitude = SFSkillFunctionConstants.bxy(this.SkillType) ? dhk.aad((dhf)this, 1294) : dhk.aad((dhf)this, 1283);
        dnq2.Duration = this.bwi(this.xhg);
        float f = this.ivm();
        if (f > 0.0f) {
            dnq2.Magnitude *= f;
        }
        if (this.rcs.aae(this.SkillType, SFSkillExtension$ExtensionType.EXTRA_DAMAGE)) {
            dnq2.Magnitude *= SFSkillExtension.aai(this.SkillType, SFSkillExtension$ExtensionType.EXTRA_DAMAGE);
        }
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        djz djz2 = (djz)dhf2;
        djz2.ali(this.wze);
        djz2.alm(this.wzi);
        djz2.amd(this.xga);
        djz2.aln(this.wzq);
        djz2.amm(this.xhe);
        djz2.ame(this.xgb);
        djz2.amf(this.xgc);
        djz2.alj(this.wzf);
        djz2.amn(this.xhf);
        djz2.caq(this.xhg);
    }

    @Override
    protected final boolean iup() {
        assert (kps.adz(this.SkillType, SFSkillConstants.wdl));
        if (!dhk.aef(0, 1288)) {
            nhv.aav(5, "SFContainerSpell", "performSkillCheck() SkillFunction '" + SFSkillFunctionConstants.anp(1288) + "' was not defined.");
            return false;
        }
        float f = dhk.aad((dhf)this, 1288);
        float f2 = this.ioi().isy().gvx().adf(5888);
        boolean bl = true;
        if (f2 < 0.0f) {
            bl = this.akx(1.0f + f2);
        }
        return bl;
    }
}

