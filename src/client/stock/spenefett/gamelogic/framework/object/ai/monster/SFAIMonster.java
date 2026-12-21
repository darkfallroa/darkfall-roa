// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster$SFAIAOEDamageSourcePosition;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonsterHold;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonsterHold$Tick;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAILocalTargetManagerComplex;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIWaterMovementState;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.ai.SFAIMoveMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFAIMonster
extends bcq {
    public static final float iey = 16.0f;
    public static final float iez = 4.0f;
    public static final float ifa = 25.0f;
    public static final float ifb = 150.0f;
    public static final float ifc = 30.0f;
    public static final float ifd = 200.0f;
    public static final float ife = 100.0f;
    public static final float iff = 40.0f;
    public static final float ifg = 7.5f;
    public static final float ifh = 0.5f;
    private static final float ifi = 250.0f;
    private static final float ifj = 0.0f;
    private static final int ifk = 10;
    private static final float ifl = 20.0f;
    private static final float ifm = 1.5f;
    private static final double ifn = 15.0;
    private static final float ifo = 50.0f;
    private static final double ifp = 2.2;
    private static final String cmhe = "se_monster_stunned";
    private static final float cmhf = 5.0f;
    private final SFAIMonsterHold cmhg = new SFAIMonsterHold();
    private int cmhh = 0;
    private boolean cmhi = false;
    public SFAIAirMovementState ifq;
    public bdn ifr;
    public SFAIWaterMovementState ifs;
    private SFAICombatController$SFAIAttackInfo ift;
    private boolean ifu;
    private SFAICombatController$SFAIAttackInfo$AttackInfoType ifv;
    private SFActiveSkill ifw;
    private SFActiveSkill ifx;
    private SFVector3 cmhj = null;
    private int cmhk = 0;
    private boolean ify = true;
    private boolean ifz;
    private String[] iga;
    private eli igb;
    private boolean igc;
    private List igd;
    private final float ige = 0.05f * (1.0f + SFAIConstants.dkw());
    private boolean igf;
    private boolean igg;
    private final Set igh = ner.rzl();
    private boolean igi;
    private boolean igj;
    private boolean igk;
    private boolean igl;
    private boolean igm;
    private boolean ign;
    private boolean igo;
    private boolean igp;
    private boolean igq;
    private boolean igr;
    private boolean igs;
    private boolean igt;
    private boolean igu;
    private SFGUID igv;
    private SFAIInventoryManager igw;
    private double igx;
    private double cdxh = 0.0;
    private boolean igy;
    private final bda igz;
    private boolean iha;
    private boolean cmhl;
    private double cmhm = -1.0;
    private bfx ihb;
    private SFAICombatController$SFAIAttackInfo ihc;
    private SFAICombatController$SFAIAttackInfo ihd;
    private SFAICombatController$SFAIAttackInfo ihe;
    private SFAICombatController$SFAIAttackInfo ihf;
    private SFAICombatController$SFAIAttackInfo ihg;
    private SFAICombatController$SFAIAttackInfo ihh;
    private boolean ihi;
    private int ihj;
    private bdb ihk;
    private boolean ihl;
    private boolean ihm;
    private SFAIMonsterTarget ihn;
    private SFAIMonsterTarget iho;
    private double cchy = 0.0;
    private boolean cdev = false;
    private boolean chuc = false;
    private boolean cmhn = false;
    private int cmho = 0;
    private int cmhp = 0;
    private boolean chud = false;
    private bdc ihp;
    private SFAISpawnpoint ihq;
    private boolean ihr;
    public bdf ihs;
    private final SFVector3 iht = new SFVector3();
    private final SFVector3 ihu = new SFVector3();
    private final SFVector3 ihv = new SFVector3();
    private final SFVector2 ihw = new SFVector2();
    private final SFVector3 ihx = new SFVector3();
    public SFGameTime ihy;
    private nkt cym = new nkt();
    private bdk ihz;
    private boolean iia;
    private float iib;
    private double iic = 0.0;
    private boolean iid = true;
    private Map iie = ner.rzk();
    private Map iif = ner.rzk();
    private SFGUID iig = null;
    private SFGUID iih = null;
    private boolean iii = false;
    private bcs iij = new bcs(this);
    public double iik = 0.0;
    private int cmhq = 0;
    private double cmhr = -1.0;
    private float cmhs;
    private float cmht;
    private boolean cmhu = false;
    private static final String cmhv = "r_small wooden buckler";
    private static final double cmhw = 5.0;

    public SFAIMonster(boolean bl, String string, SFAISpawnpoint sFAISpawnpoint) {
        super(bl, string, sFAISpawnpoint.getMessageDelegator(), sFAISpawnpoint.dht());
        this.ihq = sFAISpawnpoint;
        this.ihy = sFAISpawnpoint.ctu();
        this.cdev = sFAISpawnpoint instanceof qbo;
        this.chuc = SFResourceConstants.ems(this.iev);
        this.chud = this.chuc && this.iev == SFResourceConstants.apv("r_Companion Healer");
        this.ihn = null;
        if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.ucu)) {
            this.iia = true;
            this.igz = new bda(this);
            this.ifr = new bdn(this);
        } else if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.uck)) {
            this.igi = true;
            this.igz = new SFAILocalTargetManagerComplex(this);
            this.ifr = new bdn(this);
        } else if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.ucd)) {
            this.ifu = true;
            this.igz = new bda(this);
            this.ifs = new SFAIWaterMovementState(this);
        } else if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.uch)) {
            this.igf = true;
            this.igz = new bda(this);
            this.ifq = new SFAIAirMovementState(this);
            if (this.iev == SFResourceConstants.udl) {
                this.igg = true;
            }
        } else {
            this.igz = null;
        }
        if (this.igi) {
            if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.uct)) {
                this.igu = true;
            }
            if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.udp)) {
                this.igp = true;
            }
            if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.udo)) {
                this.igs = true;
            }
            if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.udd)) {
                this.igt = true;
            }
            if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.ude)) {
                this.igq = true;
            }
            if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.udn)) {
                this.igo = true;
            }
            if (SFGamelogicInfo.sby().adz(this.iev, SFResourceConstants.udy)) {
                this.igr = true;
            }
            if (this.iev == SFResourceConstants.ucv) {
                this.ign = true;
            }
            if (this.iev == SFResourceConstants.udj) {
                this.igm = true;
            }
            if (this.iev == SFResourceConstants.udk) {
                this.igl = true;
            }
            if (this.iev == SFResourceConstants.udv) {
                this.igj = true;
            }
            if (this.iev == SFResourceConstants.udw) {
                this.igk = true;
            }
        }
        this.igy = this.ieu.dmn() == null;
        this.ifz = false;
    }

    public double crq() {
        return this.iic;
    }

    public void abg(double d) {
        this.iic = d;
    }

    public void ark(int n) {
        this.igh.add(n);
    }

    public boolean aaa(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget == null) {
            return false;
        }
        this.aaf(sFAIMonsterTarget.getPosition(), this.aae(sFAIMonsterTarget));
        return true;
    }

    public void crr() {
        if (this.igz == null) {
            return;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.igz.cxu();
        if (sFAIMonsterTarget == null) {
            return;
        }
        float f = sFAIMonsterTarget.dok();
        if (!sFAIMonsterTarget.dow()) {
            f *= this.igz.aal(sFAIMonsterTarget);
        }
        this.ihx.copyFrom(sFAIMonsterTarget.getVelocity());
        if (this.ifx != null) {
            SFSkillConstants$MagicSkillCategoryTypes sFSkillConstants$MagicSkillCategoryTypes = this.ifx.iot();
            switch (sFSkillConstants$MagicSkillCategoryTypes) {
                case CATEGORY_AREA_OF_EFFECT: 
                case CATEGORY_FRONT_MULTIHIT: 
                case CATEGORY_FRONT_SINGLEHIT: {
                    this.ihx.setZero();
                    break;
                }
            }
        }
        this.aae(sFAIMonsterTarget.getPosition(), f);
    }

    public void crs() {
        if (this.igz == null) {
            return;
        }
        this.aaa(this.igz.cxu());
    }

    public void crt() {
        if (this.igz == null) {
            return;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.igz.cxu();
        if (sFAIMonsterTarget == null) {
            return;
        }
        float f = sFAIMonsterTarget.dok();
        if (!sFAIMonsterTarget.dow()) {
            f *= this.igz.aak(sFAIMonsterTarget);
        }
        this.aac(sFAIMonsterTarget.getPosition(), sFAIMonsterTarget.getVelocity(), f);
    }

    public void cru() {
        this.afy(false);
    }

    public void afy(boolean bl) {
        SFAICombatController.aaa(this.igw, this.ift, bl);
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, int n, float f, float f2, float f3, SFAIMonster$SFAIAOEDamageSourcePosition sFAIMonster$SFAIAOEDamageSourcePosition) {
        switch (sFAIMonster$SFAIAOEDamageSourcePosition.ordinal()) {
            case 0: {
                SFVector3.subtract(sFAIMonsterTarget.getPosition(), this.getPosition(), this.ihu);
                this.ihu.multiply(1.1f);
                SFVector3.add(this.getPosition(), this.ihu, this.ihu);
                break;
            }
            case 1: {
                SFVector3.subtract(sFAIMonsterTarget.getPosition(), this.getPosition(), this.ihu);
                this.ihu.multiply(0.99f);
                SFVector3.add(this.getPosition(), this.ihu, this.ihu);
                break;
            }
            case 3: {
                this.ihu.copyFrom(SFVector3.random(sFAIMonsterTarget.getPosition(), 0.5f));
                break;
            }
            case 2: {
                this.ihu.copyFrom(sFAIMonsterTarget.getPosition());
                break;
            }
            default: {
                return;
            }
        }
        this.aaa(this.ihu, n, f, f2, f3);
    }

    public void aaa(SFVector3 sFVector3, int n, float f, float f2, float f3) {
        if (sFVector3 == null) {
            return;
        }
        if (this.wnz()) {
            return;
        }
        fnj fnj2 = (fnj)this.MessageDelegator.aap(9224, this.GUID, this.MessageDelegator.getGUID());
        fnj2.hig = SFFunctionConstants.nid;
        fnj2.SourceObjectGUID = net.boys;
        fnj2.TargetObjectGUID = net.bpgj;
        fnj2.hjk = this.igv;
        fnj2.hjl = this.iev;
        fnj2.hjm = SFSkillConstants.wgx;
        fnj2.xsw = 0.0f;
        fnj2.Magnitude = f;
        fnj2.Duration = 0.0;
        fnj2.ahui = f2;
        fnj2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
        fnj2.hjo = 1;
        fnj2.EffectType = n;
        fnj2.hji = 0;
        fnj2.xku = 1;
        fnj2.EffectDuration = -3.0;
        fnj2.SourcePosition = this.getPosition();
        fnj2.Position = sFVector3.createCopy();
        fnj2.ahtx = true;
        fnj2.Radius = f3;
        fnj2.nkm = new int[]{SFResourceConstants.ucl, SFResourceConstants.ulv};
        fnj2.nkl = null;
        fnj2.xki = SFFunctionConstants.nia;
        fnj2.nkn = false;
        fnj2.njt = null;
        this.MessageDelegator.abd(fnj2);
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, int n, float f) {
        this.aaa(sFAIMonsterTarget, n, f, null);
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, int n, float f, SFAIMonsterTarget sFAIMonsterTarget2) {
        if (sFAIMonsterTarget == null) {
            return;
        }
        if (this.wnz()) {
            return;
        }
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = SFFunctionConstants.nia;
        fnp2.SourceObjectGUID = this.GUID;
        fnp2.TargetObjectGUID = new SFGUID(net.dwi(sFAIMonsterTarget.cwn().getObjectSpaceGUID()), sFAIMonsterTarget.cwn().getObjectSpaceGUID(), sFAIMonsterTarget.cwn().getObjectGUID());
        if (sFAIMonsterTarget2 == null) {
            fnp2.hjk = this.igv;
            fnp2.hjl = this.iev;
        } else {
            fnp2.hjk = sFAIMonsterTarget2.dos();
            fnp2.hjl = sFAIMonsterTarget2.getResourceType();
        }
        fnp2.hjm = SFSkillConstants.wgx;
        fnp2.xsw = 0.0f;
        fnp2.Magnitude = f;
        fnp2.Duration = 0.0;
        fnp2.ahui = 0.0f;
        fnp2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
        fnp2.hjo = 1;
        fnp2.EffectType = n;
        fnp2.hji = 0;
        fnp2.xku = 1;
        fnp2.EffectDuration = -3.0;
        fnp2.SourcePosition = this.getPosition();
        this.MessageDelegator.abd(fnp2);
    }

    public void aaa(SFAIMonsterTarget sFAIMonsterTarget, float f) {
        if (this.ihs != null) {
            this.ihs.aas(sFAIMonsterTarget);
        }
        if (this.igz.aar(sFAIMonsterTarget) && (sFAIMonsterTarget.dph() || sFAIMonsterTarget.dpe() || sFAIMonsterTarget.dpd())) {
            this.aed(f);
            this.iik = this.ihy.TotalTime;
        }
    }

    public boolean crv() {
        if (this.ift == null) {
            return false;
        }
        if (this.ifx == null) {
            return false;
        }
        if (this.ifw != this.ifx) {
            return false;
        }
        return SFAICombatController.aaa(this.ihb, this.ieo, this.ifx, this.MessageDelegator, this.GUID);
    }

    public SFSkillConstants$MagicSkillCategoryTypes crw() {
        if (this.ifx == null) {
            return null;
        }
        return this.ifx.iot();
    }

    public SFSkillConstants$MagicSkillModeTypes crx() {
        if (this.ifx == null) {
            return null;
        }
        return this.ifx.iow();
    }

    public boolean aag(boolean bl, boolean bl2) {
        if (this.igz == null) {
            return false;
        }
        if (!bl) {
            if (!this.ify) {
                return true;
            }
            double d = 1.0;
            double d2 = 1.0;
            switch (SFAIConstants.jai) {
                case VERY_SLOW: {
                    d = 1.0;
                    d2 = 1.5;
                    break;
                }
                case SLOW: {
                    d = 1.0;
                    d2 = 1.0;
                    break;
                }
                case NORMAL: {
                    d = 0.5;
                    d2 = 1.0;
                    break;
                }
                case FAST: {
                    d = 0.0;
                    d2 = 1.0;
                    break;
                }
                case VERY_FAST: {
                    d = 0.0;
                    d2 = 0.5;
                }
            }
            if (bl2) {
                d2 -= (double)0.1f;
            }
            double d3 = d + SFAIConstants.aag(0.0, d2);
            if (this.cvc()) {
                d3 = Math.max(3.0, d3 + 3.0);
                if (this.ift != null && this.ift.ijy != this.ifw) {
                    d3 -= 0.8;
                }
            }
            this.cym.aaa(this.ihy.TotalTime + d3, bgp.aaa(SFAITimer$SFAITimerType.ATTACK, false));
            this.ify = false;
        }
        switch (this.ieu.dmk()) {
            case FOV0: {
                if (this.igz.cye() && this.igz.aaf(this.igz.cxu())) break;
                return false;
            }
            case FOV180: 
            case FOV270: 
            case FOV360: 
            case FOV90: {
                if (this.igz.cxn()) break;
                return false;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.crv();
        return true;
    }

    public boolean cry() {
        if (this.crz() && this.csa()) {
            return true;
        }
        if (this.csl() && this.csm()) {
            return true;
        }
        return this.csj() && this.csk();
    }

    public boolean crz() {
        return this.ihc != null || this.ihf != null;
    }

    public boolean csa() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.ANTITANK) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.ANTITANK) != null;
    }

    public boolean csb() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.BUFF_RANGE) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.BUFF_RANGE) != null;
    }

    public boolean csc() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.BUFF_SELF) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.BUFF_SELF) != null;
    }

    public boolean csd() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.DEBUFF_RANGE) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.DEBUFF_RANGE) != null;
    }

    public boolean cse() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.HEAL_RANGE) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.HEAL_RANGE) != null;
    }

    public boolean csf() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.HEAL_SELF) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.HEAL_SELF) != null;
    }

    public boolean csg() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE) != null;
    }

    public boolean csh() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.OFFENSIVE_SELF) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.OFFENSIVE_SELF) != null;
    }

    public boolean csi() {
        if (SFAICombatController.aaa(this.ihb, this.ihc, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE) != null) {
            return true;
        }
        return SFAICombatController.aaa(this.ihb, this.ihf, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE) != null;
    }

    public boolean csj() {
        return this.ihd != null || this.ihg != null;
    }

    public boolean csk() {
        if (this.ihd != null && this.ihd.ijy != null) {
            return true;
        }
        return this.ihg != null && this.ihg.ijy != null;
    }

    public boolean csl() {
        return this.ihe != null || this.ihh != null;
    }

    public boolean csm() {
        if (this.ihe != null && this.ihe.ijw != null) {
            return true;
        }
        return this.ihh != null && this.ihh.ijw != null;
    }

    public boolean csn() {
        if (this.igy) {
            return false;
        }
        if (this.ihn.doi() < 0.25f) {
            return false;
        }
        return !(this.iib < (this.ihn.ctn() + 50.0f) * 1.5f);
    }

    public void arl(int n) {
        if (this.ifr == null) {
            return;
        }
        if (this.ieo == null) {
            return;
        }
        fhr fhr2 = (fhr)this.MessageDelegator.aap(5123, this.GUID, this.ieo);
        fhr2.grs = n;
        this.MessageDelegator.abd(fhr2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        for (Integer n : this.igh) {
            bfu.dlj().asp(n);
        }
        if (this.ifq != null) {
            this.ifq.cww();
        }
        this.ifq = null;
        if (this.ifr != null) {
            this.ifr.cww();
        }
        this.ifr = null;
        if (this.ifs != null) {
            this.ifs.cww();
        }
        this.ifs = null;
        this.ifw = null;
        this.ifx = null;
        this.ifv = null;
        if (this.igz != null) {
            this.igz.cww();
        }
        if (this.ihp != null) {
            this.ihp.cww();
        }
        if (this.igw != null) {
            this.igw.cww();
        }
        if (this.ihz != null) {
            this.ihz.cww();
        }
        if (this.ihk != null) {
            this.ihk.cww();
        }
        if (this.ihs != null) {
            this.ihs.cww();
        }
        this.ihn = null;
        if (SFAIConstants.cdyx && this.ihq != null) {
            this.ihq.utn().aac(this);
        }
        this.ihq = null;
        this.cym.clear();
        this.cym = null;
        if (this.igd != null) {
            this.igd.clear();
        }
        this.igd = null;
        if (this.ift != null) {
            this.ift.cww();
        }
        this.ift = null;
        if (this.ihc != null) {
            this.ihc.cww();
        }
        this.ihc = null;
        if (this.ihd != null) {
            this.ihd.cww();
        }
        this.ihd = null;
        if (this.ihe != null) {
            this.ihe.cww();
        }
        this.ihe = null;
        if (this.ihf != null) {
            this.ihf.cww();
        }
        this.ihf = null;
        if (this.ihg != null) {
            this.ihg.cww();
        }
        this.ihg = null;
        if (this.ihh != null) {
            this.ihh.cww();
        }
        this.ihh = null;
    }

    public void cso() {
        this.ihj = 0;
    }

    public int csp() {
        return this.ihq.djm();
    }

    public boolean csq() {
        return this.ihl;
    }

    public boolean csr() {
        if (!this.ctx()) {
            return false;
        }
        Integer n = (Integer)this.igd.get(SFAIConstants.asl(this.igd.size()));
        if (n == null) {
            return false;
        }
        if (this.ihy.TotalTime < this.igx) {
            return false;
        }
        this.igx = this.ihy.TotalTime + SFAIConstants.dkv() + 3.0;
        fdz fdz2 = (fdz)this.MessageDelegator.aap(16643, this.GUID, this.ieo);
        fdz2.glg = n;
        this.MessageDelegator.abd(fdz2);
        return true;
    }

    public void aav(SFGameTime sFGameTime) {
        this.ihy = sFGameTime;
        if (this.iew) {
            return;
        }
        if (this.cmhn) {
            this.cvr();
            return;
        }
        if (this.ihq instanceof rfd) {
            this.cvr();
            if (this.cvb()) {
                this.woh();
            }
            return;
        }
        if (!this.cmhg.woi()) {
            this.iij.cwf();
        }
        this.cvr();
        if (!this.cvb()) {
            return;
        }
        if (!this.cvq()) {
            return;
        }
        this.cwc();
        this.cvy();
        if (this.ihr) {
            this.stop();
        } else if (!this.woc() && this.ihs != null) {
            this.ihs.aaz(this.ihy);
            this.ihs.aay(this.ihy);
        }
    }

    public boolean css() {
        if (!this.ifz) {
            return false;
        }
        if (!this.ihn.dpk()) {
            return false;
        }
        return SFAICombatController.aaa(this.igw, this.ihn.dog());
    }

    public boolean cst() {
        if (!this.ifz) {
            return false;
        }
        if (this.ihn.doi() > 0.33f) {
            return false;
        }
        return SFAICombatController.aaa(this.igw);
    }

    public boolean csu() {
        if (!this.ifz) {
            return false;
        }
        if (this.ihn.don() > 0.33f) {
            return false;
        }
        return SFAICombatController.aab(this.igw);
    }

    public boolean csv() {
        if (!this.ifz) {
            return false;
        }
        if (this.ihn.dov() > 0.33f) {
            return false;
        }
        return SFAICombatController.aac(this.igw);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        SFAIMonster sFAIMonster = (SFAIMonster)object;
        return !(this.GUID == null ? sFAIMonster.GUID != null : !this.GUID.equals(sFAIMonster.GUID));
    }

    public SFVector2 csw() {
        if (this.ihk.cyn()) {
            return null;
        }
        if (this.aaa(this.ihk.cym())) {
            this.ihk.cyp();
        }
        return this.ihk.cym();
    }

    public SFVector2 csx() {
        if (this.ihk.cyn()) {
            return null;
        }
        if (this.aaa(this.aab(this.ihk.cym()))) {
            this.ihk.cyp();
        }
        return this.aab(this.ihk.cym());
    }

    public Collection csy() {
        return this.ihq.dhu();
    }

    public eli csz() {
        return this.igb;
    }

    public float cta() {
        return this.ihn.cta();
    }

    public SFGUID ctb() {
        return this.ieo;
    }

    public SFGUID ctc() {
        return this.ieq;
    }

    public SFVector3 ctd() {
        return this.ihq.ctd();
    }

    public bda cte() {
        return this.igz;
    }

    public SFAILocalTargetManagerComplex ctf() {
        if (this.igz instanceof SFAILocalTargetManagerComplex) {
            return (SFAILocalTargetManagerComplex)this.igz;
        }
        return null;
    }

    public bfx ctg() {
        return this.ihb;
    }

    public SFAIMonsterInfo cth() {
        return this.ieu;
    }

    public int cti() {
        return this.ihq.cti();
    }

    public SFVector3 ctj() {
        if (this.ihn == null) {
            return null;
        }
        return this.ihn.ctj();
    }

    public int ctk() {
        return this.ihj;
    }

    public bdb ctl() {
        return this.ihk;
    }

    public SFVector3 getPosition() {
        if (this.ihn == null) {
            return null;
        }
        return this.ihn.getPosition();
    }

    public SFVector2 ctm() {
        if (this.ihn == null) {
            return null;
        }
        return this.ihn.ctm();
    }

    public float ctn() {
        if (this.ihn == null) {
            return 0.0f;
        }
        return this.ihn.ctn();
    }

    public float cto() {
        if (this.ihn == null) {
            return 0.0f;
        }
        return this.ihn.cto();
    }

    public SFVector3 ctp() {
        return this.ihq.dht();
    }

    public nir getRotation() {
        if (this.ihn == null) {
            return null;
        }
        return this.ihn.getRotation();
    }

    public SFAIMonsterTarget ctq() {
        return this.ihn;
    }

    public bdc ctr() {
        return this.ihp;
    }

    public bfw cts() {
        return this.ihq.dhv();
    }

    public float ctt() {
        if (this.ifx == null) {
            return -1.0f;
        }
        int n = SFGamelogicInfo.sbz().arm(this.ifx.ioq());
        if (n < 0) {
            return -1.0f;
        }
        ckv ckv2 = new ckv(n, 0);
        cku cku2 = (cku)SFGamelogicInfo.sch().get(ckv2);
        if (cku2 == null) {
            return -1.0f;
        }
        return cku2.ghl();
    }

    public SFGameTime ctu() {
        return this.ihy;
    }

    public bdk ctv() {
        return this.ihz;
    }

    public boolean ctw() {
        return this.ifw != null;
    }

    public boolean ctx() {
        return this.igd != null && !this.igd.isEmpty();
    }

    public int cty() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.GUID == null ? 0 : this.GUID.hashCode());
        return n2;
    }

    public boolean aaa(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return true;
        }
        this.ihu.x = sFVector2.x;
        this.ihu.y = this.ihn.getPosition().y;
        this.ihu.z = sFVector2.y;
        return this.abz(this.ihu);
    }

    public boolean aab(SFAIMonsterTarget sFAIMonsterTarget) {
        return this.ihq.aba(sFAIMonsterTarget);
    }

    public void ctz() {
        ++this.ihj;
    }

    public boolean cua() {
        return this.ieu.cua();
    }

    public boolean cub() {
        if (this.igz == null) {
            return false;
        }
        return this.igz.cye();
    }

    public boolean cuc() {
        return this.igg;
    }

    public boolean cud() {
        return this.igj;
    }

    public boolean cue() {
        return this.igk;
    }

    public boolean cuf() {
        return this.igl;
    }

    public boolean cug() {
        return this.igm;
    }

    public boolean cuh() {
        return this.ign;
    }

    public boolean cui() {
        return this.igo;
    }

    public boolean cuj() {
        return this.igp;
    }

    public boolean cuk() {
        return this.igq;
    }

    public boolean umw() {
        return this.cdev;
    }

    public boolean vio() {
        return this.chuc;
    }

    public boolean vip() {
        return this.chud;
    }

    public SFAIMonsterTarget umx() {
        if (!this.cdev) {
            return null;
        }
        if (!(this.ihq instanceof qbo)) {
            return null;
        }
        return ((qbo)this.ihq).une();
    }

    public boolean cul() {
        return this.ieu.dms();
    }

    public boolean cum() {
        return this.ieu.dmo() == SFAIMonsterInfo$SpecialTypes.QUADRUPED;
    }

    public boolean ukq() {
        return this.ieu.dmo() == SFAIMonsterInfo$SpecialTypes.CITIZEN;
    }

    public SFVector3 ukr() {
        return this.ihq.ukr();
    }

    public SFVector3 uks() {
        return this.ihq.uks();
    }

    public SFVector3 aar(SFVector3 sFVector3, float f) {
        return this.ihq.aar(sFVector3, f);
    }

    public SFAIMonster bck(float f) {
        return this.ihq.aaa(this, f);
    }

    public SFAIMonsterTarget bcl(float f) {
        return this.ihq.aab(this, f);
    }

    public SFAIMonsterTarget ukt() {
        return this.iho;
    }

    public double uku() {
        return this.cchy;
    }

    public void bcm(float f) {
        if (this.ihn == null) {
            return;
        }
        SFVector3 sFVector3 = this.ihn.getPosition();
        if (sFVector3 == null) {
            return;
        }
        float f2 = f * f;
        ArrayList<SFAIMonsterTarget> arrayList = new ArrayList<SFAIMonsterTarget>();
        for (SFAIMonsterTarget sFAIMonsterTarget : this.csy()) {
            float f3;
            float f4;
            SFVector3 sFVector32;
            if (sFAIMonsterTarget == null || !sFAIMonsterTarget.dph() || (sFVector32 = sFAIMonsterTarget.getPosition()) == null || !((f4 = sFVector32.x - sFVector3.x) * f4 + (f3 = sFVector32.z - sFVector3.z) * f3 <= f2)) continue;
            arrayList.add(sFAIMonsterTarget);
        }
        if (!arrayList.isEmpty()) {
            SFAIChatManager.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_IDLE, arrayList, this.MessageDelegator, this.GUID, this.iev, this.ihn.getDisplayName());
        }
    }

    public boolean cun() {
        return this.ieu.dmq();
    }

    public boolean cuo() {
        return this.igs;
    }

    public boolean cup() {
        return this.ieu.dmr();
    }

    public boolean cuq() {
        return this.igt;
    }

    public boolean cur() {
        return this.abz(this.ihq.ctd());
    }

    public boolean cus() {
        return this.aaa(SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC);
    }

    public boolean cut() {
        if (this.ifx == null) {
            return false;
        }
        if (this.ifv != SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC) {
            return false;
        }
        return SFAICombatController.aad(this.ifx);
    }

    public boolean cuu() {
        return this.ifx != null && this.ifv == SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE && this.ift != null && this.ifx != this.ift.ijs && this.ifx != this.ift.ijy && this.ifx != this.ift.ijz && this.ifx != this.ift.ika;
    }

    public boolean cuv() {
        return this.aaa(SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE);
    }

    public boolean cuw() {
        return this.aaa(SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE) && this.ift != null && this.ifx != this.ift.ijs;
    }

    public boolean cux() {
        return this.aaa(SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE);
    }

    public boolean aab(SFVector3 sFVector3, float f) {
        float f2 = sFVector3.distanceLength(this.cvt());
        return f2 < this.bem() - f;
    }

    public boolean aac(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return true;
        }
        float f2 = sFVector3.distanceLength(this.cvt());
        float f3 = this.bem() * f;
        return f2 < this.bem() - f3;
    }

    public boolean abw(SFVector3 sFVector3) {
        return this.aag(sFVector3, 0.15f);
    }

    public boolean abx(SFVector3 sFVector3) {
        return this.aag(sFVector3, 0.05f);
    }

    public boolean cuy() {
        if (this.ihn == null) {
            return false;
        }
        return this.aac(this.ihn.getPosition(), this.ige);
    }

    public boolean cuz() {
        return this.ihq.dio();
    }

    public boolean cva() {
        return this.ihq.cva();
    }

    public boolean cvb() {
        if (this.ihn == null) {
            return false;
        }
        return !this.ihn.doz();
    }

    public boolean cvc() {
        return this.iia;
    }

    public void aac(SFAIMonsterTarget sFAIMonsterTarget) {
        if (!sFAIMonsterTarget.dph()) {
            return;
        }
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_END, sFAIMonsterTarget);
        this.ihl = true;
    }

    public void aad(SFVector3 sFVector3, float f) {
        mji mji2 = (mji)this.MessageDelegator.aae(1033);
        mji2.blu(this.GUID);
        mji2.bjk(false);
        mji2.avf(false);
        mji2.ayg(false);
        mji2.cvr(1);
        mji2.ahm(this.MessageDelegator.kbu());
        mji2.setRadius(f);
        mji2.cfa(5);
        mji2.cez(5);
        mji2.setPosition(sFVector3);
        mji2.setRotation(new SFVector3());
        this.MessageDelegator.aaa(mji2);
    }

    public boolean aad(SFAIMonsterTarget sFAIMonsterTarget) {
        return this.aab(sFAIMonsterTarget, 1.0f);
    }

    public boolean aab(SFAIMonsterTarget sFAIMonsterTarget, float f) {
        float f2;
        if (this.ihn == null) {
            return false;
        }
        if (sFAIMonsterTarget == null) {
            return false;
        }
        this.ihu.copyFrom(this.ihn.getPosition());
        this.ihv.copyFrom(sFAIMonsterTarget.getPosition());
        this.ihu.y += this.ihn.doj();
        this.ihv.y += this.aae(sFAIMonsterTarget);
        float f3 = 0.1f;
        if (f == 1.0f) {
            if (sFAIMonsterTarget.dow()) {
                f3 = 3.5f;
            }
            if (sFAIMonsterTarget.dpe()) {
                f3 = 0.9f;
            }
        }
        if (sFAIMonsterTarget.dof() > 10.0f) {
            f3 = 10.0f;
        }
        return (f2 = SFVector3.distance(this.ihu, this.ihv) - f3) < f * this.cvs();
    }

    public void aag(int n, float f) {
        if (!this.igf) {
            return;
        }
        if (this.ieo == null) {
            return;
        }
        elk elk2 = (elk)this.MessageDelegator.aap(13335, this.GUID, this.ieo);
        elk2.afmz = n;
        elk2.afna = f;
        this.MessageDelegator.abd(elk2);
    }

    public void ado(SFGUID sFGUID, SFGUID sFGUID2) {
        elp elp2 = (elp)this.MessageDelegator.aap(13329, this.GUID, this.ien);
        elp2.afnn = 16;
        elp2.afnr = sFGUID;
        elp2.cqqq = sFGUID2 != null ? sFGUID2 : sFGUID;
        this.MessageDelegator.abd(elp2);
    }

    public void aac(int n, Object object) {
        elp elp2 = (elp)this.MessageDelegator.aap(13329, this.GUID, this.ien);
        elp2.afnn = 8;
        elp2.AttributeType = n;
        elp2.afnq = SFAttributeTypes.adw(n);
        elp2.afnp = String.valueOf(object);
        this.MessageDelegator.abd(elp2);
    }

    public boolean cvd() {
        return this.ihm;
    }

    public void cve() {
        this.aac(10992, Float.valueOf(1.0f));
        this.aac(1328, this.ieu.dmn());
        int n = SFAttributeTypes.aan(352, 4);
        int n2 = SFAttributeTypes.aan(352, 2);
        int n3 = 352;
        float f = this.ihn.ctn() * 1.25f;
        this.aac(n, Float.valueOf(f));
        this.aac(n2, Float.valueOf(f));
        this.aac(352, Float.valueOf(f));
        int n4 = SFAttributeTypes.aan(208, 4);
        int n5 = SFAttributeTypes.aan(208, 2);
        int n6 = 208;
        this.aac(n4, Float.valueOf(this.ihn.doc() * 1.5f));
        this.aac(n5, Float.valueOf(this.ihn.doc() * 1.5f));
        this.aac(208, Float.valueOf(this.ihn.doc() * 1.5f));
        int n7 = SFAttributeTypes.aan(160, 4);
        int n8 = SFAttributeTypes.aan(160, 2);
        int n9 = 160;
        this.aac(n7, Float.valueOf(this.ihn.dpr() * 1.5f));
        this.aac(n8, Float.valueOf(this.ihn.dpr() * 1.5f));
        this.aac(160, Float.valueOf(this.ihn.dpr() * 1.5f));
        int n10 = SFAttributeTypes.aan(176, 4);
        int n11 = SFAttributeTypes.aan(176, 2);
        int n12 = 176;
        this.aac(n10, Float.valueOf(this.ihn.dps() * 1.5f));
        this.aac(n11, Float.valueOf(this.ihn.dps() * 1.5f));
        this.aac(176, Float.valueOf(this.ihn.dps() * 1.5f));
        this.aag(SFSpecialEffectConstants.yhj, this.getPosition());
        this.igy = true;
    }

    public void cvf() {
        if (this.ifw == this.ifx) {
            return;
        }
        if (this.ifx != null && !this.ifx.imy()) {
            float f = this.ihn.cta();
            this.iht.x = (float)(-Math.sin(f));
            this.iht.y = 0.0f;
            this.iht.z = (float)(-Math.cos(f));
            chn.aaa(this.ieo, nir.akd(this.iht));
            SFAICombatController.aac(this.ihb, this.ieo, this.ifx, this.MessageDelegator, this.GUID);
            return;
        }
        this.ifx = this.ifw;
        this.ifv = this.ift.ikb;
    }

    public SFVector3 aec(float f) {
        float f2 = SFAIConstants.dkw() * (this.bem() - f);
        if (f2 < 0.0f) {
            return this.cvt();
        }
        SFVector3 sFVector3 = this.cvt().createCopy();
        float f3 = (float)(2.0 * SFAIConstants.dkv() * Math.PI);
        sFVector3.x = (float)((double)sFVector3.x + (double)f2 * Math.cos(f3));
        sFVector3.z = (float)((double)sFVector3.z + (double)f2 * Math.sin(f3));
        return sFVector3;
    }

    public void aac(SFAIInternalMessage sFAIInternalMessage) {
        switch (sFAIInternalMessage.crj()) {
            case EVENT_OCCURED: {
                this.aaa((bsc)sFAIInternalMessage.cri());
                break;
            }
            case POINT_INSIDE_NAVMESH: {
                if (this.ihs == null || !this.ihs.aac((SFVector3)sFAIInternalMessage.cri(), true)) break;
                break;
            }
            case POINT_OUTSIDE_NAVMESH: {
                if (this.ihs != null && this.ihs.aac((SFVector3)sFAIInternalMessage.cri(), false) || !(this.igz instanceof SFAILocalTargetManagerComplex)) break;
                ((SFAILocalTargetManagerComplex)this.igz).aah((SFVector3)sFAIInternalMessage.cri(), 2.0f);
                break;
            }
            case PATH_NO_SOURCE: {
                this.cym.aaa(this.ihy.TotalTime + 15.0, bgp.aaa(SFAITimer$SFAITimerType.NO_SOURCE, false));
                this.ihi = true;
                this.ihk.aab(sFAIInternalMessage.crj(), (SFVector2[])sFAIInternalMessage.cri());
                break;
            }
            case PATH_READY: 
            case PATH_NO_NAVMESH: 
            case PATH_NO_DESTINATION: 
            case PATH_NO_CONNECTION: {
                this.ihi = false;
                this.ihk.aab(sFAIInternalMessage.crj(), (SFVector2[])sFAIInternalMessage.cri());
                break;
            }
        }
        sFAIInternalMessage = null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13314: {
                this.aaa((elb)sFMessageBase);
                break;
            }
            case 13315: {
                this.crp();
                break;
            }
            case 12806: {
                this.aaa((esc)sFMessageBase);
                break;
            }
            case 13317: {
                this.aaa((elc)sFMessageBase);
                break;
            }
            case 13313: {
                if (this.igz != null) {
                    SFAIChatManager.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_SYSTEM, this.csy(), this.MessageDelegator, this.GUID, this.iev, this.ihn.getDisplayName(), ((elx)sFMessageBase).kpa());
                }
                elx elx2 = (elx)this.MessageDelegator.aap(13313, this.GUID, sFMessageBase.kot());
                elx2.auk("LOL");
                this.MessageDelegator.abd(elx2);
                break;
            }
            case 13323: {
                this.aaa((SFAIMoveMessage)sFMessageBase);
                break;
            }
            case 13324: {
                this.aaa((eln)sFMessageBase);
                break;
            }
            case 13322: {
                this.aaa((ele)sFMessageBase);
                break;
            }
            case 13326: {
                this.aaa((ell)sFMessageBase);
                break;
            }
            case 13316: {
                this.ahf("Player wants me to DIE!");
                break;
            }
            case 13327: {
                break;
            }
            case 13328: {
                if (this.igz == null) break;
                this.igz.cyd();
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

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            return;
        }
        switch (sFResponseBase.roa()) {
            case 4873: {
                break;
            }
            case 4870: {
                if (!(this.igz instanceof SFAILocalTargetManagerComplex)) break;
                ((SFAILocalTargetManagerComplex)this.igz).aab((mro)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void arm(int n) {
        this.igh.remove(n);
    }

    public void aaa(boolean bl, SFAICombatController$SpellAttackType sFAICombatController$SpellAttackType) {
        this.aaa(bl, sFAICombatController$SpellAttackType, SFAICombatController$PhysicalAttackType.NORMAL);
    }

    public void aaa(boolean bl, SFAICombatController$SpellAttackType sFAICombatController$SpellAttackType, SFAICombatController$PhysicalAttackType sFAICombatController$PhysicalAttackType) {
        this.ifw = null;
        if (bl) {
            this.ifw = SFAICombatController.aaa(this.ihb, this.ift, sFAICombatController$SpellAttackType, sFAICombatController$PhysicalAttackType);
        }
    }

    public boolean aby(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        return this.ihq.aac(this.ieq, sFVector3.createCopy());
    }

    public boolean ahf(String string) {
        if (this.iew) {
            return true;
        }
        nhv.aav(3, "SFAIMonster", "removing " + SFGamelogicInfo.sby().dww(this.iev) + " " + String.valueOf(this.ieq) + " because: " + string + " (spawnpoint " + String.valueOf(this.ihq != null ? this.ihq.getGUID() : null) + ")");
        if (this.ien == null) {
            SFAIConstants.jaj.bro("Cannot send SFSystemSessionEndMessage");
            return false;
        }
        this.crn();
        return true;
    }

    public void aae(String string, boolean bl) {
        this.aaa(string, null, SFSpecialEffectConstants.yhd, bl);
    }

    public void aaa(String string, SFVector3 sFVector3, int n, boolean bl) {
        this.ihi = false;
        this.igc = false;
        if (this.iew) {
            return;
        }
        if (this.ifr == null) {
            return;
        }
        if (!this.cvz()) {
            this.arn(0);
        }
        if (n >= 0) {
            this.aag(n, this.getPosition());
        }
        SFVector3 sFVector32 = sFVector3 == null ? this.ihq.aay(this.igz.cxu()) : sFVector3.createCopy();
        this.ifr.acd(sFVector32);
        this.ihn.acd(sFVector32);
        if (this.ihs != null && bl) {
            this.ihs.czf();
        }
    }

    public void aab(SFVector3 sFVector3, boolean bl) {
        this.ihk.aab(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING, null);
        if (sFVector3 == null) {
            return;
        }
        this.ihq.aaa(sFVector3, this.ieq, this.ihn.getPosition(), bl);
    }

    public void afz(boolean bl) {
        this.ihk.aab(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING, null);
        this.ihq.aaa(this.ieq, this.ihn.getPosition(), bl);
    }

    public void cvg() {
        this.ihi = false;
    }

    public void cvh() {
        this.ihl = false;
    }

    public boolean cvi() {
        if (this.ihc != null) {
            this.ift = this.ihc;
        } else if (this.ihf != null) {
            this.ift = this.ihf;
        } else {
            return false;
        }
        this.agd(false);
        return true;
    }

    public boolean cvj() {
        if (this.ihd != null) {
            this.ift = this.ihd;
        } else if (this.ihg != null) {
            this.ift = this.ihg;
        } else {
            return false;
        }
        this.agd(true);
        return true;
    }

    public boolean cvk() {
        if (this.ihe != null) {
            this.ift = this.ihe;
        } else if (this.ihh != null) {
            this.ift = this.ihh;
        } else {
            return false;
        }
        this.agd(false);
        return true;
    }

    public void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFAIMonsterTarget sFAIMonsterTarget) {
        if (this.igz == null) {
            return;
        }
        switch (sFChatConstants$ChatNotificationType) {
            case NOTIFICATION_AI_TALK_COMBAT_SURPRISE: 
            case NOTIFICATION_AI_TALK_IDLE: {
                Collection collection = this.igz.aaa(this.ihn.getPosition(), 40.0f, false, null);
                if (collection.isEmpty()) break;
                SFAIChatManager.aaa(sFChatConstants$ChatNotificationType, collection, this.MessageDelegator, this.GUID, this.iev, this.ihn.getDisplayName());
                break;
            }
            case NOTIFICATION_AI_TALK_BEGINNING: 
            case NOTIFICATION_AI_TALK_COMBAT_LOOSING: 
            case NOTIFICATION_AI_TALK_COMBAT_WINNING: 
            case NOTIFICATION_AI_TALK_END: 
            case NOTIFICATION_AI_TALK_FLEEING: {
                chs chs2;
                if (sFAIMonsterTarget == null || !sFAIMonsterTarget.dph() || (chs2 = this.ihq.aaz(sFAIMonsterTarget)) == null) break;
                this.iga = new String[SFAIChatManager$SFAIChatParameters.Values.size()];
                Object object = SFAIChatManager$SFAIChatParameters.Values.iterator();
                while (object.hasNext()) {
                    SFAIChatManager$SFAIChatParameters sFAIChatManager$SFAIChatParameters = (SFAIChatManager$SFAIChatParameters)((Object)object.next());
                    int n = SFAIChatManager$SFAIChatParameters.getArrayPositionForParameter(sFAIChatManager$SFAIChatParameters);
                    switch (sFAIChatManager$SFAIChatParameters) {
                        case MONSTER_NAME: {
                            this.iga[n] = this.ihn.getDisplayName();
                            break;
                        }
                        case PLAYER_FIRST_NAME: {
                            this.iga[n] = chs2.FirstName;
                            break;
                        }
                        case PLAYER_LAST_NAME: {
                            this.iga[n] = chs2.LastName;
                            break;
                        }
                        case PLAYER_GENDER: {
                            this.iga[n] = sFAIMonsterTarget.doh();
                            break;
                        }
                        case PLAYER_RACE: {
                            this.iga[n] = sFAIMonsterTarget.dor();
                        }
                    }
                }
                SFAIChatManager.aaa(sFChatConstants$ChatNotificationType, sFAIMonsterTarget, this.MessageDelegator, this.GUID, this.iev, this.iga);
                if (!(SFAIConstants.dkv() > 0.2) || (object = this.igz.aaa(this.ihn.getPosition(), 40.0f, false, sFAIMonsterTarget)).isEmpty()) break;
                SFAIChatManager.aaa(sFChatConstants$ChatNotificationType, (Collection)object, this.MessageDelegator, this.GUID, this.iev, this.iga);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void aga(boolean bl) {
        this.aac(10960, bl);
    }

    public void arn(int n) {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.bjk(false);
        mkj2.avf(false);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ieq);
        mkj2.drg(128);
        mkj2.qkl = n;
        this.MessageDelegator.aaa(mkj2);
    }

    public void abh(double d) {
        this.ihq.abh(d);
    }

    public void agb(boolean bl) {
        this.aac(5552, bl);
    }

    public void cvl() {
        SFAICombatController.aab(this.igw, this.ift);
    }

    public SFVector3 wnw() {
        if (this.ifx == null || this.ifx.ilr() != SFActiveSkill$SkillStates.CHARGING || !rkj.eyl(this.ifx.aod())) {
            this.cmhj = null;
            this.cmhk = 0;
            return null;
        }
        if (this.cmhj == null || this.cmhk != this.ifx.aod()) {
            SFVector3 sFVector3 = this.cte().cbw();
            if (sFVector3 == null) {
                return null;
            }
            this.cmhj = sFVector3.createCopy();
            this.cmhk = this.ifx.aod();
        }
        return this.cmhj;
    }

    public void aal(int n, SFVector3 sFVector3) {
        float f = rlp.ezs(n);
        SFVector3 sFVector32 = this.getPosition();
        if (f <= 0.0f || sFVector3 == null || sFVector32 == null || !rlp.aaj(sFVector32.getX(), sFVector32.getZ(), sFVector3.getX(), sFVector3.getZ())) {
            return;
        }
        this.cmhq = n;
        this.cmhr = this.ctu().TotalTime + (double)f;
        this.cmhs = sFVector3.getX();
        this.cmht = sFVector3.getZ();
        this.stop();
        this.arj(n);
    }

    public void wnx() {
        if (this.cmhq == 0) {
            return;
        }
        this.cmhq = 0;
        this.cmhr = -1.0;
        this.cmhu = true;
        this.arj(65539);
    }

    public boolean amp(SFVector3 sFVector3) {
        if (this.cmhq == 0) {
            return false;
        }
        if (this.ctu().TotalTime >= this.cmhr || sFVector3 == null || rlp.aai(this.cmhs, this.cmht, sFVector3.getX(), sFVector3.getZ())) {
            this.wnx();
            return false;
        }
        return true;
    }

    public boolean wny() {
        boolean bl = this.cmhu;
        this.cmhu = false;
        return bl;
    }

    public void stop() {
        if (this.ifr != null) {
            this.ifr.dcb();
        }
        if (this.ifq != null) {
            this.ifq.dcb();
        }
    }

    public boolean wnz() {
        return this.ihy != null && this.cmhg.alz(this.ihy.TotalTime);
    }

    private static boolean evx(int n) {
        return SFSkillConstants.fdx(n);
    }

    private void woa() {
        if (this.ifr == null || !this.igi || this.cdev || this.chuc) {
            return;
        }
        if (this.ihy == null || !this.cvb()) {
            return;
        }
        if (!this.cmhg.amb(this.ihy.TotalTime)) {
            return;
        }
        this.stop();
        this.arj(66010);
        if (this.cmhh == 0) {
            this.cmhh = SFSpecialEffectConstants.ago(cmhe);
        }
        SFVector3 sFVector3 = this.getPosition();
        if (this.cmhh > 0 && sFVector3 != null && this.ihn != null) {
            SFVector3 sFVector32 = sFVector3.createCopy();
            sFVector32.y += this.ihn.dok();
            this.aaa(this.cmhh, sFVector32, 3.0f);
        }
    }

    private boolean wob() {
        if (!this.cmhi || this.ifr == null || !this.igi || this.cdev || this.chuc) {
            return false;
        }
        if (this.ift == null || this.ift.ikb != SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE || this.ift.ijv == null) {
            return false;
        }
        if (this.igw == null || this.igw.cxe()) {
            return false;
        }
        if (SFAICombatController.aac(this.ifx)) {
            return false;
        }
        if (this.wnw() != null) {
            return false;
        }
        if (this.igz == null || !this.igz.cye()) {
            return false;
        }
        SFVector3 sFVector3 = this.igz.cbw();
        SFVector3 sFVector32 = this.getPosition();
        return sFVector3 != null && sFVector32 != null && sFVector32.distanceLength(sFVector3) <= 5.0f;
    }

    private boolean woc() {
        SFAIMonsterHold$Tick sFAIMonsterHold$Tick = this.cmhg.aaa(this.ihy.TotalTime, this::wob, this.igz != null && this.igz.cye(), SFAIConstants::dkv);
        switch (sFAIMonsterHold$Tick) {
            case HOLD_STUN: {
                this.stop();
                break;
            }
            case STUN_ENDED: {
                this.wnv();
                if (this.ihs == null) break;
                this.ihs.wom();
                break;
            }
            case GUARD_RAISED: {
                this.stop();
                this.arj(218103931);
                break;
            }
            case HOLD_GUARD: {
                this.stop();
                this.ifr.dct();
                break;
            }
            case GUARD_LOWERED: {
                this.wnv();
                break;
            }
        }
        return sFAIMonsterHold$Tick.isHeld();
    }

    @Override
    public String toString() {
        return null;
    }

    public void cvm() {
        SFAICombatController.aac(this.igw, this.ift);
    }

    public void cvn() {
        mjk mjk2 = new mjk();
        mjk2.avf(false);
        mjk2.bjk(false);
        mjk2.bls(false);
        mjk2.ahm(this.GUID);
        mjk2.blu(this.GUID);
        mjk2.psu = true;
        mjk2.blcv = 2.0f;
        mjk2.blcu = 3;
    }

    @Override
    public void aaa(elb elb2) {
        if (this.ien == null || this.ieq == null || this.ieo == null || this.iep == null) {
            SFAIConstants.jaj.bro("Character cannot be created. GUIDAISession:" + String.valueOf(this.ien) + " GUIDMeshObject:" + String.valueOf(this.ieq) + " GUIDCharacterObject:" + String.valueOf(this.ieo) + " GUIDInventory:" + String.valueOf(this.iep) + " Message:" + String.valueOf(elb2));
            assert (false);
            this.ahf("CHARACTER GUIDS ARE NULL!");
            return;
        }
        this.ihb = elb2.afmv;
        this.ihn = this.ihq.ajq(this.ieq);
        if (this.ihn == null || !this.ihn.cqx()) {
            this.cym.aaa(this.ihy.TotalTime + 3.0, bgp.aaa(SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE1, false));
            this.cym.aaa(this.ihy.TotalTime + 5.0, bgp.aaa(SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE2, false));
            this.cym.aaa(this.ihy.TotalTime + 8.0, bgp.aaa(SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE3, false));
        } else {
            this.agc(true);
        }
    }

    @Override
    public void aaa(elc elc2) {
        super.aaa(elc2);
        if (!this.ihq.ajt(this.ieq)) {
            this.ahf("Spawnpoint has no trace of me!");
            return;
        }
        chn.aaa(this.ieo, new nir(0.0f, 0.0f, 0.0f));
    }

    @Override
    public void crp() {
        super.crp();
        SFAISpawnpointLimiter.aaa(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.COUNT_DOWN);
    }

    private float cvo() {
        float f = 100.0f;
        float f2 = (this.ihn.ctn() + 100.0f) / 400.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f3 = 1.0f - f2;
        return f3 *= 0.2f + Math.min(0.8f, this.ihn.dok());
    }

    private void aae(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return;
        }
        double d = 0.2;
        this.ihu.copyFrom(sFVector3);
        this.ihu.x = (float)((double)this.ihu.x + SFAIConstants.aag(0.0, d += (double)(this.cvo() * 0.5f)));
        this.ihu.y = (float)((double)this.ihu.y + ((double)f + SFAIConstants.aag(0.0, d)));
        this.ihu.z = (float)((double)this.ihu.z + SFAIConstants.aag(0.0, d));
        this.ihv.copyFrom(this.ihn.getPosition());
        this.ihv.y += this.ihn.dok();
        float f2 = SFVector3.distance(this.ihv, this.ihu);
        if (!this.ihx.isZero()) {
            float f3 = this.cvu();
            float f4 = f2 / f3;
            this.ihx.multiply(f4);
            this.ihu.add(this.ihx);
        }
        SFVector3.subtract(this.ihu, this.ihv, this.iht);
        this.iht.normalize();
        chn.aaa(this.ieo, nir.akd(this.iht));
    }

    private void aaf(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return;
        }
        this.ihu.copyFrom(sFVector3);
        this.ihv.copyFrom(this.ihn.getPosition());
        this.ihu.y = (float)((double)this.ihu.y + (double)f * SFAIConstants.aag(1.0, (double)0.2f));
        this.ihv.y += this.ihn.doj();
        SFVector3.subtract(this.ihu, this.ihv, this.iht);
        this.iht.normalize();
        chn.aaa(this.ieo, nir.akd(this.iht));
    }

    private void aac(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        float f2;
        float f3;
        float f4;
        if (sFVector3 == null) {
            return;
        }
        if (sFVector32 == null) {
            this.ihx.set(0.0f, 0.0f, 0.0f);
        } else {
            this.ihx.copyFrom(sFVector32);
        }
        this.ihu.copyFrom(sFVector3);
        this.ihv.copyFrom(this.ihn.getPosition());
        this.ihv.y += this.ihn.dok();
        double d = 0.25;
        if (this.ifr != null && this.ifr.dca()) {
            d = 0.35;
        }
        this.ihu.x = (float)((double)this.ihu.x + SFAIConstants.aag(0.0, d += (double)this.cvo()));
        this.ihu.y = (float)((double)this.ihu.y + ((double)f + SFAIConstants.aag(0.0, d)));
        this.ihu.z = (float)((double)this.ihu.z + SFAIConstants.aag(0.0, d));
        float f5 = this.aab(this.ift);
        float f6 = (float)Math.sqrt((this.ihv.x - this.ihu.x) * (this.ihv.x - this.ihu.x) + (this.ihv.z - this.ihu.z) * (this.ihv.z - this.ihu.z));
        float f7 = f6 * f6;
        float f8 = f7 - 4.0f * (f4 = 10.0f * f7 / (f3 = f5 * f5)) * (f4 + (f2 = this.ihu.y - this.ihv.y));
        if (f8 >= 0.0f) {
            f8 = (float)Math.sqrt(f8);
            float f9 = (f6 + f8) / (2.0f * f4);
            float f10 = (f6 - f8) / (2.0f * f4);
            float f11 = Math.min(f9, f10);
            this.ihu.y += f11 * f6 - f2;
            this.ihx.multiply((float)Math.sqrt(f7 + f11 * f11 * f7) / f5);
            this.ihu.add(this.ihx);
        }
        SFVector3.subtract(this.ihu, this.ihv, this.iht);
        this.iht.normalize();
        chn.aaa(this.ieo, nir.akd(this.iht));
    }

    private void cvp() {
        this.aaa(this.ihd);
        this.aaa(this.ihg);
        this.aaa(this.ihe);
        this.aaa(this.ihh);
        this.aaa(this.ihc);
        this.aaa(this.ihf);
    }

    private void aaa(SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo) {
        if (sFAICombatController$SFAIAttackInfo == null) {
            return;
        }
    }

    public void bvz(boolean bl) {
        this.cmhl = bl;
    }

    public boolean wod() {
        return this.cmhl;
    }

    public boolean woe() {
        if (this.igw == null || !this.igw.cqx()) {
            return false;
        }
        List list = this.igw.ars(SFResourceConstants.ulo);
        return list != null && !list.isEmpty();
    }

    private boolean cvq() {
        if (this.iha) {
            return true;
        }
        if (this.ihp == null || !this.ihp.cqx()) {
            return false;
        }
        if (this.igw == null || !this.igw.cqx()) {
            return false;
        }
        if (this.igz != null && !this.igz.cqx()) {
            return false;
        }
        if (this.cmhl && !this.woe()) {
            if (this.cmhm < 0.0) {
                int n = SFGamelogicInfo.sby().arm(cmhv);
                if (n > 0) {
                    this.igw.ace(new int[]{n});
                }
                this.cmhm = this.ihy.TotalTime;
                return false;
            }
            if (this.ihy.TotalTime < this.cmhm + 5.0) {
                return false;
            }
            this.cmhl = false;
        }
        this.ihg = SFAICombatController.aae(this.igw, this.ihp);
        this.ihd = SFAICombatController.aab(this.igw, this.ihp);
        this.ihh = SFAICombatController.aaf(this.igw, this.ihp);
        this.ihe = SFAICombatController.aac(this.igw, this.ihp);
        this.ihf = SFAICombatController.aad(this.igw, this.ihp);
        this.ihc = SFAICombatController.aaa(this.igw, this.ihp);
        this.ift = null;
        this.cvp();
        if (!this.cvj() && !this.cvk()) {
            this.cvi();
        }
        if (SFAIConstants.cdyx) {
            this.ihq.utn().aab(this);
        }
        this.igd = this.ihb.dmh();
        this.cmhi = this.ihb.evz(218103931);
        this.iha = true;
        if (this.ihp.ahd(SFSkillConstants.vxw) != null) {
            this.ifz = true;
        }
        return true;
    }

    private void cvr() {
        SFAITimer sFAITimer = (SFAITimer)this.cym.aiy(this.ihy.TotalTime);
        if (sFAITimer == null) {
            return;
        }
        switch (sFAITimer.dqk()) {
            case MONSTER_INITIALISATION_TAKE1: {
                this.agc(false);
                break;
            }
            case MONSTER_INITIALISATION_TAKE2: {
                this.agc(false);
                break;
            }
            case MONSTER_INITIALISATION_TAKE3: {
                this.agc(true);
                break;
            }
            case ATTACK: {
                this.ify = true;
                break;
            }
            case CHAT: {
                break;
            }
            case SUICIDE: {
                this.cwb();
                break;
            }
            case DROWNING: {
                if (!this.igc) break;
                this.aae("Monster drowned", true);
                break;
            }
            case NO_SOURCE: {
                if (!this.ihi) break;
                this.aae("Monster outside navmesh", true);
                break;
            }
        }
    }

    private void agc(boolean bl) {
        if (this.iha) {
            return;
        }
        this.ihn = this.ihq.ajq(this.ieq);
        if (this.ihn == null || !this.ihn.cqx()) {
            if (bl) {
                nhv.aav(3, "SFAIMonster", "init timeout for " + SFGamelogicInfo.sby().dww(this.iev) + " " + String.valueOf(this.ieq) + ": " + (this.ihn == null ? "no self target on spawnpoint" : this.ihn.vvu()));
                this.ahf("Initialisation timed out!!!");
                this.ihm = true;
            }
            return;
        }
        this.cwa();
        elp elp2 = (elp)this.MessageDelegator.aap(13329, this.GUID, this.ien);
        elp2.afnn = 3;
        float f = 4.5f - 2.0f * (this.ihn.doe() - 0.0f) / 250.0f;
        if (this.igt || this.igq || this.cun()) {
            f = 1.5f;
        }
        elp2.ege = f;
        elp2.egf = f;
        this.MessageDelegator.abd(elp2);
        this.igv = net.abd(this.ien.getNodeID(), this.ieo);
        if (this.igi && !this.igm && !this.igl) {
            this.aag(SFSpecialEffectConstants.yhc, this.getPosition());
        }
    }

    private void agd(boolean bl) {
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, this.igv);
        afs afs2 = new afs();
        afs2.setType(10352);
        afs2.acc(bl);
        eof2.gqd = afs2;
        this.MessageDelegator.abd(eof2);
    }

    private float aab(SFAICombatController$SFAIAttackInfo sFAICombatController$SFAIAttackInfo) {
        float f = 100.0f;
        if (sFAICombatController$SFAIAttackInfo == null) {
            return f;
        }
        if (this.ifx == null) {
            return f;
        }
        if (sFAICombatController$SFAIAttackInfo.ijv == null) {
            return f;
        }
        int n = SFGamelogicInfo.sbz().arm(this.ifx.ioq());
        if (n < 0) {
            return f;
        }
        cfl cfl2 = this.igw.ajl(sFAICombatController$SFAIAttackInfo.ijv);
        if (cfl2 == null) {
            return f;
        }
        int n2 = SFGamelogicInfo.sby().arm(cfl2.fsk());
        ckv ckv2 = new ckv(n, n2);
        cku cku2 = (cku)SFGamelogicInfo.sch().get(ckv2);
        if (cku2 == null) {
            return f;
        }
        f = cku2.ghm();
        return f;
    }

    private float cvs() {
        if (this.cuh() && this.cuu()) {
            return 16.0f;
        }
        float f = 1.0f;
        if (this.ihg != null && this.ihg.ikd > f) {
            f = this.ihg.ikd;
        }
        if (this.ihd != null && this.ihd.ikd > f) {
            f = this.ihd.ikd;
        }
        if (f < 1.0f) {
            f = 1.0f;
        }
        if (f > 4.0f && !this.iia) {
            f = 4.0f;
        }
        return f;
    }

    private SFVector3 cvt() {
        return this.ihq.getPosition();
    }

    private float bem() {
        return this.ihq.dij();
    }

    private float cvu() {
        float f = 100.0f;
        if (this.ifx == null) {
            return f;
        }
        int n = SFGamelogicInfo.sbz().arm(this.ifx.ioq());
        if (n < 0) {
            return f;
        }
        ckv ckv2 = new ckv(n, 0);
        cku cku2 = (cku)SFGamelogicInfo.sch().get(ckv2);
        if (cku2 == null) {
            return f;
        }
        f = cku2.ghi() ? cku2.ghm() : cku2.ghj();
        return f;
    }

    private float aae(SFAIMonsterTarget sFAIMonsterTarget) {
        if (sFAIMonsterTarget.dpi()) {
            return 0.0f;
        }
        if (sFAIMonsterTarget.dpm()) {
            return 1.0f;
        }
        if (sFAIMonsterTarget.dow()) {
            return 3.0f;
        }
        return 0.85f * sFAIMonsterTarget.doj();
    }

    private void aaa(esc esc2) {
        cnw cnw2 = esc2.krw();
        if (cnw2 == null) {
            return;
        }
        if (this.igu && cnw2.gnn() == 2) {
            if (this.ihs != null) {
                this.ihs.czf();
            }
            return;
        }
        if (this.igs && cnw2.gnn() == 3) {
            if (this.ihs != null) {
                this.ihs.czf();
            }
            return;
        }
        if (this.cvz()) {
            return;
        }
        switch (cnw2.gnn()) {
            case 2: {
                this.igc = false;
                break;
            }
            case 3: {
                if (this.ihs != null) {
                    this.ihs.czf();
                }
                this.igc = false;
                break;
            }
            case 4: {
                if (this.ihs != null) {
                    this.ihs.czf();
                }
                if (this.igc) break;
                this.cym.aaa(this.ihy.TotalTime + 10.0, bgp.aaa(SFAITimer$SFAITimerType.DROWNING, false));
                this.igc = true;
                break;
            }
            case 1: {
                this.igc = false;
            }
        }
    }

    private static boolean evy(int n) {
        return SFSkillConstants.copw > 0 && n > 0 && SFGamelogicInfo.sbz().aak(n, SFSkillConstants.copw, true);
    }

    public boolean wof() {
        return this.cmhn;
    }

    public boolean wog() {
        if (this.cmhn || this.iew || this.ihy == null || !this.cvb()) {
            return false;
        }
        if (this.ifr == null || !this.igi || this.cdev || this.chuc) {
            return false;
        }
        if (this.ihq == null || this.ihq instanceof qbo || this.ihq instanceof rfd) {
            return false;
        }
        if (SFResourceConstants.bsf(this.iev) || SFResourceConstants.bsw(this.iev)) {
            return false;
        }
        SFVector3 sFVector3 = this.getPosition();
        if (sFVector3 == null) {
            return false;
        }
        dxg dxg2 = this.MessageDelegator.kbw();
        if (dxg2 == null || dxg2.kbs() == null) {
            return false;
        }
        dxg dxg3 = dxg2.kbs().beo(rfd.wor());
        if (dxg3 == null) {
            return false;
        }
        try {
            this.stop();
            if (this.ihb instanceof ctn) {
                ((ctn)this.ihb).xaj();
            }
            this.cmhn = true;
            this.agb(false);
            this.aga(false);
            if (this.cmho == 0) {
                this.cmho = SFSpecialEffectConstants.ago("se_polymorph_burst");
            }
            if (this.cmho > 0) {
                this.aaa(this.cmho, sFVector3, 3.0f);
            }
            rfd rfd2 = new rfd(this, sFVector3);
            rfd2.setGUID(dxg3.kbu());
            dxg3.aaa(rfd2);
            return true;
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFAIMonster", "beginPolymorph() failed, the monster stays as it was: " + String.valueOf(runtimeException));
            if (this.cmhn) {
                this.cmhn = false;
                this.agb(true);
                this.aga(true);
            }
            return false;
        }
    }

    public void amq(SFVector3 sFVector3) {
        SFVector3 sFVector32;
        if (!this.cmhn) {
            return;
        }
        this.cmhn = false;
        if (sFVector3 != null) {
            this.aaa("Polymorph ended", sFVector3, -1, false);
        }
        this.agb(true);
        this.aga(true);
        if (this.cmhp == 0) {
            this.cmhp = SFSpecialEffectConstants.ago("se_polymorph_revert");
        }
        SFVector3 sFVector33 = sFVector32 = sFVector3 != null ? sFVector3 : this.getPosition();
        if (this.cmhp > 0 && sFVector32 != null) {
            this.aaa(this.cmhp, sFVector32, 2.0f);
        }
        if (this.ihs != null) {
            this.ihs.wom();
        }
    }

    private void woh() {
        if (this.ifr == null) {
            return;
        }
        SFVector3 sFVector3 = this.getPosition();
        SFVector3 sFVector32 = this.ihq.getPosition();
        if (sFVector3 == null || sFVector32 == null) {
            return;
        }
        float f = 3.0f;
        float f2 = sFVector3.x - sFVector32.x;
        float f3 = sFVector3.z - sFVector32.z;
        double d = f2 * f2 + f3 * f3 < 0.25f ? 0.0 : Math.atan2(f3, f2);
        double d2 = d + 0.7;
        SFVector3 sFVector33 = new SFVector3((float)((double)sFVector32.x + 3.0 * Math.cos(d2)), sFVector3.y, (float)((double)sFVector32.z + 3.0 * Math.sin(d2)));
        this.ifr.acc(sFVector33);
        this.ifr.agq(false);
    }

    private void aaa(bsc bsc2) {
        switch (bsc2.Type) {
            case 1: 
            case 4: {
                break;
            }
            case 2: 
            case 3: {
                int n;
                SFGUID sFGUID;
                SFAIMonsterTarget sFAIMonsterTarget;
                if (this.ihq instanceof rfd) {
                    ((rfd)this.ihq).cit("the rabbit was hit");
                    break;
                }
                if (bsc2.Magnitude < 0.0f && SFAIMonster.evy(bsc2.hjm) && this.wog()) break;
                if (bsc2.Magnitude < 0.0f && SFAIMonster.evx(bsc2.hjm)) {
                    this.woa();
                }
                try {
                    if (bsc2.Magnitude < 0.0f && this.ihb instanceof ctn && ctn.ezy(bsc2.hjm)) {
                        ((ctn)this.ihb).xak();
                    }
                }
                catch (RuntimeException runtimeException) {
                    nhv.aav(5, "SFAIMonster", "handleEventOccured() the Kick lockout failed - the hit goes on: " + String.valueOf(runtimeException));
                }
                if (this.iid) {
                    this.iic = this.ihy.TotalTime;
                    this.iid = false;
                }
                if ((sFAIMonsterTarget = this.ihq.ajq(sFGUID = net.acu(bsc2.hjk, n = SFDarkfallConfig.sah() ? 1024 : this.GUID.getNodeID()))) != null && sFAIMonsterTarget.dph()) {
                    float f = bsc2.Magnitude;
                    this.ihq.aad(sFAIMonsterTarget.cwn(), Math.abs(f));
                    this.aac(sFAIMonsterTarget.cwn(), Math.abs(f));
                }
                this.iho = sFAIMonsterTarget;
                this.cchy = this.ihy.TotalTime;
                if (this.ihs != null) {
                    this.ihs.czi();
                }
                if (sFAIMonsterTarget == null) {
                    if (this.ihs == null || this.igz == null || this.igz.cxu() != null && !((double)SFAIConstants.dkw() < 0.15)) break;
                    this.ihs.czf();
                    break;
                }
                boolean bl = false;
                if (this.igz.aar(sFAIMonsterTarget)) {
                    bl = true;
                } else if (SFResourceConstants.ems(sFAIMonsterTarget.getResourceType())) {
                    bl = true;
                } else if (sFAIMonsterTarget.dph()) {
                    if (SFAIConstants.dkv() < 0.05 && (double)this.ihn.doi() <= 0.1) {
                        this.ihq.aac(sFAIMonsterTarget.dop(), this.ihy.TotalTime);
                        chs chs2 = this.ihq.aaz(sFAIMonsterTarget);
                        SFAIChatManager.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_SYSTEM, sFAIMonsterTarget, this.MessageDelegator, this.GUID, this.iev, this.ihn.getDisplayName(), chs2.FirstName);
                    }
                } else {
                    if (this.ihn.ctn() > 2.0f * sFAIMonsterTarget.ctn() && SFAIConstants.dkv() > Math.sqrt(1.25f * this.ihn.doi())) {
                        bl = true;
                    }
                    if (2.0f * this.ihn.ctn() < sFAIMonsterTarget.ctn() && SFAIConstants.dkv() > Math.sqrt(2.0f * this.ihn.doi())) {
                        bl = true;
                    }
                }
                if (!bl) break;
                if (this.igz instanceof SFAILocalTargetManagerComplex) {
                    this.aed(bsc2.Magnitude * 0.3f);
                    float f = -bsc2.Magnitude;
                    if (bsc2.EffectType > 0 && bsc2.EffectType == bsb.chxb) {
                        f *= SFAIConstants.chxa;
                    }
                    ((SFAILocalTargetManagerComplex)this.igz).aaa(sFAIMonsterTarget, f, this.ihy);
                }
                if (this.ihs == null) break;
                this.ihs.czg();
                break;
            }
        }
    }

    private void aac(SFGUID sFGUID, float f) {
        SFGUID sFGUID2;
        SFAIMonsterTarget sFAIMonsterTarget = this.ihq.ajq(sFGUID);
        if (sFAIMonsterTarget != null && (sFGUID2 = sFAIMonsterTarget.azj()) != null) {
            float f2 = f;
            if (this.iif.containsKey(sFGUID2)) {
                f2 += ((Float)this.iif.get(sFGUID2)).floatValue();
            }
            this.iif.put(sFGUID2, Float.valueOf(f2));
        }
        float f3 = f;
        if (this.iie.containsKey(sFGUID)) {
            f3 += ((Float)this.iie.get(sFGUID)).floatValue();
        }
        this.iie.put(sFGUID, Float.valueOf(f3));
        SFGUID sFGUID3 = this.cvv();
        if (this.iii) {
            this.ado(this.but(sFGUID3), this.but(this.iig));
        }
    }

    private SFGUID but(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.ihq.ajq(sFGUID);
        if (sFAIMonsterTarget == null) {
            return sFGUID;
        }
        SFGUID sFGUID2 = sFAIMonsterTarget.dos();
        return sFGUID2 != null ? sFGUID2 : sFGUID;
    }

    private SFGUID cvv() {
        SFGUID sFGUID;
        float f;
        float f2 = this.cvw();
        if (f2 > (f = this.cvx())) {
            sFGUID = this.iih;
        } else {
            sFGUID = this.iig;
            SFAIMonsterTarget sFAIMonsterTarget = this.ihq.ajq(this.iig);
            if (sFAIMonsterTarget != null && sFAIMonsterTarget.azj() != null) {
                sFGUID = this.iih = sFAIMonsterTarget.azj();
            }
        }
        return sFGUID;
    }

    private float cvw() {
        SFGUID sFGUID = null;
        float f = 0.0f;
        for (Map.Entry entry : this.iif.entrySet()) {
            float f2 = ((Float)entry.getValue()).floatValue();
            if (!(f2 > f)) continue;
            f = f2;
            sFGUID = (SFGUID)entry.getKey();
        }
        if (sFGUID != null && !sFGUID.equals(this.iih)) {
            this.iih = sFGUID;
            this.iii = true;
        }
        return f;
    }

    private float cvx() {
        SFGUID sFGUID = SFGUID.DUMMY_GUID;
        float f = 0.0f;
        for (Map.Entry entry : this.iie.entrySet()) {
            float f2 = ((Float)entry.getValue()).floatValue();
            if (!(f2 > f)) continue;
            f = f2;
            sFGUID = (SFGUID)entry.getKey();
        }
        if (sFGUID != null && !sFGUID.equals(this.iig)) {
            this.iig = sFGUID;
            this.iii = true;
        }
        return f;
    }

    private void cvy() {
        if (this.ihr) {
            return;
        }
        if (!this.igr) {
            return;
        }
        if (this.ihn.doi() > 0.1f) {
            return;
        }
        this.ihr = true;
        this.cym.aaa(this.ihy.TotalTime + 2.2, bgp.aaa(SFAITimer$SFAITimerType.SUICIDE, false));
        this.aga(false);
        this.arj(65907);
        this.aac(352, Float.valueOf(0.0f));
    }

    private boolean abz(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return true;
        }
        float f = this.ihn.dof();
        if (f < 0.5f) {
            f = 0.5f;
        }
        if (this.ifr != null) {
            float f2 = 9.5f;
            if (this.ifr.dcp()) {
                f2 = 11.5f;
            }
            if (this.ifr.dcl()) {
                f = Math.max(f, f2 / (float)this.ifr.dcn());
            }
        }
        return this.ihn.getPosition().distanceLength(sFVector3) < f;
    }

    private boolean cvz() {
        if (this.igp) {
            return true;
        }
        if (this.igs) {
            return true;
        }
        if (this.igu) {
            return true;
        }
        if (this.iia) {
            return true;
        }
        if (this.ifu) {
            return true;
        }
        return this.igf;
    }

    private void aed(float f) {
        if (this.igy) {
            return;
        }
        this.iib += f;
    }

    private void cwa() {
        this.ihp = new bdc(this.ieo);
        this.ihp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ihp);
        this.igw = new SFAIInventoryManager(this.ieo, this.ien, this.iep, this.ihb);
        this.igw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.igw);
        this.ihs = this.ifu ? new bdg(this) : (this.igf ? new bdh(this) : (this.iia ? new bdj(this) : new bdi(this)));
        this.ihz = new bdk(this);
        this.ihk = new bdb();
    }

    private boolean aag(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return true;
        }
        float f2 = sFVector3.distanceLength(this.cvt());
        float f3 = this.bem() * f * (1.0f + SFAIConstants.dkw());
        return f2 < this.bem() - f3;
    }

    private boolean aaa(SFAICombatController$SFAIAttackInfo$AttackInfoType sFAICombatController$SFAIAttackInfo$AttackInfoType) {
        if (this.ifx == null) {
            return false;
        }
        if (this.ifv != sFAICombatController$SFAIAttackInfo$AttackInfoType) {
            return false;
        }
        return SFAICombatController.aac(this.ifx);
    }

    private SFVector2 aab(SFVector2 sFVector2) {
        if (sFVector2 == null) {
            return null;
        }
        float f = this.ihn.doi() + (this.ihn.ctm().x + this.ihn.ctm().y) / 3.0f;
        float f2 = 1.0f;
        this.ihw.x = 1.0f * (float)Math.cos(f);
        this.ihw.y = 1.0f * (float)Math.sin(f);
        this.ihw.add(sFVector2);
        return this.ihw;
    }

    private void cwb() {
        this.aaa(this.ihn, SFGamelogicInfo.sbv().arm("Impact Damage"), 1000.0f, this.iho);
        this.agb(false);
        this.aaa(this.ihn, SFGamelogicInfo.sbv().arm("Impact Damage"), 55.0f + 15.0f * SFAIConstants.dkw(), 4.0f, 7.5f, SFAIMonster$SFAIAOEDamageSourcePosition.ONPLACE);
    }

    private void aaa(eli eli2) {
        this.igb = eli2;
        if (this.ihs != null) {
            this.ihs.cze();
        }
    }

    private void cwc() {
        if (!(this.igz instanceof SFAILocalTargetManagerComplex)) {
            return;
        }
        if (!this.igu && this.ifr.dcm() <= bdb.imm) {
            this.ihq.aac(this.ieq, ((SFAILocalTargetManagerComplex)this.igz).cxr());
        }
        if (SFAIConstants.cdyg) {
            if (this.ihy.TotalTime - this.cdxh < (double)SFAIConstants.cdyh) {
                return;
            }
            this.cdxh = this.ihy.TotalTime;
        }
        ((SFAILocalTargetManagerComplex)this.igz).aax(this.ihy);
    }

    public Map cwd() {
        return this.iie;
    }

    public void aah(Map map2) {
        this.iie = map2;
    }
}

