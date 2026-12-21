// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;

public class kru
extends ggh {
    public kru(lzi lzi2) {
        super(lzi2);
    }

    @Override
    protected SFAITactic$SFAITacticType vs() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.cfH();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.cfG();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.cfJ();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.cfI();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.cfL();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.cfK();
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType cfG() {
        if (!this.WU.ctC()) {
            return null;
        }
        if (!(this.hjO instanceof kpp)) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.ctl().pA()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYDIVE;
    }

    private SFAITactic$SFAITacticType cfH() {
        if (!this.WU.ctC()) {
            return null;
        }
        if (!(this.hjO instanceof ebs)) {
            return null;
        }
        if (this.WU.cts().bZF() < 0.1f) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.ctl().pA()) {
            return null;
        }
        if (this.WU.ctl().pz() > 200.0f) {
            return null;
        }
        if (this.WU.ctl().ao(85.0f)) {
            return null;
        }
        double d2 = 0.2;
        if (this.WU.ctl().ao(150.0f)) {
            d2 = 0.4;
        }
        if (hpf.btR() > d2) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_DOWN;
    }

    private SFAITactic$SFAITacticType cfI() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.hjO instanceof hjp) {
            return null;
        }
        if (this.hjO instanceof lpr) {
            return null;
        }
        if (this.hjO instanceof kpp) {
            return null;
        }
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csT()) {
            return null;
        }
        if (this.hjO instanceof ebs && hpf.btR() < 0.4) {
            return null;
        }
        if (this.hjO == null) {
            return null;
        }
        if (hpf.btR() < 0.1) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYATTACK;
    }

    private SFAITactic$SFAITacticType cfJ() {
        if (this.WU.ctC()) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csV()) {
            return null;
        }
        if (!(this.hjO instanceof ebs)) {
            return null;
        }
        if (this.WU.ctl().pA()) {
            return null;
        }
        if (this.WU.ctl().py().bZS()) {
            return null;
        }
        if (this.WU.ctl().pz() > 200.0f) {
            return null;
        }
        if (hpf.btR() < 0.7) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLYSTOP;
    }

    private SFAITactic$SFAITacticType cfK() {
        return SFAITactic$SFAITacticType.TACTIC_FLYRANDOM;
    }

    private SFAITactic$SFAITacticType cfL() {
        if (this.hjO instanceof kpp) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.hjO instanceof lpr) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.hjO instanceof bex) {
            return null;
        }
        if (this.hjO instanceof hjp) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.hjO instanceof lpr) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (this.hjO == null) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        if (hpf.btR() > 0.6) {
            return SFAITactic$SFAITacticType.TACTIC_FLYSPIRAL_UP;
        }
        return null;
    }
}

