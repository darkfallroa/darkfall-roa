// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class lin {
    public static final String lkB = "QuestIndex";
    public static final String lkC = "Filename";
    public static final String lkD = "SimpleQuests";
    public static final String lkE = "SimpleQuest";
    public static final String lkF = "ComplexQuests";
    public static final String lkG = "ComplexQuest";
    private XStream nc;

    private void wZ() {
        if (this.nc != null) {
            return;
        }
        this.nc = new XStream(new DomDriver());
        this.nc.setClassLoader(igi.iQm);
        Annotations.configureAliases(this.nc, SFQuestDefinition.class);
        Annotations.configureAliases(this.nc, SFComplexQuestDefinitionNew.class);
        Annotations.configureAliases(this.nc, SFSimpleQuestDefinitionNew.class);
        Annotations.configureAliases(this.nc, SFQuestDefinition$SFResourceAndQuantity.class);
        Annotations.configureAliases(this.nc, SFComplexQuestDefinitionNew$SFSkillRequirement.class);
        Annotations.configureAliases(this.nc, SFQuestDefinition$SFRewards.class);
    }

    public void a(SFQuestDefinition sFQuestDefinition, String string) {
        this.wZ();
        String string2 = this.nc.toXML(sFQuestDefinition);
        Document document = jqv.pM(string2);
        String string3 = hip.igT + "xml-files/server/quests/simple/" + string;
        if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            string3 = hip.igT + "xml-files/server/quests/complex/" + string;
        }
        gbw.b(document, new jtz(string3));
    }

    public SFQuestDefinition rF(String string) {
        return this.rH("xml-files/server/quests/complex/" + string);
    }

    public SFQuestDefinition rG(String string) {
        return this.rH("xml-files/server/quests/simple/" + string);
    }

    public SFQuestDefinition rH(String string) {
        this.wZ();
        String string2 = "";
        try {
            string2 = kqo.qF(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new iyg(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new iyg(iOException);
        }
        Object object = this.nc.fromXML(string2);
        assert (object instanceof SFQuestDefinition);
        return (SFQuestDefinition)object;
    }

    public void c(List list, List list2) {
        Object object2;
        cuj cuj2 = new cuj();
        Document document = cuj2.ajB();
        Element element = cuj2.a(document, lkB, new hhc(0, 1, 0));
        document.appendChild(element);
        Element element2 = document.createElement(lkF);
        element.appendChild(element2);
        for (Object object2 : list2) {
            Object object3 = document.createElement(lkG);
            object3.setAttribute(lkC, (String)object2);
            element2.appendChild((Node)object3);
        }
        Element element3 = document.createElement(lkD);
        element.appendChild(element3);
        for (Object object3 : list) {
            Element element4 = document.createElement(lkE);
            element4.setAttribute(lkC, (String)object3);
            element3.appendChild(element4);
        }
        object2 = hip.igT + "xml-files/server/quests/" + "questindex.xml";
        gbw.p(document, (String)object2);
    }
}

