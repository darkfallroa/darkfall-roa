// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ClientParamTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;
import spenefett.util.SFVector3;

public class fmu
extends gwn {
    private List ghM = kvs.Il(5);

    public fmu() {
        super(false);
    }

    @Override
    protected kor a(Node node, String string, boolean bl2) {
        assert (!bl2);
        try {
            if (string.equals("SFMovementDurationSkill")) {
                avp avp2 = new avp();
                this.a(avp2, node);
                return avp2;
            }
            if (string.equals("SFFlyingSkillClient")) {
                elx elx2 = new elx();
                this.a(elx2, node);
                return elx2;
            }
            if (string.equals("SFJumpSkill")) {
                dje dje2 = new dje();
                this.a(dje2, node);
                return dje2;
            }
            if (string.equals("SFPassiveSkill")) {
                aml aml2 = new aml();
                this.a(aml2, node);
                return aml2;
            }
            if (string.equals("SFClientSkill")) {
                evf evf2 = new evf();
                this.a(evf2, node);
                return evf2;
            }
            if (string.equals("SFDurationSkillClient")) {
                dbn dbn2 = new dbn();
                this.a(dbn2, node);
                return dbn2;
            }
            if (string.equals("SFClientMeleeSkill")) {
                cvb cvb2 = new cvb();
                this.a(cvb2, node);
                return cvb2;
            }
            if (string.equals("SFClientMeleePowerSkill")) {
                byj byj2 = new byj();
                this.a(byj2, node);
                return byj2;
            }
            if (string.equals("SFClientMissileSkill")) {
                bzf bzf2 = new bzf();
                this.a(bzf2, node);
                return bzf2;
            }
            if (string.equals("SFClientSpell")) {
                cbq cbq2 = new cbq();
                this.a(cbq2, node);
                return cbq2;
            }
            if (string.equals("SFClientMissileSpell")) {
                gtw gtw2 = new gtw();
                this.a(gtw2, node);
                return gtw2;
            }
            if (string.equals("SFClientThrowingSkill")) {
                acc acc2 = new acc();
                this.a(acc2, node);
                return acc2;
            }
            if (string.equals("SFClientDurationSpell")) {
                fnc fnc2 = new fnc();
                this.a(fnc2, node);
                return fnc2;
            }
            if (string.equals("SFCraftingSkillClient")) {
                dvj dvj2 = new dvj();
                this.a(dvj2, node);
                return dvj2;
            }
            dkh.c(5, "SFClientSkillParser", "loadSkill() Undefined SkillClassName found: '" + string + "'");
            return null;
        }
        catch (Exception exception) {
            throw new iyg("Parsing of skill '" + string + "' failed.", exception);
        }
    }

    private void a(kor kor2, Node node) {
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = fmu.bJ(node2);
        kor2.au(n2);
    }

    private void a(loa loa2, Node node) {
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
        if (sFSkillConstants$BlockingTypes == SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            throw new fwd("BlockingName '" + string + "' is invalid.");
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
            for (n2 = 0; n2 < list.size(); ++n2) {
                try {
                    object[n2] = this.bS((Node)list.get(n2));
                    continue;
                }
                catch (iyg iyg4) {
                    throw new iyg("Parsing of SpecialEffectInfo " + n2 + " failed.", iyg4);
                }
            }
            loa2.a((epi[])object);
        }
    }

    private void a(aml aml2, Node node) {
        this.a((kor)aml2, node);
    }

    private void a(evf evf2, Node node) {
        this.a((loa)evf2, node);
        Node node2 = jqv.i("SFClientParamName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFClientParamName' has invalid value.");
        }
        SFSkillConstants$ClientParamTypes sFSkillConstants$ClientParamTypes = SFSkillConstants$ClientParamTypes.getClientParamType(string);
        if (sFSkillConstants$ClientParamTypes == null) {
            throw new fwd("ClientParamName '" + string + "' has invalid value.");
        }
        if (sFSkillConstants$ClientParamTypes == SFSkillConstants$ClientParamTypes.TARGETING_CONSTRAINT_DATA && evf2.aIH() == null) {
            throw new fwd("No targetingconstraint found but clientparamtype is " + (Object)((Object)sFSkillConstants$ClientParamTypes));
        }
        evf2.a(sFSkillConstants$ClientParamTypes);
        List list = jqv.h("SFSynchronizedObject", node);
        if (list.size() > 0) {
            enh enh2 = this.as(list);
            evf2.a(enh2);
        }
    }

    private void a(dje dje2, Node node) {
        this.a((evf)dje2, node);
        Node node2 = jqv.i("SFDirectionVector", node);
        SFVector3 sFVector3 = jqv.dS(node2);
        if (sFVector3 == null) {
            throw new fwd("Node 'SFDirectionVector' has invalid value.");
        }
        dje2.ax(sFVector3);
    }

    private void a(dbn dbn2, Node node) {
        this.a((evf)dbn2, node);
        List list = jqv.h("SFPerformingObject", node);
        if (!list.isEmpty()) {
            this.ghM.clear();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    lmt lmt2 = this.bV((Node)list.get(i2));
                    this.ghM.add(lmt2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of PerformingObject " + i2 + " failed.", iyg2);
                }
            }
            lmt[] lmtArray = new lmt[this.ghM.size()];
            this.ghM.toArray(lmtArray);
            dbn2.a(lmtArray);
        }
    }

    private void a(avp avp2, Node node) {
        this.a((dbn)avp2, node);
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
        avp2.a(sFVector3Array);
        Node node4 = jqv.i("SFEnableBoost", node);
        boolean bl2 = jqv.dQ(node4);
        avp2.bP(bl2);
        node4 = jqv.i("SFBoostSkillName", node);
        int n3 = fmu.bJ(node4);
        if (n3 < 0) {
            throw new fwd("Node 'SFBoostSkillName' has invalid value.");
        }
        avp2.ge(n3);
        node4 = jqv.i("SFMinimumStaminaValue", node);
        float f2 = jqv.dL(node4);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFMinimumStaminaValue' has invalid value.");
        }
        avp2.bG(f2);
        node4 = jqv.i("SFRechargingStaminaValue", node);
        float f3 = jqv.dL(node4);
        if (f3 < 0.0f) {
            throw new fwd("Node 'SFRechargingStaminaValue' has invalid value.");
        }
        avp2.bH(f3);
    }

    private void a(elx elx2, Node node) {
        this.a((dbn)elx2, node);
    }

    private void a(cvb cvb2, Node node) {
        this.a((evf)cvb2, node);
        Node node2 = jqv.i("SFBlockingTimerBase", node);
        float f2 = jqv.dL(node2);
        cvb2.au(f2);
        node2 = jqv.i("SFSkillTimerGeneral", node);
        float f3 = jqv.dL(node2);
        cvb2.dS(f3);
        node2 = jqv.i("SFStaminaMultiplier", node);
        float f4 = jqv.dL(node2);
        cvb2.dT(f4);
    }

    private void a(byj byj2, Node node) {
        this.a((evf)byj2, node);
        Node node2 = jqv.i("SFBlockingTimerBase", node);
        float f2 = jqv.dL(node2);
        node2 = jqv.i("SFManaCostMultiplier", node);
        float f3 = jqv.dL(node2);
        byj2.au(f2);
        byj2.az(f3);
    }

    private void a(bzf bzf2, Node node) {
        this.a((cvb)bzf2, node);
    }

    private void a(cbq cbq2, Node node) {
        this.a((evf)cbq2, node);
        Node node2 = jqv.i("SFBlockingTimerBase", node);
        float f2 = jqv.dL(node2);
        cbq2.au(f2);
        node2 = jqv.i("SFDelayTimerBase", node);
        float f3 = jqv.dL(node2);
        cbq2.dv(f3);
        node2 = jqv.i("SFManaCostMultiplier", node);
        float f4 = jqv.dL(node2);
        cbq2.az(f4);
    }

    private void a(gtw gtw2, Node node) {
        this.a((cbq)gtw2, node);
    }

    private void a(acc acc2, Node node) {
        this.a((evf)acc2, node);
    }

    private void a(fnc fnc2, Node node) {
        this.a((dbn)fnc2, node);
        Node node2 = jqv.i("SFBlockingTimerBase", node);
        float f2 = jqv.dL(node2);
        fnc2.au(f2);
        node2 = jqv.i("SFDelayTimerBase", node);
        float f3 = jqv.dL(node2);
        fnc2.dv(f3);
        node2 = jqv.i("SFManaCostMultiplier", node);
        float f4 = jqv.dL(node2);
        fnc2.az(f4);
    }

    private void a(dvj dvj2, Node node) {
        this.a((dbn)dvj2, node);
        Node node2 = jqv.i("SFDurationSkillModifier", node);
        float f2 = jqv.dL(node2);
        dvj2.aw(f2);
        node2 = jqv.i("SFDurationTimerBase", node);
        float f3 = jqv.dL(node2);
        dvj2.fl(f3);
        node2 = jqv.i("SFSkillCheckAttributeModifier", node);
        float f4 = jqv.dL(node2);
        dvj2.u(f4);
        node2 = jqv.i("SFSkillCheckBase", node);
        float f5 = jqv.dL(node2);
        dvj2.v(f5);
        node2 = jqv.i("SFSkillCheckModifier", node);
        float f6 = jqv.dL(node2);
        dvj2.w(f6);
    }

    private void a(nl nl2, Node node) {
        this.a((jwr)nl2, node);
        Node node2 = jqv.i("SFMainAnimation", node);
        boolean bl2 = jqv.dQ(node2);
        nl2.O(bl2);
        cyu cyu2 = this.bM(node);
        nl2.a(cyu2);
        if ((double)nl2.bVz() != 0.0) {
            throw new iyg("OffsetStart should be 0.0 for a synchronized animation.");
        }
        if ((double)nl2.bVA() != 1.0) {
            throw new iyg("OffsetStop should be 1.0 for a synchronized animation.");
        }
    }

    private jwr bv(Node node) {
        Node node2 = jqv.i("SFSynchronizedObjectName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSynchronizedObjectName' has invalid value.");
        }
        SFSkillConstants$SynchronizedObjectTypes sFSkillConstants$SynchronizedObjectTypes = SFSkillConstants$SynchronizedObjectTypes.getSynchronizedObjectType(string);
        if (sFSkillConstants$SynchronizedObjectTypes == null) {
            throw new fwd("SynchronizedObjectName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$SynchronizedObjectTypes) {
            case SYNCHRONIZED_ANIMATION_DYNAMIC: 
            case SYNCHRONIZED_ANIMATION_SIMPLE: {
                nl nl2 = new nl();
                this.a(nl2, node);
                return nl2;
            }
            case SYNCHRONIZED_SPECIALEFFECT: {
                dzq dzq2 = new dzq();
                this.a(dzq2, node);
                return dzq2;
            }
            case SYNCHRONIZED_STATECHANGE: {
                arq arq2 = new arq();
                this.a(arq2, node);
                return arq2;
            }
        }
        throw new fwd("SynchronizedObjectName '" + string + "' is invalid.");
    }

    private void a(jwr jwr2, Node node) {
        Node node2 = jqv.i("SFOffsetStart", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new fwd("Node 'SFOffsetStart' has invalid value.");
        }
        node2 = jqv.i("SFOffsetStop", node);
        float f3 = jqv.dL(node2);
        if (f3 < 0.0f || f3 > 1.0f) {
            throw new fwd("Node 'SFOffsetStop' has invalid value.");
        }
        if (f2 >= f3) {
            throw new fwd("OffsetStart should be < OffsetStop.");
        }
        jwr2.iR(f2);
        jwr2.iS(f3);
    }

    private enh as(List list) {
        jwr[] jwrArray;
        ArrayList arrayList = kvs.Il(list.size());
        for (int i2 = 0; i2 < list.size(); ++i2) {
            jwrArray = (jwr[])list.get(i2);
            jwr jwr2 = this.bv((Node)jwrArray);
            if (arrayList.isEmpty()) {
                arrayList.add(jwr2);
                continue;
            }
            if (jwr2 instanceof nl) {
                nl nl2 = (nl)jwr2;
                if (nl2.kH()) {
                    nl nl3;
                    if (arrayList.get(0) instanceof nl && (nl3 = (nl)arrayList.get(0)).kH()) {
                        throw new iyg("A main synchronized animation has already been found for the group.");
                    }
                    arrayList.add(0, jwr2);
                    continue;
                }
                arrayList.add(jwr2);
                continue;
            }
            arrayList.add(jwr2);
        }
        enh enh2 = new enh();
        jwrArray = new jwr[arrayList.size()];
        for (int i3 = 0; i3 < jwrArray.length; ++i3) {
            jwrArray[i3] = (jwr)arrayList.get(i3);
        }
        if (!(jwrArray[0] instanceof nl)) {
            throw new iyg("No synchronized animation was found for the group.");
        }
        if (jwrArray.length == 1) {
            throw new iyg("The group consists of only an animation. No need to define it as a synchronized object.");
        }
        enh2.ftl = jwrArray;
        return enh2;
    }

    private void a(dzq dzq2, Node node) {
        this.a((jwr)dzq2, node);
        epi epi2 = this.bS(node);
        dzq2.a(epi2);
    }

    private void a(arq arq2, Node node) {
        this.a((jwr)arq2, node);
    }
}

