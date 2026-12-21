// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ModificationTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;

public class chk {
    private boolean blh = false;
    private kkn sh = new kkn();
    private static dux si = hsj.bvG();
    private static dux ResourceTree = hsj.bvJ();

    public chk(boolean bl2) {
        this.blh = bl2;
    }

    public lfn Q(Node node) {
        if (node == null) {
            throw new cml("Constraint node is null.");
        }
        Node node2 = jqv.f("SFConstraintName", node);
        if (node2 == null) {
            throw new ely("Node 'SFConstraintName' was not found.");
        }
        SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes = null;
        lfn lfn2 = null;
        try {
            sFConstraintConstants$ConstraintTypes = this.aF(node2);
            switch (sFConstraintConstants$ConstraintTypes) {
                case ALIGNMENT_CONSTRAINT: {
                    lfn2 = this.R(node);
                    break;
                }
                case ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT: {
                    lfn2 = this.S(node);
                    break;
                }
                case ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT: {
                    lfn2 = this.T(node);
                    break;
                }
                case ATTRIBUTE_MODIFICATION_CONSTRAINT: {
                    lfn2 = this.U(node);
                    break;
                }
                case ATTRIBUTE_MOVEMENT_CONSTRAINT: {
                    lfn2 = this.V(node);
                    break;
                }
                case ATTRIBUTE_PERFORMING_CONSTRAINT: {
                    lfn2 = this.W(node);
                    break;
                }
                case ATTRIBUTE_VALUE_CONSTRAINT: {
                    lfn2 = this.X(node);
                    break;
                }
                case CONQUEST_CONSTRAINT: {
                    lfn2 = this.Y(node);
                    break;
                }
                case CRAFTING_INGREDIENT_CONSTRAINT: {
                    lfn2 = this.Z(node);
                    break;
                }
                case CRAFTING_REQUIREMENT_CONSTRAINT: {
                    lfn2 = this.aa(node);
                    break;
                }
                case DISTANCE_TO_POSITION_CONSTRAINT: {
                    lfn2 = this.ab(node);
                    break;
                }
                case DISTANCE_TO_INITIAL_POSITION_CONSTRAINT: {
                    lfn2 = this.ac(node);
                    break;
                }
                case DISTANCE_TO_WORKSTATION_CONSTRAINT: {
                    lfn2 = this.ad(node);
                    break;
                }
                case EFFECT_EVENT_CONSTRAINT: {
                    lfn2 = this.ae(node);
                    break;
                }
                case ENCHANTING_INGREDIENT_CONSTRAINT: {
                    lfn2 = this.af(node);
                    break;
                }
                case EVENT_CONSTRAINT: {
                    lfn2 = this.ag(node);
                    break;
                }
                case HOUSE_CONSTRAINT: {
                    lfn2 = this.ah(node);
                    break;
                }
                case INVENTORY_ITEM_CONSTRAINT: {
                    lfn2 = this.ai(node);
                    break;
                }
                case INVENTORY_ITEM_IN_LAYER_CONSTRAINT: {
                    lfn2 = this.aj(node);
                    break;
                }
                case INVENTORY_WEIGHT_CONSTRAINT: {
                    lfn2 = this.ak(node);
                    break;
                }
                case OBJECT_STATE_MULTI_VALUE_CONSTRAINT: {
                    lfn2 = this.al(node);
                    break;
                }
                case OBJECT_STATE_SENSOR_CONSTRAINT: {
                    lfn2 = this.an(node);
                    break;
                }
                case OBJECT_STATE_VALUE_CONSTRAINT: {
                    lfn2 = this.am(node);
                    break;
                }
                case OBJECT_VELOCITY_CONSTRAINT: {
                    lfn2 = this.ao(node);
                    break;
                }
                case PERFORMING_TIMER_CONSTRAINT: {
                    lfn2 = this.ap(node);
                    break;
                }
                case RESOURCE_COMBINATION_QUANTITY_CONSTRAINT: {
                    lfn2 = this.aq(node);
                    break;
                }
                case RESOURCE_FUNCTION_QUANTITY_CONSTRAINT: {
                    lfn2 = this.ar(node);
                    break;
                }
                case RESOURCE_QUANTITY_CONSTRAINT: {
                    lfn2 = this.as(node);
                    break;
                }
                case SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT: {
                    lfn2 = this.at(node);
                    break;
                }
                case SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT: {
                    lfn2 = this.au(node);
                    break;
                }
                case SKILL_LEVEL_VALUE_CONSTRAINT: {
                    lfn2 = this.av(node);
                    break;
                }
                case SKILL_START_CONSTRAINT: {
                    lfn2 = this.aw(node);
                    break;
                }
                case SPECIAL_CHECK_CONSTRAINT: {
                    lfn2 = this.ax(node);
                    break;
                }
                case STAMINA_CONSUME_PERFORMING_CONSTRAINT: {
                    lfn2 = this.ay(node);
                    break;
                }
                case TARGETING_CONSTRAINT: {
                    lfn2 = this.aA(node);
                    break;
                }
                case TARGETING_DISTANCE_CONSTRAINT: {
                    lfn2 = this.aB(node);
                    break;
                }
                case TRADE_ROUTE_CONSTRAINT: {
                    lfn2 = this.az(node);
                    break;
                }
                case UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT: {
                    lfn2 = this.aC(node);
                    break;
                }
                case UNSPAWNABLE_SENSOR_CONSTRAINT: {
                    lfn2 = this.aD(node);
                    break;
                }
                case WATER_CONTACT_MODE_CONSTRAINT: {
                    lfn2 = this.aE(node);
                    break;
                }
                case TIME_AFTER_LAST_SUCCESS: {
                    lfn2 = this.eY(node);
                    break;
                }
                default: {
                    dkh.c(5, "SFConstraintParser", "parseSFConstraintNode() Unhandled ConstraintType found: " + (Object)((Object)sFConstraintConstants$ConstraintTypes));
                    dkh.c(5, "SFConstraintParser", "parseSFConstraintNode() Missing case in SFConstraintParser!");
                    throw new kfc("ConstraintType=" + (Object)((Object)sFConstraintConstants$ConstraintTypes) + " is invalid.");
                }
            }
        }
        catch (iyg iyg2) {
            if (sFConstraintConstants$ConstraintTypes == null) {
                throw new iyg("Parsing of node for constraint failed.", iyg2);
            }
            throw new iyg("Parsing of node for constraint '" + sFConstraintConstants$ConstraintTypes.name() + "' failed.", iyg2);
        }
        return lfn2;
    }

