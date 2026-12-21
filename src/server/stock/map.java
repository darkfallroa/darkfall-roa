// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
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
        ejg.a(this.WU.ctj(), this.WU.getMessageDelegator(), this.WU.getGUID());
    }

    public void cuY() {
        if (!this.WU.ctt().jn(arc.aQT)) {
            return;
        }
        ejg.b(this.WU.ctj(), this.WU.getMessageDelegator(), this.WU.getGUID());
    }

    public void cuZ() {
        if (!this.WU.ctt().jn(arc.aQT)) {
            return;
        }
        ejg.c(this.WU.ctj(), this.WU.getMessageDelegator(), this.WU.getGUID());
    }

    public boolean ks(float f2) {
        if (!this.cvu()) {
            return true;
        }
        return this.kt(f2);
    }

    public boolean l(SFVector2 sFVector2) {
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
        SFVector3.subtract(sFVector3, this.WU.getPosition(), this.fnA);
        float f2 = hpf.cg(this.fnA);
        return this.kt(f2);
    }

    public boolean cva() {
        return this.dl(this.WU.ctl().pB());
    }

    public void pT(boolean bl2) {
        if (this.WU.cts().bZR() < 0.5f) {
            bl2 = false;
        }
        this.f(arc.aQZ, 0, bl2);
    }

    public void cvb() {
        this.f(arc.aQZ, 2, false);
    }

    public void cvc() {
        this.f(arc.aQZ, 3, false);
    }

    public void Qx() {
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
        if (((loa)kor2).cnO() == SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (!this.WU.ctn().lv(kor2.gQ())) {
            return;
        }
        ejg.a(this.WU.ctj(), this.lFa, this.WU.getMessageDelegator(), this.WU.getGUID());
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

    private void f(int n2, int n3, boolean bl2) {
        if (!this.cvt()) {
            return;
        }
        this.lFc = 0;
        if (n2 == this.lFa && n3 == this.lEZ && bl2 == this.lEX) {
            return;
        }
        kor kor2 = this.WU.ctt().jm(n2);
        if (kor2 == null) {
            return;
        }
        if (!(kor2 instanceof loa)) {
            return;
        }
        if (this.lFa < 0 || this.lFa != n2) {
            if (!this.WU.ctn().lu(kor2.gQ())) {
                return;
            }
            ejg.a(this.WU.ctj(), n2, n3, bl2, this.WU.getMessageDelegator(), this.WU.getGUID());
        } else {
            if (!this.WU.ctn().lw(kor2.gQ())) {
                return;
            }
            ejg.b(this.WU.ctj(), n2, n3, bl2, this.WU.getMessageDelegator(), this.WU.getGUID());
        }
        this.lFa = n2;
        this.lEZ = n3;
        this.lEX = bl2;
    }

    private boolean kt(float f2) {
        if (this.lEZ == 0 && (this.lFa == arc.aQZ || this.lFa == arc.aRe)) {
            f2 = this.WU.ctw().a(this.WU.ayN().TotalTime, this.WU.getPosition(), f2, this.WU.cts().getVelocity());
        }
        return this.ku(f2);
    }

    public void cO(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        ejg.a(sFVector3, this.WU.ctk(), this.WU.getMessageDelegator(), this.WU.getGUID());
    }

    private boolean ku(float f2) {
        double d2;
        this.lFd = false;
        double d3 = this.WU.ayN().FrameTime * this.lEW;
        double d4 = this.WU.bZC();
        for (d2 = (double)f2 - d4; d2 > Math.PI; d2 -= Math.PI * 2) {
        }
        while (d2 < -Math.PI) {
            d2 += Math.PI * 2;
        }
        if (Math.abs(d2) < 0.001) {
            return true;
        }
        if (Math.abs(d2) >= 0.7853981633974483) {
            this.lFd = true;
        }
        if (d2 > d3) {
            d2 = d3;
        }
        if (d2 < -d3) {
            d2 = -d3;
        }
        d4 += d2;
        while (d4 > Math.PI) {
            d4 -= Math.PI * 2;
        }
        while (d4 < -Math.PI) {
            d4 += Math.PI * 2;
        }
        ejg.a((float)d4, this.WU.ctk(), this.WU.getMessageDelegator(), this.WU.getGUID());
        this.WU.cts().ja((float)d4);
        return true;
    }

    public void terminate() {
        this.WU = null;
    }
}

