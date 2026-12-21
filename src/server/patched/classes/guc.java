// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class guc
extends gyl {
    private static final boolean bX = false;
    private SFVector3[] bkU = null;
    private boolean bkV = false;
    private int bkW = -1;
    private float bkX = 0.0f;
    private float bkY = 0.0f;
    private efr bkZ = null;
    private boolean[] aYJ = null;
    private SFMovementDurationSkill.BoostStates hFX = SFMovementDurationSkill.BoostStates.NO_BOOST;
    private boolean blb = true;
    private boolean hFY = false;

    public SFVector3[] Fk() {
        return this.bkU;
    }

    public void a(SFVector3[] sFVector3Array) {
        this.bkU = sFVector3Array;
    }

    public boolean Fl() {
        return this.bkV;
    }

    public void bP(boolean bl) {
        this.bkV = bl;
    }

    public int Fm() {
        return this.bkW;
    }

    public void ge(int n) {
        this.bkW = n;
    }

    public float Fn() {
        return this.bkX;
    }

    public void bG(float f) {
        this.bkX = f;
    }

    public float Fo() {
        return this.bkY;
    }

    public void bH(float f) {
        this.bkY = f;
    }

    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.cnO() == SFActiveSkill.SkillStates.PERFORMING && this.blb) {
            if (this.bkV && this.bkZ == null) {
                this.Fr();
            }
            if (this.bkV) {
                this.Fp();
            }
        }
    }

    public void initialize() {
        super.initialize();
    }

    public boolean abg() {
        return this.hFX == SFMovementDurationSkill.BoostStates.BOOSTING;
    }

    protected final void a(kor kor2) {
        super.a(kor2);
        guc guc2 = (guc)kor2;
        SFVector3[] sFVector3Array = new SFVector3[this.bkU.length];
        int n = sFVector3Array.length;
        for (int i = 0; i < n; ++i) {
            if (this.bkU[i] == null) continue;
            sFVector3Array[i] = this.bkU[i].createCopy();
        }
        guc2.a(sFVector3Array);
        guc2.bP(this.bkV);
        guc2.ge(this.bkW);
        guc2.bG(this.bkX);
        guc2.bH(this.bkY);
    }

    protected void a(SFDurationSkillServer.PerformingStates performingStates) {
        switch (kxm.kPg[performingStates.ordinal()]) {
            case 1: {
                assert (this.hFX == SFMovementDurationSkill.BoostStates.NO_BOOST);
                if (this.loN.aYJ == null) {
                    return;
                }
                this.aYJ = this.loN.aYJ;
                if (this.bkV) {
                    this.Fp();
                }
                if (this.hFX == SFMovementDurationSkill.BoostStates.BOOSTING) {
                    this.gg(this.bkW);
                    break;
                }
                this.gg(this.SkillType);
                break;
            }
            case 2: {
                if (!this.bkV || this.hFX != SFMovementDurationSkill.BoostStates.BOOSTING || this.hFY) break;
                this.hFY = true;
                break;
            }
        }
    }

    protected void Ei() {
        if (this.hFX == SFMovementDurationSkill.BoostStates.BOOSTING) {
            this.cx(this.bkW);
            this.kN(true);
        } else {
            this.cx(this.SkillType);
        }
        super.Ei();
    }

    protected void ce() {
        super.ce();
        this.aYJ = null;
        this.hFX = SFMovementDurationSkill.BoostStates.NO_BOOST;
        this.blb = true;
        this.hFY = false;
    }

    protected final void gf(int n) {
        assert (this.bkU != null);
        assert (this.loN.aYJ != null);
        assert (this.bkU.length == this.loN.aYJ.length);
        if ((n & 1) > 0) {
            int n2;
            boolean bl = false;
            for (n2 = 0; n2 < this.aYJ.length; ++n2) {
                if (this.bkU[n2] == null || this.aYJ[n2] == this.loN.aYJ[n2]) continue;
                if (this.loN.aYJ[n2]) {
                    // empty if block
                }
                this.aYJ[n2] = this.loN.aYJ[n2];
                bl = true;
            }
            n2 = 0;
            for (int i = 0; i < this.aYJ.length; ++i) {
                if (!this.aYJ[i] || this.bkU[i] == null) continue;
                n2 = 1;
                break;
            }
            if (n2 == 0) {
                this.jZ();
            } else if (bl) {
                this.HM.bWI().iH().c(this.aYJ);
                this.Ft();
            }
        }
    }

    private void e(SFVector3 sFVector3, SFVector3 sFVector32) {
        sFVector3.x += sFVector32.x;
        sFVector3.y += sFVector32.y;
        sFVector3.z += sFVector32.z;
    }

    private void Fp() {
        if (this.bkZ == null) {
            this.Fr();
        }
        assert (this.bkV);
        assert (this.bkW > 0);
        assert (this.bkZ != null);
        switch (kxm.kPh[this.hFX.ordinal()]) {
            case 1: {
                if (!this.loN.dDN || !this.Fs()) break;
                float f = this.bkZ.OX();
                if (f < this.bkX) {
                    this.a(SFMovementDurationSkill.BoostStates.RECHARGING_BOOST);
                    break;
                }
                this.a(SFMovementDurationSkill.BoostStates.BOOSTING);
                break;
            }
            case 2: {
                if (this.loN.dDN) {
                    float f = this.bkZ.OX();
                    if (f > this.bkX) break;
                    this.a(SFMovementDurationSkill.BoostStates.RECHARGING_BOOST);
                    break;
                }
                this.a(SFMovementDurationSkill.BoostStates.NO_BOOST);
                break;
            }
            case 3: {
                float f = this.bkZ.OX();
                if (!(f > this.bkY)) break;
                if (this.loN.dDN && this.Fs()) {
                    this.a(SFMovementDurationSkill.BoostStates.BOOSTING);
                    break;
                }
                this.a(SFMovementDurationSkill.BoostStates.NO_BOOST);
                break;
            }
            default: {
                return;
            }
        }
        if (this.hFX != SFMovementDurationSkill.BoostStates.BOOSTING) {
            this.hFY = false;
        }
    }

    private void Fr() {
        this.bkZ = this.HM.bWI().aup().jt(400);
        if (this.bkZ == null) {
            return;
        }
    }

    private boolean Fs() {
        assert (this.aYJ != null);
        assert (this.bkV);
        if (!this.aYJ[0] || this.aYJ[1]) {
            return false;
        }
        if (Xl.isDescendant(this.SkillType, arc.aQX)) {
            return true;
        }
        if (this.aYJ[2] || this.aYJ[3]) {
            return false;
        }
        return !this.HM.bWI().atx();
    }

    private void gg(int n) {
        assert (n > 0);
        this.HM.bWI().iH().a(n, this.aYJ);
    }

    private void cx(int n) {
        assert (n > 0);
        this.HM.bWI().iH().bz(n);
    }

    private void a(SFMovementDurationSkill.BoostStates boostStates) {
        if (this.hFX == boostStates) {
            return;
        }
        if (boostStates == SFMovementDurationSkill.BoostStates.BOOSTING) {
            this.hFX = boostStates;
            this.gg(this.bkW);
            this.kN(false);
        } else if (this.hFX == SFMovementDurationSkill.BoostStates.BOOSTING) {
            this.hFX = boostStates;
            this.gg(this.SkillType);
            this.kN(true);
        } else {
            this.hFX = boostStates;
        }
    }

    private void Ft() {
        assert (this.bkU != null);
        assert (this.aYJ != null);
        assert (this.bkU.length == this.aYJ.length);
        boolean[] blArray = new boolean[this.aYJ.length];
        for (int i = 0; i < this.aYJ.length; i += 2) {
            blArray[i] = this.bkU[i] != null && this.aYJ[i];
            boolean bl = blArray[i + 1] = this.bkU[i + 1] != null && this.aYJ[i + 1];
            if (blArray[i] == blArray[i + 1]) continue;
            this.blb = true;
            return;
        }
        this.blb = false;
    }

    private void kN(boolean bl) {
        DfRoa64Food.movementRegen(this.HM.bWI().yf(), 400, bl, this.HM.bWI());
    }
}