    private void a(Node node, lfn lfn2) {
        Node node2 = jqv.i("SFCheckName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFCheckName' has invalid value.");
        }
        SFConstraintConstants$CheckTypes sFConstraintConstants$CheckTypes = SFConstraintConstants$CheckTypes.getCheckType(string);
        if (sFConstraintConstants$CheckTypes == null) {
            throw new fwd("CheckName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFInvertCheck", node);
        boolean bl2 = jqv.dQ(node2);
        if (bl2 && !SFConstraintConstants$ConstraintTypes.isSupportInvertingCheck(lfn2.ckS())) {
            throw new fwd("Constraint '" + (Object)((Object)lfn2.ckS()) + "' does not support inverting the check.");
        }
        lfn2.a(sFConstraintConstants$CheckTypes);
        lfn2.oE(bl2);
    }

    private z R(Node node) {
        z z2 = new z();
        this.a(node, z2);
        Node node2 = jqv.i("SFRequiredAlignment", node);
        int n2 = jqv.dO(node2);
        if (n2 > 10) {
            throw new fwd("Node 'SFRequiredAlignment' has too high value.");
        }
        if (n2 < -100) {
            throw new fwd("Node 'SFRequiredAlignment' has too low value.");
        }
        node2 = jqv.i("SFOperatorName", node);
        int n3 = this.aG(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFOperatorName' has invalid value.");
        }
        z2.e(n2);
        z2.f(n3);
        return z2;
    }

