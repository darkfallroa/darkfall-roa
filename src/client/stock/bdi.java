// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIDiggerIdleTactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bdi
extends bdf {
    private static float ind = 2.0f;
    private double chrz = 0.0;
    private double chsa = 0.0;
    private boolean ine;
    private double inf = 0.0;
    private SFAIMonsterTarget ing;
    private double cisn = 0.0;
    private double clok = 0.0;
    private static final float chue = 22.0f;
    private static final float chuf = 0.7f;

    public bdi(SFAIMonster sFAIMonster) {
        super(sFAIMonster);
        this.inc = false;
        this.ine = false;
    }

    @Override
    public void czg() {
        if (this.ina == null) {
            return;
        }
        if (this.ina.ddy()) {
            return;
        }
        if (!this.dag()) {
            return;
        }
        if (!this.ikg.cte().agl(true)) {
            return;
        }
        this.czk();
    }

    @Override
    public void cze() {
        if (this.ina instanceof bdp) {
            return;
        }
        this.ine = true;
        this.czk();
    }

    @Override
    public void aay(SFGameTime sFGameTime) {
        double d = 0.0;
        if (this.inf > 0.0) {
            d = sFGameTime.TotalTime - this.inf;
        }
        this.inf = sFGameTime.TotalTime;
        this.aky(sFGameTime.TotalTime);
        if (this.ina != null) {
            this.czg();
            this.ina.aad(d, sFGameTime.TotalTime);
            this.ina.abs(this.inb - sFGameTime.TotalTime);
        }
        super.aay(sFGameTime);
    }

    @Override
    public void czh() {
        if (this.ikg.umw()) {
            return;
        }
        if (this.ikg.cuj()) {
            return;
        }
        if (this.ikg.cuq()) {
            return;
        }
        if (this.ikg.cug()) {
            return;
        }
        if (this.ikg.cuf()) {
            return;
        }
        if (this.ikg.cue()) {
            return;
        }
        this.ikg.aae("I'm fucking stuck!", false);
    }

    @Override
    public void czf() {
        if (this.ikg.cuj()) {
            return;
        }
        if (this.ikg.cuq()) {
            return;
        }
        if (this.ikg.cug()) {
            return;
        }
        if (this.ikg.cuf()) {
            return;
        }
        if (this.ina instanceof bep) {
            return;
        }
        if (this.ina instanceof beu) {
            return;
        }
        this.inc = true;
        this.czk();
    }

    private SFAITactic$SFAITacticType czu() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbr();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dak();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dap();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.das();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daw();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dau();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dav();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.vii();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbf();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbi();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbe();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbh();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbg();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aat(this.ing);
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daz();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbk();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbj();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbs();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbp();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbt();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dba();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType czv() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dac();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dak();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dap();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbc();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daf();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dae();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dax();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dad();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbt();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dba();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType czw() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbr();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dak();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dap();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dax();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dam();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbk();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dal();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dao();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbt();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dba();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType czx() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbl();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dak();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dap();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbi();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbm();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbo();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dba();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType czy() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbr();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dak();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dap();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dan();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dax();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dao();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dba();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType czz() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbr();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dak();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dap();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbd();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dar();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.wgu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.wgv();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.day();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dat();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dao();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbb();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daq();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dba();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType umy() {
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.umx();
        if (sFAIMonsterTarget != null) {
            SFAITactic$SFAITacticType sFAITactic$SFAITacticType;
            if (this.ikg.vio() && (sFAITactic$SFAITacticType = this.abf(sFAIMonsterTarget)) != null) {
                return sFAITactic$SFAITacticType;
            }
            this.ikg.cte().aam(sFAIMonsterTarget);
        }
        return SFAITactic$SFAITacticType.TACTIC_PET_FOLLOW;
    }

    private SFAITactic$SFAITacticType abf(SFAIMonsterTarget sFAIMonsterTarget) {
        if (this.ikg.vip() && sFAIMonsterTarget.doi() < 0.7f && this.ikg.crz()) {
            this.ikg.cte().aam(sFAIMonsterTarget);
            return SFAITactic$SFAITacticType.TACTIC_HEAL_RANGE_MAGIC;
        }
        SFAIMonsterTarget sFAIMonsterTarget2 = this.ikg.cte().cxu();
        if (sFAIMonsterTarget2 != null && sFAIMonsterTarget2 != sFAIMonsterTarget && this.ikg.cte().aar(sFAIMonsterTarget2) && sFAIMonsterTarget2.doi() > 0.0f && this.ikg.cte().cxv() <= 22.0f && this.ikg.csj()) {
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType daa() {
        float f;
        if (this.ina != null && this.ikg.cte().cxu() != null && (f = this.ikg.cte().cxv()) < 7.5f) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_MELEE;
        }
        return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
    }

    private SFAITactic$SFAITacticType dab() {
        if (this.ina == null) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (this.ikg.cte().cxu() == null) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (!this.ikg.cuy()) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (!(this.ina instanceof bdu) && SFAIConstants.dkv() < 0.1) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        if (this.ina instanceof SFAIDiggerIdleTactic) {
            return SFAITactic$SFAITacticType.TACTIC_DIGGER_MELEE;
        }
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.daz();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbs();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbp();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_DIGGER_IDLE;
        }
        return sFAITactic$SFAITacticType;
    }

    @Override
    protected SFAITactic$SFAITacticType czc() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (this.ikg.ukq()) {
            this.inc = false;
            this.ine = false;
            this.ing = this.ikg.cte().cxu();
            return SFAITactic$SFAITacticType.TACTIC_STROLL;
        }
        sFAITactic$SFAITacticType = this.ikg.umw() ? this.umy() : (this.ikg.cuj() ? this.czx() : (this.ikg.cuq() ? this.czy() : (this.ikg.cuk() ? this.czw() : (this.ikg.cug() ? this.daa() : (this.ikg.cuf() ? this.dab() : (this.ikg.cuo() ? this.czv() : (this.ikg.cun() ? this.czz() : this.czu())))))));
        this.ing = this.ikg.cte().cxu();
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType dac() {
        if (!this.ikg.cuo()) {
            return null;
        }
        if (!this.ikg.cuy() && SFAIConstants.dkw() < 0.4f) {
            this.inc = true;
        }
        if (this.inc) {
            this.inc = false;
            this.ikg.cte().cxt();
            if (SFAIConstants.dkw() < 0.4f) {
                return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT;
            }
            return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dad() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.csj()) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if (this.ina instanceof bev) {
            float f2 = 4.0f;
            if (this.ikg.cte().cxu().dpe()) {
                f2 = 16.0f;
            }
            if (f < f2) {
                return SFAITactic$SFAITacticType.TACTIC_FRENZY_MELEE;
            }
        }
        return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType dae() {
        if (!this.ikg.cuo()) {
            return null;
        }
        if (!(this.ina instanceof bdo)) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.ctq().doi() < 0.1f) {
            return null;
        }
        if (this.ikg.ctl().cys() || this.ikg.ctl().cyr() || this.ikg.ctl().cyu()) {
            return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
        }
        SFVector3 sFVector3 = this.ikg.cte().cbw();
        float f = Math.abs(sFVector3.y - this.ikg.getPosition().y);
        float f2 = Math.abs(sFVector3.x - this.ikg.getPosition().x);
        float f3 = Math.abs(sFVector3.z - this.ikg.getPosition().z);
        if (f > ind && f2 < ind / 1.5f && f3 < ind / 1.5f) {
            return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
        }
        float f4 = this.ikg.cte().cxv();
        if (this.ina.dei() > 0 && this.ina.czd() < 1 && SFAIConstants.dkw() < 0.3f) {
            return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
        }
        if (f4 < 4.0f) {
            return null;
        }
        if (f4 < 7.5f && SFAIConstants.dkw() < 0.7f) {
            return null;
        }
        float f5 = 0.7f;
        if (f4 > 40.0f) {
            f5 -= 0.2f;
        }
        if (SFAIConstants.dkw() < f5) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SHADE_TELEPORT;
    }

    private SFAITactic$SFAITacticType daf() {
        if (!this.ikg.cuo()) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ina instanceof bev && ((bev)this.ina).isc) {
            if (SFAIConstants.dkw() < 0.3f) {
                return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT;
            }
            return SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE;
        }
        return null;
    }

    private void aky(double d) {
        this.chsa = d;
        if (!SFAIConstants.chsc) {
            this.chrz = 0.0;
            return;
        }
        if (this.ikg.cte().cxu() == null) {
            this.chrz = 0.0;
            return;
        }
        if (this.ikg.cte().cxu().dpe()) {
            this.chrz = 0.0;
            return;
        }
        bdb bdb2 = this.ikg.ctl();
        if (bdb2 == null) {
            this.chrz = 0.0;
            return;
        }
        if (!bdb2.cys() && !bdb2.cyr()) {
            this.chrz = 0.0;
            return;
        }
        if (this.chrz == 0.0) {
            this.chrz = d;
        }
    }

    private boolean vih() {
        if (!SFAIConstants.chsc) {
            return false;
        }
        if (this.chrz == 0.0) {
            return false;
        }
        return this.chsa - this.chrz >= (double)SFAIConstants.chsd;
    }

    private SFAITactic$SFAITacticType vii() {
        if (!this.vih()) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.csl()) {
            return null;
        }
        if (this.ikg.crz()) {
            return null;
        }
        this.ikg.cte().vig();
        this.chrz = 0.0;
        return SFAITactic$SFAITacticType.TACTIC_GO_HOME;
    }

    private boolean dag() {
        if (this.ikg.csj()) {
            return true;
        }
        if (this.ikg.csl()) {
            return true;
        }
        return this.ikg.crz();
    }

    private boolean dah() {
        if (this.ikg.cte().cxu() == null) {
            return false;
        }
        return this.ikg.cte().cxu().dpo();
    }

    private boolean dai() {
        if (this.ikg.cte().cxu() == null) {
            return false;
        }
        return this.ikg.cte().cxu().dpn() || this.ikg.cte().cxu().dpp() || this.ikg.cte().cxu().dpq();
    }

    private boolean daj() {
        if (this.ina == null) {
            return false;
        }
        return this.ina.ddy();
    }

    private SFAITactic$SFAITacticType dak() {
        if (!this.ine) {
            return null;
        }
        this.ine = false;
        if (this.ikg.csz() == null) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_COMMAND;
    }

    private SFAITactic$SFAITacticType dal() {
        if (this.ikg.cva()) {
            return null;
        }
        if (!this.ikg.csj()) {
            return null;
        }
        if (!(this.ina instanceof bdo)) {
            return null;
        }
        if (this.ikg.ctq().doi() < 0.1f) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.cte().cxv() > 4.0f) {
            return null;
        }
        if (this.ikg.cte().aab(this.ikg.getPosition(), 7.5f, false)) {
            return null;
        }
        if (SFAIConstants.dkv() > 0.4) {
            return null;
        }
        this.ikg.abh(15.0);
        return SFAITactic$SFAITacticType.TACTIC_DUEL_MELEE;
    }

    private SFAITactic$SFAITacticType dam() {
        if (this.ikg.cva()) {
            return null;
        }
        if (!(this.ina instanceof bdo) && !(this.ina instanceof ben)) {
            return null;
        }
        if (this.ikg.ctq().doi() < 0.1f) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.cte().cxu().dpe()) {
            return null;
        }
        if (this.ikg.cte().aab(this.ikg.cte().cbw(), 7.5f, false)) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if (f < 4.0f) {
            return null;
        }
        double d = 0.3;
        if (f > 7.5f) {
            if (f < 40.0f) {
                d += 0.2;
            }
            if (this.ina.dei() >= 1) {
                d += 0.3;
            }
        }
        if (SFAIConstants.dkv() > d) {
            return null;
        }
        this.ikg.abh(12.0);
        return SFAITactic$SFAITacticType.TACTIC_DUEL_MAGIC;
    }

    private SFAITactic$SFAITacticType dan() {
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csh()) {
            return null;
        }
        if (this.ina == null) {
            return null;
        }
        if (this.ina instanceof ber) {
            return null;
        }
        if (this.ikg.cte().aaj(this.ikg.getPosition(), 4.0f) > 0) {
            return null;
        }
        if (this.ikg.ctq().doi() < 0.1f || this.ikg.ctq().doi() > 0.9f) {
            return null;
        }
        if (this.ina instanceof bep && SFAIConstants.dkv() > 0.4) {
            return SFAITactic$SFAITacticType.TACTIC_PROTECTED_IDLE;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ina instanceof bew && SFAIConstants.dkv() > 0.9) {
            return SFAITactic$SFAITacticType.TACTIC_PROTECTED_IDLE;
        }
        if (this.ina.dei() < 1) {
            return null;
        }
        if (SFAIConstants.dkv() > 0.2) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_PROTECTED_IDLE;
    }

    private SFAITactic$SFAITacticType dao() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.csj()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType dap() {
        if (SFAIConstants.jac) {
            return SFAITactic$SFAITacticType.TACTIC_IDLE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType daq() {
        if (!this.ikg.cte().cyj()) {
            return null;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.cte().cyf();
        if (sFAIMonsterTarget == null && SFAIConstants.dkv() > 0.75) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        if (this.ikg.cte().aao(sFAIMonsterTarget) > 16.0f) {
            return null;
        }
        this.ikg.cte().aam(sFAIMonsterTarget);
        return SFAITactic$SFAITacticType.TACTIC_FOLLOW;
    }

    private SFAITactic$SFAITacticType dar() {
        if (this.ikg.cva()) {
            return null;
        }
        if (!this.ikg.cud()) {
            return null;
        }
        if (!this.ikg.cte().aaa(this.ikg.getPosition(), 30.0f, false)) {
            return null;
        }
        if (SFAIConstants.dkw() > 0.6f) {
            return null;
        }
        this.ikg.abh(10.0);
        return SFAITactic$SFAITacticType.TACTIC_DEMON_SPECIAL;
    }

    private SFAITactic$SFAITacticType wgu() {
        if (!this.ikg.cud()) {
            return null;
        }
        if (this.inf < this.cisn) {
            return null;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.cte().cxu();
        if (sFAIMonsterTarget == null || sFAIMonsterTarget.getPosition() == null) {
            return null;
        }
        if (!this.ikg.cte().aaa(this.ikg.getPosition(), 30.0f, false)) {
            return null;
        }
        if (SFAIConstants.dkw() > 0.7f) {
            return null;
        }
        this.cisn = this.inf + 6.0;
        return SFAITactic$SFAITacticType.TACTIC_DEMON_SLAM;
    }

    private SFAITactic$SFAITacticType wgv() {
        if (!this.ikg.cud()) {
            return null;
        }
        if (this.inf < this.clok) {
            return null;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.ikg.cte().cxu();
        if (sFAIMonsterTarget == null || sFAIMonsterTarget.getPosition() == null || this.ikg.getPosition() == null) {
            return null;
        }
        float f = sFAIMonsterTarget.getPosition().distanceLength(this.ikg.getPosition());
        if (f < 12.0f || f > 40.0f) {
            return null;
        }
        if (SFAIConstants.dkw() > 0.8f) {
            return null;
        }
        this.clok = this.inf + 10.0;
        return SFAITactic$SFAITacticType.TACTIC_DEMON_LEAP;
    }

    private SFAITactic$SFAITacticType das() {
        if (!this.ikg.csj()) {
            return null;
        }
        Collection collection = this.ikg.cte().aaa(this.ikg.getPosition(), 4.0f, false, null);
        if (collection.size() < 3) {
            return null;
        }
        float f = 0.4f;
        if (this.ina instanceof beh) {
            f = 0.9f;
        }
        if (SFAIConstants.dkw() >= f) {
            return null;
        }
        SFAIMonsterTarget[] sFAIMonsterTargetArray = collection.toArray(new SFAIMonsterTarget[collection.size()]);
        this.ikg.cte().aam(sFAIMonsterTargetArray[SFAIConstants.asl(sFAIMonsterTargetArray.length)]);
        return SFAITactic$SFAITacticType.TACTIC_FRENZY_MELEE;
    }

    private SFAITactic$SFAITacticType dat() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.crz()) {
            return null;
        }
        if (this.ina == null) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if (f > 100.0f) {
            return null;
        }
        float f2 = 0.1f;
        if (f > 7.5f) {
            f2 += 0.1f;
        }
        if (this.ina instanceof bew) {
            f2 += 0.4f;
        } else if (this.ina instanceof beg) {
            f2 += 0.65f;
        }
        if (SFAIConstants.dkw() >= f2) {
            return null;
        }
        if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG) {
            return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG;
        }
        if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_SHORT) {
            if (f < 25.0f) {
                return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_SHORT;
            }
            return null;
        }
        boolean bl = this.ikg.csi();
        boolean bl2 = this.ikg.csg();
        if (f < 25.0f && bl && (!bl2 || SFAIConstants.dkw() > 0.4f)) {
            return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_SHORT;
        }
        if (bl2) {
            return SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG;
        }
        return null;
    }

    private SFAITactic$SFAITacticType aat(SFAIMonsterTarget sFAIMonsterTarget) {
        if (this.ina == null) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (sFAIMonsterTarget != this.ikg.cte().cxu()) {
            return null;
        }
        float f = this.ina.czd();
        if ((f /= 2.5f) > 1.0f) {
            f = 1.0f;
        }
        if (SFAIConstants.dkw() >= f) {
            return null;
        }
        float f2 = this.ikg.cte().cxv();
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (this.ikg.csj() && this.ina != null) {
            if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
            }
            if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
            }
        }
        float f3 = 4.0f;
        if (this.ikg.cte().cxu().dpe()) {
            f3 = 7.5f;
        }
        if (this.ikg.csl() && this.ina != null && f2 > f3) {
            if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_RANGE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_RANGE;
            }
            if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE;
            }
        }
        if (this.ikg.crz() && this.ina != null && f2 > f3) {
            if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC && this.ikg.csg()) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
            }
            if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC && this.ikg.csi()) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
            }
            if (this.ina.den() == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC && this.ikg.csg()) {
                sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC;
            }
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType dau() {
        if (!this.ikg.cui()) {
            return null;
        }
        if (this.ikg.cva()) {
            return null;
        }
        if (SFAIConstants.dkw() < 0.65f) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.cte().cxv() > 16.0f) {
            return null;
        }
        this.ikg.aag(SFSpecialEffectConstants.yhh, this.ikg.getPosition());
        this.ikg.abh(4.0);
        return null;
    }

    private SFAITactic$SFAITacticType dav() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ina == null) {
            return null;
        }
        if (this.ina.dei() < 5) {
            return null;
        }
        if (this.ikg.cte().aaa(this.ikg.getPosition(), 4.0f, false)) {
            return null;
        }
        if (this.dah()) {
            return null;
        }
        float f = Math.abs(this.ikg.cte().cbw().y - this.ikg.getPosition().y);
        if (f < ind) {
            return null;
        }
        float f2 = this.ina.dei();
        if ((double)(f2 -= 1.0f) > 10.0) {
            f2 = 10.0f;
        }
        f2 = (10.0f - f2) / 20.0f;
        float f3 = 0.5f + 0.5f * f2 * (1.0f + this.ikg.ctq().doi());
        if (this.ina instanceof bdx) {
            f3 *= f3;
        }
        if (SFAIConstants.dkw() < f3) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FIND_COVER;
    }

    private SFAITactic$SFAITacticType daw() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        float f2 = 0.7f;
        if (this.ikg.cte().cxu().dpe()) {
            f2 = 0.85f;
        }
        if (this.ikg.crz() && (this.ina instanceof bdo || this.ina instanceof bds) && SFAIConstants.dkw() > f2) {
            return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
        }
        if (f < 4.0f) {
            return null;
        }
        if ((this.ina instanceof ben || this.ina instanceof bes || this.ina instanceof bej) && SFAIConstants.dkw() > f2) {
            return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dax() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (SFAIConstants.dkw() > 0.25f) {
            return null;
        }
        if (!(this.ina instanceof bdo)) {
            return null;
        }
        if (this.ikg.cte().cxv() < 4.0f) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
    }

    private SFAITactic$SFAITacticType day() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!(this.ina instanceof bdo)) {
            return null;
        }
        if (this.ikg.ctl().cys() || this.ikg.ctl().cyr() || this.ikg.ctl().cyu()) {
            return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
        }
        return null;
    }

    private SFAITactic$SFAITacticType daz() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType;
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.csl()) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE;
        } else if (this.ikg.crz() && this.ikg.csg()) {
            sFAITactic$SFAITacticType = SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC;
        } else {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if (f > 40.0f) {
            return null;
        }
        if (f < 4.0f) {
            return null;
        }
        if (this.ikg.cte().cxu().dpe() && f < 16.0f) {
            return null;
        }
        SFVector3 sFVector3 = this.ikg.cte().cbw();
        if ((f < 7.5f || f > 25.0f) && (double)SFAIConstants.dkw() > 0.8) {
            return null;
        }
        if (this.ina instanceof bej && (double)SFAIConstants.dkw() > 0.7) {
            return null;
        }
        if (!this.ikg.abw(sFVector3) && (double)SFAIConstants.dkw() > 0.6) {
            return sFAITactic$SFAITacticType;
        }
        if ((this.ikg.cte().cxu().dpe() || this.ikg.cte().cxu().dpg()) && (double)SFAIConstants.dkw() > 0.7) {
            return sFAITactic$SFAITacticType;
        }
        float f2 = Math.abs(sFVector3.y - this.ikg.getPosition().y);
        if (f2 > ind && (double)SFAIConstants.dkw() > 0.7) {
            return sFAITactic$SFAITacticType;
        }
        float f3 = 0.5f + 0.5f * this.ikg.ctq().doi();
        if (SFAIConstants.dkw() < f3) {
            return null;
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType dba() {
        if (this.ikg.cur()) {
            return null;
        }
        if (SFAIConstants.dkv() < 0.9) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_GO_HOME;
    }

    private SFAITactic$SFAITacticType dbb() {
        if (this.ina instanceof bep) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        if (this.ina instanceof bdq) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        if (SFAIConstants.dkv() > 0.75) {
            return SFAITactic$SFAITacticType.TACTIC_PATROL;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbc() {
        if (!this.ikg.ctx()) {
            return null;
        }
        if (!this.ikg.csq()) {
            return null;
        }
        this.ikg.cvh();
        if (this.ikg.cte().cye()) {
            return null;
        }
        if (SFAIConstants.dkv() < 0.9) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_DANCE;
    }

    private SFAITactic$SFAITacticType dbd() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.cte().cxu().dow()) {
            return null;
        }
        if (this.ikg.crz() && this.ikg.csa()) {
            return SFAITactic$SFAITacticType.TACTIC_ANTITANK_MAGIC;
        }
        if (this.ikg.csl() && this.ikg.csm()) {
            return SFAITactic$SFAITacticType.TACTIC_ANTITANK_RANGE;
        }
        if (this.ikg.csj() && this.ikg.csk()) {
            if (this.ikg.cte().cxu().dpi()) {
                return SFAITactic$SFAITacticType.TACTIC_ANTITANK_COWARD_MELEE;
            }
            return SFAITactic$SFAITacticType.TACTIC_ANTITANK_MELEE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbe() {
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csb()) {
            return null;
        }
        if (!this.ikg.cte().agl(true)) {
            return null;
        }
        if (!this.ikg.cte().cyj()) {
            return null;
        }
        if (this.ikg.cte().cyh()) {
            return null;
        }
        if (SFAIConstants.dkw() > this.ikg.ctq().don()) {
            return null;
        }
        float f = 0.1f;
        if (!this.daj()) {
            f += 0.5f;
        }
        if (SFAIConstants.dkw() > f) {
            return null;
        }
        this.ikg.cte().cyg();
        return SFAITactic$SFAITacticType.TACTIC_BUFF_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType dbf() {
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csc()) {
            return null;
        }
        if (this.ina instanceof bey) {
            return null;
        }
        if (!this.ikg.cte().agl(true)) {
            return null;
        }
        if (SFAIConstants.dkw() > this.ikg.ctq().don()) {
            return null;
        }
        if ((double)this.ikg.ctq().doi() < 0.1) {
            return null;
        }
        float f = 0.05f;
        if (!this.daj()) {
            f += 0.6f;
        }
        if (SFAIConstants.dkw() > f) {
            return null;
        }
        this.ikg.cte().cxt();
        return SFAITactic$SFAITacticType.TACTIC_BUFF_SELF_MAGIC;
    }

    private SFAITactic$SFAITacticType dbg() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csd()) {
            return null;
        }
        if (SFAIConstants.dkw() > this.ikg.ctq().don()) {
            return null;
        }
        if (this.ikg.cte().cxu().dpe()) {
            return null;
        }
        if ((double)this.ikg.ctq().doi() < 0.1) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if (f < 4.0f) {
            return null;
        }
        float f2 = 0.05f;
        if (!this.daj()) {
            f2 += 0.6f;
        }
        if (SFAIConstants.dkw() > f2) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_DEBUFF_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType dbh() {
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.cse()) {
            return null;
        }
        if (!this.ikg.cte().cyj()) {
            return null;
        }
        if (!this.ikg.cte().agl(false)) {
            return null;
        }
        if (SFAIConstants.dkw() > this.ikg.ctq().don()) {
            return null;
        }
        float f = 0.9f + 0.1f * this.ikg.cte().cyi();
        if (SFAIConstants.dkw() < f) {
            return null;
        }
        this.ikg.cte().cyg();
        return SFAITactic$SFAITacticType.TACTIC_HEAL_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType dbi() {
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csf()) {
            return null;
        }
        if (this.ina == null) {
            return null;
        }
        if (SFAIConstants.dkw() > this.ikg.ctq().don()) {
            return null;
        }
        if (this.ina instanceof bey) {
            return null;
        }
        float f = 0.75f;
        if (this.ikg.cte().cxu() != null) {
            if (this.ikg.cte().cxu().dpe()) {
                if (this.ikg.cte().cxv() < 16.0f) {
                    return null;
                }
            } else if (this.ina.dei() > 0 && this.ikg.cte().cxv() > 4.0f && !this.ikg.csg() && !this.ikg.csi()) {
                f = 0.55f;
            }
        }
        float f2 = f + 0.25f * this.ikg.ctq().doi();
        if ((double)this.ikg.ctq().doi() < 0.1) {
            return null;
        }
        if (SFAIConstants.dkw() < f2) {
            return null;
        }
        this.ikg.cte().cxt();
        return SFAITactic$SFAITacticType.TACTIC_HEAL_SELF_MAGIC;
    }

    private SFAITactic$SFAITacticType dbj() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csg()) {
            return null;
        }
        if (SFAIConstants.dkw() > this.ikg.ctq().don()) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        SFVector3 sFVector3 = this.ikg.cte().cbw();
        float f2 = Math.abs(sFVector3.y - this.ikg.getPosition().y);
        if (f2 > ind && (double)SFAIConstants.dkw() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f < 7.5f) {
            return null;
        }
        if ((this.ikg.cte().cxu().dpg() || this.ikg.cte().cxu().dpe()) && (double)SFAIConstants.dkw() > 0.7) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (!this.ikg.abw(sFVector3) && (double)SFAIConstants.dkw() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f > 16.0f && (double)SFAIConstants.dkw() > 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if ((double)SFAIConstants.dkw() < 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbk() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.crz()) {
            return null;
        }
        if (!this.ikg.csi()) {
            return null;
        }
        if (SFAIConstants.dkw() > this.ikg.ctq().don()) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if (f > 40.0f) {
            return null;
        }
        if (!this.ikg.abw(this.ikg.cte().cbw()) && (double)SFAIConstants.dkw() > 0.5) {
            return null;
        }
        float f2 = 4.0f;
        if (this.ikg.cte().cxu().dpe()) {
            f2 = 7.5f;
        }
        if (f < f2) {
            return null;
        }
        if ((this.ikg.cte().cxu().dpg() || this.ikg.cte().cxu().dpe()) && (double)SFAIConstants.dkw() > 0.7) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if ((double)SFAIConstants.dkw() > 0.5) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbl() {
        if (!this.ikg.cuy()) {
            this.ikg.aae("Ghost teleport from edge of radius!", false);
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbm() {
        if (this.ina == null) {
            return null;
        }
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ina instanceof bew) {
            return null;
        }
        if (this.ikg.ctq().doi() < 0.1f) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if ((f < 40.0f || (double)SFAIConstants.dkw() > 0.8) && f > 4.0f) {
            return null;
        }
        if (this.ina.dei() < 1 && (double)SFAIConstants.dkw() > 0.85) {
            return null;
        }
        float f2 = 0.4f + 0.35f * this.ikg.ctq().doi();
        if (SFAIConstants.dkw() < f2) {
            return null;
        }
        this.ikg.aae("Ghost teleport trick!", false);
        return SFAITactic$SFAITacticType.TACTIC_SHORT_BURST;
    }

    private SFAITactic$SFAITacticType dbn() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.csj()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType dbo() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.crz()) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        if (f < 4.0f) {
            return null;
        }
        boolean bl = this.ikg.csi();
        boolean bl2 = this.ikg.csg();
        if (bl && !bl2) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if (bl2 && !bl) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f < 7.5f) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if (f > 25.0f) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
        }
        if (f < 16.0f && (double)SFAIConstants.dkw() > 0.6) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        if ((double)SFAIConstants.dkw() > 0.5) {
            return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC;
        }
        return SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC;
    }

    private SFAITactic$SFAITacticType dbp() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.csj()) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        SFVector3 sFVector3 = this.ikg.cte().cbw();
        float f2 = Math.abs(sFVector3.y - this.ikg.getPosition().y);
        float f3 = Math.abs(sFVector3.x - this.ikg.getPosition().x);
        float f4 = Math.abs(sFVector3.z - this.ikg.getPosition().z);
        if (f2 > ind && f3 < ind / 1.5f && f4 < ind / 1.5f) {
            return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
        }
        if (!this.ikg.crz() && !this.ikg.csl() && f > 4.0f) {
            if (!this.ikg.abw(sFVector3) && SFAIConstants.dkw() > 0.2f) {
                return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
            }
            if (this.ikg.ctl().cys() && SFAIConstants.dkw() > 0.2f) {
                return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
            }
        }
        if (this.ikg.cum()) {
            if (f < 4.0f && this.ina instanceof bdo && SFAIConstants.dkw() > 0.8f) {
                return SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE;
            }
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        if (!this.ikg.abx(sFVector3) && SFAIConstants.dkw() > 0.8f) {
            return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
        }
        if (f < 4.0f && this.ina instanceof bdo && SFAIConstants.dkw() > 0.7f && this.ikg.cte().aab(this.ikg.getPosition(), 4.0f, false)) {
            return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
        }
        if ((this.ikg.cte().cxu().dpe() || this.ikg.cte().cxu().dpg()) && (double)SFAIConstants.dkw() > 0.8) {
            return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
        }
        if (f > 7.5f) {
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        if (!this.dah()) {
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        float f5 = 0.4f + 0.5f * this.ikg.ctq().doi();
        if (this.ina instanceof bds) {
            f5 -= 0.2f;
        }
        if (SFAIConstants.dkw() < f5) {
            return SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE;
        }
        return SFAITactic$SFAITacticType.TACTIC_DEFENSIVE_MELEE;
    }

    private SFAITactic$SFAITacticType dbq() {
        if (!this.ikg.cuz()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_FLEESPAWN;
    }

    private SFAITactic$SFAITacticType dbr() {
        if (!this.ikg.cuy()) {
            this.inc = true;
            this.ikg.ctz();
            if (this.ikg.ctk() >= 3) {
                this.ikg.aae("Panic mode from edge of radius 3 times in a row!", true);
                this.ikg.cso();
            }
        } else {
            this.ikg.cso();
        }
        if (this.inc) {
            this.inc = false;
            this.ikg.cte().cxt();
            return SFAITactic$SFAITacticType.TACTIC_PANIC;
        }
        if (!SFAIConstants.cdyy) {
            return null;
        }
        if (!this.ikg.cua()) {
            return null;
        }
        if (this.ina instanceof bep) {
            return null;
        }
        float f = (float)Math.sqrt(this.ikg.ctq().ctn() / 700.0f);
        if (f > 1.0f) {
            f = 1.0f;
        }
        float f2 = (float)Math.sqrt(this.ikg.ctq().doi());
        float f3 = 0.5f + 0.5f * f + 0.5f * f2;
        float f4 = SFAIConstants.dkw();
        if (f4 < f3) {
            return null;
        }
        if (!this.ikg.cte().aaa(this.ikg.getPosition(), 7.5f, false)) {
            return null;
        }
        this.ikg.cte().cxt();
        return SFAITactic$SFAITacticType.TACTIC_PANIC;
    }

    private SFAITactic$SFAITacticType dbs() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.csl()) {
            return null;
        }
        SFVector3 sFVector3 = this.ikg.cte().cbw();
        if (sFVector3 == null) {
            return null;
        }
        float f = this.ikg.cte().cxv();
        float f2 = Math.abs(sFVector3.y - this.ikg.getPosition().y);
        if (this.vih()) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        if (f2 > ind && (double)SFAIConstants.dkw() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        float f3 = 4.0f;
        if (this.ikg.cte().cxu().dpe()) {
            f3 = 7.5f;
        }
        if (f < f3) {
            return null;
        }
        if ((this.ikg.cte().cxu().dpg() || this.ikg.cte().cxu().dpe()) && (double)SFAIConstants.dkw() > 0.6) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        if (!this.ikg.abw(sFVector3) && (double)SFAIConstants.dkw() > 0.2) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        if (f > 16.0f && (double)SFAIConstants.dkw() > 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        if ((double)SFAIConstants.dkw() < 0.3) {
            return SFAITactic$SFAITacticType.TACTIC_RANGE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbt() {
        if (this.ina == null) {
            return null;
        }
        if (!this.ikg.abw(this.ikg.getPosition())) {
            return null;
        }
        if (this.ina instanceof bdo) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        if (this.ina instanceof bds) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        if (this.ina instanceof ben) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        if (this.ina instanceof bes) {
            return SFAITactic$SFAITacticType.TACTIC_SEARCH_AND_DESTROY;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbu() {
        if (!this.ikg.csn()) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_LEVEL_UP;
    }
}

