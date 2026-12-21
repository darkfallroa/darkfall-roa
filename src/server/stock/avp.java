// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;
import spenefett.gamelogic.framework.object.skill.client.duration.movement.SFMovementDurationSkill$BoostStates;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class avp
extends dbn {
    private static final boolean bX = false;
    private SFVector3[] bkU = null;
    private boolean bkV = false;
    private int bkW = -1;
    private float bkX = 0.0f;
    private float bkY = 0.0f;
    private efr bkZ = null;
    private boolean[] aYJ = null;
    private SFMovementDurationSkill$BoostStates bla = SFMovementDurationSkill$BoostStates.NO_BOOST;
    private boolean blb = true;

    public SFVector3[] Fk() {
        return this.bkU;
    }

    public void a(SFVector3[] sFVector3Array) {
        this.bkU = sFVector3Array;
    }

    public boolean Fl() {
        return this.bkV;
    }

    public void bP(boolean bl2) {
        this.bkV = bl2;
    }

    public int Fm() {
        return this.bkW;
    }

    public void ge(int n2) {
        this.bkW = n2;
    }

    public float Fn() {
        return this.bkX;
    }

    public void bG(float f2) {
        this.bkX = f2;
    }

    public float Fo() {
        return this.bkY;
    }

    public void bH(float f2) {
        this.bkY = f2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.cnO() == SFActiveSkill$SkillStates.PERFORMING && this.blb) {
            if (this.bkV) {
                this.Fp();
            }
            this.Fq();
        }
    }

    @Override
    public void a(kcf kcf2, boolean bl2) {
        super.a(kcf2, bl2);
        if (this.bkV) {
            this.Fr();
        }
    }

    @Override
    protected final void a(kor kor2) {
        super.a(kor2);
        avp avp2 = (avp)kor2;
        SFVector3[] sFVector3Array = new SFVector3[this.bkU.length];
        int n2 = sFVector3Array.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.bkU[i2] == null) continue;
            sFVector3Array[i2] = this.bkU[i2].createCopy();
        }
        avp2.a(sFVector3Array);
        avp2.bP(this.bkV);
        avp2.ge(this.bkW);
        avp2.bG(this.bkX);
        avp2.bH(this.bkY);
    }

    @Override
    protected void a(SFDurationSkillClient$PerformingStates sFDurationSkillClient$PerformingStates) {
        switch (sFDurationSkillClient$PerformingStates) {
            case FIRST_TIME: {
                assert (this.bla == SFMovementDurationSkill$BoostStates.NO_BOOST);
                if (this.loN.aYJ == null) {
                    return;
                }
                this.aYJ = this.loN.aYJ;
                if (this.bkV) {
                    this.Fp();
                }
                if (this.bla == SFMovementDurationSkill$BoostStates.BOOSTING) {
                    this.gg(this.bkW);
                    break;
                }
                this.gg(this.SkillType);
                break;
            }
            case NTH_TIME: {
                break;
            }
        }
    }

    @Override
    protected void Ei() {
        if (this.bla == SFMovementDurationSkill$BoostStates.BOOSTING) {
            this.cx(this.bkW);
        } else {
            this.cx(this.SkillType);
        }
        super.Ei();
    }

    @Override
    protected void ce() {
        super.ce();
        this.aYJ = null;
        this.bla = SFMovementDurationSkill$BoostStates.NO_BOOST;
        this.blb = true;
    }

    @Override
    protected final void gf(int n2) {
        assert (this.bkU != null);
        assert (this.loN.aYJ != null);
        assert (this.bkU.length == this.loN.aYJ.length);
        if ((n2 & 1) > 0) {
            int n3;
            boolean bl2 = false;
            for (n3 = 0; n3 < this.aYJ.length; ++n3) {
                if (this.bkU[n3] == null || this.aYJ[n3] == this.loN.aYJ[n3]) continue;
                if (this.loN.aYJ[n3]) {
                    // empty if block
                }
                this.aYJ[n3] = this.loN.aYJ[n3];
                bl2 = true;
            }
            n3 = 0;
            for (int i2 = 0; i2 < this.aYJ.length; ++i2) {
                if (!this.aYJ[i2] || this.bkU[i2] == null) continue;
                n3 = 1;
                break;
            }
            if (n3 == 0) {
                this.jZ();
            } else if (bl2) {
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
        assert (this.bkV);
        assert (this.bkZ != null);
        switch (this.bla) {
            case NO_BOOST: {
                if (!this.loN.dDN || !this.Fs()) break;
                float f2 = this.bkZ.OX();
                if (f2 < this.bkX) {
                    this.a(SFMovementDurationSkill$BoostStates.RECHARGING_BOOST);
                    break;
                }
                this.a(SFMovementDurationSkill$BoostStates.BOOSTING);
                break;
            }
            case BOOSTING: {
                if (this.loN.dDN) {
                    float f3 = this.bkZ.OX();
                    if (f3 > this.bkX) break;
                    this.a(SFMovementDurationSkill$BoostStates.RECHARGING_BOOST);
                    break;
                }
                this.a(SFMovementDurationSkill$BoostStates.NO_BOOST);
                break;
            }
            case RECHARGING_BOOST: {
                float f4 = this.bkZ.OX();
                if (!(f4 > this.bkY)) break;
                if (this.loN.dDN && this.Fs()) {
                    this.a(SFMovementDurationSkill$BoostStates.BOOSTING);
                    break;
                }
                this.a(SFMovementDurationSkill$BoostStates.NO_BOOST);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void Fq() {
        if (this.aYJ == null) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3();
        for (int i2 = 0; i2 < this.aYJ.length; ++i2) {
            if (!this.aYJ[i2] || this.bkU[i2] == null) continue;
            this.e(sFVector3, this.bkU[i2]);
        }
        this.HM.bWI().atF().n(sFVector3);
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

    private void gg(int n2) {
        assert (n2 > 0);
        this.HM.bWI().iH().a(n2, this.aYJ);
    }

    private void cx(int n2) {
        assert (n2 > 0);
        this.HM.bWI().iH().bz(n2);
    }

    private void a(SFMovementDurationSkill$BoostStates sFMovementDurationSkill$BoostStates) {
        if (this.bla == sFMovementDurationSkill$BoostStates) {
            return;
        }
        if (sFMovementDurationSkill$BoostStates == SFMovementDurationSkill$BoostStates.BOOSTING) {
            this.bla = sFMovementDurationSkill$BoostStates;
            this.gg(this.bkW);
        } else if (this.bla == SFMovementDurationSkill$BoostStates.BOOSTING) {
            this.bla = sFMovementDurationSkill$BoostStates;
            this.gg(this.SkillType);
        } else {
            this.bla = sFMovementDurationSkill$BoostStates;
        }
    }

    private void Ft() {
        assert (this.bkU != null);
        assert (this.aYJ != null);
        assert (this.bkU.length == this.aYJ.length);
        boolean[] blArray = new boolean[this.aYJ.length];
        for (int i2 = 0; i2 < this.aYJ.length; i2 += 2) {
            blArray[i2] = this.bkU[i2] != null && this.aYJ[i2];
            boolean bl2 = blArray[i2 + 1] = this.bkU[i2 + 1] != null && this.aYJ[i2 + 1];
            if (blArray[i2] == blArray[i2 + 1]) continue;
            this.blb = true;
            return;
        }
        this.blb = false;
    }
}