    private mal S(Node node) {
        mal mal2 = new mal();
        this.a(node, mal2);
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.sh.bP(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFAttributeName' has invalid value: " + n2);
        }
        node2 = jqv.i("SFRequiredAttributeValue", node);
        boolean bl2 = jqv.dQ(node2);
        mal2.fU(n2);
        mal2.pR(bl2);
        return mal2;
    }

    private void a(Node node, bpe bpe2) {
        this.a(node, (lfn)bpe2);
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.sh.bP(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFAttributeName' has invalid value: " + n2);
        }
        node2 = jqv.i("SFOperatorName", node);
        int n3 = this.aG(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFOperatorName' has invalid value");
        }
        node2 = jqv.i("SFCreateSkillConsume", node);
        boolean bl2 = jqv.dQ(node2);
        bpe2.fU(n2);
        bpe2.f(n3);
        if (bl2 && this.blh) {
            ivq ivq2 = new ivq();
            bpe2.a(ivq2);
        }
    }

    private gwp T(Node node) {
        gwp gwp2 = new gwp();
        this.a(node, gwp2);
        return gwp2;
    }

    private void a(Node node, gwp gwp2) {
        this.a(node, (bpe)gwp2);
        Node node2 = jqv.i("SFGeneralSkillFunction", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string);
        if (n2 <= 0) {
            throw new fwd("SkillFunctionName '" + string + "' is invalid.");
        }
        gwp2.hD(bl2);
        gwp2.nY(n2);
    }

    private dhp U(Node node) {
        dhp dhp2 = new dhp();
        this.a(node, dhp2);
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.sh.bP(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFAttributeName' has invalid value: " + n2);
        }
        node2 = jqv.i("SFModificationName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModificationName' has invalid value.");
        }
        SFConstraintConstants$ModificationTypes sFConstraintConstants$ModificationTypes = SFConstraintConstants$ModificationTypes.getModificationType(string);
        if (sFConstraintConstants$ModificationTypes == null) {
            throw new fwd("ModificationName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFMaxValue", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("Node 'SFMaxValue' has invalid value.");
        }
        node2 = jqv.i("SFMinValue", node);
        float f3 = jqv.dL(node2);
        if (f3 <= 0.0f) {
            throw new fwd("Node 'SFMinValue' has invalid value.");
        }
        dhp2.fU(n2);
        dhp2.a(sFConstraintConstants$ModificationTypes);
        dhp2.eQ(f2);
        dhp2.eR(f3);
        return dhp2;
    }

