// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lzi
extends bem {
    public static final float lCN = 16.0f;
    public static final float lCO = 4.0f;
    public static final float lCP = 25.0f;
    public static final float lCQ = 150.0f;
    public static final float lCR = 30.0f;
    public static final float lCS = 200.0f;
    public static final float lCT = 100.0f;
    public static final float lCU = 40.0f;
    public static final float lCV = 7.5f;
    public static final float lCW = 0.5f;
    private static final float lCX = 250.0f;
    private static final float lCY = 0.0f;
    private static final int lCZ = 10;
    private static final float g = 20.0f;
    private static final float lDa = 1.5f;
    private static final double lDb = 15.0;
    private static final float lDc = 50.0f;
    private static final double lDd = 2.2;
    public cco lDe;
    public map lDf;
    public bku lDg;
    private dny lDh;
    private boolean lDi;
    private SFAICombatController.SFAIAttackInfo.AttackInfoType lDj;
    private loa lDk;
    private loa lDl;
    private boolean lDm = true;
    private boolean lDn;
    private String[] lDo;
    private yd lDp;
    private boolean lDq;
    private List lDr;
    private final float lDs = 0.05f * (1.0f + hpf.btS());
    private boolean lDt;
    private boolean lDu;
    private final Set lDv = kvs.cgA();
    private boolean lDw;
    private boolean lDx;
    private boolean lDy;
    private boolean lDz;
    private boolean lDA;
    private boolean lDB;
    private boolean lDC;
    private boolean lDD;
    private boolean lDE;
    private boolean lDF;
    private boolean lDG;
    private boolean lDH;
    private SFGUID lDI;
    private awe lDJ;
    private double lDK;
    private boolean lDL;
    private final xp lDM;
    private boolean lDN;
    private cyh bmy;
    private dny lDO;
    private dny lDP;
    private dny lDQ;
    private dny lDR;
    private dny lDS;
    private dny lDT;
    private boolean lDU;
    private int lDV;
    private fns lDW;
    private boolean lDX;
    private boolean lDY;
    private kfz lDZ;
    private kfz lEa;
    private btw lEb;
    private eal lEc;
    private boolean lEd;
    private ggh lEe;
    private final SFVector3 fnA = new SFVector3();
    private final SFVector3 lEf = new SFVector3();
    private final SFVector3 lEg = new SFVector3();
    private final SFVector2 lEh = new SFVector2();
    private final SFVector3 lEi = new SFVector3();
    private SFGameTime fbO;
    private cir nj = new cir();
    private bdb lEj;
    private boolean lEk;
    private float lEl;

    public lzi(String string, eal eal2) {
        super(string, eal2.getMessageDelegator(), eal2.ayz());
        this.lEc = eal2;
        this.lDZ = null;
        if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYi)) {
            this.lEk = true;
            this.lDM = new xp(this);
            this.lDf = new map(this);
        } else if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYa)) {
            this.lDw = true;
            this.lDM = new fzn(this);
            this.lDf = new map(this);
        } else if (hsj.bvJ().isDescendant(this.ResourceType, lft.kXT)) {
            this.lDi = true;
            this.lDM = new xp(this);
            this.lDg = new bku(this);
        } else if (hsj.bvJ().isDescendant(this.ResourceType, lft.kXX)) {
            this.lDt = true;
            this.lDM = new xp(this);
            this.lDe = new cco(this);
            if (this.ResourceType == lft.kYw) {
                this.lDu = true;
            }
        } else {
            this.lDM = null;
        }
        if (this.lDw) {
            if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYh)) {
                this.lDH = true;
            }
            if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYA)) {
                this.lDC = true;
            }
            if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYz)) {
                this.lDF = true;
            }
            if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYo)) {
                this.lDG = true;
            }
            if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYp)) {
                this.lDD = true;
            }
            if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYy)) {
                this.lDB = true;
            }
            if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYD)) {
                this.lDE = true;
            }
            if (this.ResourceType == lft.kYj) {
                this.lDA = true;
            }
            if (this.ResourceType == lft.kYu) {
                this.lDz = true;
            }
            if (this.ResourceType == lft.kYv) {
                this.lDy = true;
            }
            if (this.ResourceType == lft.kYB) {
                this.lDx = true;
            }
        }
        this.lDL = this.cmz.EI() == null;
        this.lDn = false;
    }

    public void Mh(int n) {
        this.lDv.add(n);
    }

    public boolean w(kfz kfz2) {
        if (kfz2 == null) {
            return false;
        }
        this.o(kfz2.getPosition(), this.A(kfz2));
        return true;
    }

    public void csE() {
        DfAiMeleeAim.remember(this);
        if (this.lDM == null) {
            return;
        }
        kfz kfz2 = this.lDM.py();
        if (kfz2 == null) {
            return;
        }
        float f = kfz2.bZH();
        if (!kfz2.bZS()) {
            f *= this.lDM.c(kfz2);
        }
        this.lEi.copyFrom(DfMobAim.velocity(DfAiMeleeAim.leadVelocity(kfz2.getVelocity()), this));
        if (this.lDl != null) {
            SFSkillConstants.MagicSkillCategoryTypes magicSkillCategoryTypes = this.lDl.cdA();
            switch (hpc.eAa[magicSkillCategoryTypes.ordinal()]) {
                case 1: 
                case 2: 
                case 3: {
                    this.lEi.setZero();
                    break;
                }
            }
        }
        this.n(kfz2.getPosition(), f);
    }

    public void csF() {
        DfAiMeleeAim.remember(this);
        if (this.lDM == null) {
            return;
        }
        this.w(this.lDM.py());
    }

    public void csG() {
        DfAiMeleeAim.remember(this);
        if (this.lDM == null) {
            return;
        }
        kfz kfz2 = this.lDM.py();
        if (kfz2 == null) {
            return;
        }
        float f = kfz2.bZH();
        if (!kfz2.bZS()) {
            f *= this.lDM.b(kfz2);
        }
        this.e(kfz2.getPosition(), DfMobAim.velocity(DfAiMeleeAim.leadVelocity(kfz2.getVelocity()), this), f);
    }

    public void csH() {
        this.pI(false);
    }

    public void pI(boolean bl) {
        DfDeadeyeDraw.equip(this.lDJ, this.lDh, bl, this);
    }

    public void a(kfz kfz2, int n, float f, float f2, float f3, SFAIMonster.SFAIAOEDamageSourcePosition sFAIAOEDamageSourcePosition) {
        jic jic2 = (jic)this.MessageDelegator.a(9224, this.GUID, this.MessageDelegator.getGUID());
        jic2.bt = lmr.lnI;
        jic2.SourceObjectGUID = bvd.cVR;
        jic2.TargetObjectGUID = bvd.cZl;
        jic2.IW = this.lDI;
        jic2.NG = this.ResourceType;
        jic2.IY = arc.aUa;
        jic2.IZ = 0.0f;
        jic2.Magnitude = f;
        jic2.Duration = 0.0;
        jic2.hFe = f2;
        jic2.a(SFSkillConstants.HitLocationTypes.NO_HIT);
        jic2.hQ = 1;
        jic2.EffectType = n;
        jic2.dva = 0;
        jic2.dvb = 1;
        jic2.EffectDuration = -3.0;
        jic2.SourcePosition = this.getPosition();
        switch (hpc.itT[sFAIAOEDamageSourcePosition.ordinal()]) {
            case 1: {
                SFVector3.subtract((SFVector3)kfz2.getPosition(), (SFVector3)this.getPosition(), (SFVector3)this.lEf);
                this.lEf.multiply(1.1f);
                SFVector3.add((SFVector3)this.getPosition(), (SFVector3)this.lEf, (SFVector3)this.lEf);
                break;
            }
            case 2: {
                SFVector3.subtract((SFVector3)kfz2.getPosition(), (SFVector3)this.getPosition(), (SFVector3)this.lEf);
                this.lEf.multiply(0.99f);
                SFVector3.add((SFVector3)this.getPosition(), (SFVector3)this.lEf, (SFVector3)this.lEf);
                break;
            }
            case 3: {
                this.lEf.copyFrom(SFVector3.random((SFVector3)kfz2.getPosition(), (float)0.5f));
                break;
            }
            case 4: {
                this.lEf.copyFrom(kfz2.getPosition());
                break;
            }
            default: {
                return;
            }
        }
        jic2.Position = this.lEf.createCopy();
        jic2.jAP = true;
        jic2.Radius = f3;
        jic2.cOv = new int[]{lft.kYb, lft.laN};
        jic2.dzd = null;
        jic2.cOw = lmr.lnF;
        jic2.dzf = false;
        jic2.IU = null;
        this.MessageDelegator.w((SFMessageBase)jic2);
    }

    public void a(kfz kfz2, int n, float f) {
        this.a(kfz2, n, f, null);
    }

    public void a(kfz kfz2, int n, float f, kfz kfz3) {
        if (kfz2 == null) {
            return;
        }
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = lmr.lnF;
        gsx2.SourceObjectGUID = this.GUID;
        gsx2.TargetObjectGUID = new SFGUID(bvd.jC((int)kfz2.cp().getObjectSpaceGUID()), kfz2.cp().getObjectSpaceGUID(), kfz2.cp().getObjectGUID());
        if (kfz3 == null) {
            gsx2.IW = this.lDI;
            gsx2.NG = this.ResourceType;
        } else {
            gsx2.IW = kfz3.bZO();
            gsx2.NG = kfz3.br();
        }
        gsx2.IY = arc.aUa;
        gsx2.IZ = 0.0f;
        gsx2.Magnitude = f;
        gsx2.Duration = 0.0;
        gsx2.hFe = 0.0f;
        gsx2.a(SFSkillConstants.HitLocationTypes.NO_HIT);
        gsx2.hQ = 1;
        gsx2.EffectType = n;
        gsx2.dva = 0;
        gsx2.dvb = 1;
        gsx2.EffectDuration = -3.0;
        gsx2.SourcePosition = this.getPosition();
        this.MessageDelegator.w((SFMessageBase)gsx2);
    }

    public void a(kfz kfz2, float f) {
        if (this.lEe != null) {
            this.lEe.t(kfz2);
        }
        if (this.lDM.i(kfz2) && (kfz2.bbg() || kfz2.KO() || kfz2.KL())) {
            this.kq(f);
        }
    }

    public boolean csI() {
        if (DfDeadeyeDraw.holdAttack(this)) {
            return false;
        }
        if (DfMobAim.holdCast(this)) {
            return false;
        }
        if (this.lDh == null) {
            return false;
        }
        if (this.lDl == null) {
            return false;
        }
        if (this.lDk != this.lDl) {
            return false;
        }
        DfMobAim.beforeStart(this);
        return DfMobAim.afterStart(heq.a((cyh)this.bmy, (SFGUID)this.bmu, (loa)this.lDl, (exv)this.MessageDelegator, (SFGUID)this.GUID), this);
    }

    public SFSkillConstants.MagicSkillCategoryTypes csJ() {
        if (this.lDl == null) {
            return null;
        }
        return this.lDl.cdA();
    }

    public SFSkillConstants.MagicSkillModeTypes csK() {
        if (this.lDl == null) {
            return null;
        }
        return this.lDl.cdC();
    }

    public boolean m(boolean bl, boolean bl2) {
        if (this.lDM == null) {
            return false;
        }
        if (!bl) {
            if (!this.lDm) {
                return true;
            }
            double d = 1.0;
            double d2 = 1.0;
            switch (hpc.itU[hpf.iul.ordinal()]) {
                case 1: {
                    d = 1.0;
                    d2 = 1.5;
                    break;
                }
                case 2: {
                    d = 1.0;
                    d2 = 1.0;
                    break;
                }
                case 3: {
                    d = 0.5;
                    d2 = 1.0;
                    break;
                }
                case 4: {
                    d = 0.0;
                    d2 = 1.0;
                    break;
                }
                case 5: {
                    d = 0.0;
                    d2 = 0.5;
                }
            }
            if (bl2) {
                d2 -= (double)0.1f;
            }
            double d3 = d + hpf.g((double)0.0, (double)d2);
            if (this.cua()) {
                d3 = Math.max(3.0, d3 + 3.0);
                if (this.lDh != null && this.lDh.exl != this.lDk) {
                    d3 -= 0.8;
                }
            }
            this.nj.a(this.fbO.TotalTime + d3, (Object)lzj.a((SFAITimer.SFAITimerType)SFAITimer.SFAITimerType.ATTACK, (boolean)false));
            this.lDm = false;
        }
        switch (hpc.eCy[this.cmz.EF().ordinal()]) {
            case 1: {
                if (this.lDM.pJ() && this.lDM.a(this.lDM.py())) break;
                return false;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                if (this.lDM.ps()) break;
                return false;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.csI();
        return true;
    }

    public boolean csL() {
        if (this.csM() && this.csN()) {
            return true;
        }
        if (this.csY() && this.csZ()) {
            return true;
        }
        return this.csW() && this.csX();
    }

    public boolean csM() {
        return this.lDO != null || this.lDR != null;
    }

    public boolean csN() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.ANTITANK) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.ANTITANK) != null;
    }

    public boolean csO() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.BUFF_RANGE) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.BUFF_RANGE) != null;
    }

    public boolean csP() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.BUFF_SELF) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.BUFF_SELF) != null;
    }

    public boolean csQ() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.DEBUFF_RANGE) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.DEBUFF_RANGE) != null;
    }

    public boolean csR() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.HEAL_RANGE) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.HEAL_RANGE) != null;
    }

    public boolean csS() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.HEAL_SELF) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.HEAL_SELF) != null;
    }

    public boolean csT() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.OFFENSIVE_LONG_RANGE) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.OFFENSIVE_LONG_RANGE) != null;
    }

    public boolean csU() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.OFFENSIVE_SELF) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.OFFENSIVE_SELF) != null;
    }

    public boolean csV() {
        if (heq.a((cyh)this.bmy, (dny)this.lDO, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.OFFENSIVE_SHORT_RANGE) != null) {
            return true;
        }
        return heq.a((cyh)this.bmy, (dny)this.lDR, (SFAICombatController.SpellAttackType)SFAICombatController.SpellAttackType.OFFENSIVE_SHORT_RANGE) != null;
    }

    public boolean csW() {
        return this.lDP != null || this.lDS != null;
    }

    public boolean csX() {
        if (this.lDP != null && this.lDP.exl != null) {
            return true;
        }
        return this.lDS != null && this.lDS.exl != null;
    }

    public boolean csY() {
        return this.lDQ != null || this.lDT != null;
    }

    public boolean csZ() {
        if (this.lDQ != null && this.lDQ.exj != null) {
            return true;
        }
        return this.lDT != null && this.lDT.exj != null;
    }

    public boolean cta() {
        if (this.lDL) {
            return false;
        }
        if (this.lDZ.bZF() < 0.25f) {
            return false;
        }
        return !(this.lEl < (this.lDZ.bZE() + 50.0f) * 1.5f);
    }

    public void HY(int n) {
        if (this.lDf == null) {
            return;
        }
        if (this.bmu == null) {
            return;
        }
        bpz bpz2 = (bpz)this.MessageDelegator.a(5123, this.GUID, this.bmu);
        bpz2.cl = n;
        this.MessageDelegator.w((SFMessageBase)bpz2);
    }

    public void cleanUp() {
        super.cleanUp();
        for (Integer n : this.lDv) {
            ie.fF().aj(n.intValue());
        }
        if (this.lDe != null) {
            this.lDe.terminate();
        }
        this.lDe = null;
        if (this.lDf != null) {
            this.lDf.terminate();
        }
        this.lDf = null;
        if (this.lDg != null) {
            this.lDg.terminate();
        }
        this.lDg = null;
        this.lDk = null;
        this.lDl = null;
        this.lDj = null;
        if (this.lDM != null) {
            this.lDM.terminate();
        }
        if (this.lEb != null) {
            this.lEb.terminate();
        }
        if (this.lDJ != null) {
            this.lDJ.terminate();
        }
        if (this.lEj != null) {
            this.lEj.terminate();
        }
        if (this.lDW != null) {
            this.lDW.terminate();
        }
        if (this.lEe != null) {
            this.lEe.terminate();
        }
        this.lDZ = null;
        this.lEc = null;
        this.nj.clear();
        this.nj = null;
        if (this.lDr != null) {
            this.lDr.clear();
        }
        this.lDr = null;
        if (this.lDh != null) {
            this.lDh.terminate();
        }
        this.lDh = null;
        if (this.lDO != null) {
            this.lDO.terminate();
        }
        this.lDO = null;
        if (this.lDP != null) {
            this.lDP.terminate();
        }
        this.lDP = null;
        if (this.lDQ != null) {
            this.lDQ.terminate();
        }
        this.lDQ = null;
        if (this.lDR != null) {
            this.lDR.terminate();
        }
        this.lDR = null;
        if (this.lDS != null) {
            this.lDS.terminate();
        }
        this.lDS = null;
        if (this.lDT != null) {
            this.lDT.terminate();
        }
        this.lDT = null;
    }

    public void ctb() {
        this.lDV = 0;
    }

    public int ctc() {
        return this.lEc.azd();
    }

    public boolean ctd() {
        return this.lDX;
    }

    public boolean cte() {
        if (!this.cty()) {
            return false;
        }
        Integer n = (Integer)this.lDr.get(hpf.zV((int)this.lDr.size()));
        if (n == null) {
            return false;
        }
        if (this.fbO.TotalTime < this.lDK) {
            return false;
        }
        this.lDK = this.fbO.TotalTime + hpf.btR() + 3.0;
        eyq eyq2 = (eyq)this.MessageDelegator.a(16643, this.GUID, this.bmu);
        eyq2.UL = n;
        this.MessageDelegator.w((SFMessageBase)eyq2);
        return true;
    }

    public void ag(SFGameTime sFGameTime) {
        this.fbO = sFGameTime;
        if (this.cmA) {
            return;
        }
        this.cup();
        if (!this.ctZ()) {
            return;
        }
        if (!this.cuo()) {
            return;
        }
        this.cuw();
        DfMobAim.sampleCharge(this);
        DfDeadeyeDraw.tick(this);
        DfGroundMobStability.patrolTick(this);
        this.cus();
        if (this.lEd) {
            this.stop();
        } else if (this.lEe != null) {
            this.lEe.P(this.fbO);
            this.lEe.z(this.fbO);
        }
    }

    public boolean cpA() {
        if (!this.lDn) {
            return false;
        }
        if (!this.lDZ.caa()) {
            return false;
        }
        return heq.a((awe)this.lDJ, (lof[])this.lDZ.bZB());
    }

    public boolean cpB() {
        if (!this.lDn) {
            return false;
        }
        if (this.lDZ.bZF() > 0.33f) {
            return false;
        }
        return heq.a((awe)this.lDJ);
    }

    public boolean cpC() {
        if (!this.lDn) {
            return false;
        }
        if (this.lDZ.bZK() > 0.33f) {
            return false;
        }
        return heq.b((awe)this.lDJ);
    }

    public boolean cpD() {
        if (!this.lDn) {
            return false;
        }
        if (this.lDZ.bZR() > 0.33f) {
            return false;
        }
        return heq.c((awe)this.lDJ);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (((Object)((Object)this)).getClass() != object.getClass()) {
            return false;
        }
        lzi lzi2 = (lzi)((Object)object);
        return !(this.GUID == null ? lzi2.GUID != null : !this.GUID.equals((Object)lzi2.GUID));
    }

    public SFVector2 ctf() {
        return DfAiMeleeAim.waypoint(this, this.lDW);
    }

    public SFVector2 ctg() {
        if (this.lDW.aRs()) {
            return null;
        }
        if (this.j(this.k(this.lDW.aRr()))) {
            this.lDW.next();
        }
        return this.k(this.lDW.aRr());
    }

    public Collection cth() {
        return this.lEc.ayA();
    }

    public yd cti() {
        return this.lDp;
    }

    public float bZC() {
        return this.lDZ.bZC();
    }

    public SFGUID ctj() {
        return this.bmu;
    }

    public SFGUID ctk() {
        return this.cmv;
    }

    public SFVector3 pk() {
        return this.lEc.pk();
    }

    public xp ctl() {
        return this.lDM;
    }

    public fzn ctm() {
        if (this.lDM instanceof fzn) {
            return (fzn)this.lDM;
        }
        return null;
    }

    public cyh ctn() {
        return this.bmy;
    }

    public auo cto() {
        return this.cmz;
    }

    public int ayK() {
        return this.lEc.ayK();
    }

    public SFVector3 bZM() {
        if (this.lDZ == null) {
            return null;
        }
        return this.lDZ.bZM();
    }

    public int ctp() {
        return this.lDV;
    }

    public fns ctq() {
        return this.lDW;
    }

    public SFVector3 getPosition() {
        if (this.lDZ == null) {
            return null;
        }
        return this.lDZ.getPosition();
    }

    public SFVector2 bZN() {
        if (this.lDZ == null) {
            return null;
        }
        return this.lDZ.bZN();
    }

    public SFVector3 ctr() {
        return this.lEc.ayz();
    }

    public jei getRotation() {
        if (this.lDZ == null) {
            return null;
        }
        return this.lDZ.getRotation();
    }

    public kfz cts() {
        return this.lDZ;
    }

    public btw ctt() {
        return this.lEb;
    }

    public eqw ctu() {
        return this.lEc.ayB();
    }

    public float ctv() {
        if (this.lDl == null) {
            return -1.0f;
        }
        int n = hsj.bvK().getType(this.lDl.getName());
        if (n < 0) {
            return -1.0f;
        }
        htv htv2 = new htv(n, 0);
        aod aod2 = (aod)hsj.bvT().get(htv2);
        if (aod2 == null) {
            return -1.0f;
        }
        return aod2.bG();
    }

    public SFGameTime ayN() {
        return this.fbO;
    }

    public bdb ctw() {
        return this.lEj;
    }

    public boolean ctx() {
        return this.lDk != null;
    }

    public boolean cty() {
        return this.lDr != null && !this.lDr.isEmpty();
    }

    public int ctz() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.GUID == null ? 0 : this.GUID.hashCode());
        return n2;
    }

    public boolean j(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return true;
        }
        this.lEf.x = sFVector2.x;
        this.lEf.y = this.lDZ.getPosition().y;
        this.lEf.z = sFVector2.y;
        return this.dk(this.lEf);
    }

    public boolean x(kfz kfz2) {
        return this.lEc.o(kfz2);
    }

    public void ctA() {
        ++this.lDV;
    }

    public boolean EL() {
        return this.cmz.EL();
    }

    public boolean ctB() {
        if (this.lDM == null) {
            return false;
        }
        return this.lDM.pJ();
    }

    public boolean ctC() {
        return this.lDu;
    }

    public boolean ctD() {
        return this.lDx;
    }

    public boolean ctE() {
        return this.lDy;
    }

    public boolean ctF() {
        return this.lDz;
    }

    public boolean ctG() {
        return this.lDA;
    }

    public boolean ctH() {
        return this.lDB;
    }

    public boolean ctI() {
        return this.lDC;
    }

    public boolean ctJ() {
        return this.lDD;
    }

    public boolean ctK() {
        return this.cmz.EO();
    }

    public boolean ctL() {
        return this.cmz.EJ() == SFAIMonsterInfo.SpecialTypes.QUADRUPED;
    }

    public boolean ctM() {
        return this.cmz.EM();
    }

    public boolean ctN() {
        return this.lDF;
    }

    public boolean ctO() {
        return this.cmz.EN();
    }

    public boolean ctP() {
        return this.lDG;
    }

    public boolean ctQ() {
        return this.dk(this.lEc.pk());
    }

    public boolean ctR() {
        return this.a(SFAICombatController.SFAIAttackInfo.AttackInfoType.MAGIC);
    }

    public boolean ctS() {
        if (this.lDl == null) {
            return false;
        }
        if (this.lDj != SFAICombatController.SFAIAttackInfo.AttackInfoType.MAGIC) {
            return false;
        }
        return heq.j((loa)this.lDl);
    }

    public boolean ctT() {
        return this.lDl != null && this.lDj == SFAICombatController.SFAIAttackInfo.AttackInfoType.MELEE && this.lDh != null && this.lDl != this.lDh.exf && this.lDl != this.lDh.exl && this.lDl != this.lDh.exm && this.lDl != this.lDh.exn;
    }

    public boolean ctU() {
        return this.a(SFAICombatController.SFAIAttackInfo.AttackInfoType.MELEE);
    }

    public boolean ctV() {
        return this.a(SFAICombatController.SFAIAttackInfo.AttackInfoType.MELEE) && this.lDh != null && this.lDl != this.lDh.exf;
    }

    public boolean ctW() {
        return this.a(SFAICombatController.SFAIAttackInfo.AttackInfoType.RANGE);
    }

    public boolean l(SFVector3 sFVector3, float f) {
        float f2 = sFVector3.distanceLength(this.asR());
        return f2 < this.adT() - f;
    }

    public boolean m(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return true;
        }
        float f2 = sFVector3.distanceLength(this.asR());
        float f3 = this.adT() * f;
        return f2 < this.adT() - f3;
    }

    public boolean dh(SFVector3 sFVector3) {
        return this.p(sFVector3, 0.15f);
    }

    public boolean di(SFVector3 sFVector3) {
        return this.p(sFVector3, 0.05f);
    }

    public boolean ctX() {
        if (this.lDZ == null) {
            return false;
        }
        return this.m(this.lDZ.getPosition(), this.lDs);
    }

    public boolean ctY() {
        return this.lEc.ayR();
    }

    public boolean ayQ() {
        return this.lEc.ayQ();
    }

    public boolean ctZ() {
        if (this.lDZ == null) {
            return false;
        }
        return !this.lDZ.bZV();
    }

    public boolean cua() {
        return this.lEk;
    }

    public void y(kfz kfz2) {
        if (!kfz2.bbg()) {
            return;
        }
        this.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_END, kfz2);
        this.lDX = true;
    }

    public void a(SFVector3 sFVector3, float f) {
        ayr ayr2 = (ayr)this.MessageDelegator.ef(1033);
        ayr2.i(this.GUID);
        ayr2.ey(false);
        ayr2.mP(false);
        ayr2.b(false);
        ayr2.gz(1);
        ayr2.c(this.MessageDelegator.DT());
        ayr2.setRadius(f);
        ayr2.gB(5);
        ayr2.gA(5);
        ayr2.setPosition(sFVector3);
        ayr2.setRotation(new SFVector3());
        this.MessageDelegator.a((jad)ayr2);
    }

    public boolean z(kfz kfz2) {
        return DfAiMeleeAim.inRange(this.b(kfz2, 1.0f), this, kfz2);
    }

    public boolean b(kfz kfz2, float f) {
        float f2;
        if (this.lDZ == null) {
            return false;
        }
        if (kfz2 == null) {
            return false;
        }
        this.lEf.copyFrom(this.lDZ.getPosition());
        this.lEg.copyFrom(kfz2.getPosition());
        this.lEf.y += this.lDZ.bZG();
        this.lEg.y += this.A(kfz2);
        float f3 = 0.1f;
        if (f == 1.0f) {
            if (kfz2.bZS()) {
                f3 = 3.5f;
            }
            if (kfz2.KO()) {
                f3 = 0.9f;
            }
        }
        if (kfz2.bZA() > 10.0f) {
            f3 = 10.0f;
        }
        return (f2 = SFVector3.distance((SFVector3)this.lEf, (SFVector3)this.lEg) - f3) < f * this.cuq();
    }

    public void B(int n, float f) {
        if (!this.lDt) {
            return;
        }
        if (this.bmu == null) {
            return;
        }
        dcb dcb2 = (dcb)this.MessageDelegator.a(13335, this.GUID, this.bmu);
        dcb2.eng = n;
        dcb2.enh = f;
        this.MessageDelegator.w((SFMessageBase)dcb2);
    }

    public void g(int n, Object object) {
        ans ans2 = (ans)this.MessageDelegator.a(13329, this.GUID, this.bmt);
        ans2.RV = 8;
        ans2.AttributeType = n;
        ans2.aLb = nc.bf(n);
        ans2.aLa = String.valueOf(object);
        this.MessageDelegator.w((SFMessageBase)ans2);
    }

    public boolean cub() {
        return this.lDY;
    }

    public void cuc() {
        this.g(10992, Float.valueOf(1.0f));
        this.g(1328, this.cmz.EI());
        int n = nc.k(352, 4);
        int n2 = nc.k(352, 2);
        int n3 = 352;
        float f = this.lDZ.bZE() * 1.25f;
        this.g(n, Float.valueOf(f));
        this.g(n2, Float.valueOf(f));
        this.g(352, Float.valueOf(f));
        int n4 = nc.k(208, 4);
        int n5 = nc.k(208, 2);
        int n6 = 208;
        this.g(n4, Float.valueOf(this.lDZ.bZx() * 1.5f));
        this.g(n5, Float.valueOf(this.lDZ.bZx() * 1.5f));
        this.g(208, Float.valueOf(this.lDZ.bZx() * 1.5f));
        int n7 = nc.k(160, 4);
        int n8 = nc.k(160, 2);
        int n9 = 160;
        this.g(n7, Float.valueOf(this.lDZ.cah() * 1.5f));
        this.g(n8, Float.valueOf(this.lDZ.cah() * 1.5f));
        this.g(160, Float.valueOf(this.lDZ.cah() * 1.5f));
        int n10 = nc.k(176, 4);
        int n11 = nc.k(176, 2);
        int n12 = 176;
        this.g(n10, Float.valueOf(this.lDZ.cai() * 1.5f));
        this.g(n11, Float.valueOf(this.lDZ.cai() * 1.5f));
        this.g(176, Float.valueOf(this.lDZ.cai() * 1.5f));
        this.a(lut.lyP, this.getPosition());
        this.lDL = true;
    }

    public void cud() {
        if (DfDeadeyeDraw.holdSwap(this)) {
            return;
        }
        if (this.lDk == this.lDl) {
            return;
        }
        if (this.lDl != null && !this.lDl.coi()) {
            float f = this.lDZ.bZC();
            this.fnA.x = (float)(-Math.sin(f));
            this.fnA.y = 0.0f;
            this.fnA.z = (float)(-Math.cos(f));
            len.c((SFGUID)this.bmu, (jei)jei.cy((SFVector3)this.fnA));
            heq.c((cyh)this.bmy, (SFGUID)this.bmu, (loa)this.lDl, (exv)this.MessageDelegator, (SFGUID)this.GUID);
            return;
        }
        this.lDl = this.lDk;
        this.lDj = this.lDh.exo;
    }

    public SFVector3 kp(float f) {
        float f2 = hpf.btS() * (this.adT() - f);
        if (f2 < 0.0f) {
            return this.asR();
        }
        SFVector3 sFVector3 = this.asR().createCopy();
        float f3 = (float)(2.0 * hpf.btR() * Math.PI);
        sFVector3.x = (float)((double)sFVector3.x + (double)f2 * Math.cos(f3));
        sFVector3.z = (float)((double)sFVector3.z + (double)f2 * Math.sin(f3));
        return sFVector3;
    }

    public void d(bzm bzm2) {
        switch (hpc.fEM[bzm2.ZU().ordinal()]) {
            case 1: {
                this.e((fsm)bzm2.ZT());
                break;
            }
            case 2: {
                if (this.lEe == null || !this.lEe.a((SFVector3)bzm2.ZT(), true)) break;
                break;
            }
            case 3: {
                if (this.lEe != null && this.lEe.a((SFVector3)bzm2.ZT(), false) || !(this.lDM instanceof fzn)) break;
                ((fzn)this.lDM).h((SFVector3)bzm2.ZT(), 2.0f);
                break;
            }
            case 4: {
                this.nj.a(this.fbO.TotalTime + 15.0, (Object)lzj.a((SFAITimer.SFAITimerType)SFAITimer.SFAITimerType.NO_SOURCE, (boolean)false));
                this.lDU = true;
                this.lDW.b(bzm2.ZU(), (SFVector2[])bzm2.ZT());
                break;
            }
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                this.lDU = false;
                this.lDW.b(bzm2.ZU(), (SFVector2[])bzm2.ZT());
                break;
            }
        }
        bzm2 = null;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13314: {
                this.a((dbo)sFMessageBase);
                break;
            }
            case 13315: {
                this.ct();
                break;
            }
            case 12805: {
                this.a((liw)sFMessageBase);
                break;
            }
            case 13317: {
                this.a((lkc)sFMessageBase);
                break;
            }
            case 13313: {
                if (this.lDM != null) {
                    dzo.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_SYSTEM, this.cth(), this.MessageDelegator, this.GUID, this.ResourceType, this.lDZ.getDisplayName(), ((fhf)sFMessageBase).aOO());
                }
                fhf fhf2 = (fhf)this.MessageDelegator.a(13313, this.GUID, sFMessageBase.caD());
                fhf2.iR("LOL");
                this.MessageDelegator.w((SFMessageBase)fhf2);
                break;
            }
            case 13323: {
                this.b((yd)((dag)sFMessageBase));
                break;
            }
            case 13324: {
                this.b((yd)((ciy)sFMessageBase));
                break;
            }
            case 13322: {
                this.b((yd)((ah)sFMessageBase));
                break;
            }
            case 13326: {
                this.b((yd)((cwq)sFMessageBase));
                break;
            }
            case 13316: {
                this.sr("Player wants me to DIE!");
                break;
            }
            case 13327: {
                break;
            }
            case 13328: {
                if (this.lDM == null) break;
                this.lDM.pI();
                break;
            }
            case 12548: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.getResult() != 0) {
            return;
        }
        switch (sFResponseBase.azW()) {
            case 4873: {
                break;
            }
            case 4870: {
                if (!(this.lDM instanceof fzn)) break;
                ((fzn)this.lDM).b((cjl)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void Mi(int n) {
        this.lDv.remove(n);
    }

    public void a(boolean bl, SFAICombatController.SpellAttackType spellAttackType) {
        this.a(bl, spellAttackType, SFAICombatController.PhysicalAttackType.NORMAL);
    }

    public void a(boolean bl, SFAICombatController.SpellAttackType spellAttackType, SFAICombatController.PhysicalAttackType physicalAttackType) {
        this.lDk = null;
        if (bl) {
            this.lDk = heq.a((cyh)this.bmy, (dny)this.lDh, (SFAICombatController.SpellAttackType)spellAttackType, (SFAICombatController.PhysicalAttackType)physicalAttackType);
        }
    }

    public boolean dj(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        return this.lEc.d(this.cmv, sFVector3.createCopy());
    }

    public boolean sr(String string) {
        if (this.cmA) {
            return true;
        }
        if (this.bmt == null) {
            hpf.aP.error("Cannot send SFSystemSessionEndMessage");
            return false;
        }
        this.Kr();
        return true;
    }

    public void v(String string, boolean bl) {
        this.a(string, null, lut.lyJ, bl);
    }

    public void a(String string, SFVector3 sFVector3, int n, boolean bl) {
        this.lDU = false;
        this.lDq = false;
        if (this.cmA) {
            return;
        }
        if (this.lDf == null) {
            return;
        }
        if (!this.cut()) {
            this.Mj(0);
        }
        if (n >= 0) {
            this.a(n, this.getPosition());
        }
        SFVector3 sFVector32 = sFVector3 == null ? this.lEc.m(this.lDM.py()) : sFVector3.createCopy();
        this.lDf.cO(sFVector32);
        this.lDZ.cO(sFVector32);
        if (this.lEe != null && bl) {
            this.lEe.aeG();
        }
    }

    public void d(SFVector3 sFVector3, boolean bl) {
        this.lDW.b(SFAIInternalMessage.SFAIInternalMessageTypes.PATH_PENDING, null);
        if (sFVector3 == null) {
            return;
        }
        this.lEc.a(sFVector3, this.cmv, this.lDZ.getPosition(), bl);
    }

    public void pJ(boolean bl) {
        this.lDW.b(SFAIInternalMessage.SFAIInternalMessageTypes.PATH_PENDING, null);
        this.lEc.a(this.cmv, this.lDZ.getPosition(), bl);
    }

    public void cue() {
        this.lDU = false;
    }

    public void cuf() {
        this.lDX = false;
    }

    public boolean cug() {
        if (this.lDO != null) {
            this.lDh = this.lDO;
        } else if (this.lDR != null) {
            this.lDh = this.lDR;
        } else {
            return false;
        }
        this.pN(false);
        return true;
    }

    public boolean cuh() {
        if (this.lDP != null) {
            this.lDh = this.lDP;
        } else if (this.lDS != null) {
            this.lDh = this.lDS;
        } else {
            return false;
        }
        this.pN(true);
        return true;
    }

    public boolean cui() {
        if (this.lDQ != null) {
            this.lDh = this.lDQ;
        } else if (this.lDT != null) {
            this.lDh = this.lDT;
        } else {
            return false;
        }
        this.pN(false);
        return true;
    }

    public void a(SFChatConstants.ChatNotificationType chatNotificationType, kfz kfz2) {
        if (this.lDM == null) {
            return;
        }
        switch (hpc.hoA[chatNotificationType.ordinal()]) {
            case 1: 
            case 2: {
                Collection collection = this.lDM.a(this.lDZ.getPosition(), 40.0f, false, null);
                if (collection.isEmpty()) break;
                dzo.a(chatNotificationType, collection, this.MessageDelegator, this.GUID, this.ResourceType, this.lDZ.getDisplayName());
                break;
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                cxo cxo2;
                if (kfz2 == null || !kfz2.bbg() || (cxo2 = this.lEc.n(kfz2)) == null) break;
                this.lDo = new String[SFAIChatManager.SFAIChatParameters.Values.size()];
                Object object = SFAIChatManager.SFAIChatParameters.Values.iterator();
                while (object.hasNext()) {
                    SFAIChatManager.SFAIChatParameters sFAIChatParameters = (SFAIChatManager.SFAIChatParameters)object.next();
                    int n = SFAIChatManager.SFAIChatParameters.getArrayPositionForParameter((SFAIChatManager.SFAIChatParameters)sFAIChatParameters);
                    switch (hpc.hBM[sFAIChatParameters.ordinal()]) {
                        case 1: {
                            this.lDo[n] = this.lDZ.getDisplayName();
                            break;
                        }
                        case 2: {
                            this.lDo[n] = cxo2.FirstName;
                            break;
                        }
                        case 3: {
                            this.lDo[n] = cxo2.LastName;
                            break;
                        }
                        case 4: {
                            this.lDo[n] = kfz2.bZD();
                            break;
                        }
                        case 5: {
                            this.lDo[n] = kfz2.aRk();
                        }
                    }
                }
                dzo.a(chatNotificationType, kfz2, this.MessageDelegator, this.GUID, this.ResourceType, this.lDo);
                if (!(hpf.btR() > 0.2) || (object = this.lDM.a(this.lDZ.getPosition(), 40.0f, false, kfz2)).isEmpty()) break;
                dzo.a(chatNotificationType, (Collection)object, this.MessageDelegator, this.GUID, this.ResourceType, this.lDo);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void pK(boolean bl) {
        this.g(10960, bl);
    }

    public void Mj(int n) {
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.ey(false);
        igp2.mP(false);
        igp2.i(this.GUID);
        igp2.c(this.cmv);
        igp2.Cn(128);
        igp2.brS = n;
        this.MessageDelegator.a((jad)igp2);
    }

    public void ao(double d) {
        this.lEc.ao(d);
    }

    public void pL(boolean bl) {
        this.g(5552, bl);
    }

    public void cuj() {
        heq.b((awe)this.lDJ, (dny)this.lDh);
    }

    public void stop() {
        if (this.lDf != null) {
            this.lDf.Qx();
        }
        if (this.lDe != null) {
            this.lDe.Qx();
        }
    }

    public String toString() {
        return null;
    }

    public void cuk() {
        heq.c((awe)this.lDJ, (dny)this.lDh);
    }

    public void cul() {
        dsh dsh2 = new dsh();
        dsh2.mP(false);
        dsh2.ey(false);
        dsh2.mN(false);
        dsh2.c(this.GUID);
        dsh2.i(this.GUID);
        dsh2.eCD = true;
        dsh2.eCF = 2.0f;
        dsh2.eCE = 3;
    }

    protected void a(dbo dbo2) {
        if (this.bmt == null || this.cmv == null || this.bmu == null || this.cmu == null) {
            hpf.aP.error("Character cannot be created. GUIDAISession:" + this.bmt + " GUIDMeshObject:" + this.cmv + " GUIDCharacterObject:" + this.bmu + " GUIDInventory:" + this.cmu + " Message:" + dbo2);
            assert (false);
            this.sr("CHARACTER GUIDS ARE NULL!");
            return;
        }
        this.bmy = dbo2.emm;
        this.lDZ = this.lEc.fO(this.cmv);
        if (this.lDZ == null || !this.lDZ.px()) {
            this.nj.a(this.fbO.TotalTime + 3.0, (Object)lzj.a((SFAITimer.SFAITimerType)SFAITimer.SFAITimerType.MONSTER_INITIALISATION_TAKE1, (boolean)false));
            this.nj.a(this.fbO.TotalTime + 5.0, (Object)lzj.a((SFAITimer.SFAITimerType)SFAITimer.SFAITimerType.MONSTER_INITIALISATION_TAKE2, (boolean)false));
            this.nj.a(this.fbO.TotalTime + 8.0, (Object)lzj.a((SFAITimer.SFAITimerType)SFAITimer.SFAITimerType.MONSTER_INITIALISATION_TAKE3, (boolean)false));
        } else {
            this.pM(true);
        }
    }

    protected void a(lkc lkc2) {
        super.a(lkc2);
        if (!this.lEc.fR(this.cmv)) {
            this.sr("Spawnpoint has no trace of me!");
            return;
        }
        len.c((SFGUID)this.bmu, (jei)new jei(0.0f, 0.0f, 0.0f));
    }

    protected void ct() {
        super.ct();
        glo.a((SFAISpawnpointLimiter.SFAISpawnpointLimiterCounter)SFAISpawnpointLimiter.SFAISpawnpointLimiterCounter.COUNT_DOWN);
    }

    private float cum() {
        float f = 100.0f;
        float f2 = (this.lDZ.bZE() + 100.0f) / 400.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f3 = 1.0f - f2;
        return f3 *= 0.2f + Math.min(0.8f, this.lDZ.bZH());
    }

    private void n(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return;
        }
        double d = 0.2;
        this.lEf.copyFrom(sFVector3);
        this.lEf.x = (float)((double)this.lEf.x + DfMobAim.nativeOffset(0.0, d += (double)(this.cum() * 0.5f), this));
        this.lEf.y = (float)((double)this.lEf.y + ((double)f + DfMobAim.nativeOffset(0.0, d, this)));
        this.lEf.z = (float)((double)this.lEf.z + DfMobAim.nativeOffset(0.0, d, this));
        this.lEg.copyFrom(this.lDZ.getPosition());
        this.lEg.y += this.lDZ.bZH();
        float f2 = SFVector3.distance((SFVector3)this.lEg, (SFVector3)this.lEf);
        if (!this.lEi.isZero()) {
            float f3 = this.cur();
            float f4 = f2 / f3;
            this.lEi.multiply(DfAiMeleeAim.leadTime(f4, this.lEg, this.lEf, this.lEi, f3));
            this.lEf.add(this.lEi);
        }
        SFVector3.subtract((SFVector3)this.lEf, (SFVector3)this.lEg, (SFVector3)this.fnA);
        this.fnA.normalize();
        len.c((SFGUID)this.bmu, (jei)jei.cy((SFVector3)this.fnA));
    }

    private void o(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return;
        }
        this.lEf.copyFrom(sFVector3);
        this.lEg.copyFrom(this.lDZ.getPosition());
        this.lEf.y = (float)((double)this.lEf.y + (double)f * hpf.g((double)1.0, (double)0.2f));
        this.lEg.y += this.lDZ.bZG();
        SFVector3.subtract((SFVector3)this.lEf, (SFVector3)this.lEg, (SFVector3)this.fnA);
        this.fnA.normalize();
        len.c((SFGUID)this.bmu, (jei)jei.cy((SFVector3)this.fnA));
    }

    private void e(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        float f2;
        float f3;
        float f4;
        if (sFVector3 == null) {
            return;
        }
        if (sFVector32 == null) {
            this.lEi.set(0.0f, 0.0f, 0.0f);
        } else {
            this.lEi.copyFrom(sFVector32);
        }
        this.lEf.copyFrom(sFVector3);
        this.lEg.copyFrom(this.lDZ.getPosition());
        this.lEg.y += this.lDZ.bZH();
        double d = 0.25;
        if (this.lDf != null && this.lDf.abG()) {
            d = 0.35;
        }
        this.lEf.x = (float)((double)this.lEf.x + DfMobAim.nativeOffset(0.0, d += (double)this.cum(), this));
        this.lEf.y = (float)((double)this.lEf.y + ((double)f + DfMobAim.nativeOffset(0.0, d, this)));
        this.lEf.z = (float)((double)this.lEf.z + DfMobAim.nativeOffset(0.0, d, this));
        float f5 = this.c(this.lDh);
        float f6 = (float)Math.sqrt((this.lEg.x - this.lEf.x) * (this.lEg.x - this.lEf.x) + (this.lEg.z - this.lEf.z) * (this.lEg.z - this.lEf.z));
        float f7 = f6 * f6;
        float f8 = f7 - 4.0f * (f4 = 10.0f * f7 / (f3 = f5 * f5)) * (f4 + (f2 = this.lEf.y - this.lEg.y));
        if (f8 >= 0.0f) {
            f8 = (float)Math.sqrt(f8);
            float f9 = (f6 + f8) / (2.0f * f4);
            float f10 = (f6 - f8) / (2.0f * f4);
            float f11 = Math.min(f9, f10);
            this.lEf.y += f11 * f6 - f2;
            this.lEi.multiply((float)Math.sqrt(f7 + f11 * f11 * f7) / f5);
            this.lEf.add(this.lEi);
        }
        SFVector3.subtract((SFVector3)this.lEf, (SFVector3)this.lEg, (SFVector3)this.fnA);
        this.fnA.normalize();
        len.c((SFGUID)this.bmu, (jei)jei.cy((SFVector3)this.fnA));
    }

    private void cun() {
        this.b(this.lDP);
        this.b(this.lDS);
        this.b(this.lDQ);
        this.b(this.lDT);
        this.b(this.lDO);
        this.b(this.lDR);
    }

    private void b(dny dny2) {
        if (dny2 == null) {
            return;
        }
    }

    private boolean cuo() {
        if (this.lDN) {
            return true;
        }
        if (this.lEb == null || !this.lEb.px()) {
            return false;
        }
        if (this.lDJ == null || !this.lDJ.px()) {
            return false;
        }
        if (this.lDM != null && !this.lDM.px()) {
            return false;
        }
        this.lDS = heq.e((awe)this.lDJ, (btw)this.lEb);
        this.lDP = heq.b((awe)this.lDJ, (btw)this.lEb);
        this.lDT = heq.f((awe)this.lDJ, (btw)this.lEb);
        this.lDQ = heq.c((awe)this.lDJ, (btw)this.lEb);
        this.lDR = heq.d((awe)this.lDJ, (btw)this.lEb);
        this.lDO = heq.a((awe)this.lDJ, (btw)this.lEb);
        this.lDh = null;
        this.cun();
        if (!this.cuh() && !this.cui()) {
            this.cug();
        }
        this.lDr = this.bmy.adW();
        this.lDN = true;
        if (this.lEb.jm(arc.aQC) != null) {
            this.lDn = true;
        }
        return true;
    }

    private void cup() {
        hkg hkg2 = (hkg)this.nj.V(this.fbO.TotalTime);
        if (hkg2 == null) {
            return;
        }
        switch (hpc.cIG[hkg2.brR().ordinal()]) {
            case 1: {
                this.pM(false);
                break;
            }
            case 2: {
                this.pM(false);
                break;
            }
            case 3: {
                this.pM(true);
                break;
            }
            case 4: {
                this.lDm = true;
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                this.cuv();
                break;
            }
            case 7: {
                if (!this.lDq) break;
                this.v("Monster drowned", true);
                break;
            }
            case 8: {
                if (!this.lDU) break;
                this.v("Monster outside navmesh", true);
                break;
            }
        }
    }

    private void pM(boolean bl) {
        if (this.lDN) {
            return;
        }
        this.lDZ = this.lEc.fO(this.cmv);
        if (this.lDZ == null || !this.lDZ.px()) {
            if (bl) {
                this.sr("Initialisation timed out!!!");
                this.lDY = true;
            }
            return;
        }
        this.cuu();
        ans ans2 = (ans)this.MessageDelegator.a(13329, this.GUID, this.bmt);
        ans2.RV = 3;
        float f = 4.5f - 2.0f * (this.lDZ.bZz() - 0.0f) / 250.0f;
        if (this.lDG || this.lDD || this.ctM()) {
            f = 1.5f;
        }
        ans2.aKX = f;
        ans2.aKY = f;
        this.MessageDelegator.w((SFMessageBase)ans2);
        this.lDI = bvd.d((int)this.bmt.getNodeID(), (SFGUID)this.bmu);
        if (this.lDw && !this.lDz && !this.lDy) {
            this.a(lut.lyI, this.getPosition());
        }
    }

    private void pN(boolean bl) {
        cn cn2 = (cn)this.MessageDelegator.a(10757, this.GUID, this.lDI);
        exf exf2 = new exf();
        exf2.setType(10352);
        exf2.hL(bl);
        cn2.dF = exf2;
        this.MessageDelegator.w((SFMessageBase)cn2);
    }

    private float c(dny dny2) {
        float f = 100.0f;
        if (dny2 == null) {
            return f;
        }
        if (this.lDl == null) {
            return f;
        }
        if (dny2.exi == null) {
            return f;
        }
        int n = hsj.bvK().getType(this.lDl.getName());
        if (n < 0) {
            return f;
        }
        jnl jnl2 = this.lDJ.cf(dny2.exi);
        if (jnl2 == null) {
            return f;
        }
        int n2 = hsj.bvJ().getType(jnl2.aLS());
        htv htv2 = new htv(n, n2);
        aod aod2 = (aod)hsj.bvT().get(htv2);
        if (aod2 == null) {
            return f;
        }
        f = aod2.bK();
        return f;
    }

    private float cuq() {
        if (this.ctG() && this.ctT()) {
            return 16.0f;
        }
        float f = 1.0f;
        if (this.lDS != null && this.lDS.exq > f) {
            f = this.lDS.exq;
        }
        if (this.lDP != null && this.lDP.exq > f) {
            f = this.lDP.exq;
        }
        if (f < 1.0f) {
            f = 1.0f;
        }
        if (f > 4.0f && !this.lEk) {
            f = 4.0f;
        }
        return f;
    }

    private SFVector3 asR() {
        return this.lEc.getPosition();
    }

    private float adT() {
        return this.lEc.getRadius();
    }

    private float cur() {
        float f = 100.0f;
        if (this.lDl == null) {
            return f;
        }
        int n = hsj.bvK().getType(this.lDl.getName());
        if (n < 0) {
            return f;
        }
        htv htv2 = new htv(n, 0);
        aod aod2 = (aod)hsj.bvT().get(htv2);
        if (aod2 == null) {
            return f;
        }
        f = aod2.At() ? aod2.bK() : aod2.Au();
        return f;
    }

    private float A(kfz kfz2) {
        if (kfz2.bZY()) {
            return 0.0f;
        }
        if (kfz2.cac()) {
            return 1.0f;
        }
        if (kfz2.bZS()) {
            return 3.0f;
        }
        return 0.85f * kfz2.bZG();
    }

    private void a(liw liw2) {
        keb keb2 = liw2.cmt();
        if (keb2 == null) {
            return;
        }
        if (this.lDH && keb2.bXJ() == 2) {
            if (this.lEe != null) {
                this.lEe.aeG();
            }
            return;
        }
        if (this.lDF && keb2.bXJ() == 3) {
            if (this.lEe != null) {
                this.lEe.aeG();
            }
            return;
        }
        if (this.cut()) {
            return;
        }
        switch (keb2.bXJ()) {
            case 2: {
                this.lDq = false;
                break;
            }
            case 3: {
                if (this.lEe != null) {
                    this.lEe.aeG();
                }
                this.lDq = false;
                break;
            }
            case 4: {
                if (this.lEe != null) {
                    this.lEe.aeG();
                }
                if (this.lDq) break;
                this.nj.a(this.fbO.TotalTime + 10.0, (Object)lzj.a((SFAITimer.SFAITimerType)SFAITimer.SFAITimerType.DROWNING, (boolean)false));
                this.lDq = true;
                break;
            }
            case 1: {
                this.lDq = false;
            }
        }
    }

    private void e(fsm fsm2) {
        switch (fsm2.Type) {
            case 1: 
            case 4: {
                break;
            }
            case 2: 
            case 3: {
                kfz kfz2;
                int n = hip.bqA() ? 1024 : this.GUID.getNodeID();
                SFGUID sFGUID = bvd.i((SFGUID)fsm2.IW, (int)n);
                this.lEa = kfz2 = this.lEc.fO(sFGUID);
                if (this.lEe != null) {
                    this.lEe.bdQ();
                }
                if (kfz2 == null) {
                    if (this.lEe == null || this.lDM == null || this.lDM.py() != null && !((double)hpf.btS() < 0.15)) break;
                    this.lEe.aeG();
                    break;
                }
                boolean bl = false;
                if (this.lDM.i(kfz2)) {
                    bl = true;
                } else if (kfz2.bbg()) {
                    if (hpf.btR() < 0.05 && (double)this.lDZ.bZF() <= 0.1) {
                        this.lEc.a(kfz2.DI(), this.fbO.TotalTime);
                        cxo cxo2 = this.lEc.n(kfz2);
                        dzo.a(SFChatConstants.ChatNotificationType.NOTIFICATION_AI_TALK_SYSTEM, kfz2, this.MessageDelegator, this.GUID, this.ResourceType, this.lDZ.getDisplayName(), cxo2.FirstName);
                    }
                } else {
                    if (this.lDZ.bZE() > 2.0f * kfz2.bZE() && hpf.btR() > Math.sqrt(1.25f * this.lDZ.bZF())) {
                        bl = true;
                    }
                    if (2.0f * this.lDZ.bZE() < kfz2.bZE() && hpf.btR() > Math.sqrt(2.0f * this.lDZ.bZF())) {
                        bl = true;
                    }
                }
                if (!bl) break;
                if (this.lDM instanceof fzn) {
                    this.kq(fsm2.Magnitude * 0.3f);
                    ((fzn)this.lDM).a(kfz2, -fsm2.Magnitude, this.fbO);
                }
                if (this.lEe == null) break;
                this.lEe.aeE();
                break;
            }
        }
    }

    private void cus() {
        if (this.lEd) {
            return;
        }
        if (!this.lDE) {
            return;
        }
        if (this.lDZ.bZF() > 0.1f) {
            return;
        }
        this.lEd = true;
        this.nj.a(this.fbO.TotalTime + 2.2, (Object)lzj.a((SFAITimer.SFAITimerType)SFAITimer.SFAITimerType.SUICIDE, (boolean)false));
        this.pK(false);
        this.hl(65907);
        this.g(352, Float.valueOf(0.0f));
    }

    private boolean dk(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return true;
        }
        float f = this.lDZ.bZA();
        if (f < 0.5f) {
            f = 0.5f;
        }
        if (this.lDf != null) {
            float f2 = 9.5f;
            if (this.lDf.cuW()) {
                f2 = 11.5f;
            }
            if (this.lDf.cuS()) {
                f = Math.max(f, f2 / (float)this.lDf.cuU());
            }
        }
        return this.lDZ.getPosition().distanceLength(sFVector3) < f;
    }

    private boolean cut() {
        if (this.lDC) {
            return true;
        }
        if (this.lDF) {
            return true;
        }
        if (this.lDH) {
            return true;
        }
        if (this.lEk) {
            return true;
        }
        if (this.lDi) {
            return true;
        }
        return this.lDt;
    }

    private void kq(float f) {
        if (this.lDL) {
            return;
        }
        this.lEl += f;
    }

    private void cuu() {
        this.lEb = new btw(this.bmu);
        this.lEb.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.lEb);
        this.lDJ = new awe(this.bmu, this.bmt, this.cmu, this.bmy);
        this.lDJ.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.lDJ);
        this.lEe = this.lDi ? new egj(this) : (this.lDt ? new kru(this) : (this.lEk ? new agj(this) : new cke(this)));
        this.lEj = new bdb(this);
        this.lDW = new fns();
        this.lEe = DfPetBrain.attach(this.lEe, this, this.lEc);
    }

    private boolean p(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return true;
        }
        float f2 = sFVector3.distanceLength(this.asR());
        float f3 = this.adT() * f * (1.0f + hpf.btS());
        return f2 < this.adT() - f3;
    }

    private boolean a(SFAICombatController.SFAIAttackInfo.AttackInfoType attackInfoType) {
        if (this.lDl == null) {
            return false;
        }
        if (this.lDj != attackInfoType) {
            return false;
        }
        return heq.i((loa)this.lDl);
    }

    private SFVector2 k(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return null;
        }
        float f = this.lDZ.bZF() + (this.lDZ.bZN().x + this.lDZ.bZN().y) / 3.0f;
        float f2 = 1.0f;
        this.lEh.x = 1.0f * (float)Math.cos(f);
        this.lEh.y = 1.0f * (float)Math.sin(f);
        this.lEh.add(sFVector2);
        return this.lEh;
    }

    private void cuv() {
        this.a(this.lDZ, hsj.bvG().getType("Impact Damage"), 1000.0f, this.lEa);
        this.pL(false);
        this.a(this.lDZ, hsj.bvG().getType("Impact Damage"), 55.0f + 15.0f * hpf.btS(), 4.0f, 7.5f, SFAIMonster.SFAIAOEDamageSourcePosition.ONPLACE);
    }

    private void b(yd yd2) {
        this.lDp = yd2;
        if (this.lEe != null) {
            this.lEe.aeF();
        }
    }

    private void cuw() {
        if (!(this.lDM instanceof fzn)) {
            return;
        }
        if (!this.lDH && this.lDf.cuT() <= fns.gjF) {
            this.lEc.d(this.cmv, ((fzn)this.lDM).aZD());
        }
        ((fzn)this.lDM).O(this.fbO);
    }

    public boolean dfSelectedMelee(int n) {
        return DfAiMeleeAim.selectedMelee(this.lDl, this.lDj, n);
    }

    public loa dfMeleeSkill() {
        return this.lDl;
    }

    public float dfMeleeReach() {
        return this.cuq();
    }

    public SFAICombatController.SFAIAttackInfo.AttackInfoType dfAttackType() {
        return this.lDj;
    }

    public final SFVector3 dfProjectileAimPoint() {
        return this.lEf;
    }
}

