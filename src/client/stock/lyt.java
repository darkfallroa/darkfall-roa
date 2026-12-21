// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$AnimationInfoTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$DynamicAnimationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$OperationOnSkillPartExitTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$VisibilityTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$SkillControllerTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer$SkillTimerTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public abstract class lyt {
    public static final nmk biqa = new nmk(0, 2, 0);
    private boolean bigv = false;
    protected static SFListItemTree caw = SFGamelogicInfo.sbv();
    protected static SFListItemTree nht = SFGamelogicInfo.sbw();
    protected static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    protected static SFListItemTree kps = SFGamelogicInfo.sbz();
    protected lwx bhrq = new lwx();
    protected lyg bimn = null;
    protected lxf biks = new lxf();

    public lyt(boolean bl) {
        this.bigv = bl;
        this.bimn = new lyg(this.bigv);
    }

    public final dhf aav(String string, boolean bl) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, biqa);
            Node node = lrq.aad("SFSkill", document);
            Node node2 = lrq.aad("SFSkillClassName", node);
            String string2 = this.all(node2);
            if (string2 == null || string2.trim().equals("")) {
                throw new aci("Node 'SFSkillClassName' has invalid value.");
            }
            if (!SFSkillConstants.aqv(string2)) {
                throw new aci("SkillClassName '" + string2 + "' is invalid.");
            }
            dhf dhf2 = this.aad(node, string2, bl);
            if (dhf2 instanceof SFActiveSkill) {
                this.aap((SFActiveSkill)dhf2);
            }
            return dhf2;
        }
        catch (acf acf2) {
            throw new acf(string, acf2);
        }
    }

    protected dhf aad(Node node, String string, boolean bl) {
        return null;
    }

    private void aap(SFActiveSkill sFActiveSkill) {
        dnm dnm2 = (dnm)sFActiveSkill.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (dnm2 != null) {
            SFSkillTimer sFSkillTimer = sFActiveSkill.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
            if (sFSkillTimer != null) {
                if (dnm2.inn()) {
                    throw new acf("EnterStatePostAttack is true for attacktimer while it has a performingtimer.");
                }
            } else if (!dnm2.inn()) {
                throw new acf("EnterStatePostAttack is false for attacktimer but it has no performingtimer.");
            }
        }
    }

    protected String all(Node node) {
        assert (node != null) : "ClassNameNode is null!";
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        return string;
    }

    public static final int alm(Node node) {
        if (node == null) {
            throw new ach("NameNode is null.");
        }
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        if (string.equalsIgnoreCase("NULL")) {
            return 0;
        }
        int n = kps.arm(string);
        if (n < 0) {
            throw new aci("SkillName '" + string + "' is invalid.");
        }
        return n;
    }

    public static final int aln(Node node) {
        if (node == null) {
            throw new ach("NameNode is null.");
        }
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n = nht.arm(string);
        if (n < 0) {
            throw new aci("FunctionName '" + string + "' is invalid.");
        }
        return n;
    }

    protected int aca(Node node) {
        assert (node != null) : "NameNode is null!";
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n = caw.arm(string);
        if (n < 0) {
            throw new aci("EffectName '" + string + "' is invalid.");
        }
        return n;
    }

    protected axn[] alo(Node node) {
        List list = lrq.aac("SFConstraint", node);
        if (list.isEmpty()) {
            return null;
        }
        axn[] axnArray = new axn[list.size()];
        axn axn2 = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                axn2 = this.bimn.ajg((Node)list.get(i));
                if (!this.bigv && SFConstraintConstants$ConstraintTypes.isPreventPerformingStateCheck(axn2.cej())) {
                    axn2.aaa(SFConstraintConstants$CheckTypes.CHECK_INITIAL);
                }
            }
            catch (acf acf2) {
                throw new acf("Parsing of constraint " + i + " failed.", acf2);
            }
            if (axn2 == null) {
                throw new acf("Parsing of constraint " + i + " failed.");
            }
            axnArray[i] = axn2;
        }
        return axnArray;
    }

    protected final dmd alp(Node node) {
        Node node2 = lrq.aad("SFAnimationInfoName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFAnimationInfoName' has invalid value.");
        }
        SFSkillConstants$AnimationInfoTypes sFSkillConstants$AnimationInfoTypes = SFSkillConstants$AnimationInfoTypes.getAnimationInfoType(string);
        if (sFSkillConstants$AnimationInfoTypes == null) {
            throw new aci("AnimationInfoName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$AnimationInfoTypes) {
            case ANIMATIONINFO_DYNAMIC: {
                dme dme2 = new dme();
                this.aaa(dme2, node);
                return dme2;
            }
            case ANIMATIONINFO_SIMPLE: {
                dmg dmg2 = new dmg();
                this.aaa(dmg2, node);
                return dmg2;
            }
        }
        throw new aci("AnimationInfoName '" + string + "' is invalid.");
    }

    private void aaa(dmd dmd2, Node node) {
        Node node2 = lrq.aad("SFSkillPartName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillPartName' has invalid value.");
        }
        SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes = SFSkillConstants$SkillPartTypes.getSkillPartType(string);
        if (sFSkillConstants$SkillPartTypes == null) {
            throw new aci("SkillPartName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFTargetObjectName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFTargetObjectName' has invalid value.");
        }
        SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes = SFSkillConstants$TargetObjectTypes.getTargetObjectType(string2);
        if (sFSkillConstants$TargetObjectTypes == null) {
            throw new aci("TargetObjectName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aad("SFOperationOnSkillPartExitName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFOperationOnSkillPartExitName' has invalid value.");
        }
        SFSkillConstants$OperationOnSkillPartExitTypes sFSkillConstants$OperationOnSkillPartExitTypes = SFSkillConstants$OperationOnSkillPartExitTypes.getOperationOnSkillPartExitType(string3);
        if (sFSkillConstants$OperationOnSkillPartExitTypes == null) {
            throw new aci("OperationOnSkillPartExitName '" + string3 + "' is invalid.");
        }
        boolean bl = false;
        if (this.bigv) {
            node2 = lrq.aad("SFStartAnimationOnClient", node);
            bl = lrq.abf(node2);
        }
        dmd2.aal(sFSkillConstants$SkillPartTypes);
        dmd2.aac(sFSkillConstants$TargetObjectTypes);
        dmd2.aaa(sFSkillConstants$OperationOnSkillPartExitTypes);
        dmd2.arq(bl);
    }

    private void aaa(dme dme2, Node node) {
        this.aaa((dmd)dme2, node);
        Node node2 = lrq.aad("SFDynamicAnimationName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFDynamicAnimationName' has invalid value.");
        }
        SFSkillConstants$DynamicAnimationTypes sFSkillConstants$DynamicAnimationTypes = SFSkillConstants$DynamicAnimationTypes.getDynamicAnimationType(string);
        if (sFSkillConstants$DynamicAnimationTypes == null) {
            throw new aci("DynamicAnimationName '" + string + "' is invalid.");
        }
        dme2.aaa(sFSkillConstants$DynamicAnimationTypes);
    }

    private void aaa(dmg dmg2, Node node) {
        this.aaa((dmd)dmg2, node);
        Node node2 = lrq.aad("SFAnimationStateName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFAnimationStateName' has invalid value.");
        }
        int n = nnk.btt(string);
        if (n <= 0) {
            throw new aci("AnimationStateName '" + string + "' is invalid.");
        }
        dmg2.cbi(n);
    }

    protected final dol alq(Node node) {
        assert (node != null) : "XPHeirNode is null!";
        Node node2 = lrq.aad("SFXPHeirName", node);
        String string = lrq.aay(node2);
        if (string == null || string.equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        node2 = lrq.aad("SFInheritancePortion", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("Node 'SFInheritancePortion' has invalid value.");
        }
        if (string.equalsIgnoreCase("XPHeirAttribute")) {
            node2 = lrq.aad("SFAttributeName", node);
            int n = this.als(node2);
            if (n <= 0) {
                throw new aci("Node 'SFAttributeName' has invalid value.");
            }
            node2 = lrq.aad("SFAdvancementRateAttributeName", node);
            int n2 = this.als(node2);
            if (n2 <= 0) {
                throw new aci("Node 'SFAdvancementRateAttributeName' has invalid value.");
            }
            if (!SFAttributeTypes.aee(n)) {
                throw new acf("Attribute '" + SFAttributeTypes.adx(n) + "' is not a base attribute.");
            }
            if (!SFAttributeTypes.aef(n2)) {
                throw new acf("Attribute '" + SFAttributeTypes.adx(n2) + "' is not advancementrate attribute for a base attribute.");
            }
            dom dom2 = new dom();
            dom2.anc(f);
            dom2.ani(n);
            dom2.cbu(n2);
            return dom2;
        }
        if (string.equalsIgnoreCase("XPHeirSkill")) {
            node2 = lrq.aad("SFSkillName", node);
            int n = lyt.alm(node2);
            if (n <= 0) {
                throw new aci("Node 'SFSkillName' has invalid value.");
            }
            don don2 = new don();
            don2.anc(f);
            don2.aep(n);
            return don2;
        }
        throw new aci("XPHeirName '" + string + "' is invalid.");
    }

    protected int alr(Node node) {
        assert (node != null) : "SFTimerName node is null!";
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n = eax.atf(string);
        if (n <= 0) {
            throw new aci("TimerName '" + string + "' is invalid.");
        }
        return n;
    }

    protected final int als(Node node) {
        return this.bhrq.ahl(node);
    }

    protected dnj alt(Node node) {
        assert (node != null) : "SFSkillLevelTable node is null!";
        String string = lrq.aay(lrq.aaa("SFTableName", node));
        assert (string != null) : "TableName is null!";
        nhv.aav(0, "SFSkillParser", "parseSFSkillLevelTableNode() TableName=" + string);
        List list = lrq.aac("SFSkillLevel", node);
        assert (list.size() < 12) : "Too few (" + list.size() + ") SFSkillLevel nodes found in SkillLevelTable " + string;
        Node node2 = null;
        int n = -1;
        float f = -1.0f;
        float[] fArray = new float[12];
        for (int i = 0; i < list.size(); ++i) {
            node2 = (Node)list.get(i);
            n = this.alu(node2);
            f = this.aag("Value", node2);
            assert (n >= 0) : "Invalid SkillLevel found!";
            fArray[n] = f;
            nhv.aav(0, "SFSkillParser", "parseSFSkillLevelTableNode() Level=" + dnj.xrt[n] + " Value=" + f);
        }
        dnj dnj2 = new dnj();
        dnj2.arh(string);
        dnj2.aad(fArray);
        return dnj2;
    }

    protected int alu(Node node) {
        assert (node != null) : "SFSkillLevel node is null!";
        String string = this.aaj("Name", node);
        assert (string != null) : "SkillLevelName is null!";
        for (int i = 0; i < dnj.xrt.length; ++i) {
            if (!dnj.xrt[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        assert (false) : "SkillLevelName " + string + " is invalid!";
        return -1;
    }

    protected dnp alv(Node node) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Node node2 = lrq.aad("SFSkillPartName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillPartName' has invalid value.");
        }
        SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes = SFSkillConstants$SkillPartTypes.getSkillPartType(string);
        if (sFSkillConstants$SkillPartTypes == null) {
            throw new aci("SkillPartName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFTargetObjectName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFTargetObjectName' has invalid value.");
        }
        SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes = SFSkillConstants$TargetObjectTypes.getTargetObjectType(string2);
        if (sFSkillConstants$TargetObjectTypes == null) {
            throw new aci("TargetObjectName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aad("SFSpecialEffectName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFEffectName' has invalid value.");
        }
        int n = SFSpecialEffectConstants.ago(string3);
        if (n <= 0) {
            throw new aci("SpecialEffectName '" + string3 + "' is invalid.");
        }
        node2 = lrq.aad("SFRelativeStartTime", node);
        double d = lrq.abc(node2);
        if (d < 0.0) {
            throw new aci("Node 'SFRelativeStartTime' has invalid value.");
        }
        int n2 = 0;
        node2 = lrq.aad("SFVisibilityName", node);
        String string4 = lrq.aay(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new aci("Node 'SFVisibilityName' has invalid value.");
        }
        SFSkillConstants$VisibilityTypes sFSkillConstants$VisibilityTypes = SFSkillConstants$VisibilityTypes.getVisibilityType(string4);
        if (sFSkillConstants$VisibilityTypes == null) {
            throw new aci("VisibilityName '" + string4 + "' is invalid.");
        }
        switch (sFSkillConstants$VisibilityTypes) {
            case VISIBILITY_PUBLIC: {
                n2 |= 1;
                break;
            }
            case VISIBILITY_CLAN: {
                n2 |= 2;
                break;
            }
            case VISIBILITY_PARTY: {
                n2 |= 4;
                break;
            }
            case VISIBILITY_PRIVATE: {
                n2 |= 8;
                break;
            }
            default: {
                throw new aci("VisibilityType " + String.valueOf((Object)sFSkillConstants$VisibilityTypes) + " is invalid.");
            }
        }
        node2 = lrq.aad("SFProvideSourceObjectGUID", node);
        boolean bl5 = lrq.abf(node2);
        if (bl5) {
            n2 |= 0x10;
        }
        if (bl4 = lrq.abf(node2 = lrq.aad("SFProvideSourcePosition", node))) {
            n2 |= 0x20;
        }
        if (bl3 = lrq.abf(node2 = lrq.aad("SFProvideSourceRotation", node))) {
            n2 |= 0x40;
        }
        if (bl2 = lrq.abf(node2 = lrq.aad("SFProvideDuration", node))) {
            n2 |= 0x80;
        }
        if (bl = lrq.abf(node2 = lrq.aad("SFProvidePower", node))) {
            n2 |= 0x100;
        }
        dnp dnp2 = new dnp();
        dnp2.aal(sFSkillConstants$SkillPartTypes);
        dnp2.aac(sFSkillConstants$TargetObjectTypes);
        dnp2.setSpecialEffectType(n);
        dnp2.afi(d);
        dnp2.cbq(n2);
        return dnp2;
    }

    protected SFSkillController alw(Node node) {
        assert (node != null);
        Node node2 = lrq.aad("SFSkillControllerName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillControllerName' has invalid value.");
        }
        SFSkillController$SkillControllerTypes sFSkillController$SkillControllerTypes = SFSkillController$SkillControllerTypes.getSkillControllerType(string);
        if (sFSkillController$SkillControllerTypes == null) {
            throw new aci("SkillControllerName '" + string + "' is invalid.");
        }
        switch (sFSkillController$SkillControllerTypes) {
            case SKILLCONTROLLER_CHARGING: {
                dne dne2 = new dne();
                this.aaa(dne2, node);
                return dne2;
            }
            case SKILLCONTROLLER_SIMPLE: {
                SFSkillController sFSkillController = new SFSkillController();
                this.aaa(sFSkillController, node);
                if (sFSkillController.xqg == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING) {
                    throw new acf("To start charging a skill you need a SkillChargingController, not a simple SkillController.");
                }
                return sFSkillController;
            }
        }
        throw new aci("SkillControllerName '" + string + "' is invalid.");
    }

    private void aaa(SFSkillController sFSkillController, Node node) {
        Node node2 = lrq.aad("SFStartControllerOperationName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFStartControllerOperationName' has invalid value.");
        }
        SFSkillController$ControllerOperationTypes sFSkillController$ControllerOperationTypes = SFSkillController$ControllerOperationTypes.getControllerOperationType(string);
        if (sFSkillController$ControllerOperationTypes == null) {
            throw new aci("StartControllerOperationName '" + string + "' is invalid.");
        }
        if (sFSkillController$ControllerOperationTypes == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL) {
            throw new acf("You can't stop the skill on start.");
        }
        node2 = lrq.aad("SFStopControllerOperationName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFStopControllerOperationName' has invalid value.");
        }
        SFSkillController$ControllerOperationTypes sFSkillController$ControllerOperationTypes2 = SFSkillController$ControllerOperationTypes.getControllerOperationType(string2);
        if (sFSkillController$ControllerOperationTypes2 == null) {
            throw new aci("StopControllerOperationName '" + string2 + "' is invalid.");
        }
        if (sFSkillController$ControllerOperationTypes2 == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING) {
            throw new acf("You can't start charging the skill on stop.");
        }
        switch (sFSkillController$ControllerOperationTypes) {
            case CONTROLLER_OPERATION_START_CHARGING: 
            case CONTROLLER_OPERATION_START_SKILL: {
                break;
            }
            default: {
                throw new acf("StartControllerOperationType is invalid.");
            }
        }
        switch (sFSkillController$ControllerOperationTypes2) {
            case CONTROLLER_OPERATION_START_SKILL: 
            case CONTROLLER_OPERATION_IGNORE: 
            case CONTROLLER_OPERATION_STOP_SKILL: {
                break;
            }
            default: {
                throw new acf("StopControllerOperationType is invalid.");
            }
        }
        sFSkillController.xqg = sFSkillController$ControllerOperationTypes;
        sFSkillController.xqh = sFSkillController$ControllerOperationTypes2;
    }

    private void aaa(dne dne2, Node node) {
        this.aaa((SFSkillController)dne2, node);
        Node node2 = lrq.aad("SFMinimumChargingProgress", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci("Node 'SFMinimumChargingProgress' has invalid value.");
        }
        node2 = lrq.aad("SFCancelChargingEnabled", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFAutoStartSkillOnChargingTimerTimeout", node);
        boolean bl2 = lrq.abf(node2);
        if (bl2 && dne2.xqh == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL) {
            throw new aci("AutoStartSkillOnChargingTimerTimeout can't be true when StopControllerOperationType is 'Start Skill'");
        }
        if (!bl2 && dne2.xqh != SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL) {
            throw new aci("AutoStartSkillOnChargingTimerTimeout can't be false when StopControllerOperationType is not 'Start Skill'");
        }
        node2 = lrq.aad("SFUseMovementSensor", node);
        boolean bl3 = lrq.abf(node2);
        if (bl3 && !bl) {
            throw new acf("CancelChargingEnabled must be true when UseMovementSensor is true.");
        }
        dne2.xql = f;
        dne2.xqm = bl;
        dne2.xqn = bl2;
        dne2.xcd = bl3;
    }

    protected final SFSkillTimer alx(Node node) {
        assert (node != null);
        Node node2 = lrq.aad("SFSkillTimerName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillTimerName' has invalid value.");
        }
        SFSkillTimer$SkillTimerTypes sFSkillTimer$SkillTimerTypes = SFSkillTimer$SkillTimerTypes.getSkillTimerType(string);
        if (sFSkillTimer$SkillTimerTypes == null) {
            throw new aci("SkillTimerName '" + string + "' is invalid.");
        }
        switch (sFSkillTimer$SkillTimerTypes) {
            case SKILLTIMER: {
                SFSkillTimer sFSkillTimer = new SFSkillTimer();
                this.aaa(node, sFSkillTimer);
                return sFSkillTimer;
            }
            case SKILLTIMER_ATTACK: {
                dnm dnm2 = new dnm();
                this.aaa(node, dnm2);
                return dnm2;
            }
            case SKILLTIMER_MULTI_ATTACK: {
                dnn dnn2 = new dnn();
                this.aaa(node, dnn2);
                return dnn2;
            }
            case SKILLTIMER_RESTART_BLOCKING: {
                dno dno2 = new dno();
                this.aaa(node, dno2);
                return dno2;
            }
        }
        throw new aci("SkillTimerName '" + string + "' is invalid.");
    }

    private void aaa(Node node, SFSkillTimer sFSkillTimer) {
        int n;
        SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes;
        Node node2;
        block23: {
            String string;
            block22: {
                node2 = lrq.aad("SFSkillPartName", node);
                string = lrq.aay(node2);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'SFSkillPartName' has invalid value.");
                }
                sFSkillConstants$SkillPartTypes = SFSkillConstants$SkillPartTypes.getSkillPartType(string);
                if (sFSkillConstants$SkillPartTypes == null) {
                    throw new aci("SkillPartName '" + string + "' is invalid.");
                }
                switch (sFSkillConstants$SkillPartTypes) {
                    case SKILLPART_CHARGING: 
                    case SKILLPART_ATTACK: 
                    case SKILLPART_PERFORMING: 
                    case SKILLPART_BLOCKING_RESTART: {
                        break;
                    }
                    default: {
                        throw new aci("SkillPartName '" + string + "' is invalid.");
                    }
                }
                if (sFSkillTimer instanceof dnm) {
                    if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) {
                        throw new aci("SkillTimerAttack should only be used for skillpart '" + String.valueOf((Object)SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) + "'");
                    }
                } else if (sFSkillConstants$SkillPartTypes == SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) {
                    throw new aci("Skilltimers for skillpart '" + String.valueOf((Object)SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK) + "' must be a SkillTimerAttack.");
                }
                if (sFSkillTimer instanceof dno) {
                    if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) {
                        throw new aci("SkillTimerRestartBlocking should only be used for skillpart '" + String.valueOf((Object)SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) + "'");
                    }
                } else if (sFSkillConstants$SkillPartTypes == SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) {
                    throw new aci("Skilltimers for skillpart '" + String.valueOf((Object)SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART) + "' must be a SkillTimerRestartBlocking.");
                }
                node2 = lrq.aad("SFTimerName", node);
                n = this.alr(node2);
                if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) break block22;
                switch (n) {
                    case 2: 
                    case 3: 
                    case 4: {
                        break block23;
                    }
                    default: {
                        throw new aci("TimerType is invalid for skillpart '" + string + "': " + n);
                    }
                }
            }
            switch (n) {
                case 1: 
                case 2: {
                    break;
                }
                default: {
                    throw new aci("TimerType is invalid for skillpart '" + string + "': " + n);
                }
            }
        }
        node2 = lrq.aad("SFGeneralSkillFunction", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFTimerLengthSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFTimerLengthSkillFunctionName' has invalid value.");
        }
        int n2 = SFSkillFunctionConstants.aqz(string);
        if (n2 <= 0) {
            throw new aci("TimerLengthSkillFunctionName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFRepeatCount", node);
        int n3 = lrq.abd(node2);
        if (n3 < 0) {
            throw new aci("Node 'SFRepeatCount' has invalid value.");
        }
        sFSkillTimer.cbm(n);
        sFSkillTimer.aal(sFSkillConstants$SkillPartTypes);
        sFSkillTimer.afg(bl);
        sFSkillTimer.cbn(n2);
        sFSkillTimer.cbo(n3);
    }

    private void aaa(Node node, dnm dnm2) {
        this.aaa(node, (SFSkillTimer)dnm2);
        Node node2 = lrq.aad("SFEnterStatePostAttack", node);
        boolean bl = lrq.abf(node2);
        dnm2.aru(bl);
    }

    private void aaa(Node node, dnn dnn2) {
        this.aaa(node, (dnm)dnn2);
        Node node2 = lrq.aad("SFTimerLengthAlternativeSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFTimerLengthAlternativeSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string);
        if (n <= 0) {
            throw new aci("TimerLengthAlternativeSkillFunctionName '" + string + "' is invalid.");
        }
        dnn2.cbp(n);
    }

    private void aaa(Node node, dno dno2) {
        this.aaa(node, (SFSkillTimer)dno2);
        Node node2 = lrq.aad("SFBlockingGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFBlockingGroupName' has invalid value.");
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(string);
        if (sFSkillConstants$BlockingGroupTypes == null) {
            throw new aci("BlockingGroupName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFBlockingGroupTimerSkillFunctionName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFBlockingGroupTimerSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string2);
        if (n <= 0) {
            throw new aci("BlockingGroupTimerSkillFunctionName '" + string2 + "' is invalid.");
        }
        dno2.xaw = sFSkillConstants$BlockingGroupTypes;
        dno2.xsj = n;
    }

    protected dmo aly(Node node) {
        assert (node != null);
        Node node2 = lrq.aad("SFPerformingObjectName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFPerformingObjectName' has invalid value.");
        }
        SFSkillConstants$PerformingObjectTypes sFSkillConstants$PerformingObjectTypes = SFSkillConstants$PerformingObjectTypes.getPerformingObjectType(string);
        if (sFSkillConstants$PerformingObjectTypes == null) {
            throw new aci("PerformingObjectName '" + string + "' is invalid.");
        }
        switch (sFSkillConstants$PerformingObjectTypes) {
            case PERFORMING_OBJECT_GET_UNSTUCK: {
                dmp dmp2 = new dmp();
                return dmp2;
            }
            case PERFORMING_OBJECT_MOVEMENT_CHECKING: {
                dmq dmq2 = new dmq();
                return dmq2;
            }
            case PERFORMING_OBJECT_MOVEMENT_XPGAIN: {
                dmr dmr2 = new dmr();
                this.aaa(node, dmr2);
                return dmr2;
            }
            case PERFORMING_OBJECT_PROGRESSBAR: {
                dms dms2 = new dms();
                this.aaa(node, dms2);
                return dms2;
            }
            case PERFORMING_OBJECT_RESTING: {
                dmt dmt2 = new dmt();
                return dmt2;
            }
            case PERFORMING_OBJECT_TELEPORTATION: {
                dmu dmu2 = new dmu();
                this.aaa(node, dmu2);
                return dmu2;
            }
            case PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION: {
                dmw dmw2 = new dmw();
                return dmw2;
            }
            case PERFORMING_OBJECT_XPGAIN_TIMED: {
                dmx dmx2 = new dmx();
                this.aaa(node, dmx2);
                return dmx2;
            }
        }
        throw new aci("PerformingObjectName '" + string + "' is invalid.");
    }

    private void aaa(Node node, dmr dmr2) {
        Node node2 = lrq.aad("SFBoostSkillName", node);
        int n = lyt.alm(node2);
        if (n <= 0) {
            throw new aci("Node 'SFBoostSkillName' has invalid value.");
        }
        dmr2.bzd(n);
    }

    private void aaa(Node node, dms dms2) {
        Node node2 = lrq.aad("SFProgressName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFProgressName' has invalid value.");
        }
        SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes = SFSkillConstants$ProgressTypes.getProgressType(string);
        if (sFSkillConstants$ProgressTypes == null) {
            throw new aci("ProgressName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFGeneralSkillFunction", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFSkillFunctionName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string2);
        if (n <= 0) {
            throw new aci("SkillFunctionName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aad("SFShowCancelButton", node);
        boolean bl2 = lrq.abf(node2);
        dms2.aab(sFSkillConstants$ProgressTypes);
        dms2.afg(bl);
        dms2.anl(n);
        dms2.arr(bl2);
    }

    private void aaa(Node node, dmu dmu2) {
        Node node2 = lrq.aad("SFTeleportToSpawnPosition", node);
        boolean bl = lrq.abf(node2);
        dmu2.ars(bl);
        node2 = lrq.aaa("SFTeleportToCapitalCity", node);
        if (node2 == null) {
            return;
        }
        boolean bl2 = lrq.abf(node2);
        dmu2.art(bl2);
    }

    private void aaa(Node node, dmx dmx2) {
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyt.alm(node2);
        if (n <= 0) {
            throw new aci("Node 'SFSkillName' has invalid value.");
        }
        dmx2.aep(n);
    }

    protected float aag(String string, Node node) {
        String string2 = this.aai(string, node);
        if (string2 != null) {
            return new Float(string2).floatValue();
        }
        return -1.0f;
    }

    protected String aaj(String string, Node node) {
        return this.aai(string, node);
    }

    protected String aai(String string, Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(string);
        if (node2 != null) {
            return node2.getNodeValue();
        }
        return null;
    }
}

