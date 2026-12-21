// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cke
extends ggh {
    private static float dHk = 2.0f;
    private boolean dHl;
    private double dHm = 0.0;
    private kfz dHn;

    public cke(lzi lzi2) {
        super(lzi2);
        this.hjQ = false;
        this.dHl = false;
    }

    @Override
    public void aeE() {
        if (this.hjO == null) {
            return;
        }
        if (this.hjO.en()) {
            return;
        }
        if (!this.aeT()) {
            return;
        }
        if (!this.WU.ctl().an(true)) {
            return;
        }
        this.end();
    }

    @Override
    public void aeF() {
        if (this.hjO instanceof cbk) {
            return;
        }
        this.dHl = true;
        this.end();
    }

    @Override
    public void z(SFGameTime sFGameTime) {
        double d2 = 0.0;
        if (this.dHm > 0.0) {
            d2 = sFGameTime.TotalTime - this.dHm;
        }
        this.dHm = sFGameTime.TotalTime;
        if (this.hjO != null) {
            this.aeE();
            this.hjO.k(d2, sFGameTime.TotalTime);
            this.hjO.i(this.hjP - sFGameTime.TotalTime);
        }
        super.z(sFGameTime);
    }

    @Override
    public void aeG() {
        if (this.WU.ctI()) {
            return;
        }
        if (this.WU.ctP()) {
            return;
        }
        if (this.WU.ctF()) {
            return;
        }
        if (this.WU.ctE()) {
            return;
        }
        if (this.hjO instanceof kpl) {
            return;
        }
        if (this.hjO instanceof kon) {
            return;
        }
        this.hjQ = true;
        this.end();
    }

    private SFAITactic$SFAITacticType aeH() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afD();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afE();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeX();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afH();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afp();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aff();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afj();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afh();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afi();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afs();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afv();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afr();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aft();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.k(this.dHn);
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afm();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afx();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afw();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afF();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afC();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afG();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aeI() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afD();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeP();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeX();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afH();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afp();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeS();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeR();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afk();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeQ();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afG();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aeJ() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afD();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afE();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeX();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afH();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afk();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeZ();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afx();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeY();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afG();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aeK() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afD();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afy();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeX();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afH();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afv();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afz();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afB();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afA();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aeL() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afD();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afE();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeX();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afH();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afa();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afk();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aeM() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afD();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afE();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aeX();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afH();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afe();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afl();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afg();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aeN() {
        float f2;
        if (this.hjO != null && this.WU.ctl().py() != null && (f2 = this.WU.ctl().pz()) < 7.5f) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_MELEE;
        }
        return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
    }

    private SFAITactic$SFAITacticType aeO() {
        if (this.hjO == null) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (this.WU.ctl().py() == null) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (!this.WU.ctX()) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (!(this.hjO instanceof ewl) && hpf.btR() < 0.1) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (this.hjO instanceof gsd) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_MELEE;
        }
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afm();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afF();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.afC();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    @Override
    protected SFAITactic$SFAITacticType vs() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        sFAITactic$SFAITacticType = this.WU.ctI() ? this.aeK() : (this.WU.ctP() ? this.aeL() : (this.WU.ctJ() ? this.aeJ() : (this.WU.ctF() ? this.aeN() : (this.WU.ctE() ? this.aeO() : (this.WU.ctN() ? this.aeI() : (this.WU.ctM() ? this.aeM() : this.aeH()))))));
        this.dHn = this.WU.ctl().py();
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aeP() {
        if (!this.WU.ctN()) {
            return null;
        }
        if (!this.WU.ctX() && hpf.btS() < 0.4f) {
            this.hjQ = true;
        }
        if (this.hjQ) {
            this.hjQ = false;
            this.WU.ctl().pv();
            if (hpf.btS() < 0.4f) {
                return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT;
            }
            return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType aeQ() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csW()) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if (this.hjO instanceof fji) {
            float f3 = 4.0f;
            if (this.WU.ctl().py().KO()) {
                f3 = 16.0f;
            }
            if (f2 < f3) {
                return SFAITactic$SFAITacticType.TACTIC_FRENZY_MELEE;
            }
        }
        return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType aeR() {
        if (!this.WU.ctN()) {
            return null;
        }
        if (!(this.hjO instanceof kg)) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.cts().bZF() < 0.1f) {
            return null;
        }
        if (this.WU.ctq().aRv() || this.WU.ctq().aRu() || this.WU.ctq().aRx()) {
            return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
        }
        SFVector3 sFVector3 = this.WU.ctl().pB();
        float f2 = Math.abs(sFVector3.y - this.WU.getPosition().y);
        float f3 = Math.abs(sFVector3.x - this.WU.getPosition().x);
        float f4 = Math.abs(sFVector3.z - this.WU.getPosition().z);
        if (f2 > dHk && f3 < dHk / 1.5f && f4 < dHk / 1.5f) {
            return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
        }
        float f5 = this.WU.ctl().pz();
        if (this.hjO.cpE() > 0 && this.hjO.cpF() < 1 && hpf.btS() < 0.3f) {
            return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
        }
        if (f5 < 4.0f) {
            return null;
        }
        if (f5 < 7.5f && hpf.btS() < 0.7f) {
            return null;
        }
        float f6 = 0.7f;
        if (f5 > 40.0f) {
            f6 -= 0.2f;
        }
        if (hpf.btS() < f6) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
    }

    private SFAITactic$SFAITacticType aeS() {
        if (!this.WU.ctN()) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.hjO instanceof fji && ((fji)this.hjO).cET) {
            if (hpf.btS() < 0.3f) {
                return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT;
            }
            return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE;
        }
        return null;
    }

    private boolean aeT() {
        if (this.WU.csW()) {
            return true;
        }
        if (this.WU.csY()) {
            return true;
        }
        return this.WU.csM();
    }

    private boolean aeU() {
        if (this.WU.ctl().py() == null) {
            return false;
        }
        return this.WU.ctl().py().cae();
    }

    private boolean aeV() {
        if (this.WU.ctl().py() == null) {
            return false;
        }
        return this.WU.ctl().py().cad() || this.WU.ctl().py().caf() || this.WU.ctl().py().cag();
    }

    private boolean aeW() {
        if (this.hjO == null) {
            return false;
        }
        return this.hjO.en();
    }

    private SFAITactic$SFAITacticType aeX() {
        if (!this.dHl) {
            return null;
        }
        this.dHl = false;
        if (this.WU.cti() == null) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_COMMAND;
    }

    private SFAITactic$SFAITacticType aeY() {
        if (this.WU.ayQ()) {
            return null;
        }
        if (!this.WU.csW()) {
            return null;
        }
        if (!(this.hjO instanceof kg)) {
            return null;
        }
        if (this.WU.cts().bZF() < 0.1f) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.ctl().pz() > 4.0f) {
            return null;
        }
        if (this.WU.ctl().b(this.WU.getPosition(), 7.5f, false)) {
            return null;
        }
        if (hpf.btR() > 0.4) {
            return null;
        }
        this.WU.ao(15.0);
        return SFAITactic$SFAITacticType.TACTIC_DUEL_MELEE;
    }

    private SFAITactic$SFAITacticType aeZ() {
        if (this.WU.ayQ()) {
            return null;
        }
        if (!(this.hjO instanceof kg) && !(this.hjO instanceof eci)) {
            return null;
        }
        if (this.WU.cts().bZF() < 0.1f) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.ctl().py().KO()) {
            return null;
        }
        if (this.WU.ctl().b(this.WU.ctl().pB(), 7.5f, false)) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if (f2 < 4.0f) {
            return null;
        }
        double d2 = 0.3;
        if (f2 > 7.5f) {
            if (f2 < 40.0f) {
                d2 += 0.2;
            }
            if (this.hjO.cpE() >= 1) {
                d2 += 0.3;
            }
        }
        if (hpf.btR() > d2) {
            return null;
        }
        this.WU.ao(12.0);
        return SFAITactic$SFAITacticType.TACTIC_DUEL_MAGIC;
    }

    private SFAITactic$SFAITacticType afa() {
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csU()) {
            return null;
        }
        if (this.hjO == null) {
            return null;
        }
        if (this.hjO instanceof frk) {
            return null;
        }
        if (this.WU.ctl().c(this.WU.getPosition(), 4.0f) > 0) {
            return null;
        }
        if (this.WU.cts().bZF() < 0.1f || this.WU.cts().bZF() > 0.9f) {
            return null;
        }
        if (this.hjO instanceof kpl && hpf.btR() > 0.4) {
            return SFAITactic$SFAITacticType.TACTIC_PROTECTED_IDLE;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.hjO instanceof ewu && hpf.btR() > 0.9) {
            return SFAITactic$SFAITacticType.TACTIC_PROTECTED_IDLE;
        }
        if (this.hjO.cpE() < 1) {
            return null;
        }
        if (hpf.btR() > 0.2) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_PROTECTED_IDLE;
    }

    private SFAITactic$SFAITacticType afb() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csW()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType afc() {
        if (hpf.iuf) {
            return SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afd() {
        if (!this.WU.ctl().pO()) {
            return null;
        }
        kfz kfz2 = this.WU.ctl().pK();
        if (kfz2 == null && hpf.btR() > 0.75) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        if (this.WU.ctl().f(kfz2) > 16.0f) {
            return null;
        }
        this.WU.ctl().d(kfz2);
        return SFAITactic$SFAITacticType.TACTIC_FOLLOW;
    }

    private SFAITactic$SFAITacticType afe() {
        if (this.WU.ayQ()) {
            return null;
        }
        if (!this.WU.ctD()) {
            return null;
        }
        if (!this.WU.ctl().a(this.WU.getPosition(), 30.0f, false)) {
            return null;
        }
        if (!(this.hjO instanceof kg)) {
            return null;
        }
        if (hpf.btS() > 0.2f) {
            return null;
        }
        this.WU.ao(20.0);
        return SFAITactic$SFAITacticType.TACTIC_DEMON_SPECIAL;
    }

    private SFAITactic$SFAITacticType aff() {
        if (!this.WU.csW()) {
            return null;
        }
        Collection collection = this.WU.ctl().a(this.WU.getPosition(), 4.0f, false, null);
        if (collection.size() < 3) {
            return null;
        }
        float f2 = 0.4f;
        if (this.hjO instanceof cdt) {
            f2 = 0.9f;
        }
        if (hpf.btS() >= f2) {
            return null;
        }
        kfz[] kfzArray = collection.toArray(new kfz[collection.size()]);
        this.WU.ctl().d(kfzArray[hpf.zV(kfzArray.length)]);
        return SFAITactic$SFAITacticType.TACTIC_FRENZY_MELEE;
    }

    private SFAITactic$SFAITacticType afg() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csM()) {
            return null;
        }
        if (this.hjO == null) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if (f2 > 100.0f) {
            return null;
        }
        float f3 = 0.1f;
        if (f2 > 7.5f) {
            f3 += 0.1f;
        }
        if (this.hjO instanceof ewu) {
            f3 += 0.4f;
        } else if (this.hjO instanceof hoe) {
            f3 += 0.65f;
        }
        if (hpf.btS() >= f3) {
            return null;
        }
        if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG) {
            return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG;
        }
        if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_SHORT) {
            if (f2 < 25.0f) {
                return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_SHORT;
            }
            return null;
        }
        boolean bl2 = this.WU.csV();
        boolean bl3 = this.WU.csT();
        if (f2 < 25.0f && bl2 && (!bl3 || hpf.btS() > 0.4f)) {
            return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_SHORT;
        }
        if (bl3) {
            return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG;
        }
        return null;
    }

    private SFAITactic$SFAITacticType k(kfz kfz2) {
        if (this.hjO == null) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (kfz2 != this.WU.ctl().py()) {
            return null;
        }
        float f2 = this.hjO.cpF();
        if ((f2 /= 2.5f) > 1.0f) {
            f2 = 1.0f;
        }
        if (hpf.btS() >= f2) {
            return null;
        }
        float f3 = this.WU.ctl().pz();
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (this.WU.csW() && this.hjO != null) {
            if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
            }
            if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
            }
        }
        float f4 = 4.0f;
        if (this.WU.ctl().py().KO()) {
            f4 = 7.5f;
        }
        if (this.WU.csY() && this.hjO != null && f3 > f4) {
            if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_RANGE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_RANGE;
            }
            if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE;
            }
        }
        if (this.WU.csM() && this.hjO != null && f3 > f4) {
            if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC && this.WU.csT()) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
            }
            if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC && this.WU.csV()) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
            }
            if (this.hjO.cpK() == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC && this.WU.csT()) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC;
            }
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType afh() {
        if (!this.WU.ctH()) {
            return null;
        }
        if (this.WU.ayQ()) {
            return null;
        }
        if (hpf.btS() < 0.65f) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.ctl().pz() > 16.0f) {
            return null;
        }
        this.WU.a(lut.lyN, this.WU.getPosition());
        this.WU.ao(4.0);
        return null;
    }

    private SFAITactic$SFAITacticType afi() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.hjO == null) {
            return null;
        }
        if (this.hjO.cpE() < 5) {
            return null;
        }
        if (this.WU.ctl().a(this.WU.getPosition(), 4.0f, false)) {
            return null;
        }
        if (this.aeU()) {
            return null;
        }
        float f2 = Math.abs(this.WU.ctl().pB().y - this.WU.getPosition().y);
        if (f2 < dHk) {
            return null;
        }
        float f3 = this.hjO.cpE();
        if ((double)(f3 -= 1.0f) > 10.0) {
            f3 = 10.0f;
        }
        f3 = (10.0f - f3) / 20.0f;
        float f4 = 0.5f + 0.5f * f3 * (1.0f + this.WU.cts().bZF());
        if (this.hjO instanceof ejc) {
            f4 *= f4;
        }
        if (hpf.btS() < f4) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FIND_COVER;
    }

    private SFAITactic$SFAITacticType afj() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        float f3 = 0.7f;
        if (this.WU.ctl().py().KO()) {
            f3 = 0.85f;
        }
        if (this.WU.csM() && (this.hjO instanceof kg || this.hjO instanceof jvw) && hpf.btS() > f3) {
            return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
        }
        if (f2 < 4.0f) {
            return null;
        }
        if ((this.hjO instanceof eci || this.hjO instanceof gob || this.hjO instanceof kgl) && hpf.btS() > f3) {
            return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afk() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (hpf.btS() > 0.25f) {
            return null;
        }
        if (!(this.hjO instanceof kg)) {
            return null;
        }
        if (this.WU.ctl().pz() < 4.0f) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
    }

    private SFAITactic$SFAITacticType afl() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!(this.hjO instanceof kg)) {
            return null;
        }
        if (this.WU.ctq().aRv() || this.WU.ctq().aRu() || this.WU.ctq().aRx()) {
            return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afm() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType;
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.csY()) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE;
        } else if (this.WU.csM() && this.WU.csT()) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC;
        } else {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if (f2 > 40.0f) {
            return null;
        }
        if (f2 < 4.0f) {
            return null;
        }
        if (this.WU.ctl().py().KO() && f2 < 16.0f) {
            return null;
        }
        SFVector3 sFVector3 = this.WU.ctl().pB();
        if ((f2 < 7.5f || f2 > 25.0f) && (double)hpf.btS() > 0.8) {
            return null;
        }
        if (this.hjO instanceof kgl && (double)hpf.btS() > 0.7) {
            return null;
        }
        if (!this.WU.dh(sFVector3) && (double)hpf.btS() > 0.6) {
            return sFAITactic$SFAITacticType;
        }
        if ((this.WU.ctl().py().KO() || this.WU.ctl().py().bZX()) && (double)hpf.btS() > 0.7) {
            return sFAITactic$SFAITacticType;
        }
        float f3 = Math.abs(sFVector3.y - this.WU.getPosition().y);
        if (f3 > dHk && (double)hpf.btS() > 0.7) {
            return sFAITactic$SFAITacticType;
        }
        float f4 = 0.5f + 0.5f * this.WU.cts().bZF();
        if (hpf.btS() < f4) {
            return null;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType afn() {
        if (this.WU.ctQ()) {
            return null;
        }
        if (hpf.btR() < 0.9) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_GO_HOME;
    }

    private SFAITactic$SFAITacticType afo() {
        if (this.hjO instanceof kpl) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        if (this.hjO instanceof bvl) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        if (hpf.btR() > 0.75) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afp() {
        if (!this.WU.cty()) {
            return null;
        }
        if (!this.WU.ctd()) {
            return null;
        }
        this.WU.cuf();
        if (this.WU.ctl().pJ()) {
            return null;
        }
        if (hpf.btR() < 0.9) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_DANCE;
    }

    private SFAITactic$SFAITacticType afq() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.ctl().py().bZS()) {
            return null;
        }
        if (this.WU.csM() && this.WU.csN()) {
            return SFAITactic$SFAITacticType.TACTIC_ANTITANK_MAGIC;
        }
        if (this.WU.csY() && this.WU.csZ()) {
            return SFAITactic$SFAITacticType.TACTIC_ANTITANK_RANGE;
        }
        if (this.WU.csW() && this.WU.csX()) {
            if (this.WU.ctl().py().bZY()) {
                return SFAITactic$SFAITacticType.TACTIC_ANTITANK_COWARD_MELEE;
            }
            return SFAITactic$SFAITacticType.TACTIC_ANTITANK_MELEE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afr() {
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csO()) {
            return null;
        }
        if (!this.WU.ctl().an(true)) {
            return null;
        }
        if (!this.WU.ctl().pO()) {
            return null;
        }
        if (this.WU.ctl().pM()) {
            return null;
        }
        if (hpf.btS() > this.WU.cts().bZK()) {
            return null;
        }
        float f2 = 0.1f;
        if (!this.aeW()) {
            f2 += 0.5f;
        }
        if (hpf.btS() > f2) {
            return null;
        }
        this.WU.ctl().pL();
        return SFAITactic$SFAITacticType.TACTIC_BUFF_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType afs() {
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csP()) {
            return null;
        }
        if (this.hjO instanceof aag) {
            return null;
        }
        if (!this.WU.ctl().an(true)) {
            return null;
        }
        if (hpf.btS() > this.WU.cts().bZK()) {
            return null;
        }
        if ((double)this.WU.cts().bZF() < 0.1) {
            return null;
        }
        float f2 = 0.05f;
        if (!this.aeW()) {
            f2 += 0.6f;
        }
        if (hpf.btS() > f2) {
            return null;
        }
        this.WU.ctl().pv();
        return SFAITactic$SFAITacticType.TACTIC_BUFF_SELF_MAGIC;
    }

    private SFAITactic$SFAITacticType aft() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csQ()) {
            return null;
        }
        if (hpf.btS() > this.WU.cts().bZK()) {
            return null;
        }
        if (this.WU.ctl().py().KO()) {
            return null;
        }
        if ((double)this.WU.cts().bZF() < 0.1) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if (f2 < 4.0f) {
            return null;
        }
        float f3 = 0.05f;
        if (!this.aeW()) {
            f3 += 0.6f;
        }
        if (hpf.btS() > f3) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_DEBUFF_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType afu() {
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csR()) {
            return null;
        }
        if (!this.WU.ctl().pO()) {
            return null;
        }
        if (!this.WU.ctl().an(false)) {
            return null;
        }
        if (hpf.btS() > this.WU.cts().bZK()) {
            return null;
        }
        float f2 = 0.9f + 0.1f * this.WU.ctl().pN();
        if (hpf.btS() < f2) {
            return null;
        }
        this.WU.ctl().pL();
        return SFAITactic$SFAITacticType.TACTIC_HEAL_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType afv() {
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csS()) {
            return null;
        }
        if (this.hjO == null) {
            return null;
        }
        if (hpf.btS() > this.WU.cts().bZK()) {
            return null;
        }
        if (this.hjO instanceof aag) {
            return null;
        }
        float f2 = 0.75f;
        if (this.WU.ctl().py() != null) {
            if (this.WU.ctl().py().KO()) {
                if (this.WU.ctl().pz() < 16.0f) {
                    return null;
                }
            } else if (this.hjO.cpE() > 0 && this.WU.ctl().pz() > 4.0f && !this.WU.csT() && !this.WU.csV()) {
                f2 = 0.55f;
            }
        }
        float f3 = f2 + 0.25f * this.WU.cts().bZF();
        if ((double)this.WU.cts().bZF() < 0.1) {
            return null;
        }
        if (hpf.btS() < f3) {
            return null;
        }
        this.WU.ctl().pv();
        return SFAITactic$SFAITacticType.TACTIC_HEAL_SELF_MAGIC;
    }

    private SFAITactic$SFAITacticType afw() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csT()) {
            return null;
        }
        if (hpf.btS() > this.WU.cts().bZK()) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        SFVector3 sFVector3 = this.WU.ctl().pB();
        float f3 = Math.abs(sFVector3.y - this.WU.getPosition().y);
        if (f3 > dHk && (double)hpf.btS() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f2 < 7.5f) {
            return null;
        }
        if ((this.WU.ctl().py().bZX() || this.WU.ctl().py().KO()) && (double)hpf.btS() > 0.7) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (!this.WU.dh(sFVector3) && (double)hpf.btS() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f2 > 16.0f && (double)hpf.btS() > 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if ((double)hpf.btS() < 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afx() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csM()) {
            return null;
        }
        if (!this.WU.csV()) {
            return null;
        }
        if (hpf.btS() > this.WU.cts().bZK()) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if (f2 > 40.0f) {
            return null;
        }
        if (!this.WU.dh(this.WU.ctl().pB()) && (double)hpf.btS() > 0.5) {
            return null;
        }
        float f3 = 4.0f;
        if (this.WU.ctl().py().KO()) {
            f3 = 7.5f;
        }
        if (f2 < f3) {
            return null;
        }
        if ((this.WU.ctl().py().bZX() || this.WU.ctl().py().KO()) && (double)hpf.btS() > 0.7) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if ((double)hpf.btS() > 0.5) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afy() {
        if (!this.WU.ctX()) {
            this.WU.v("Ghost teleport from edge of radius!", false);
        }
        return null;
    }

    private SFAITactic$SFAITacticType afz() {
        if (this.hjO == null) {
            return null;
        }
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.hjO instanceof ewu) {
            return null;
        }
        if (this.WU.cts().bZF() < 0.1f) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if ((f2 < 40.0f || (double)hpf.btS() > 0.8) && f2 > 4.0f) {
            return null;
        }
        if (this.hjO.cpE() < 1 && (double)hpf.btS() > 0.85) {
            return null;
        }
        float f3 = 0.4f + 0.35f * this.WU.cts().bZF();
        if (hpf.btS() < f3) {
            return null;
        }
        this.WU.v("Ghost teleport trick!", false);
        return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
    }

    private SFAITactic$SFAITacticType afA() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csW()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType afB() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csM()) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        if (f2 < 4.0f) {
            return null;
        }
        boolean bl2 = this.WU.csV();
        boolean bl3 = this.WU.csT();
        if (bl2 && !bl3) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if (bl3 && !bl2) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f2 < 7.5f) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if (f2 > 25.0f) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f2 < 16.0f && (double)hpf.btS() > 0.6) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if ((double)hpf.btS() > 0.5) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType afC() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csW()) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        SFVector3 sFVector3 = this.WU.ctl().pB();
        float f3 = Math.abs(sFVector3.y - this.WU.getPosition().y);
        float f4 = Math.abs(sFVector3.x - this.WU.getPosition().x);
        float f5 = Math.abs(sFVector3.z - this.WU.getPosition().z);
        if (f3 > dHk && f4 < dHk / 1.5f && f5 < dHk / 1.5f) {
            return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
        }
        if (!this.WU.csM() && !this.WU.csY() && f2 > 4.0f) {
            if (!this.WU.dh(sFVector3) && hpf.btS() > 0.2f) {
                return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
            }
            if (this.WU.ctq().aRv() && hpf.btS() > 0.2f) {
                return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
            }
        }
        if (this.WU.ctL()) {
            if (f2 < 4.0f && this.hjO instanceof kg && hpf.btS() > 0.8f) {
                return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
            }
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        if (!this.WU.di(sFVector3) && hpf.btS() > 0.8f) {
            return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
        }
        if (f2 < 4.0f && this.hjO instanceof kg && hpf.btS() > 0.7f && this.WU.ctl().b(this.WU.getPosition(), 4.0f, false)) {
            return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
        }
        if ((this.WU.ctl().py().KO() || this.WU.ctl().py().bZX()) && (double)hpf.btS() > 0.8) {
            return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
        }
        if (f2 > 7.5f) {
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        if (!this.aeU()) {
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        float f6 = 0.4f + 0.5f * this.WU.cts().bZF();
        if (this.hjO instanceof jvw) {
            f6 -= 0.2f;
        }
        if (hpf.btS() < f6) {
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType afD() {
        if (!this.WU.ctY()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLEESPAWN;
    }

    private SFAITactic$SFAITacticType afE() {
        if (!this.WU.ctX()) {
            this.hjQ = true;
            this.WU.ctA();
            if (this.WU.ctp() >= 3) {
                this.WU.v("Panic mode from edge of radius 3 times in a row!", true);
                this.WU.ctb();
            }
        } else {
            this.WU.ctb();
        }
        if (this.hjQ) {
            this.hjQ = false;
            this.WU.ctl().pv();
            return SFAITactic$SFAITacticType.TACTIC_PANIC;
        }
        if (!this.WU.EL()) {
            return null;
        }
        if (this.hjO instanceof kpl) {
            return null;
        }
        float f2 = (float)Math.sqrt(this.WU.cts().bZE() / 700.0f);
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f3 = (float)Math.sqrt(this.WU.cts().bZF());
        float f4 = 0.5f + 0.5f * f2 + 0.5f * f3;
        float f5 = hpf.btS();
        if (f5 < f4) {
            return null;
        }
        if (!this.WU.ctl().a(this.WU.getPosition(), 7.5f, false)) {
            return null;
        }
        this.WU.ctl().pv();
        return SFAITactic$SFAITacticType.TACTIC_PANIC;
    }

    private SFAITactic$SFAITacticType afF() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csY()) {
            return null;
        }
        SFVector3 sFVector3 = this.WU.ctl().pB();
        if (sFVector3 == null) {
            return null;
        }
        float f2 = this.WU.ctl().pz();
        float f3 = Math.abs(sFVector3.y - this.WU.getPosition().y);
        if (f3 > dHk && (double)hpf.btS() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        float f4 = 4.0f;
        if (this.WU.ctl().py().KO()) {
            f4 = 7.5f;
        }
        if (f2 < f4) {
            return null;
        }
        if ((this.WU.ctl().py().bZX() || this.WU.ctl().py().KO()) && (double)hpf.btS() > 0.6) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        if (!this.WU.dh(sFVector3) && (double)hpf.btS() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        if (f2 > 16.0f && (double)hpf.btS() > 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        if ((double)hpf.btS() < 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afG() {
        if (this.hjO == null) {
            return null;
        }
        if (!this.WU.dh(this.WU.getPosition())) {
            return null;
        }
        if (this.hjO instanceof kg) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        if (this.hjO instanceof jvw) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        if (this.hjO instanceof eci) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        if (this.hjO instanceof gob) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        return null;
    }

    private SFAITactic$SFAITacticType afH() {
        if (!this.WU.cta()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_LEVEL_UP;
    }
}

