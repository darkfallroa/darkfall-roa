// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ModificationTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lyg {
    private boolean bigv = false;
    private lwx bhrq = new lwx();
    private static SFListItemTree caw = SFGamelogicInfo.sbv();
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public lyg(boolean bl) {
        this.bigv = bl;
    }

    public axn ajg(Node node) {
        if (node == null) {
            throw new ach("Constraint node is null.");
        }
        Node node2 = lrq.aaa("SFConstraintName", node);
        if (node2 == null) {
            throw new acm("Node 'SFConstraintName' was not found.");
        }
        SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes = null;
        axn axn2 = null;
        try {
            sFConstraintConstants$ConstraintTypes = this.akx(node2);
            switch (sFConstraintConstants$ConstraintTypes) {
                case ALIGNMENT_CONSTRAINT: {
                    axn2 = this.ajh(node);
                    break;
                }
                case ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT: {
                    axn2 = this.aji(node);
                    break;
                }
                case ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT: {
                    axn2 = this.ajj(node);
                    break;
                }
                case ATTRIBUTE_MODIFICATION_CONSTRAINT: {
                    axn2 = this.ajk(node);
                    break;
                }
                case ATTRIBUTE_MOVEMENT_CONSTRAINT: {
                    axn2 = this.ajl(node);
                    break;
                }
                case ATTRIBUTE_PERFORMING_CONSTRAINT: {
                    axn2 = this.ajm(node);
                    break;
                }
                case ATTRIBUTE_VALUE_CONSTRAINT: {
                    axn2 = this.ajn(node);
                    break;
                }
                case CONQUEST_CONSTRAINT: {
                    axn2 = this.ajo(node);
                    break;
                }
                case CRAFTING_INGREDIENT_CONSTRAINT: {
                    axn2 = this.ajp(node);
                    break;
                }
                case CRAFTING_REQUIREMENT_CONSTRAINT: {
                    axn2 = this.ajq(node);
                    break;
                }
                case DISTANCE_TO_POSITION_CONSTRAINT: {
                    axn2 = this.ajr(node);
                    break;
                }
                case DISTANCE_TO_INITIAL_POSITION_CONSTRAINT: {
                    axn2 = this.ajs(node);
                    break;
                }
                case DISTANCE_TO_WORKSTATION_CONSTRAINT: {
                    axn2 = this.ajt(node);
                    break;
                }
                case EFFECT_EVENT_CONSTRAINT: {
                    axn2 = this.aju(node);
                    break;
                }
                case ENCHANTING_INGREDIENT_CONSTRAINT: {
                    axn2 = this.ajv(node);
                    break;
                }
                case EVENT_CONSTRAINT: {
                    axn2 = this.ajw(node);
                    break;
                }
                case HOUSE_CONSTRAINT: {
                    axn2 = this.ajx(node);
                    break;
                }
                case INVENTORY_ITEM_CONSTRAINT: {
                    axn2 = this.ajy(node);
                    break;
                }
                case INVENTORY_ITEM_IN_LAYER_CONSTRAINT: {
                    axn2 = this.ajz(node);
                    break;
                }
                case INVENTORY_WEIGHT_CONSTRAINT: {
                    axn2 = this.aka(node);
                    break;
                }
                case OBJECT_STATE_MULTI_VALUE_CONSTRAINT: {
                    axn2 = this.akb(node);
                    break;
                }
                case OBJECT_STATE_SENSOR_CONSTRAINT: {
                    axn2 = this.akd(node);
                    break;
                }
                case OBJECT_STATE_VALUE_CONSTRAINT: {
                    axn2 = this.akc(node);
                    break;
                }
                case OBJECT_VELOCITY_CONSTRAINT: {
                    axn2 = this.ake(node);
                    break;
                }
                case PERFORMING_TIMER_CONSTRAINT: {
                    axn2 = this.akf(node);
                    break;
                }
                case RESOURCE_COMBINATION_QUANTITY_CONSTRAINT: {
                    axn2 = this.akg(node);
                    break;
                }
                case RESOURCE_FUNCTION_QUANTITY_CONSTRAINT: {
                    axn2 = this.akh(node);
                    break;
                }
                case RESOURCE_QUANTITY_CONSTRAINT: {
                    axn2 = this.aki(node);
                    break;
                }
                case SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT: {
                    axn2 = this.akj(node);
                    break;
                }
                case SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT: {
                    axn2 = this.akk(node);
                    break;
                }
                case SKILL_LEVEL_VALUE_CONSTRAINT: {
                    axn2 = this.akl(node);
                    break;
                }
                case SKILL_START_CONSTRAINT: {
                    axn2 = this.akm(node);
                    break;
                }
                case SPECIAL_CHECK_CONSTRAINT: {
                    axn2 = this.akn(node);
                    break;
                }
                case STAMINA_CONSUME_PERFORMING_CONSTRAINT: {
                    axn2 = this.ako(node);
                    break;
                }
                case TARGETING_CONSTRAINT: {
                    axn2 = this.akr(node);
                    break;
                }
                case TARGETING_DISTANCE_CONSTRAINT: {
                    axn2 = this.aks(node);
                    break;
                }
                case TRADE_ROUTE_CONSTRAINT: {
                    axn2 = this.akp(node);
                    break;
                }
                case CARRYING_OBELISK_CONSTRAINT: {
                    axn2 = this.akq(node);
                    break;
                }
                case UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT: {
                    axn2 = this.akt(node);
                    break;
                }
                case UNSPAWNABLE_SENSOR_CONSTRAINT: {
                    axn2 = this.aku(node);
                    break;
                }
                case WATER_CONTACT_MODE_CONSTRAINT: {
                    axn2 = this.akv(node);
                    break;
                }
                case TIME_AFTER_LAST_SUCCESS: {
                    axn2 = this.akw(node);
                    break;
                }
                default: {
                    nhv.aav(5, "SFConstraintParser", "parseSFConstraintNode() Unhandled ConstraintType found: " + String.valueOf((Object)sFConstraintConstants$ConstraintTypes));
                    nhv.aav(5, "SFConstraintParser", "parseSFConstraintNode() Missing case in SFConstraintParser!");
                    throw new acn("ConstraintType=" + String.valueOf((Object)sFConstraintConstants$ConstraintTypes) + " is invalid.");
                }
            }
        }
        catch (acf acf2) {
            if (sFConstraintConstants$ConstraintTypes == null) {
                throw new acf("Parsing of node for constraint failed.", acf2);
            }
            throw new acf("Parsing of node for constraint '" + sFConstraintConstants$ConstraintTypes.name() + "' failed.", acf2);
        }
        return axn2;
    }

    private void aaa(Node node, axn axn2) {
        Node node2 = lrq.aad("SFCheckName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFCheckName' has invalid value.");
        }
        SFConstraintConstants$CheckTypes sFConstraintConstants$CheckTypes = SFConstraintConstants$CheckTypes.getCheckType(string);
        if (sFConstraintConstants$CheckTypes == null) {
            throw new aci("CheckName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFInvertCheck", node);
        boolean bl = lrq.abf(node2);
        if (bl && !SFConstraintConstants$ConstraintTypes.isSupportInvertingCheck(axn2.cej())) {
            throw new aci("Constraint '" + String.valueOf((Object)axn2.cej()) + "' does not support inverting the check.");
        }
        axn2.aaa(sFConstraintConstants$CheckTypes);
        axn2.afi(bl);
    }

    private axc ajh(Node node) {
        axc axc2 = new axc();
        this.aaa(node, axc2);
        Node node2 = lrq.aad("SFRequiredAlignment", node);
        int n = lrq.abd(node2);
        if (n > 1000) {
            throw new aci("Node 'SFRequiredAlignment' has too high value.");
        }
        if (n < -1000) {
            throw new aci("Node 'SFRequiredAlignment' has too low value.");
        }
        node2 = lrq.aad("SFOperatorName", node);
        int n2 = this.aky(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFOperatorName' has invalid value.");
        }
        axc2.ang(n);
        axc2.anh(n2);
        return axc2;
    }

    private axd aji(Node node) {
        axd axd2 = new axd();
        this.aaa(node, axd2);
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.bhrq.ahl(node2);
        if (n <= 0) {
            throw new aci("Node 'SFAttributeName' has invalid value: " + n);
        }
        node2 = lrq.aad("SFRequiredAttributeValue", node);
        boolean bl = lrq.abf(node2);
        axd2.ani(n);
        axd2.aff(bl);
        return axd2;
    }

    private void aaa(Node node, axe axe2) {
        this.aaa(node, (axn)axe2);
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.bhrq.ahl(node2);
        if (n <= 0) {
            throw new aci("Node 'SFAttributeName' has invalid value: " + n);
        }
        node2 = lrq.aad("SFOperatorName", node);
        int n2 = this.aky(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFOperatorName' has invalid value");
        }
        node2 = lrq.aad("SFCreateSkillConsume", node);
        boolean bl = lrq.abf(node2);
        axe2.anj(n);
        axe2.ank(n2);
        if (bl && this.bigv) {
            dmj dmj2 = new dmj();
            axe2.aaa(dmj2);
        }
    }

    private axf ajj(Node node) {
        axf axf2 = new axf();
        this.aaa(node, axf2);
        return axf2;
    }

    private void aaa(Node node, axf axf2) {
        this.aaa(node, (axe)axf2);
        Node node2 = lrq.aad("SFGeneralSkillFunction", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string);
        if (n <= 0) {
            throw new aci("SkillFunctionName '" + string + "' is invalid.");
        }
        axf2.afg(bl);
        axf2.anl(n);
    }

    private axg ajk(Node node) {
        axg axg2 = new axg();
        this.aaa(node, axg2);
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.bhrq.ahl(node2);
        if (n <= 0) {
            throw new aci("Node 'SFAttributeName' has invalid value: " + n);
        }
        node2 = lrq.aad("SFModificationName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModificationName' has invalid value.");
        }
        SFConstraintConstants$ModificationTypes sFConstraintConstants$ModificationTypes = SFConstraintConstants$ModificationTypes.getModificationType(string);
        if (sFConstraintConstants$ModificationTypes == null) {
            throw new aci("ModificationName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFMaxValue", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("Node 'SFMaxValue' has invalid value.");
        }
        node2 = lrq.aad("SFMinValue", node);
        float f2 = lrq.aba(node2);
        if (f2 <= 0.0f) {
            throw new aci("Node 'SFMinValue' has invalid value.");
        }
        axg2.ani(n);
        axg2.aaa(sFConstraintConstants$ModificationTypes);
        axg2.aby(f);
        axg2.abz(f2);
        return axg2;
    }

    private axi ajl(Node node) {
        axi axi2 = new axi();
        this.aaa(node, axi2);
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.bhrq.ahl(node2);
        if (n <= 0) {
            throw new aci("Node 'SFAttributeName' has invalid value: " + n);
        }
        node2 = lrq.aad("SFLargeSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFLargeSkillFunctionName' has invalid value.");
        }
        int n2 = SFSkillFunctionConstants.aqz(string);
        if (n2 <= 0) {
            throw new aci("LargeSkillFunctionName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFSmallSkillFunctionName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFSmallSkillFunctionName' has invalid value.");
        }
        int n3 = SFSkillFunctionConstants.aqz(string2);
        if (n3 <= 0) {
            throw new aci("SmallSkillFunctionName '" + string2 + "' is invalid.");
        }
        axi2.ani(n);
        axi2.anm(n2);
        axi2.ann(n3);
        return axi2;
    }

    private axj ajm(Node node) {
        axj axj2 = new axj();
        this.aaa(node, axj2);
        Node node2 = lrq.aad("SFInactivateRegeneration", node);
        boolean bl = lrq.abf(node2);
        axj2.afh(bl);
        return axj2;
    }

    private axk ajn(Node node) {
        axk axk2 = new axk();
        this.aaa(node, axk2);
        Node node2 = lrq.aad("SFLimitValue", node);
        axk2.aca(lrq.aba(node2));
        return axk2;
    }

    private axm ajo(Node node) {
        axm axm2 = new axm();
        this.aaa(node, axm2);
        return axm2;
    }

    private axq ajp(Node node) {
        axq axq2 = new axq();
        this.aaa(node, axq2);
        return axq2;
    }

    private axr ajq(Node node) {
        axr axr2 = new axr();
        this.aaa(node, axr2);
        return axr2;
    }

    private void aaa(Node node, axs axs2) {
        this.aaa(node, (axn)axs2);
        Node node2 = lrq.aad("SFMaxDistance", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("Node 'SFMaxDistance' has invalid value.");
        }
        node2 = lrq.aad("SFMinDistance", node);
        float f2 = lrq.aba(node2);
        if (f2 < 0.0f) {
            throw new aci("Node 'SFMinDistance' has invalid value.");
        }
        if (f < f2) {
            throw new aci("MaxDistance < MinDistance.");
        }
        axs2.setMaxDistance(f);
        axs2.acb(f2);
    }

    private axu ajr(Node node) {
        axu axu2 = new axu();
        this.aaa(node, axu2);
        return axu2;
    }

    private axt ajs(Node node) {
        axt axt2 = new axt();
        this.aaa(node, axt2);
        return axt2;
    }

    private axv ajt(Node node) {
        axv axv2 = new axv();
        this.aaa(node, axv2);
        Node node2 = lrq.aad("SFCraftingWorkStation", node);
        boolean bl = lrq.abf(node2);
        axv2.afj(bl);
        return axv2;
    }

    private axw aju(Node node) {
        axw axw2 = new axw();
        this.aaa(node, axw2);
        return axw2;
    }

    private void aaa(Node node, axw axw2) {
        this.aaa(node, (axy)axw2);
        Node node2 = lrq.aad("SFEffectName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFEffectName' has invalid value.");
        }
        int n = caw.arm(string);
        if (n <= 0) {
            throw new aci("EffectName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFOperatorName", node);
        int n2 = this.aky(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFOperatorName' has invalid value");
        }
        node2 = lrq.aad("SFMagnitude", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("Node 'SFMagnitude' has invalid value");
        }
        axw2.ans(n);
        axw2.anh(n2);
        axw2.acc(f);
    }

    private axx ajv(Node node) {
        axx axx2 = new axx();
        this.aaa(node, axx2);
        return axx2;
    }

    private axy ajw(Node node) {
        axy axy2 = new axy();
        this.aaa(node, axy2);
        return axy2;
    }

    private void aaa(Node node, axy axy2) {
        this.aaa(node, (axn)axy2);
        Node node2 = lrq.aad("SFEventName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFEventName' has invalid value.");
        }
        int n = bsf.akl(string);
        if (n <= 0) {
            throw new aci("EventName '" + string + "' is invalid.");
        }
        axy2.ant(n);
    }

    private axz ajx(Node node) {
        axz axz2 = new axz();
        this.aaa(node, axz2);
        return axz2;
    }

    private aya ajy(Node node) {
        aya aya2 = new aya();
        this.aaa(node, aya2);
        return aya2;
    }

    private ayb ajz(Node node) {
        ayb ayb2 = new ayb();
        this.aaa(node, ayb2);
        Node node2 = lrq.aad("SFLayerName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFLayerName' has invalid value.");
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.findLayerType(string);
        if (sFPaperdollConstants$LayerTypes == null) {
            throw new aci("LayerName '" + string + "' is invalid.");
        }
        ayb2.aac(sFPaperdollConstants$LayerTypes);
        return ayb2;
    }

    private ayc aka(Node node) {
        ayc ayc2 = new ayc();
        this.aaa(node, ayc2);
        return ayc2;
    }

    private void aaa(Node node, ayd ayd2) {
        this.aaa(node, (axn)ayd2);
        Node node2 = lrq.aad("SFModeName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeName' has invalid value.");
        }
        int n = SFObjectStateConstants.ann(string);
        if (n <= 0) {
            throw new aci("ModeName '" + string + "' is invalid.");
        }
        ayd2.anu(n);
    }

    private aye akb(Node node) {
        aye aye2 = new aye();
        this.aaa(node, aye2);
        Node node2 = lrq.aad("SFModeValueName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeValueName' has invalid value.");
        }
        int n = SFObjectStateConstants.aaj(aye2.cfp(), string);
        if (n <= 0) {
            throw new aci("ModeValueName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFModeValueName2", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFModeValueName2' has invalid value.");
        }
        int n2 = SFObjectStateConstants.aaj(aye2.cfp(), string2);
        if (n2 <= 0) {
            throw new aci("ModeValueName2 '" + string2 + "' is invalid.");
        }
        aye2.aak(new int[]{n, n2});
        return aye2;
    }

    private ayg akc(Node node) {
        ayg ayg2 = new ayg();
        this.aaa(node, ayg2);
        Node node2 = lrq.aad("SFModeValueName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeValueName' has invalid value.");
        }
        int n = SFObjectStateConstants.aaj(ayg2.cfp(), string);
        if (n <= 0) {
            throw new aci("ModeValueName '" + string + "' is invalid.");
        }
        ayg2.any(n);
        return ayg2;
    }

    private void aaa(Node node, ayq ayq2) {
        this.aaa(node, (axn)ayq2);
        Node node2 = lrq.aad("SFSensorName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSensorName' has invalid value.");
        }
        SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes = SFSensorConstants$SensorTypes.getSensorType(string);
        if (sFSensorConstants$SensorTypes == null) {
            throw new aci("SensorName '" + string + "' is invalid.");
        }
        ayq2.aaa(sFSensorConstants$SensorTypes);
    }

    private ayf akd(Node node) {
        ayf ayf2 = new ayf();
        this.aaa(node, ayf2);
        int n = SFSensorConstants$SensorTypes.getModeType(ayf2.cgn());
        if (n <= 0) {
            throw new aci("ModeType is invalid for sensorname '" + ayf2.cgn().name() + "'");
        }
        Node node2 = lrq.aad("SFModeValueName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeValueName' has invalid value.");
        }
        int n2 = SFObjectStateConstants.aaj(n, string);
        if (n2 <= 0) {
            throw new aci("ModeValueName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFTriggerOnChangeFromModeValue", node);
        boolean bl = lrq.abf(node2);
        ayf2.any(n2);
        ayf2.afk(bl);
        return ayf2;
    }

    private ayh ake(Node node) {
        ayh ayh2 = new ayh();
        this.aaa(node, ayh2);
        Node node2 = lrq.aad("SFVelocity", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci("Node 'SFVelocity' has invalid value.");
        }
        ayh2.setVelocity(f);
        return ayh2;
    }

    private ayi akf(Node node) {
        ayi ayi2 = new ayi();
        this.aaa(node, ayi2);
        Node node2 = lrq.aad("SFGeneralSkillFunction", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFTimerLengthSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string);
        if (n <= 0) {
            throw new aci("SkillFunctionName '" + string + "' is invalid.");
        }
        ayi2.afg(bl);
        ayi2.anl(n);
        return ayi2;
    }

    private void aaa(Node node, ayj ayj2) {
        this.aaa(node, (axn)ayj2);
        int[] nArray = new int[2];
        Node node2 = lrq.aad("SFResourceName", node);
        nArray[0] = lxn.aix(node2);
        if (nArray[0] <= 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        node2 = lrq.aad("SFResourceName2", node);
        nArray[1] = lxn.aix(node2);
        if (nArray[1] <= 0) {
            throw new aci("Node 'SFResourceName2' has invalid value.");
        }
        node2 = lrq.aad("SFItemStateName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFItemStateName' has invalid value.");
        }
        SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes = SFInventoryConstants$ItemStateTypes.getItemStateType(string);
        if (sFInventoryConstants$ItemStateTypes == null) {
            throw new aci("ItemStateName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFLockConfigName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFLockConfigName' has invalid value.");
        }
        SFConstraintConstants$LockConfigTypes sFConstraintConstants$LockConfigTypes = SFConstraintConstants$LockConfigTypes.getLockConfigType(string2);
        if (sFConstraintConstants$LockConfigTypes == null) {
            throw new aci("LockConfigName '" + string2 + "' is invalid.");
        }
        ayj2.aal(nArray);
        ayj2.aaa(sFInventoryConstants$ItemStateTypes);
        ayj2.aaa(sFConstraintConstants$LockConfigTypes);
        if (this.bigv && sFConstraintConstants$LockConfigTypes == SFConstraintConstants$LockConfigTypes.LOCK_ITEMS_FOR_CONSUME) {
            if (!ayj2.ces()) {
                throw new acf("Constraint should have a consume but is not checking in performing state.");
            }
            dmz dmz2 = new dmz();
            ayj2.aaa(dmz2);
        }
    }

    private ayl akg(Node node) {
        ayl ayl2 = new ayl();
        this.aaa(node, ayl2);
        Node node2 = lrq.aad("SFQuantity", node);
        int n = (int)lrq.aba(node2);
        if (n < 0) {
            throw new aci("Node 'SFQuantity' has invalid value.");
        }
        if (ayl2.cfv() == SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED && (float)n != 1.0f) {
            throw new acf("ItemStateType=" + String.valueOf((Object)ayl2.cfv()) + " but required quantity is invalid: " + n);
        }
        ayl2.akx(n);
        return ayl2;
    }

    private void aaa(Node node, aym aym2) {
        this.aaa(node, (axn)aym2);
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        node2 = lrq.aad("SFItemStateName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFItemStateName' has invalid value.");
        }
        SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes = SFInventoryConstants$ItemStateTypes.getItemStateType(string);
        if (sFInventoryConstants$ItemStateTypes == null) {
            throw new aci("ItemStateName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFLockConfigName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFLockConfigName' has invalid value.");
        }
        SFConstraintConstants$LockConfigTypes sFConstraintConstants$LockConfigTypes = SFConstraintConstants$LockConfigTypes.getLockConfigType(string2);
        if (sFConstraintConstants$LockConfigTypes == null) {
            throw new aci("LockConfigName '" + string2 + "' is invalid.");
        }
        aym2.aob(n);
        aym2.aab(sFInventoryConstants$ItemStateTypes);
        aym2.aab(sFConstraintConstants$LockConfigTypes);
        if (this.bigv && sFConstraintConstants$LockConfigTypes == SFConstraintConstants$LockConfigTypes.LOCK_ITEMS_FOR_CONSUME) {
            if (!aym2.ces()) {
                throw new acf("Constraint should have a consume but is not checking in performing state.");
            }
            dna dna2 = new dna();
            aym2.aaa(dna2);
        }
    }

    private ayo akh(Node node) {
        ayo ayo2 = new ayo();
        this.aaa(node, ayo2);
        Node node2 = lrq.aad("SFGeneralSkillFunction", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string);
        if (n <= 0) {
            throw new aci("SkillFunctionName '" + string + "' is invalid.");
        }
        ayo2.afg(bl);
        ayo2.anl(n);
        return ayo2;
    }

    private ayp aki(Node node) {
        ayp ayp2 = new ayp();
        this.aaa(node, ayp2);
        Node node2 = lrq.aad("SFQuantity", node);
        int n = (int)lrq.aba(node2);
        if (n < 0) {
            throw new aci("Node 'SFQuantity' has invalid value.");
        }
        if (ayp2.cge() == SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED && (float)n != 1.0f) {
            throw new acf("ItemStateType=" + String.valueOf((Object)ayp2.cge()) + " but required quantity is invalid: " + n);
        }
        ayp2.akx(n);
        return ayp2;
    }

    private ayt akj(Node node) {
        ayt ayt2 = new ayt();
        this.aaa(node, ayt2);
        Node node2 = lrq.aad("SFSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string);
        if (n <= 0) {
            throw new aci("SkillFunctionName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFSkillName", node);
        int n2 = lyt.alm(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFSkillName' has invalid value.");
        }
        ayt2.anl(n);
        ayt2.aep(n2);
        return ayt2;
    }

    private void aaa(Node node, ayu ayu2) {
        this.aaa(node, (axn)ayu2);
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyt.alm(node2);
        if (n <= 0) {
            throw new aci("Node 'SFSkillName' has invalid value.");
        }
        node2 = lrq.aad("SFOperatorName", node);
        int n2 = this.aky(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFOperatorName' has invalid value.");
        }
        ayu2.aoc(n);
        ayu2.aod(n2);
    }

    private ayv akk(Node node) {
        ayv ayv2 = new ayv();
        this.aaa(node, ayv2);
        Node node2 = lrq.aad("SFGeneralSkillFunction", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFSkillFunctionName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n = SFSkillFunctionConstants.aqz(string);
        if (n <= 0) {
            throw new aci("SkillFunctionName '" + string + "' is invalid.");
        }
        ayv2.afg(bl);
        ayv2.anl(n);
        return ayv2;
    }

    private ayw akl(Node node) {
        ayw ayw2 = new ayw();
        this.aaa(node, ayw2);
        Node node2 = lrq.aad("SFLimitValue", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("Node 'SFLimitValue' has invalid value.");
        }
        ayw2.aca(f);
        return ayw2;
    }

    private ayx akm(Node node) {
        ayx ayx2 = new ayx();
        this.aaa(node, ayx2);
        return ayx2;
    }

    private aza akn(Node node) {
        aza aza2 = new aza();
        this.aaa(node, aza2);
        return aza2;
    }

    private azb ako(Node node) {
        azb azb2 = new azb();
        this.aaa(node, azb2);
        return azb2;
    }

    private azg akp(Node node) {
        azg azg2 = new azg();
        this.aaa(node, azg2);
        return azg2;
    }

    private axl akq(Node node) {
        axl axl2 = new axl();
        this.aaa(node, axl2);
        return axl2;
    }

    private azc akr(Node node) {
        azc azc2 = new azc();
        this.aaa(node, azc2);
        Node node2 = lrq.aad("SFTargetGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFTargetGroupName' has invalid value.");
        }
        int n = dho.are(string);
        if (n < 0) {
            throw new aci("TargetGroupName '" + string + "' is invalid.");
        }
        azc2.aoe(n);
        return azc2;
    }

    private azd aks(Node node) {
        azd azd2 = new azd();
        this.aaa(node, azd2);
        Node node2 = lrq.aad("SFTargetGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFTargetGroupName' has invalid value.");
        }
        int n = dho.are(string);
        if (n < 0) {
            throw new aci("TargetGroupName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFMaxDistance", node);
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            throw new aci("Node 'SFMaxDistance' has invalid value.");
        }
        azd2.aoe(n);
        azd2.setMaxDistance(f);
        return azd2;
    }

    private azh akt(Node node) {
        azh azh2 = new azh();
        this.aaa(node, azh2);
        return azh2;
    }

    private azi aku(Node node) {
        azi azi2 = new azi();
        this.aaa(node, azi2);
        return azi2;
    }

    private azj akv(Node node) {
        azj azj2 = new azj();
        this.aaa(node, azj2);
        return azj2;
    }

    private azf akw(Node node) {
        azf azf2 = new azf();
        this.aaa(node, azf2);
        Node node2 = lrq.aad("SFMinValue", node);
        float f = lrq.aba(node2);
        azf2.ace(f);
        return azf2;
    }

    private SFConstraintConstants$ConstraintTypes akx(Node node) {
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes = SFConstraintConstants$ConstraintTypes.getConstraintType(string);
        if (sFConstraintConstants$ConstraintTypes == null) {
            throw new aci("ConstraintName '" + string + "' is invalid.");
        }
        return sFConstraintConstants$ConstraintTypes;
    }

    private int aky(Node node) {
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n = SFConstraintConstants.afb(string);
        if (n <= 0) {
            throw new aci("OperatorName '" + string + "' is invalid.");
        }
        return n;
    }
}

