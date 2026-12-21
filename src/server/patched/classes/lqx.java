// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.ai.SFAIMoveMessage;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public abstract class lqx {
    public SFAITactic.ActionID lrG;
    private float lrH;
    protected int lrI = 0;
    protected int lrJ = 0;
    protected lzi WU;
    protected double lrK;
    protected double lrL;
    protected float lrM;
    protected double lrN;
    protected SFAITactic.StuckMoveType lrO;
    protected float lrP;
    protected float lrQ;
    protected float lrR = Float.MAX_VALUE;
    protected float lrS = Float.MAX_VALUE;
    protected SFVector2 lrT = new SFVector2();
    protected SFVector3 lrU = new SFVector3();
    protected SFVector3 lrV = new SFVector3();
    protected double lrW = 4.0;
    protected boolean lrX = false;
    protected boolean lrY = false;
    SFAITactic.SFAITacticType lrZ;
    static final boolean DF_STRAFE = !"false".equalsIgnoreCase(System.getProperty("dfhost.ai.rangedStrafe", "true"));
    static final boolean DF_STRAFE_MAGIC = !"false".equalsIgnoreCase(System.getProperty("dfhost.ai.rangedStrafe.magic", "true"));
    static final boolean DF_HOLD_THROUGH_STOP = !"false".equalsIgnoreCase(System.getProperty("dfhost.ai.rangedStrafe.holdThroughStop", "true"));
    static final float DF_BACK_DIST = lqx.dfFloat("dfhost.ai.rangedStrafe.backDistance", 10.0f);
    static final double DF_STAND = lqx.dfFloat("dfhost.ai.rangedStrafe.standChance", 0.15f);
    private static final int DF_NONE = -1;
    private static final int DF_STAND_STILL = 0;
    private static final int DF_LEFT = 1;
    private static final int DF_RIGHT = 2;
    private static final int DF_BACK = 3;
    private int dfMove = -1;
    private double dfHoldUntil;
    private double dfLastTick = -1.0;
    private double dfCheckAt;
    private float dfCheckX;
    private float dfCheckZ;
    private final double[] dfBlocked = new double[4];

    public static lqx a(SFAITactic.SFAITacticType sFAITacticType, lzi lzi2, boolean bl) {
        switch (sFAITacticType) {
            case TACTIC_FIND_COVER: {
                return new ejc(lzi2, sFAITacticType);
            }
            case TACTIC_DANCE: {
                return new ede(lzi2, sFAITacticType);
            }
            case TACTIC_FOLLOW: {
                return new lqk(lzi2, sFAITacticType);
            }
            case TACTIC_PATROL: {
                return new gak(lzi2, sFAITacticType);
            }
            case TACTIC_DUEL_MELEE: {
                return new fw(lzi2, sFAITacticType);
            }
            case TACTIC_DUEL_MAGIC: {
                return new ekq(lzi2, sFAITacticType);
            }
            case TACTIC_AGGRESSIVE_MELEE: 
            case TACTIC_ANTITANK_MELEE: {
                return new kg(lzi2, sFAITacticType);
            }
            case TACTIC_FRENZY_MELEE: {
                return new cdt(lzi2, sFAITacticType);
            }
            case TACTIC_FRENZY_MAGIC_SHORT: 
            case TACTIC_FRENZY_MAGIC_LONG: {
                return new hoe(lzi2, sFAITacticType);
            }
            case TACTIC_DEFENSIVE_MELEE: {
                return new jvw(lzi2, sFAITacticType);
            }
            case TACTIC_IDLE: {
                return new bip(lzi2, sFAITacticType);
            }
            case TACTIC_DIGGER_IDLE: {
                return new gsd(lzi2, sFAITacticType, bl);
            }
            case TACTIC_DIGGER_MELEE: {
                return new ewl(lzi2, sFAITacticType, bl);
            }
            case TACTIC_PROTECTED_IDLE: {
                return new frk(lzi2, sFAITacticType);
            }
            case TACTIC_GO_HOME: {
                return new asc(lzi2, sFAITacticType);
            }
            case TACTIC_ANTITANK_RANGE: 
            case TACTIC_RANGE: {
                return new gob(lzi2, sFAITacticType);
            }
            case TACTIC_ANTITANK_COWARD_MELEE: 
            case TACTIC_COWARD_MELEE: {
                return new bvl(lzi2, sFAITacticType);
            }
            case TACTIC_HITANDRUN_MAGIC: 
            case TACTIC_HITANDRUN_RANGE: {
                return new kgl(lzi2, sFAITacticType);
            }
            case TACTIC_PANIC: {
                return new kpl(lzi2, sFAITacticType);
            }
            case TACTIC_OFFENSIVE_LONG_RANGE_MAGIC: 
            case TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC: 
            case TACTIC_DEBUFF_RANGE_MAGIC: 
            case TACTIC_ANTITANK_MAGIC: {
                return new eci(lzi2, sFAITacticType);
            }
            case TACTIC_BUFF_RANGE_MAGIC: 
            case TACTIC_HEAL_RANGE_MAGIC: {
                return new fgg(lzi2, sFAITacticType);
            }
            case TACTIC_BUFF_SELF_MAGIC: 
            case TACTIC_HEAL_SELF_MAGIC: {
                return new aag(lzi2, sFAITacticType);
            }
            case TACTIC_COMMAND: {
                return new cbk(lzi2, sFAITacticType);
            }
            case TACTIC_FLYRANDOM: {
                return new jqn(lzi2, sFAITacticType);
            }
            case TACTIC_FLYDIVE: {
                return new lpr(lzi2, sFAITacticType);
            }
            case TACTIC_FLYATTACK: {
                return new ebs(lzi2, sFAITacticType);
            }
            case TACTIC_FLYSTOP: {
                return new hjp(lzi2, sFAITacticType);
            }
            case TACTIC_FLYSPIRAL_UP: {
                return new bex(lzi2, sFAITacticType, bl);
            }
            case TACTIC_FLYSPIRAL_DOWN: {
                return new kpp(lzi2, sFAITacticType, bl);
            }
            case TACTIC_SWIMATTACK: {
                return new ifv(lzi2, sFAITacticType);
            }
            case TACTIC_SWIMRANDOM: {
                return new lgr(lzi2, sFAITacticType);
            }
            case TACTIC_SWIMSPIRAL: {
                return new kcr(lzi2, sFAITacticType);
            }
            case TACTIC_FLEESPAWN: {
                return new irj(lzi2, sFAITacticType);
            }
            case TACTIC_SEARCH_AND_DESTROY: {
                return new ilr(lzi2, sFAITacticType);
            }
            case TACTIC_SHORT_BURST: {
                return new ewu(lzi2, sFAITacticType);
            }
            case TACTIC_SIMPLE_WATER_AGGRESSIVE_MELEE: 
            case TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE: 
            case TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE: {
                return new krx(lzi2, sFAITacticType);
            }
            case TACTIC_WATER_IDLE: {
                return new eyr(lzi2, sFAITacticType);
            }
            case TACTIC_WATER_FLEE: {
                return new hky(lzi2, sFAITacticType);
            }
            case TACTIC_LEVEL_UP: {
                return new kci(lzi2, sFAITacticType);
            }
            case TACTIC_SHADE_TELEPORT: {
                return new fji(lzi2, sFAITacticType);
            }
            case TACTIC_SHADE_HIDE: 
            case TACTIC_SHADE_HIDE_AND_TELEPORT: {
                return new kon(lzi2, sFAITacticType);
            }
            case TACTIC_DEMON_SPECIAL: {
                return new jdw(lzi2, sFAITacticType);
            }
        }
        return null;
    }

    public lqx() {
        this.lrO = SFAITactic.StuckMoveType.NO_STUCK;
    }

    public boolean cpx() {
        return this.lrX;
    }

    public void cpy() {
        ++this.lrI;
    }

    public void cpz() {
        ++this.lrJ;
    }

    public boolean cpA() {
        if (this.j(0.0, 0.9)) {
            return false;
        }
        return this.WU.cpA();
    }

    public boolean cpB() {
        if (this.i(0.0, 0.9)) {
            return false;
        }
        return this.WU.cpB();
    }

    public boolean cpC() {
        if (this.i(0.0, 0.9)) {
            return false;
        }
        return this.WU.cpC();
    }

    public boolean cpD() {
        if (this.i(0.0, 0.9)) {
            return false;
        }
        return this.WU.cpD();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof lqx)) {
            return false;
        }
        lqx lqx2 = (lqx)object;
        return !(this.lrZ != null ? !this.lrZ.equals((Object)lqx2.lrZ) : lqx2.lrZ != null);
    }

    public boolean a(SFVector3 sFVector3, boolean bl) {
        return false;
    }

    public abstract boolean execute();

    public abstract SFVector3 em();

    public void end() {
    }

    public void i(double d) {
    }

    public int cpE() {
        return this.lrI;
    }

    public int cpF() {
        return this.lrJ;
    }

    public SFAITactic.ActionID cpG() {
        return this.lrG;
    }

    public SFVector3 cpH() {
        return this.lrU;
    }

    public float cpI() {
        return this.lrR;
    }

    public double cpJ() {
        return this.lrW;
    }

    public SFAITactic.SFAITacticType cpK() {
        return this.lrZ;
    }

    public boolean cpL() {
        return this.b(this.lrT, true);
    }

    public boolean cpM() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.ALWAYS_LOOK_ENEMY;
        this.WU.lDf.cva();
        this.lrG = actionID;
        return true;
    }

    public boolean ke(float f) {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.AVOID_NEAR_ENEMY;
        float f2 = 1.0f;
        if (this.lrG == actionID) {
            f2 = 1.5f;
        }
        if (this.lrR > f2 * f) {
            return false;
        }
        if (!this.WU.ctl().py().KO() && !this.WU.ctl().py().bZX() && (double)this.lrM > 0.3) {
            return false;
        }
        if (this.i(0.8, 1.0)) {
            return false;
        }
        boolean bl = false;
        this.WU.lDf.cva();
        if (this.lrR < f) {
            if (this.WU.ctL()) {
                if (this.i(0.0, 0.4)) {
                    bl = this.WU.lDf.cvd();
                }
            } else {
                double d = 0.2;
                double d2 = 0.4;
                double d3 = 0.6;
                if (this.WU.ctl().py().KO() || this.WU.ctl().py().bZX()) {
                    d = 0.35;
                    d2 = 0.7;
                    d3 = 0.9;
                }
                if (this.i(0.0, d)) {
                    bl = this.WU.lDf.cvj();
                }
                if (this.i(d, d2)) {
                    bl = this.WU.lDf.cvh();
                }
                if (this.i(d2, d3)) {
                    bl = this.WU.lDf.cvd();
                }
            }
        }
        if (!bl) {
            this.WU.stop();
        }
        this.lrG = actionID;
        return true;
    }

    public boolean cpN() {
        if (!(this.WU.ctq().aRv() || this.WU.ctq().aRx() || this.WU.ctq().aRu())) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.BAD_PATH;
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cpO() {
        if (this.WU.lDf == null) {
            return false;
        }
        if (!this.WU.w(this.WU.ctl().ap(4.0f))) {
            return false;
        }
        this.WU.csI();
        return false;
    }

    public boolean v(kfz kfz2) {
        if (kfz2 == null) {
            return false;
        }
        if (this.WU.lDf == null) {
            return false;
        }
        if (!this.WU.w(kfz2)) {
            return false;
        }
        this.WU.csI();
        this.WU.lDf.dl(kfz2.getPosition());
        return true;
    }

    public boolean cpP() {
        if (this.i(0.0, 0.95)) {
            return false;
        }
        kfz kfz2 = this.WU.ctl().py();
        switch (this.lrZ) {
            case TACTIC_AGGRESSIVE_MELEE: 
            case TACTIC_RANGE: 
            case TACTIC_OFFENSIVE_LONG_RANGE_MAGIC: 
            case TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC: 
            case TACTIC_DEBUFF_RANGE_MAGIC: {
                float f;
                if (kfz2 == null) {
                    return false;
                }
                float f2 = this.WU.cts().bZF();
                float f3 = kfz2.bZF();
                if (f2 >= f * 1.05f) {
                    this.WU.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_WINNING, kfz2);
                } else if (f2 * 1.05f <= f3) {
                    this.WU.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_LOOSING, kfz2);
                } else if (f3 >= 0.99f) {
                    this.WU.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_BEGINNING, kfz2);
                }
                return true;
            }
            case TACTIC_DEFENSIVE_MELEE: 
            case TACTIC_HITANDRUN_MAGIC: 
            case TACTIC_HITANDRUN_RANGE: 
            case TACTIC_PANIC: 
            case TACTIC_SEARCH_AND_DESTROY: {
                if (kfz2 == null) {
                    this.WU.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_SURPRISE, null);
                } else {
                    float f = this.WU.cts().bZF();
                    if (f < kfz2.bZF() && hpf.btR() > (double)f) {
                        this.WU.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_FLEEING, kfz2);
                    }
                }
                return true;
            }
            case TACTIC_FOLLOW: 
            case TACTIC_PATROL: 
            case TACTIC_IDLE: {
                this.WU.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_IDLE, null);
                return true;
            }
        }
        return false;
    }

    public boolean cpQ() {
        if (!this.WU.ctq().px()) {
            return false;
        }
        return this.b(this.WU.ctf(), false);
    }

    public boolean cpR() {
        if (!this.WU.ctq().px()) {
            return false;
        }
        return this.b(this.WU.ctf(), true);
    }

    public boolean cpS() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.COWARD_ATTACK;
        if (this.WU.z(this.WU.ctl().py()) && this.WU.ctl().b(this.lrP, this.lrS)) {
            this.WU.csF();
            this.WU.m(false, false);
        }
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cpT() {
        if (!this.WU.ctq().px()) {
            return false;
        }
        return this.b(this.WU.ctg(), true);
    }

    public boolean cpU() {
        if (this.WU.lDf == null) {
            return false;
        }
        if (this.WU.ctK()) {
            return false;
        }
        if (this.WU.ctM()) {
            return false;
        }
        if (this.WU.ctl().py() == null) {
            return false;
        }
        if (!this.WU.ctl().ps()) {
            return false;
        }
        if (!this.WU.cty()) {
            return false;
        }
        if (this.lrR < 4.0f) {
            return false;
        }
        if (this.lrR > 16.0f) {
            return false;
        }
        if (this.i(0.0, 0.8)) {
            return false;
        }
        return this.WU.cte();
    }

    public boolean cpV() {
        if (this.WU.lDf == null) {
            return false;
        }
        if (this.WU.cte()) {
            this.cqt();
        }
        if (!this.WU.ctL()) {
            double d = -Math.PI + Math.PI * 2 * this.lrK;
            this.WU.lDf.ks((float)d);
        }
        this.WU.stop();
        return true;
    }

    public boolean pk(boolean bl) {
        if (this.WU.lDe == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.FLY;
        this.WU.lDe.ei(bl);
        this.lrG = actionID;
        return true;
    }

    public boolean cpW() {
        return this.pk(true);
    }

    public boolean kf(float f) {
        if (this.lrR > f) {
            return false;
        }
        if (!this.WU.ctl().al(false)) {
            return false;
        }
        return this.b(this.lrT, true);
    }

    public boolean cpX() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.FORCED_RANGE_ATTACK;
        if (this.lrR < 7.5f) {
            return false;
        }
        if (this.WU.ctl().b(this.lrP, this.lrS) && this.lrR < 150.0f) {
            this.WU.csG();
            this.WU.m(false, true);
        }
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cpY() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.RAW_MAGIC_ATTACK;
        if (this.lrR < this.cqb()) {
            this.WU.csE();
            this.WU.csI();
        }
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cpZ() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.FORCED_MAGIC_ATTACK;
        if (this.lrR < 7.5f) {
            return false;
        }
        if (this.WU.ctl().b(this.lrP, this.lrS) && this.lrR < this.cqb()) {
            this.WU.csE();
            this.WU.m(true, false);
        }
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cqa() {
        if (this.WU.ctl().b(this.lrP, this.lrS) && this.lrR < this.cqb()) {
            this.WU.csE();
            this.WU.csI();
        }
        return true;
    }

    public boolean kg(float f) {
        SFAITactic.ActionID actionID = SFAITactic.ActionID.MAGIC_FROM_ABOVE;
        if (this.lrP > f) {
            return false;
        }
        if (this.lrR > 200.0f) {
            return false;
        }
        if (this.lrS < 25.0f) {
            return false;
        }
        this.WU.csE();
        this.WU.csI();
        this.lrG = actionID;
        return true;
    }

    private float cqb() {
        float f = 100.0f;
        float f2 = this.WU.ctv();
        if ((double)f2 > 0.0) {
            f = f2;
        } else {
            if (this.WU.csJ() == SFSkillConstants.MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT || this.WU.csJ() == SFSkillConstants.MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT) {
                f = 25.0f;
            }
            if (this.WU.csJ() == SFSkillConstants.MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT) {
                f = 40.0f;
            }
            if (this.WU.csJ() == SFSkillConstants.MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF) {
                f = 7.5f;
            }
        }
        return 0.9f * f;
    }

    public boolean cqc() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.MAGIC_OFFENSIVE;
        if (!this.WU.ctl().b(this.lrP, this.lrS)) {
            return false;
        }
        if (this.lrR > this.cqb()) {
            return false;
        }
        if (this.lrR > 100.0f && this.WU.ctq().px() && this.i(0.0, 0.33)) {
            return false;
        }
        if (this.WU.csJ() == SFSkillConstants.MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF && this.WU.ctl().b(this.lrU, 4.0f, true) && this.i(0.4, 1.0)) {
            return false;
        }
        if (this.WU.csJ() == SFSkillConstants.MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT || this.WU.csJ() == SFSkillConstants.MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT) {
            if (this.j(0.6, 1.0) && this.lrR < 7.5f) {
                return false;
            }
            if (this.j(0.4, 1.0) && this.WU.ctl().b(this.lrU, 4.0f, true)) {
                return false;
            }
        }
        this.WU.csE();
        if (!this.WU.m(true, false) && this.i(0.4, 1.0)) {
            return false;
        }
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cqd() {
        SFAITactic.ActionID actionID = SFAITactic.ActionID.MAGIC_SELF;
        if (!this.WU.csI()) {
            return false;
        }
        this.lrG = actionID;
        return false;
    }

    public boolean cqe() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.MAGIC_SUPPORT;
        if (!this.WU.ctl().b(this.lrP, this.lrS)) {
            return false;
        }
        if (this.lrR > this.cqb()) {
            return false;
        }
        this.WU.csE();
        if (!this.WU.m(true, false)) {
            return false;
        }
        this.WU.lDf.cva();
        this.WU.stop();
        this.lrG = actionID;
        return true;
    }

    public boolean kv(float f) {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.WATER_MELEE;
        float f2 = 0.9f;
        if (this.lrG == actionID) {
            f2 = 1.0f;
        }
        if (!this.WU.b(this.WU.ctl().py(), f2)) {
            return false;
        }
        this.lrG = actionID;
        if (!this.WU.ctl().b(this.lrP * f, this.lrS)) {
            return false;
        }
        this.WU.csF();
        if (this.WU.m(false, false)) {
            this.WU.lDf.cva();
            this.WU.stop();
            return true;
        }
        return false;
    }

    private boolean cqg() {
        if (this.WU.lDf == null) {
            return false;
        }
        boolean bl = false;
        if (this.WU.ctK() && this.WU.ctU()) {
            bl = true;
        }
        if (this.WU.ctO() && this.WU.ctV()) {
            bl = true;
        }
        if (!bl) {
            return false;
        }
        this.WU.lDf.cva();
        if (this.WU.lDf.abG()) {
            this.WU.stop();
        }
        return true;
    }

    public boolean cqh() {
        if (this.WU.lDf == null) {
            return false;
        }
        if (!this.WU.z(this.WU.ctl().py())) {
            return false;
        }
        if (!this.WU.ctl().b(this.lrP, this.lrS)) {
            return false;
        }
        this.WU.csF();
        this.WU.m(false, false);
        return false;
    }

    public boolean cqi() {
        if (this.lrY) {
            return false;
        }
        if (this.cpB() || this.cpA()) {
            this.lrY = true;
        }
        return true;
    }

    public boolean ci(double d) {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.RANDOM_MOVEMENT;
        if (d > 0.2) {
            d = 0.2;
        }
        if (d < 0.0) {
            d = 0.0;
        }
        boolean bl = false;
        if (!this.WU.ctL() && !this.WU.cua()) {
            if (this.i(0.0, d)) {
                bl = this.WU.lDf.cvj();
            }
            if (this.i(d, 2.0 * d)) {
                bl = this.WU.lDf.cvh();
            }
        }
        if (this.i(2.0 * d, 5.0 * d)) {
            bl = this.WU.lDf.cvf();
        }
        if (!bl) {
            return false;
        }
        double d2 = Math.PI * 3 * this.lrL;
        if (d2 < Math.PI * 2) {
            this.WU.lDf.ks((float)d2);
        }
        this.lrG = actionID;
        return true;
    }

    public boolean cqj() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.RANGE_ATTACK;
        if (!this.WU.ctl().b(this.lrP, this.lrS)) {
            return false;
        }
        if (this.lrR > 150.0f) {
            return false;
        }
        this.WU.csG();
        if (!this.WU.m(false, true) && this.i(0.4, 1.0)) {
            return false;
        }
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cqk() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.SIMPLE_PATH_READY;
        if (!this.WU.ctq().px()) {
            return false;
        }
        if (this.WU.lDf.l(this.WU.ctf())) {
            this.WU.lDf.cvq();
        } else {
            this.WU.stop();
        }
        this.lrG = actionID;
        return true;
    }

    public boolean cql() {
        SFAITactic.ActionID actionID = SFAITactic.ActionID.STAY_COVERED;
        if (!this.WU.ctl().pt()) {
            return false;
        }
        this.a(actionID);
        this.lrG = actionID;
        return true;
    }

    public boolean cqm() {
        SFAITactic.ActionID actionID = SFAITactic.ActionID.STOP;
        if (!DF_HOLD_THROUGH_STOP || !this.dfKeepHold()) {
            this.WU.stop();
        }
        this.lrG = actionID;
        return true;
    }

    public boolean cqn() {
        if (this.WU.lDf == null) {
            return false;
        }
        if (!this.WU.ctl().pn()) {
            return false;
        }
        if (this.cqg()) {
            return false;
        }
        this.WU.lDf.pT(false);
        return true;
    }

    public boolean pl(boolean bl) {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.STOP_NEAR_ENEMY;
        if (this.WU.ctl().pn()) {
            return false;
        }
        if (bl && !this.WU.ctl().al(false)) {
            return false;
        }
        if (this.cqg()) {
            return true;
        }
        this.WU.lDf.cva();
        boolean bl2 = false;
        if (!this.WU.ctL() && (this.WU.ctl().c(this.lrM, this.lrS) || this.WU.ctl().py().KO())) {
            double d = 0.2;
            double d2 = 0.4;
            if (this.WU.ctl().py().KO() || this.WU.ctl().py().bZX()) {
                d = 0.35;
                d2 = 0.7;
            }
            if (this.i(0.0, d)) {
                bl2 = this.WU.lDf.cvj();
            }
            if (this.i(d, d2)) {
                bl2 = this.WU.lDf.cvh();
            }
        }
        if (!bl2) {
            this.WU.stop();
        }
        this.lrG = actionID;
        return true;
    }

    public boolean cqo() {
        if (this.WU.lDf == null) {
            return false;
        }
        if (this.cqg()) {
            return true;
        }
        if (this.lrO == SFAITactic.StuckMoveType.NO_STUCK) {
            return false;
        }
        boolean bl = false;
        switch (this.lrO) {
            case TRY_JUMP_NOW: {
                bl = true;
                this.WU.lDf.cuX();
                this.cqs();
                break;
            }
            case TRY_JUMP_LATER: {
                if (this.lrN > (double)0.6f) {
                    bl = this.WU.lDf.cvd();
                    break;
                }
                if (this.lrN > (double)0.3f) {
                    bl = this.WU.lDf.cvf();
                    break;
                }
                bl = true;
                this.WU.lDf.cuX();
                this.cqs();
                break;
            }
            case TRY_LEFT: {
                bl = this.WU.lDf.cvi();
                break;
            }
            case TRY_RIGHT: {
                bl = this.WU.lDf.cvk();
                break;
            }
            case TRY_BACK: {
                bl = this.WU.lDf.cve();
            }
        }
        if (!bl) {
            this.WU.stop();
        }
        this.lrG = SFAITactic.ActionID.STUCKED;
        return true;
    }

    public boolean cqp() {
        if (this.WU.lDg == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.SWIM;
        this.WU.lDg.Qz();
        this.lrG = actionID;
        return true;
    }

    public boolean kh(float f) {
        if (this.lrR > f) {
            return false;
        }
        if (!this.WU.ctl().b(this.lrP, this.lrS)) {
            return false;
        }
        this.WU.csF();
        this.WU.m(false, false);
        return false;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.lrZ == null ? 0 : this.lrZ.hashCode());
        return n2;
    }

    public abstract void initialize();

    public boolean i(double d, double d2) {
        return this.lrK >= d && this.lrK < d2;
    }

    public boolean j(double d, double d2) {
        return this.lrL >= d && this.lrL < d2;
    }

    public boolean cqq() {
        if (!this.WU.ctq().px()) {
            return false;
        }
        return this.WU.ctq().aRs();
    }

    public abstract String name();

    public boolean rb() {
        return false;
    }

    public boolean aAh() {
        return false;
    }

    public boolean gP() {
        return false;
    }

    public boolean aDH() {
        return false;
    }

    public abstract boolean en();

    public void cqr() {
        this.lrI = 0;
        this.lrJ = 0;
    }

    public void cqs() {
        this.lrN = 0.0;
    }

    public void cqt() {
        this.lrK = hpf.btR();
        this.lrL = hpf.btR();
    }

    public void terminate() {
        this.WU = null;
    }

    public void cqu() {
        if (this.WU.ctl().py() == null) {
            return;
        }
        this.lrU.copyFrom(this.WU.ctl().pB());
        this.lrV.copyFrom(this.WU.ctl().pG());
        this.lrT.copyFrom(this.WU.ctl().pC());
        this.lrH = this.WU.ctl().pP();
        this.lrQ = this.WU.ctl().pQ();
        this.lrP = xp.a(this.WU.getPosition(), this.WU.bZC(), this.lrU);
        this.lrM = xp.a(this.lrU, this.lrH, this.WU.getPosition());
        this.lrR = this.WU.ctl().pz();
        this.lrS = this.WU.bZN().distanceLength(this.lrT);
    }

    public void k(double d, double d2) {
        if (this.WU.lDf == null) {
            return;
        }
        double d3 = this.lrN = this.WU.lDf.cuV() && this.lrO == SFAITactic.StuckMoveType.NO_STUCK ? (this.lrN = this.lrN + (double)(10.0f * (1.5f + hpf.btS())) * d) : (this.lrN = this.lrN - d / 2.0);
        if (this.lrN < 0.0) {
            this.lrN = 0.0;
        }
        if (this.lrN > 1.0) {
            this.lrN = 1.0;
        }
        if (this.lrN == 0.0) {
            this.lrO = SFAITactic.StuckMoveType.NO_STUCK;
        }
        if (this.lrO == SFAITactic.StuckMoveType.NO_STUCK && this.lrN == 1.0) {
            int n = hpf.btT() % 15;
            SFAITactic.StuckMoveType stuckMoveType = n < 2 ? SFAITactic.StuckMoveType.TRY_BACK : (n < 3 ? SFAITactic.StuckMoveType.TRY_LEFT : (n < 4 ? SFAITactic.StuckMoveType.TRY_RIGHT : (this.lrO = n < 11 ? SFAITactic.StuckMoveType.TRY_JUMP_NOW : SFAITactic.StuckMoveType.TRY_JUMP_LATER)));
            if (this.WU.ctL() && (this.lrO == SFAITactic.StuckMoveType.TRY_LEFT || this.lrO == SFAITactic.StuckMoveType.TRY_RIGHT)) {
                this.lrO = SFAITactic.StuckMoveType.TRY_BACK;
            }
            this.WU.ctw().a(this.WU.getPosition(), d2);
        }
    }

    private void a(SFAITactic.ActionID actionID) {
        if (DfGroundMobStability.brace(this.WU)) {
            return;
        }
        if (this.WU.lDf == null) {
            return;
        }
        this.WU.lDf.cva();
        if (this.WU.ctL()) {
            this.WU.stop();
            return;
        }
        if (DF_STRAFE && lqx.dfRanged(actionID) && !this.WU.cua()) {
            this.dfRangedMove();
            return;
        }
        boolean bl = this.WU.ctl().po();
        boolean bl2 = this.WU.ctl().pp();
        if (this.WU.ctl().c(this.lrM, this.lrS) || this.WU.ctl().py().KO() && this.lrR < 4.0f || this.lrI > 0 && this.j(0.0, 0.7)) {
            if (hpf.btR() < 0.005 && bl) {
                this.WU.lDf.cvr();
            }
            if (hpf.btR() < 0.005 && bl2) {
                this.WU.lDf.cvs();
            }
        }
        boolean bl3 = false;
        if (!bl || !bl2) {
            bl3 = true;
        }
        if (hpf.btR() < 0.01) {
            bl3 = true;
        }
        if (actionID != this.lrG) {
            bl3 = true;
        }
        if (bl3) {
            this.WU.stop();
        }
    }

    private static float dfFloat(String string, float f) {
        try {
            String string2 = System.getProperty(string);
            return string2 == null ? f : Float.parseFloat(string2.trim());
        }
        catch (RuntimeException runtimeException) {
            return f;
        }
    }

    private static boolean dfRanged(SFAITactic.ActionID actionID) {
        if (actionID == SFAITactic.ActionID.RANGE_ATTACK || actionID == SFAITactic.ActionID.FORCED_RANGE_ATTACK) {
            return true;
        }
        return DF_STRAFE_MAGIC && (actionID == SFAITactic.ActionID.MAGIC_OFFENSIVE || actionID == SFAITactic.ActionID.FORCED_MAGIC_ATTACK || actionID == SFAITactic.ActionID.RAW_MAGIC_ATTACK);
    }

    private void dfRangedMove() {
        double d = this.WU.ayN().TotalTime;
        if (this.dfLastTick < 0.0 || d - this.dfLastTick > 0.5) {
            this.dfMove = -1;
        }
        this.dfLastTick = d;
        if (this.dfMove > 0 && !this.dfStillGood(d)) {
            this.dfMove = -1;
        }
        if (this.dfMove == -1 || d >= this.dfHoldUntil) {
            this.dfChoose(d);
        }
        this.dfApply();
    }

    private boolean dfKeepHold() {
        if (this.WU == null || this.WU.lDf == null || this.dfMove <= 0 || this.dfLastTick < 0.0) {
            return false;
        }
        double d = this.WU.ayN().TotalTime;
        if (d - this.dfLastTick > 0.5 || d >= this.dfHoldUntil || this.WU.ctl() == null || this.WU.ctl().py() == null) {
            return false;
        }
        if (!this.dfStillGood(d)) {
            this.dfMove = -1;
            return false;
        }
        this.dfApply();
        return true;
    }

    private boolean dfStillGood(double d) {
        if (!this.dfClear(this.dfMove)) {
            this.dfBlocked[this.dfMove] = d + 1.0;
            return false;
        }
        if (d < this.dfCheckAt) {
            return true;
        }
        SFVector3 sFVector3 = this.WU.getPosition();
        if (sFVector3 == null) {
            return true;
        }
        float f = sFVector3.x - this.dfCheckX;
        float f2 = sFVector3.z - this.dfCheckZ;
        if (f * f + f2 * f2 < 0.04f) {
            this.dfBlocked[this.dfMove] = d + 3.0;
            return false;
        }
        this.dfCheckX = sFVector3.x;
        this.dfCheckZ = sFVector3.z;
        this.dfCheckAt = d + 0.5;
        return true;
    }

    private boolean dfClear(int n) {
        switch (n) {
            case 1: {
                return this.WU.ctl().po();
            }
            case 2: {
                return this.WU.ctl().pp();
            }
            case 3: {
                return this.WU.ctl().pr();
            }
        }
        return true;
    }

    private boolean dfFree(int n, double d) {
        if (d < this.dfBlocked[n]) {
            return false;
        }
        if (!this.dfClear(n)) {
            this.dfBlocked[n] = d + 1.0;
            return false;
        }
        return true;
    }

    private void dfChoose(double d) {
        int n = this.dfMove;
        int n2 = -1;
        if (this.lrR < DF_BACK_DIST && this.dfFree(3, d)) {
            n2 = 3;
        } else if (n != 0 && hpf.btR() < DF_STAND) {
            n2 = 0;
        } else {
            int n3;
            int n4 = n == 1 || n == 2 ? (hpf.btR() < 0.65 ? 3 - n : n) : (n3 = hpf.btR() < 0.5 ? 1 : 2);
            if (this.dfFree(n3, d)) {
                n2 = n3;
            } else if (this.dfFree(3 - n3, d)) {
                n2 = 3 - n3;
            }
        }
        if (n2 == -1) {
            n2 = 0;
        }
        this.dfMove = n2;
        if (n2 == 0) {
            this.dfHoldUntil = d + 0.6 + 0.6 * hpf.btR();
        } else {
            this.dfHoldUntil = d + 1.0 + hpf.btR();
            SFVector3 sFVector3 = this.WU.getPosition();
            if (sFVector3 != null) {
                this.dfCheckX = sFVector3.x;
                this.dfCheckZ = sFVector3.z;
            }
            this.dfCheckAt = d + 0.6;
        }
    }

    private void dfApply() {
        switch (this.dfMove) {
            case 1: {
                this.WU.lDf.cvr();
                break;
            }
            case 2: {
                this.WU.lDf.cvs();
                break;
            }
            case 3: {
                this.WU.lDf.cvp();
                break;
            }
            default: {
                if (!this.WU.lDf.abG()) break;
                this.WU.stop();
            }
        }
    }

    protected boolean cqv() {
        SFAITactic.ActionID actionID = SFAITactic.ActionID.CONFIG_COMMAND;
        if (!(this.WU.cti() instanceof ah)) {
            return false;
        }
        this.lrG = actionID;
        return true;
    }

    protected boolean b(SFVector2 sFVector2, boolean bl) {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.GO_TO;
        if (!this.WU.lDf.l(sFVector2)) {
            return false;
        }
        boolean bl2 = false;
        boolean bl3 = this.WU.ctl().pq();
        if (!(this.WU.cua() || bl3 || this.WU.ctl().ai(true))) {
            if (this.WU.ctL()) {
                bl3 = true;
            } else if (!this.WU.ctl().aj(true) && !this.WU.ctl().ak(true)) {
                bl3 = true;
            }
        }
        if (bl3) {
            this.WU.lDf.pT(bl);
            bl2 = true;
        }
        if (!(this.WU.ctL() || this.WU.cua() || bl2)) {
            if (this.j(0.2, 0.5)) {
                bl2 = this.WU.lDf.cvh();
            }
            if (this.j(0.5, 0.8)) {
                bl2 = this.WU.lDf.cvj();
            }
        }
        if (!bl2) {
            this.WU.stop();
        }
        this.lrG = actionID;
        return true;
    }

    protected boolean cqw() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.MOVE_COMMAND;
        if (!(this.WU.cti() instanceof dag)) {
            return false;
        }
        dag dag2 = (dag)this.WU.cti();
        if (dag2.ND == SFAIMoveMessage.SFAIMoveModeTypes.WALK.ordinal()) {
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.FORWARD.ordinal()) {
                this.WU.lDf.cvq();
            }
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.BACKWARD.ordinal()) {
                this.WU.lDf.cvp();
            }
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.LEFT.ordinal()) {
                this.WU.lDf.cvr();
            }
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.RIGHT.ordinal()) {
                this.WU.lDf.cvs();
            }
        }
        if (dag2.ND == SFAIMoveMessage.SFAIMoveModeTypes.RUN.ordinal()) {
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.FORWARD.ordinal()) {
                this.WU.lDf.pT(false);
            }
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.BACKWARD.ordinal()) {
                this.WU.stop();
            }
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.LEFT.ordinal()) {
                this.WU.lDf.cvb();
            }
            if (dag2.ekE == SFAIMoveMessage.SFAIMoveDirectionTypes.RIGHT.ordinal()) {
                this.WU.lDf.cvc();
            }
        }
        this.lrG = actionID;
        return true;
    }

    protected boolean cqx() {
        SFAITactic.ActionID actionID = SFAITactic.ActionID.PROPERTY_COMMAND;
        if (!(this.WU.cti() instanceof cwq)) {
            return false;
        }
        this.lrG = actionID;
        return true;
    }

    protected boolean cqy() {
        if (this.WU.lDf == null) {
            return false;
        }
        SFAITactic.ActionID actionID = SFAITactic.ActionID.ROTATE_COMMAND;
        if (!(this.WU.cti() instanceof ciy)) {
            return false;
        }
        ciy ciy2 = (ciy)this.WU.cti();
        float f = ciy2.dGu;
        f = (float)((double)f * (Math.PI / 180));
        this.WU.lDf.ks(f);
        this.lrG = actionID;
        return true;
    }

    protected boolean cqz() {
        return this.pm(true);
    }

    protected boolean cqA() {
        if (!this.WU.cua()) {
            return false;
        }
        if (this.WU.ctl().py() == null) {
            return false;
        }
        if (!this.WU.ctl().py().cae()) {
            return false;
        }
        float f = 0.2f;
        if (this.WU.ctl().py().bZX()) {
            f += 0.2f;
        }
        return hpf.btR() < (double)f;
    }

    protected boolean pm(boolean bl) {
        if (this.WU.ctl().py() == null) {
            return false;
        }
        if (!this.WU.ctl().py().bZX()) {
            return false;
        }
        float f = 0.15f;
        if (bl) {
            float f2 = this.WU.cts().bZE() / 1000.0f;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            f = (float)((double)f + 0.1 * (double)f2);
        }
        if (this.WU.ctP() || this.WU.ctJ() || this.WU.ctD() || this.WU.ctF()) {
            f += 0.15f;
        }
        return hpf.btR() < (double)f;
    }
}

