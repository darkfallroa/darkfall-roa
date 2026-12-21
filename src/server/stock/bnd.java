// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class bnd
implements Comparator {
    final /* synthetic */ clw cFm;

    bnd(clw clw2) {
        this.cFm = clw2;
    }

    public int a(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2) {
        String string = sFSimpleQuestDefinitionNew.Filename;
        String string2 = sFSimpleQuestDefinitionNew2.Filename;
        return string.compareToIgnoreCase(string2);
    }
}

