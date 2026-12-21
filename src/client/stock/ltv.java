// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$DataType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestAttackerLossCondition;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestWagerDivision;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$ValidationResult;
import spenefett.util.SFDarkfallConfig;

public class ltv {
    private static final nmk bhws = new nmk(3, 10);
    private static final String bhwt = "conquest_config";
    private static final String bhwu = "timer";
    private static final String bhwv = "option_int";
    private static final String bhww = "option_float";
    private static final String bhwx = "option_boolean";
    private static final String bhwy = "option_string";
    private static final String bhwz = "option_enumeration";
    private static final String bhxa = "version_major";
    private static final String bhxb = "version_minor";
    private static final String bhxc = "id";
    private static final String bhxd = "debug";
    private static final String bhxe = "live";
    private static final String bhxf = "value";
    private static final Map bhxg = ner.rzk();

    public void qot() {
        Object object;
        Object object2;
        String string = SFDarkfallConfig.bprh + "/xml-files/server/conquest/conquest_config.xml";
        File file = new File(string);
        if (!file.exists()) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseConfigFile() : XML-File Cannot Be Found!!! File Path = " + string);
            assert (false);
            throw new acg(string);
        }
        Document document = null;
        try {
            object2 = DocumentBuilderFactory.newInstance();
            object = ((DocumentBuilderFactory)object2).newDocumentBuilder();
            document = ((DocumentBuilder)object).parse(file);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseConfigFile() : Exception encountered while creating XML document object!!! Exception Message = " + exception.getMessage());
            assert (false);
            throw new acn(string, exception);
        }
        object2 = document.getDocumentElement();
        object = object2.getAttribute(bhxa);
        String string2 = object2.getAttribute(bhxb);
        int n = 0;
        int n2 = 0;
        try {
            n = Integer.parseInt((String)object);
            n2 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseConfigFile() : Error parsing version number from document! Document Version[" + (String)object + "," + string2 + "]");
            assert (false);
            throw new acp("Unable to parse XML document version string!", numberFormatException);
        }
        nmk nmk2 = new nmk(n, n2);
        if (!nmk2.aab(bhws)) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseConfigFile() : Version number mismatch! Parser " + bhws.toString() + ", Document " + nmk2.toString());
            assert (false);
            throw new acn(string);
        }
        NodeList nodeList = document.getElementsByTagName(bhwu);
        this.aaa(nodeList);
        nodeList = document.getElementsByTagName(bhwv);
        this.aab(nodeList);
        nodeList = document.getElementsByTagName(bhww);
        this.aac(nodeList);
        nodeList = document.getElementsByTagName(bhwx);
        this.aad(nodeList);
        nodeList = document.getElementsByTagName(bhwy);
        this.aae(nodeList);
        nodeList = document.getElementsByTagName(bhwz);
        this.aaf(nodeList);
    }

    private void aaa(NodeList nodeList) {
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            if (node.getNodeType() != 1) continue;
            Element element = (Element)node;
            String string = element.getAttribute(bhxc);
            String string2 = element.getAttribute(bhxe);
            if (string == null || string.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseTimers() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwu, bhxc);
            }
            if (string2 == null || string2.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseTimers() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwu, bhxf);
            }
            SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
            if (sFClanConquestConfig$SettingID == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseTimers() : Unrecognised option encountered! Node = " + node.toString());
                assert (false);
                throw new acp("Unrecognised option encountered! Node = " + node.toString());
            }
            if (((String)bhxg.get((Object)sFClanConquestConfig$SettingID.getDataType())).compareTo(bhwu) != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseTimers() : Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
                assert (false);
                throw new acp("Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
            }
            double d = 0.0;
            try {
                d = Double.parseDouble(string2);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseTimers() : Unparsable timer node encountered! Node = " + node.toString() + ", Time Attribute = " + string2);
                assert (false);
                throw new acp("Invalid timer option value encountered!", numberFormatException);
            }
            SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, d);
            if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseTimers() : Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + d + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
                assert (false);
                throw new acp("Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + d + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
            }
            SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, d);
        }
    }

    private void aab(NodeList nodeList) {
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            if (node.getNodeType() != 1) continue;
            Element element = (Element)node;
            String string = element.getAttribute(bhxc);
            String string2 = element.getAttribute(bhxf);
            if (string == null || string.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseIntegerOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwv, bhxc);
            }
            if (string2 == null || string2.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseIntegerOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwv, bhxf);
            }
            SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
            if (sFClanConquestConfig$SettingID == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseIntegerOptions() : Unrecognised option encountered! Node = " + node.toString());
                assert (false);
                throw new acp("Unrecognised option encountered! Node = " + node.toString());
            }
            if (((String)bhxg.get((Object)sFClanConquestConfig$SettingID.getDataType())).compareTo(bhwv) != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseIntegerOptions() : Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
                assert (false);
                throw new acp("Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
            }
            int n = 0;
            try {
                n = Integer.parseInt(string2);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseIntegerOptions() : Unparsable integer option node encountered! Node = " + node.toString() + ", Time Attribute = " + string2);
                assert (false);
                throw new acp("Invalid integer option value encountered!", numberFormatException);
            }
            SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, n);
            if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseIntegerOptions() : Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + n + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
                assert (false);
                throw new acp("Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + n + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
            }
            SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, n);
        }
    }

    private void aac(NodeList nodeList) {
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            if (node.getNodeType() != 1) continue;
            Element element = (Element)node;
            String string = element.getAttribute(bhxc);
            String string2 = element.getAttribute(bhxf);
            if (string == null || string.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseFloatOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhww, bhxc);
            }
            if (string2 == null || string2.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseFloatOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhww, bhxf);
            }
            SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
            if (sFClanConquestConfig$SettingID == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseFloatOptions() : Unrecognised option encountered! Node = " + node.toString());
                assert (false);
                throw new acp("Unrecognised option encountered! Node = " + node.toString());
            }
            if (((String)bhxg.get((Object)sFClanConquestConfig$SettingID.getDataType())).compareTo(bhww) != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseFloatOptions() : Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
                assert (false);
                throw new acp("Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
            }
            float f = 0.0f;
            try {
                f = Float.parseFloat(string2);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseFloatOptions() : Unparsable float option node encountered! Node = " + node.toString() + ", Time Attribute = " + string2);
                assert (false);
                throw new acp("Invalid float option value encountered!", numberFormatException);
            }
            SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, f);
            if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseFloatOptions() : Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + f + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
                assert (false);
                throw new acp("Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + f + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
            }
            SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, f);
        }
    }

    private void aad(NodeList nodeList) {
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            if (node.getNodeType() != 1) continue;
            Element element = (Element)node;
            String string = element.getAttribute(bhxc);
            String string2 = element.getAttribute(bhxf);
            if (string == null || string.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseBooleanOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwx, bhxc);
            }
            if (string2 == null || string2.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseBooleanOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwx, bhxf);
            }
            SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
            if (sFClanConquestConfig$SettingID == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseBooleanOptions() : Unrecognised option encountered! Node = " + node.toString());
                assert (false);
                throw new acp("Unrecognised option encountered! Node = " + node.toString());
            }
            if (((String)bhxg.get((Object)sFClanConquestConfig$SettingID.getDataType())).compareTo(bhwx) != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseBooleanOptions() : Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
                assert (false);
                throw new acp("Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
            }
            boolean bl = this.bhs(string2);
            SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, bl);
            if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseBooleanOptions() : Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + bl + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
                assert (false);
                throw new acp("Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + bl + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
            }
            SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, bl);
        }
    }

    private void aae(NodeList nodeList) {
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            if (node.getNodeType() != 1) continue;
            Element element = (Element)node;
            String string = element.getAttribute(bhxc);
            String string2 = element.getAttribute(bhxf);
            if (string == null || string.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseStringOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwy, bhxc);
            }
            if (string2 == null || string2.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseStringOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwy, bhxf);
            }
            SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
            if (sFClanConquestConfig$SettingID == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseStringOptions() : Unrecognised option encountered! Node = " + node.toString());
                assert (false);
                throw new acp("Unrecognised option encountered! Node = " + node.toString());
            }
            if (((String)bhxg.get((Object)sFClanConquestConfig$SettingID.getDataType())).compareTo(bhwy) != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseStringOptions() : Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
                assert (false);
                throw new acp("Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
            }
            SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, string2);
            if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseStringOptions() : Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + string2 + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
                assert (false);
                throw new acp("Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + string2 + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
            }
            SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, string2);
        }
    }

    private void aaf(NodeList nodeList) {
        for (int i = 0; i < nodeList.getLength(); ++i) {
            SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult;
            Node node = nodeList.item(i);
            if (node.getNodeType() != 1) continue;
            Element element = (Element)node;
            String string = element.getAttribute(bhxc);
            String string2 = element.getAttribute(bhxf);
            if (string == null || string.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseEnumerationOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwz, bhxc);
            }
            if (string2 == null || string2.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseEnumerationOptions() : Invalid attributes encountered! Node = " + node.toString());
                assert (false);
                throw new act(bhwz, bhxf);
            }
            SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
            if (sFClanConquestConfig$SettingID == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseEnumerationOptions() : Unrecognised option encountered! Node = " + node.toString());
                assert (false);
                throw new acp("Unrecognised option encountered! Node = " + node.toString());
            }
            if (((String)bhxg.get((Object)sFClanConquestConfig$SettingID.getDataType())).compareTo(bhwz) != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseEnumerationOptions() : Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
                assert (false);
                throw new acp("Data-type mismatch encountered! Node = " + node.toString() + ", Expected Data Type = " + sFClanConquestConfig$SettingID.getDataType().name());
            }
            Enum enum_ = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseByName(string2);
            if (enum_ == null) {
                enum_ = SFClanConquestConfig$SFClanConquestWagerDivision.getWagerDivisionByName(string2);
            }
            if (enum_ == null) {
                enum_ = SFClanConquestConfig$SFClanConquestAttackerLossCondition.getLossConditionByName(string2);
            }
            if ((sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, enum_)) != SFClanConquestConfig$ValidationResult.VALIDATED) {
                nhv.aav(5, this.getClass().getSimpleName(), "parseEnumerationOptions() : Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + string2 + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
                assert (false);
                throw new acp("Validation failed for setting '" + sFClanConquestConfig$SettingID.getTagName() + "'... Value = " + string2 + "... ValidationResult = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult));
            }
            SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, enum_);
        }
    }

    private boolean bhs(String string) {
        if ("false".compareToIgnoreCase(string) == 0 || "true".compareToIgnoreCase(string) == 0) {
            return Boolean.parseBoolean(string);
        }
        throw new acp("String cannot be parsed to a valid boolean value! String = " + string);
    }

    static {
        bhxg.put(SFClanConquestConfig$DataType.TIMER, bhwu);
        bhxg.put(SFClanConquestConfig$DataType.INTEGER, bhwv);
        bhxg.put(SFClanConquestConfig$DataType.FLOAT, bhww);
        bhxg.put(SFClanConquestConfig$DataType.BOOLEAN, bhwx);
        bhxg.put(SFClanConquestConfig$DataType.STRING, bhwy);
        bhxg.put(SFClanConquestConfig$DataType.ENUMERATION, bhwz);
        bhxg.put(SFClanConquestConfig$DataType.INTEGER_ARRAY, bhwy);
    }
}

