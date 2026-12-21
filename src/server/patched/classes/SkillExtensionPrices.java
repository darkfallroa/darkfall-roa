// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

final class SkillExtensionPrices {
    private final Map<String, Integer> prices = new HashMap<String, Integer>();

    SkillExtensionPrices() {
    }

    static SkillExtensionPrices read(File file) throws Exception {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        NodeList nodeList = documentBuilderFactory.newDocumentBuilder().parse(file).getDocumentElement().getElementsByTagName("SkillExtension");
        SkillExtensionPrices skillExtensionPrices = new SkillExtensionPrices();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Element element = (Element)nodeList.item(i);
            for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
                int n;
                if (!(node instanceof Element) || !"Extension".equals(node.getNodeName())) continue;
                Element element2 = (Element)node;
                String string = element.getAttribute("SkillName");
                String string2 = element2.getAttribute("Name");
                int n2 = n = element2.hasAttribute("Price") ? Integer.parseInt(element2.getAttribute("Price")) : 250;
                if (!string.isEmpty() && !string2.isEmpty() && n >= 1 && skillExtensionPrices.prices.put(SkillExtensionPrices.key(string, string2), n) == null) continue;
                throw new IllegalArgumentException("Invalid or repeated skill extension price: " + string + " / " + string2);
            }
        }
        if (skillExtensionPrices.prices.isEmpty()) {
            throw new IllegalArgumentException("No skill extensions in " + file);
        }
        return skillExtensionPrices;
    }

    int price(String string, String string2) {
        return string == null ? -1 : this.prices.getOrDefault(SkillExtensionPrices.key(string, string2), -1);
    }

    private static String key(String string, String string2) {
        return (string + "|" + string2).toLowerCase(Locale.ROOT);
    }
}

