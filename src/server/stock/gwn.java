// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$AnimationInfoTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$DynamicAnimationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$VisibilityTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$SkillControllerTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer$SkillTimerTypes;

public abstract class gwn {
    public static final hhc hLo = new hhc(0, 2, 0);
    private boolean blh = false;
    protected static dux si = hsj.bvG();
    protected static dux Oz = hsj.bvH();
    protected static dux ResourceTree = hsj.bvJ();
    protected static dux Xl = hsj.bvK();
    protected kkn sh = new kkn();
    protected chk cvh = null;
    protected xb hLp = new xb();

    public gwn(boolean bl2) {
        this.blh = bl2;
        this.cvh = new chk(this.blh);
    }

    public final kor m(String string, boolean bl2) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, hLo);
            Node node = jqv.i("SFSkill", document);
            Node node2 = jqv.i("SFSkillClassName", node);
            String string2 = this.bI(node2);
            if (string2 == null || string2.trim().equals("")) {
                throw new fwd("Node 'SFSkillClassName' has invalid value.");
            }
            if (!arc.cB(string2)) {
                throw new fwd("SkillClassName '" + string2 + "' is invalid.");
            }
            kor kor2 = this.a(node, string2, bl2);
            if (kor2 instanceof loa) {
                this.h((loa)kor2);
            }
            return kor2;
        }
        catch (iyg iyg2) {
            throw new iyg(string, iyg2);
        }
    }

    protected kor a(Node node, String string, boolean bl2) {
        return null;
    }

    private void h(loa loa2) {
        bdk bdk2 = (bdk)loa2.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 != null) {
            hda hda2 = loa2.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
            if (hda2 != null) {
                if (bdk2.JG()) {
                    throw new iyg("EnterStatePostAttack is true for attacktimer while it has a performingtimer.");
                }
            } else if (!bdk2.JG()) {
                throw new iyg("EnterStatePostAttack is false for attacktimer but it has no performingtimer.");
            }
        }
    }

    protected String bI(Node node) {
        assert (node != null) : "ClassNameNode is null!";
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        return string;
    }

    public static final int bJ(Node node) {
        if (node == null) {
            throw new cml("NameNode is null.");
        }
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        if (string.equalsIgnoreCase("NULL")) {
            return 0;
        }
        int n2 = Xl.getType(string);
        if (n2 < 0) {
            throw new fwd("SkillName '" + string + "' is invalid.");
        }
        return n2;
    }

    public static final int bK(Node node) {
        if (node == null) {
            throw new cml("NameNode is null.");
        }
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n2 = Oz.getType(string);
        if (n2 < 0) {
            throw new fwd("FunctionName '" + string + "' is invalid.");
        }
        return n2;
    }

    protected int i(Node node) {
        assert (node != null) : "NameNode is null!";
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n2 = si.getType(string);
        if (n2 < 0) {
            throw new fwd("EffectName '" + string + "' is invalid.");
        }
        return n2;
    }

    protected lfn[] bL(Node node) {
        List list = jqv.h("SFConstraint", node);
        if (list.isEmpty()) {
            return null;
        }
        lfn[] lfnArray = new lfn[list.size()];
        lfn lfn2 = null;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                lfn2 = this.cvh.Q((Node)list.get(i2));
                if (!this.blh && SFConstraintConstants$ConstraintTypes.isPreventPerformingStateCheck(lfn2.ckS())) {
                    lfn2.a(SFConstraintConstants$CheckTypes.CHECK_INITIAL);
                }
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of constraint " + i2 + " failed.", iyg2);
            }
            if (lfn2 == null) {
                throw new iyg("Parsing of constraint " + i2 + " failed.");
            }
            lfnArray[i2] = lfn2;
        }
        return lfnArray;
    }

    protected final cyu bM(Node node) {
        Node node2 = jqv.i("SFAnimationInfoName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFAnimationInfoName' has invalid value.");
        }
        SFSkillConstants$AnimationInfoTypes sFSkillConstants$AnimationInfoTypes = SFSkillConstants$AnimationInfoTypes.getAnimationInfoType(string);
        if (sFSkillConstants$AnimationInfoTypes == null) {
            throw new fwd("AnimationInfoName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$AnimationInfoTypes) {
            case ANIMATIONINFO_DYNAMIC: {
                kbu kbu2 = new kbu();
                this.a(kbu2, node);
                return kbu2;
            }
            case ANIMATIONINFO_SIMPLE: {
                irp irp2 = new irp();
                this.a(irp2, node);
                return irp2;
            }
        }
        throw new fwd("AnimationInfoName '" + string + "' is invalid.");
    }

    private void a(cyu cyu2, Node node) {
        Node node2 = jqv.i("SFSkillPartName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillPartName' has invalid value.");
        }
        SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes = SFSkillConstants$SkillPartTypes.getSkillPartType(string);
        if (sFSkillConstants$SkillPartTypes == null) {
            throw new fwd("SkillPartName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFTargetObjectName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFTargetObjectName' has invalid value.");
        }
        SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes = SFSkillConstants$TargetObjectTypes.getTargetObjectType(string2);
        if (sFSkillConstants$TargetObjectTypes == null) {
            throw new fwd("TargetObjectName '" + string2 + "' is invalid.");
        }
        node2 = jqv.i("SFOperationOnSkillPartExitName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFOperationOnSkillPartExitName' has invalid value.");
        }
        SFSkillConstants$OperationOnSkillPartExitTypes sFSkillConstants$OperationOnSkillPartExitTypes = SFSkillConstants$OperationOnSkillPartExitTypes.getOperationOnSkillPartExitType(string3);
        if (sFSkillConstants$OperationOnSkillPartExitTypes == null) {
            throw new fwd("OperationOnSkillPartExitName '" + string3 + "' is invalid.");
        }
        boolean bl2 = false;
        if (this.blh) {
            node2 = jqv.i("SFStartAnimationOnClient", node);
            bl2 = jqv.dQ(node2);
        }
        cyu2.a(sFSkillConstants$SkillPartTypes);
        cyu2.a(sFSkillConstants$TargetObjectTypes);
        cyu2.a(sFSkillConstants$OperationOnSkillPartExitTypes);
        cyu2.eY(bl2);
    }

    private void a(kbu kbu2, Node node) {
        this.a((cyu)kbu2, node);
        Node node2 = jqv.i("SFDynamicAnimationName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFDynamicAnimationName' has invalid value.");
        }
        SFSkillConstants$DynamicAnimationTypes sFSkillConstants$DynamicAnimationTypes = SFSkillConstants$DynamicAnimationTypes.getDynamicAnimationType(string);
        if (sFSkillConstants$DynamicAnimationTypes == null) {
            throw new fwd("DynamicAnimationName '" + string + "' is invalid.");
        }
        kbu2.a(sFSkillConstants$DynamicAnimationTypes);
    }

    private void a(irp irp2, Node node) {
        this.a((cyu)irp2, node);
        Node node2 = jqv.i("SFAnimationStateName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFAnimationStateName' has invalid value.");
        }
        int n2 = byg.eL(string);
        if (n2 <= 0) {
            throw new fwd("AnimationStateName '" + string + "' is invalid.");
        }
        irp2.DI(n2);
    }

    protected final ild bN(Node node) {
        assert (node != null) : "XPHeirNode is null!";
        Node node2 = jqv.i("SFXPHeirName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        node2 = jqv.i("SFInheritancePortion", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("Node 'SFInheritancePortion' has invalid value.");
        }
        if (string.equalsIgnoreCase("XPHeirAttribute")) {
            node2 = jqv.i("SFAttributeName", node);
            int n2 = this.bP(node2);
            if (n2 <= 0) {
                throw new fwd("Node 'SFAttributeName' has invalid value.");
            }
            node2 = jqv.i("SFAdvancementRateAttributeName", node);
            int n3 = this.bP(node2);
            if (n3 <= 0) {
                throw new fwd("Node 'SFAdvancementRateAttributeName' has invalid value.");
            }
            if (!nc.bn(n2)) {
                throw new iyg("Attribute '" + nc.bg(n2) + "' is not a base attribute.");
            }
            if (!nc.bo(n3)) {
                throw new iyg("Attribute '" + nc.bg(n3) + "' is not advancementrate attribute for a base attribute.");
            }
            hxf hxf2 = new hxf();
            hxf2.id(f2);
            hxf2.fU(n2);
            hxf2.Bo(n3);
            return hxf2;
        }
        if (string.equalsIgnoreCase("XPHeirSkill")) {
            node2 = jqv.i("SFSkillName", node);
            int n4 = gwn.bJ(node2);
            if (n4 <= 0) {
                throw new fwd("Node 'SFSkillName' has invalid value.");
            }
            cvz cvz2 = new cvz();
            cvz2.id(f2);
            cvz2.au(n4);
            return cvz2;
        }
        throw new fwd("XPHeirName '" + string + "' is invalid.");
    }

    protected int bO(Node node) {
        assert (node != null) : "SFTimerName node is null!";
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n2 = lyu.so(string);
        if (n2 <= 0) {
            throw new fwd("TimerName '" + string + "' is invalid.");
        }
        return n2;
    }

    protected final int bP(Node node) {
        return this.sh.bP(node);
    }

    protected bta bQ(Node node) {
        assert (node != null) : "SFSkillLevelTable node is null!";
        String string = jqv.dJ(jqv.f("SFTableName", node));
        assert (string != null) : "TableName is null!";
        dkh.c(0, "SFSkillParser", "parseSFSkillLevelTableNode() TableName=" + string);
        List list = jqv.h("SFSkillLevel", node);
        assert (list.size() < 12) : "Too few (" + list.size() + ") SFSkillLevel nodes found in SkillLevelTable " + string;
        Node node2 = null;
        int n2 = -1;
        float f2 = -1.0f;
        float[] fArray = new float[12];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            node2 = (Node)list.get(i2);
            n2 = this.bR(node2);
            f2 = this.b("Value", node2);
            assert (n2 >= 0) : "Invalid SkillLevel found!";
            fArray[n2] = f2;
            dkh.c(0, "SFSkillParser", "parseSFSkillLevelTableNode() Level=" + bta.cPn[n2] + " Value=" + f2);
        }
        bta bta2 = new bta();
        bta2.setTableName(string);
        bta2.b(fArray);
        return bta2;
    }

    protected int bR(Node node) {
        assert (node != null) : "SFSkillLevel node is null!";
        String string = this.e("Name", node);
        assert (string != null) : "SkillLevelName is null!";
        for (int i2 = 0; i2 < bta.cPn.length; ++i2) {
            if (!bta.cPn[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        assert (false) : "SkillLevelName " + string + " is invalid!";
        return -1;
    }

    protected epi bS(Node node) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        Node node2 = jqv.i("SFSkillPartName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillPartName' has invalid value.");
        }
        SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes = SFSkillConstants$SkillPartTypes.getSkillPartType(string);
        if (sFSkillConstants$SkillPartTypes == null) {
            throw new fwd("SkillPartName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFTargetObjectName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFTargetObjectName' has invalid value.");
        }
        SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes = SFSkillConstants$TargetObjectTypes.getTargetObjectType(string2);
        if (sFSkillConstants$TargetObjectTypes == null) {
            throw new fwd("TargetObjectName '" + string2 + "' is invalid.");
        }
        node2 = jqv.i("SFSpecialEffectName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFEffectName' has invalid value.");
        }
        int n2 = lut.Q(string3);
        if (n2 <= 0) {
            throw new fwd("SpecialEffectName '" + string3 + "' is invalid.");
        }
        node2 = jqv.i("SFRelativeStartTime", node);
        double d2 = jqv.dN(node2);
        if (d2 < 0.0) {
            throw new fwd("Node 'SFRelativeStartTime' has invalid value.");
        }
        int n3 = 0;
        node2 = jqv.i("SFVisibilityName", node);
        String string4 = jqv.dJ(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new fwd("Node 'SFVisibilityName' has invalid value.");
        }
        SFSkillConstants$VisibilityTypes sFSkillConstants$VisibilityTypes = SFSkillConstants$VisibilityTypes.getVisibilityType(string4);
        if (sFSkillConstants$VisibilityTypes == null) {
            throw new fwd("VisibilityName '" + string4 + "' is invalid.");
        }
        switch (sFSkillConstants$VisibilityTypes) {
            case VISIBILITY_PUBLIC: {
                n3 |= 1;
                break;
            }
            case VISIBILITY_CLAN: {
                n3 |= 2;
                break;
            }
            case VISIBILITY_PARTY: {
                n3 |= 4;
                break;
            }
            case VISIBILITY_PRIVATE: {
                n3 |= 8;
                break;
            }
            default: {
                throw new fwd("VisibilityType " + (Object)((Object)sFSkillConstants$VisibilityTypes) + " is invalid.");
            }
        }
        node2 = jqv.i("SFProvideSourceObjectGUID", node);
        boolean bl6 = jqv.dQ(node2);
        if (bl6) {
            n3 |= 0x10;
        }
        if (bl5 = jqv.dQ(node2 = jqv.i("SFProvideSourcePosition", node))) {
            n3 |= 0x20;
        }
        if (bl4 = jqv.dQ(node2 = jqv.i("SFProvideSourceRotation", node))) {
            n3 |= 0x40;
        }
        if (bl3 = jqv.dQ(node2 = jqv.i("SFProvideDuration", node))) {
            n3 |= 0x80;
        }
        if (bl2 = jqv.dQ(node2 = jqv.i("SFProvidePower", node))) {
            n3 |= 0x100;
        }
        epi epi2 = new epi();
        epi2.a(sFSkillConstants$SkillPartTypes);
        epi2.a(sFSkillConstants$TargetObjectTypes);
        epi2.setSpecialEffectType(n2);
        epi2.as(d2);
        epi2.rd(n3);
        return epi2;
    }

    protected hfv bT(Node node) {
        assert (node != null);
        Node node2 = jqv.i("SFSkillControllerName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillControllerName' has invalid value.");
        }
        SFSkillController$SkillControllerTypes sFSkillController$SkillControllerTypes = SFSkillController$SkillControllerTypes.getSkillControllerType(string);
        if (sFSkillController$SkillControllerTypes == null) {
            throw new fwd("SkillControllerName '" + string + "' is invalid.");
        }
        switch (sFSkillController$SkillControllerTypes) {
            case SKILLCONTROLLER_CHARGING: {
                jvp jvp2 = new jvp();
                this.a(jvp2, node);
                return jvp2;
            }
            case SKILLCONTROLLER_SIMPLE: {
                hfv hfv2 = new hfv();
                this.a(hfv2, node);
                if (hfv2.hWJ == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING) {
                    throw new iyg("To start charging a skill you need a SkillChargingController, not a simple SkillController.");
                }
                return hfv2;
            }
        }
        throw new fwd("SkillControllerName '" + string + "' is invalid.");
    }

    private void a(hfv hfv2, Node node) {
        Node node2 = jqv.i("SFStartControllerOperationName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFStartControllerOperationName' has invalid value.");
        }
        SFSkillController$ControllerOperationTypes sFSkillController$ControllerOperationTypes = SFSkillController$ControllerOperationTypes.getControllerOperationType(string);
        if (sFSkillController$ControllerOperationTypes == null) {
            throw new fwd("StartControllerOperationName '" + string + "' is invalid.");
        }
        if (sFSkillController$ControllerOperationTypes == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL) {
            throw new iyg("You can't stop the skill on start.");
        }
        node2 = jqv.i("SFStopControllerOperationName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFStopControllerOperationName' has invalid value.");
        }
        SFSkillController$ControllerOperationTypes sFSkillController$ControllerOperationTypes2 = SFSkillController$ControllerOperationTypes.getControllerOperationType(string2);
        if (sFSkillController$ControllerOperationTypes2 == null) {
            throw new fwd("StopControllerOperationName '" + string2 + "' is invalid.");
        }
        if (sFSkillController$ControllerOperationTypes2 == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING) {
            throw new iyg("You can't start charging the skill on stop.");
        }
        switch (sFSkillController$ControllerOperationTypes) {
            case CONTROLLER_OPERATION_START_CHARGING: 
            case CONTROLLER_OPERATION_START_SKILL: {
                break;
            }
            default: {
                throw new iyg("StartControllerOperationType is invalid.");
            }
        }
        switch (sFSkillController$ControllerOperationTypes2) {
            case CONTROLLER_OPERATION_START_SKILL: 
            case CONTROLLER_OPERATION_IGNORE: 
            case CONTROLLER_OPERATION_STOP_SKILL: {
                break;
            }
            default: {
                throw new iyg("StopControllerOperationType is invalid.");
            }
        }
        hfv2.hWJ = sFSkillController$ControllerOperationTypes;
        hfv2.hWK = sFSkillController$ControllerOperationTypes2;
    }

    private void a(jvp jvp2, Node node) {
        this.a((hfv)jvp2, node);
        Node node2 = jqv.i("SFMinimumChargingProgress", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFMinimumChargingProgress' has invalid value.");
        }
        node2 = jqv.i("SFCancelChargingEnabled", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFAutoStartSkillOnChargingTimerTimeout", node);
        boolean bl3 = jqv.dQ(node2);
        if (bl3 && jvp2.hWK == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL) {
            throw new fwd("AutoStartSkillOnChargingTimerTimeout can't be true when StopControllerOperationType is 'Start Skill'");
        }
        if (!bl3 && jvp2.hWK != SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL) {
            throw new fwd("AutoStartSkillOnChargingTimerTimeout can't be false when StopControllerOperationType is not 'Start Skill'");
        }
        node2 = jqv.i("SFUseMovementSensor", node);
        boolean bl4 = jqv.dQ(node2);
        if (bl4 && !bl2) {
            throw new iyg("CancelChargingEnabled must be true when UseMovementSensor is true.");
        }
        jvp2.jSM = f2;
        jvp2.jSN = bl2;
        jvp2.jSO = bl3;
        jvp2.HR = bl4;
    }

    protected final hda bU(Node node) {
        assert (node != null);
        Node node2 = jqv.i("SFSkillTimerName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillTimerName' has invalid value.");
        }
        SFSkillTimer$SkillTimerTypes sFSkillTimer$SkillTimerTypes = SFSkillTimer$SkillTimerTypes.getSkillTimerType(string);
        if (sFSkillTimer$SkillTimerTypes == null) {
            throw new fwd("SkillTimerName '" + string + "' is invalid.");
        }
        switch (sFSkillTimer$SkillTimerTypes) {
            case SKILLTIMER: {
                hda hda2 = new hda();
                this.a(node, hda2);
                return hda2;
            }
            case SKILLTIMER_ATTACK: {
                bdk bdk2 = new bdk();
                this.a(node, bdk2);
                return bdk2;
            }
            case SKILLTIMER_MULTI_ATTACK: {
                xx xx2 = new xx();
                this.a(node, xx2);
                return xx2;
            }
            case SKILLTIMER_RESTART_BLOCKING: {
                lzs lzs2 = new lzs();
                this.a(node, lzs2);
                return lzs2;
            }
        }
        throw new fwd("SkillTimerName '" + string + "' is invalid.");
    }

    private void a(Node node, hda hda2) {
        int n2;
        SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes;
        Node node2;
        block23: {
            String string;
            block22: {
                node2 = jqv.i("SFSkillPartName", node);
                string = jqv.dJ(node2);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'SFSkillPartName' has invalid value.");
                }
                sFSkillConstants$SkillPartTypes = SFSkillConstants$SkillPartTypes.getSkillPartType(string);
                if (sFSkillConstants$SkillPartTypes == null) {
                    throw new fwd("SkillPartName '" + string + "' is invalid.");
                }
                switch (sFSkillConstants$SkillPartTypes) {
                    case SKILLPART_CHARGING: 
                    case SKILLPART_ATTACK: 
                    case SKILLPART_PERFORMING: 
                    case SKILLPART_BLOCKING_RESTART: {
                        break;
                    }
                    default: {
                        throw new fwd("SkillPartName '" + string + "' is invalid.");
                    }
                }
                if (hda2 instanceof bdk) {
                    if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) {
                        throw new fwd("SkillTimerAttack should only be used for skillpart '" + (Object)((Object)SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) + "'");
                    }
                } else if (sFSkillConstants$SkillPartTypes == SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) {
                    throw new fwd("Skilltimers for skillpart '" + (Object)((Object)SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) + "' must be a SkillTimerAttack.");
                }
                if (hda2 instanceof lzs) {
                    if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) {
                        throw new fwd("SkillTimerRestartBlocking should only be used for skillpart '" + (Object)((Object)SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) + "'");
                    }
                } else if (sFSkillConstants$SkillPartTypes == SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) {
                    throw new fwd("Skilltimers for skillpart '" + (Object)((Object)SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) + "' must be a SkillTimerRestartBlocking.");
                }
                node2 = jqv.i("SFTimerName", node);
                n2 = this.bO(node2);
                if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) break block22;
                switch (n2) {
                    case 2: 
                    case 3: 
                    case 4: {
                        break block23;
                    }
                    default: {
                        throw new fwd("TimerType is invalid for skillpart '" + string + "': " + n2);
                    }
                }
            }
            switch (n2) {
                case 1: 
                case 2: {
                    break;
                }
                default: {
                    throw new fwd("TimerType is invalid for skillpart '" + string + "': " + n2);
                }
            }
        }
        node2 = jqv.i("SFGeneralSkillFunction", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFTimerLengthSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFTimerLengthSkillFunctionName' has invalid value.");
        }
        int n3 = dzg.hG(string);
        if (n3 <= 0) {
            throw new fwd("TimerLengthSkillFunctionName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFRepeatCount", node);
        int n4 = jqv.dO(node2);
        if (n4 < 0) {
            throw new fwd("Node 'SFRepeatCount' has invalid value.");
        }
        hda2.yP(n2);
        hda2.a(sFSkillConstants$SkillPartTypes);
        hda2.hD(bl2);
        hda2.yQ(n3);
        hda2.yR(n4);
    }

    private void a(Node node, bdk bdk2) {
        this.a(node, (hda)bdk2);
        Node node2 = jqv.i("SFEnterStatePostAttack", node);
        boolean bl2 = jqv.dQ(node2);
        bdk2.cl(bl2);
    }

    private void a(Node node, xx xx2) {
        this.a(node, (bdk)xx2);
        Node node2 = jqv.i("SFTimerLengthAlternativeSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFTimerLengthAlternativeSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string);
        if (n2 <= 0) {
            throw new fwd("TimerLengthAlternativeSkillFunctionName '" + string + "' is invalid.");
        }
        xx2.cz(n2);
    }

    private void a(Node node, lzs lzs2) {
        this.a(node, (hda)lzs2);
        Node node2 = jqv.i("SFBlockingGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFBlockingGroupName' has invalid value.");
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(string);
        if (sFSkillConstants$BlockingGroupTypes == null) {
            throw new fwd("BlockingGroupName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFBlockingGroupTimerSkillFunctionName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFBlockingGroupTimerSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string2);
        if (n2 <= 0) {
            throw new fwd("BlockingGroupTimerSkillFunctionName '" + string2 + "' is invalid.");
        }
        lzs2.emb = sFSkillConstants$BlockingGroupTypes;
        lzs2.lEu = n2;
    }

    protected lmt bV(Node node) {
        assert (node != null);
        Node node2 = jqv.i("SFPerformingObjectName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFPerformingObjectName' has invalid value.");
        }
        SFSkillConstants$PerformingObjectTypes sFSkillConstants$PerformingObjectTypes = SFSkillConstants$PerformingObjectTypes.getPerformingObjectType(string);
        if (sFSkillConstants$PerformingObjectTypes == null) {
            throw new fwd("PerformingObjectName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$PerformingObjectTypes) {
            case PERFORMING_OBJECT_GET_UNSTUCK: {
                ley ley2 = new ley();
                return ley2;
            }
            case PERFORMING_OBJECT_MOVEMENT_CHECKING: {
                aiz aiz2 = new aiz();
                return aiz2;
            }
            case PERFORMING_OBJECT_MOVEMENT_XPGAIN: {
                ffk ffk2 = new ffk();
                this.a(node, ffk2);
                return ffk2;
            }
            case PERFORMING_OBJECT_PROGRESSBAR: {
                gof gof2 = new gof();
                this.a(node, gof2);
                return gof2;
            }
            case PERFORMING_OBJECT_RESTING: {
                ehg ehg2 = new ehg();
                return ehg2;
            }
            case PERFORMING_OBJECT_TELEPORTATION: {
                ne ne2 = new ne();
                this.a(node, ne2);
                return ne2;
            }
            case PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION: {
                dkj dkj2 = new dkj();
                return dkj2;
            }
            case PERFORMING_OBJECT_XPGAIN_TIMED: {
                jet jet2 = new jet();
                this.a(node, jet2);
                return jet2;
            }
        }
        throw new fwd("PerformingObjectName '" + string + "' is invalid.");
    }

    private void a(Node node, ffk ffk2) {
        Node node2 = jqv.i("SFBoostSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFBoostSkillName' has invalid value.");
        }
        ffk2.ge(n2);
    }

    private void a(Node node, gof gof2) {
        Node node2 = jqv.i("SFProgressName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFProgressName' has invalid value.");
        }
        SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes = SFSkillConstants$ProgressTypes.getProgressType(string);
        if (sFSkillConstants$ProgressTypes == null) {
            throw new fwd("ProgressName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFGeneralSkillFunction", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFSkillFunctionName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string2);
        if (n2 <= 0) {
            throw new fwd("SkillFunctionName '" + string2 + "' is invalid.");
        }
        node2 = jqv.i("SFShowCancelButton", node);
        boolean bl3 = jqv.dQ(node2);
        gof2.b(sFSkillConstants$ProgressTypes);
        gof2.hD(bl2);
        gof2.nY(n2);
        gof2.kG(bl3);
    }

    private void a(Node node, ne ne2) {
        Node node2 = jqv.i("SFTeleportToSpawnPosition", node);
        boolean bl2 = jqv.dQ(node2);
        ne2.N(bl2);
    }

    private void a(Node node, jet jet2) {
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFSkillName' has invalid value.");
        }
        jet2.au(n2);
    }

    protected float b(String string, Node node) {
        String string2 = this.d(string, node);
        if (string2 != null) {
            return new Float(string2).floatValue();
        }
        return -1.0f;
    }

    protected String e(String string, Node node) {
        return this.d(string, node);
    }

    protected String d(String string, Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(string);
        if (node2 != null) {
            return node2.getNodeValue();
        }
        return null;
    }
}

