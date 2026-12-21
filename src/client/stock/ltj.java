// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;
import spenefett.util.SFDarkfallConfig;

public class ltj {
    private static final nmk bhud = new nmk(1, 0);
    private static final String bhue = "xp_gain_config";
    private static final String bhuf = "modifier";
    private static final String bhug = "version_major";
    private static final String bhuh = "version_minor";
    private static final String bhui = "category";
    private static final String bhuj = "value";

    private ltj() {
    }

    public static void ckp() {
        Object object;
        Object object2;
        String string = SFDarkfallConfig.bprh + "/xml-files/server/gamelogicinfo/xp_gain_config.xml";
        File file = new File(string);
        if (!file.exists()) {
            nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : XML-File Cannot Be Found!!! File Path = " + string);
            assert (false);
            return;
        }
        Document document = null;
        try {
            object2 = DocumentBuilderFactory.newInstance();
            object = ((DocumentBuilderFactory)object2).newDocumentBuilder();
            document = ((DocumentBuilder)object).parse(file);
        }
        catch (Exception exception) {
            nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : Exception encountered while creating XML document object!!! Exception Message = " + exception.getMessage());
            assert (false);
            return;
        }
        object2 = document.getDocumentElement();
        object = object2.getAttribute(bhug);
        String string2 = object2.getAttribute(bhuh);
        int n = 0;
        int n2 = 0;
        try {
            n = Integer.parseInt((String)object);
            n2 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : Error parsing version number from document! Document Version[" + (String)object + "," + string2 + "]");
            assert (false);
            return;
        }
        nmk nmk2 = new nmk(n, n2);
        if (!nmk2.aab(bhud)) {
            nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : Version number mismatch! Parser " + bhud.toString() + ", Document " + nmk2.toString());
            assert (false);
            return;
        }
        NodeList nodeList = object2.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            if (nodeList.item(i).getNodeType() != 1) continue;
            Element element = (Element)nodeList.item(i);
            if (element.getTagName().compareTo(bhuf) != 0) {
                nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : Unexpected Element Node Encountered!!!... Node Tag = " + element.getTagName());
                continue;
            }
            SFXPGainCategories sFXPGainCategories = SFXPGainCategories.valueOf(element.getAttribute(bhui));
            if (sFXPGainCategories == null) {
                nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : Bad Category Attribute Encountered!!!... Node Tag = " + element.getTagName() + ", Category Attribute = " + element.getAttribute(bhui));
                continue;
            }
            try {
                float f = Float.parseFloat(element.getAttribute(bhuj));
                if (f <= 0.0f) {
                    nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : Invalid Value Encountered!!!... Node Tag = " + element.getTagName() + ", Category = " + String.valueOf((Object)sFXPGainCategories) + ", Value = " + f);
                    continue;
                }
                SFSkillConstants.aaa(sFXPGainCategories, f);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, ltj.class.getSimpleName(), "loadConfiguration() : Bad Value Attribute Encountered!!!... Node Tag = " + element.getTagName() + ", Category = " + String.valueOf((Object)sFXPGainCategories) + ", Value Attribute = " + element.getAttribute(bhuj));
            }
        }
    }
}

