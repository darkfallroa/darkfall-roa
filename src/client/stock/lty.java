// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFDarkfallConfig;

public class lty {
    private static final boolean bhyd = false;
    public static final String bhye = "EnvironmentConfig";
    public static final String bhyf = "EnvironmentOS";
    public static final String bhyg = "AllowedEffect";
    public static final String bhyh = "File";
    public static final String bhyi = "StartTime";
    public static final String bhyj = "InterpolationTime";
    public static final String bhyk = "CharacterCreatorEnv";
    private nmk hlo = new nmk(0, 1);
    private luo bhya = new luo();
    private SFEnvironment$AllowedEffects mka;

    public List bhw(String string) {
        Document document = null;
        try {
            document = lrq.aam(new lqo(string));
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        Node node = lrq.aaa(bhye, (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node22 = namedNodeMap.getNamedItem(bhyg);
        if (node22 == null) {
            assert (false) : "No AllowedEffect attrib";
            return null;
        }
        int n = Integer.parseInt(node22.getNodeValue());
        this.mka = SFEnvironment$AllowedEffects.values()[n];
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return null;
        }
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac(bhyf, node);
        for (Node node22 : list) {
            namedNodeMap = node22.getAttributes();
            if ((node22 = namedNodeMap.getNamedItem(bhyh)) == null) {
                assert (false) : "No File attrib";
                return null;
            }
            String string2 = node22.getNodeValue();
            node22 = namedNodeMap.getNamedItem(bhyi);
            if (node22 == null) {
                assert (false) : "No StartTime attrib";
                return null;
            }
            int n2 = Integer.parseInt(node22.getNodeValue());
            node22 = namedNodeMap.getNamedItem(bhyj);
            if (node22 == null) {
                assert (false) : "No EndTime attrib";
                return null;
            }
            int n3 = Integer.parseInt(node22.getNodeValue());
            brk.aae(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            brk.aae(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
            brg brg2 = new brg(n2, n3, string2);
            arrayList.add(brg2);
        }
        return arrayList;
    }

    public SFEnvironment bhx(String string) {
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        SFEnvironment sFEnvironment = new SFEnvironment();
        Map map2 = this.aaa(document, string, sFEnvironment);
        return this.aaa(map2, sFEnvironment);
    }

    public void aaa(String string, SFEnvironment sFEnvironment) {
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return;
        }
        Map map2 = this.aaa(document, string, sFEnvironment);
        this.aaa(map2, sFEnvironment);
    }

    private SFEnvironment aaa(Map map2, SFEnvironment sFEnvironment) {
        brz brz2 = new brz();
        for (ltz ltz2 : map2.keySet()) {
            Map map3 = (Map)map2.get(ltz2);
            for (SFObject sFObject : map3.values()) {
                if (!(sFObject instanceof dvk)) continue;
                brz2.aaa(sFEnvironment, (dvk)sFObject, ltz2.bhym, ltz2.bhyn);
            }
        }
        return sFEnvironment;
    }

    private Map aaa(Document document, String string, SFEnvironment sFEnvironment) {
        Node node = lrq.aaa(bhye, (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (nmk2 != null && !nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return null;
        }
        Node node2 = lrq.aaa(bhyk, node);
        if (node2 != null) {
            boolean bl = lrq.abf(node2);
            sFEnvironment.ajh(bl);
        }
        return this.aeh(node);
    }

    private Map aeh(Node node) {
        Map map2 = ner.rzk();
        List list = lrq.aac(bhyf, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if ((node2 = namedNodeMap.getNamedItem(bhyh)) == null) {
                assert (false) : "No File attrib";
                return map2;
            }
            String string = node2.getNodeValue();
            node2 = namedNodeMap.getNamedItem(bhyi);
            if (node2 == null) {
                assert (false) : "No StartTime attrib";
                return map2;
            }
            int n = Integer.parseInt(node2.getNodeValue());
            node2 = namedNodeMap.getNamedItem(bhyj);
            if (node2 == null) {
                assert (false) : "No EndTime attrib";
                return map2;
            }
            int n2 = Integer.parseInt(node2.getNodeValue());
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/environment/" + string);
            brk.aae(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            brk.aae(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
            Map map3 = this.bhya.aac(lqo2, "environment/" + string, false);
            map2.put(new ltz(this, n, n2), map3);
        }
        return map2;
    }

    public SFEnvironment$AllowedEffects ewh() {
        return this.mka;
    }
}