    private dcj V(Node node) {
        dcj dcj2 = new dcj();
        this.a(node, dcj2);
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.sh.bP(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFAttributeName' has invalid value: " + n2);
        }
        node2 = jqv.i("SFLargeSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFLargeSkillFunctionName' has invalid value.");
        }
        int n3 = dzg.hG(string);
        if (n3 <= 0) {
            throw new fwd("LargeSkillFunctionName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFSmallSkillFunctionName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFSmallSkillFunctionName' has invalid value.");
        }
        int n4 = dzg.hG(string2);
        if (n4 <= 0) {
            throw new fwd("SmallSkillFunctionName '" + string2 + "' is invalid.");
        }
        dcj2.fU(n2);
        dcj2.ns(n3);
        dcj2.nt(n4);
        return dcj2;
    }

    private ham W(Node node) {
        ham ham2 = new ham();
        this.a(node, ham2);
        Node node2 = jqv.i("SFInactivateRegeneration", node);
        boolean bl2 = jqv.dQ(node2);
        ham2.kZ(bl2);
        return ham2;
    }

    private kmj X(Node node) {
        kmj kmj2 = new kmj();
        this.a(node, kmj2);
        Node node2 = jqv.i("SFLimitValue", node);
        kmj2.fp(jqv.dL(node2));
        return kmj2;
    }

    private eoo Y(Node node) {
        eoo eoo2 = new eoo();
        this.a(node, eoo2);
        return eoo2;
    }

    private czr Z(Node node) {
        czr czr2 = new czr();
        this.a(node, czr2);
        return czr2;
    }

    private gvt aa(Node node) {
        gvt gvt2 = new gvt();
        this.a(node, gvt2);
        return gvt2;
    }

    private void a(Node node, gee gee2) {
        this.a(node, (lfn)gee2);
        Node node2 = jqv.i("SFMaxDistance", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("Node 'SFMaxDistance' has invalid value.");
        }
        node2 = jqv.i("SFMinDistance", node);
        float f3 = jqv.dL(node2);
        if (f3 < 0.0f) {
            throw new fwd("Node 'SFMinDistance' has invalid value.");
        }
        if (f2 < f3) {
            throw new fwd("MaxDistance < MinDistance.");
        }
        gee2.setMaxDistance(f2);
        gee2.setMinDistance(f3);
    }

    private iwm ab(Node node) {
        iwm iwm2 = new iwm();
        this.a(node, iwm2);
        return iwm2;
    }

    private gkh ac(Node node) {
        gkh gkh2 = new gkh();
        this.a(node, gkh2);
        return gkh2;
    }

    private cjv ad(Node node) {
        cjv cjv2 = new cjv();
        this.a(node, cjv2);
        Node node2 = jqv.i("SFCraftingWorkStation", node);
        boolean bl2 = jqv.dQ(node2);
        cjv2.ew(bl2);
        return cjv2;
    }

    private eyi ae(Node node) {
        eyi eyi2 = new eyi();
        this.a(node, eyi2);
        return eyi2;
    }

    private void a(Node node, eyi eyi2) {
        this.a(node, (bty)eyi2);
        Node node2 = jqv.i("SFEffectName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFEffectName' has invalid value.");
        }
        int n2 = si.getType(string);
        if (n2 <= 0) {
            throw new fwd("EffectName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFOperatorName", node);
        int n3 = this.aG(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFOperatorName' has invalid value");
        }
        node2 = jqv.i("SFMagnitude", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("Node 'SFMagnitude' has invalid value");
        }
        eyi2.ab(n2);
        eyi2.f(n3);
        eyi2.cJ(f2);
    }

    private erz af(Node node) {
        erz erz2 = new erz();
        this.a(node, erz2);
        return erz2;
    }

    private bty ag(Node node) {
        bty bty2 = new bty();
        this.a(node, bty2);
        return bty2;
    }

    private void a(Node node, bty bty2) {
        this.a(node, (lfn)bty2);
        Node node2 = jqv.i("SFEventName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFEventName' has invalid value.");
        }
        int n2 = aid.cc(string);
        if (n2 <= 0) {
            throw new fwd("EventName '" + string + "' is invalid.");
        }
        bty2.setEventType(n2);
    }

    private jpv ah(Node node) {
        jpv jpv2 = new jpv();
        this.a(node, jpv2);
        return jpv2;
    }

    private hjt ai(Node node) {
        hjt hjt2 = new hjt();
        this.a(node, hjt2);
        return hjt2;
    }

    private jvq aj(Node node) {
        jvq jvq2 = new jvq();
        this.a(node, jvq2);
        Node node2 = jqv.i("SFLayerName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFLayerName' has invalid value.");
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.findLayerType(string);
        if (sFPaperdollConstants$LayerTypes == null) {
            throw new fwd("LayerName '" + string + "' is invalid.");
        }
        jvq2.a(sFPaperdollConstants$LayerTypes);
        return jvq2;
    }

    private iky ak(Node node) {
        iky iky2 = new iky();
        this.a(node, iky2);
        return iky2;
    }

    private void a(Node node, kkg kkg2) {
        this.a(node, (lfn)kkg2);
        Node node2 = jqv.i("SFModeName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeName' has invalid value.");
        }
        int n2 = bwm.ez(string);
        if (n2 <= 0) {
            throw new fwd("ModeName '" + string + "' is invalid.");
        }
        kkg2.bC(n2);
    }

    private faf al(Node node) {
        faf faf2 = new faf();
        this.a(node, faf2);
        Node node2 = jqv.i("SFModeValueName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeValueName' has invalid value.");
        }
        int n2 = bwm.o(faf2.ll(), string);
        if (n2 <= 0) {
            throw new fwd("ModeValueName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFModeValueName2", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFModeValueName2' has invalid value.");
        }
        int n3 = bwm.o(faf2.ll(), string2);
        if (n3 <= 0) {
            throw new fwd("ModeValueName2 '" + string2 + "' is invalid.");
        }
        faf2.w(new int[]{n2, n3});
        return faf2;
    }

    private lys am(Node node) {
        lys lys2 = new lys();
        this.a(node, lys2);
        Node node2 = jqv.i("SFModeValueName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeValueName' has invalid value.");
        }
        int n2 = bwm.o(lys2.ll(), string);
        if (n2 <= 0) {
            throw new fwd("ModeValueName '" + string + "' is invalid.");
        }
        lys2.iP(n2);
        return lys2;
    }

    private void a(Node node, cdu cdu2) {
        this.a(node, (lfn)cdu2);
        Node node2 = jqv.i("SFSensorName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSensorName' has invalid value.");
        }
        SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes = SFSensorConstants$SensorTypes.getSensorType(string);
        if (sFSensorConstants$SensorTypes == null) {
            throw new fwd("SensorName '" + string + "' is invalid.");
        }
        cdu2.a(sFSensorConstants$SensorTypes);
    }

    private hbp an(Node node) {
        hbp hbp2 = new hbp();
        this.a(node, hbp2);
        int n2 = SFSensorConstants$SensorTypes.getModeType(hbp2.ba());
        if (n2 <= 0) {
            throw new fwd("ModeType is invalid for sensorname '" + hbp2.ba().name() + "'");
        }
        Node node2 = jqv.i("SFModeValueName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeValueName' has invalid value.");
        }
        int n3 = bwm.o(n2, string);
        if (n3 <= 0) {
            throw new fwd("ModeValueName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFTriggerOnChangeFromModeValue", node);
        boolean bl2 = jqv.dQ(node2);
        hbp2.iP(n3);
        hbp2.lb(bl2);
        return hbp2;
    }

    private gaz ao(Node node) {
        gaz gaz2 = new gaz();
        this.a(node, gaz2);
        Node node2 = jqv.i("SFVelocity", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFVelocity' has invalid value.");
        }
        gaz2.setVelocity(f2);
        return gaz2;
    }

    private hec ap(Node node) {
        hec hec2 = new hec();
        this.a(node, hec2);
        Node node2 = jqv.i("SFGeneralSkillFunction", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFTimerLengthSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string);
        if (n2 <= 0) {
            throw new fwd("SkillFunctionName '" + string + "' is invalid.");
        }
        hec2.hD(bl2);
        hec2.nY(n2);
        return hec2;
    }

    private void a(Node node, blk blk2) {
        this.a(node, (lfn)blk2);
        int[] nArray = new int[2];
        Node node2 = jqv.i("SFResourceName", node);
        nArray[0] = keo.es(node2);
        if (nArray[0] <= 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        node2 = jqv.i("SFResourceName2", node);
        nArray[1] = keo.es(node2);
        if (nArray[1] <= 0) {
            throw new fwd("Node 'SFResourceName2' has invalid value.");
        }
        node2 = jqv.i("SFItemStateName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFItemStateName' has invalid value.");
        }
        SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes = SFInventoryConstants$ItemStateTypes.getItemStateType(string);
        if (sFInventoryConstants$ItemStateTypes == null) {
            throw new fwd("ItemStateName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFLockConfigName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFLockConfigName' has invalid value.");
        }
        SFConstraintConstants$LockConfigTypes sFConstraintConstants$LockConfigTypes = SFConstraintConstants$LockConfigTypes.getLockConfigType(string2);
        if (sFConstraintConstants$LockConfigTypes == null) {
            throw new fwd("LockConfigName '" + string2 + "' is invalid.");
        }
        blk2.l(nArray);
        blk2.a(sFInventoryConstants$ItemStateTypes);
        blk2.a(sFConstraintConstants$LockConfigTypes);
        if (this.blh && sFConstraintConstants$LockConfigTypes == SFConstraintConstants$LockConfigTypes.LOCK_ITEMS_FOR_CONSUME) {
            if (!blk2.cla()) {
                throw new iyg("Constraint should have a consume but is not checking in performing state.");
            }
            bdw bdw2 = new bdw();
            blk2.a(bdw2);
        }
    }

    private cse aq(Node node) {
        cse cse2 = new cse();
        this.a(node, cse2);
        Node node2 = jqv.i("SFQuantity", node);
        int n2 = (int)jqv.dL(node2);
        if (n2 < 0) {
            throw new fwd("Node 'SFQuantity' has invalid value.");
        }
        if (cse2.RW() == SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED && (float)n2 != 1.0f) {
            throw new iyg("ItemStateType=" + (Object)((Object)cse2.RW()) + " but required quantity is invalid: " + n2);
        }
        cse2.aa(n2);
        return cse2;
    }

    private void a(Node node, gty gty2) {
        this.a(node, (lfn)gty2);
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        node2 = jqv.i("SFItemStateName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFItemStateName' has invalid value.");
        }
        SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes = SFInventoryConstants$ItemStateTypes.getItemStateType(string);
        if (sFInventoryConstants$ItemStateTypes == null) {
            throw new fwd("ItemStateName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFLockConfigName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFLockConfigName' has invalid value.");
        }
        SFConstraintConstants$LockConfigTypes sFConstraintConstants$LockConfigTypes = SFConstraintConstants$LockConfigTypes.getLockConfigType(string2);
        if (sFConstraintConstants$LockConfigTypes == null) {
            throw new fwd("LockConfigName '" + string2 + "' is invalid.");
        }
        gty2.S(n2);
        gty2.a(sFInventoryConstants$ItemStateTypes);
        gty2.a(sFConstraintConstants$LockConfigTypes);
        if (this.blh && sFConstraintConstants$LockConfigTypes == SFConstraintConstants$LockConfigTypes.LOCK_ITEMS_FOR_CONSUME) {
            if (!gty2.cla()) {
                throw new iyg("Constraint should have a consume but is not checking in performing state.");
            }
            igh igh2 = new igh();
            gty2.a(igh2);
        }
    }

    private hpt ar(Node node) {
        hpt hpt2 = new hpt();
        this.a(node, hpt2);
        Node node2 = jqv.i("SFGeneralSkillFunction", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string);
        if (n2 <= 0) {
            throw new fwd("SkillFunctionName '" + string + "' is invalid.");
        }
        hpt2.hD(bl2);
        hpt2.nY(n2);
        return hpt2;
    }

    private fx as(Node node) {
        fx fx2 = new fx();
        this.a(node, fx2);
        Node node2 = jqv.i("SFQuantity", node);
        int n2 = (int)jqv.dL(node2);
        if (n2 < 0) {
            throw new fwd("Node 'SFQuantity' has invalid value.");
        }
        if (fx2.RW() == SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED && (float)n2 != 1.0f) {
            throw new iyg("ItemStateType=" + (Object)((Object)fx2.RW()) + " but required quantity is invalid: " + n2);
        }
        fx2.aa(n2);
        return fx2;
    }

    private div at(Node node) {
        div div2 = new div();
        this.a(node, div2);
        Node node2 = jqv.i("SFSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string);
        if (n2 <= 0) {
            throw new fwd("SkillFunctionName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFSkillName", node);
        int n3 = gwn.bJ(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFSkillName' has invalid value.");
        }
        div2.nY(n2);
        div2.au(n3);
        return div2;
    }

    private void a(Node node, kk kk2) {
        this.a(node, (lfn)kk2);
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFSkillName' has invalid value.");
        }
        node2 = jqv.i("SFOperatorName", node);
        int n3 = this.aG(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFOperatorName' has invalid value.");
        }
        kk2.au(n2);
        kk2.f(n3);
    }

    private erf au(Node node) {
        erf erf2 = new erf();
        this.a(node, erf2);
        Node node2 = jqv.i("SFGeneralSkillFunction", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFSkillFunctionName' has invalid value.");
        }
        int n2 = dzg.hG(string);
        if (n2 <= 0) {
            throw new fwd("SkillFunctionName '" + string + "' is invalid.");
        }
        erf2.hD(bl2);
        erf2.nY(n2);
        return erf2;
    }

    private eag av(Node node) {
        eag eag2 = new eag();
        this.a(node, eag2);
        Node node2 = jqv.i("SFLimitValue", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("Node 'SFLimitValue' has invalid value.");
        }
        eag2.fp(f2);
        return eag2;
    }

    private tx aw(Node node) {
        tx tx2 = new tx();
        this.a(node, tx2);
        return tx2;
    }

    private jds ax(Node node) {
        jds jds2 = new jds();
        this.a(node, jds2);
        return jds2;
    }

    private cbs ay(Node node) {
        cbs cbs2 = new cbs();
        this.a(node, cbs2);
        return cbs2;
    }

    private ben az(Node node) {
        ben ben2 = new ben();
        this.a(node, ben2);
        return ben2;
    }

    private car aA(Node node) {
        car car2 = new car();
        this.a(node, car2);
        Node node2 = jqv.i("SFTargetGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFTargetGroupName' has invalid value.");
        }
        int n2 = lji.rL(string);
        if (n2 < 0) {
            throw new fwd("TargetGroupName '" + string + "' is invalid.");
        }
        car2.kE(n2);
        return car2;
    }

    private djl aB(Node node) {
        djl djl2 = new djl();
        this.a(node, djl2);
        Node node2 = jqv.i("SFTargetGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFTargetGroupName' has invalid value.");
        }
        int n2 = lji.rL(string);
        if (n2 < 0) {
            throw new fwd("TargetGroupName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFMaxDistance", node);
        float f2 = jqv.dL(node2);
        if (f2 <= 0.0f) {
            throw new fwd("Node 'SFMaxDistance' has invalid value.");
        }
        djl2.kE(n2);
        djl2.setMaxDistance(f2);
        return djl2;
    }

    private fhd aC(Node node) {
        fhd fhd2 = new fhd();
        this.a(node, fhd2);
        return fhd2;
    }

    private jpe aD(Node node) {
        jpe jpe2 = new jpe();
        this.a(node, jpe2);
        return jpe2;
    }

    private kzj aE(Node node) {
        kzj kzj2 = new kzj();
        this.a(node, kzj2);
        return kzj2;
    }

    private mbq eY(Node node) {
        mbq mbq2 = new mbq();
        this.a(node, mbq2);
        Node node2 = jqv.i("SFMinValue", node);
        float f2 = jqv.dL(node2);
        mbq2.iJ(f2);
        return mbq2;
    }

    private SFConstraintConstants$ConstraintTypes aF(Node node) {
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes = SFConstraintConstants$ConstraintTypes.getConstraintType(string);
        if (sFConstraintConstants$ConstraintTypes == null) {
            throw new fwd("ConstraintName '" + string + "' is invalid.");
        }
        return sFConstraintConstants$ConstraintTypes;
    }

    private int aG(Node node) {
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n2 = po.aw(string);
        if (n2 <= 0) {
            throw new fwd("OperatorName '" + string + "' is invalid.");
        }
        return n2;
    }
}

