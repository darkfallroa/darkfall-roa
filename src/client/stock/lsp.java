// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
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
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFDarkfallConfig;

public class lsp {
    public static final String bhsq = "QuestIndex";
    public static final String bhsr = "Filename";
    public static final String bhss = "SimpleQuests";
    public static final String bhst = "SimpleQuest";
    public static final String bhsu = "ComplexQuests";
    public static final String bhsv = "ComplexQuest";
    private XStream bhsw;

    private void aeo() {
        if (this.bhsw != null) {
            return;
        }
        this.bhsw = new XStream(new DomDriver());
        this.bhsw.setClassLoader(NativeClassLoader.Instance);
        Class[] classArray = new Class[]{SFQuestDefinition.class, SFComplexQuestDefinitionNew.class, SFSimpleQuestDefinitionNew.class, SFQuestDefinition$SFResourceAndQuantity.class, SFComplexQuestDefinitionNew$SFSkillRequirement.class, SFQuestDefinition$SFRewards.class, SFQuestMarkerUtil.class};
        this.bhsw.allowTypes(classArray);
        this.bhsw.processAnnotations(classArray);
        this.bhsw.ignoreUnknownElements("outer-class");
    }

    public void aaa(SFQuestDefinition sFQuestDefinition, String string) {
        this.aeo();
        String string2 = this.bhsw.toXML(sFQuestDefinition);
        Document document = lrq.bfy(string2);
        String string3 = SFDarkfallConfig.bprh + "xml-files/server/quests/simple/" + string;
        if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            string3 = SFDarkfallConfig.bprh + "xml-files/server/quests/complex/" + string;
        }
        lrr.aaa(document, new lqo(string3));
    }

    public SFQuestDefinition bgs(String string) {
        return this.bgu("xml-files/server/quests/complex/" + string);
    }

    public SFQuestDefinition bgt(String string) {
        return this.bgu("xml-files/server/quests/simple/" + string);
    }

    public SFQuestDefinition bgu(String string) {
        this.aeo();
        String string2 = "";
        try {
            string2 = lqq.bex(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acf(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new acf(iOException);
        }
        Object object = this.bhsw.fromXML(string2);
        assert (object instanceof SFQuestDefinition);
        return (SFQuestDefinition)object;
    }

    public void aad(List list, List list2) {
        Object object2;
        lrs lrs2 = new lrs();
        Document document = lrs2.qnj();
        Element element = lrs2.aaa(document, bhsq, new nmk(0, 1, 0));
        document.appendChild(element);
        Element element2 = document.createElement(bhsu);
        element.appendChild(element2);
        for (Object object2 : list2) {
            Object object3 = document.createElement(bhsv);
            object3.setAttribute(bhsr, (String)object2);
            element2.appendChild((Node)object3);
        }
        Element element3 = document.createElement(bhss);
        element.appendChild(element3);
        for (Object object3 : list) {
            Element element4 = document.createElement(bhst);
            element4.setAttribute(bhsr, (String)object3);
            element3.appendChild(element4);
        }
        object2 = SFDarkfallConfig.bprh + "xml-files/server/quests/questindex.xml";
        lrr.aaa(document, (String)object2);
    }
}

