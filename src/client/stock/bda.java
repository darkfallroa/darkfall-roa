// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetPriority;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bda {
    public static final float imd = 0.95f;
    public static final float ime = 0.6f;
    public static final float imf = 0.15f;
    protected SFAIMonster ikg;
    private final boolean img;
    protected SFAIMonsterTarget imh;
    private boolean imi;
    protected SFAIMonsterTarget imj;
    protected SFAIMonsterTarget imk;
    protected SFAIMonsterTarget iml;

    public void cww() {
    }

    public boolean agf(boolean bl) {
        return true;
    }

    public boolean cxi() {
        return true;
    }

    public boolean agg(boolean bl) {
        return true;
    }

    public boolean agh(boolean bl) {
        return true;
    }

    public boolean agi(boolean bl) {
        return true;
    }

    public boolean cxj() {
        return true;
    }

    public boolean cxk() {
        return true;
    }

    public boolean cxl() {
        return true;
    }

    public boolean cxm() {
        return true;
    }

    public boolean aaf(SFAIMonsterTarget sFAIMonsterTarget) {
        return sFAIMonsterTarget != null;
    }

    public float aak(SFAIMonsterTarget sFAIMonsterTarget) {
        return 0.6f;
    }

    public float aal(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget.dpc() || this.ikg.cvc()) {
            return 0.95f;
        }
        return 0.15f;
    }

    public boolean cxn() {
        return this.imh != null;
    }

    public boolean cxo() {
        return false;
    }

    public boolean cxp() {
        return false;
    }

    public boolean agj(boolean bl) {
        return false;
    }

    public void aaw(SFGameTime sFGameTime) {
        this.imh = null;
        this.imj = null;
        this.imk = null;
        this.iml = null;
        float f = Float.MAX_VALUE;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.doz() || !this.aag(sFAIMonsterTarget)) continue;
            float f4 = this.aan(sFAIMonsterTarget);
            float f5 = sFAIMonsterTarget.cto() / f4;
            if (this.ikg.cvc() && this.ikg.getPosition().y - sFAIMonsterTarget.getPosition().y > 40.0f) continue;
            if (this.aar(sFAIMonsterTarget)) {
                float f6 = SFVector3.distance(sFAIMonsterTarget.getPosition(), this.ikg.getPosition());
                f6 -= sFAIMonsterTarget.dof();
                if ((f6 /= f4) <= f3 && (!sFAIMonsterTarget.dpf() || Math.random() < 0.2)) {
                    this.imk = sFAIMonsterTarget;
                    f3 = f6;
                }
                if (!(f5 <= f) || sFAIMonsterTarget.dpf()) continue;
                this.imj = sFAIMonsterTarget;
                f = f5;
                continue;
            }
            if (!(f5 <= f2)) continue;
            this.iml = sFAIMonsterTarget;
            f2 = f5;
        }
    }

    public void cxt() {
        this.imh = null;
    }

    public void aam(SFAIMonsterTarget sFAIMonsterTarget) {
        this.imh = sFAIMonsterTarget;
    }

    public void vig() {
    }

    public void cxq() {
        this.imh = this.imk;
    }

    private float aan(SFAIMonsterTarget sFAIMonsterTarget) {
        float f = 0.0f;
        if (sFAIMonsterTarget != null) {
            f = (float)sFAIMonsterTarget.doq() / (float)SFAIMonsterTarget$SFAITargetPriority.getMaxPriorityValue();
            if (!this.ikg.abx(sFAIMonsterTarget.getPosition())) {
                f /= 4.0f;
            }
        }
        return 1.0f + 7.0f * f;
    }

    public bda(SFAIMonster sFAIMonster) {
        this.ikg = sFAIMonster;
        this.img = true;
        this.imh = null;
        this.imi = false;
        this.imj = null;
        this.iml = null;
        this.imk = null;
    }

    public boolean cqx() {
        return this.img;
    }

    public SFAIMonsterTarget cxu() {
        return this.imh;
    }

    public float cxv() {
        return this.aao(this.imh);
    }

    public boolean cxw() {
        if (this.imh == null) {
            return false;
        }
        return this.imh.dpf();
    }

    public SFVector3 cbw() {
        if (this.imh == null) {
            return null;
        }
        return this.imh.getPosition();
    }

    public SFVector2 cxx() {
        if (this.imh == null) {
            return null;
        }
        return this.imh.ctm();
    }

    public boolean cxy() {
        if (this.imh == null) {
            return false;
        }
        return this.imh.dpg();
    }

    public float cxz() {
        if (this.imh == null) {
            return 1.0f;
        }
        return this.imh.doi();
    }

    public float cya() {
        if (this.imh == null) {
            return 0.0f;
        }
        return bda.aaa(this.ikg.getPosition(), this.ikg.cta(), this.imh.getPosition());
    }

    public SFVector3 cyb() {
        if (this.imh == null) {
            return null;
        }
        return this.imh.getVelocity();
    }

    public float aao(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget == null) {
            return Float.MAX_VALUE;
        }
        return SFVector3.distance(this.ikg.getPosition(), sFAIMonsterTarget.getPosition());
    }

    public float cyc() {
        if (this.imh == null) {
            return 0.0f;
        }
        return bda.aaa(this.imh.getPosition(), this.imh.cta(), this.ikg.getPosition());
    }

    public float aap(SFAIMonsterTarget sFAIMonsterTarget) {
        return bda.aaa(sFAIMonsterTarget.getPosition(), sFAIMonsterTarget.cta(), this.ikg.getPosition());
    }

    public float aaq(SFAIMonsterTarget sFAIMonsterTarget) {
        return bda.aaa(this.ikg.getPosition(), this.ikg.cta(), sFAIMonsterTarget.getPosition());
    }

    public static float aaa(SFVector3 sFVector3, float f, SFVector3 sFVector32) {
        float f2;
        float f3 = (float)(-Math.atan2(sFVector32.x - sFVector3.x, -(sFVector32.z - sFVector3.z)));
        float f4 = Math.signum(f) != Math.signum(f3) ? ((double)(f2 = Math.abs(f) + Math.abs(f3)) > Math.PI ? (float)(Math.PI * 2 - (double)f2) : f2) : Math.abs(f - f3);
        return f4;
    }

    public boolean aar(SFAIMonsterTarget sFAIMonsterTarget) {
        if (SFAIConstants.izz) {
            return true;
        }
        boolean bl = this.ikg.cth().dmm().contains(sFAIMonsterTarget.getResourceType());
        return this.imi ? !bl : bl;
    }

    public void cyd() {
        this.imi = !this.imi;
    }

    public boolean cye() {
        if (this.imh == null) {
            return false;
        }
        if (this.imh.doz()) {
            return false;
        }
        return this.ikg.aab(this.imh);
    }

    public boolean aee(float f) {
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!sFAIMonsterTarget.dpi() || !(SFVector3.distance(sFAIMonsterTarget.getPosition(), this.ikg.getPosition()) < f)) continue;
            return true;
        }
        return false;
    }

    public SFAIMonsterTarget cyf() {
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.ctq();
        for (SFAIMonsterTarget sFAIMonsterTarget2 : this.ikg.csy()) {
            if (sFAIMonsterTarget2.doz() || this.aar(sFAIMonsterTarget2) || !this.aaa(sFAIMonsterTarget2, sFAIMonsterTarget)) continue;
            sFAIMonsterTarget = sFAIMonsterTarget2;
        }
        if (sFAIMonsterTarget.equals(this.ikg.ctq())) {
            return null;
        }
        return sFAIMonsterTarget;
    }

    public void cyg() {
        this.imh = this.iml;
    }

    public boolean cyh() {
        if (this.iml == null) {
            return false;
        }
        return this.iml.dpf();
    }

    public float cyi() {
        if (this.iml == null) {
            return 1.0f;
        }
        return this.iml.doi();
    }

    private boolean aaa(SFAIMonsterTarget sFAIMonsterTarget, SFAIMonsterTarget sFAIMonsterTarget2) {
        long l;
        if (sFAIMonsterTarget2 == null) {
            return true;
        }
        if (sFAIMonsterTarget == null) {
            return false;
        }
        if (sFAIMonsterTarget.ctn() > sFAIMonsterTarget2.ctn()) {
            return true;
        }
        if (sFAIMonsterTarget.ctn() < sFAIMonsterTarget2.ctn()) {
            return false;
        }
        long l2 = sFAIMonsterTarget.cwn().getGUID();
        return l2 > (l = sFAIMonsterTarget2.cwn().getGUID());
    }

    public SFAIMonsterTarget aef(float f) {
        float f2 = f * f;
        SFVector3 sFVector3 = this.ikg.getPosition();
        float f3 = this.ikg.cta();
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.doz() || !(sFVector3.distanceLengthSquared(sFAIMonsterTarget.getPosition()) < f2) || !(Math.abs(bda.aaa(sFVector3, f3, sFAIMonsterTarget.getPosition())) < 1.0f)) continue;
            return sFAIMonsterTarget;
        }
        return null;
    }

    public boolean aaa(SFVector3 sFVector3, float f, boolean bl) {
        if (sFVector3 == null) {
            return false;
        }
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.doz() || sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget == this.imh && bl || !(sFVector3.distanceLengthSquared(sFAIMonsterTarget.getPosition()) < f2)) continue;
            return true;
        }
        return false;
    }

    public int aai(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return 0;
        }
        int n = 0;
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.doz() || !sFAIMonsterTarget.dph() || !(sFVector3.distanceLengthSquared(sFAIMonsterTarget.getPosition()) < f2)) continue;
            ++n;
        }
        return n;
    }

    public int aaj(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return 0;
        }
        int n = 0;
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.doz() || !(sFVector3.distanceLengthSquared(sFAIMonsterTarget.getPosition()) < f2)) continue;
            ++n;
        }
        return n;
    }

    public int aak(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return 0;
        }
        int n = 0;
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.doz() || !sFAIMonsterTarget.dpe() || !(sFVector3.distanceLengthSquared(sFAIMonsterTarget.getPosition()) < f2)) continue;
            ++n;
        }
        return n;
    }

    public SFAIMonsterTarget aal(SFVector3 sFVector3, float f) {
        SFAIMonsterTarget sFAIMonsterTarget = null;
        if (sFVector3 == null) {
            return sFAIMonsterTarget;
        }
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget2 : this.ikg.csy()) {
            float f3;
            if (!this.aar(sFAIMonsterTarget2) || sFAIMonsterTarget2.doz() || !((f3 = sFVector3.distanceLengthSquared(sFAIMonsterTarget2.getPosition())) < f2)) continue;
            f2 = f3;
            sFAIMonsterTarget = sFAIMonsterTarget2;
        }
        return sFAIMonsterTarget;
    }

    public boolean cyj() {
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.doz()) continue;
            return true;
        }
        return false;
    }

    public boolean aab(SFVector3 sFVector3, float f, boolean bl) {
        if (sFVector3 == null) {
            return false;
        }
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.doz() || sFAIMonsterTarget == this.imh && bl || !(sFVector3.distanceLength(sFAIMonsterTarget.getPosition()) < f)) continue;
            return true;
        }
        return false;
    }

    public boolean aad(float f, float f2) {
        return this.aab(f, (float)Math.sqrt(f2), this.imh.dof() * 3.0f);
    }

    public boolean aae(float f, float f2) {
        return this.aab(f, f2, this.ikg.ctq().dof() * 4.0f);
    }

    public boolean aab(float f, float f2, float f3) {
        float f4 = f3 / f2;
        double d = Math.atan(f4);
        return (double)f <= d;
    }

    public boolean aag(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget == null) {
            return false;
        }
        return !sFAIMonsterTarget.dow() || this.ikg.cry();
    }

    public float cyk() {
        if (this.imh == null) {
            return 0.0f;
        }
        return this.imh.cta();
    }

    public float cyl() {
        if (this.imh == null) {
            return 0.0f;
        }
        return this.imh.dof();
    }

    public Collection aaa(SFVector3 sFVector3, float f, boolean bl, SFAIMonsterTarget sFAIMonsterTarget) {
        Set set2 = ner.rzl();
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget2 : this.ikg.csy()) {
            if (sFAIMonsterTarget2.doz() || !this.aar(sFAIMonsterTarget2) || bl && !this.aag(sFAIMonsterTarget2) || sFAIMonsterTarget2 == sFAIMonsterTarget || sFAIMonsterTarget2.equals(this.ikg.ctq()) || !(SFVector3.distanceSquared(sFAIMonsterTarget2.getPosition(), sFVector3) <= f2)) continue;
            set2.add(sFAIMonsterTarget2);
        }
        return set2;
    }

    public Collection aam(SFVector3 sFVector3, float f) {
        Set set2 = ner.rzl();
        float f2 = f * f;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.doz() && !sFAIMonsterTarget.dpb() || sFAIMonsterTarget.equals(this.ikg.ctq()) || !(SFVector3.distanceSquared(sFAIMonsterTarget.getPosition(), sFVector3) <= f2)) continue;
            set2.add(sFAIMonsterTarget);
        }
        return set2;
    }

    public boolean agk(boolean bl) {
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.doz() || bl && !this.aag(sFAIMonsterTarget)) continue;
            return true;
        }
        return false;
    }

    public boolean agl(boolean bl) {
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ikg.csy()) {
            if (!this.aar(sFAIMonsterTarget) || sFAIMonsterTarget.dpf() || sFAIMonsterTarget.equals(this.ikg.ctq()) || sFAIMonsterTarget.doz() || bl && !this.aag(sFAIMonsterTarget)) continue;
            return true;
        }
        return false;
    }
}

