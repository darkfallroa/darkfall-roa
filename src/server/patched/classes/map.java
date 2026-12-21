// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.services.ObstacleSteering;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class map {
    private double lEW = Math.PI * 2;
    private boolean lEX;
    private int lEY;
    private int lEZ;
    private int lFa;
    private final SFVector3 fnA = new SFVector3();
    private final SFVector3 lEf = new SFVector3();
    private int lFb;
    lzi WU;
    private int lFc;
    private boolean lFd;

    public map(lzi lzi2) {
        this.WU = lzi2;
        this.lFa = -1;
        this.lEZ = -1;
        this.lEX = false;
        this.lFd = false;
        if (this.WU.ctL()) {
            this.lEW *= 0.4;
        }
        if (this.WU.cua()) {
            this.lEW *= 0.15;
        }
        if (this.WU.ctP()) {
            this.lEW *= 0.6;
        }
    }

    public boolean cuS() {
        return this.lFd;
    }

    public int cuT() {
        return this.lFc;
    }

    public double cuU() {
        return this.lEW;
    }

    public boolean cuV() {
        if (this.lFa < 0) {
            return false;
        }
        return this.WU.getPosition().equalsEpsilon(this.WU.bZM(), 1.0E-4f);
    }

    public boolean abG() {
        return this.lFa >= 0;
    }

    public boolean cuW() {
        return this.lEX;
    }

    public void cuX() {
        if (!this.WU.ctt().jn(arc.aQQ)) {
            return;
        }
        ejg.a((SFGUID)this.WU.ctj(), (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
    }

    public void cuY() {
        if (!this.WU.ctt().jn(arc.aQT)) {
            return;
        }
        ejg.b((SFGUID)this.WU.ctj(), (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
    }

    public void cuZ() {
        if (!this.WU.ctt().jn(arc.aQT)) {
            return;
        }
        ejg.c((SFGUID)this.WU.ctj(), (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
    }

    public boolean ks(float f) {
        if (!this.cvu()) {
            return true;
        }
        return this.kt(f);
    }

    public boolean l(SFVector2 sFVector2) {
        sFVector2 = ObstacleSteering.aim(this.WU.ctk(), this.WU.ctj(), sFVector2);
        if (sFVector2 == null) {
            return false;
        }
        this.lEf.x = sFVector2.x;
        this.lEf.y = 0.0f;
        this.lEf.z = sFVector2.y;
        return this.dl(this.lEf);
    }

    public boolean dl(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        if (!this.cvu()) {
            return true;
        }
        SFVector3.subtract((SFVector3)sFVector3, (SFVector3)this.WU.getPosition(), (SFVector3)this.fnA);
        float f = hpf.cg((SFVector3)this.fnA);
        return this.kt(f);
    }

    public boolean cva() {
        return this.dl(this.WU.ctl().pB());
    }

    public void pT(boolean bl) {
        if (this.WU.cts().bZR() < 0.5f) {
            bl = false;
        }
        this.f(arc.aQZ, 0, bl);
    }

    public void cvb() {
        this.f(arc.aQZ, 2, false);
    }

    public void cvc() {
        this.f(arc.aQZ, 3, false);
    }

    public void Qx() {
        DfGroundMobStability.stopped(this.WU);
        if (!this.cvt()) {
            return;
        }
        ++this.lFc;
        if (this.lFa < 0) {
            return;
        }
        kor kor2 = this.WU.ctt().jm(this.lFa);
        if (kor2 == null) {
            return;
        }
        if (!(kor2 instanceof loa)) {
            return;
        }
        if (((loa)kor2).cnO() == SFActiveSkill.SkillStates.IDLE) {
            return;
        }
        if (!this.WU.ctn().lv(kor2.gQ())) {
            return;
        }
        ejg.a((SFGUID)this.WU.ctj(), (int)this.lFa, (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
        this.lFa = -1;
        this.lEZ = -1;
        this.lEX = false;
    }

    public boolean cvd() {
        if (this.WU.ctl().pr()) {
            this.cvp();
            return true;
        }
        return false;
    }

    public boolean cve() {
        if (this.WU.ctl().pr()) {
            this.cvp();
            return true;
        }
        if (this.WU.ctl().pq()) {
            this.cvq();
            return true;
        }
        return false;
    }

    public boolean cvf() {
        if (this.WU.ctl().pq()) {
            this.cvq();
            return true;
        }
        return false;
    }

    public boolean cvg() {
        if (this.WU.ctl().pq()) {
            this.cvq();
            return true;
        }
        if (this.WU.ctl().pr()) {
            this.cvp();
            return true;
        }
        return false;
    }

    public boolean cvh() {
        if (this.WU.ctl().po()) {
            this.cvr();
            return true;
        }
        return false;
    }

    public boolean cvi() {
        if (this.WU.ctl().po()) {
            this.cvr();
            return true;
        }
        if (this.WU.ctl().pp()) {
            this.cvs();
            return true;
        }
        return false;
    }

    public boolean cvj() {
        if (this.WU.ctl().pp()) {
            this.cvs();
            return true;
        }
        return false;
    }

    public boolean cvk() {
        if (this.WU.ctl().pp()) {
            this.cvs();
            return true;
        }
        if (this.WU.ctl().po()) {
            this.cvr();
            return true;
        }
        return false;
    }

    public boolean cvl() {
        if (this.WU.ctl().po()) {
            this.cvb();
            return true;
        }
        return false;
    }

    public boolean cvm() {
        if (this.WU.ctl().po()) {
            this.cvb();
            return true;
        }
        if (this.WU.ctl().pp()) {
            this.cvc();
            return true;
        }
        return false;
    }

    public boolean cvn() {
        if (this.WU.ctl().pp()) {
            this.cvc();
            return true;
        }
        return false;
    }

    public boolean cvo() {
        if (this.WU.ctl().pp()) {
            this.cvc();
            return true;
        }
        if (this.WU.ctl().po()) {
            this.cvb();
            return true;
        }
        return false;
    }

    public void cvp() {
        this.f(arc.aRe, 1, false);
    }

    public void cvq() {
        this.f(arc.aRe, 0, false);
    }

    public void cvr() {
        this.f(arc.aRe, 2, false);
    }

    public void cvs() {
        this.f(arc.aRe, 3, false);
    }

    private boolean cvt() {
        if (this.WU.ayN().TickCount == this.lEY) {
            return false;
        }
        this.lEY = this.WU.ayN().TickCount;
        return true;
    }

    private boolean cvu() {
        if (this.WU.ayN().TickCount == this.lFb) {
            return false;
        }
        this.lFb = this.WU.ayN().TickCount;
        return true;
    }

    private void f(int n, int n2, boolean bl) {
        if (!DfGroundMobStability.allow(this.WU, n, n2)) {
            this.Qx();
            return;
        }
        if (!this.cvt()) {
            return;
        }
        this.lFc = 0;
        if (n == this.lFa && n2 == this.lEZ && bl == this.lEX) {
            return;
        }
        kor kor2 = this.WU.ctt().jm(n);
        if (kor2 == null) {
            return;
        }
        if (!(kor2 instanceof loa)) {
            return;
        }
        if (this.lFa < 0 || this.lFa != n) {
            if (!this.WU.ctn().lu(kor2.gQ())) {
                return;
            }
            ejg.a((SFGUID)this.WU.ctj(), (int)n, (int)n2, (boolean)bl, (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
        } else {
            if (!this.WU.ctn().lw(kor2.gQ())) {
                return;
            }
            ejg.b((SFGUID)this.WU.ctj(), (int)n, (int)n2, (boolean)bl, (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
        }
        this.lFa = n;
        this.lEZ = n2;
        this.lEX = bl;
    }

    private boolean kt(float f) {
        if (this.lEZ == 0 && (this.lFa == arc.aQZ || this.lFa == arc.aRe)) {
            f = this.WU.ctw().a(this.WU.ayN().TotalTime, this.WU.getPosition(), f, this.WU.cts().getVelocity());
        }
        return this.ku(f);
    }

    public void cO(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        ejg.a((SFVector3)sFVector3, (SFGUID)this.WU.ctk(), (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
    }

    private boolean ku(float f) {
        double d;
        this.lFd = false;
        double d2 = this.WU.ayN().FrameTime * this.lEW;
        double d3 = this.WU.bZC();
        for (d = (double)f - d3; d > Math.PI; d -= Math.PI * 2) {
        }
        while (d < -Math.PI) {
            d += Math.PI * 2;
        }
        if (Math.abs(d) < 0.001) {
            return true;
        }
        if (Math.abs(d) >= 0.7853981633974483) {
            this.lFd = true;
        }
        if (d > d2) {
            d = d2;
        }
        if (d < -d2) {
            d = -d2;
        }
        d3 += d;
        while (d3 > Math.PI) {
            d3 -= Math.PI * 2;
        }
        while (d3 < -Math.PI) {
            d3 += Math.PI * 2;
        }
        ejg.a((float)((float)d3), (SFGUID)this.WU.ctk(), (exv)this.WU.getMessageDelegator(), (SFGUID)this.WU.getGUID());
        this.WU.cts().ja((float)d3);
        return true;
    }

    public void terminate() {
        this.WU = null;
    }

    public final void dfPatrolIdle() {
        DfGroundMobStability.clearPatrolMovement(this.WU);
        this.lFa = -1;
        this.lEZ = -1;
        this.lEX = false;
    }
}

