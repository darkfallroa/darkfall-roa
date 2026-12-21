// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ags
extends gwn {
    private bhk avl = null;
    private Map avm = hsj.bvU();

    public ags() {
        super(true);
    }

    public void a(bhk bhk2) {
        this.avl = bhk2;
    }

    @Override
    protected kor a(Node node, String string, boolean bl2) {
        if (string.equals("SFConsumeSkill")) {
            dnv dnv2 = new dnv();
            this.a(dnv2, node);
            return dnv2;
        }
        if (string.equals("SFContainerSkill")) {
            bib bib2 = new bib();
            this.a(bib2, node);
            return bib2;
        }
        if (string.equals("SFContainerGankSkill")) {
            arg arg2 = new arg();
            this.a(arg2, node);
            return arg2;
        }
        if (string.equals("SFContainerMeleeSkill")) {
            dcm dcm2 = new dcm();
            this.a(dcm2, node);
            return dcm2;
        }
        if (string.equals("SFContainerMeleePowerSkill")) {
            zr zr2 = new zr();
            this.a(zr2, node);
            return zr2;
        }
        if (string.equals("SFContainerMissileSkill")) {
            hrd hrd2 = new hrd();
            this.a(hrd2, node);
            return hrd2;
        }
        if (string.equals("SFContainerSpell")) {
            drk drk2 = new drk();
            this.a(drk2, node);
            return drk2;
        }
        if (string.equals("SFContainerMissileSpell")) {
            bhl bhl2 = new bhl();
            this.a(bhl2, node);
            return bhl2;
        }
        if (string.equals("SFContainerThrowingSkill")) {
            zp zp2 = new zp();
            this.a(zp2, node);
            return zp2;
        }
        if (string.equals("SFCraftingSkillServer")) {
            lzt lzt2 = new lzt();
            this.a(lzt2, node);
            return lzt2;
        }
        if (string.equals("SFCraftingEnchantingSkillServer")) {
            wy wy2 = new wy();
            this.a(wy2, node);
            return wy2;
        }
        if (string.equals("SFDiggingSkill")) {
            evb evb2 = new evb();
            this.a(evb2, node);
            return evb2;
        }
        if (string.equals("SFPraySkill")) {
            mcd mcd2 = new mcd();
            this.a(mcd2, node);
            return mcd2;
        }
        if (string.equals("SFEnchantingSkill")) {
            kxz kxz2 = new kxz();
            this.a(kxz2, node);
            return kxz2;
        }
        if (string.equals("SFFlameThrowerSkill")) {
            bjt bjt2 = new bjt();
            this.a(bjt2, node);
            return bjt2;
        }
        if (string.equals("SFFlyingSkillServer")) {
            atw atw2 = new atw();
            this.a(atw2, node);
            return atw2;
        }
        if (string.equals("SFJumpSkill")) {
            fxp fxp2 = new fxp();
            this.a(fxp2, node);
            return fxp2;
        }
        if (string.equals("SFMissileModificationSkill")) {
            jjr jjr2 = new jjr();
            this.a(jjr2, node, bl2);
            return jjr2;
        }
        if (string.equals("SFModificationSkill")) {
            caj caj2 = new caj();
            this.a(caj2, node, bl2);
            return caj2;
        }
        if (string.equals("SFMovementDurationSkill")) {
            guc guc2 = new guc();
            this.a(guc2, node);
            return guc2;
        }
        if (string.equals("SFPassiveSkill")) {
            aml aml2 = new aml();
            this.a(aml2, node);
            return aml2;
        }
        if (string.equals("SFPerformFunctionSkill")) {
            bzl bzl2 = new bzl();
            this.a(bzl2, node, bl2);
            return bzl2;
        }
        if (string.equals("SFUseItemSkill")) {
            ldl ldl2 = new ldl();
            this.a(ldl2, node, bl2);
            return ldl2;
        }
        if (string.equals("SFRepairingSkill")) {
            gyz gyz2 = new gyz();
            this.a(gyz2, node);
            return gyz2;
        }
        if (string.equals("SFServerSkill")) {
            fgx fgx2 = new fgx();
            this.a(fgx2, node, bl2);
            return fgx2;
        }
        if (string.equals("SFSkinningSkill")) {
            gum gum2 = new gum();
            this.a(gum2, node);
            return gum2;
        }
        if (string.equals("SFHarvestingSkill")) {
            do do_ = new do();
            this.a(do_, node);
            return do_;
        }
        if (string.equals("SFAreaModificationSkill")) {
            cza cza2 = new cza();
            this.a(cza2, node, bl2);
            return cza2;
        }
        if (string.equals("SFUseObjectSkill")) {
            kcn kcn2 = new kcn();
            this.a(kcn2, node);
            return kcn2;
        }
        if (string.equals("SFBindRuneSkill")) {
            bsv bsv2 = new bsv();
            this.a(bsv2, node);
            return bsv2;
        }
        if (string.equals("SFTeleportSkill")) {
            bcm bcm2 = new bcm();
            this.a(bcm2, node);
            return bcm2;
        }
        if (string.equals("SFUnspawnSkill")) {
            iaw iaw2 = new iaw();
            this.a(iaw2, node);
            return iaw2;
        }
        if (string.equals("SFDurationSkillServer")) {
            gyl gyl2 = new gyl();
            this.a(gyl2, node);
            return gyl2;
        }
        if (string.equals("SFReadSkill")) {
            gck gck2 = new gck();
            this.a(gck2, node);
            return gck2;
        }
        if (string.equals("SFReviveSkill")) {
            egt egt2 = new egt();
            this.a(egt2, node);
            return egt2;
        }
        if (string.equals("SFSummonPlayerSkill")) {
            axh axh2 = new axh();
            this.a(axh2, node);
            return axh2;
        }
        if (string.equals("SFFireGunSkill")) {
            kcw kcw2 = new kcw();
            this.a(kcw2, node, false);
            return kcw2;
        }
        if (string.equals("SFFireDepthChargeSkill")) {
            deh deh2 = new deh();
            this.a(deh2, node, false);
            return deh2;
        }
        throw new cml("SkillClassName '" + string + "' is invalid.");
    }

    private SFGUID bk(SFGUID sFGUID) {
        return lp.hR().aO(sFGUID.getObjectSpaceGUID()).DT();
    }

    private void a(kor kor2, Node node) {
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = ags.bJ(node2);
        kor2.au(n2);
        node2 = jqv.i("SFAdvancementRate", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFAdvancementRate' has invalid value.");
        }
        kor2.setAdvancementRate(f2);
        node2 = jqv.i("SFImportance", node);
        float f3 = jqv.dL(node2);
        if (f3 < 0.0f) {
            throw new fwd("Node 'SFImportance' has invalid value.");
        }
        kor2.jx(f3);
        List list = jqv.h("SFXPHeir", node);
        if (list.size() > 0) {
            ild[] ildArray = new ild[list.size()];
            ild ild2 = null;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                try {
                    ild2 = this.bN((Node)list.get(i2));
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of XPHeir " + i2 + " failed.", iyg2);
                }
                ildArray[i2] = ild2;
            }
            kor2.a(ildArray);
        }
    }

    private void a(loa loa2, Node node, boolean bl2) {
        int n2;
        Object object;
        List list;
        this.a((kor)loa2, node);
        Node node2 = jqv.i("SFBlockingName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFBlockingName' has invalid value.");
        }
        SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes = SFSkillConstants$BlockingTypes.getBlockingType(string);
        if (sFSkillConstants$BlockingTypes == null) {
            throw new fwd("BlockingName '" + string + "' is invalid.");
        }
        if (bl2) {
            if (sFSkillConstants$BlockingTypes != SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
                throw new fwd("BlockingName '" + string + "' is invalid. A subskill must have blockingname '" + (Object)((Object)SFSkillConstants$BlockingTypes.BLOCK_NOTHING) + "'");
            }
        } else if (sFSkillConstants$BlockingTypes == SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            throw new fwd("BlockingName '" + string + "' is invalid. A skill can't have blockingname '" + (Object)((Object)SFSkillConstants$BlockingTypes.BLOCK_NOTHING) + "'");
        }
        loa2.b(sFSkillConstants$BlockingTypes);
        node2 = jqv.i("SFReportName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFReportName' has invalid value.");
        }
        SFSkillConstants$ReportTypes sFSkillConstants$ReportTypes = SFSkillConstants$ReportTypes.getReportType(string2);
        if (sFSkillConstants$ReportTypes == null) {
            throw new fwd("ReportName '" + string2 + "' is invalid.");
        }
        loa2.a(sFSkillConstants$ReportTypes);
        node2 = jqv.i("SFFunctionName", node);
        int n3 = ags.bK(node2);
        loa2.pA(n3);
        node2 = jqv.i("SFSpecialEffectDuration", node);
        float f2 = jqv.dL(node2);
        if ((double)f2 < 0.0) {
            throw new fwd("Node 'SFSpecialEffectDuration' has invalid value.");
        }
        loa2.kc(f2);
        lfn[] lfnArray = this.bL(node);
        if (lfnArray != null) {
            loa2.b(lfnArray);
        }
        if (!(list = jqv.h("SFAnimationInfo", node)).isEmpty()) {
            object = new cyu[list.size()];
            for (n2 = 0; n2 < ((cyu[])object).length; ++n2) {
                try {
                    object[n2] = this.bM((Node)list.get(n2));
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("'SFAnimationInfo' node " + n2 + " could not be parsed.", iyg2);
                }
            }
            loa2.a((cyu[])object);
        }
        if ((node2 = jqv.f("SFSkillController", node)) != null) {
            object = this.bT(node2);
            loa2.b((hfv)object);
        }
        if ((list = jqv.h("SFSkillTimer", node)).size() > 0) {
            object = new hda[list.size()];
            for (n2 = 0; n2 < list.size(); ++n2) {
                try {
                    object[n2] = this.bU((Node)list.get(n2));
                    continue;
                }
                catch (iyg iyg3) {
                    throw new iyg("Parsing of SkillTimer " + n2 + " failed.", iyg3);
                }
            }
            loa2.a((hda[])object);
        }
        if ((list = jqv.h("SFSpecialEffectInfo", node)).size() > 0) {
            object = new epi[list.size()];
            epi epi2 = null;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                try {
                    epi2 = this.bS((Node)list.get(i2));
                }
                catch (iyg iyg4) {
                    throw new iyg("Parsing of SpecialEffectInfo " + i2 + " failed.", iyg4);
                }
                object[i2] = epi2;
            }
            loa2.a((epi[])object);
        }
    }

    private void a(aml aml2, Node node) {
        this.a((kor)aml2, node);
    }

    private void a(fgx fgx2, Node node, boolean bl2) {
        this.a((loa)fgx2, node, bl2);
    }

    private void a(guc guc2, Node node) {
        this.a((gyl)guc2, node);
        List list = jqv.h("SFMovementDirection", node);
        if (list.size() < 0) {
            throw new iyg("No 'SFMovementDirection' nodes were found.");
        }
        SFVector3[] sFVector3Array = new SFVector3[6];
        Node node2 = null;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            node2 = (Node)list.get(i2);
            Node node3 = jqv.i("SFDirectionName", node2);
            String string = jqv.dJ(node3);
            if (string == null || string.trim().equals("")) {
                throw new fwd("Node 'SFDirectionName' has invalid value.");
            }
            int n2 = arc.cy(string);
            if (n2 < 0) {
                throw new fwd("DirectionName '" + string + "' is invalid.");
            }
            node3 = jqv.i("SFDirectionVector", node2);
            SFVector3 sFVector3 = jqv.dS(node3);
            if (sFVector3 == null) {
                throw new fwd("Node 'SFDirectionVector' has invalid value.");
            }
            sFVector3Array[n2] = sFVector3;
        }
        guc2.a(sFVector3Array);
        Node node4 = jqv.i("SFEnableBoost", node);
        boolean bl2 = jqv.dQ(node4);
        guc2.bP(bl2);
        node4 = jqv.i("SFBoostSkillName", node);
        int n3 = ags.bJ(node4);
        if (bl2 && n3 <= 0) {
            throw new fwd("Node 'SFBoostSkillName' has invalid value.");
        }
        guc2.ge(n3);
        node4 = jqv.i("SFMinimumStaminaValue", node);
        float f2 = jqv.dL(node4);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFMinimumStaminaValue' has invalid value.");
        }
        guc2.bG(f2);
        node4 = jqv.i("SFRechargingStaminaValue", node);
        float f3 = jqv.dL(node4);
        if (f3 < 0.0f) {
            throw new fwd("Node 'SFRechargingStaminaValue' has invalid value.");
        }
        guc2.bH(f3);
    }

    private void a(atw atw2, Node node) {
        this.a((gyl)atw2, node);
    }

    private void a(fxp fxp2, Node node) {
        this.a(fxp2, node, false);
        Node node2 = jqv.i("SFDirectionVector", node);
        SFVector3 sFVector3 = jqv.dS(node2);
        if (sFVector3 == null) {
            throw new fwd("Node 'SFDirectionVector' has invalid value.");
        }
        fxp2.ax(sFVector3);
    }

    private void a(gyl gyl2, Node node) {
        this.a(gyl2, node, false);
        Node node2 = jqv.i("SFDelaySkillConsuming", node);
        boolean bl2 = jqv.dQ(node2);
        gyl2.kW(bl2);
        List list = jqv.h("SFPerformingObject", node);
        if (!list.isEmpty()) {
            lmt[] lmtArray = new lmt[list.size()];
            for (int i2 = 0; i2 < list.size(); ++i2) {
                try {
                    lmtArray[i2] = this.bV((Node)list.get(i2));
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of PerformingObject " + i2 + " failed.", iyg2);
                }
            }
            gyl2.a(lmtArray);
        }
    }

    private void a(bjt bjt2, Node node) {
        this.a(bjt2, node, true);
        Node node2 = jqv.i("SFEffectName", node);
        int n2 = this.i(node2);
        node2 = jqv.i("SFFlameSpecialEffectName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFFlameSpecialEffectName' has invalid value.");
        }
        int n3 = lut.Q(string);
        if (n3 <= 0) {
            throw new fwd("FlameSpecialEffectName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFLineLength", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("Node 'SFLineLength' has invalid value.");
        }
        node2 = jqv.i("SFMagnitude", node);
        float f3 = jqv.dL(node2);
        if (f3 <= 0.0f) {
            throw new fwd("Node 'SFMagnitude' has invalid value.");
        }
        node2 = jqv.i("SFRadius", node);
        float f4 = jqv.dL(node2);
        if (f4 <= 0.0f) {
            throw new fwd("Node 'SFRadius' has invalid value.");
        }
        bjt2.ab(n2);
        bjt2.if(n3);
        bjt2.q(f2);
        bjt2.cJ(f3);
        bjt2.setRadius(f4);
    }

    private void a(jjr jjr2, Node node, boolean bl2) {
        this.a((fgx)jjr2, node, bl2);
        Node node2 = jqv.i("SFMagnitudePortion", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("MagnitudePortion is invalid.");
        }
        if (f2 > 1.0f) {
            throw new fwd("MagnitudePortion is invalid.");
        }
        jjr2.ds(f2);
        node2 = jqv.i("SFTargetGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd(" Node 'SFTargetGroupName' has invalid value.");
        }
        int n2 = lji.rL(string);
        if (n2 < 0) {
            throw new fwd(" TargetGroupName '" + string + "' is invalid.");
        }
        jjr2.kE(n2);
        node2 = jqv.i("SFForceName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFForceName' has invalid value.");
        }
        int n3 = arc.cC(string2);
        if (n3 <= 0) {
            throw new fwd("ForceName '" + string2 + "' is invalid.");
        }
        jjr2.kH(n3);
        node2 = jqv.i("SFForceSkillFunctionName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFForceSkillFunctionName' has invalid value.");
        }
        int n4 = dzg.hG(string3);
        if (n4 <= 0) {
            throw new fwd("ForceSkillFunctionName '" + string3 + "' is invalid.");
        }
        jjr2.kK(n4);
        node2 = jqv.i("SFRadiusName", node);
        String string4 = jqv.dJ(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new fwd("Node 'SFRadiusName' has invalid value.");
        }
        SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes = SFSkillPowerConstants$RadiusTypes.getRadiusType(string4);
        if (sFSkillPowerConstants$RadiusTypes == null) {
            throw new fwd("RadiusName '" + string4 + "' is invalid.");
        }
        jjr2.a(sFSkillPowerConstants$RadiusTypes);
        node2 = jqv.i("SFReachableFromCenter", node);
        boolean bl3 = jqv.dQ(node2);
        jjr2.ek(bl3);
    }

    private void a(caj caj2, Node node, boolean bl2) {
        this.a((fgx)caj2, node, bl2);
        Node node2 = jqv.i("SFTargetGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd(" Node 'SFTargetGroupName' has invalid value.");
        }
        int n2 = lji.rL(string);
        if (n2 < 0) {
            throw new fwd(" TargetGroupName '" + string + "' is invalid.");
        }
        caj2.kE(n2);
        node2 = jqv.i("SFEffectName", node);
        int n3 = this.i(node2);
        caj2.ab(n3);
        node2 = jqv.i("SFModifierConfigType", node);
        int n4 = this.hLp.v(node2);
        caj2.kF(n4);
        node2 = jqv.i("SFModifierLayerName", node);
        int n5 = this.hLp.u(node2);
        caj2.kG(n5);
        node2 = jqv.i("SFForceName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFForceName' has invalid value.");
        }
        int n6 = arc.cC(string2);
        if (n6 <= 0) {
            throw new fwd("ForceName '" + string2 + "' is invalid.");
        }
        caj2.kH(n6);
        node2 = jqv.i("SFDurationSkillFunctionName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFDurationSkillFunctionName' has invalid value.");
        }
        int n7 = dzg.hG(string3);
        if (n7 <= 0) {
            throw new fwd("DurationSkillFunctionName '" + string3 + "' is invalid.");
        }
        caj2.kI(n7);
        node2 = jqv.i("SFEffectDurationSkillFunctionName", node);
        String string4 = jqv.dJ(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new fwd("Node 'SFEffectDurationSkillFunctionName' has invalid value.");
        }
        int n8 = dzg.hG(string4);
        if (n8 <= 0) {
            throw new fwd("EffectDurationSkillFunctionName '" + string4 + "' is invalid.");
        }
        caj2.kJ(n8);
        node2 = jqv.i("SFForceSkillFunctionName", node);
        String string5 = jqv.dJ(node2);
        if (string5 == null || string5.trim().equals("")) {
            throw new fwd("Node 'SFForceSkillFunctionName' has invalid value.");
        }
        int n9 = dzg.hG(string5);
        if (n9 <= 0) {
            throw new fwd("ForceSkillFunctionName '" + string5 + "' is invalid.");
        }
        caj2.kK(n9);
        node2 = jqv.i("SFMagnitudePortion", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("MagnitudePortion is invalid.");
        }
        if (f2 > 1.0f) {
            throw new fwd("MagnitudePortion is invalid.");
        }
        caj2.ds(f2);
        node2 = jqv.i("SFEnableStopModification", node);
        boolean bl3 = jqv.dQ(node2);
        caj2.ed(bl3);
    }

    private void a(cza cza2, Node node, boolean bl2) {
        this.a((caj)cza2, node, bl2);
        Node node2 = jqv.i("SFRadiusName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFRadiusName' has invalid value.");
        }
        SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes = SFSkillPowerConstants$RadiusTypes.getRadiusType(string);
        if (sFSkillPowerConstants$RadiusTypes == null) {
            throw new fwd("RadiusName '" + string + "' is invalid.");
        }
        cza2.a(sFSkillPowerConstants$RadiusTypes);
        node2 = jqv.i("SFAttachToObject", node);
        boolean bl3 = jqv.dQ(node2);
        cza2.eZ(bl3);
        node2 = jqv.i("SFReachableFromCenter", node);
        boolean bl4 = jqv.dQ(node2);
        cza2.ek(bl4);
        node2 = jqv.i("SFEffectFunctionName", node);
        int n2 = ags.bK(node2);
        cza2.mX(n2);
    }

    private void a(bzl bzl2, Node node, boolean bl2) {
        this.a((fgx)bzl2, node, bl2);
        Node node2 = jqv.i("SFEnableStopFunction", node);
        boolean bl3 = jqv.dQ(node2);
        node2 = jqv.i("SFRequestFunctionCompletionResult", node);
        boolean bl4 = jqv.dQ(node2);
        bzl2.dW(bl3);
        bzl2.dX(bl4);
    }

    private void a(bib bib2, Node node) {
        Object object;
        Object object2;
        assert (this.avl != null) : "SkillFactory is null!";
        this.a((gyl)bib2, node);
        Node node2 = jqv.i("SFGainXPAfterTargetCheck", node);
        boolean bl2 = jqv.dQ(node2);
        bib2.cA(bl2);
        List list = jqv.h("SFTargetInfo", node);
        if (!list.isEmpty()) {
            if (list.size() == 1) {
                object2 = this.x((Node)list.get(0));
                bib2.b((htj)object2);
                if (((htj)object2).Qk() && bib2.j(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING)) {
                    throw new iyg("Skill '" + bib2.getName() + "' accepts multiple targets but contains a performing skilltimer.");
                }
            } else if (list.size() == 2) {
                object2 = new fdl();
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    object = this.x((Node)list.get(i2));
                    if (object instanceof btc) {
                        if (((fdl)object2).fXD != null) {
                            throw new iyg("Too many SFTargetInfoMount found.");
                        }
                        ((fdl)object2).fXD = (btc)object;
                        continue;
                    }
                    if (((fdl)object2).fXE != null) {
                        throw new iyg("Too many regular SFTargetInfos found.");
                    }
                    ((fdl)object2).fXE = object;
                }
                if (((fdl)object2).fXD.duZ != ((fdl)object2).fXE.duZ) {
                    throw new iyg("TargetGroupType is different in TargetInfoMounted and TargetInfoUnmounted.");
                }
                ((fdl)object2).duZ = ((fdl)object2).fXD.duZ;
                bib2.b((htj)object2);
                if (((htj)object2).Qk() && bib2.j(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING)) {
                    throw new iyg("Skill '" + bib2.getName() + "' accepts multiple targets but has performing timer.");
                }
            } else {
                throw new iyg("Too many 'SFTargetInfo' nodes found.");
            }
        }
        if ((object2 = jqv.h("SFSubSkillName", node)).isEmpty()) {
            throw new iyg("ContainerSkill '" + bib2.getName() + "' contains no '" + "SFSubSkillName" + "' nodes.");
        }
        fgx[] fgxArray = new fgx[object2.size()];
        object = null;
        fgx fgx2 = null;
        for (int i3 = 0; i3 < object2.size(); ++i3) {
            object = jqv.dJ((Node)object2.get(i3));
            if (object == null || ((String)object).trim().equals("")) {
                throw new fwd("Node 'SFSubSkillName' has invalid value.");
            }
            fgx2 = (fgx)this.avl.d((String)object, true);
            if (fgx2 == null) {
                throw new fwd("SubSkill with skillname '" + (String)object + "' is null.");
            }
            if (fgx2.cnV() != null) {
                throw new iyg("SubSkill with skillname '" + (String)object + "' should not contain any skilltimers.");
            }
            if (fgx2.getGUID() == null && bib2.getGUID() != null) {
                this.a((kor)fgx2, bib2.getGUID());
            }
            fgxArray[i3] = fgx2;
            fgxArray[i3].lJ(true);
        }
        bib2.a(fgxArray);
    }

    private void a(kor kor2, SFGUID sFGUID) {
        kor2.setGUID(this.bk(sFGUID));
        if (kor2 instanceof bib) {
            fgx[] fgxArray = ((bib)kor2).Nb();
            for (int i2 = 0; i2 < fgxArray.length; ++i2) {
                this.a((kor)fgxArray[i2], sFGUID);
            }
        }
    }

    private void a(arg arg2, Node node) {
        this.a((bib)arg2, node);
        Node node2 = jqv.i("SFDelayTimerLength", node);
        float f2 = jqv.dL(node2);
        arg2.bB(f2);
    }

    private void a(dcm dcm2, Node node) {
        this.a((bib)dcm2, node);
        Node node2 = jqv.i("SFBaseAttributeName", node);
        int n2 = this.sh.bP(node2);
        dcm2.nA(n2);
        node2 = jqv.i("SFBlockingTimerBase", node);
        float f2 = jqv.dL(node2);
        dcm2.au(f2);
        node2 = jqv.i("SFCriticalModifier", node);
        float f3 = jqv.dL(node2);
        dcm2.eI(f3);
        node2 = jqv.i("SFForceModifier", node);
        float f4 = jqv.dL(node2);
        dcm2.eJ(f4);
        node2 = jqv.i("SFMagnitudeModifier", node);
        float f5 = jqv.dL(node2);
        dcm2.ay(f5);
        node2 = jqv.i("SFMagnitudeMultiplier", node);
        float f6 = jqv.dL(node2);
        dcm2.eK(f6);
        node2 = jqv.i("SFMagnitudeSkillModifier", node);
        float f7 = jqv.dL(node2);
        dcm2.eL(f7);
        node2 = jqv.i("SFSkillCheckBase", node);
        float f8 = jqv.dL(node2);
        dcm2.v(f8);
        node2 = jqv.i("SFSkillTimerGeneral", node);
        float f9 = jqv.dL(node2);
        dcm2.dS(f9);
        node2 = jqv.i("SFStaminaMultiplier", node);
        float f10 = jqv.dL(node2);
        dcm2.dT(f10);
        node2 = jqv.i("SFThreatModifier", node);
        float f11 = jqv.dL(node2);
        dcm2.eM(f11);
    }

    private void a(zr zr2, Node node) {
        this.a((bib)zr2, node);
        Node node2 = jqv.i("SFBlockingTimerBase", node);
        float f2 = jqv.dL(node2);
        node2 = jqv.i("SFDurationBase", node);
        float f3 = jqv.dL(node2);
        node2 = jqv.i("SFDurationSkillModifier", node);
        float f4 = jqv.dL(node2);
        node2 = jqv.i("SFMagnitudeBase", node);
        float f5 = jqv.dL(node2);
        node2 = jqv.i("SFMagnitudeModifier", node);
        float f6 = jqv.dL(node2);
        node2 = jqv.i("SFManaCostMultiplier", node);
        float f7 = jqv.dL(node2);
        zr2.au(f2);
        zr2.av(f3);
        zr2.aw(f4);
        zr2.ax(f5);
        zr2.ay(f6);
        zr2.az(f7);
    }

    private void a(hrd hrd2, Node node) {
        this.a((dcm)hrd2, node);
        Node node2 = jqv.i("SFRangeMultiplier", node);
        float f2 = jqv.dL(node2);
        hrd2.hm(f2);
        if (hrd2.Nc() == null || !(hrd2.Nc() instanceof akz)) {
            throw new iyg("All ContainerMissileSpells must have a SFTargetInfoMissile node.");
        }
    }

    private void a(drk drk2, Node node) {
        this.a((bib)drk2, node);
        Node node2 = jqv.i("SFBlockingTimerBase", node);
        float f2 = jqv.dL(node2);
        drk2.au(f2);
        node2 = jqv.i("SFDelayTimerBase", node);
        float f3 = jqv.dL(node2);
        drk2.dv(f3);
        node2 = jqv.i("SFDurationBase", node);
        float f4 = jqv.dL(node2);
        drk2.av(f4);
        node2 = jqv.i("SFDurationSkillModifier", node);
        float f5 = jqv.dL(node2);
        drk2.aw(f5);
        node2 = jqv.i("SFFailureModifier", node);
        float f6 = jqv.dL(node2);
        drk2.fa(f6);
        node2 = jqv.i("SFMagnitudeBase", node);
        float f7 = jqv.dL(node2);
        drk2.ax(f7);
        node2 = jqv.i("SFMagnitudeModifier", node);
        float f8 = jqv.dL(node2);
        drk2.ay(f8);
        node2 = jqv.i("SFManaCostMultiplier", node);
        float f9 = jqv.dL(node2);
        drk2.az(f9);
        node2 = jqv.i("SFProficiencyBase", node);
        float f10 = jqv.dL(node2);
        drk2.fb(f10);
        node2 = jqv.i("SFDurationSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFDurationSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string);
        if (n2 <= 0) {
            throw new fwd("DurationSkillFunctionName '" + string + "' is invalid.");
        }
        drk2.kI(n2);
    }

    private void a(bhl bhl2, Node node) {
        this.a((drk)bhl2, node);
        Node node2 = jqv.i("SFMissileInfoName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFMissileInfoName' has invalid value.");
        }
        aod aod2 = (aod)this.avm.get(string);
        if (aod2 == null) {
            throw new fwd("MissileInfoName '" + string + "' is invalid.");
        }
        bhl2.cB(aod2.getType());
        if (bhl2.Nc() == null || !(bhl2.Nc() instanceof akz)) {
            throw new iyg("All ContainerMissileSpells must have a SFTargetInfoMissile node.");
        }
    }

    private void a(zp zp2, Node node) {
        this.a((bib)zp2, node);
    }

    private void a(dnv dnv2, Node node) {
        this.a(dnv2, node, false);
    }

    private void a(lzt lzt2, Node node) {
        this.a((gyl)lzt2, node);
        Node node2 = jqv.i("SFDurationSkillModifier", node);
        float f2 = jqv.dL(node2);
        lzt2.aw(f2);
        node2 = jqv.i("SFDurationTimerBase", node);
        float f3 = jqv.dL(node2);
        lzt2.fl(f3);
        node2 = jqv.i("SFSkillCheckAttributeModifier", node);
        float f4 = jqv.dL(node2);
        lzt2.u(f4);
        node2 = jqv.i("SFSkillCheckBase", node);
        float f5 = jqv.dL(node2);
        lzt2.v(f5);
        node2 = jqv.i("SFSkillCheckModifier", node);
        float f6 = jqv.dL(node2);
        lzt2.w(f6);
    }

    private void a(wy wy2, Node node) {
        this.a((lzt)wy2, node);
        Node node2 = jqv.i("SFEnchantmentName1", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFEnchantmentName1' has invalid value.");
        }
        hek hek2 = hsj.mD(string);
        if (hek2 == null) {
            throw new fwd("EnchantmentName1 '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFEnchantmentName2", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFEnchantmentName2' has invalid value.");
        }
        hek hek3 = hsj.mD(string2);
        if (hek3 == null) {
            throw new fwd("EnchantmentName2 '" + string2 + "' is invalid.");
        }
        wy2.cq(hek2.Type);
        wy2.cr(hek3.Type);
    }

    private void a(kxz kxz2, Node node) {
        this.a((gyl)kxz2, node);
    }

    private void a(gum gum2, Node node) {
        this.a(gum2, node, true);
    }

    private void a(evb evb2, Node node) {
        this.a((gyl)evb2, node);
        Node node2 = jqv.i("SFSkillCheckAttributeModifier", node);
        float f2 = jqv.dL(node2);
        node2 = jqv.i("SFSkillCheckBase", node);
        float f3 = jqv.dL(node2);
        node2 = jqv.i("SFSkillCheckModifier", node);
        float f4 = jqv.dL(node2);
        evb2.u(f2);
        evb2.v(f3);
        evb2.w(f4);
    }

    private void a(mcd mcd2, Node node) {
        this.a((gyl)mcd2, node);
    }

    private void a(do do_, Node node) {
        this.a((gyl)do_, node);
        Node node2 = jqv.i("SFSkillCheckAttributeModifier", node);
        float f2 = jqv.dL(node2);
        node2 = jqv.i("SFSkillCheckBase", node);
        float f3 = jqv.dL(node2);
        node2 = jqv.i("SFSkillCheckModifier", node);
        float f4 = jqv.dL(node2);
        do_.u(f2);
        do_.v(f3);
        do_.w(f4);
    }

    private void a(kcn kcn2, Node node) {
        this.a((gyl)kcn2, node);
    }

    private void a(bsv bsv2, Node node) {
        this.a((gyl)bsv2, node);
    }

    private void a(bcm bcm2, Node node) {
        this.a((gyl)bcm2, node);
    }

    private void a(iaw iaw2, Node node) {
        this.a((gyl)iaw2, node);
    }

    private htj x(Node node) {
        assert (node != null);
        Node node2 = jqv.i("SFTargetInfoName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFTargetInfoName' has invalid value.");
        }
        SFSkillConstants$TargetInfoTypes sFSkillConstants$TargetInfoTypes = SFSkillConstants$TargetInfoTypes.getTargetInfoType(string);
        if (sFSkillConstants$TargetInfoTypes == null) {
            throw new fwd("TargetInfoName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$TargetInfoTypes) {
            case TARGETINFO_DISC: {
                byi byi2 = new byi();
                this.a(byi2, node);
                return byi2;
            }
            case TARGETINFO_LINE: {
                idw idw2 = new idw();
                this.a(idw2, node);
                return idw2;
            }
            case TARGETINFO_MISSILE: {
                akz akz2 = new akz();
                this.a(akz2, node);
                return akz2;
            }
            case TARGETINFO_MOUNT: {
                btc btc2 = new btc();
                this.a(btc2, node);
                return btc2;
            }
            case TARGETINFO_SPHERE: {
                fjj fjj2 = new fjj();
                this.a(fjj2, node);
                return fjj2;
            }
            case TARGETINFO_TARGETING_CONSTRAINT: {
                bkn bkn2 = new bkn();
                return bkn2;
            }
            case TARGETINFO_WHIRLWIND: {
                hnw hnw2 = new hnw();
                this.a(hnw2, node);
                return hnw2;
            }
        }
        throw new fwd("TargetInfoName '" + string + "' is invalid.");
    }

    private void a(htj htj2, Node node) {
        Node node2 = jqv.i("SFTargetGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd(" Node 'SFTargetGroupName' has invalid value.");
        }
        int n2 = lji.rL(string);
        if (n2 < 0) {
            throw new fwd(" TargetGroupName '" + string + "' is invalid.");
        }
        htj2.duZ = n2;
    }

    private void a(byi byi2, Node node) {
        this.a((htj)byi2, node);
        Node node2 = jqv.i("SFRadius", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd(" Node 'SFRadius' has invalid value.");
        }
        node2 = jqv.i("SFEnableAlternativeHarvesting", node);
        boolean bl2 = jqv.dQ(node2);
        byi2.dpc = f2;
        byi2.dpd = bl2;
    }

    private void a(idw idw2, Node node) {
        this.a((htj)idw2, node);
        Node node2 = jqv.i("SFFindMultipleTargets", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFLength", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd(" Node 'SFLength' has invalid value.");
        }
        idw2.iMb = bl2;
        idw2.Length = f2;
    }

    private void a(akz akz2, Node node) {
        SFVector3 sFVector3;
        this.a((htj)akz2, node);
        Node node2 = jqv.i("SFStartDirection", node);
        akz2.StartDirection = sFVector3 = jqv.dS(node2);
    }

    private void a(btc btc2, Node node) {
        this.a((htj)btc2, node);
    }

    private void a(fjj fjj2, Node node) {
        this.a((htj)fjj2, node);
        Node node2 = jqv.i("SFRadius", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd(" Node 'SFRadius' has invalid value.");
        }
        node2 = jqv.i("SFReachableFromCenter", node);
        boolean bl2 = jqv.dQ(node2);
        fjj2.Radius = f2;
        fjj2.dzf = bl2;
    }

    private void a(hnw hnw2, Node node) {
        this.a((htj)hnw2, node);
        Node node2 = jqv.i("SFRadius", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd(" Node 'SFRadius' has invalid value.");
        }
        node2 = jqv.i("SFReachableFromCenter", node);
        boolean bl2 = jqv.dQ(node2);
        hnw2.Radius = f2;
        hnw2.dzf = bl2;
    }
}

