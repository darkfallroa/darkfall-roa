// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;

public class bdh
extends bdf {
    public bdh(SFAIMonster sFAIMonster) {
        super(sFAIMonster);
    }

    private SFAITactic$SFAITacticType umy() {
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.umx();
        if (sFAIMonsterTarget != null) {
            this.ikg.cte().aam(sFAIMonsterTarget);
        }
        return SFAITactic$SFAITacticType.TACTIC_PET_HOVER;
    }

    @Override
    protected SFAITactic$SFAITacticType czc() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (this.ikg.umw()) {
            return this.umy();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czp();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czr();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czt();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czs();
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType czo() {
        if (!this.ikg.cuc()) {
            return null;
        }
        if (!(this.ina instanceof bec)) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.cte().cxw()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYDIVE;
    }

    private SFAITactic$SFAITacticType czp() {
        if (!this.ikg.cuc()) {
            return null;
        }
        if (!(this.ina instanceof bdz)) {
            return null;
        }
        if (this.ikg.ctq().doi() < 0.1f) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.cte().cxw()) {
            return null;
        }
        if (this.ikg.cte().cxv() > 200.0f) {
            return null;
        }
        if (this.ikg.cte().aee(85.0f)) {
            return null;
        }
        double d = 0.2;
        if (this.ikg.cte().aee(150.0f)) {
            d = 0.4;
        }
        if (SFAIConstants.dkv() > d) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_DOWN;
    }

    private SFAITactic$SFAITacticType czq() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ina instanceof bee) {
            return null;
        }
        if (this.ina instanceof bea) {
            return null;
        }
        if (this.ina instanceof bec) {
            return null;
        }
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csg()) {
            return null;
        }
        if (this.ina instanceof bdz && SFAIConstants.dkv() < 0.4) {
            return null;
        }
        if (this.ina == null) {
            return null;
        }
        if (SFAIConstants.dkv() < 0.1) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYATTACK;
    }

    private SFAITactic$SFAITacticType czr() {
        if (this.ikg.cuc()) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csi()) {
            return null;
        }
        if (!(this.ina instanceof bdz)) {
            return null;
        }
        if (this.ikg.cte().cxw()) {
            return null;
        }
        if (this.ikg.cte().cxu().dow()) {
            return null;
        }
        if (this.ikg.cte().cxv() > 200.0f) {
            return null;
        }
        if (SFAIConstants.dkv() < 0.7) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYSTOP;
    }

    private SFAITactic$SFAITacticType czs() {
        return SFAITactic$SFAITacticType.TACTIC_FLYRANDOM;
    }

    private SFAITactic$SFAITacticType czt() {
        if (this.ina instanceof bec) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.ina instanceof bea) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.ina instanceof bed) {
            return null;
        }
        if (this.ina instanceof bee) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.ina instanceof bea) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.ina == null) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (SFAIConstants.dkv() > 0.6) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        return null;
    }
}

