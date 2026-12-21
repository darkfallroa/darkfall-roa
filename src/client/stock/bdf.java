// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class bdf {
    protected SFAITactic ina;
    protected SFAIMonster ikg;
    protected double inb = 0.0;
    protected boolean inc;
    protected SFVector3 cdxu = null;

    protected abstract SFAITactic$SFAITacticType czc();

    public bdf(SFAIMonster sFAIMonster) {
        this.ikg = sFAIMonster;
        this.ina = null;
    }

    public int czd() {
        if (this.ina == null) {
            return 0;
        }
        return this.ina.czd();
    }

    public void cze() {
    }

    public void czf() {
    }

    public void czg() {
    }

    public void czh() {
    }

    public void wom() {
        this.czk();
    }

    public void czi() {
        if (this.ina != null) {
            this.ina.deg();
        }
    }

    public void aas(SFAIMonsterTarget sFAIMonsterTarget) {
        if (this.ina == null) {
            return;
        }
        if (sFAIMonsterTarget.equals(this.ikg.cte().cxu())) {
            this.ina.deh();
        }
    }

    public void cww() {
        this.ikg = null;
        if (this.ina != null) {
            this.ina.cww();
        }
        this.ina = null;
    }

    public void aay(SFGameTime sFGameTime) {
        if (this.ina != null && !this.ina.ddu()) {
            this.czk();
        }
    }

    public void aaz(SFGameTime sFGameTime) {
        Object object;
        if (SFAIConstants.cdyi && this.ina != null && (this.ina.ddx() || this.ina.dee()) && (object = this.ina.ddv()) != null && this.cdxu != null && SFVector3.distance((SFVector3)object, this.cdxu) >= SFAIConstants.cdyj) {
            this.ikg.aab((SFVector3)object, this.ina.dee());
            this.cdxu = ((SFVector3)object).createCopy();
        }
        if (sFGameTime.TotalTime < this.inb) {
            return;
        }
        if (this.ina != null) {
            this.ina.czk();
        }
        if (!this.ikg.cte().cqx()) {
            return;
        }
        this.ikg.cte().aaw(this.ikg.ctu());
        this.ikg.cte().cxq();
        object = this.czc();
        if (this.ina == null || this.ina.den() != object) {
            this.ina = SFAITactic.aaa((SFAITactic$SFAITacticType)((Object)object), this.ikg, this.ina == null);
        }
        this.ina.initialize();
        this.ina.dft();
        this.ina.des();
        double d = SFAIConstants.dkv();
        if (this.ina.def()) {
            d = 0.0;
        }
        this.inb = sFGameTime.TotalTime + (d + 1.0) * this.ina.dem();
        if (this.ikg.ctq().ctn() > 10000.0f) {
            if (this.ikg.ctq().dol() < 1.0f || this.ikg.ctq().dot() < 1.0f) {
                SFAIConstants.jaj.brs("High max HP mob low on stamina or mana " + String.valueOf(this.ikg.ctc()) + "[HP=" + this.ikg.ctq().cto() + "] [Stamina=" + this.ikg.ctq().dot() + "] [ Mana=" + this.ikg.ctq().dol() + "] Current Target:[" + String.valueOf(this.ikg.cte().cxu()) + "]");
            } else {
                float f = this.ikg.ctq().doi();
                float f2 = this.ikg.ctq().dov();
                float f3 = this.ikg.ctq().don();
                if (f > f2 || f > f3) {
                    SFAIConstants.jaj.brs("High max HP mob big stamina/mana loss rate " + String.valueOf(this.ikg.ctc()) + "[HP to go=" + f + "] [Stamina to go=" + f2 + "] [ Mana to go=" + f3 + "] Current Target:[" + String.valueOf(this.ikg.cte().cxu()) + "]");
                }
            }
        }
        if (this.ina.ddx()) {
            this.ikg.aab(this.ina.ddv(), false);
        } else if (this.ina.dee()) {
            this.ikg.aab(this.ina.ddv(), true);
        } else if (this.ina.ded()) {
            this.ikg.afz(false);
        } else if (this.ina.ddz()) {
            this.ikg.afz(true);
        }
        if (SFAIConstants.cdyi && (this.ina.ddx() || this.ina.dee())) {
            this.cdxu = this.ina.ddv().createCopy();
        }
    }

    public boolean aac(SFVector3 sFVector3, boolean bl) {
        if (this.ina == null) {
            return false;
        }
        return this.ina.aac(sFVector3, bl);
    }

    public boolean czj() {
        return this.inc;
    }

    protected void czk() {
        this.inb = 0.0;
    }
}

