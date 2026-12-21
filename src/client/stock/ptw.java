// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class ptw
implements Comparator {
    ptw(psb psb2) {
    }

    public int aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2) {
        String string = sFSimpleQuestDefinitionNew.Filename;
        String string2 = sFSimpleQuestDefinitionNew2.Filename;
        return string.compareToIgnoreCase(string2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFSimpleQuestDefinitionNew)object, (SFSimpleQuestDefinitionNew)object2);
    }
}

