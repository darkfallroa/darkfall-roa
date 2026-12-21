// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lyr
extends lyt {
    private dhj eau = null;
    private Map bipx = SFGamelogicInfo.sci();

    public lyr() {
        super(true);
    }

    public void aaa(dhj dhj2) {
        this.eau = dhj2;
    }

    @Override
    protected dhf aad(Node node, String string, boolean bl) {
        if (string.equals("SFConsumeSkill")) {
            dkz dkz2 = new dkz();
            this.aaa(dkz2, node);
            return dkz2;
        }
        if (string.equals("SFOpenPackageSkill")) {
            dlf dlf2 = new dlf();
            this.aaa(dlf2, node);
            return dlf2;
        }
        if (string.equals("SFContainerSkill")) {
            djy djy2 = new djy();
            this.aaa(djy2, node);
            return djy2;
        }
        if (string.equals("SFContainerGankSkill")) {
            djt djt2 = new djt();
            this.aaa(djt2, node);
            return djt2;
        }
        if (string.equals("SFContainerMeleeSkill")) {
            djv djv2 = new djv();
            this.aaa(djv2, node);
            return djv2;
        }
        if (string.equals("SFContainerMeleePowerSkill")) {
            dju dju2 = new dju();
            this.aaa(dju2, node);
            return dju2;
        }
        if (string.equals("SFContainerMissileSkill")) {
            djw djw2 = new djw();
            this.aaa(djw2, node);
            return djw2;
        }
        if (string.equals("SFContainerSpell")) {
            djz djz2 = new djz();
            this.aaa(djz2, node);
            return djz2;
        }
        if (string.equals("SFMasteryAreaContainerSkill")) {
            qtf qtf2 = new qtf();
            this.aaa(qtf2, node);
            return qtf2;
        }
        if (string.equals("SFMasteryCapstoneContainerSkill")) {
            rac rac2 = new rac();
            this.aaa(rac2, node);
            return rac2;
        }
        if (string.equals("SFMasteryTauntContainerSkill")) {
            rad rad2 = new rad();
            this.aaa(rad2, node);
            return rad2;
        }
        if (string.equals("SFContainerMissileSpell")) {
            djx djx2 = new djx();
            this.aaa(djx2, node);
            return djx2;
        }
        if (string.equals("SFContainerThrowingSkill")) {
            dka dka2 = new dka();
            this.aaa(dka2, node);
            return dka2;
        }
        if (string.equals("SFCraftingSkillServer")) {
            dkc dkc2 = new dkc();
            this.aaa(dkc2, node);
            return dkc2;
        }
        if (string.equals("SFCraftingEnchantingSkillServer")) {
            dkb dkb2 = new dkb();
            this.aaa(dkb2, node);
            return dkb2;
        }
        if (string.equals("SFDiggingSkill")) {
            dkk dkk2 = new dkk();
            this.aaa(dkk2, node);
            return dkk2;
        }
        if (string.equals("SFPraySkill")) {
            dkm dkm2 = new dkm();
            this.aaa(dkm2, node);
            return dkm2;
        }
        if (string.equals("SFSetPvpSkill")) {
            dkr dkr2 = new dkr();
            this.aaa(dkr2, node);
            return dkr2;
        }
        if (string.equals("SFMasterySwapSkill")) {
            reb reb2 = new reb();
            this.aaa(reb2, node);
            return reb2;
        }
        if (string.equals("SFCapitalRecall")) {
            dkj dkj2 = new dkj();
            this.aaa(dkj2, node);
            return dkj2;
        }
        if (string.equals("SFEnchantingSkill")) {
            dke dke2 = new dke();
            this.aaa(dke2, node);
            return dke2;
        }
        if (string.equals("SFGemEnchantingSkill")) {
            dkh dkh2 = new dkh();
            this.aaa(dkh2, node);
            return dkh2;
        }
        if (string.equals("SFDyeingSkill")) {
            dkd dkd2 = new dkd();
            this.aaa(dkd2, node);
            return dkd2;
        }
        if (string.equals("SFFlameThrowerSkill")) {
            dlc dlc2 = new dlc();
            this.aaa(dlc2, node);
            return dlc2;
        }
        if (string.equals("SFFlyingSkillServer")) {
            dkw dkw2 = new dkw();
            this.aaa(dkw2, node);
            return dkw2;
        }
        if (string.equals("SFJumpSkill")) {
            dlm dlm2 = new dlm();
            this.aaa(dlm2, node);
            return dlm2;
        }
        if (string.equals("SFMissileModificationSkill")) {
            dld dld2 = new dld();
            this.aaa(dld2, node, bl);
            return dld2;
        }
        if (string.equals("SFModificationSkill")) {
            dle dle2 = new dle();
            this.aaa(dle2, node, bl);
            return dle2;
        }
        if (string.equals("SFMovementDurationSkill")) {
            SFMovementDurationSkill sFMovementDurationSkill = new SFMovementDurationSkill();
            this.aaa(sFMovementDurationSkill, node);
            return sFMovementDurationSkill;
        }
        if (string.equals("SFPassiveSkill")) {
            dhe dhe2 = new dhe();
            this.aaa(dhe2, node);
            return dhe2;
        }
        if (string.equals("SFPerformFunctionSkill")) {
            dlg dlg2 = new dlg();
            this.aaa(dlg2, node, bl);
            return dlg2;
        }
        if (string.equals("SFUseItemSkill")) {
            dll dll2 = new dll();
            this.aaa(dll2, node, bl);
            return dll2;
        }
        if (string.equals("SFMasteryAbilitySkill")) {
            qtg qtg2 = new qtg();
            this.aaa(qtg2, node, bl);
            return qtg2;
        }
        if (string.equals("SFPingWaypointSkill")) {
            dli dli2 = new dli();
            this.aaa(dli2, node, bl);
            return dli2;
        }
        if (string.equals("SFPingClanWaypointSkill")) {
            dlh dlh2 = new dlh();
            this.aaa(dlh2, node, bl);
            return dlh2;
        }
        if (string.equals("SFRepairingSkill")) {
            dkg dkg2 = new dkg();
            this.aaa(dkg2, node);
            return dkg2;
        }
        if (string.equals("SFServerSkill")) {
            djq djq2 = new djq();
            this.aaa(djq2, node, bl);
            return djq2;
        }
        if (string.equals("SFSkinningSkill")) {
            dlk dlk2 = new dlk();
            this.aaa(dlk2, node);
            return dlk2;
        }
        if (string.equals("SFHarvestingSkill")) {
            dkf dkf2 = new dkf();
            this.aaa(dkf2, node);
            return dkf2;
        }
        if (string.equals("SFScanResourceSkill")) {
            dlj dlj2 = new dlj();
            this.aaa(dlj2, node, bl);
            return dlj2;
        }
        if (string.equals("SFAreaModificationSkill")) {
            dky dky2 = new dky();
            this.aaa(dky2, node, bl);
            return dky2;
        }
        if (string.equals("SFUseObjectSkill")) {
            dkv dkv2 = new dkv();
            this.aaa(dkv2, node);
            return dkv2;
        }
        if (string.equals("SFBindRuneSkill")) {
            dki dki2 = new dki();
            this.aaa(dki2, node);
            return dki2;
        }
        if (string.equals("SFTeleportSkill")) {
            dkt dkt2 = new dkt();
            this.aaa(dkt2, node);
            return dkt2;
        }
        if (string.equals("SFUnspawnSkill")) {
            dku dku2 = new dku();
            this.aaa(dku2, node);
            return dku2;
        }
        if (string.equals("SFDurationSkillServer")) {
            SFDurationSkillServer sFDurationSkillServer = new SFDurationSkillServer();
            this.aaa(sFDurationSkillServer, node);
            return sFDurationSkillServer;
        }
        if (string.equals("SFParrySkillServer")) {
            djs djs2 = new djs();
            this.aaa(djs2, node);
            return djs2;
        }
        if (string.equals("SFReadSkill")) {
            dkn dkn2 = new dkn();
            this.aaa(dkn2, node);
            return dkn2;
        }
        if (string.equals("SFResearchSkill")) {
            dko dko2 = new dko();
            this.aaa(dko2, node);
            return dko2;
        }
        if (string.equals("SFSchematicsSkill")) {
            dkq dkq2 = new dkq();
            this.aaa(dkq2, node);
            return dkq2;
        }
        if (string.equals("SFReviveSkill")) {
            dkp dkp2 = new dkp();
            this.aaa(dkp2, node);
            return dkp2;
        }
        if (string.equals("SFMuggingSkill")) {
            dkl dkl2 = new dkl();
            this.aaa(dkl2, node);
            return dkl2;
        }
        if (string.equals("SFSummonPlayerSkill")) {
            dks dks2 = new dks();
            this.aaa(dks2, node);
            return dks2;
        }
        if (string.equals("SFFireGunSkill")) {
            dlb dlb2 = new dlb();
            this.aaa(dlb2, node, false);
            return dlb2;
        }
        if (string.equals("SFFireDepthChargeSkill")) {
            dla dla2 = new dla();
            this.aaa(dla2, node, false);
            return dla2;
        }
        throw new ach("SkillClassName '" + string + "' is invalid.");
    }

    private SFGUID azx(SFGUID sFGUID) {
        return ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).kbu();
    }

    private void aaa(dhf dhf2, Node node) {
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyr.alm(node2);
        dhf2.bwh(n);
        node2 = lrq.aad("SFAdvancementRate", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci("Node 'SFAdvancementRate' has invalid value.");
        }
        dhf2.akv(f);
        SFGamelogicInfo.sds().put(dhf2.aod(), Float.valueOf(f));
        boolean bl = true;
        node2 = lrq.aaa("SFIsActiveSkill", node);
        if (node2 != null) {
            bl = lrq.abf(node2);
        }
        dhf2.ara(bl);
        node2 = lrq.aad("SFImportance", node);
        float f2 = lrq.aba(node2);
        if (f2 < 0.0f) {
            throw new aci("Node 'SFImportance' has invalid value.");
        }
        dhf2.akw(f2);
        List list = lrq.aac("SFXPHeir", node);
        if (list.size() > 0) {
            dol[] dolArray = new dol[list.size()];
            dol dol2 = null;
            for (int i = 0; i < list.size(); ++i) {
                try {
                    dol2 = this.alq((Node)list.get(i));
                }
                catch (acf acf2) {
                    throw new acf("Parsing of XPHeir " + i + " failed.", acf2);
                }
                dolArray[i] = dol2;
            }
            dhf2.aaa(dolArray);
        }
    }

    private void aaa(SFActiveSkill sFActiveSkill, Node node, boolean bl) {
        int n;
        Object object;
        List list;
        this.aaa(sFActiveSkill, node);
        Node node2 = lrq.aad("SFBlockingName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFBlockingName' has invalid value.");
        }
        SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes = SFSkillConstants$BlockingTypes.getBlockingType(string);
        if (sFSkillConstants$BlockingTypes == null) {
            throw new aci("BlockingName '" + string + "' is invalid.");
        }
        if (bl) {
            if (sFSkillConstants$BlockingTypes != SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
                throw new aci("BlockingName '" + string + "' is invalid. A subskill must have blockingname '" + String.valueOf((Object)SFSkillConstants$BlockingTypes.BLOCK_NOTHING) + "'");
            }
        } else if (sFSkillConstants$BlockingTypes == SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            throw new aci("BlockingName '" + string + "' is invalid. A skill can't have blockingname '" + String.valueOf((Object)SFSkillConstants$BlockingTypes.BLOCK_NOTHING) + "'");
        }
        sFActiveSkill.aaa(sFSkillConstants$BlockingTypes);
        node2 = lrq.aad("SFReportName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFReportName' has invalid value.");
        }
        SFSkillConstants$ReportTypes sFSkillConstants$ReportTypes = SFSkillConstants$ReportTypes.getReportType(string2);
        if (sFSkillConstants$ReportTypes == null) {
            throw new aci("ReportName '" + string2 + "' is invalid.");
        }
        sFActiveSkill.aaa(sFSkillConstants$ReportTypes);
        node2 = lrq.aad("SFFunctionName", node);
        int n2 = lyr.aln(node2);
        sFActiveSkill.bwa(n2);
        node2 = lrq.aad("SFSpecialEffectDuration", node);
        float f = lrq.aba(node2);
        if ((double)f < 0.0) {
            throw new aci("Node 'SFSpecialEffectDuration' has invalid value.");
        }
        sFActiveSkill.ako(f);
        axn[] axnArray = this.alo(node);
        if (axnArray != null) {
            sFActiveSkill.aab(axnArray);
        }
        if (!(list = lrq.aac("SFAnimationInfo", node)).isEmpty()) {
            object = new dmd[list.size()];
            for (n = 0; n < ((dmd[])object).length; ++n) {
                try {
                    object[n] = this.alp((Node)list.get(n));
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("'SFAnimationInfo' node " + n + " could not be parsed.", acf2);
                }
            }
            sFActiveSkill.aaa((dmd[])object);
        }
        if ((node2 = lrq.aaa("SFSkillController", node)) != null) {
            object = this.alw(node2);
            sFActiveSkill.aaa((SFSkillController)object);
        }
        if ((list = lrq.aac("SFSkillTimer", node)).size() > 0) {
            object = new SFSkillTimer[list.size()];
            for (n = 0; n < list.size(); ++n) {
                try {
                    object[n] = this.alx((Node)list.get(n));
                    continue;
                }
                catch (acf acf3) {
                    throw new acf("Parsing of SkillTimer " + n + " failed.", acf3);
                }
            }
            sFActiveSkill.aaa((SFSkillTimer[])object);
        }
        if ((list = lrq.aac("SFSpecialEffectInfo", node)).size() > 0) {
            object = new dnp[list.size()];
            dnp dnp2 = null;
            for (int i = 0; i < list.size(); ++i) {
                try {
                    dnp2 = this.alv((Node)list.get(i));
                }
                catch (acf acf4) {
                    throw new acf("Parsing of SpecialEffectInfo " + i + " failed.", acf4);
                }
                object[i] = dnp2;
            }
            sFActiveSkill.aaa((dnp[])object);
        }
    }

    private void aaa(dhe dhe2, Node node) {
        this.aaa((dhf)dhe2, node);
    }

    private void aaa(djq djq2, Node node, boolean bl) {
        this.aaa((SFActiveSkill)djq2, node, bl);
    }

    private void aaa(SFMovementDurationSkill sFMovementDurationSkill, Node node) {
        this.aaa((SFDurationSkillServer)sFMovementDurationSkill, node);
        List list = lrq.aac("SFMovementDirection", node);
        if (list.size() < 0) {
            throw new acf("No 'SFMovementDirection' nodes were found.");
        }
        SFVector3[] sFVector3Array = new SFVector3[6];
        Node node2 = null;
        for (int i = 0; i < list.size(); ++i) {
            node2 = (Node)list.get(i);
            Node node3 = lrq.aad("SFDirectionName", node2);
            String string = lrq.aay(node3);
            if (string == null || string.trim().equals("")) {
                throw new aci("Node 'SFDirectionName' has invalid value.");
            }
            int n = SFSkillConstants.aqs(string);
            if (n < 0) {
                throw new aci("DirectionName '" + string + "' is invalid.");
            }
            node3 = lrq.aad("SFDirectionVector", node2);
            SFVector3 sFVector3 = lrq.abh(node3);
            if (sFVector3 == null) {
                throw new aci("Node 'SFDirectionVector' has invalid value.");
            }
            sFVector3Array[n] = sFVector3;
        }
        sFMovementDurationSkill.aae(sFVector3Array);
        Node node4 = lrq.aad("SFEnableBoost", node);
        boolean bl = lrq.abf(node4);
        sFMovementDurationSkill.arb(bl);
        node4 = lrq.aad("SFBoostSkillName", node);
        int n = lyr.alm(node4);
        if (bl && n <= 0) {
            throw new aci("Node 'SFBoostSkillName' has invalid value.");
        }
        sFMovementDurationSkill.bzd(n);
        node4 = lrq.aad("SFMinimumStaminaValue", node);
        float f = lrq.aba(node4);
        if (f < 0.0f) {
            throw new aci("Node 'SFMinimumStaminaValue' has invalid value.");
        }
        sFMovementDurationSkill.als(f);
        node4 = lrq.aad("SFRechargingStaminaValue", node);
        float f2 = lrq.aba(node4);
        if (f2 < 0.0f) {
            throw new aci("Node 'SFRechargingStaminaValue' has invalid value.");
        }
        sFMovementDurationSkill.alt(f2);
    }

    private void aaa(dkw dkw2, Node node) {
        this.aaa((SFDurationSkillServer)dkw2, node);
    }

    private void aaa(dlm dlm2, Node node) {
        this.aaa(dlm2, node, false);
        Node node2 = lrq.aad("SFDirectionVector", node);
        SFVector3 sFVector3 = lrq.abh(node2);
        if (sFVector3 == null) {
            throw new aci("Node 'SFDirectionVector' has invalid value.");
        }
        dlm2.afi(sFVector3);
    }

    private void aaa(SFDurationSkillServer sFDurationSkillServer, Node node) {
        this.aaa(sFDurationSkillServer, node, false);
        Node node2 = lrq.aad("SFDelaySkillConsuming", node);
        boolean bl = lrq.abf(node2);
        sFDurationSkillServer.arf(bl);
        List list = lrq.aac("SFPerformingObject", node);
        if (!list.isEmpty()) {
            dmo[] dmoArray = new dmo[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                try {
                    dmoArray[i] = this.aly((Node)list.get(i));
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of PerformingObject " + i + " failed.", acf2);
                }
            }
            sFDurationSkillServer.aab(dmoArray);
        }
    }

    private void aaa(dlc dlc2, Node node) {
        this.aaa(dlc2, node, true);
        Node node2 = lrq.aad("SFEffectName", node);
        int n = this.aca(node2);
        node2 = lrq.aad("SFFlameSpecialEffectName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFFlameSpecialEffectName' has invalid value.");
        }
        int n2 = SFSpecialEffectConstants.ago(string);
        if (n2 <= 0) {
            throw new aci("FlameSpecialEffectName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFLineLength", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("Node 'SFLineLength' has invalid value.");
        }
        node2 = lrq.aad("SFMagnitude", node);
        float f2 = lrq.aba(node2);
        if (f2 <= 0.0f) {
            throw new aci("Node 'SFMagnitude' has invalid value.");
        }
        node2 = lrq.aad("SFRadius", node);
        float f3 = lrq.aba(node2);
        if (f3 <= 0.0f) {
            throw new aci("Node 'SFRadius' has invalid value.");
        }
        dlc2.ans(n);
        dlc2.cay(n2);
        dlc2.aik(f);
        dlc2.acc(f2);
        dlc2.setRadius(f3);
    }

    private void aaa(dld dld2, Node node, boolean bl) {
        this.aaa((djq)dld2, node, bl);
        Node node2 = lrq.aad("SFMagnitudePortion", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("MagnitudePortion is invalid.");
        }
        if (f > 1.0f) {
            throw new aci("MagnitudePortion is invalid.");
        }
        dld2.amv(f);
        node2 = lrq.aad("SFTargetGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci(" Node 'SFTargetGroupName' has invalid value.");
        }
        int n = dho.are(string);
        if (n < 0) {
            throw new aci(" TargetGroupName '" + string + "' is invalid.");
        }
        dld2.aoe(n);
        node2 = lrq.aad("SFForceName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFForceName' has invalid value.");
        }
        int n2 = SFSkillConstants.aqw(string2);
        if (n2 <= 0) {
            throw new aci("ForceName '" + string2 + "' is invalid.");
        }
        dld2.caz(n2);
        node2 = lrq.aad("SFForceSkillFunctionName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFForceSkillFunctionName' has invalid value.");
        }
        int n3 = SFSkillFunctionConstants.aqz(string3);
        if (n3 <= 0) {
            throw new aci("ForceSkillFunctionName '" + string3 + "' is invalid.");
        }
        dld2.cba(n3);
        node2 = lrq.aad("SFRadiusName", node);
        String string4 = lrq.aay(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new aci("Node 'SFRadiusName' has invalid value.");
        }
        SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes = SFSkillPowerConstants$RadiusTypes.getRadiusType(string4);
        if (sFSkillPowerConstants$RadiusTypes == null) {
            throw new aci("RadiusName '" + string4 + "' is invalid.");
        }
        dld2.aaa(sFSkillPowerConstants$RadiusTypes);
        node2 = lrq.aad("SFReachableFromCenter", node);
        boolean bl2 = lrq.abf(node2);
        dld2.ajq(bl2);
    }

    private void aaa(dle dle2, Node node, boolean bl) {
        this.aaa((djq)dle2, node, bl);
        Node node2 = lrq.aad("SFTargetGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci(" Node 'SFTargetGroupName' has invalid value.");
        }
        int n = dho.are(string);
        if (n < 0) {
            throw new aci(" TargetGroupName '" + string + "' is invalid.");
        }
        dle2.aoe(n);
        node2 = lrq.aad("SFEffectName", node);
        int n2 = this.aca(node2);
        dle2.ans(n2);
        node2 = lrq.aad("SFModifierConfigType", node);
        int n3 = this.biks.aia(node2);
        dle2.aov(n3);
        node2 = lrq.aad("SFModifierLayerName", node);
        int n4 = this.biks.ahz(node2);
        dle2.cbb(n4);
        node2 = lrq.aad("SFForceName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFForceName' has invalid value.");
        }
        int n5 = SFSkillConstants.aqw(string2);
        if (n5 <= 0) {
            throw new aci("ForceName '" + string2 + "' is invalid.");
        }
        dle2.caz(n5);
        node2 = lrq.aad("SFDurationSkillFunctionName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFDurationSkillFunctionName' has invalid value.");
        }
        int n6 = SFSkillFunctionConstants.aqz(string3);
        if (n6 <= 0) {
            throw new aci("DurationSkillFunctionName '" + string3 + "' is invalid.");
        }
        dle2.caq(n6);
        node2 = lrq.aad("SFEffectDurationSkillFunctionName", node);
        String string4 = lrq.aay(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new aci("Node 'SFEffectDurationSkillFunctionName' has invalid value.");
        }
        int n7 = SFSkillFunctionConstants.aqz(string4);
        if (n7 <= 0) {
            throw new aci("EffectDurationSkillFunctionName '" + string4 + "' is invalid.");
        }
        dle2.cbc(n7);
        node2 = lrq.aad("SFForceSkillFunctionName", node);
        String string5 = lrq.aay(node2);
        if (string5 == null || string5.trim().equals("")) {
            throw new aci("Node 'SFForceSkillFunctionName' has invalid value.");
        }
        int n8 = SFSkillFunctionConstants.aqz(string5);
        if (n8 <= 0) {
            throw new aci("ForceSkillFunctionName '" + string5 + "' is invalid.");
        }
        dle2.cba(n8);
        node2 = lrq.aad("SFMagnitudePortion", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("MagnitudePortion is invalid.");
        }
        if (f > 1.0f) {
            throw new aci("MagnitudePortion is invalid.");
        }
        dle2.amv(f);
        node2 = lrq.aad("SFEnableStopModification", node);
        boolean bl2 = lrq.abf(node2);
        dle2.ark(bl2);
    }

    private void aaa(dky dky2, Node node, boolean bl) {
        this.aaa((dle)dky2, node, bl);
        Node node2 = lrq.aad("SFRadiusName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFRadiusName' has invalid value.");
        }
        SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes = SFSkillPowerConstants$RadiusTypes.getRadiusType(string);
        if (sFSkillPowerConstants$RadiusTypes == null) {
            throw new aci("RadiusName '" + string + "' is invalid.");
        }
        dky2.aaa(sFSkillPowerConstants$RadiusTypes);
        node2 = lrq.aad("SFAttachToObject", node);
        boolean bl2 = lrq.abf(node2);
        dky2.arj(bl2);
        node2 = lrq.aad("SFReachableFromCenter", node);
        boolean bl3 = lrq.abf(node2);
        dky2.ajq(bl3);
        node2 = lrq.aad("SFEffectFunctionName", node);
        int n = lyr.aln(node2);
        dky2.cax(n);
    }

    private void aaa(dlg dlg2, Node node, boolean bl) {
        this.aaa((djq)dlg2, node, bl);
        Node node2 = lrq.aad("SFEnableStopFunction", node);
        boolean bl2 = lrq.abf(node2);
        node2 = lrq.aad("SFRequestFunctionCompletionResult", node);
        boolean bl3 = lrq.abf(node2);
        dlg2.arn(bl2);
        dlg2.aro(bl3);
    }

    private void aaa(djy djy2, Node node) {
        Object object;
        Object object2;
        assert (this.eau != null) : "SkillFactory is null!";
        this.aaa((SFDurationSkillServer)djy2, node);
        Node node2 = lrq.aad("SFGainXPAfterTargetCheck", node);
        boolean bl = lrq.abf(node2);
        djy2.arg(bl);
        List list = lrq.aac("SFTargetInfo", node);
        if (!list.isEmpty()) {
            if (list.size() == 1) {
                object2 = this.alk((Node)list.get(0));
                djy2.aaa((dnx)object2);
                if (((dnx)object2).jbl() && djy2.aad(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING)) {
                    throw new acf("Skill '" + djy2.ioq() + "' accepts multiple targets but contains a performing skilltimer.");
                }
            } else if (list.size() == 2) {
                object2 = new dnz();
                for (int i = 0; i < list.size(); ++i) {
                    object = this.alk((Node)list.get(i));
                    if (object instanceof doc) {
                        if (((dnz)object2).xtq != null) {
                            throw new acf("Too many SFTargetInfoMount found.");
                        }
                        ((dnz)object2).xtq = (doc)object;
                        continue;
                    }
                    if (((dnz)object2).xtr != null) {
                        throw new acf("Too many regular SFTargetInfos found.");
                    }
                    ((dnz)object2).xtr = object;
                }
                if (((dnz)object2).xtq.hfj != ((dnz)object2).xtr.hfj) {
                    throw new acf("TargetGroupType is different in TargetInfoMounted and TargetInfoUnmounted.");
                }
                ((dnz)object2).hfj = ((dnz)object2).xtq.hfj;
                djy2.aaa((dnx)object2);
                if (((dnx)object2).jbl() && djy2.aad(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING)) {
                    throw new acf("Skill '" + djy2.ioq() + "' accepts multiple targets but has performing timer.");
                }
            } else {
                throw new acf("Too many 'SFTargetInfo' nodes found.");
            }
        }
        if ((object2 = lrq.aac("SFSubSkillName", node)).isEmpty()) {
            throw new acf("ContainerSkill '" + djy2.ioq() + "' contains no 'SFSubSkillName' nodes.");
        }
        djq[] djqArray = new djq[object2.size()];
        object = null;
        djq djq2 = null;
        for (int i = 0; i < object2.size(); ++i) {
            object = lrq.aay((Node)object2.get(i));
            if (object == null || ((String)object).trim().equals("")) {
                throw new aci("Node 'SFSubSkillName' has invalid value.");
            }
            djq2 = (djq)this.eau.aaj((String)object, true);
            if (djq2 == null) {
                throw new aci("SubSkill with skillname '" + (String)object + "' is null.");
            }
            if (djq2.imb() != null) {
                throw new acf("SubSkill with skillname '" + (String)object + "' should not contain any skilltimers.");
            }
            if (djq2.getGUID() == null && djy2.getGUID() != null) {
                this.aac(djq2, djy2.getGUID());
            }
            djqArray[i] = djq2;
            djqArray[i].aqz(true);
        }
        djy2.aaa(djqArray);
    }

    private void aac(dhf dhf2, SFGUID sFGUID) {
        dhf2.setGUID(this.azx(sFGUID));
        if (dhf2 instanceof djy) {
            djq[] djqArray = ((djy)dhf2).ivj();
            for (int i = 0; i < djqArray.length; ++i) {
                this.aac(djqArray[i], sFGUID);
            }
        }
    }

    private void aaa(djt djt2, Node node) {
        this.aaa((djy)djt2, node);
        Node node2 = lrq.aad("SFDelayTimerLength", node);
        float f = lrq.aba(node2);
        djt2.amc(f);
    }

    private void aaa(djv djv2, Node node) {
        this.aaa((djy)djv2, node);
        Node node2 = lrq.aad("SFBaseAttributeName", node);
        int n = this.bhrq.ahl(node2);
        djv2.cam(n);
        node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        djv2.ali(f);
        node2 = lrq.aad("SFCriticalModifier", node);
        float f2 = lrq.aba(node2);
        djv2.amg(f2);
        node2 = lrq.aad("SFForceModifier", node);
        float f3 = lrq.aba(node2);
        djv2.amh(f3);
        node2 = lrq.aad("SFMagnitudeModifier", node);
        float f4 = lrq.aba(node2);
        djv2.amf(f4);
        node2 = lrq.aad("SFMagnitudeMultiplier", node);
        float f5 = lrq.aba(node2);
        djv2.ami(f5);
        node2 = lrq.aad("SFMagnitudeSkillModifier", node);
        float f6 = lrq.aba(node2);
        djv2.amj(f6);
        node2 = lrq.aad("SFSkillCheckBase", node);
        float f7 = lrq.aba(node2);
        djv2.alq(f7);
        node2 = lrq.aad("SFSkillTimerGeneral", node);
        float f8 = lrq.aba(node2);
        djv2.alk(f8);
        node2 = lrq.aad("SFStaminaMultiplier", node);
        float f9 = lrq.aba(node2);
        djv2.all(f9);
        node2 = lrq.aad("SFThreatModifier", node);
        float f10 = lrq.aba(node2);
        djv2.amk(f10);
    }

    private void aaa(dju dju2, Node node) {
        this.aaa((djy)dju2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        node2 = lrq.aad("SFDurationBase", node);
        float f2 = lrq.aba(node2);
        node2 = lrq.aad("SFDurationSkillModifier", node);
        float f3 = lrq.aba(node2);
        node2 = lrq.aad("SFMagnitudeBase", node);
        float f4 = lrq.aba(node2);
        node2 = lrq.aad("SFMagnitudeModifier", node);
        float f5 = lrq.aba(node2);
        node2 = lrq.aad("SFManaCostMultiplier", node);
        float f6 = lrq.aba(node2);
        dju2.ali(f);
        dju2.amd(f2);
        dju2.aln(f3);
        dju2.ame(f4);
        dju2.amf(f5);
        dju2.alj(f6);
    }

    private void aaa(djw djw2, Node node) {
        this.aaa((djv)djw2, node);
        Node node2 = lrq.aad("SFRangeMultiplier", node);
        float f = lrq.aba(node2);
        djw2.aml(f);
        if (djw2.ivk() == null || !(djw2.ivk() instanceof dob)) {
            throw new acf("All ContainerMissileSpells must have a SFTargetInfoMissile node.");
        }
    }

    private void aaa(djz djz2, Node node) {
        this.aaa((djy)djz2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        djz2.ali(f);
        node2 = lrq.aad("SFDelayTimerBase", node);
        float f2 = lrq.aba(node2);
        djz2.alm(f2);
        node2 = lrq.aad("SFDurationBase", node);
        float f3 = lrq.aba(node2);
        djz2.amd(f3);
        node2 = lrq.aad("SFDurationSkillModifier", node);
        float f4 = lrq.aba(node2);
        djz2.aln(f4);
        node2 = lrq.aad("SFFailureModifier", node);
        float f5 = lrq.aba(node2);
        djz2.amm(f5);
        node2 = lrq.aad("SFMagnitudeBase", node);
        float f6 = lrq.aba(node2);
        djz2.ame(f6);
        node2 = lrq.aad("SFMagnitudeModifier", node);
        float f7 = lrq.aba(node2);
        djz2.amf(f7);
        node2 = lrq.aad("SFManaCostMultiplier", node);
        float f8 = lrq.aba(node2);
        djz2.alj(f8);
        node2 = lrq.aad("SFProficiencyBase", node);
        float f9 = lrq.aba(node2);
        djz2.amn(f9);
        node2 = lrq.aad("SFDurationSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFDurationSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string);
        if (n <= 0) {
            throw new aci("DurationSkillFunctionName '" + string + "' is invalid.");
        }
        djz2.caq(n);
    }

    private void aaa(djx djx2, Node node) {
        this.aaa((djz)djx2, node);
        Node node2 = lrq.aad("SFMissileInfoName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFMissileInfoName' has invalid value.");
        }
        cku cku2 = (cku)this.bipx.get(string);
        if (cku2 == null) {
            throw new aci("MissileInfoName '" + string + "' is invalid.");
        }
        djx2.amn(cku2.getType());
        if (djx2.ivk() == null || !(djx2.ivk() instanceof dob)) {
            throw new acf("All ContainerMissileSpells must have a SFTargetInfoMissile node.");
        }
    }

    private void aaa(dka dka2, Node node) {
        this.aaa((djy)dka2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        dka2.ali(f);
    }

    private void aaa(dlf dlf2, Node node) {
        this.aaa((SFDurationSkillServer)dlf2, node);
    }

    private void aaa(dkz dkz2, Node node) {
        this.aaa(dkz2, node, false);
    }

    private void aaa(dkc dkc2, Node node) {
        this.aaa((SFDurationSkillServer)dkc2, node);
        Node node2 = lrq.aad("SFDurationSkillModifier", node);
        float f = lrq.aba(node2);
        dkc2.amo(f);
        node2 = lrq.aad("SFDurationTimerBase", node);
        float f2 = lrq.aba(node2);
        dkc2.amp(f2);
        node2 = lrq.aad("SFSkillCheckAttributeModifier", node);
        float f3 = lrq.aba(node2);
        dkc2.amq(f3);
        node2 = lrq.aad("SFSkillCheckBase", node);
        float f4 = lrq.aba(node2);
        dkc2.amr(f4);
        node2 = lrq.aad("SFSkillCheckModifier", node);
        float f5 = lrq.aba(node2);
        dkc2.ams(f5);
    }

    private void aaa(dkb dkb2, Node node) {
        this.aaa((dkc)dkb2, node);
        Node node2 = lrq.aad("SFEnchantmentName1", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFEnchantmentName1' has invalid value.");
        }
        azm azm2 = SFGamelogicInfo.brc(string);
        if (azm2 == null) {
            throw new aci("EnchantmentName1 '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFEnchantmentName2", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFEnchantmentName2' has invalid value.");
        }
        azm azm3 = SFGamelogicInfo.brc(string2);
        if (azm3 == null) {
            throw new aci("EnchantmentName2 '" + string2 + "' is invalid.");
        }
        dkb2.car(azm2.Type);
        dkb2.cas(azm3.Type);
    }

    private void aaa(dke dke2, Node node) {
        this.aaa((SFDurationSkillServer)dke2, node);
    }

    private void aaa(dkh dkh2, Node node) {
        this.aaa((SFDurationSkillServer)dkh2, node);
    }

    private void aaa(dlk dlk2, Node node) {
        this.aaa(dlk2, node, true);
    }

    private void aaa(dkk dkk2, Node node) {
        this.aaa((SFDurationSkillServer)dkk2, node);
        Node node2 = lrq.aad("SFSkillCheckAttributeModifier", node);
        float f = lrq.aba(node2);
        node2 = lrq.aad("SFSkillCheckBase", node);
        float f2 = lrq.aba(node2);
        node2 = lrq.aad("SFSkillCheckModifier", node);
        float f3 = lrq.aba(node2);
        dkk2.alp(f);
        dkk2.alq(f2);
        dkk2.alr(f3);
    }

    private void aaa(dkm dkm2, Node node) {
        this.aaa((SFDurationSkillServer)dkm2, node);
    }

    private void aaa(dkj dkj2, Node node) {
        this.aaa((SFDurationSkillServer)dkj2, node);
    }

    private void aaa(dkf dkf2, Node node) {
        this.aaa((SFDurationSkillServer)dkf2, node);
        Node node2 = lrq.aad("SFSkillCheckAttributeModifier", node);
        float f = lrq.aba(node2);
        node2 = lrq.aad("SFSkillCheckBase", node);
        float f2 = lrq.aba(node2);
        node2 = lrq.aad("SFSkillCheckModifier", node);
        float f3 = lrq.aba(node2);
        dkf2.alp(f);
        dkf2.alq(f2);
        dkf2.alr(f3);
    }

    private void aaa(dkv dkv2, Node node) {
        this.aaa((SFDurationSkillServer)dkv2, node);
    }

    private void aaa(dki dki2, Node node) {
        this.aaa((SFDurationSkillServer)dki2, node);
    }

    private void aaa(dkt dkt2, Node node) {
        this.aaa((SFDurationSkillServer)dkt2, node);
    }

    private void aaa(dku dku2, Node node) {
        this.aaa((SFDurationSkillServer)dku2, node);
    }

    private dnx alk(Node node) {
        assert (node != null);
        Node node2 = lrq.aad("SFTargetInfoName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFTargetInfoName' has invalid value.");
        }
        SFSkillConstants$TargetInfoTypes sFSkillConstants$TargetInfoTypes = SFSkillConstants$TargetInfoTypes.getTargetInfoType(string);
        if (sFSkillConstants$TargetInfoTypes == null) {
            throw new aci("TargetInfoName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$TargetInfoTypes) {
            case TARGETINFO_DISC: {
                dny dny2 = new dny();
                this.aaa(dny2, node);
                return dny2;
            }
            case TARGETINFO_LINE: {
                doa doa2 = new doa();
                this.aaa(doa2, node);
                return doa2;
            }
            case TARGETINFO_MISSILE: {
                dob dob2 = new dob();
                this.aaa(dob2, node);
                return dob2;
            }
            case TARGETINFO_MOUNT: {
                doc doc2 = new doc();
                this.aaa(doc2, node);
                return doc2;
            }
            case TARGETINFO_SPHERE: {
                dod dod2 = new dod();
                this.aaa(dod2, node);
                return dod2;
            }
            case TARGETINFO_TARGETING_CONSTRAINT: {
                doe doe2 = new doe();
                return doe2;
            }
            case TARGETINFO_WHIRLWIND: {
                dof dof2 = new dof();
                this.aaa(dof2, node);
                return dof2;
            }
        }
        throw new aci("TargetInfoName '" + string + "' is invalid.");
    }

    private void aaa(dnx dnx2, Node node) {
        Node node2 = lrq.aad("SFTargetGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci(" Node 'SFTargetGroupName' has invalid value.");
        }
        int n = dho.are(string);
        if (n < 0) {
            throw new aci(" TargetGroupName '" + string + "' is invalid.");
        }
        dnx2.hfj = n;
    }

    private void aaa(dny dny2, Node node) {
        this.aaa((dnx)dny2, node);
        Node node2 = lrq.aad("SFRadius", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci(" Node 'SFRadius' has invalid value.");
        }
        node2 = lrq.aad("SFEnableAlternativeHarvesting", node);
        boolean bl = lrq.abf(node2);
        dny2.xll = f;
        dny2.xtp = bl;
    }

    private void aaa(doa doa2, Node node) {
        this.aaa((dnx)doa2, node);
        Node node2 = lrq.aad("SFFindMultipleTargets", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFLength", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci(" Node 'SFLength' has invalid value.");
        }
        doa2.xts = bl;
        doa2.Length = f;
    }

    private void aaa(dob dob2, Node node) {
        SFVector3 sFVector3;
        this.aaa((dnx)dob2, node);
        Node node2 = lrq.aad("SFStartDirection", node);
        dob2.StartDirection = sFVector3 = lrq.abh(node2);
    }

    private void aaa(doc doc2, Node node) {
        this.aaa((dnx)doc2, node);
    }

    private void aaa(dod dod2, Node node) {
        this.aaa((dnx)dod2, node);
        Node node2 = lrq.aad("SFRadius", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci(" Node 'SFRadius' has invalid value.");
        }
        node2 = lrq.aad("SFReachableFromCenter", node);
        boolean bl = lrq.abf(node2);
        dod2.Radius = f;
        dod2.nkn = bl;
    }

    private void aaa(dof dof2, Node node) {
        this.aaa((dnx)dof2, node);
        Node node2 = lrq.aad("SFRadius", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci(" Node 'SFRadius' has invalid value.");
        }
        node2 = lrq.aad("SFReachableFromCenter", node);
        boolean bl = lrq.abf(node2);
        dof2.Radius = f;
        dof2.nkn = bl;
    }
}

