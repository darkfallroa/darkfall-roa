// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class and {
    public static String[] fik = new String[]{"s_Shrapnel"};
    public static String[] fil = new String[]{"s_Impulse"};

    public static final String aee(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        block3: for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            switch (c) {
                case '\"': 
                case '\'': 
                case '\\': {
                    stringBuilder.append('\\');
                    stringBuilder.append(c);
                    continue block3;
                }
                default: {
                    stringBuilder.append(c);
                }
            }
        }
        return stringBuilder.toString();
    }

    public static Element aef(String string) {
        Document document = lrq.bfy(string);
        if (document == null) {
            return null;
        }
        return document.getDocumentElement();
    }

    private static List aaa(Element element, String string) {
        NodeList nodeList = element.getChildNodes();
        LinkedList linkedList = ner.rzo();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            if (!(node instanceof Element) || node.getParentNode() != element || !node.getNodeName().equals(string)) continue;
            linkedList.add((Element)node);
        }
        return linkedList;
    }

    private static final bgw[] aaa(Element element) {
        List list = and.aaa(element, "Annotation");
        bgw[] bgwArray = new bgw[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            Element element2 = (Element)list.get(i);
            if (!element2.hasAttribute("ID")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: ID attribute missing");
                return null;
            }
            if (!element2.hasAttribute("Text")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: Text attribute missing");
                return null;
            }
            if (!element2.hasAttribute("ResourceType")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: ResourceType attribute missing");
                return null;
            }
            if (!element2.hasAttribute("Position")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: Position attribute missing");
                return null;
            }
            if (!element2.hasAttribute("UserAnnotation")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: UserAnnotation attribute missing");
                return null;
            }
            bgw bgw2 = new bgw();
            try {
                bgw2.ID = Integer.parseInt(element2.getAttribute("ID"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: ID attribute is invalid");
                return null;
            }
            bgw2.gnq = element2.getAttribute("Text");
            try {
                bgw2.ResourceType = Integer.parseInt(element2.getAttribute("ResourceType"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: ResourceType attribute is invalid");
                return null;
            }
            try {
                bgw2.Position = SFVector3.parseVector3(element2.getAttribute("Position"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: Position attribute is invalid");
            }
            try {
                bgw2.gnr = Integer.parseInt(element2.getAttribute("UserAnnotation")) != 0;
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "annotationsFromXML: UserAnnotation attribute is invalid");
            }
            bgwArray[i] = bgw2;
        }
        return bgwArray;
    }

    private static boolean aaa(bgw bgw2, Document document, Element element) {
        if (bgw2.gnq == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "annotationToXML: Text is null");
            return false;
        }
        if (bgw2.Position == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "annotationToXML: Position is null");
            return false;
        }
        Element element2 = document.createElement("Annotation");
        element2.setAttribute("ID", "" + bgw2.ID);
        element2.setAttribute("Text", bgw2.gnq);
        element2.setAttribute("ResourceType", "" + bgw2.ResourceType);
        element2.setAttribute("Position", bgw2.Position.toString());
        element2.setAttribute("UserAnnotation", bgw2.gnr ? "true" : "false");
        element.appendChild(element2);
        return true;
    }

    private static final String aab(bgw[] bgwArray) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        Element element = document.createElement("Annotations");
        for (bgw bgw2 : bgwArray) {
            if (and.aaa(bgw2, document, element)) continue;
            return null;
        }
        document.appendChild(element);
        return lrr.aac(document);
    }

    private static final mbi aab(Element element) {
        mbi mbi2 = new mbi();
        List list = and.aaa(element, "Skill");
        mbi2.bjbo = new float[list.size()];
        mbi2.xqc = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            float f;
            int n;
            Element element2 = (Element)list.get(i);
            if (!element2.hasAttribute("Name")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "skillsFromXML: Name attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("Level")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "skillsFromXML: Level attribute is missing");
                return null;
            }
            String string = element2.getAttribute("Name");
            if (fik.length == fil.length) {
                for (n = 0; n < fik.length; ++n) {
                    if (!fik[n].toLowerCase().equals(string.toLowerCase())) continue;
                    string = fil[n];
                }
            }
            if ((n = SFGamelogicInfo.sbz().arm(string)) <= 0) {
                nhv.aav(5, "SFPersistenceSQLConversion", "skillsFromXML: Invalid SkillName '" + string + "'");
                return null;
            }
            try {
                f = Float.parseFloat(element2.getAttribute("Level"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "skillsFromXML: Level attribute is invalid");
                return null;
            }
            mbi2.bjbo[i] = f;
            mbi2.xqc[i] = n;
        }
        return mbi2;
    }

    private static final String aaa(mbi mbi2) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            nhv.aav(5, "SFPersistenceSQLConversion", "toString: Error parsing skill XML: " + parserConfigurationException.getMessage());
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        if (mbi2.bjbo.length != mbi2.xqc.length) {
            nhv.aav(5, "SFPersistenceSQLConversion", "toString: SkillLevels.length " + mbi2.bjbo.length + ", SkillTypes.length " + mbi2.xqc.length);
            assert (false);
            return null;
        }
        Element element = document.createElement("Skills");
        document.appendChild(element);
        for (int i = 0; i < mbi2.bjbo.length; ++i) {
            String string;
            if (mbi2.xqc[i] == 0 || (string = SFGamelogicInfo.sbz().dww(mbi2.xqc[i])) == null) continue;
            Element element2 = document.createElement("Skill");
            element2.setAttribute("Name", string);
            element2.setAttribute("Level", "" + mbi2.bjbo[i]);
            element.appendChild(element2);
        }
        return lrr.aac(document);
    }

    private static mbc[] aac(Element element) {
        List list = and.aaa(element, "ActiveQuest");
        mbc[] mbcArray = new mbc[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            Element element2 = (Element)list.get(i);
            if (!element2.hasAttribute("SubQuestPart")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: SubQuestPart attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("KilledResourceTypes")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledResourceTypes attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("KilledCounters")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledCounters attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("CurrentTimer")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: CurrentTimer attribute is missing");
                return null;
            }
            mbc mbc2 = new mbc();
            mbc2.ajkl = Integer.parseInt(element2.getAttribute("QuestID"));
            if (element2.hasAttribute("NPCName")) {
                mbc2.kww = element2.getAttribute("NPCName");
            }
            try {
                mbc2.bjar = Integer.parseInt(element2.getAttribute("SubQuestPart"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: SubQuestPart attribute is invalid");
                return null;
            }
            try {
                mbc2.bjas = and.aeh(element2.getAttribute("KilledResourceTypes"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledResourceTypes attribute is invalid");
                return null;
            }
            try {
                mbc2.bjat = and.aeh(element2.getAttribute("KilledCounters"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledCounters attribute is invalid");
                return null;
            }
            try {
                mbc2.ajlg = and.aeh(element2.getAttribute("CurrentTimer"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: CurrentTimer attribute is invalid");
                return null;
            }
            mbcArray[i] = mbc2;
        }
        return mbcArray;
    }

    private static boolean aaa(mbc mbc2, Document document, Element element) {
        if (mbc2.ajlg == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestToXML: CurrentTimer is null");
            return false;
        }
        if (mbc2.bjat == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestToXML: KilledCounters is null");
            return false;
        }
        if (mbc2.bjas == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "activeQuestToXML: KilledResourceTypes is null");
            return false;
        }
        Element element2 = document.createElement("ActiveQuest");
        element2.setAttribute("QuestID", "" + mbc2.ajkl);
        if (mbc2.kww != null) {
            element2.setAttribute("NPCName", mbc2.kww);
        }
        element2.setAttribute("SubQuestPart", "" + mbc2.bjar);
        element2.setAttribute("KilledResourceTypes", and.aag(mbc2.bjas));
        element2.setAttribute("KilledCounters", and.aag(mbc2.bjat));
        element2.setAttribute("CurrentTimer", and.aag(mbc2.ajlg));
        element.appendChild(element2);
        return true;
    }

    private static final String aaa(mbc[] mbcArray) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        Element element = document.createElement("ActiveQuests");
        document.appendChild(element);
        for (mbc mbc2 : mbcArray) {
            if (and.aaa(mbc2, document, element)) continue;
            return null;
        }
        return lrr.aac(document);
    }

    private static final mcg[] aeg(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, "|");
        mcg[] mcgArray = new mcg[stringTokenizer.countTokens()];
        for (int i = 0; i < mcgArray.length; ++i) {
            String string2 = stringTokenizer.nextToken();
            int n = string2.indexOf(44);
            if (n < 0) {
                nhv.aav(5, "SFPersistenceSQLConversion", "questPartsFromString: Invalid QuestPart token '" + string2 + "'");
                return null;
            }
            mcg mcg2 = new mcg();
            try {
                mcg2.ajkl = Integer.parseInt(string2.substring(0, n));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "questPartsFromString: Invalid QuestID in token '" + string2 + "'");
                return null;
            }
            try {
                mcg2.bjdc = Integer.parseInt(string2.substring(n + 1));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "questPartsFromString: Invalid PartID in token '" + string2 + "'");
                return null;
            }
            mcgArray[i] = mcg2;
        }
        return mcgArray;
    }

    private static final String aaa(mcg[] mcgArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < mcgArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append('|');
            }
            stringBuilder.append(mcgArray[i].ajkl);
            stringBuilder.append(",");
            stringBuilder.append(mcgArray[i].bjdc);
        }
        return stringBuilder.toString();
    }

    private static boolean aaa(mci mci2, Document document, Element element) {
        if (mci2.bjdd == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "skillExtensionToXML: ExtensionOrdinals is null");
            return false;
        }
        String string = SFGamelogicInfo.sbz().dww(mci2.SkillType);
        if (string == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "skillExtensionToXML: SkillType is invalid");
            return false;
        }
        Element element2 = document.createElement("SkillExtension");
        element2.setAttribute("Name", string);
        element2.setAttribute("Type", "" + mci2.SkillType);
        String string2 = and.aag(mci2.bjdd);
        element2.setAttribute("Ordinals", string2);
        element.appendChild(element2);
        return true;
    }

    private static final String aaa(mci[] mciArray) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        Element element = document.createElement("SkillExtensions");
        document.appendChild(element);
        for (mci mci2 : mciArray) {
            if (and.aaa(mci2, document, element)) continue;
            return null;
        }
        return lrr.aac(document);
    }

    private static final mci aad(Element element) {
        if (!element.hasAttribute("Type")) {
            nhv.aav(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Type attribute is missing");
            return null;
        }
        if (!element.hasAttribute("Ordinals")) {
            nhv.aav(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Ordinals attribute is missing");
            return null;
        }
        mci mci2 = new mci();
        try {
            mci2.SkillType = Integer.parseInt(element.getAttribute("Type"));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Type attribute is invalid");
            return null;
        }
        try {
            mci2.bjdd = and.aeh(element.getAttribute("Ordinals"));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Ordinals attribute is invalid");
        }
        return mci2;
    }

    private static final mci[] aae(Element element) {
        List list = and.aaa(element, "SkillExtension");
        mci[] mciArray = new mci[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            Element element2 = (Element)list.get(i);
            mci mci2 = and.aad(element2);
            if (mci2 == null) {
                return null;
            }
            mciArray[i] = mci2;
        }
        return mciArray;
    }

    private static final String aag(int[] nArray) {
        if (nArray == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "toString: int[] array is null");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(nArray[i]);
        }
        return stringBuilder.toString();
    }

    private static final String aaa(boolean[] blArray) {
        if (blArray == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "toString: boolean[] array is null");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < blArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(blArray[i]);
        }
        return stringBuilder.toString();
    }

    private static Object aaf(Object object) {
        if (object == null) {
            throw new Exception("null is not allowed");
        }
        return object;
    }

    private static final int[] aeh(String string) {
        if (string == null) {
            throw new NumberFormatException("String is null");
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        int[] nArray = new int[stringTokenizer.countTokens()];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = Integer.parseInt(stringTokenizer.nextToken());
        }
        return nArray;
    }

    private static final int[] aei(String string) {
        if (string == null) {
            throw new NumberFormatException("String is null");
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 0; i <= stringTokenizer.countTokens(); ++i) {
            String string2 = stringTokenizer.nextToken();
            if (string2.equalsIgnoreCase("true")) {
                arrayList.add(i);
                continue;
            }
            if (string2.equalsIgnoreCase("false")) continue;
            arrayList.add(Integer.parseInt(string2));
        }
        int[] nArray = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            nArray[i] = (Integer)arrayList.get(i);
        }
        return nArray;
    }

    private static final String aaa(SFColorRGBA sFColorRGBA) {
        return sFColorRGBA.toString();
    }

    private static final mbf[] aaf(Element element) {
        List list = and.aaa(element, "Feature");
        mbf[] mbfArray = new mbf[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            mbf mbf2;
            Element element2 = (Element)list.get(i);
            mbfArray[i] = mbf2 = new mbf(element2.getAttribute("Value"));
        }
        return mbfArray;
    }

    private static final String aaa(mbf[] mbfArray) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        Element element = document.createElement("Features");
        document.appendChild(element);
        for (mbf mbf2 : mbfArray) {
            if (mbf2.bjbm == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "toString: FeatureData is null");
                return null;
            }
            Element element2 = document.createElement("Feature");
            element2.setAttribute("Value", mbf2.bjbm);
            element.appendChild(element2);
        }
        return lrr.aac(document);
    }

    public static final afm[] aag(Element element) {
        List list = and.aaa(element, "Attribute");
        afm[] afmArray = new afm[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            int n;
            Element element2 = (Element)list.get(i);
            if (!element2.hasAttribute("Type")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "attributesFromXML: Type attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("Data")) {
                nhv.aav(5, "SFPersistenceSQLConversion", "attributesFromXML: Data attribute is missing");
                return null;
            }
            try {
                n = Integer.parseInt(element2.getAttribute("Type"));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPersistenceSQLConversion", "attributesFromXML: Type attribute is invalid");
                return null;
            }
            afm afm2 = null;
            switch (SFAttributeTypes.adw(n)) {
                case 0: {
                    afm2 = new afs();
                    break;
                }
                case 1: {
                    afm2 = new aft();
                    break;
                }
                case 2: {
                    afm2 = new afu();
                    break;
                }
                case 3: {
                    afm2 = new afx();
                    break;
                }
                case 4: {
                    afm2 = new afw();
                    break;
                }
                case 5: {
                    break;
                }
                case 6: {
                    afm2 = new agj();
                    break;
                }
                case 7: {
                    afm2 = new agi();
                    break;
                }
                case 8: {
                    afm2 = new SFRuneBookPositions();
                }
            }
            String string = element2.getAttribute("Data");
            if (afm2 == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "attributesFromXML: Type " + n + " Data '" + string + "' has unhandled attribute data type");
                return null;
            }
            afm2.setType(n);
            if (!afm2.acd(string)) {
                nhv.aav(5, "SFPersistenceSQLConversion", "attributesFromXML: Data attribute '" + string + "' is invalid for attribute type " + n + " Class " + afm2.getClass().getSimpleName());
                return null;
            }
            afmArray[i] = afm2;
        }
        return afmArray;
    }

    public static String aab(afm[] afmArray) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        Element element = document.createElement("Inventory");
        document.appendChild(element);
        for (int i = 0; i < afmArray.length; ++i) {
            if (and.aaa(afmArray[i], document, element)) continue;
            return null;
        }
        return lrr.aac(document);
    }

    private static boolean aaa(afm afm2, Document document, Element element) {
        Element element2 = document.createElement("Attribute");
        String string = SFAttributeTypes.adx(afm2.getType());
        if (string == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "attributeToXML: Attribute type is invalid: " + String.valueOf(afm2));
        }
        element2.setAttribute("Type", "" + afm2.getType());
        element2.setAttribute("Data", afm2.ang());
        element.appendChild(element2);
        return true;
    }

    private static final String aac(afm[] afmArray) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        Element element = document.createElement("Attributes");
        document.appendChild(element);
        for (afm afm2 : afmArray) {
            if (and.aaa(afm2, document, element)) continue;
            return null;
        }
        return lrr.aac(document);
    }

    private static mcc aah(Element element) {
        mcc mcc2 = null;
        NodeList nodeList = element.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Element element2;
            if (!(nodeList.item(i) instanceof Element) || !(element2 = (Element)nodeList.item(i)).getNodeName().equals("Item")) continue;
            if (mcc2 != null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: Multiple Item nodes");
                return null;
            }
            mcc2 = and.aai((Element)nodeList.item(i));
            if (mcc2 != null) continue;
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: Couldn't convert Item");
            return null;
        }
        return mcc2;
    }

    private static mcc aai(Element element) {
        if (!element.hasAttribute("RT")) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: RT attribute is missing");
            return null;
        }
        if (!element.hasAttribute("PID")) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: PID attribute is missing");
            return null;
        }
        if (!element.hasAttribute("Q")) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: Q attribute is missing");
            return null;
        }
        if (!element.hasAttribute("GUID")) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: GUID attribute is missing");
            return null;
        }
        if (!element.hasAttribute("LSN")) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: LSN attribute is missing");
            return null;
        }
        mcc mcc2 = new mcc();
        mcc2.bjcx = element.getAttribute("RT");
        try {
            mcc2.gpd = Integer.parseInt(element.getAttribute("PID"));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: PID attribute is invalid");
            return null;
        }
        try {
            mcc2.gjm = Integer.parseInt(element.getAttribute("Q"));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: Q attribute is invalid");
            return null;
        }
        try {
            mcc2.gpe = Integer.parseInt(element.getAttribute("LSN"));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: LSN attribute is invalid");
            return null;
        }
        try {
            mcc2.bjcy = Integer.parseInt(element.getAttribute("RBSP"));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: RBSP attribute is invalid");
        }
        mcc2.ili = SFGUID.fromString(element.getAttribute("GUID"));
        if (mcc2.ili == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: GUID attribute is invalid");
            return null;
        }
        List list = and.aaa(element, "Attributes");
        if (list.size() == 1) {
            mcc2.caq = and.aag((Element)list.get(0));
            if (mcc2.caq == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: Attributes element is invalid");
                return null;
            }
        }
        if ((list = and.aaa(element, "Item")).size() > 0) {
            mcc2.bjda = new mcc[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                mcc2.bjda[i] = and.aai((Element)list.get(i));
                if (mcc2.bjda[i] != null) continue;
                nhv.aav(5, "SFPersistenceSQLConversion", "inventoryFromXML: ChildItem " + i + " is invalid");
                return null;
            }
        }
        return mcc2;
    }

    private static boolean aaa(mcc mcc2, Document document, Element element) {
        if (mcc2.ili == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "inventoryItemToXML: ItemGUID is null");
            return false;
        }
        Element element2 = document.createElement("Item");
        element2.setAttribute("RT", mcc2.bjcx);
        element2.setAttribute("PID", "" + mcc2.gpd);
        element2.setAttribute("Q", "" + mcc2.gjm);
        element2.setAttribute("LSN", "" + mcc2.gpe);
        element2.setAttribute("RBSP", "" + mcc2.bjcy);
        element2.setAttribute("GUID", mcc2.ili.toString());
        if (mcc2.caq != null) {
            Element element3 = document.createElement("Attributes");
            for (int i = 0; i < mcc2.caq.length; ++i) {
                if (and.aaa(mcc2.caq[i], document, element3)) continue;
                return false;
            }
            element2.appendChild(element3);
        }
        if (mcc2.bjda != null) {
            for (int i = 0; i < mcc2.bjda.length; ++i) {
                if (and.aaa(mcc2.bjda[i], document, element2)) continue;
                return false;
            }
        }
        element.appendChild(element2);
        return true;
    }

    public static final String aaa(mcc mcc2) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        Element element = document.createElement("Inventory");
        document.appendChild(element);
        if (!and.aaa(mcc2, document, element)) {
            return null;
        }
        return lrr.aac(document);
    }

    public static final boolean aaa(mcw mcw2, Map map2) {
        String string;
        Object object;
        mcg[] mcgArray;
        Object object2;
        if (mcw2.avw() == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: PlayerFirstName is null");
            return false;
        }
        map2.put("FirstName", "'" + and.aee(mcw2.avw()) + "'");
        if (mcw2.avy() == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: PlayerLastName is null");
            return false;
        }
        map2.put("LastName", "'" + and.aee(mcw2.avy()) + "'");
        int n = SFDarkfallConstants.aaq(SFDarkfallConstants.aap(mcw2.axs()));
        if (n == 0) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not get race from resourcetype " + mcw2.axs());
            return false;
        }
        map2.put("Race", "" + n);
        int n2 = SFDarkfallConstants.aaq(mcw2.axs());
        if (n2 == 0) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not get gender from resourcetype " + mcw2.axs());
            return false;
        }
        map2.put("Gender", "" + n2);
        map2.put("Alignment", "" + mcw2.aqf());
        mcl mcl2 = mcw2.qst();
        if (mcl2 == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: SpawnInfo is null");
            return false;
        }
        if (mcl2.bvx() == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: CurrentBindStoneGUID is null, defaulting");
            map2.put("CurrentBindStoneGUID", "'" + and.aee(SFGUID.DUMMY_GUID.toString()) + "'");
        } else {
            map2.put("CurrentBindStoneGUID", "'" + and.aee(mcl2.bvx().toString()) + "'");
        }
        if (mcl2.bvy() == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: CurrentSpawnPosition is null");
            return false;
        }
        map2.put("CurrentSpawnPosition", "'" + and.aee(mcl2.bvy().toString()) + "'");
        if (mcl2.bvz() == null) {
            map2.put("CurrentCampPosition", "'" + and.aee(SFVector3.ZERO.toString()) + "'");
        } else {
            map2.put("CurrentCampPosition", "'" + and.aee(mcl2.bvz().toString()) + "'");
        }
        map2.put("UnderWaterBindstone", "" + (mcl2.bwb() ? 1 : 0));
        map2.put("BindStoneType", "" + mcl2.bvu());
        if (mcl2.bvv() == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: BindStoneName is null");
            return false;
        }
        map2.put("BindStoneName", "'" + and.aee(mcl2.bvv()) + "'");
        map2.put("CampSite", "" + (mcl2.bwc() ? 1 : 0));
        map2.put("LastQuestSolved", "" + mcw2.qsy());
        map2.put("RumourPoints", "" + mcw2.buh());
        mbc[] mbcArray = mcw2.qsu();
        if (mbcArray == null) {
            map2.put("ActiveQuests", "null");
        } else {
            object2 = and.aaa(mbcArray);
            if (object2 == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert ActiveQuests to string");
                return false;
            }
            map2.put("ActiveQuests", "'" + and.aee((String)object2) + "'");
        }
        object2 = mcw2.qsv();
        if (object2 == null) {
            map2.put("SolvedQuests", "null");
        } else {
            mcgArray = and.aag((int[])object2);
            if (mcgArray == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert SolvedQuests to string");
                return false;
            }
            map2.put("SolvedQuests", "'" + and.aee((String)mcgArray) + "'");
        }
        mcgArray = mcw2.qsw();
        if (mcgArray == null) {
            map2.put("CanceledQuests", "null");
        } else {
            object = and.aaa(mcgArray);
            if (object == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert CanceledQuests to string");
                return false;
            }
            map2.put("CanceledQuests", "'" + and.aee((String)object) + "'");
        }
        mcgArray = mcw2.qsx();
        if (mcgArray == null) {
            map2.put("FailedQuests", "null");
        } else {
            object = and.aaa(mcgArray);
            if (object == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert FailedQuests to string");
                return false;
            }
            map2.put("FailedQuests", "'" + and.aee((String)object) + "'");
        }
        object = mcw2.ays();
        if (object == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Annotations is null, defaulting");
            object = new bgw[]{};
        }
        if ((string = and.aab(object)) == null) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Annotations to string");
            return false;
        }
        map2.put("Annotations", "'" + and.aee(string) + "'");
        int[] nArray = mcw2.awr();
        int n3 = 0;
        Object object3 = mcw2.awr();
        int n4 = ((int[])object3).length;
        for (int i = 0; i < n4; ++i) {
            Integer n5 = object3[i];
            nArray[n3] = n5;
            ++n3;
        }
        if (nArray.length == 0) {
            map2.put("AvailableTitles", "null");
        } else {
            object3 = and.aag(nArray);
            if (object3 == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert AvailableTitles to string");
                return false;
            }
            map2.put("AvailableTitles", "'" + and.aee((String)object3) + "'");
        }
        return true;
    }

    public static final boolean aaa(mbe mbe2, Map map2) {
        String string;
        if (mbe2.bjbc != null) {
            string = and.aaa(mbe2.bjbc);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Features to string");
                return false;
            }
        } else {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Features is null");
            return false;
        }
        map2.put("Features", "'" + and.aee(string) + "'");
        if (mbe2.caq != null) {
            string = and.aac(mbe2.caq);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Attributes to string");
                return false;
            }
            map2.put("Attributes", "'" + and.aee(string) + "'");
        } else {
            map2.put("Attributes", "null");
        }
        if (mbe2.ajdd != null) {
            string = and.aaa(mbe2.ajdd);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Skills to string");
                return false;
            }
            map2.put("Skills", "'" + and.aee(string) + "'");
        } else {
            map2.put("Skills", "null");
        }
        if (mbe2.bjbe != null) {
            string = and.aaa(mbe2.bjbe);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert InventoryItemTree to string");
                return false;
            }
            map2.put("Backpack", "'" + and.aee(string) + "'");
        } else {
            map2.put("Backpack", "null");
        }
        if (mbe2.bjbf != null) {
            string = and.aaa(mbe2.bjbf);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert BankItemTree to string");
                return false;
            }
            map2.put("Bank", "'" + and.aee(string) + "'");
        } else {
            map2.put("Bank", "null");
        }
        if (mbe2.bjbg != null) {
            string = and.aaa(mbe2.bjbg);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert BankItemTree2 to string");
                return false;
            }
            map2.put("Bank2", "'" + and.aee(string) + "'");
        } else {
            map2.put("Bank2", "null");
        }
        if (mbe2.gsx != null) {
            string = and.aaa(mbe2.gsx);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert HairColor to string");
                return false;
            }
        } else {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: HairColor is null");
            return false;
        }
        map2.put("HairColor", "'" + and.aee(string) + "'");
        if (mbe2.gsy != null) {
            string = and.aaa(mbe2.gsy);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert SkinColor to string");
                return false;
            }
            map2.put("SkinColor", "'" + and.aee(string) + "'");
        } else {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: SkinColor is null");
        }
        if (mbe2.bjbi != null) {
            string = mbe2.bjbi;
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert GlobalCurrency to string");
                return false;
            }
            map2.put("GlobalCurrency", "'" + and.aee(string) + "'");
        } else {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: GlobalCurrency is null");
        }
        return true;
    }

    public static final boolean aaa(mcj mcj2, Map map2) {
        if (mcj2.bjde != null) {
            String string = and.aaa(mcj2.bjde);
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert SkillExtensions to string");
                return false;
            }
            map2.put("SkillExtensions", "'" + and.aee(string) + "'");
        } else {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: SkillExtensions is null");
        }
        return true;
    }

    public static final boolean aaa(mcv mcv2, Map map2) {
        if (mcv2.ljw() != null) {
            String string = and.aag(mcv2.ljw());
            if (string == null) {
                nhv.aav(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Achievements to string");
                return false;
            }
            map2.put("Achievements", "'" + and.aee(string) + "'");
        } else {
            nhv.aav(3, "SFPersistenceSQLConversion", "storableToSQL: Achievements is null");
            map2.put("Achievements", "null");
        }
        map2.put("ActiveAchievement", "" + mcv2.buo());
        map2.put("LastAchievementChangeTime", "" + mcv2.but());
        map2.put("LastTimeOnline", "" + mcv2.bad());
        return true;
    }

    public static final boolean aab(mcv mcv2, Map map2) {
        try {
            String string = (String)map2.remove("Achievements");
            if (string == null) {
                mcv2.aby(null);
            } else {
                mcv2.aby(and.aeh(string));
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert Achievements");
            return false;
        }
        try {
            mcv2.crt(Integer.parseInt((String)map2.remove("ActiveAchievement")));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert ActiveAchievement");
            return false;
        }
        try {
            mcv2.aap(Long.parseLong((String)map2.remove("LastAchievementChangeTime")));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert LastAchievementChangeTime");
            return false;
        }
        try {
            mcv2.aah(Long.parseLong((String)map2.remove("LastTimeOnline")));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert LastTimeOnline");
            return false;
        }
        return true;
    }

    public static final boolean aab(mcj mcj2, Map map2) {
        try {
            String string = (String)map2.remove("SkillExtensions");
            mcj2.bjde = string == null ? null : and.aae(and.aef(string));
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableFromSQL: " + String.valueOf(exception));
            return false;
        }
        return true;
    }

    public static final boolean aab(mcw mcw2, Map map2) {
        try {
            mcw2.acw((String)and.aaf((String)map2.remove("FirstName")));
            mcw2.acx((String)and.aaf((String)map2.remove("LastName")));
            int n = Integer.parseInt((String)and.aaf((String)map2.remove("Race")));
            int n2 = Integer.parseInt((String)and.aaf((String)map2.remove("Gender")));
            int n3 = SFDarkfallConstants.aag(n, n2);
            mcw2.agj(n3);
            mcw2.afb(Integer.parseInt((String)and.aaf((String)map2.remove("Alignment"))));
            mcl mcl2 = new mcl();
            mcl2.ahu((SFGUID)and.aaf(SFGUID.fromString((String)and.aaf((String)map2.remove("CurrentBindStoneGUID")))));
            mcl2.abh((SFVector3)and.aaf(SFVector3.fromString((String)and.aaf((String)map2.remove("CurrentSpawnPosition")))));
            mcl2.abi((SFVector3)and.aaf(SFVector3.fromString((String)and.aaf((String)map2.remove("CurrentCampPosition")))));
            mcl2.aep(Integer.parseInt((String)map2.remove("UnderWaterBindstone")) != 0);
            mcl2.ajy(Integer.parseInt((String)map2.remove("BindStoneType")));
            mcl2.aeo((String)and.aaf((String)map2.remove("BindStoneName")));
            mcl2.aeq(Integer.parseInt((String)map2.remove("CampSite")) != 0);
            mcw2.aaa(mcl2);
            mcw2.dmm(Integer.parseInt((String)map2.remove("LastQuestSolved")));
            mcw2.ajq(Integer.parseInt((String)map2.remove("RumourPoints")));
            String string = (String)map2.remove("ActiveQuests");
            if (string != null) {
                mcw2.aab(and.aac(and.aef(string)));
            }
            if ((string = (String)map2.remove("SolvedQuests")) != null) {
                mcw2.act(and.aeh(string));
            }
            if ((string = (String)map2.remove("CanceledQuests")) != null) {
                mcw2.aab(and.aeg(string));
            }
            if ((string = (String)map2.remove("FailedQuests")) != null) {
                mcw2.aac(and.aeg(string));
            }
            if ((string = (String)map2.remove("Annotations")) != null) {
                mcw2.aaa(and.aaa(and.aef(string)));
            }
            if ((string = (String)map2.remove("AvailableTitles")) != null) {
                mcw2.aab(and.aei(string));
            }
            mcw2.aaa((bil[])null);
        }
        catch (Exception exception) {
            nhv.aav(5, "SFPersistenceSQLConversion", "storableFromSQL: " + String.valueOf(exception));
            return false;
        }
        return true;
    }

    public static final boolean aab(mbe mbe2, Map map2) {
        try {
            String string = (String)map2.remove("Features");
            mbe2.bjbc = (mbf[])and.aaf(and.aaf(and.aef(string)));
            string = (String)map2.remove("Attributes");
            mbe2.caq = string == null ? null : (afm[])and.aaf(and.aag(and.aef(string)));
            string = (String)map2.remove("Skills");
            mbe2.ajdd = string == null ? null : (mbi)and.aaf(and.aab(and.aef(string)));
            string = (String)map2.remove("Backpack");
            mbe2.bjbe = string == null ? null : (mcc)and.aaf(and.aah(and.aef(string)));
            string = (String)map2.remove("Bank");
            mbe2.bjbf = string == null ? null : (mcc)and.aaf(and.aah(and.aef(string)));
            string = (String)map2.remove("Bank2");
            mbe2.bjbg = string == null ? null : (mcc)and.aaf(and.aah(and.aef(string)));
            string = (String)map2.remove("HairColor");
            mbe2.gsx = (SFColorRGBA)and.aaf(SFColorRGBA.parseColorRGBA(string));
            string = (String)map2.remove("SkinColor");
            mbe2.gsy = (SFColorRGBA)and.aaf(SFColorRGBA.parseColorRGBA(string));
            string = (String)map2.remove("GlobalCurrency");
            mbe2.bjbi = string == null ? "" : (String)and.aaf(string);
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public static final boolean aaa(mcx mcx2, Map map2) {
        return true;
    }
}

