// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.task.SFComplexTaskDefinition;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;

public class ccc
extends cgf {
    public cck aaa(SFSimpleTaskDefinition sFSimpleTaskDefinition) {
        return this.aaa(sFSimpleTaskDefinition, 0, 0);
    }

    public cck aaa(SFSimpleTaskDefinition sFSimpleTaskDefinition, int n, int n2) {
        cck cck2;
        switch (sFSimpleTaskDefinition.Type) {
            case KILL_TASK: {
                ccj ccj2 = new ccj();
                ccj2.bai(sFSimpleTaskDefinition.getSkillResourceType());
                ccj2.aaa(sFSimpleTaskDefinition.Stages[n].TargetedResources, n2);
                cck2 = ccj2;
                break;
            }
            case GATHER_TASK: {
                cci cci2 = new cci();
                cci2.aaa(sFSimpleTaskDefinition.Stages[n].TargetedResources, n2);
                cck2 = cci2;
                break;
            }
            case USE_SKILL_ON_OBJECT_TASK: {
                ccl ccl2 = new ccl();
                ccl2.bai(sFSimpleTaskDefinition.getSkillResourceType());
                ccl2.aaa(sFSimpleTaskDefinition.Stages[n].TargetedResources, n2);
                cck2 = ccl2;
                break;
            }
            default: {
                return null;
            }
        }
        cck2.alr(sFSimpleTaskDefinition.Name);
        cck2.aba(sFSimpleTaskDefinition.RequiredTasks);
        cck2.arv(sFSimpleTaskDefinition.getTaskDefinitionGUID());
        cck2.bbh(sFSimpleTaskDefinition.ID);
        cck2.bbi(n);
        cck2.akm(sFSimpleTaskDefinition.Repeatable);
        return cck2;
    }

    public cck aaa(SFComplexTaskDefinition sFComplexTaskDefinition, int n, int n2) {
        ccj ccj2;
        switch (sFComplexTaskDefinition.Type) {
            case COMPLEX_TASK: {
                ccj ccj3;
                ccj2 = ccj3 = new ccj();
                break;
            }
            default: {
                return null;
            }
        }
        ccj2.alr(sFComplexTaskDefinition.Name);
        ccj2.arv(sFComplexTaskDefinition.getTaskDefinitionGUID());
        ccj2.bbh(sFComplexTaskDefinition.ID);
        ccj2.bbi(n);
        return ccj2;
    }
}

