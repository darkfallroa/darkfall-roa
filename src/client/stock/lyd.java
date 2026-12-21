// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ClientParamTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient;
import spenefett.gamelogic.framework.object.skill.client.duration.movement.SFMovementDurationSkill;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lyd
extends lyt {
    private List bimj = ner.dwb(5);

    public lyd() {
        super(false);
    }

    @Override
    protected dhf aad(Node node, String string, boolean bl) {
        assert (!bl);
        try {
            if (string.equals("SFMovementDurationSkill")) {
                SFMovementDurationSkill sFMovementDurationSkill = new SFMovementDurationSkill();
                this.aaa(sFMovementDurationSkill, node);
                return sFMovementDurationSkill;
            }
            if (string.equals("SFFlyingSkillClient")) {
                dic dic2 = new dic();
                this.aaa(dic2, node);
                return dic2;
            }
            if (string.equals("SFJumpSkill")) {
                dif dif2 = new dif();
                this.aaa(dif2, node);
                return dif2;
            }
            if (string.equals("SFPassiveSkill")) {
                dhe dhe2 = new dhe();
                this.aaa(dhe2, node);
                return dhe2;
            }
            if (string.equals("SFClientSkill")) {
                dhs dhs2 = new dhs();
                this.aaa(dhs2, node);
                return dhs2;
            }
            if (string.equals("SFDurationSkillClient")) {
                SFDurationSkillClient sFDurationSkillClient = new SFDurationSkillClient();
                this.aaa(sFDurationSkillClient, node);
                return sFDurationSkillClient;
            }
            if (string.equals("SFClientMeleeSkill")) {
                dhv dhv2 = new dhv();
                this.aaa(dhv2, node);
                return dhv2;
            }
            if (string.equals("SFClientMeleePowerSkill")) {
                dhu dhu2 = new dhu();
                this.aaa(dhu2, node);
                return dhu2;
            }
            if (string.equals("SFClientMissileSkill")) {
                dhw dhw2 = new dhw();
                this.aaa(dhw2, node);
                return dhw2;
            }
            if (string.equals("SFClientSpell")) {
                dhy dhy2 = new dhy();
                this.aaa(dhy2, node);
                return dhy2;
            }
            if (string.equals("SFClientMissileSpell")) {
                dhx dhx2 = new dhx();
                this.aaa(dhx2, node);
                return dhx2;
            }
            if (string.equals("SFClientThrowingSkill")) {
                dhz dhz2 = new dhz();
                this.aaa(dhz2, node);
                return dhz2;
            }
            if (string.equals("SFClientDurationSpell")) {
                dia dia2 = new dia();
                this.aaa(dia2, node);
                return dia2;
            }
            if (string.equals("SFCraftingSkillClient")) {
                dib dib2 = new dib();
                this.aaa(dib2, node);
                return dib2;
            }
            nhv.aav(5, "SFClientSkillParser", "loadSkill() Undefined SkillClassName found: '" + string + "'");
            return null;
        }
        catch (Exception exception) {
            throw new acf("Parsing of skill '" + string + "' failed.", exception);
        }
    }

    private void aaa(dhf dhf2, Node node) {
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyd.alm(node2);
        dhf2.bwh(n);
    }

    private void aaa(SFActiveSkill sFActiveSkill, Node node) {
        int n;
        Object object;
        List list;
        this.aaa((dhf)sFActiveSkill, node);
        Node node2 = lrq.aad("SFBlockingName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFBlockingName' has invalid value.");
        }
        SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes = SFSkillConstants$BlockingTypes.getBlockingType(string);
        if (sFSkillConstants$BlockingTypes == null) {
            throw new aci("BlockingName '" + string + "' is invalid.");
        }
        if (sFSkillConstants$BlockingTypes == SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            throw new aci("BlockingName '" + string + "' is invalid.");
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
            for (n = 0; n < list.size(); ++n) {
                try {
                    object[n] = this.alv((Node)list.get(n));
                    continue;
                }
                catch (acf acf4) {
                    throw new acf("Parsing of SpecialEffectInfo " + n + " failed.", acf4);
                }
            }
            sFActiveSkill.aaa((dnp[])object);
        }
    }

    private void aaa(dhe dhe2, Node node) {
        this.aaa((dhf)dhe2, node);
    }

    private void aaa(dhs dhs2, Node node) {
        this.aaa((SFActiveSkill)dhs2, node);
        Node node2 = lrq.aad("SFClientParamName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFClientParamName' has invalid value.");
        }
        SFSkillConstants$ClientParamTypes sFSkillConstants$ClientParamTypes = SFSkillConstants$ClientParamTypes.getClientParamType(string);
        if (sFSkillConstants$ClientParamTypes == null) {
            throw new aci("ClientParamName '" + string + "' has invalid value.");
        }
        if (sFSkillConstants$ClientParamTypes == SFSkillConstants$ClientParamTypes.TARGETING_CONSTRAINT_DATA && dhs2.iqy() == null) {
            throw new aci("No targetingconstraint found but clientparamtype is " + String.valueOf((Object)sFSkillConstants$ClientParamTypes));
        }
        dhs2.aaa(sFSkillConstants$ClientParamTypes);
        List list = lrq.aac("SFSynchronizedObject", node);
        if (list.size() > 0) {
            dnt dnt2 = this.afc(list);
            dhs2.aaa(dnt2);
        }
    }

    private void aaa(dif dif2, Node node) {
        this.aaa((dhs)dif2, node);
        Node node2 = lrq.aad("SFDirectionVector", node);
        SFVector3 sFVector3 = lrq.abh(node2);
        if (sFVector3 == null) {
            throw new aci("Node 'SFDirectionVector' has invalid value.");
        }
        dif2.afi(sFVector3);
    }

    private void aaa(SFDurationSkillClient sFDurationSkillClient, Node node) {
        this.aaa((dhs)sFDurationSkillClient, node);
        List list = lrq.aac("SFPerformingObject", node);
        if (!list.isEmpty()) {
            this.bimj.clear();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    dmo dmo2 = this.aly((Node)list.get(i));
                    this.bimj.add(dmo2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of PerformingObject " + i + " failed.", acf2);
                }
            }
            dmo[] dmoArray = new dmo[this.bimj.size()];
            this.bimj.toArray(dmoArray);
            sFDurationSkillClient.aaa(dmoArray);
        }
    }

    private void aaa(SFMovementDurationSkill sFMovementDurationSkill, Node node) {
        this.aaa((SFDurationSkillClient)sFMovementDurationSkill, node);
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
        int n = lyd.alm(node4);
        if (n < 0) {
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

    private void aaa(dic dic2, Node node) {
        this.aaa((SFDurationSkillClient)dic2, node);
    }

    private void aaa(dhv dhv2, Node node) {
        this.aaa((dhs)dhv2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        dhv2.ali(f);
        node2 = lrq.aad("SFSkillTimerGeneral", node);
        float f2 = lrq.aba(node2);
        dhv2.alk(f2);
        node2 = lrq.aad("SFStaminaMultiplier", node);
        float f3 = lrq.aba(node2);
        dhv2.all(f3);
    }

    private void aaa(dhu dhu2, Node node) {
        this.aaa((dhs)dhu2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        node2 = lrq.aad("SFManaCostMultiplier", node);
        float f2 = lrq.aba(node2);
        dhu2.ali(f);
        dhu2.alj(f2);
    }

    private void aaa(dhw dhw2, Node node) {
        this.aaa((dhv)dhw2, node);
    }

    private void aaa(dhy dhy2, Node node) {
        this.aaa((dhs)dhy2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        dhy2.ali(f);
        node2 = lrq.aad("SFDelayTimerBase", node);
        float f2 = lrq.aba(node2);
        dhy2.alm(f2);
        node2 = lrq.aad("SFManaCostMultiplier", node);
        float f3 = lrq.aba(node2);
        dhy2.alj(f3);
    }

    private void aaa(dhx dhx2, Node node) {
        this.aaa((dhy)dhx2, node);
    }

    private void aaa(dhz dhz2, Node node) {
        this.aaa((dhs)dhz2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        dhz2.ali(f);
    }

    private void aaa(dia dia2, Node node) {
        this.aaa((SFDurationSkillClient)dia2, node);
        Node node2 = lrq.aad("SFBlockingTimerBase", node);
        float f = lrq.aba(node2);
        dia2.ali(f);
        node2 = lrq.aad("SFDelayTimerBase", node);
        float f2 = lrq.aba(node2);
        dia2.alm(f2);
        node2 = lrq.aad("SFManaCostMultiplier", node);
        float f3 = lrq.aba(node2);
        dia2.alj(f3);
    }

    private void aaa(dib dib2, Node node) {
        this.aaa((SFDurationSkillClient)dib2, node);
        Node node2 = lrq.aad("SFDurationSkillModifier", node);
        float f = lrq.aba(node2);
        dib2.aln(f);
        node2 = lrq.aad("SFDurationTimerBase", node);
        float f2 = lrq.aba(node2);
        dib2.alo(f2);
        node2 = lrq.aad("SFSkillCheckAttributeModifier", node);
        float f3 = lrq.aba(node2);
        dib2.alp(f3);
        node2 = lrq.aad("SFSkillCheckBase", node);
        float f4 = lrq.aba(node2);
        dib2.alq(f4);
        node2 = lrq.aad("SFSkillCheckModifier", node);
        float f5 = lrq.aba(node2);
        dib2.alr(f5);
        node2 = lrq.aad("SFAdvancementRate", node);
        float f6 = lrq.aba(node2);
        dib2.akv(f6);
        SFGamelogicInfo.sds().put(dib2.aod(), Float.valueOf(f6));
    }

    private void aaa(dnr dnr2, Node node) {
        this.aaa((dns)dnr2, node);
        Node node2 = lrq.aad("SFMainAnimation", node);
        boolean bl = lrq.abf(node2);
        dnr2.arw(bl);
        dmd dmd2 = this.alp(node);
        dnr2.aae(dmd2);
        if ((double)dnr2.jbc() != 0.0) {
            throw new acf("OffsetStart should be 0.0 for a synchronized animation.");
        }
        if ((double)dnr2.jbd() != 1.0) {
            throw new acf("OffsetStop should be 1.0 for a synchronized animation.");
        }
    }

    private dns aje(Node node) {
        Node node2 = lrq.aad("SFSynchronizedObjectName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSynchronizedObjectName' has invalid value.");
        }
        SFSkillConstants$SynchronizedObjectTypes sFSkillConstants$SynchronizedObjectTypes = SFSkillConstants$SynchronizedObjectTypes.getSynchronizedObjectType(string);
        if (sFSkillConstants$SynchronizedObjectTypes == null) {
            throw new aci("SynchronizedObjectName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$SynchronizedObjectTypes) {
            case SYNCHRONIZED_ANIMATION_DYNAMIC: 
            case SYNCHRONIZED_ANIMATION_SIMPLE: {
                dnr dnr2 = new dnr();
                this.aaa(dnr2, node);
                return dnr2;
            }
            case SYNCHRONIZED_SPECIALEFFECT: {
                dnu dnu2 = new dnu();
                this.aaa(dnu2, node);
                return dnu2;
            }
            case SYNCHRONIZED_STATECHANGE: {
                dnv dnv2 = new dnv();
                this.aaa(dnv2, node);
                return dnv2;
            }
        }
        throw new aci("SynchronizedObjectName '" + string + "' is invalid.");
    }

    private void aaa(dns dns2, Node node) {
        Node node2 = lrq.aad("SFOffsetStart", node);
        float f = lrq.aba(node2);
        if (f < 0.0f || f > 1.0f) {
            throw new aci("Node 'SFOffsetStart' has invalid value.");
        }
        node2 = lrq.aad("SFOffsetStop", node);
        float f2 = lrq.aba(node2);
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new aci("Node 'SFOffsetStop' has invalid value.");
        }
        if (f >= f2) {
            throw new aci("OffsetStart should be < OffsetStop.");
        }
        dns2.amz(f);
        dns2.ana(f2);
    }

    private dnt afc(List list) {
        dns[] dnsArray;
        ArrayList arrayList = ner.dwb(list.size());
        for (int i = 0; i < list.size(); ++i) {
            dnsArray = (dns[])list.get(i);
            dns dns2 = this.aje((Node)dnsArray);
            if (arrayList.isEmpty()) {
                arrayList.add(dns2);
                continue;
            }
            if (dns2 instanceof dnr) {
                dnr dnr2 = (dnr)dns2;
                if (dnr2.jaz()) {
                    dnr dnr3;
                    if (arrayList.get(0) instanceof dnr && (dnr3 = (dnr)arrayList.get(0)).jaz()) {
                        throw new acf("A main synchronized animation has already been found for the group.");
                    }
                    arrayList.add(0, dns2);
                    continue;
                }
                arrayList.add(dns2);
                continue;
            }
            arrayList.add(dns2);
        }
        dnt dnt2 = new dnt();
        dnsArray = new dns[arrayList.size()];
        for (int i = 0; i < dnsArray.length; ++i) {
            dnsArray[i] = (dns)arrayList.get(i);
        }
        if (!(dnsArray[0] instanceof dnr)) {
            throw new acf("No synchronized animation was found for the group.");
        }
        if (dnsArray.length == 1) {
            throw new acf("The group consists of only an animation. No need to define it as a synchronized object.");
        }
        dnt2.xth = dnsArray;
        return dnt2;
    }

    private void aaa(dnu dnu2, Node node) {
        this.aaa((dns)dnu2, node);
        dnp dnp2 = this.alv(node);
        dnu2.aaa(dnp2);
    }

    private void aaa(dnv dnv2, Node node) {
        this.aaa((dns)dnv2, node);
    }
}

