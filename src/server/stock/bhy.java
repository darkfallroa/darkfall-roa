// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class bhy {
    private final hhc bi = new hhc(0, 1);

    public List MT() {
        Object object;
        Object object2;
        Object object3;
        Document document;
        ArrayList arrayList = kvs.cgy();
        lin lin2 = new lin();
        String string = "xml-files/server/quests/questindex.xml";
        try {
            document = jqv.pK("xml-files/server/quests/questindex.xml");
        }
        catch (kfc kfc2) {
            return arrayList;
        }
        if (document == null) {
            return arrayList;
        }
        Node node = jqv.f("QuestIndex", document);
        if (node == null) {
            assert (false);
            return arrayList;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            assert (false);
            return arrayList;
        }
        Node node2 = jqv.f("ComplexQuests", node);
        List list = jqv.h("ComplexQuest", node2);
        for (Object object4 : list) {
            Object object5 = object4.getAttributes();
            object3 = object5.getNamedItem("Filename");
            if (object3 != null) {
                object2 = object3.getNodeValue();
                try {
                    object = lin2.rF((String)object2);
                    ((SFComplexQuestDefinitionNew)object).QuestEndText = this.k(((SFComplexQuestDefinitionNew)object).QuestEndText, ((SFQuestDefinition)object).Name);
                    ((SFComplexQuestDefinitionNew)object).QuestStartText = this.k(((SFComplexQuestDefinitionNew)object).QuestStartText, ((SFQuestDefinition)object).Name);
                    ((SFComplexQuestDefinitionNew)object).ShortDescription = this.k(((SFComplexQuestDefinitionNew)object).ShortDescription, ((SFQuestDefinition)object).Name);
                    ((SFComplexQuestDefinitionNew)object).Name = this.k(((SFComplexQuestDefinitionNew)object).Name, ((SFQuestDefinition)object).Name);
                    arrayList.add(object);
                    continue;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    assert (false);
                    continue;
                }
            }
            assert (false);
        }
        Node node3 = jqv.f("SimpleQuests", node);
        list = jqv.h("SimpleQuest", node3);
        for (Object object5 : list) {
            object3 = object5.getAttributes();
            object2 = object3.getNamedItem("Filename");
            if (object2 != null) {
                object = object2.getNodeValue();
                try {
                    SFQuestDefinition sFQuestDefinition = lin2.rG((String)object);
                    ((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestEndText = this.k(((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestEndText, sFQuestDefinition.Name);
                    ((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestStartText = this.k(((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestStartText, sFQuestDefinition.Name);
                    ((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestFinishedText = this.k(((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestFinishedText, sFQuestDefinition.Name);
                    ((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestDiaryText = this.k(((SFSimpleQuestDefinitionNew)sFQuestDefinition).QuestDiaryText, sFQuestDefinition.Name);
                    ((SFSimpleQuestDefinitionNew)sFQuestDefinition).ShortDescription = this.k(((SFSimpleQuestDefinitionNew)sFQuestDefinition).ShortDescription, sFQuestDefinition.Name);
                    ((SFSimpleQuestDefinitionNew)sFQuestDefinition).Name = this.k(((SFSimpleQuestDefinitionNew)sFQuestDefinition).Name, sFQuestDefinition.Name);
                    arrayList.add(sFQuestDefinition);
                    continue;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    assert (false);
                    continue;
                }
            }
            assert (false);
        }
        return arrayList;
    }

    private String k(String string, String string2) {
        String string3 = null;
        String string4 = null;
        String string5 = "";
        int n2 = -1;
        int n3 = -1;
        if (string != null && string.contains("{$") && string.contains("}")) {
            while (string.contains("{$")) {
                n2 = string.indexOf("{$");
                n3 = string.indexOf("}");
                try {
                    string3 = string.substring(n2, n3 + 1);
                    string4 = string3.substring(2, string3.length() - 1);
                    if (string4 != null) {
                        for (int i2 = 0; i2 < string4.toCharArray().length; ++i2) {
                            if (!Character.isDigit(string4.toCharArray()[i2])) continue;
                            string5 = string5 + string4.toCharArray()[i2];
                        }
                    } else assert (false);
                }
                catch (NullPointerException nullPointerException) {
                    return string;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    return string;
                }
                if (string4 == null || string4.trim().length() <= 0) continue;
                String string6 = (String)hsj.bwC().get(string4.toLowerCase());
                if (string6 != null) {
                    string = string.replace(string3, string6);
                    continue;
                }
                string = string.replace(string3, "Unknown Area");
                dkh.c(5, this.getClass().getSimpleName(), "setTileName() Quest : " + string2 + " contains as Tile Parameter [" + string4 + "] which is invalid");
            }
        }
        return string;
    }
}

