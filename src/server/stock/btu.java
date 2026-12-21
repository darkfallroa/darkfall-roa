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
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;

public class btu {
    private static final boolean bX = false;
    public static final String rm = "EnvironmentConfig";
    public static final String cQv = "EnvironmentOS";
    public static final String cQw = "AllowedEffect";
    public static final String cQx = "File";
    public static final String cQy = "StartTime";
    public static final String cQz = "InterpolationTime";
    public static final String cQA = "CharacterCreatorEnv";
    private hhc bi = new hhc(0, 1);
    private ktd na = new ktd();
    private SFEnvironment$AllowedEffects cQB;

    public List er(String string) {
        Document document = null;
        try {
            document = jqv.ak(new jtz(string));
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        Node node = jqv.f(rm, document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node22 = namedNodeMap.getNamedItem(cQw);
        if (node22 == null) {
            assert (false) : "No AllowedEffect attrib";
            return null;
        }
        int n2 = Integer.parseInt(node22.getNodeValue());
        this.cQB = SFEnvironment$AllowedEffects.values()[n2];
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        List list = jqv.h(cQv, node);
        for (Node node22 : list) {
            namedNodeMap = node22.getAttributes();
            if ((node22 = namedNodeMap.getNamedItem(cQx)) == null) {
                assert (false) : "No File attrib";
                return null;
            }
            String string2 = node22.getNodeValue();
            node22 = namedNodeMap.getNamedItem(cQy);
            if (node22 == null) {
                assert (false) : "No StartTime attrib";
                return null;
            }
            int n3 = Integer.parseInt(node22.getNodeValue());
            node22 = namedNodeMap.getNamedItem(cQz);
            if (node22 == null) {
                assert (false) : "No EndTime attrib";
                return null;
            }
            int n4 = Integer.parseInt(node22.getNodeValue());
            ejd.d(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            ejd.d(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
            ch ch2 = new ch(n3, n4, string2);
            arrayList.add(ch2);
        }
        return arrayList;
    }

    public fvx es(String string) {
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        fvx fvx2 = new fvx();
        Map map2 = this.a(document, string, fvx2);
        return this.a(map2, fvx2);
    }

    public void a(String string, fvx fvx2) {
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return;
        }
        Map map2 = this.a(document, string, fvx2);
        this.a(map2, fvx2);
    }

    private fvx a(Map map2, fvx fvx2) {
        ilt ilt2 = new ilt();
        for (ixo ixo2 : map2.keySet()) {
            Map map3 = (Map)map2.get(ixo2);
            for (kof kof2 : map3.values()) {
                if (!(kof2 instanceof dt)) continue;
                ilt2.a(fvx2, (dt)kof2, ixo2.aOs, ixo2.jlw);
            }
        }
        return fvx2;
    }

    private Map a(Document document, String string, fvx fvx2) {
        Node node = jqv.f(rm, document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (hhc2 != null && !hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            return null;
        }
        Node node2 = jqv.f(cQA, node);
        if (node2 != null) {
            boolean bl2 = jqv.dQ(node2);
            fvx2.ji(bl2);
        }
        return this.I(node);
    }

    private Map I(Node node) {
        Map map2 = kvs.cgz();
        List list = jqv.h(cQv, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if ((node2 = namedNodeMap.getNamedItem(cQx)) == null) {
                assert (false) : "No File attrib";
                return map2;
            }
            String string = node2.getNodeValue();
            node2 = namedNodeMap.getNamedItem(cQy);
            if (node2 == null) {
                assert (false) : "No StartTime attrib";
                return map2;
            }
            int n2 = Integer.parseInt(node2.getNodeValue());
            node2 = namedNodeMap.getNamedItem(cQz);
            if (node2 == null) {
                assert (false) : "No EndTime attrib";
                return map2;
            }
            int n3 = Integer.parseInt(node2.getNodeValue());
            jtz jtz2 = new jtz(hip.igT + "xml-files/objectspace/" + "environment/" + string);
            ejd.d(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            ejd.d(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
            Map map3 = this.na.d(jtz2, "environment/" + string, false);
            map2.put(new ixo(this, n2, n3), map3);
        }
        return map2;
    }

    public SFEnvironment$AllowedEffects Wi() {
        return this.cQB;
    }
}

