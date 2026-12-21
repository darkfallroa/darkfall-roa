// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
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
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kda {
    public static final String qa(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        block3: for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            switch (c2) {
                case '\"': 
                case '\'': 
                case '\\': {
                    stringBuilder.append('\\');
                    stringBuilder.append(c2);
                    continue block3;
                }
                default: {
                    stringBuilder.append(c2);
                }
            }
        }
        return stringBuilder.toString();
    }

    private static Element qb(String string) {
        Document document = jqv.pM(string);
        if (document == null) {
            return null;
        }
        return document.getDocumentElement();
    }

    private static List a(Element element, String string) {
        NodeList nodeList = element.getChildNodes();
        LinkedList linkedList = kvs.cgD();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node = nodeList.item(i2);
            if (!(node instanceof Element) || node.getParentNode() != element || !node.getNodeName().equals(string)) continue;
            linkedList.add((Element)node);
        }
        return linkedList;
    }

    private static final igf[] b(Element element) {
        List list = kda.a(element, "Annotation");
        igf[] igfArray = new igf[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            Element element2 = (Element)list.get(i2);
            if (!element2.hasAttribute("ID")) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: ID attribute missing");
                return null;
            }
            if (!element2.hasAttribute("Text")) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: Text attribute missing");
                return null;
            }
            if (!element2.hasAttribute("ResourceType")) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: ResourceType attribute missing");
                return null;
            }
            if (!element2.hasAttribute("Position")) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: Position attribute missing");
                return null;
            }
            if (!element2.hasAttribute("UserAnnotation")) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: UserAnnotation attribute missing");
                return null;
            }
            igf igf2 = new igf();
            try {
                igf2.ID = Integer.parseInt(element2.getAttribute("ID"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: ID attribute is invalid");
                return null;
            }
            igf2.bD = element2.getAttribute("Text");
            try {
                igf2.ResourceType = Integer.parseInt(element2.getAttribute("ResourceType"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: ResourceType attribute is invalid");
                return null;
            }
            try {
                igf2.Position = SFVector3.parseVector3(element2.getAttribute("Position"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: Position attribute is invalid");
            }
            try {
                igf2.dCB = Integer.parseInt(element2.getAttribute("UserAnnotation")) != 0;
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "annotationsFromXML: UserAnnotation attribute is invalid");
            }
            igfArray[i2] = igf2;
        }
        return igfArray;
    }

    private static boolean a(igf igf2, Document document, Element element) {
        if (igf2.bD == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "annotationToXML: Text is null");
            return false;
        }
        if (igf2.Position == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "annotationToXML: Position is null");
            return false;
        }
        Element element2 = document.createElement("Annotation");
        element2.setAttribute("ID", "" + igf2.ID);
        element2.setAttribute("Text", igf2.bD);
        element2.setAttribute("ResourceType", "" + igf2.ResourceType);
        element2.setAttribute("Position", igf2.Position.toString());
        element2.setAttribute("UserAnnotation", igf2.dCB ? "true" : "false");
        element.appendChild(element2);
        return true;
    }

    private static final String c(igf[] igfArray) {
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
        for (igf igf2 : igfArray) {
            if (kda.a(igf2, document, element)) continue;
            return null;
        }
        document.appendChild(element);
        return gbw.p(document);
    }

    private static final ajb c(Element element) {
        ajb ajb2 = new ajb();
        List list = kda.a(element, "Skill");
        ajb2.aCr = new float[list.size()];
        ajb2.aCq = new int[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            float f2;
            Element element2 = (Element)list.get(i2);
            if (!element2.hasAttribute("Name")) {
                dkh.c(5, "SFPersistenceSQLConversion", "skillsFromXML: Name attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("Level")) {
                dkh.c(5, "SFPersistenceSQLConversion", "skillsFromXML: Level attribute is missing");
                return null;
            }
            String string = element2.getAttribute("Name");
            int n2 = hsj.bvK().getType(string);
            if (n2 <= 0) {
                dkh.c(5, "SFPersistenceSQLConversion", "skillsFromXML: Invalid SkillName '" + string + "'");
                return null;
            }
            try {
                f2 = Float.parseFloat(element2.getAttribute("Level"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "skillsFromXML: Level attribute is invalid");
                return null;
            }
            ajb2.aCr[i2] = f2;
            ajb2.aCq[i2] = n2;
        }
        return ajb2;
    }

    private static final String b(ajb ajb2) {
        Document document;
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            dkh.c(5, "SFPersistenceSQLConversion", "toString: Error parsing skill XML: " + parserConfigurationException.getMessage());
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
        if (ajb2.aCr.length != ajb2.aCq.length) {
            dkh.c(5, "SFPersistenceSQLConversion", "toString: SkillLevels.length " + ajb2.aCr.length + ", SkillTypes.length " + ajb2.aCq.length);
            assert (false);
            return null;
        }
        Element element = document.createElement("Skills");
        document.appendChild(element);
        for (int i2 = 0; i2 < ajb2.aCr.length; ++i2) {
            if (ajb2.aCq[i2] == 0) continue;
            String string = hsj.bvK().getName(ajb2.aCq[i2]);
            if (string == null) {
                return null;
            }
            Element element2 = document.createElement("Skill");
            element2.setAttribute("Name", string);
            element2.setAttribute("Level", "" + ajb2.aCr[i2]);
            element.appendChild(element2);
        }
        return gbw.p(document);
    }

    private static ajz[] d(Element element) {
        List list = kda.a(element, "ActiveQuest");
        ajz[] ajzArray = new ajz[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            Element element2 = (Element)list.get(i2);
            if (!element2.hasAttribute("SubQuestPart")) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: SubQuestPart attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("KilledResourceTypes")) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledResourceTypes attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("KilledCounters")) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledCounters attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("CurrentTimer")) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: CurrentTimer attribute is missing");
                return null;
            }
            ajz ajz2 = new ajz();
            ajz2.rk = Integer.parseInt(element2.getAttribute("QuestID"));
            if (element2.hasAttribute("NPCName")) {
                ajz2.aDH = element2.getAttribute("NPCName");
            }
            try {
                ajz2.aDI = Integer.parseInt(element2.getAttribute("SubQuestPart"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: SubQuestPart attribute is invalid");
                return null;
            }
            try {
                ajz2.aDJ = kda.qd(element2.getAttribute("KilledResourceTypes"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledResourceTypes attribute is invalid");
                return null;
            }
            try {
                ajz2.aDK = kda.qd(element2.getAttribute("KilledCounters"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: KilledCounters attribute is invalid");
                return null;
            }
            try {
                ajz2.aAO = kda.qd(element2.getAttribute("CurrentTimer"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "activeQuestsFromXML: CurrentTimer attribute is invalid");
                return null;
            }
            ajzArray[i2] = ajz2;
        }
        return ajzArray;
    }

    private static boolean a(ajz ajz2, Document document, Element element) {
        if (ajz2.aAO == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "activeQuestToXML: CurrentTimer is null");
            return false;
        }
        if (ajz2.aDK == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "activeQuestToXML: KilledCounters is null");
            return false;
        }
        if (ajz2.aDJ == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "activeQuestToXML: KilledResourceTypes is null");
            return false;
        }
        Element element2 = document.createElement("ActiveQuest");
        element2.setAttribute("QuestID", "" + ajz2.rk);
        if (ajz2.aDH != null) {
            element2.setAttribute("NPCName", ajz2.aDH);
        }
        element2.setAttribute("SubQuestPart", "" + ajz2.aDI);
        element2.setAttribute("KilledResourceTypes", kda.toString(ajz2.aDJ));
        element2.setAttribute("KilledCounters", kda.toString(ajz2.aDK));
        element2.setAttribute("CurrentTimer", kda.toString(ajz2.aAO));
        element.appendChild(element2);
        return true;
    }

    private static final String a(ajz[] ajzArray) {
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
        for (ajz ajz2 : ajzArray) {
            if (kda.a(ajz2, document, element)) continue;
            return null;
        }
        return gbw.p(document);
    }

    private static final dzm[] qc(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, "|");
        dzm[] dzmArray = new dzm[stringTokenizer.countTokens()];
        for (int i2 = 0; i2 < dzmArray.length; ++i2) {
            String string2 = stringTokenizer.nextToken();
            int n2 = string2.indexOf(44);
            if (n2 < 0) {
                dkh.c(5, "SFPersistenceSQLConversion", "questPartsFromString: Invalid QuestPart token '" + string2 + "'");
                return null;
            }
            dzm dzm2 = new dzm();
            try {
                dzm2.rk = Integer.parseInt(string2.substring(0, n2));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "questPartsFromString: Invalid QuestID in token '" + string2 + "'");
                return null;
            }
            try {
                dzm2.dNz = Integer.parseInt(string2.substring(n2 + 1));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "questPartsFromString: Invalid PartID in token '" + string2 + "'");
                return null;
            }
            dzmArray[i2] = dzm2;
        }
        return dzmArray;
    }

    private static final String a(dzm[] dzmArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < dzmArray.length; ++i2) {
            if (i2 > 0) {
                stringBuilder.append('|');
            }
            stringBuilder.append(dzmArray[i2].rk);
            stringBuilder.append(",");
            stringBuilder.append(dzmArray[i2].dNz);
        }
        return stringBuilder.toString();
    }

    private static boolean a(aww aww2, Document document, Element element) {
        if (aww2.bnl == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "skillExtensionToXML: ExtensionOrdinals is null");
            return false;
        }
        String string = hsj.bvK().getName(aww2.SkillType);
        if (string == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "skillExtensionToXML: SkillType is invalid");
            return false;
        }
        Element element2 = document.createElement("SkillExtension");
        element2.setAttribute("Name", string);
        element2.setAttribute("Type", "" + aww2.SkillType);
        String string2 = kda.toString(aww2.bnl);
        element2.setAttribute("Ordinals", string2);
        element.appendChild(element2);
        return true;
    }

    private static final String a(aww[] awwArray) {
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
        for (aww aww2 : awwArray) {
            if (kda.a(aww2, document, element)) continue;
            return null;
        }
        return gbw.p(document);
    }

    private static final aww e(Element element) {
        if (!element.hasAttribute("Type")) {
            dkh.c(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Type attribute is missing");
            return null;
        }
        if (!element.hasAttribute("Ordinals")) {
            dkh.c(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Ordinals attribute is missing");
            return null;
        }
        aww aww2 = new aww();
        try {
            aww2.SkillType = Integer.parseInt(element.getAttribute("Type"));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Type attribute is invalid");
            return null;
        }
        try {
            aww2.bnl = kda.qd(element.getAttribute("Ordinals"));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "skillExtensionFromXML: Ordinals attribute is invalid");
        }
        return aww2;
    }

    private static final aww[] f(Element element) {
        List list = kda.a(element, "SkillExtension");
        aww[] awwArray = new aww[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            Element element2 = (Element)list.get(i2);
            aww aww2 = kda.e(element2);
            if (aww2 == null) {
                return null;
            }
            awwArray[i2] = aww2;
        }
        return awwArray;
    }

    private static final String toString(int[] nArray) {
        if (nArray == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "toString: int[] array is null");
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(nArray[i2]);
        }
        return stringBuilder.toString();
    }

    private static Object av(Object object) {
        if (object == null) {
            throw new Exception("null is not allowed");
        }
        return object;
    }

    private static final int[] qd(String string) {
        if (string == null) {
            throw new NumberFormatException("String is null");
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        int[] nArray = new int[stringTokenizer.countTokens()];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray[i2] = Integer.parseInt(stringTokenizer.nextToken());
        }
        return nArray;
    }

    private static final String Y(SFColorRGBA sFColorRGBA) {
        return sFColorRGBA.toString();
    }

    private static final goj[] g(Element element) {
        List list = kda.a(element, "Feature");
        goj[] gojArray = new goj[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            goj goj2;
            Element element2 = (Element)list.get(i2);
            gojArray[i2] = goj2 = new goj(element2.getAttribute("Value"));
        }
        return gojArray;
    }

    private static final String b(goj[] gojArray) {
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
        for (goj goj2 : gojArray) {
            if (goj2.hwI == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "toString: FeatureData is null");
                return null;
            }
            Element element2 = document.createElement("Feature");
            element2.setAttribute("Value", goj2.hwI);
            element.appendChild(element2);
        }
        return gbw.p(document);
    }

    private static final dsy[] h(Element element) {
        List list = kda.a(element, "Attribute");
        dsy[] dsyArray = new dsy[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            int n2;
            Element element2 = (Element)list.get(i2);
            if (!element2.hasAttribute("Type")) {
                dkh.c(5, "SFPersistenceSQLConversion", "attributesFromXML: Type attribute is missing");
                return null;
            }
            if (!element2.hasAttribute("Data")) {
                dkh.c(5, "SFPersistenceSQLConversion", "attributesFromXML: Data attribute is missing");
                return null;
            }
            try {
                n2 = Integer.parseInt(element2.getAttribute("Type"));
            }
            catch (Exception exception) {
                dkh.c(5, "SFPersistenceSQLConversion", "attributesFromXML: Type attribute is invalid");
                return null;
            }
            dsy dsy2 = null;
            switch (nc.bf(n2)) {
                case 0: {
                    dsy2 = new exf();
                    break;
                }
                case 1: {
                    dsy2 = new bee();
                    break;
                }
                case 2: {
                    dsy2 = new efr();
                    break;
                }
                case 3: {
                    dsy2 = new biu();
                    break;
                }
                case 4: {
                    dsy2 = new jeh();
                    break;
                }
                case 5: {
                    break;
                }
                case 6: {
                    dsy2 = new avv();
                    break;
                }
                case 7: {
                    dsy2 = new eme();
                }
            }
            String string = element2.getAttribute("Data");
            if (dsy2 == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "attributesFromXML: Type " + n2 + " Data '" + string + "' has unhandled attribute data type");
                return null;
            }
            dsy2.setType(n2);
            if (!dsy2.cQ(string)) {
                dkh.c(5, "SFPersistenceSQLConversion", "attributesFromXML: Data attribute '" + string + "' is invalid for attribute type " + n2 + " Class " + dsy2.getClass().getSimpleName());
                return null;
            }
            dsyArray[i2] = dsy2;
        }
        return dsyArray;
    }

    private static boolean a(dsy dsy2, Document document, Element element) {
        Element element2 = document.createElement("Attribute");
        String string = nc.bg(dsy2.getType());
        if (string == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "attributeToXML: Attribute type is invalid: " + dsy2);
        }
        element2.setAttribute("Type", "" + dsy2.getType());
        element2.setAttribute("Data", dsy2.FG());
        element.appendChild(element2);
        return true;
    }

    private static final String f(dsy[] dsyArray) {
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
        for (dsy dsy2 : dsyArray) {
            if (kda.a(dsy2, document, element)) continue;
            return null;
        }
        return gbw.p(document);
    }

    private static lwx i(Element element) {
        lwx lwx2 = null;
        NodeList nodeList = element.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Element element2;
            if (!(nodeList.item(i2) instanceof Element) || !(element2 = (Element)nodeList.item(i2)).getNodeName().equals("Item")) continue;
            if (lwx2 != null) {
                dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: Multiple Item nodes");
                return null;
            }
            lwx2 = kda.j((Element)nodeList.item(i2));
            if (lwx2 != null) continue;
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: Couldn't convert Item");
            return null;
        }
        return lwx2;
    }

    private static lwx j(Element element) {
        if (!element.hasAttribute("RT")) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: RT attribute is missing");
            return null;
        }
        if (!element.hasAttribute("PID")) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: PID attribute is missing");
            return null;
        }
        if (!element.hasAttribute("Q")) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: Q attribute is missing");
            return null;
        }
        if (!element.hasAttribute("GUID")) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: GUID attribute is missing");
            return null;
        }
        if (!element.hasAttribute("LSN")) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: LSN attribute is missing");
            return null;
        }
        lwx lwx2 = new lwx();
        lwx2.lzY = element.getAttribute("RT");
        try {
            lwx2.ka = Integer.parseInt(element.getAttribute("PID"));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: PID attribute is invalid");
            return null;
        }
        try {
            lwx2.jW = Integer.parseInt(element.getAttribute("Q"));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: Q attribute is invalid");
            return null;
        }
        try {
            lwx2.cRt = Integer.parseInt(element.getAttribute("LSN"));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: LSN attribute is invalid");
            return null;
        }
        lwx2.Mb = SFGUID.fromString(element.getAttribute("GUID"));
        if (lwx2.Mb == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: GUID attribute is invalid");
            return null;
        }
        List list = kda.a(element, "Attributes");
        if (list.size() == 1) {
            lwx2.jZ = kda.h((Element)list.get(0));
            if (lwx2.jZ == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: Attributes element is invalid");
                return null;
            }
        }
        if ((list = kda.a(element, "Item")).size() > 0) {
            lwx2.lAa = new lwx[list.size()];
            for (int i2 = 0; i2 < list.size(); ++i2) {
                lwx2.lAa[i2] = kda.j((Element)list.get(i2));
                if (lwx2.lAa[i2] != null) continue;
                dkh.c(5, "SFPersistenceSQLConversion", "inventoryFromXML: ChildItem " + i2 + " is invalid");
                return null;
            }
        }
        return lwx2;
    }

    private static boolean a(lwx lwx2, Document document, Element element) {
        if (lwx2.Mb == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "inventoryItemToXML: ItemGUID is null");
            return false;
        }
        Element element2 = document.createElement("Item");
        element2.setAttribute("RT", lwx2.lzY);
        element2.setAttribute("PID", "" + lwx2.ka);
        element2.setAttribute("Q", "" + lwx2.jW);
        element2.setAttribute("LSN", "" + lwx2.cRt);
        element2.setAttribute("GUID", lwx2.Mb.toString());
        if (lwx2.jZ != null) {
            Element element3 = document.createElement("Attributes");
            for (int i2 = 0; i2 < lwx2.jZ.length; ++i2) {
                if (kda.a(lwx2.jZ[i2], document, element3)) continue;
                return false;
            }
            element2.appendChild(element3);
        }
        if (lwx2.lAa != null) {
            for (int i3 = 0; i3 < lwx2.lAa.length; ++i3) {
                if (kda.a(lwx2.lAa[i3], document, element2)) continue;
                return false;
            }
        }
        element.appendChild(element2);
        return true;
    }

    private static final String e(lwx lwx2) {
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
        if (!kda.a(lwx2, document, element)) {
            return null;
        }
        return gbw.p(document);
    }

    public static final boolean a(kro kro2, Map map2) {
        String string;
        Object object;
        dzm[] dzmArray;
        Object object2;
        if (kro2.us() == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: PlayerFirstName is null");
            return false;
        }
        map2.put("FirstName", "'" + kda.qa(kro2.us()) + "'");
        if (kro2.ut() == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: PlayerLastName is null");
            return false;
        }
        map2.put("LastName", "'" + kda.qa(kro2.ut()) + "'");
        int n2 = igs.nz(igs.Ct(kro2.bQU()));
        if (n2 == 0) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not get race from resourcetype " + kro2.bQU());
            return false;
        }
        map2.put("Race", "" + n2);
        int n3 = igs.Cu(kro2.bQU());
        if (n3 == 0) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not get gender from resourcetype " + kro2.bQU());
            return false;
        }
        map2.put("Gender", "" + n3);
        map2.put("Alignment", "" + kro2.getAlignment());
        eql eql2 = kro2.cfy();
        if (eql2 == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: SpawnInfo is null");
            return false;
        }
        if (eql2.aGK() == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: CurrentBindStoneGUID is null, defaulting");
            map2.put("CurrentBindStoneGUID", "'" + kda.qa(SFGUID.DUMMY_GUID.toString()) + "'");
        } else {
            map2.put("CurrentBindStoneGUID", "'" + kda.qa(eql2.aGK().toString()) + "'");
        }
        if (eql2.aGL() == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: CurrentSpawnPosition is null");
            return false;
        }
        map2.put("CurrentSpawnPosition", "'" + kda.qa(eql2.aGL().toString()) + "'");
        if (eql2.aGM() == null) {
            map2.put("CurrentCampPosition", "'" + kda.qa(SFVector3.ZERO.toString()) + "'");
        } else {
            map2.put("CurrentCampPosition", "'" + kda.qa(eql2.aGM().toString()) + "'");
        }
        map2.put("UnderWaterBindstone", "" + (eql2.aGN() ? 1 : 0));
        map2.put("BindStoneType", "" + eql2.ta());
        if (eql2.wC() == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: BindStoneName is null");
            return false;
        }
        map2.put("BindStoneName", "'" + kda.qa(eql2.wC()) + "'");
        map2.put("CampSite", "" + (eql2.aGO() ? 1 : 0));
        map2.put("LastQuestSolved", "" + kro2.cfD());
        map2.put("RumourPoints", "" + kro2.aPR());
        ajz[] ajzArray = kro2.cfz();
        if (ajzArray == null) {
            map2.put("ActiveQuests", "null");
        } else {
            object2 = kda.a(ajzArray);
            if (object2 == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert ActiveQuests to string");
                return false;
            }
            map2.put("ActiveQuests", "'" + kda.qa((String)object2) + "'");
        }
        object2 = kro2.cfA();
        if (object2 == null) {
            map2.put("SolvedQuests", "null");
        } else {
            dzmArray = kda.toString((int[])object2);
            if (dzmArray == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert SolvedQuests to string");
                return false;
            }
            map2.put("SolvedQuests", "'" + kda.qa((String)dzmArray) + "'");
        }
        dzmArray = kro2.cfB();
        if (dzmArray == null) {
            map2.put("CanceledQuests", "null");
        } else {
            object = kda.a(dzmArray);
            if (object == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert CanceledQuests to string");
                return false;
            }
            map2.put("CanceledQuests", "'" + kda.qa((String)object) + "'");
        }
        dzmArray = kro2.cfC();
        if (dzmArray == null) {
            map2.put("FailedQuests", "null");
        } else {
            object = kda.a(dzmArray);
            if (object == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert FailedQuests to string");
                return false;
            }
            map2.put("FailedQuests", "'" + kda.qa((String)object) + "'");
        }
        object = kro2.bRi();
        if (object == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Annotations is null, defaulting");
            object = new igf[]{};
        }
        if ((string = kda.c(object)) == null) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Annotations to string");
            return false;
        }
        map2.put("Annotations", "'" + kda.qa(string) + "'");
        return true;
    }

    public static final boolean a(gf gf2, Map map2) {
        String string;
        if (gf2.ky != null) {
            string = kda.b(gf2.ky);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Features to string");
                return false;
            }
        } else {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Features is null");
            return false;
        }
        map2.put("Features", "'" + kda.qa(string) + "'");
        if (gf2.jZ != null) {
            string = kda.f(gf2.jZ);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Attributes to string");
                return false;
            }
            map2.put("Attributes", "'" + kda.qa(string) + "'");
        } else {
            map2.put("Attributes", "null");
        }
        if (gf2.kz != null) {
            string = kda.b(gf2.kz);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Skills to string");
                return false;
            }
            map2.put("Skills", "'" + kda.qa(string) + "'");
        } else {
            map2.put("Skills", "null");
        }
        if (gf2.kA != null) {
            string = kda.e(gf2.kA);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert InventoryItemTree to string");
                return false;
            }
            map2.put("Backpack", "'" + kda.qa(string) + "'");
        } else {
            map2.put("Backpack", "null");
        }
        if (gf2.kB != null) {
            string = kda.e(gf2.kB);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert BankItemTree to string");
                return false;
            }
            map2.put("Bank", "'" + kda.qa(string) + "'");
        } else {
            map2.put("Bank", "null");
        }
        if (gf2.kD != null) {
            string = kda.Y(gf2.kD);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert HairColor to string");
                return false;
            }
        } else {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: HairColor is null");
            return false;
        }
        map2.put("HairColor", "'" + kda.qa(string) + "'");
        if (gf2.kE != null) {
            string = kda.Y(gf2.kE);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert SkinColor to string");
                return false;
            }
            map2.put("SkinColor", "'" + kda.qa(string) + "'");
        } else {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: SkinColor is null");
        }
        return true;
    }

    public static final boolean a(iyj iyj2, Map map2) {
        if (iyj2.jlY != null) {
            String string = kda.a(iyj2.jlY);
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert SkillExtensions to string");
                return false;
            }
            map2.put("SkillExtensions", "'" + kda.qa(string) + "'");
        } else {
            dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: SkillExtensions is null");
        }
        return true;
    }

    public static final boolean a(jgq jgq2, Map map2) {
        if (jgq2.bKx() != null) {
            String string = kda.toString(jgq2.bKx());
            if (string == null) {
                dkh.c(5, "SFPersistenceSQLConversion", "storableToSQL: Could not convert Achievements to string");
                return false;
            }
            map2.put("Achievements", "'" + kda.qa(string) + "'");
        } else {
            dkh.c(3, "SFPersistenceSQLConversion", "storableToSQL: Achievements is null");
            map2.put("Achievements", "null");
        }
        map2.put("ActiveAchievement", "" + jgq2.aPY());
        map2.put("LastAchievementChangeTime", "" + jgq2.aQd());
        map2.put("LastTimeOnline", "" + jgq2.bPS());
        return true;
    }

    public static final boolean b(jgq jgq2, Map map2) {
        try {
            String string = (String)map2.remove("Achievements");
            if (string == null) {
                jgq2.X(null);
            } else {
                jgq2.X(kda.qd(string));
            }
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert Achievements");
            return false;
        }
        try {
            jgq2.DU(Integer.parseInt((String)map2.remove("ActiveAchievement")));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert ActiveAchievement");
            return false;
        }
        try {
            jgq2.n(Long.parseLong((String)map2.remove("LastAchievementChangeTime")));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert LastAchievementChangeTime");
            return false;
        }
        try {
            jgq2.x(Long.parseLong((String)map2.remove("LastTimeOnline")));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableFromSQL: Could not convert LastTimeOnline");
            return false;
        }
        return true;
    }

    public static final boolean b(iyj iyj2, Map map2) {
        try {
            String string = (String)map2.remove("SkillExtensions");
            iyj2.jlY = string == null ? null : kda.f(kda.qb(string));
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableFromSQL: " + exception);
            return false;
        }
        return true;
    }

    public static final boolean b(kro kro2, Map map2) {
        try {
            kro2.bK((String)kda.av(map2.remove("FirstName")));
            kro2.bL((String)kda.av(map2.remove("LastName")));
            int n2 = Integer.parseInt((String)kda.av(map2.remove("Race")));
            int n3 = Integer.parseInt((String)kda.av(map2.remove("Gender")));
            int n4 = igs.bD(n2, n3);
            kro2.Fm(n4);
            kro2.setAlignment(Integer.parseInt((String)kda.av(map2.remove("Alignment"))));
            eql eql2 = new eql();
            eql2.gm((SFGUID)kda.av(SFGUID.fromString((String)kda.av(map2.remove("CurrentBindStoneGUID")))));
            eql2.aR((SFVector3)kda.av(SFVector3.fromString((String)kda.av(map2.remove("CurrentSpawnPosition")))));
            eql2.aS((SFVector3)kda.av(SFVector3.fromString((String)kda.av(map2.remove("CurrentCampPosition")))));
            eql2.hx(Integer.parseInt((String)map2.remove("UnderWaterBindstone")) != 0);
            eql2.dP(Integer.parseInt((String)map2.remove("BindStoneType")));
            eql2.ca((String)kda.av(map2.remove("BindStoneName")));
            eql2.hy(Integer.parseInt((String)map2.remove("CampSite")) != 0);
            kro2.a(eql2);
            kro2.HS(Integer.parseInt((String)map2.remove("LastQuestSolved")));
            kro2.tq(Integer.parseInt((String)map2.remove("RumourPoints")));
            String string = (String)map2.remove("ActiveQuests");
            if (string != null) {
                kro2.b(kda.d(kda.qb(string)));
            }
            if ((string = (String)map2.remove("SolvedQuests")) != null) {
                kro2.ab(kda.qd(string));
            }
            if ((string = (String)map2.remove("CanceledQuests")) != null) {
                kro2.b(kda.qc(string));
            }
            if ((string = (String)map2.remove("FailedQuests")) != null) {
                kro2.c(kda.qc(string));
            }
            if ((string = (String)map2.remove("Annotations")) != null) {
                kro2.b(kda.b(kda.qb(string)));
            }
            kro2.a((hph[])null);
        }
        catch (Exception exception) {
            dkh.c(5, "SFPersistenceSQLConversion", "storableFromSQL: " + exception);
            return false;
        }
        return true;
    }

    public static final boolean b(gf gf2, Map map2) {
        try {
            String string = (String)map2.remove("Features");
            gf2.ky = (goj[])kda.av(kda.g(kda.qb(string)));
            string = (String)map2.remove("Attributes");
            gf2.jZ = string == null ? null : (dsy[])kda.av(kda.h(kda.qb(string)));
            string = (String)map2.remove("Skills");
            gf2.kz = string == null ? null : (ajb)kda.av(kda.c(kda.qb(string)));
            string = (String)map2.remove("Backpack");
            gf2.kA = string == null ? null : (lwx)kda.av(kda.i(kda.qb(string)));
            string = (String)map2.remove("Bank");
            gf2.kB = string == null ? null : (lwx)kda.av(kda.i(kda.qb(string)));
            string = (String)map2.remove("HairColor");
            gf2.kD = (SFColorRGBA)kda.av(SFColorRGBA.parseColorRGBA(string));
            string = (String)map2.remove("SkinColor");
            gf2.kE = (SFColorRGBA)kda.av(SFColorRGBA.parseColorRGBA(string));
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }
}

