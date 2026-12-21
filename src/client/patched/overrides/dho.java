// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForResource;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillTagInfo;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFTimeStep;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dho {
    private static List wxq = ner.rzj();
    private static Map wxr = ner.rzk();
    private static Map wxs = ner.rzk();
    private static Map wxt = ner.rzk();
    private static Map wxu = ner.rzk();
    private static Map wxv = ner.rzk();
    private static Map wxw = ner.rzk();
    private static Map wxx = new EnumMap(SFSkillConstants.BlockingGroupTypes.class);
    private static Map wxy = ner.rzk();
    private static Map wxz = ner.rzk();
    private static Map wya = ner.rzk();
    private static Map wyb = ner.rzk();
    private static Map wyc = ner.rzk();
    private static Map wyd = ner.rzk();
    private static Map wye = new EnumMap(SFSkillConstants.TimeStepListTypes.class);
    private static Map wyf = ner.rzk();
    private static Map wyg = ner.rzk();
    private static Map azgo = ner.rzk();
    private static Map wyh = ner.rzk();
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();
    public static int wyi = 0;
    public static final String wyj = "tg_Creatures And Structures";

    private dho() {
    }

    public static void aaa(dmk dmk2) {
        if (dmk2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addCommonConstraintMapping() Mapping is null.");
            return;
        }
        if (dho.byb(dmk2.xof)) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("addCommonConstraintMapping() Mapping for skill '" + dmk2.getSkillName() + "' already exists."));
            return;
        }
        wxq.add(dmk2);
    }

    public static boolean byb(int n) {
        if (wxq.isEmpty()) {
            return false;
        }
        int n2 = wxq.size();
        for (int i = 0; i < n2; ++i) {
            dmk dmk2 = (dmk)wxq.get(i);
            if (!kps.adz(n, dmk2.xof)) continue;
            return true;
        }
        return false;
    }

    public static dmk byc(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getCommonConstraintMapping() SkillType is invalid.");
            return null;
        }
        int n2 = wxq.size();
        for (int i = 0; i < n2; ++i) {
            dmk dmk2 = (dmk)wxq.get(i);
            if (!kps.adz(n, dmk2.xof)) continue;
            return dmk2;
        }
        return null;
    }

    public static void aac(SFMovementSpeedInfo sFMovementSpeedInfo) {
        if (sFMovementSpeedInfo == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addMovementSpeedInfo() Info is null.");
            return;
        }
        wxr.put(sFMovementSpeedInfo.ResourceType, sFMovementSpeedInfo);
    }

    public static boolean byd(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsMovementSpeedInfo() ResourceType is invalid.");
            return false;
        }
        return wxr.containsKey(n);
    }

    public static SFMovementSpeedInfo bye(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getMovementSpeedInfo() ResourceType is invalid.");
            return null;
        }
        int n2 = n;
        do {
            SFMovementSpeedInfo sFMovementSpeedInfo;
            if ((sFMovementSpeedInfo = (SFMovementSpeedInfo)wxr.get(n2)) == null) continue;
            return sFMovementSpeedInfo;
        } while ((n2 = ResourceTree.dxi(n2)) > 0);
        nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("getMovementSpeedInfo() No movementspeedinfo found for resource '" + ResourceTree.dww(n) + "'"));
        return null;
    }

    public static void aaa(SFResourceGroup sFResourceGroup) {
        if (sFResourceGroup == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addResourceGroup() Group is null.");
            return;
        }
        wxs.put(sFResourceGroup.Name.toLowerCase(), sFResourceGroup);
    }

    public static boolean arb(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsResourceGroup() GroupName is null.");
            return false;
        }
        return wxs.containsKey(string.toLowerCase());
    }

    public static SFResourceGroup arc(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getResourceGroup() GroupName is null.");
            return null;
        }
        return (SFResourceGroup)wxs.get(string.toLowerCase());
    }

    public static void aaa(String string, deq deq2) {
        if (deq2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addResourceHarvestingInfo() ResourceHarvestingInfo is null.");
            return;
        }
        if (wxt.containsKey(deq2.ResourceType)) {
            ((deq)dho.wxt.get((Object)Integer.valueOf((int)deq2.ResourceType))).vjm.putAll(deq2.vjm);
        } else {
            wxt.put(deq2.ResourceType, deq2);
        }
    }

    public static boolean byf(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsResourceHarvestingInfo() ResourceType is invalid.");
            return false;
        }
        return wxt.containsKey(n);
    }

    public static deq byg(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getResourceHarvestingInfo() ResourceType is invalid.");
            return null;
        }
        njb njb2 = (njb)ResourceTree.dxj(n);
        while (njb2 != null) {
            deq deq2 = (deq)wxt.get(njb2.getType());
            if (deq2 != null) {
                return deq2;
            }
            njb2 = (njb)ResourceTree.aai((ngx)njb2);
        }
        nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("getResourceHarvestingInfo() Could not find resourceharvestinginfo for resource '" + ResourceTree.dww(n) + "'"));
        return null;
    }

    public static void aaa(ded ded2) {
        if (ded2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addMovableObjectResourceHarvestingInfo() ResourceHarvestingInfo is null.");
            return;
        }
        wxu.put(ded2.ResourceType, ded2);
    }

    public static boolean byh(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsMovableObjectResourceHarvestingInfo() ResourceType is invalid.");
            return false;
        }
        return wxu.containsKey(n);
    }

    public static ded byi(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getMovableObjectResourceHarvestingInfo() ResourceType is invalid.");
            return null;
        }
        njb njb2 = (njb)ResourceTree.dxj(n);
        while (njb2 != null) {
            ded ded2 = (ded)wxu.get(njb2.getType());
            if (ded2 != null) {
                return ded2;
            }
            njb2 = (njb)ResourceTree.aai((ngx)njb2);
        }
        nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("getMovableObjectResourceHarvestingInfo() Could not find resourceharvestinginfo for resource '" + ResourceTree.dww(n) + "'"));
        return null;
    }

    public static void aaa(SFSkillConstants.BlockingGroupTypes blockingGroupTypes, dnb dnb2) {
        if (blockingGroupTypes == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillBlockingGroup() BlockingGroupType is null.");
            return;
        }
        if (dnb2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillBlockingGroup() SkillBlockingGroup is null.");
            return;
        }
        if (dho.aaa(blockingGroupTypes)) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("addSkillBlockingGroup() A blockinggroup with blockinggrouptype '" + String.valueOf(blockingGroupTypes) + "' has already been added."));
            return;
        }
        wxx.put(blockingGroupTypes, dnb2);
    }

    public static boolean aaa(SFSkillConstants.BlockingGroupTypes blockingGroupTypes) {
        if (blockingGroupTypes == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsSkillBlockingGroup() BlockingGroupType is invalid.");
            return false;
        }
        return wxx.containsKey(blockingGroupTypes);
    }

    public static dnb aab(SFSkillConstants.BlockingGroupTypes blockingGroupTypes) {
        if (blockingGroupTypes == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getSkillBlockingGroup() BlockingGroupType is invalid.");
            return null;
        }
        return (dnb)wxx.get(blockingGroupTypes);
    }

    public static void aaa(dnc dnc2) {
        if (dnc2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillCheckInfo() SkillCheckInfo is null.");
            return;
        }
        wxy.put(dnc2.SkillType, dnc2);
    }

    public static dnc byj(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getSkillCheckInfo() SkillType is invalid.");
            return null;
        }
        return (dnc)wxy.get(n);
    }

    public static void iqo() {
        wxy.clear();
    }

    public static void byk(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"removeSkillCheckInfo() SkillType is invalid.");
            return;
        }
        dnc dnc2 = (dnc)wxy.remove(n);
        if (dnc2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("removeSkillCheckInfo() No skillcheckinfo mapped to skilltype '" + kps.dww(n) + "'"));
        }
    }

    public static boolean byl(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"shouldSkillAlwaysFail() SkillType is invalid.");
            return false;
        }
        if (wxy.isEmpty()) {
            return false;
        }
        for (dnc dnc2 : wxy.values()) {
            if (!kps.adz(n, dnc2.SkillType) || !dnc2.xqd) continue;
            return true;
        }
        return false;
    }

    public static boolean bym(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"shouldSkillAlwaysSucceed() SkillType is invalid.");
            return false;
        }
        if (wxy.isEmpty()) {
            return false;
        }
        for (dnc dnc2 : wxy.values()) {
            if (!kps.adz(n, dnc2.SkillType) || dnc2.xqd) continue;
            return true;
        }
        return false;
    }

    public static void aac(SFSkillExtension sFSkillExtension) {
        if (sFSkillExtension == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillExtension() SkillExtension is null.");
            return;
        }
        wxz.put(sFSkillExtension.xqv, sFSkillExtension);
    }

    public static boolean byn(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsSkillExtension() SkillType is invalid.");
            return false;
        }
        return wxz.containsKey(n);
    }

    public static SFSkillExtension byo(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getSkillExtensionNoParent() SkillType is invalid.");
            return null;
        }
        return (SFSkillExtension)wxz.get(n);
    }

    public static boolean byp(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"hasSkillExtensions() SkillType is invalid.");
            return false;
        }
        return dho.byq(n) != null;
    }

    public static SFSkillExtension aad(int n, SFSkillExtension.ExtensionType extensionType) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"searchForSkillExtension(2) SkillType is invalid.");
            return null;
        }
        int n2 = n;
        while (n2 > 0) {
            SFSkillExtension sFSkillExtension = (SFSkillExtension)wxz.get(n2);
            if (sFSkillExtension != null) {
                int n3 = sFSkillExtension.xqw.length;
                for (int i = 0; i < n3; ++i) {
                    if (sFSkillExtension.xqw[i] != extensionType) continue;
                    return sFSkillExtension;
                }
            }
            n2 = kps.dxi(n2);
        }
        return null;
    }

    private static SFSkillExtension byq(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"searchForSkillExtension(1) SkillType is invalid.");
            return null;
        }
        int n2 = n;
        while (n2 > 0) {
            SFSkillExtension sFSkillExtension = (SFSkillExtension)wxz.get(n2);
            if (sFSkillExtension != null) {
                return sFSkillExtension;
            }
            n2 = kps.dxi(n2);
        }
        return null;
    }

    public static void aaa(dng dng2) {
        if (dng2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillFunctionRule() Rule is null.");
            return;
        }
        if (dho.aei(dng2.SkillType, dng2.hbj)) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillFunctionRule() The skillfunctionrule has already been added.");
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("addSkillFunctionRule() " + String.valueOf(dng2)));
            return;
        }
        List list = (List)wya.get(dng2.SkillType);
        if (list == null) {
            list = ner.rzj();
            wya.put(dng2.SkillType, list);
        }
        list.add(dng2);
    }

    public static boolean aei(int n, int n2) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsSkillFunctionRule() SkillType is invalid.");
            return false;
        }
        if (n2 <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsSkillFunctionRule() SkillFunctionType is invalid.");
            return false;
        }
        List list = (List)wya.get(n);
        if (list != null) {
            int n3 = list.size();
            for (int i = 0; i < n3; ++i) {
                dng dng2 = (dng)list.get(i);
                if (dng2.SkillType != n || dng2.hbj != n2) continue;
                return true;
            }
        }
        return false;
    }

    public static dng aej(int n, int n2) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getSkillFunctionRule() SkillType is invalid.");
            return null;
        }
        if (n2 <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getSkillFunctionRule() SkillFunctionType is invalid.");
            return null;
        }
        List list = (List)wya.get(n);
        if (list != null) {
            int n3 = list.size();
            for (int i = 0; i < n3; ++i) {
                dng dng2 = (dng)list.get(i);
                if (dng2.SkillType != n || dng2.hbj != n2) continue;
                return dng2;
            }
        }
        return null;
    }

    public static void aaa(int n, dnl dnl2) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillRelationSet() SkillType is invalid.");
            return;
        }
        if (dnl2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillRelationSet() SkillRelationSet is null.");
            return;
        }
        if (dho.byr(n)) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("addSkillRelationSet() A skillrelationset for skill '" + kps.dww(n) + "' has already been added."));
            return;
        }
        wyb.put(n, dnl2);
    }

    public static boolean byr(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsSkillRelationSet() SkillType is invalid.");
            return false;
        }
        return wyb.containsKey(n);
    }

    public static dnl bys(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getSkillRelationSet() SkillType is invalid.");
            return null;
        }
        return (dnl)wyb.get(n);
    }

    public static int aaa(int n, SFSkillConstants.RelationTypes relationTypes) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)"getRelatedSkillType() SkillType is invalid.");
            return -1;
        }
        if (relationTypes == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)"getRelatedSkillType() RelationType is null.");
            return -1;
        }
        if (wyb.isEmpty()) {
            return -1;
        }
        for (Map.Entry entry : wyb.entrySet()) {
            dnl dnl2;
            int n2;
            if (!kps.adz(n, ((Integer)entry.getKey()).intValue()) || (n2 = (dnl2 = (dnl)entry.getValue()).aaa(relationTypes)) <= 0) continue;
            return n2;
        }
        return -1;
    }

    public static void aaa(int n, dnw dnw2) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addTargetGroup() TargetGroupType is invalid.");
            return;
        }
        if (dnw2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addTargetGroup() TargetGroup is null.");
            return;
        }
        if (dho.byt(n)) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("addTargetGroup() A targetgroup with targetgrouptype '" + n + "' has already been added."));
            return;
        }
        wyd.put(n, dnw2);
    }

    public static boolean byt(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsTargetGroup() TargetGroupType is invalid.");
            return false;
        }
        return wyd.containsKey(n);
    }

    public static boolean ard(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsTargetGroup() TargetGroupName is null.");
            return false;
        }
        if (wyd.isEmpty()) {
            return false;
        }
        for (dnw dnw2 : wyd.values()) {
            if (!dnw2.xtm.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public static dnw byu(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getTargetGroup() TargetGroupType is invalid.");
            return null;
        }
        return (dnw)wyd.get(n);
    }

    public static String byv(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getTargetGroupName() TargetGroupType is invalid.");
            return null;
        }
        dnw dnw2 = (dnw)wyd.get(n);
        if (dnw2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getTargetGroupName() TargetGroupType is invalid.");
            return null;
        }
        return dnw2.xtm;
    }

    public static int are(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getTargetGroupType() TargetGroupName is invalid.");
            return -1;
        }
        for (dnw dnw2 : wyd.values()) {
            if (!dnw2.xtm.equalsIgnoreCase(string)) continue;
            return dnw2.xtl;
        }
        nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("getTargetGroupType() Could not find targetgroup '" + string + "'"));
        return -1;
    }

    public static void aaa(SFSkillConstants.TimeStepListTypes timeStepListTypes, List list) {
        if (timeStepListTypes == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addTimeStepList() TimeStepListType is null.");
            return;
        }
        if (list == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addTimeStepList() TimeStepList is null.");
            return;
        }
        if (dho.aaa(timeStepListTypes)) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("addTimeStepList() A timesteplist with timesteplisttype '" + String.valueOf(timeStepListTypes) + "' has already been added."));
            return;
        }
        wye.put(timeStepListTypes, list);
    }

    public static boolean aaa(SFSkillConstants.TimeStepListTypes timeStepListTypes) {
        if (timeStepListTypes == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsTimeStepList() TimeStepListType is null.");
            return false;
        }
        return wye.containsKey(timeStepListTypes);
    }

    public static float aaa(SFSkillConstants.TimeStepListTypes timeStepListTypes, float f) {
        List list = (List)wye.get(timeStepListTypes);
        if (list == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)("getTimeStepValue() No TimeStepList mapped to TimeStepListType '" + timeStepListTypes.name() + "'"));
            return 0.0f;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            SFTimeStep sFTimeStep = (SFTimeStep)list.get(i);
            if (!sFTimeStep.anb(f)) continue;
            return sFTimeStep.xuf;
        }
        nhv.aav((int)5, (String)"SFSkillConstants", (String)("getTimeStepValue() No TimeStep found for Value=" + f));
        return 0.0f;
    }

    public static void aaa(SFTrainingRule sFTrainingRule) {
        if (sFTrainingRule == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addTrainingRule() Rule is null.");
            return;
        }
        wyf.put(sFTrainingRule.SkillType, sFTrainingRule);
    }

    public static void aaa(SFSkillTagInfo sFSkillTagInfo) {
        if (sFSkillTagInfo == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addSkillTagInfo() Info is null.");
            return;
        }
        azgo.put(sFSkillTagInfo.SkillType, sFSkillTagInfo);
    }

    public static boolean dfy(int n) {
        return azgo.containsKey(n);
    }

    public static SFSkillTagInfo dfz(int n) {
        return (SFSkillTagInfo)azgo.get(n);
    }

    public static Map poy() {
        return azgo;
    }

    public static void aek(int n, int n2) {
        List list = (List)wyg.get(n);
        if (list == null) {
            list = ner.rzj();
        }
        list.add(n2);
        wyg.put(n, list);
    }

    public static Map iqp() {
        return wyg;
    }

    public static boolean ael(int n, int n2) {
        SFTrainingRule sFTrainingRule = (SFTrainingRule)wyf.get(n2);
        if (sFTrainingRule == null) {
            return true;
        }
        if (sFTrainingRule.Requirements == null) {
            return true;
        }
        return dho.aaa(n, sFTrainingRule.Requirements);
    }

    private static boolean aaa(int n, del[] delArray) {
        int n2 = delArray.length;
        for (int i = 0; i < n2; ++i) {
            if (!(delArray[i] instanceof SFRequirementComposite ? !dho.aaa(n, ((SFRequirementComposite)delArray[i]).Requirements) : delArray[i] instanceof SFRequirementForResource && !ResourceTree.adz(n, ((SFRequirementForResource)delArray[i]).ResourceType))) continue;
            return false;
        }
        return true;
    }

    public static boolean aem(int n, int n2) {
        if (n <= 0) {
            return false;
        }
        if (n2 <= 0) {
            return false;
        }
        SFTrainingRule sFTrainingRule = (SFTrainingRule)wyf.get(n2);
        if (sFTrainingRule == null) {
            return false;
        }
        if (sFTrainingRule.Requirements != null) {
            int n3 = sFTrainingRule.Requirements.length;
            for (int i = 0; i < n3; ++i) {
                if (!(sFTrainingRule.Requirements[i] instanceof SFRequirementForResource) || dho.aaa(n, (SFRequirementForResource)sFTrainingRule.Requirements[i])) continue;
                return false;
            }
        }
        return true;
    }

    public static boolean aaf(css css2, int n) {
        if (css2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"canLearnSkill() SkillOwner is null.");
            return false;
        }
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"canLearnSkill() SkillType is invalid.");
            return false;
        }
        if (dho.aag(css2, n)) {
            return false;
        }
        SFTrainingRule sFTrainingRule = (SFTrainingRule)wyf.get(n);
        if (sFTrainingRule == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("canLearnSkill() No trainingrule found for skill '" + kps.dww(n) + "'"));
            return false;
        }
        if (sFTrainingRule.Requirements != null) {
            return dho.aaa(css2, sFTrainingRule.Requirements);
        }
        return true;
    }

    public static boolean byw(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsTrainingRule() SkillType is invalid.");
            return false;
        }
        return wyf.containsKey(n);
    }

    public static SFTrainingRule byx(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getTrainingRule() SkillType is invalid.");
            return null;
        }
        return (SFTrainingRule)wyf.get(n);
    }

    public static Map iqq() {
        return wyf;
    }

    public static void byy(int n) {
        if (n < 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"removeTrainingRule() SkillType is invalid.");
            return;
        }
        SFTrainingRule sFTrainingRule = (SFTrainingRule)wyf.remove(n);
        if (sFTrainingRule == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("removeTrainingRule() No trainingrule found for skill '" + kps.dww(n) + "'"));
        }
    }

    private static boolean aaa(css css2, SFRequirementComposite sFRequirementComposite) {
        assert (css2 != null);
        assert (sFRequirementComposite != null);
        assert (sFRequirementComposite.Requirements != null);
        del[] delArray = sFRequirementComposite.Requirements;
        int n = delArray.length;
        for (int i = 0; i < n; ++i) {
            if (delArray[i] instanceof SFRequirementComposite) {
                if (!dho.aaa(css2, (SFRequirementComposite)delArray[i])) continue;
                return true;
            }
            if (delArray[i] instanceof SFRequirementForAttribute) {
                if (!dho.aaa(css2, (SFRequirementForAttribute)delArray[i])) continue;
                return true;
            }
            if (delArray[i] instanceof SFRequirementForResource) {
                if (!dho.aaa(css2, (SFRequirementForResource)delArray[i])) continue;
                return true;
            }
            if (delArray[i] instanceof SFRequirementForSkill) {
                if (!dho.aaa(css2, (SFRequirementForSkill)delArray[i])) continue;
                return true;
            }
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("checkRequirementComposite() Invalid requirement provided: " + delArray[i].getClass().getName()));
            assert (false);
            return false;
        }
        return false;
    }

    private static boolean aaa(css css2, SFRequirementForAttribute sFRequirementForAttribute) {
        assert (css2 != null);
        assert (sFRequirementForAttribute != null);
        float f = css2.gvx().adg(sFRequirementForAttribute.AttributeType);
        return !(f < sFRequirementForAttribute.AttributeValue);
    }

    private static boolean aaa(int n, SFRequirementForResource sFRequirementForResource) {
        return ResourceTree.adz(n, sFRequirementForResource.ResourceType);
    }

    private static boolean aaa(css css2, SFRequirementForResource sFRequirementForResource) {
        assert (css2 != null);
        assert (sFRequirementForResource != null);
        return ResourceTree.adz(css2.getResourceType(), sFRequirementForResource.ResourceType);
    }

    private static boolean aaa(css css2, SFRequirementForSkill sFRequirementForSkill) {
        assert (css2 != null);
        assert (sFRequirementForSkill != null);
        float f = css2.had().bzw(sFRequirementForSkill.SkillType);
        return !(f < sFRequirementForSkill.SkillLevel);
    }

    private static boolean aaa(css css2, del[] delArray) {
        assert (css2 != null);
        assert (delArray != null);
        int n = delArray.length;
        for (int i = 0; i < n; ++i) {
            if (delArray[i] instanceof SFRequirementComposite) {
                if (dho.aaa(css2, (SFRequirementComposite)delArray[i])) continue;
                return false;
            }
            if (delArray[i] instanceof SFRequirementForAttribute) {
                if (dho.aaa(css2, (SFRequirementForAttribute)delArray[i])) continue;
                return false;
            }
            if (delArray[i] instanceof SFRequirementForResource) {
                if (dho.aaa(css2, (SFRequirementForResource)delArray[i])) continue;
                return false;
            }
            if (delArray[i] instanceof SFRequirementForSkill) {
                if (dho.aaa(css2, (SFRequirementForSkill)delArray[i])) continue;
                return false;
            }
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("checkTrainingRequirements() Invalid requirement provided: " + delArray[i].getClass().getName()));
            assert (false);
            return false;
        }
        return true;
    }

    private static boolean aag(css css2, int n) {
        return false;
    }

    public static void aaa(dok dok2) {
        if (dok2 == null) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"addWeaponMagnitudeModifier() Modifier is null.");
            return;
        }
        if (dho.byz(dok2.xuz)) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("addWeaponMagnitudeModifier() A modifier for resourcetype '" + dok2.getResourceName() + "' has already been added."));
            return;
        }
        wyh.put(dok2.xuz, dok2);
    }

    public static boolean byz(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"containsWeaponMagnitudeModifier() ResourceType is invalid.");
            return false;
        }
        return wyh.containsKey(n);
    }

    public static float aen(int n, int n2) {
        dok dok2 = (dok)wyh.get(n);
        if (dok2 == null) {
            return 0.0f;
        }
        dmm[] dmmArray = dok2.xva;
        int n3 = dmmArray.length;
        for (int i = 0; i < n3; ++i) {
            if (!kps.adz(n2, dmmArray[i].xor)) continue;
            return dmmArray[i].xos;
        }
        return 0.0f;
    }

    public static int bza(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getWeaponSkillForWeaponResource() ResourceType is invalid.");
            return -1;
        }
        String string = ResourceTree.dww(n);
        while (n > 0) {
            dhq dhq2 = (dhq)wxv.get(n);
            if (dhq2 != null) {
                return dhq2.wyn;
            }
            n = ResourceTree.dxi(n);
        }
        nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("getWeaponSkillForWeaponResource() Could not find weaponskill for resource '" + string + "'"));
        return -1;
    }

    public static int[] bzb(int n) {
        if (n <= 0) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        List list = (List)wxw.get(n);
        if (list == null) {
            return null;
        }
        for (dhq dhq2 : list) {
            arrayList.add(dhq2.wyn);
        }
        Object object = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            object[i] = (Integer)arrayList.get(i);
        }
        return object;
    }

    public static int bzc(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)"getWeaponResourceForWeaponSkill() SkillType is invalid.");
            return -1;
        }
        String string = kps.dww(n);
        while (n > 0) {
            dhq dhq2 = (dhq)wyc.get(n);
            if (dhq2 != null) {
                return dhq2.wym;
            }
            n = kps.dxi(n);
        }
        nhv.aav((int)5, (String)"SFSkillSystemConfig", (String)("getWeaponResourceForWeaponSkill() Could not find weaponresource for skill '" + string + "'"));
        return -1;
    }

    public static void iqr() {
        dho.aep(SFResourceConstants.ugd, SFSkillConstants.wae);
        dho.aep(SFResourceConstants.uge, SFSkillConstants.wad);
        dho.aep(SFResourceConstants.ugf, SFSkillConstants.waf);
        dho.aep(SFResourceConstants.ugg, SFSkillConstants.wag);
        dho.aep(SFResourceConstants.ugh, SFSkillConstants.wah);
        dho.aep(SFResourceConstants.ugi, SFSkillConstants.wai);
        dho.aep(SFResourceConstants.ugm, SFSkillConstants.waj);
        dho.aep(SFResourceConstants.ugn, SFSkillConstants.wdl);
        dho.aep(SFResourceConstants.ugp, SFSkillConstants.wdl);
        dho.aep(SFResourceConstants.ugq, SFSkillConstants.war);
        dho.aep(SFResourceConstants.ugr, SFSkillConstants.was);
        dho.aep(SFResourceConstants.ugt, SFSkillConstants.wak);
        dho.aep(SFResourceConstants.ugy, SFSkillConstants.wal);
        dho.aep(SFResourceConstants.ugu, SFSkillConstants.wam);
        dho.aep(SFResourceConstants.ugv, SFSkillConstants.waw);
        dho.aep(SFResourceConstants.ugw, SFSkillConstants.wax);
        dho.aep(SFResourceConstants.uqr, SFSkillConstants.wdr);
        dho.aep(SFResourceConstants.uqt, SFSkillConstants.wdy);
        dho.aep(SFResourceConstants.uqz, SFSkillConstants.wea);
        dho.aep(SFResourceConstants.ura, SFSkillConstants.wds);
        dho.aep(SFResourceConstants.urb, SFSkillConstants.wec);
        dho.aep(SFResourceConstants.url, SFSkillConstants.wdw);
        dho.aep(SFResourceConstants.urm, SFSkillConstants.wdx);
        dho.aep(SFResourceConstants.uqu, SFSkillConstants.wdy);
        dho.aep(SFResourceConstants.uqv, SFSkillConstants.wdw);
        dho.aep(SFResourceConstants.uqw, SFSkillConstants.wds);
        dho.aep(SFResourceConstants.uqx, SFSkillConstants.wdr);
        dho.aep(SFResourceConstants.uqy, SFSkillConstants.wdx);
    }

    public static void iqs() {
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wed);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcv);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wgv);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wgw);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wfv);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcz);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcq);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcx);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcn);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wdt);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wdu);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcg);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcj);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wci);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcl);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wcs);
        dho.aeo(SFResourceConstants.uqq, SFSkillConstants.wgp);
    }

    private static void aeo(int n, int n2) {
        if (n2 <= 0) {
            return;
        }
        dhq dhq2 = new dhq(n, n2);
        List list = (List)wxw.get(n);
        if (list == null) {
            list = ner.rzj();
        }
        if (!list.contains(dhq2)) {
            list.add(dhq2);
        }
        wxw.put(n, list);
    }

    private static void aep(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        dhq dhq2 = new dhq(n, n2);
        wxv.put(n, dhq2);
        wyc.put(n2, dhq2);
    }
}

