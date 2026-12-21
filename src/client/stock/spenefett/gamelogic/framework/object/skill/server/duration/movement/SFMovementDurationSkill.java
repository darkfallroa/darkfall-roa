// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.server.duration.movement;

import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill$BoostStates;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFMovementDurationSkill
extends SFDurationSkillServer {
    private static final boolean xka = false;
    private SFVector3[] wzy = null;
    private boolean wzz = false;
    private int xaa = -1;
    private float xab = 0.0f;
    private float xad = 0.0f;
    private afu xae = null;
    private boolean[] qjl = null;
    private SFMovementDurationSkill$BoostStates xkb = SFMovementDurationSkill$BoostStates.NO_BOOST;
    private boolean bbh = true;
    private boolean xkc = false;

    public SFVector3[] irv() {
        return this.wzy;
    }

    public void aae(SFVector3[] sFVector3Array) {
        this.wzy = sFVector3Array;
    }

    public boolean irw() {
        return this.wzz;
    }

    public void arb(boolean bl) {
        this.wzz = bl;
    }

    public int irx() {
        return this.xaa;
    }

    public void bzd(int n) {
        this.xaa = n;
    }

    public float iry() {
        return this.xab;
    }

    public void als(float f) {
        this.xab = f;
    }

    public float irz() {
        return this.xad;
    }

    public void alt(float f) {
        this.xad = f;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.ilr() == SFActiveSkill$SkillStates.PERFORMING && this.bbh) {
            if (this.wzz && this.xae == null) {
                this.isb();
            }
            if (this.wzz) {
                this.isa();
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public boolean cgz() {
        return this.xkb == SFMovementDurationSkill$BoostStates.BOOSTING;
    }

    public boolean xgw() {
        return this.xkb == SFMovementDurationSkill$BoostStates.RECHARGING_BOOST;
    }

    public boolean xgx() {
        if (this.qjl == null) {
            return false;
        }
        return this.qjl[2] || this.qjl[3];
    }

    @Override
    public final void aae(dhf dhf2) {
        super.aae(dhf2);
        SFMovementDurationSkill sFMovementDurationSkill = (SFMovementDurationSkill)dhf2;
        SFVector3[] sFVector3Array = new SFVector3[this.wzy.length];
        int n = sFVector3Array.length;
        for (int i = 0; i < n; ++i) {
            if (this.wzy[i] == null) continue;
            sFVector3Array[i] = this.wzy[i].createCopy();
        }
        sFMovementDurationSkill.aae(sFVector3Array);
        sFMovementDurationSkill.arb(this.wzz);
        sFMovementDurationSkill.bzd(this.xaa);
        sFMovementDurationSkill.als(this.xab);
        sFMovementDurationSkill.alt(this.xad);
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        switch (sFDurationSkillServer$PerformingStates) {
            case FIRST_TIME: {
                assert (this.xkb == SFMovementDurationSkill$BoostStates.NO_BOOST);
                if (this.vul.qjl == null) {
                    return;
                }
                this.qjl = this.vul.qjl;
                if (this.wzz) {
                    this.isa();
                }
                if (this.xkb == SFMovementDurationSkill$BoostStates.BOOSTING) {
                    this.bze(this.xaa);
                    break;
                }
                this.bze(this.SkillType);
                break;
            }
            case NTH_TIME: {
                if (!this.wzz || this.xkb != SFMovementDurationSkill$BoostStates.BOOSTING || this.xkc) break;
                this.xkc = true;
                break;
            }
        }
    }

    @Override
    public void ing() {
        if (this.xkb == SFMovementDurationSkill$BoostStates.BOOSTING) {
            this.bfm(this.xaa);
        } else {
            this.bfm(this.SkillType);
        }
        super.ing();
    }

    @Override
    public void imm() {
        super.imm();
        this.qjl = null;
        this.xkb = SFMovementDurationSkill$BoostStates.NO_BOOST;
        this.bbh = true;
        this.xkc = false;
    }

    @Override
    public final void bwb(int n) {
        assert (this.wzy != null);
        assert (this.vul.qjl != null);
        assert (this.wzy.length == this.vul.qjl.length);
        if ((n & 1) > 0) {
            int n2;
            boolean bl = false;
            for (n2 = 0; n2 < this.qjl.length; ++n2) {
                if (this.wzy[n2] == null || this.qjl[n2] == this.vul.qjl[n2]) continue;
                if (this.vul.qjl[n2]) {
                    // empty if block
                }
                this.qjl[n2] = this.vul.qjl[n2];
                bl = true;
            }
            n2 = 0;
            for (int i = 0; i < this.qjl.length; ++i) {
                if (!this.qjl[i] || this.wzy[i] == null) continue;
                n2 = 1;
                break;
            }
            if (n2 == 0) {
                this.inh();
            } else if (bl) {
                this.rcs.isy().hah().aae(this.qjl);
                this.isd();
            }
        }
    }

    private void aal(SFVector3 sFVector3, SFVector3 sFVector32) {
        sFVector3.x += sFVector32.x;
        sFVector3.y += sFVector32.y;
        sFVector3.z += sFVector32.z;
    }

    private void isa() {
        if (this.xae == null) {
            this.isb();
        }
        assert (this.wzz);
        assert (this.xaa > 0);
        assert (this.xae != null);
        switch (this.xkb.ordinal()) {
            case 0: {
                if (!this.vul.xoj || !this.isc()) break;
                float f = this.xae.aom();
                if (f < this.xab) {
                    this.aaa(SFMovementDurationSkill$BoostStates.RECHARGING_BOOST);
                    break;
                }
                this.aaa(SFMovementDurationSkill$BoostStates.BOOSTING);
                break;
            }
            case 1: {
                if (this.vul.xoj) {
                    float f = this.xae.aom();
                    if (f > this.xab) {
                        if (this.isc()) break;
                        this.aaa(SFMovementDurationSkill$BoostStates.RECHARGING_BOOST);
                        break;
                    }
                    this.aaa(SFMovementDurationSkill$BoostStates.RECHARGING_BOOST);
                    break;
                }
                this.aaa(SFMovementDurationSkill$BoostStates.NO_BOOST);
                break;
            }
            case 2: {
                float f = this.xae.aom();
                if (!(f > this.xad)) break;
                if (this.vul.xoj && this.isc()) {
                    this.aaa(SFMovementDurationSkill$BoostStates.BOOSTING);
                    break;
                }
                this.aaa(SFMovementDurationSkill$BoostStates.NO_BOOST);
                break;
            }
            default: {
                return;
            }
        }
        if (this.xkb != SFMovementDurationSkill$BoostStates.BOOSTING) {
            this.xkc = false;
        }
    }

    private void isb() {
        this.xae = this.rcs.isy().gvx().adb(400);
        if (this.xae == null) {
            return;
        }
    }

    private boolean isc() {
        assert (this.qjl != null);
        assert (this.wzz);
        if (!this.qjl[0] || this.qjl[1]) {
            return false;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.vyv)) {
            return false;
        }
        if (this.qjl[2] || this.qjl[3]) {
            return false;
        }
        if (this.rcs.isy().hab() || this.rcs.isy().hac()) {
            return false;
        }
        return this.SkillType != SFSkillConstants.vyx || !this.rcs.bzo(SFSkillConstants.vyz);
    }

    private void bze(int n) {
        assert (n > 0);
        this.rcs.isy().hah().aaa(n, this.qjl);
    }

    private void bfm(int n) {
        assert (n > 0);
        if (this.ioy() && this.ioi().isy() instanceof cux) {
            cux cux2 = (cux)this.imh().isz();
            cuq.aaq(cux2);
        }
        this.rcs.isy().hah().bfn(n);
    }

    private void aaa(SFMovementDurationSkill$BoostStates sFMovementDurationSkill$BoostStates) {
        if (this.xkb == sFMovementDurationSkill$BoostStates) {
            return;
        }
        if (sFMovementDurationSkill$BoostStates == SFMovementDurationSkill$BoostStates.BOOSTING) {
            this.xkb = sFMovementDurationSkill$BoostStates;
            this.bze(this.xaa);
        } else if (this.xkb == SFMovementDurationSkill$BoostStates.BOOSTING) {
            this.xkb = sFMovementDurationSkill$BoostStates;
            this.bze(this.SkillType);
        } else {
            this.xkb = sFMovementDurationSkill$BoostStates;
        }
    }

    private void isd() {
        assert (this.wzy != null);
        assert (this.qjl != null);
        assert (this.wzy.length == this.qjl.length);
        boolean[] blArray = new boolean[this.qjl.length];
        for (int i = 0; i < this.qjl.length; i += 2) {
            blArray[i] = this.wzy[i] != null && this.qjl[i];
            boolean bl = blArray[i + 1] = this.wzy[i + 1] != null && this.qjl[i + 1];
            if (blArray[i] == blArray[i + 1]) continue;
            this.bbh = true;
            return;
        }
        this.bbh = false;
    }

    @Override
    public boolean iob() {
        return true;
    }
}

