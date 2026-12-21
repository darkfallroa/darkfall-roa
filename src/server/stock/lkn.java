// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.TreeMap;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lkn
extends alc
implements bba {
    public lrf[] lmK;
    private static final ljj drf = new ljj(eab.eRk);
    private static final ljj lmL = new ljj(eab.eRi);
    private static final ljj lmM = new ljj(eab.eRj);
    private final lzk cNR = new lzk(470, 491, "gui/melee_extension_background_01.dds");
    private final att eeQ;
    private final ihe lmN;
    private final bcs aK;
    private are eeU;
    private ids on;
    private bua drt;
    private bua lmO;
    lrf lmP;
    private ems lmQ;
    private final SFGUID hut;
    private hw eAF;
    private ggz lmR;
    private int lmS;
    private kca giL = null;
    private final hcz drd = new kyg(this);
    private final hcz lmT = new kyh(this);
    private final hcz lmU = new kya(this);
    private hcz hz = new kyb(this);
    private hcz drm = new kyd(this);
    private hcz lmV = new kye(this);

    public lkn(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID, boolean bl2) {
        super(hnf2, string, sFPoint, sFSize);
        this.aK = (bcs)hnf2;
        this.hut = sFGUID;
        this.eAF = new hw(this);
        this.eAF.fA();
        int n2 = bl2 ? arc.aRE : arc.aRQ;
        this.Lq(n2);
        this.eeQ = new att(hnf2, "Background", SFPoint.ZERO, this.cNR.ang, this.cNR);
        this.c(this.eeQ);
        this.lmN = new ihe(hnf2, "Skill List", new SFPoint(0, 3), this.cmS(), this);
        this.c(this.lmN);
        dck dck2 = new dck(this.aK, "Header", new SFPoint(14, this.cmS().H + 13), new SFSize(this.getWidth() - 28, 14), this.aK.kDF, "Choose upgrade to apply to selected skill");
        this.c(dck2);
        int n3 = 40;
        int n4 = this.getHeight() - n3;
        att att2 = new att(hnf2, (String)null, new SFPoint(0, n4 - 4), new SFSize(this.getWidth(), 4), this.aK.byg.kbl);
        this.c(att2);
        ids ids2 = new ids(hnf2, "BottomPanel", new SFPoint(0, n4), new SFSize(this.getWidth(), n3), this.aK.kEy);
        this.c(ids2);
        this.drt = new bua(hnf2, "Purchase Button", new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, this.aK.kDZ, "Upgrade Skill");
        this.drt.eB().a(true, this.drm);
        this.drt.pv(true);
        ids2.c(this.drt);
        this.lmO = new bua(hnf2, "Remove Button", new SFPoint(200, 4), new SFSize(128, 32), SFControlButton$Mode.Click, this.aK.kDZ, "Remove Upgrade");
        this.lmO.eB().a(true, this.lmV);
        this.lmO.pv(true);
        ids2.c(this.lmO);
        lqp lqp2 = (lqp)this.eAF.getMessageDelegator().a(4613, this.eAF.getGUID(), ((amh)this.aK.fbb).aHN.gQ);
        lqp2.kJR = 1;
        this.eAF.getMessageDelegator().d(lqp2);
        this.aK.JP.aun().a(true, this.hz);
    }

    @Override
    protected void B() {
        super.B();
        this.eAF.fB();
    }

    private final SFSize cmS() {
        return new SFSize(465, 206);
    }

    @Override
    protected boolean ar(int n2) {
        if (this.eeU != null) {
            this.eeU.ar(n2);
            return true;
        }
        return super.ar(n2);
    }

    private final void Lq(int n2) {
        TreeMap treeMap = kvs.cgJ();
        TreeMap treeMap2 = kvs.cgJ();
        List list = hsj.bvK().a(hsj.bvK().pi(n2), true, true);
        list.add(0, hsj.bvK().pi(n2));
        for (fcv fcv2 : list) {
            big big2 = (big)fcv2;
            efc efc2 = lji.Lc(big2.getType());
            if (efc2 == null) continue;
            lrf lrf2 = new lrf();
            lrf2.Type = big2.getType();
            lrf2.Name = big2.getTypeName();
            lrf2.DisplayName = big2.KQ().h();
            lrf2.cIj = big2.getDescription();
            lrf2.hO = big2.kS();
            for (int i2 = 0; i2 < efc2.fil.length; ++i2) {
                ems ems2 = this.a(efc2.fil[i2], efc2.fim[i2]);
                int n3 = efc.a(efc2.SkillType, efc2.fil[i2]);
                String string = "" + n3 + " " + lkn.h(efc2.fil[i2]);
                treeMap.put(string, ems2);
            }
            lrf2.lsI = treeMap.values().toArray(new ems[treeMap.size()]);
            treeMap2.put(big2.getType(), lrf2);
            treeMap.clear();
        }
        this.lmK = treeMap2.values().toArray(new lrf[treeMap2.size()]);
    }

    private final ems a(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, int n2) {
        ems ems2 = new ems();
        ems2.fsj = sFSkillExtension$ExtensionType;
        ems2.Name = "" + (Object)((Object)sFSkillExtension$ExtensionType);
        ems2.DisplayName = lkn.h(sFSkillExtension$ExtensionType);
        ems2.Effect = lkn.j(sFSkillExtension$ExtensionType);
        ems2.fsk = lkn.i(sFSkillExtension$ExtensionType);
        ems2.fsl = n2;
        ems2.hO = this.k(sFSkillExtension$ExtensionType);
        return ems2;
    }

    private static final String h(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return "Jump Shot";
            }
            case ALLOW_FIRING_UNDER_WATER: {
                return "Aquatic Shot";
            }
            case DESTROYER: {
                return "Destroyer";
            }
            case DOUBLE_JUMP: {
                return "Double-Jump";
            }
            case GUARDSMAN: {
                return "Guardsman";
            }
            case INDESTRUCTIBLE: {
                return "Indestructible";
            }
            case MAGE_HUNTER: {
                return "Mage Hunter";
            }
            case MAGE_KILLER: {
                return "Mage Killer";
            }
            case MANA_SHIELD: {
                return "Mana Shield";
            }
            case MASTER_SCOUT: {
                return "Master Scout";
            }
            case SIDE_STEP: {
                return "Double-Step";
            }
            case UNFAZED: {
                return "Unfazed";
            }
        }
        assert (false);
        return "" + (Object)((Object)sFSkillExtension$ExtensionType);
    }

    private static final String i(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return "Max mana is reduced by 10%.";
            }
            case ALLOW_FIRING_UNDER_WATER: {
                return "Max mana is reduced by 5%.";
            }
            case DESTROYER: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case DOUBLE_JUMP: {
                return "Max mana is reduced by 5%.";
            }
            case GUARDSMAN: {
                return "Max mana is reduced by 10%.";
            }
            case INDESTRUCTIBLE: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case MAGE_HUNTER: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case MAGE_KILLER: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case MANA_SHIELD: {
                return "None.";
            }
            case MASTER_SCOUT: {
                return "None.";
            }
            case SIDE_STEP: {
                return "Max mana is reduced by 5%.";
            }
            case UNFAZED: {
                return "Max mana is reduced by 10%.";
            }
        }
        assert (false);
        return "" + (Object)((Object)sFSkillExtension$ExtensionType);
    }

    private static final String j(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return "Allows archery while jumping.";
            }
            case ALLOW_FIRING_UNDER_WATER: {
                return "Allows archery under water.";
            }
            case DESTROYER: {
                return "Increases melee damage against targets wielding a staff by 40%.";
            }
            case DOUBLE_JUMP: {
                return "Allows double-jump.";
            }
            case GUARDSMAN: {
                return "Reduces stamina drain on parrying by 75%. Requires level 50 in Parry.";
            }
            case INDESTRUCTIBLE: {
                return "Increases magic protections by 7.0, increases max health by 10 points.";
            }
            case MAGE_HUNTER: {
                return "Increases magic protections by 3.0. Increases max health by 10 points. Requires level 50 in Archery.";
            }
            case MAGE_KILLER: {
                return "Increases archery damage against targets wielding a staff by 20%. Requires level 90 in Archery.";
            }
            case MANA_SHIELD: {
                return "10% of incoming damage points is traded against 15% points of mana.";
            }
            case MASTER_SCOUT: {
                return "Increases max ID range by 10 units.";
            }
            case SIDE_STEP: {
                return "Allows double-tap sidestep.";
            }
            case UNFAZED: {
                return "Reduces stamina drain when taking damage with 50%.";
            }
        }
        assert (false);
        return "" + (Object)((Object)sFSkillExtension$ExtensionType);
    }

    private final lzk k(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return this.aK.byg.arT;
            }
            case EXTRA_DAMAGE: {
                return this.aK.byg.arU;
            }
            case FASTER_MISSILE: {
                return this.aK.byg.arV;
            }
            case LONGER_MAX_TRAVEL: {
                return this.aK.byg.arW;
            }
            case ALLOW_FIRING_UNDER_WATER: {
                return this.aK.byg.arX;
            }
            case CONSUME_LESS_STAMINA: {
                return this.aK.byg.arY;
            }
            case DESTROYER: {
                return this.aK.byg.arZ;
            }
            case DOUBLE_JUMP: {
                return this.aK.byg.asa;
            }
            case GUARDSMAN: {
                return this.aK.byg.asb;
            }
            case INDESTRUCTIBLE: {
                return this.aK.byg.asc;
            }
            case MAGE_HUNTER: {
                return this.aK.byg.asd;
            }
            case MAGE_KILLER: {
                return this.aK.byg.ase;
            }
            case MANA_SHIELD: {
                return this.aK.byg.asf;
            }
            case MASTER_SCOUT: {
                return this.aK.byg.asg;
            }
            case SIDE_STEP: {
                return this.aK.byg.ash;
            }
            case UNFAZED: {
                return this.aK.byg.asi;
            }
        }
        assert (false);
        return lzk.lEn;
    }

    void a(ems ems2) {
        this.lmQ = ems2;
        if (ems2 == null) {
            this.drt.pv(true);
            return;
        }
        int n2 = efc.a(this.lmP.Type, ems2.fsj);
        switch (n2) {
            case 1: {
                if (this.lmP.lsG != ems2.fsj) break;
                this.drt.pv(true);
                return;
            }
            case 2: {
                if (this.lmP.lsH != ems2.fsj) break;
                this.drt.pv(true);
                return;
            }
        }
        this.drt.pv(!this.l(ems2.fsj));
        this.cmT();
    }

    void a(lrf lrf2) {
        if (this.eeU != null) {
            this.eeU.remove();
            this.eeU = null;
        }
        this.lmP = lrf2;
        this.a((ems)null);
        if (lrf2 == null) {
            return;
        }
        int n2 = this.lmN.getHeight() + 34;
        this.eeU = new are(this.fvt, "Extension List", new SFPoint(0, n2), new SFSize(this.getWidth() - 5, this.getHeight() - n2 - 49), lrf2.lsI, this);
        this.c(this.eeU);
        this.cmT();
    }

    private void eV(String string) {
        this.aK.a(string, null, new ljj[]{drf}, null, drf, drf, this.drd);
    }

    private void oX(boolean bl2) {
        if (this.lmQ == null) {
            this.cmT();
            return;
        }
        if (this.lmP == null) {
            this.cmT();
            return;
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = null;
        int n2 = efc.a(this.lmP.Type, this.lmQ.fsj);
        switch (n2) {
            case 1: {
                if (this.lmP.lsG == null) {
                    this.cmT();
                    return;
                }
                sFSkillExtension$ExtensionType = this.lmP.lsG;
                break;
            }
            case 2: {
                if (this.lmP.lsH == null) {
                    this.cmT();
                    return;
                }
                sFSkillExtension$ExtensionType = this.lmP.lsH;
                break;
            }
            default: {
                assert (false);
                this.cmT();
                return;
            }
        }
        if (!bl2) {
            String string = "Are you certain you want to remove your " + lkn.h(sFSkillExtension$ExtensionType) + " upgrade?";
            this.giL = this.aK.a(string, null, new ljj[]{lmL, lmM}, null, lmL, lmM, this.lmU);
            return;
        }
        this.lmR = (ggz)this.eAF.getMessageDelegator().a(11781, this.eAF.getGUID(), this.hut);
        this.lmR.hnB = 5;
        this.lmR.SkillType = this.lmP.Type;
        this.lmR.hnG = sFSkillExtension$ExtensionType.ordinal();
        this.lmR.gce = this.aK.cN().aHN.kNU.KN.abu;
        this.lmR.Uk = this.aK.cN().aHN.gQ;
        this.eAF.getMessageDelegator().d(this.lmR);
    }

    private void oY(boolean bl2) {
        if (this.lmP == null) {
            assert (false);
            return;
        }
        if (this.lmQ == null) {
            assert (false);
            return;
        }
        int n2 = this.lmQ.fsl;
        int n3 = (int)this.aK.cN().aHN.kNU.cfE();
        if (n2 > n3) {
            this.eV("You do not have enough gold. Gold required: " + n2);
            return;
        }
        if (!bl2) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = null;
            int n4 = efc.a(this.lmP.Type, this.lmQ.fsj);
            switch (n4) {
                case 1: {
                    sFSkillExtension$ExtensionType = this.lmP.lsG;
                    break;
                }
                case 2: {
                    sFSkillExtension$ExtensionType = this.lmP.lsH;
                }
            }
            String string = sFSkillExtension$ExtensionType == null ? "Are you certain you want to buy " + this.lmQ.DisplayName + " for " + n2 + " gold?" : "Are you certain you want to buy " + this.lmQ.DisplayName + " for " + n2 + " gold?\nThis will remove your current " + lkn.h(sFSkillExtension$ExtensionType) + " upgrade.";
            this.giL = this.aK.a(string, null, new ljj[]{lmL, lmM}, null, lmL, lmM, this.lmT);
            return;
        }
        this.lmR = (ggz)this.eAF.getMessageDelegator().a(11781, this.eAF.getGUID(), this.hut);
        this.lmR.hnB = 4;
        this.lmR.SkillType = this.lmP.Type;
        this.lmR.hnG = this.lmQ.fsj.ordinal();
        this.lmR.gce = this.aK.cN().aHN.kNU.KN.abu;
        this.lmR.Uk = this.aK.cN().aHN.gQ;
        this.eAF.getMessageDelegator().d(this.lmR);
    }

    private void a(ksz ksz2) {
        int n2;
        this.lmS = (int)this.aK.JP.auk();
        TreeMap treeMap = kvs.cgJ();
        if (ksz2.kJS != null) {
            efc[] efcArray = ksz2.kJS;
            int n3 = efcArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                efc efc2 = efcArray[n2];
                treeMap.put(efc2.SkillType, efc2.fil);
            }
        }
        for (int i2 = 0; i2 < this.lmK.length; ++i2) {
            SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = (SFSkillExtension$ExtensionType[])treeMap.get(this.lmK[i2].Type);
            this.lmK[i2].lsG = null;
            this.lmK[i2].lsH = null;
            if (sFSkillExtension$ExtensionTypeArray == null || sFSkillExtension$ExtensionTypeArray.length == 0) continue;
            for (n2 = 0; n2 < sFSkillExtension$ExtensionTypeArray.length; ++n2) {
                int n4 = efc.a(this.lmK[i2].Type, sFSkillExtension$ExtensionTypeArray[n2]);
                if (n4 == 1) {
                    this.lmK[i2].lsG = sFSkillExtension$ExtensionTypeArray[n2];
                    continue;
                }
                if (n4 != 2) continue;
                this.lmK[i2].lsH = sFSkillExtension$ExtensionTypeArray[n2];
            }
        }
        if (this.eeU != null) {
            this.eeU.Ci();
        }
        this.a(this.lmQ);
        this.cmT();
    }

    private void cmT() {
        if (this.lmQ == null) {
            this.lmO.pv(true);
            return;
        }
        if (this.lmP.lsG == null && this.lmP.lsH == null) {
            this.lmO.pv(true);
            return;
        }
        if (this.lmP.lsG == this.lmQ.fsj || this.lmP.lsH == this.lmQ.fsj) {
            this.lmO.pv(false);
        } else {
            this.lmO.pv(true);
        }
    }

    private void b(ard ard2) {
        lqp lqp2 = (lqp)this.eAF.getMessageDelegator().a(4613, this.eAF.getGUID(), ((amh)this.aK.fbb).aHN.gQ);
        lqp2.kJR = 1;
        this.eAF.getMessageDelegator().d(lqp2);
    }

    private void cY() {
        int n2 = (int)this.aK.JP.auk();
        if (this.lmS != 0 && n2 != this.lmS) {
            this.lmS = 0;
            lqp lqp2 = (lqp)this.eAF.getMessageDelegator().a(4613, this.eAF.getGUID(), ((amh)this.aK.fbb).aHN.gQ);
            lqp2.kJR = 1;
            this.eAF.getMessageDelegator().d(lqp2);
        }
    }

    private boolean l(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return true;
            }
            case EXTRA_DAMAGE: {
                return false;
            }
            case FASTER_MISSILE: {
                return false;
            }
            case LONGER_MAX_TRAVEL: {
                return false;
            }
            case ALLOW_FIRING_UNDER_WATER: {
                return true;
            }
            case CONSUME_LESS_STAMINA: {
                return false;
            }
            case DESTROYER: {
                return true;
            }
            case DOUBLE_JUMP: {
                return true;
            }
            case GUARDSMAN: {
                gft gft2 = ((amh)this.aK.fbb).aHN.d(bie.hP(arc.aST));
                return gft2 != null && gft2.getLevel() >= 50.0f;
            }
            case INDESTRUCTIBLE: {
                return true;
            }
            case MAGE_HUNTER: {
                gft gft3 = ((amh)this.aK.fbb).aHN.d(bie.hP(arc.aRg));
                return gft3 != null && gft3.getLevel() >= 50.0f;
            }
            case MAGE_KILLER: {
                gft gft4 = ((amh)this.aK.fbb).aHN.d(bie.hP(arc.aRg));
                return gft4 != null && gft4.getLevel() >= 90.0f;
            }
            case MANA_SHIELD: {
                return true;
            }
            case MASTER_SCOUT: {
                return true;
            }
            case SIDE_STEP: {
                return true;
            }
            case UNFAZED: {
                return true;
            }
        }
        assert (false);
        return false;
    }

    @Override
    public boolean a(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean b(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11782: {
                this.b((ard)sFMessageBase);
                return true;
            }
            case 4614: {
                this.a((ksz)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean a(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean a(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResponseBase sFResponseBase) {
        return false;
    }

    static /* synthetic */ kca a(lkn lkn2) {
        return lkn2.giL;
    }

    static /* synthetic */ ljj cmU() {
        return lmL;
    }

    static /* synthetic */ void a(lkn lkn2, boolean bl2) {
        lkn2.oY(bl2);
    }

    static /* synthetic */ void b(lkn lkn2, boolean bl2) {
        lkn2.oX(bl2);
    }

    static /* synthetic */ void b(lkn lkn2) {
        lkn2.cY();
    }
}

