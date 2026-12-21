// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForResource;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TimeStepListTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class lji {
    private static List kiX = kvs.cgy();
    private static Map llw = kvs.cgz();
    private static Map llx = kvs.cgz();
    private static Map lly = kvs.cgz();
    private static Map lKz = kvs.cgz();
    private static Map llz = kvs.cgz();
    private static Map llA = new EnumMap(SFSkillConstants$BlockingGroupTypes.class);
    private static Map llB = kvs.cgz();
    private static Map kiU = kvs.cgz();
    private static Map llC = kvs.cgz();
    private static Map llD = kvs.cgz();
    private static Map llE = kvs.cgz();
    private static Map llF = kvs.cgz();
    private static Map llG = new EnumMap(SFSkillConstants$TimeStepListTypes.class);
    private static Map llH = kvs.cgz();
    private static Map llI = kvs.cgz();
    private static dux ResourceTree = hsj.bvJ();
    private static dux Xl = hsj.bvK();
    public static int llJ = 0;
    public static final String llK = "tg_Creatures And Structures";

    private lji() {
    }

    public static void a(cmp cmp2) {
        if (cmp2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addCommonConstraintMapping() Mapping is null.");
            return;
        }
        if (lji.KR(cmp2.SkillType)) {
            dkh.c(5, "SFSkillSystemConfig", "addCommonConstraintMapping() Mapping for skill '" + cmp2.getSkillName() + "' already exists.");
            return;
        }
        kiX.add(cmp2);
    }

    public static boolean KR(int n2) {
        if (kiX.isEmpty()) {
            return false;
        }
        int n3 = kiX.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            cmp cmp2 = (cmp)kiX.get(i2);
            if (!Xl.isDescendant(n2, cmp2.SkillType)) continue;
            return true;
        }
        return false;
    }

    public static cmp KS(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getCommonConstraintMapping() SkillType is invalid.");
            return null;
        }
        int n3 = kiX.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            cmp cmp2 = (cmp)kiX.get(i2);
            if (!Xl.isDescendant(n2, cmp2.SkillType)) continue;
            return cmp2;
        }
        return null;
    }

    public static void c(SFMovementSpeedInfo sFMovementSpeedInfo) {
        if (sFMovementSpeedInfo == null) {
            dkh.c(5, "SFSkillSystemConfig", "addMovementSpeedInfo() Info is null.");
            return;
        }
        llw.put(sFMovementSpeedInfo.ResourceType, sFMovementSpeedInfo);
    }

    public static boolean KT(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsMovementSpeedInfo() ResourceType is invalid.");
            return false;
        }
        return llw.containsKey(n2);
    }

    public static SFMovementSpeedInfo KU(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getMovementSpeedInfo() ResourceType is invalid.");
            return null;
        }
        int n3 = n2;
        do {
            SFMovementSpeedInfo sFMovementSpeedInfo;
            if ((sFMovementSpeedInfo = (SFMovementSpeedInfo)llw.get(n3)) == null) continue;
            return sFMovementSpeedInfo;
        } while ((n3 = ResourceTree.ph(n3)) > 0);
        dkh.c(5, "SFSkillSystemConfig", "getMovementSpeedInfo() No movementspeedinfo found for resource '" + ResourceTree.getName(n2) + "'");
        return null;
    }

    public static void a(SFResourceGroup sFResourceGroup) {
        if (sFResourceGroup == null) {
            dkh.c(5, "SFSkillSystemConfig", "addResourceGroup() Group is null.");
            return;
        }
        llx.put(sFResourceGroup.Name.toLowerCase(), sFResourceGroup);
    }

    public static boolean rI(String string) {
        if (string == null) {
            dkh.c(5, "SFSkillSystemConfig", "containsResourceGroup() GroupName is null.");
            return false;
        }
        return llx.containsKey(string.toLowerCase());
    }

    public static SFResourceGroup rJ(String string) {
        if (string == null) {
            dkh.c(5, "SFSkillSystemConfig", "getResourceGroup() GroupName is null.");
            return null;
        }
        return (SFResourceGroup)llx.get(string.toLowerCase());
    }

    public static void a(jhe jhe2) {
        if (jhe2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addResourceHarvestingInfo() ResourceHarvestingInfo is null.");
            return;
        }
        lly.put(jhe2.ResourceType, jhe2);
    }

    public static boolean KV(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsResourceHarvestingInfo() ResourceType is invalid.");
            return false;
        }
        return lly.containsKey(n2);
    }

    public static jhe KW(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getResourceHarvestingInfo() ResourceType is invalid.");
            return null;
        }
        cex cex2 = (cex)ResourceTree.pi(n2);
        while (cex2 != null) {
            jhe jhe2 = (jhe)lly.get(cex2.getType());
            if (jhe2 != null) {
                return jhe2;
            }
            cex2 = (cex)ResourceTree.f(cex2);
        }
        dkh.c(5, "SFSkillSystemConfig", "getResourceHarvestingInfo() Could not find resourceharvestinginfo for resource '" + ResourceTree.getName(n2) + "'");
        return null;
    }

    public static void a(mci mci2) {
        if (mci2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addMovableObjectResourceHarvestingInfo() ResourceHarvestingInfo is null.");
            return;
        }
        lKz.put(mci2.ResourceType, mci2);
    }

    public static boolean ME(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsMovableObjectResourceHarvestingInfo() ResourceType is invalid.");
            return false;
        }
        return lKz.containsKey(n2);
    }

    public static mci MF(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getMovableObjectResourceHarvestingInfo() ResourceType is invalid.");
            return null;
        }
        cex cex2 = (cex)ResourceTree.pi(n2);
        while (cex2 != null) {
            mci mci2 = (mci)lKz.get(cex2.getType());
            if (mci2 != null) {
                return mci2;
            }
            cex2 = (cex)ResourceTree.f(cex2);
        }
        dkh.c(5, "SFSkillSystemConfig", "getMovableObjectResourceHarvestingInfo() Could not find resourceharvestinginfo for resource '" + ResourceTree.getName(n2) + "'");
        return null;
    }

    public static void a(SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes, dbd dbd2) {
        if (sFSkillConstants$BlockingGroupTypes == null) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillBlockingGroup() BlockingGroupType is null.");
            return;
        }
        if (dbd2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillBlockingGroup() SkillBlockingGroup is null.");
            return;
        }
        if (lji.a(sFSkillConstants$BlockingGroupTypes)) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillBlockingGroup() A blockinggroup with blockinggrouptype '" + (Object)((Object)sFSkillConstants$BlockingGroupTypes) + "' has already been added.");
            return;
        }
        llA.put(sFSkillConstants$BlockingGroupTypes, dbd2);
    }

    public static boolean a(SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        if (sFSkillConstants$BlockingGroupTypes == null) {
            dkh.c(5, "SFSkillSystemConfig", "containsSkillBlockingGroup() BlockingGroupType is invalid.");
            return false;
        }
        return llA.containsKey((Object)sFSkillConstants$BlockingGroupTypes);
    }

    public static dbd b(SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        if (sFSkillConstants$BlockingGroupTypes == null) {
            dkh.c(5, "SFSkillSystemConfig", "getSkillBlockingGroup() BlockingGroupType is invalid.");
            return null;
        }
        return (dbd)llA.get((Object)sFSkillConstants$BlockingGroupTypes);
    }

    public static void a(ikj ikj2) {
        if (ikj2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillCheckInfo() SkillCheckInfo is null.");
            return;
        }
        llB.put(ikj2.SkillType, ikj2);
    }

    public static ikj KX(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "getSkillCheckInfo() SkillType is invalid.");
            return null;
        }
        return (ikj)llB.get(n2);
    }

    public static void cmE() {
        llB.clear();
    }

    public static void KY(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "removeSkillCheckInfo() SkillType is invalid.");
            return;
        }
        ikj ikj2 = (ikj)llB.remove(n2);
        if (ikj2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "removeSkillCheckInfo() No skillcheckinfo mapped to skilltype '" + Xl.getName(n2) + "'");
        }
    }

    public static boolean KZ(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "shouldSkillAlwaysFail() SkillType is invalid.");
            return false;
        }
        if (llB.isEmpty()) {
            return false;
        }
        for (ikj ikj2 : llB.values()) {
            if (!Xl.isDescendant(n2, ikj2.SkillType) || !ikj2.iUD) continue;
            return true;
        }
        return false;
    }

    public static boolean La(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "shouldSkillAlwaysSucceed() SkillType is invalid.");
            return false;
        }
        if (llB.isEmpty()) {
            return false;
        }
        for (ikj ikj2 : llB.values()) {
            if (!Xl.isDescendant(n2, ikj2.SkillType) || ikj2.iUD) continue;
            return true;
        }
        return false;
    }

    public static void c(efc efc2) {
        if (efc2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillExtension() SkillExtension is null.");
            return;
        }
        kiU.put(efc2.SkillType, efc2);
    }

    public static boolean Lb(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsSkillExtension() SkillType is invalid.");
            return false;
        }
        return kiU.containsKey(n2);
    }

    public static efc Lc(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "getSkillExtensionNoParent() SkillType is invalid.");
            return null;
        }
        return (efc)kiU.get(n2);
    }

    public static boolean Ld(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "hasSkillExtensions() SkillType is invalid.");
            return false;
        }
        return lji.Le(n2) != null;
    }

    public static efc f(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "searchForSkillExtension(2) SkillType is invalid.");
            return null;
        }
        int n3 = n2;
        while (n3 > 0) {
            efc efc2 = (efc)kiU.get(n3);
            if (efc2 != null) {
                int n4 = efc2.fil.length;
                for (int i2 = 0; i2 < n4; ++i2) {
                    if (efc2.fil[i2] != sFSkillExtension$ExtensionType) continue;
                    return efc2;
                }
            }
            n3 = Xl.ph(n3);
        }
        return null;
    }

    private static efc Le(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "searchForSkillExtension(1) SkillType is invalid.");
            return null;
        }
        int n3 = n2;
        while (n3 > 0) {
            efc efc2 = (efc)kiU.get(n3);
            if (efc2 != null) {
                return efc2;
            }
            n3 = Xl.ph(n3);
        }
        return null;
    }

    public static void a(cxt cxt2) {
        if (cxt2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillFunctionRule() Rule is null.");
            return;
        }
        if (lji.ck(cxt2.SkillType, cxt2.egi)) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillFunctionRule() The skillfunctionrule has already been added.");
            dkh.c(5, "SFSkillSystemConfig", "addSkillFunctionRule() " + cxt2);
            return;
        }
        List list = (List)llC.get(cxt2.SkillType);
        if (list == null) {
            list = kvs.cgy();
            llC.put(cxt2.SkillType, list);
        }
        list.add(cxt2);
    }

    public static boolean ck(int n2, int n3) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsSkillFunctionRule() SkillType is invalid.");
            return false;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsSkillFunctionRule() SkillFunctionType is invalid.");
            return false;
        }
        List list = (List)llC.get(n2);
        if (list != null) {
            int n4 = list.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                cxt cxt2 = (cxt)list.get(i2);
                if (cxt2.SkillType != n2 || cxt2.egi != n3) continue;
                return true;
            }
        }
        return false;
    }

    public static cxt cl(int n2, int n3) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "getSkillFunctionRule() SkillType is invalid.");
            return null;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getSkillFunctionRule() SkillFunctionType is invalid.");
            return null;
        }
        List list = (List)llC.get(n2);
        if (list != null) {
            int n4 = list.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                cxt cxt2 = (cxt)list.get(i2);
                if (cxt2.SkillType != n2 || cxt2.egi != n3) continue;
                return cxt2;
            }
        }
        return null;
    }

    public static void a(int n2, jla jla2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillRelationSet() SkillType is invalid.");
            return;
        }
        if (jla2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillRelationSet() SkillRelationSet is null.");
            return;
        }
        if (lji.Lf(n2)) {
            dkh.c(5, "SFSkillSystemConfig", "addSkillRelationSet() A skillrelationset for skill '" + Xl.getName(n2) + "' has already been added.");
            return;
        }
        llD.put(n2, jla2);
    }

    public static boolean Lf(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsSkillRelationSet() SkillType is invalid.");
            return false;
        }
        return llD.containsKey(n2);
    }

    public static jla Lg(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getSkillRelationSet() SkillType is invalid.");
            return null;
        }
        return (jla)llD.get(n2);
    }

    public static int a(int n2, SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillConstants", "getRelatedSkillType() SkillType is invalid.");
            return -1;
        }
        if (sFSkillConstants$RelationTypes == null) {
            dkh.c(5, "SFSkillConstants", "getRelatedSkillType() RelationType is null.");
            return -1;
        }
        if (llD.isEmpty()) {
            return -1;
        }
        for (Map.Entry entry : llD.entrySet()) {
            jla jla2;
            int n3;
            if (!Xl.isDescendant(n2, (Integer)entry.getKey()) || (n3 = (jla2 = (jla)entry.getValue()).a(sFSkillConstants$RelationTypes)) <= 0) continue;
            return n3;
        }
        return -1;
    }

    public static void a(int n2, bks bks2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "addTargetGroup() TargetGroupType is invalid.");
            return;
        }
        if (bks2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addTargetGroup() TargetGroup is null.");
            return;
        }
        if (lji.Lh(n2)) {
            dkh.c(5, "SFSkillSystemConfig", "addTargetGroup() A targetgroup with targetgrouptype '" + n2 + "' has already been added.");
            return;
        }
        llF.put(n2, bks2);
    }

    public static boolean Lh(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsTargetGroup() TargetGroupType is invalid.");
            return false;
        }
        return llF.containsKey(n2);
    }

    public static boolean rK(String string) {
        if (string == null) {
            dkh.c(5, "SFSkillSystemConfig", "containsTargetGroup() TargetGroupName is null.");
            return false;
        }
        if (llF.isEmpty()) {
            return false;
        }
        for (bks bks2 : llF.values()) {
            if (!bks2.cAw.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public static bks Fr(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getTargetGroup() TargetGroupType is invalid.");
            return null;
        }
        return (bks)llF.get(n2);
    }

    public static String Li(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getTargetGroupName() TargetGroupType is invalid.");
            return null;
        }
        bks bks2 = (bks)llF.get(n2);
        if (bks2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "getTargetGroupName() TargetGroupType is invalid.");
            return null;
        }
        return bks2.cAw;
    }

    public static int rL(String string) {
        if (string == null) {
            dkh.c(5, "SFSkillSystemConfig", "getTargetGroupType() TargetGroupName is invalid.");
            return -1;
        }
        for (bks bks2 : llF.values()) {
            if (!bks2.cAw.equalsIgnoreCase(string)) continue;
            return bks2.cAv;
        }
        dkh.c(5, "SFSkillSystemConfig", "getTargetGroupType() Could not find targetgroup '" + string + "'");
        return -1;
    }

    public static void a(SFSkillConstants$TimeStepListTypes sFSkillConstants$TimeStepListTypes, List list) {
        if (sFSkillConstants$TimeStepListTypes == null) {
            dkh.c(5, "SFSkillSystemConfig", "addTimeStepList() TimeStepListType is null.");
            return;
        }
        if (list == null) {
            dkh.c(5, "SFSkillSystemConfig", "addTimeStepList() TimeStepList is null.");
            return;
        }
        if (lji.a(sFSkillConstants$TimeStepListTypes)) {
            dkh.c(5, "SFSkillSystemConfig", "addTimeStepList() A timesteplist with timesteplisttype '" + (Object)((Object)sFSkillConstants$TimeStepListTypes) + "' has already been added.");
            return;
        }
        llG.put(sFSkillConstants$TimeStepListTypes, list);
    }

    public static boolean a(SFSkillConstants$TimeStepListTypes sFSkillConstants$TimeStepListTypes) {
        if (sFSkillConstants$TimeStepListTypes == null) {
            dkh.c(5, "SFSkillSystemConfig", "containsTimeStepList() TimeStepListType is null.");
            return false;
        }
        return llG.containsKey((Object)sFSkillConstants$TimeStepListTypes);
    }

    public static float a(SFSkillConstants$TimeStepListTypes sFSkillConstants$TimeStepListTypes, float f2) {
        List list = (List)llG.get((Object)sFSkillConstants$TimeStepListTypes);
        if (list == null) {
            dkh.c(5, "SFSkillConstants", "getTimeStepValue() No TimeStepList mapped to TimeStepListType '" + sFSkillConstants$TimeStepListTypes.name() + "'");
            return 0.0f;
        }
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jbk jbk2 = (jbk)list.get(i2);
            if (!jbk2.iD(f2)) continue;
            return jbk2.jtW;
        }
        dkh.c(5, "SFSkillConstants", "getTimeStepValue() No TimeStep found for Value=" + f2);
        return 0.0f;
    }

    public static void a(SFTrainingRule sFTrainingRule) {
        if (sFTrainingRule == null) {
            dkh.c(5, "SFSkillSystemConfig", "addTrainingRule() Rule is null.");
            return;
        }
        llH.put(sFTrainingRule.SkillType, sFTrainingRule);
    }

    public static boolean cm(int n2, int n3) {
        SFTrainingRule sFTrainingRule = (SFTrainingRule)llH.get(n3);
        if (sFTrainingRule == null) {
            return true;
        }
        if (sFTrainingRule.Requirements == null) {
            return true;
        }
        return lji.a(n2, sFTrainingRule.Requirements);
    }

    private static boolean a(int n2, kjq[] kjqArray) {
        int n3 = kjqArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!(kjqArray[i2] instanceof SFRequirementComposite ? !lji.a(n2, ((SFRequirementComposite)kjqArray[i2]).Requirements) : kjqArray[i2] instanceof SFRequirementForResource && !ResourceTree.isDescendant(n2, ((SFRequirementForResource)kjqArray[i2]).ResourceType))) continue;
            return false;
        }
        return true;
    }

    public static boolean f(drx drx2, int n2) {
        if (drx2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "canLearnSkill() SkillOwner is null.");
            return false;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "canLearnSkill() SkillType is invalid.");
            return false;
        }
        if (lji.g(drx2, n2)) {
            return false;
        }
        SFTrainingRule sFTrainingRule = (SFTrainingRule)llH.get(n2);
        if (sFTrainingRule == null) {
            dkh.c(5, "SFSkillSystemConfig", "canLearnSkill() No trainingrule found for skill '" + Xl.getName(n2) + "'");
            return false;
        }
        if (sFTrainingRule.Requirements != null) {
            return lji.a(drx2, sFTrainingRule.Requirements);
        }
        return true;
    }

    public static boolean Lj(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsTrainingRule() SkillType is invalid.");
            return false;
        }
        return llH.containsKey(n2);
    }

    public static SFTrainingRule Lk(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getTrainingRule() SkillType is invalid.");
            return null;
        }
        return (SFTrainingRule)llH.get(n2);
    }

    public static Map cmF() {
        return llH;
    }

    public static void Ll(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillSystemConfig", "removeTrainingRule() SkillType is invalid.");
            return;
        }
        SFTrainingRule sFTrainingRule = (SFTrainingRule)llH.remove(n2);
        if (sFTrainingRule == null) {
            dkh.c(5, "SFSkillSystemConfig", "removeTrainingRule() No trainingrule found for skill '" + Xl.getName(n2) + "'");
        }
    }

    private static boolean a(drx drx2, SFRequirementComposite sFRequirementComposite) {
        assert (drx2 != null);
        assert (sFRequirementComposite != null);
        assert (sFRequirementComposite.Requirements != null);
        kjq[] kjqArray = sFRequirementComposite.Requirements;
        int n2 = kjqArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (kjqArray[i2] instanceof SFRequirementComposite) {
                if (!lji.a(drx2, (SFRequirementComposite)kjqArray[i2])) continue;
                return true;
            }
            if (kjqArray[i2] instanceof SFRequirementForAttribute) {
                if (!lji.a(drx2, (SFRequirementForAttribute)kjqArray[i2])) continue;
                return true;
            }
            if (kjqArray[i2] instanceof SFRequirementForResource) {
                if (!lji.a(drx2, (SFRequirementForResource)kjqArray[i2])) continue;
                return true;
            }
            if (kjqArray[i2] instanceof SFRequirementForSkill) {
                if (!lji.a(drx2, (SFRequirementForSkill)kjqArray[i2])) continue;
                return true;
            }
            dkh.c(5, "SFSkillSystemConfig", "checkRequirementComposite() Invalid requirement provided: " + kjqArray[i2].getClass().getName());
            assert (false);
            return false;
        }
        return false;
    }

    private static boolean a(drx drx2, SFRequirementForAttribute sFRequirementForAttribute) {
        assert (drx2 != null);
        assert (sFRequirementForAttribute != null);
        float f2 = drx2.aup().pv(sFRequirementForAttribute.AttributeType);
        return !(f2 < sFRequirementForAttribute.AttributeValue);
    }

    private static boolean a(drx drx2, SFRequirementForResource sFRequirementForResource) {
        assert (drx2 != null);
        assert (sFRequirementForResource != null);
        return ResourceTree.isDescendant(drx2.br(), sFRequirementForResource.ResourceType);
    }

    private static boolean a(drx drx2, SFRequirementForSkill sFRequirementForSkill) {
        assert (drx2 != null);
        assert (sFRequirementForSkill != null);
        float f2 = drx2.aty().Gx(sFRequirementForSkill.SkillType);
        return !(f2 < sFRequirementForSkill.SkillLevel);
    }

    private static boolean a(drx drx2, kjq[] kjqArray) {
        assert (drx2 != null);
        assert (kjqArray != null);
        int n2 = kjqArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (kjqArray[i2] instanceof SFRequirementComposite) {
                if (lji.a(drx2, (SFRequirementComposite)kjqArray[i2])) continue;
                return false;
            }
            if (kjqArray[i2] instanceof SFRequirementForAttribute) {
                if (lji.a(drx2, (SFRequirementForAttribute)kjqArray[i2])) continue;
                return false;
            }
            if (kjqArray[i2] instanceof SFRequirementForResource) {
                if (lji.a(drx2, (SFRequirementForResource)kjqArray[i2])) continue;
                return false;
            }
            if (kjqArray[i2] instanceof SFRequirementForSkill) {
                if (lji.a(drx2, (SFRequirementForSkill)kjqArray[i2])) continue;
                return false;
            }
            dkh.c(5, "SFSkillSystemConfig", "checkTrainingRequirements() Invalid requirement provided: " + kjqArray[i2].getClass().getName());
            assert (false);
            return false;
        }
        return true;
    }

    private static boolean g(drx drx2, int n2) {
        return false;
    }

    public static void a(eqt eqt2) {
        if (eqt2 == null) {
            dkh.c(5, "SFSkillSystemConfig", "addWeaponMagnitudeModifier() Modifier is null.");
            return;
        }
        if (lji.Lm(eqt2.ResourceType)) {
            dkh.c(5, "SFSkillSystemConfig", "addWeaponMagnitudeModifier() A modifier for resourcetype '" + eqt2.getResourceName() + "' has already been added.");
            return;
        }
        llI.put(eqt2.ResourceType, eqt2);
    }

    public static boolean Lm(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "containsWeaponMagnitudeModifier() ResourceType is invalid.");
            return false;
        }
        return llI.containsKey(n2);
    }

    public static float cn(int n2, int n3) {
        eqt eqt2 = (eqt)llI.get(n2);
        if (eqt2 == null) {
            return 0.0f;
        }
        kzx[] kzxArray = eqt2.fxv;
        int n4 = kzxArray.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            if (!Xl.isDescendant(n3, kzxArray[i2].SkillType)) continue;
            return kzxArray[i2].eCU;
        }
        return 0.0f;
    }

    public static int Ln(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getWeaponSkillForWeaponResource() ResourceType is invalid.");
            return -1;
        }
        String string = ResourceTree.getName(n2);
        while (n2 > 0) {
            ehj ehj2 = (ehj)llz.get(n2);
            if (ehj2 != null) {
                return ehj2.fmA;
            }
            n2 = ResourceTree.ph(n2);
        }
        dkh.c(5, "SFSkillSystemConfig", "getWeaponSkillForWeaponResource() Could not find weaponskill for resource '" + string + "'");
        return -1;
    }

    public static int Lo(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillSystemConfig", "getWeaponResourceForWeaponSkill() SkillType is invalid.");
            return -1;
        }
        String string = Xl.getName(n2);
        while (n2 > 0) {
            ehj ehj2 = (ehj)llE.get(n2);
            if (ehj2 != null) {
                return ehj2.fmz;
            }
            n2 = Xl.ph(n2);
        }
        dkh.c(5, "SFSkillSystemConfig", "getWeaponResourceForWeaponSkill() Could not find weaponresource for skill '" + string + "'");
        return -1;
    }

    public static void cmG() {
        lji.co(lft.kZe, arc.aRF);
        lji.co(lft.kZf, arc.aRE);
        lji.co(lft.kZg, arc.aRG);
        lji.co(lft.kZh, arc.aRH);
        lji.co(lft.kZi, arc.aRI);
        lji.co(lft.kZj, arc.aRJ);
        lji.co(lft.kZl, arc.aRK);
        lji.co(lft.kZm, arc.aSL);
        lji.co(lft.kZo, arc.aSL);
        lji.co(lft.kZp, arc.aRS);
        lji.co(lft.kZq, arc.aRT);
        lji.co(lft.kZs, arc.aRL);
        lji.co(lft.kZx, arc.aRM);
        lji.co(lft.kZt, arc.aRN);
        lji.co(lft.kZu, arc.aRX);
        lji.co(lft.kZv, arc.aRY);
        lji.co(lft.lck, arc.aSN);
        lji.co(lft.lcl, arc.aSP);
        lji.co(lft.lcm, arc.aSS);
        lji.co(lft.lcn, arc.aSU);
        lji.co(lft.lco, arc.aSO);
        lji.co(lft.lcp, arc.aSW);
        lji.co(lft.lcq, arc.aSX);
        lji.co(lft.lcs, arc.aSQ);
        lji.co(lft.lct, arc.aSR);
    }

    private static void co(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 > 0);
        ehj ehj2 = new ehj(n2, n3);
        llz.put(n2, ehj2);
        llE.put(n3, ehj2);
    }
}

