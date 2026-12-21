// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bdn {
    private double ipl = Math.PI * 2;
    private boolean ipm;
    private int ipn;
    private int ipo;
    private int ipp;
    private final SFVector3 ipq = new SFVector3();
    private final SFVector3 ipr = new SFVector3();
    private int ips;
    SFAIMonster ikg;
    private int ipt;
    private boolean ipu;

    public bdn(SFAIMonster sFAIMonster) {
        this.ikg = sFAIMonster;
        this.ipp = -1;
        this.ipo = -1;
        this.ipm = false;
        this.ipu = false;
        if (this.ikg.cum()) {
            this.ipl *= 0.4;
        }
        if (this.ikg.cvc()) {
            this.ipl *= 0.15;
        }
        if (this.ikg.cuq()) {
            this.ipl *= 0.6;
        }
    }

    public boolean dcl() {
        return this.ipu;
    }

    public int dcm() {
        return this.ipt;
    }

    public double dcn() {
        return this.ipl;
    }

    public boolean dco() {
        if (this.ipp < 0) {
            return false;
        }
        return this.ikg.getPosition().equalsEpsilon(this.ikg.ctj(), 1.0E-4f);
    }

    public boolean dca() {
        return this.ipp >= 0;
    }

    public boolean dcp() {
        return this.ipm;
    }

    public boolean dcq() {
        if (!this.ikg.ctr().art(SFSkillConstants.vym)) {
            return false;
        }
        bcv.aab(this.ikg.ctb(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
        return true;
    }

    public void dcr() {
        if (!this.ikg.ctr().art(SFSkillConstants.vyp)) {
            return;
        }
        bcv.aac(this.ikg.ctb(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
    }

    public void dcs() {
        if (!this.ikg.ctr().art(SFSkillConstants.vyp)) {
            return;
        }
        bcv.aad(this.ikg.ctb(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
    }

    public boolean aej(float f) {
        if (!this.ddn()) {
            return true;
        }
        return this.aek(f);
    }

    public boolean aac(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return false;
        }
        this.ipr.x = sFVector2.x;
        this.ipr.y = 0.0f;
        this.ipr.z = sFVector2.y;
        return this.acc(this.ipr);
    }

    public boolean acc(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        if (!this.ddn()) {
            return true;
        }
        SFVector3.subtract(sFVector3, this.ikg.getPosition(), this.ipq);
        float f = SFAIConstants.aci(this.ipq);
        return this.aek(f);
    }

    public boolean dct() {
        return this.acc(this.ikg.cte().cbw());
    }

    public void agq(boolean bl) {
        if (this.ikg.ctq().dov() < 0.5f) {
            bl = false;
        }
        this.aab(SFSkillConstants.vyx, 0, bl);
    }

    public void dcu() {
        this.aab(SFSkillConstants.vyx, 2, false);
    }

    public void dcv() {
        this.aab(SFSkillConstants.vyx, 3, false);
    }

    public void dcb() {
        if (!this.ddm()) {
            return;
        }
        ++this.ipt;
        if (this.ipp < 0) {
            return;
        }
        dhf dhf2 = this.ikg.ctr().ahd(this.ipp);
        if (dhf2 == null) {
            return;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            return;
        }
        if (((SFActiveSkill)dhf2).ilr() == SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (!this.ikg.ctg().ast(dhf2.aod())) {
            return;
        }
        bcv.aaa(this.ikg.ctb(), this.ipp, this.ikg.getMessageDelegator(), this.ikg.getGUID());
        this.ipp = -1;
        this.ipo = -1;
        this.ipm = false;
    }

    public boolean dcw() {
        if (this.ikg.cte().cxm()) {
            this.ddi();
            return true;
        }
        return false;
    }

    public boolean dcx() {
        if (this.ikg.cte().cxm()) {
            this.ddi();
            return true;
        }
        if (this.ikg.cte().cxl()) {
            this.ddj();
            return true;
        }
        return false;
    }

    public boolean dcy() {
        if (this.ikg.cte().cxl()) {
            this.ddj();
            return true;
        }
        return false;
    }

    public boolean dcz() {
        if (this.ikg.cte().cxl()) {
            this.ddj();
            return true;
        }
        if (this.ikg.cte().cxm()) {
            this.ddi();
            return true;
        }
        return false;
    }

    public boolean dda() {
        if (this.ikg.cte().cxj()) {
            this.ddk();
            return true;
        }
        return false;
    }

    public boolean ddb() {
        if (this.ikg.cte().cxj()) {
            this.ddk();
            return true;
        }
        if (this.ikg.cte().cxk()) {
            this.ddl();
            return true;
        }
        return false;
    }

    public boolean ddc() {
        if (this.ikg.cte().cxk()) {
            this.ddl();
            return true;
        }
        return false;
    }

    public boolean ddd() {
        if (this.ikg.cte().cxk()) {
            this.ddl();
            return true;
        }
        if (this.ikg.cte().cxj()) {
            this.ddk();
            return true;
        }
        return false;
    }

    public boolean dde() {
        if (this.ikg.cte().cxj()) {
            this.dcu();
            return true;
        }
        return false;
    }

    public boolean ddf() {
        if (this.ikg.cte().cxj()) {
            this.dcu();
            return true;
        }
        if (this.ikg.cte().cxk()) {
            this.dcv();
            return true;
        }
        return false;
    }

    public boolean ddg() {
        if (this.ikg.cte().cxk()) {
            this.dcv();
            return true;
        }
        return false;
    }

    public boolean ddh() {
        if (this.ikg.cte().cxk()) {
            this.dcv();
            return true;
        }
        if (this.ikg.cte().cxj()) {
            this.dcu();
            return true;
        }
        return false;
    }

    public void ddi() {
        this.aab(SFSkillConstants.vzc, 1, false);
    }

    public void ddj() {
        this.aab(SFSkillConstants.vzc, 0, false);
    }

    public void ddk() {
        this.aab(SFSkillConstants.vzc, 2, false);
    }

    public void ddl() {
        this.aab(SFSkillConstants.vzc, 3, false);
    }

    private boolean ddm() {
        if (this.ikg.ctu().TickCount == this.ipn) {
            return false;
        }
        this.ipn = this.ikg.ctu().TickCount;
        return true;
    }

    private boolean ddn() {
        if (this.ikg.ctu().TickCount == this.ips) {
            return false;
        }
        this.ips = this.ikg.ctu().TickCount;
        return true;
    }

    private void aab(int n, int n2, boolean bl) {
        if (!this.ddm()) {
            return;
        }
        this.ipt = 0;
        if (n == this.ipp && n2 == this.ipo && bl == this.ipm) {
            return;
        }
        dhf dhf2 = this.ikg.ctr().ahd(n);
        if (dhf2 == null) {
            return;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            return;
        }
        if (this.ipp < 0 || this.ipp != n) {
            if (!this.ikg.ctg().ass(dhf2.aod())) {
                return;
            }
            bcv.aaa(this.ikg.ctb(), n, n2, bl, this.ikg.getMessageDelegator(), this.ikg.getGUID());
        } else {
            if (!this.ikg.ctg().asu(dhf2.aod())) {
                return;
            }
            bcv.aab(this.ikg.ctb(), n, n2, bl, this.ikg.getMessageDelegator(), this.ikg.getGUID());
        }
        this.ipp = n;
        this.ipo = n2;
        this.ipm = bl;
    }

    private boolean aek(float f) {
        if (this.ipo == 0 && (this.ipp == SFSkillConstants.vyx || this.ipp == SFSkillConstants.vzc)) {
            f = this.ikg.ctv().aaa(this.ikg.ctu().TotalTime, this.ikg.getPosition(), f, this.ikg.ctq().getVelocity());
        }
        return this.ael(f);
    }

    public void acd(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        bcv.aaa(sFVector3, this.ikg.ctc(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
    }

    private boolean ael(float f) {
        double d;
        SFAIMonsterTarget sFAIMonsterTarget;
        this.ipu = false;
        double d2 = this.ikg.ctu().FrameTime * this.ipl;
        if (SFAIConstants.cdzd && (sFAIMonsterTarget = this.ikg.cte().cxu()) != null) {
            float f2;
            float f3;
            double d3;
            SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
            SFVector3 sFVector32 = sFAIMonsterTarget.getVelocity();
            if (sFVector3 != null && sFVector32 != null && (d3 = Math.sqrt((f3 = sFVector3.x - this.ikg.getPosition().x) * f3 + (f2 = sFVector3.z - this.ikg.getPosition().z) * f2)) >= (double)SFAIConstants.cdzg) {
                double d4;
                double d5 = Math.abs((double)(f3 * sFVector32.z - f2 * sFVector32.x) / d3);
                double d6 = d5 / d3;
                double d7 = d6 * this.ikg.ctu().FrameTime * (double)SFAIConstants.cdze;
                if (d7 > d2) {
                    d2 = d7;
                }
                if (d2 > (d4 = this.ikg.ctu().FrameTime * (double)SFAIConstants.cdzf)) {
                    d2 = d4;
                }
            }
        }
        double d8 = this.ikg.cta();
        for (d = (double)f - d8; d > Math.PI; d -= Math.PI * 2) {
        }
        while (d < -Math.PI) {
            d += Math.PI * 2;
        }
        if (Math.abs(d) < 0.001) {
            return true;
        }
        if (Math.abs(d) >= 0.7853981633974483) {
            this.ipu = true;
        }
        if (d > d2) {
            d = d2;
        }
        if (d < -d2) {
            d = -d2;
        }
        d8 += d;
        while (d8 > Math.PI) {
            d8 -= Math.PI * 2;
        }
        while (d8 < -Math.PI) {
            d8 += Math.PI * 2;
        }
        bcv.aaa((float)d8, this.ikg.ctc(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
        this.ikg.ctq().afg((float)d8);
        return true;
    }

    public void cww() {
        this.ikg = null;
    }
}

