// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAICitizenStrollTactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIDiggerIdleTactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$ActionID;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$StuckMoveType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.message.ai.SFAIMoveMessage;
import spenefett.gamelogic.message.ai.SFAIMoveMessage$SFAIMoveDirectionTypes;
import spenefett.gamelogic.message.ai.SFAIMoveMessage$SFAIMoveModeTypes;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public abstract class SFAITactic {
    public SFAITactic$ActionID isd;
    private float ise;
    protected int isf = 0;
    protected int isg = 0;
    protected SFAIMonster ikg;
    protected double ish;
    protected double isi;
    protected float isj;
    protected double isk;
    protected SFAITactic$StuckMoveType isl;
    protected float ism;
    protected float isn;
    protected float iso = Float.MAX_VALUE;
    protected float isp = Float.MAX_VALUE;
    protected SFVector2 isq = new SFVector2();
    protected SFVector3 isr = new SFVector3();
    protected SFVector3 iss = new SFVector3();
    protected double ist = 4.0;
    protected boolean isu = false;
    protected boolean isv = false;
    protected SFAITactic$SFAITacticType isw;

    public static SFAITactic aaa(SFAITactic$SFAITacticType sFAITactic$SFAITacticType, SFAIMonster sFAIMonster, boolean bl) {
        switch (sFAITactic$SFAITacticType.ordinal()) {
            case 17: {
                return new bdx(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 14: {
                return new bdr(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 24: {
                return new bef(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 42: {
                return new beq(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 43: {
                return new qbm(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 44: {
                return new qbn(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 0: {
                return new bdw(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 1: {
                return new bdv(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 2: 
            case 8: {
                return new bdo(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 3: {
                return new beh(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 4: 
            case 5: {
                return new beg(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 16: {
                return new bds(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 30: {
                return new bel(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 34: {
                return new SFAIDiggerIdleTactic(sFAIMonster, sFAITactic$SFAITacticType, bl);
            }
            case 35: {
                return new bdu(sFAIMonster, sFAITactic$SFAITacticType, bl);
            }
            case 36: {
                return new ber(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 25: {
                return new bei(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 9: 
            case 45: {
                return new bes(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 6: 
            case 13: {
                return new bdq(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 28: 
            case 29: {
                return new bej(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 41: {
                return new bep(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 7: 
            case 15: 
            case 37: 
            case 38: {
                return new ben(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 10: 
            case 26: {
                return new bex(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 11: 
            case 27: {
                return new bey(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 12: {
                return new bdp(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 20: {
                return new beb(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 18: {
                return new bea(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 19: {
                return new bdz(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 23: {
                return new bee(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 21: {
                return new bed(sFAIMonster, sFAITactic$SFAITacticType, bl);
            }
            case 22: {
                return new bec(sFAIMonster, sFAITactic$SFAITacticType, bl);
            }
            case 47: {
                return new bez(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 48: {
                return new bfa(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 49: {
                return new bfb(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 50: {
                return new bdy(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 46: {
                return new bet(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 51: {
                return new bew(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 53: 
            case 54: 
            case 55: {
                return new bfc(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 52: {
                return new bfe(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 56: {
                return new bfd(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 57: {
                return new bem(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 58: {
                return new bev(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 59: 
            case 60: {
                return new beu(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 31: {
                return new bdt(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 32: {
                return new rdo(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 33: {
                return new rdn(sFAIMonster, sFAITactic$SFAITacticType);
            }
            case 61: {
                return new SFAICitizenStrollTactic(sFAIMonster, sFAITactic$SFAITacticType);
            }
        }
        return null;
    }

    public SFAITactic() {
        this.isl = SFAITactic$StuckMoveType.NO_STUCK;
    }

    public boolean def() {
        return this.isu;
    }

    public void deg() {
        ++this.isf;
    }

    public void deh() {
        ++this.isg;
    }

    public boolean css() {
        if (this.aac(0.0, 0.9)) {
            return false;
        }
        return this.ikg.css();
    }

    public boolean cst() {
        if (this.aab(0.0, 0.9)) {
            return false;
        }
        return this.ikg.cst();
    }

    public boolean csu() {
        if (this.aab(0.0, 0.9)) {
            return false;
        }
        return this.ikg.csu();
    }

    public boolean csv() {
        if (this.aab(0.0, 0.9)) {
            return false;
        }
        return this.ikg.csv();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof SFAITactic)) {
            return false;
        }
        SFAITactic sFAITactic = (SFAITactic)object;
        return !(this.isw == null ? sFAITactic.isw != null : !this.isw.equals((Object)sFAITactic.isw));
    }

    public boolean aac(SFVector3 sFVector3, boolean bl) {
        return false;
    }

    public abstract boolean ddu();

    public abstract SFVector3 ddv();

    public void czk() {
    }

    public void abs(double d) {
    }

    public int dei() {
        return this.isf;
    }

    public int czd() {
        return this.isg;
    }

    public SFAITactic$ActionID dej() {
        return this.isd;
    }

    public SFVector3 dek() {
        return this.isr;
    }

    public float del() {
        return this.iso;
    }

    public double dem() {
        return this.ist;
    }

    public SFAITactic$SFAITacticType den() {
        return this.isw;
    }

    public boolean deo() {
        return this.aab(this.isq, true);
    }

    public boolean won() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFVector3 sFVector3 = this.ikg.wnw();
        if (sFVector3 == null) {
            return false;
        }
        this.ikg.stop();
        this.ikg.ifr.acc(sFVector3);
        this.isd = SFAITactic$ActionID.TELEGRAPH_HOLD;
        return true;
    }

    public boolean dep() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.ALWAYS_LOOK_ENEMY;
        this.ikg.ifr.dct();
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean aen(float f) {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.AVOID_NEAR_ENEMY;
        float f2 = 1.0f;
        if (this.isd == sFAITactic$ActionID) {
            f2 = 1.5f;
        }
        if (this.iso > f2 * f) {
            return false;
        }
        if (!this.ikg.cte().cxu().dpe() && !this.ikg.cte().cxu().dpg() && (double)this.isj > 0.3) {
            return false;
        }
        if (this.aab(0.8, 1.0)) {
            return false;
        }
        boolean bl = false;
        this.ikg.ifr.dct();
        if (this.iso < f) {
            if (this.ikg.cum()) {
                if (this.aab(0.0, 0.4)) {
                    bl = this.ikg.ifr.dcw();
                }
            } else {
                double d = 0.2;
                double d2 = 0.4;
                double d3 = 0.6;
                if (this.ikg.cte().cxu().dpe() || this.ikg.cte().cxu().dpg()) {
                    d = 0.35;
                    d2 = 0.7;
                    d3 = 0.9;
                }
                if (this.aab(0.0, d)) {
                    bl = this.ikg.ifr.ddc();
                }
                if (this.aab(d, d2)) {
                    bl = this.ikg.ifr.dda();
                }
                if (this.aab(d2, d3)) {
                    bl = this.ikg.ifr.dcw();
                }
            }
        }
        if (!bl) {
            this.ikg.stop();
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean deq() {
        if (!(this.ikg.ctl().cys() || this.ikg.ctl().cyu() || this.ikg.ctl().cyr())) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.BAD_PATH;
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean der() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (!this.ikg.aaa(this.ikg.cte().aef(4.0f))) {
            return false;
        }
        this.ikg.crv();
        return false;
    }

    public boolean aau(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget == null) {
            return false;
        }
        if (this.ikg.ifr == null) {
            return false;
        }
        if (!this.ikg.aaa(sFAIMonsterTarget)) {
            return false;
        }
        this.ikg.crv();
        this.ikg.ifr.acc(sFAIMonsterTarget.getPosition());
        return true;
    }

    public boolean des() {
        return false;
    }

    public boolean det() {
        if (!this.ikg.ctl().cqx()) {
            return false;
        }
        return this.aab(this.ikg.csw(), false);
    }

    public boolean deu() {
        if (!this.ikg.ctl().cqx()) {
            return false;
        }
        return this.aab(this.ikg.csw(), true);
    }

    public boolean dev() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.COWARD_ATTACK;
        if (this.ikg.aad(this.ikg.cte().cxu()) && this.ikg.cte().aad(this.ism, this.isp)) {
            this.ikg.crs();
            this.ikg.aag(false, false);
        }
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dew() {
        if (!this.ikg.ctl().cqx()) {
            return false;
        }
        return this.aab(this.ikg.csx(), true);
    }

    public boolean dex() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (this.ikg.cul()) {
            return false;
        }
        if (this.ikg.cun()) {
            return false;
        }
        if (this.ikg.cte().cxu() == null) {
            return false;
        }
        if (!this.ikg.cte().cxn()) {
            return false;
        }
        if (!this.ikg.ctx()) {
            return false;
        }
        if (this.iso < 4.0f) {
            return false;
        }
        if (this.iso > 16.0f) {
            return false;
        }
        if (this.aab(0.0, 0.8)) {
            return false;
        }
        return this.ikg.csr();
    }

    public boolean dey() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (this.ikg.csr()) {
            this.dfv();
        }
        if (!this.ikg.cum()) {
            double d = -Math.PI + Math.PI * 2 * this.ish;
            this.ikg.ifr.aej((float)d);
        }
        this.ikg.stop();
        return true;
    }

    public boolean ags(boolean bl) {
        if (this.ikg.ifq == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.FLY;
        this.ikg.ifq.agm(bl);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dez() {
        return this.ags(true);
    }

    public boolean aeo(float f) {
        if (this.iso > f) {
            return false;
        }
        if (!this.ikg.cte().agj(false)) {
            return false;
        }
        return this.aab(this.isq, true);
    }

    public boolean dfa() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.FORCED_RANGE_ATTACK;
        if (this.iso < 7.5f) {
            return false;
        }
        if (this.ikg.cte().aad(this.ism, this.isp) && this.iso < 150.0f) {
            this.ikg.crt();
            this.ikg.aag(false, true);
        }
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfb() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.RAW_MAGIC_ATTACK;
        if (this.iso < this.dfe()) {
            this.ikg.crr();
            this.ikg.crv();
        }
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfc() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.FORCED_MAGIC_ATTACK;
        if (this.iso < 7.5f) {
            return false;
        }
        if (this.ikg.cte().aad(this.ism, this.isp) && this.iso < this.dfe()) {
            this.ikg.crr();
            this.ikg.aag(true, false);
        }
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfd() {
        if (this.ikg.cte().aad(this.ism, this.isp) && this.iso < this.dfe()) {
            this.ikg.crr();
            this.ikg.crv();
        }
        return true;
    }

    public boolean aep(float f) {
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.MAGIC_FROM_ABOVE;
        if (this.ism > f) {
            return false;
        }
        if (this.iso > 200.0f) {
            return false;
        }
        if (this.isp < 25.0f) {
            return false;
        }
        this.ikg.crr();
        this.ikg.crv();
        this.isd = sFAITactic$ActionID;
        return true;
    }

    private float dfe() {
        float f = 100.0f;
        float f2 = this.ikg.ctt();
        if ((double)f2 > 0.0) {
            f = f2;
        } else {
            if (this.ikg.crw() == SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT || this.ikg.crw() == SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT) {
                f = 25.0f;
            }
            if (this.ikg.crw() == SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT) {
                f = 40.0f;
            }
            if (this.ikg.crw() == SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF) {
                f = 7.5f;
            }
        }
        return 0.9f * f;
    }

    public boolean dff() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.MAGIC_OFFENSIVE;
        if (!this.ikg.cte().aad(this.ism, this.isp)) {
            return false;
        }
        if (this.iso > this.dfe()) {
            return false;
        }
        if (this.iso > 100.0f && this.ikg.ctl().cqx() && this.aab(0.0, 0.33)) {
            return false;
        }
        if (this.ikg.crw() == SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF && this.ikg.cte().aab(this.isr, 4.0f, true) && this.aab(0.4, 1.0)) {
            return false;
        }
        if (this.ikg.crw() == SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT || this.ikg.crw() == SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT) {
            if (this.aac(0.6, 1.0) && this.iso < 7.5f) {
                return false;
            }
            if (this.aac(0.4, 1.0) && this.ikg.cte().aab(this.isr, 4.0f, true)) {
                return false;
            }
        }
        this.ikg.crr();
        if (!this.ikg.aag(true, false) && this.aab(0.4, 1.0)) {
            return false;
        }
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfg() {
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.MAGIC_SELF;
        if (!this.ikg.crv()) {
            return false;
        }
        this.isd = sFAITactic$ActionID;
        return false;
    }

    public boolean dfh() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.MAGIC_SUPPORT;
        if (!this.ikg.cte().aad(this.ism, this.isp)) {
            return false;
        }
        if (this.iso > this.dfe()) {
            return false;
        }
        this.ikg.crr();
        if (!this.ikg.aag(true, false)) {
            return false;
        }
        this.ikg.ifr.dct();
        this.ikg.stop();
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean aeq(float f) {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.WATER_MELEE;
        float f2 = 0.9f;
        if (this.isd == sFAITactic$ActionID) {
            f2 = 1.0f;
        }
        if (!this.ikg.aab(this.ikg.cte().cxu(), f2)) {
            return false;
        }
        this.isd = sFAITactic$ActionID;
        if (!this.ikg.cte().aad(this.ism * f, this.isp)) {
            return false;
        }
        this.ikg.crs();
        if (this.ikg.aag(false, false)) {
            this.ikg.ifr.dct();
            this.ikg.stop();
            return true;
        }
        return false;
    }

    private boolean dfi() {
        if (this.ikg.ifr == null) {
            return false;
        }
        boolean bl = false;
        if (this.ikg.cul() && this.ikg.cuv()) {
            bl = true;
        }
        if (this.ikg.cup() && this.ikg.cuw()) {
            bl = true;
        }
        if (!bl) {
            return false;
        }
        this.ikg.ifr.dct();
        if (this.ikg.ifr.dca()) {
            this.ikg.stop();
        }
        return true;
    }

    public boolean dfj() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (!this.ikg.aad(this.ikg.cte().cxu())) {
            return false;
        }
        if (!this.ikg.cte().aad(this.ism, this.isp)) {
            return false;
        }
        this.ikg.crs();
        this.ikg.aag(false, false);
        return false;
    }

    public boolean dfk() {
        if (this.isv) {
            return false;
        }
        if (this.cst() || this.css()) {
            this.isv = true;
        }
        return true;
    }

    public boolean abt(double d) {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.RANDOM_MOVEMENT;
        if (d > 0.2) {
            d = 0.2;
        }
        if (d < 0.0) {
            d = 0.0;
        }
        boolean bl = false;
        if (!this.ikg.cum() && !this.ikg.cvc()) {
            if (this.aab(0.0, d)) {
                bl = this.ikg.ifr.ddc();
            }
            if (this.aab(d, 2.0 * d)) {
                bl = this.ikg.ifr.dda();
            }
        }
        if (this.aab(2.0 * d, 5.0 * d)) {
            bl = this.ikg.ifr.dcy();
        }
        if (!bl) {
            return false;
        }
        double d2 = Math.PI * 3 * this.isi;
        if (d2 < Math.PI * 2) {
            this.ikg.ifr.aej((float)d2);
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfl() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.RANGE_ATTACK;
        if (!this.ikg.cte().aad(this.ism, this.isp)) {
            return false;
        }
        if (this.iso > 150.0f) {
            return false;
        }
        this.ikg.crt();
        if (!this.ikg.aag(false, true) && this.aab(0.4, 1.0)) {
            return false;
        }
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfm() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.SIMPLE_PATH_READY;
        if (!this.ikg.ctl().cqx()) {
            return false;
        }
        if (this.ikg.ifr.aac(this.ikg.csw())) {
            this.ikg.ifr.ddj();
        } else {
            this.ikg.stop();
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean ukw() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (!this.ikg.ctl().cqx()) {
            return false;
        }
        if (this.ikg.ifr.aac(this.ikg.csw())) {
            this.ikg.ifr.agq(false);
        } else {
            this.ikg.stop();
        }
        this.isd = SFAITactic$ActionID.SIMPLE_PATH_READY;
        return true;
    }

    public boolean dfn() {
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.STAY_COVERED;
        if (!this.ikg.cte().cxo()) {
            return false;
        }
        this.aaa(sFAITactic$ActionID);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfo() {
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.STOP;
        this.ikg.stop();
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean dfp() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (!this.ikg.cte().cxi()) {
            return false;
        }
        if (this.dfi()) {
            return false;
        }
        this.ikg.ifr.agq(false);
        return true;
    }

    public boolean agt(boolean bl) {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.STOP_NEAR_ENEMY;
        if (this.ikg.cte().cxi()) {
            return false;
        }
        if (bl && !this.ikg.cte().agj(false)) {
            return false;
        }
        if (this.dfi()) {
            return true;
        }
        this.ikg.ifr.dct();
        boolean bl2 = false;
        if (!this.ikg.cum() && (this.ikg.cte().aae(this.isj, this.isp) || this.ikg.cte().cxu().dpe())) {
            double d = 0.2;
            double d2 = 0.4;
            if (this.ikg.cte().cxu().dpe() || this.ikg.cte().cxu().dpg()) {
                d = 0.35;
                d2 = 0.7;
            }
            if (this.aab(0.0, d)) {
                bl2 = this.ikg.ifr.ddc();
            }
            if (this.aab(d, d2)) {
                bl2 = this.ikg.ifr.dda();
            }
        }
        if (!bl2) {
            this.ikg.stop();
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    protected boolean ukx() {
        return this.isl != SFAITactic$StuckMoveType.NO_STUCK;
    }

    protected void uky() {
        if (this.isl == SFAITactic$StuckMoveType.TRY_JUMP_NOW || this.isl == SFAITactic$StuckMoveType.TRY_JUMP_LATER) {
            this.isl = SFAITactic$StuckMoveType.TRY_BACK;
        }
    }

    public boolean dfq() {
        if (this.ikg.ifr == null) {
            return false;
        }
        if (this.dfi()) {
            return true;
        }
        if (this.isl == SFAITactic$StuckMoveType.NO_STUCK) {
            return false;
        }
        boolean bl = false;
        switch (this.isl.ordinal()) {
            case 3: {
                bl = true;
                this.ikg.ifr.dcq();
                this.dfu();
                break;
            }
            case 2: {
                if (this.isk > (double)0.6f) {
                    bl = this.ikg.ifr.dcw();
                    break;
                }
                if (this.isk > (double)0.3f) {
                    bl = this.ikg.ifr.dcy();
                    break;
                }
                bl = true;
                this.ikg.ifr.dcq();
                this.dfu();
                break;
            }
            case 4: {
                bl = this.ikg.ifr.ddb();
                break;
            }
            case 5: {
                bl = this.ikg.ifr.ddd();
                break;
            }
            case 1: {
                bl = this.ikg.ifr.dcx();
            }
        }
        if (!bl) {
            this.ikg.stop();
        }
        this.isd = SFAITactic$ActionID.STUCKED;
        return true;
    }

    public boolean dfr() {
        if (this.ikg.ifs == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.SWIM;
        this.ikg.ifs.dds();
        this.isd = sFAITactic$ActionID;
        return true;
    }

    public boolean aer(float f) {
        if (this.iso > f) {
            return false;
        }
        if (!this.ikg.cte().aad(this.ism, this.isp)) {
            return false;
        }
        this.ikg.crs();
        this.ikg.aag(false, false);
        return false;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.isw == null ? 0 : this.isw.hashCode());
        return n2;
    }

    public abstract void initialize();

    public boolean aab(double d, double d2) {
        return this.ish >= d && this.ish < d2;
    }

    public boolean aac(double d, double d2) {
        return this.isi >= d && this.isi < d2;
    }

    public boolean dfs() {
        if (!this.ikg.ctl().cqx()) {
            return false;
        }
        return this.ikg.ctl().cyn();
    }

    public abstract String ddw();

    public boolean ddz() {
        return false;
    }

    public boolean dee() {
        return false;
    }

    public boolean ddx() {
        return false;
    }

    public boolean ded() {
        return false;
    }

    public abstract boolean ddy();

    public void dft() {
        this.isf = 0;
        this.isg = 0;
    }

    public void dfu() {
        this.isk = 0.0;
    }

    public void dfv() {
        this.ish = SFAIConstants.dkv();
        this.isi = SFAIConstants.dkv();
    }

    public void cww() {
        this.ikg = null;
    }

    public void dfw() {
        if (SFAIConstants.cdyl && !this.ikg.cte().cxn()) {
            return;
        }
        if (this.ikg.cte().cxu() == null) {
            return;
        }
        this.isr.copyFrom(this.ikg.cte().cbw());
        this.iss.copyFrom(this.ikg.cte().cyb());
        this.isq.copyFrom(this.ikg.cte().cxx());
        this.ise = this.ikg.cte().cyk();
        this.isn = this.ikg.cte().cyl();
        this.ism = bda.aaa(this.ikg.getPosition(), this.ikg.cta(), this.isr);
        this.isj = bda.aaa(this.isr, this.ise, this.ikg.getPosition());
        this.iso = this.ikg.cte().cxv();
        this.isp = this.ikg.ctm().distanceLength(this.isq);
    }

    public void aad(double d, double d2) {
        if (this.ikg.ifr == null) {
            return;
        }
        this.isk = this.ikg.ifr.dco() && this.isl == SFAITactic$StuckMoveType.NO_STUCK ? (this.isk += (double)(10.0f * (1.5f + SFAIConstants.dkw())) * d) : (this.isk -= d / 2.0);
        if (this.isk < 0.0) {
            this.isk = 0.0;
        }
        if (this.isk > 1.0) {
            this.isk = 1.0;
        }
        if (this.isk == 0.0) {
            this.isl = SFAITactic$StuckMoveType.NO_STUCK;
        }
        if (this.isl == SFAITactic$StuckMoveType.NO_STUCK && this.isk == 1.0) {
            int n = SFAIConstants.dkx() % 15;
            this.isl = n < 2 ? SFAITactic$StuckMoveType.TRY_BACK : (n < 3 ? SFAITactic$StuckMoveType.TRY_LEFT : (n < 4 ? SFAITactic$StuckMoveType.TRY_RIGHT : (n < 11 ? SFAITactic$StuckMoveType.TRY_JUMP_NOW : SFAITactic$StuckMoveType.TRY_JUMP_LATER)));
            if (this.ikg.cum() && (this.isl == SFAITactic$StuckMoveType.TRY_LEFT || this.isl == SFAITactic$StuckMoveType.TRY_RIGHT)) {
                this.isl = SFAITactic$StuckMoveType.TRY_BACK;
            }
            this.ikg.ctv().aaa(this.ikg.getPosition(), d2);
        }
    }

    private void aaa(SFAITactic$ActionID sFAITactic$ActionID) {
        if (this.ikg.ifr == null) {
            return;
        }
        this.ikg.ifr.dct();
        if (this.ikg.cum()) {
            this.ikg.stop();
            return;
        }
        boolean bl = this.ikg.cte().cxj();
        boolean bl2 = this.ikg.cte().cxk();
        if (this.ikg.cte().aae(this.isj, this.isp) || this.ikg.cte().cxu().dpe() && this.iso < 4.0f || this.isf > 0 && this.aac(0.0, 0.7)) {
            if (SFAIConstants.dkv() < 0.005 && bl) {
                this.ikg.ifr.ddk();
            }
            if (SFAIConstants.dkv() < 0.005 && bl2) {
                this.ikg.ifr.ddl();
            }
        }
        boolean bl3 = false;
        if (!bl || !bl2) {
            bl3 = true;
        }
        if (SFAIConstants.dkv() < 0.01) {
            bl3 = true;
        }
        if (sFAITactic$ActionID != this.isd) {
            bl3 = true;
        }
        if (bl3) {
            this.ikg.stop();
        }
    }

    protected boolean dfx() {
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.CONFIG_COMMAND;
        if (!(this.ikg.csz() instanceof ele)) {
            return false;
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    protected boolean aab(SFVector2 sFVector2, boolean bl) {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.GO_TO;
        if (!this.ikg.ifr.aac(sFVector2)) {
            return false;
        }
        boolean bl2 = false;
        boolean bl3 = this.ikg.cte().cxl();
        if (!(this.ikg.cvc() || bl3 || this.ikg.cte().agg(true))) {
            if (this.ikg.cum()) {
                bl3 = true;
            } else if (!this.ikg.cte().agh(true) && !this.ikg.cte().agi(true)) {
                bl3 = true;
            }
        }
        if (bl3) {
            this.ikg.ifr.agq(bl);
            bl2 = true;
        }
        if (!(this.ikg.cum() || this.ikg.cvc() || bl2)) {
            if (this.aac(0.2, 0.5)) {
                bl2 = this.ikg.ifr.dda();
            }
            if (this.aac(0.5, 0.8)) {
                bl2 = this.ikg.ifr.ddc();
            }
        }
        if (!bl2) {
            this.ikg.stop();
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    protected boolean dfy() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.MOVE_COMMAND;
        if (!(this.ikg.csz() instanceof SFAIMoveMessage)) {
            return false;
        }
        SFAIMoveMessage sFAIMoveMessage = (SFAIMoveMessage)this.ikg.csz();
        if (sFAIMoveMessage.afnb == SFAIMoveMessage$SFAIMoveModeTypes.WALK.ordinal()) {
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.FORWARD.ordinal()) {
                this.ikg.ifr.ddj();
            }
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.BACKWARD.ordinal()) {
                this.ikg.ifr.ddi();
            }
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.LEFT.ordinal()) {
                this.ikg.ifr.ddk();
            }
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.RIGHT.ordinal()) {
                this.ikg.ifr.ddl();
            }
        }
        if (sFAIMoveMessage.afnb == SFAIMoveMessage$SFAIMoveModeTypes.RUN.ordinal()) {
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.FORWARD.ordinal()) {
                this.ikg.ifr.agq(false);
            }
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.BACKWARD.ordinal()) {
                this.ikg.stop();
            }
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.LEFT.ordinal()) {
                this.ikg.ifr.dcu();
            }
            if (sFAIMoveMessage.afnc == SFAIMoveMessage$SFAIMoveDirectionTypes.RIGHT.ordinal()) {
                this.ikg.ifr.dcv();
            }
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    protected boolean dfz() {
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.PROPERTY_COMMAND;
        if (!(this.ikg.csz() instanceof ell)) {
            return false;
        }
        this.isd = sFAITactic$ActionID;
        return true;
    }

    protected boolean dga() {
        if (this.ikg.ifr == null) {
            return false;
        }
        SFAITactic$ActionID sFAITactic$ActionID = SFAITactic$ActionID.ROTATE_COMMAND;
        if (!(this.ikg.csz() instanceof eln)) {
            return false;
        }
        eln eln2 = (eln)this.ikg.csz();
        float f = eln2.afnh;
        f = (float)((double)f * (Math.PI / 180));
        this.ikg.ifr.aej(f);
        this.isd = sFAITactic$ActionID;
        return true;
    }

    protected boolean dgb() {
        return this.agu(true);
    }

    protected boolean dgc() {
        if (!this.ikg.cvc()) {
            return false;
        }
        if (this.ikg.cte().cxu() == null) {
            return false;
        }
        if (!this.ikg.cte().cxu().dpo()) {
            return false;
        }
        float f = 0.2f;
        if (this.ikg.cte().cxu().dpg()) {
            f += 0.2f;
        }
        return SFAIConstants.dkv() < (double)f;
    }

    protected boolean agu(boolean bl) {
        if (this.ikg.cte().cxu() == null) {
            return false;
        }
        if (!this.ikg.cte().cxu().dpg()) {
            return false;
        }
        float f = 0.15f;
        if (bl) {
            float f2 = this.ikg.ctq().ctn() / 1000.0f;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            f = (float)((double)f + 0.1 * (double)f2);
        }
        if (this.ikg.cuq() || this.ikg.cuk() || this.ikg.cud() || this.ikg.cug()) {
            f += 0.15f;
        }
        return SFAIConstants.dkv() < (double)f;
    }
}

