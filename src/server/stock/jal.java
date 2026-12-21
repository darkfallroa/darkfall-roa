// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;

public class jal
extends ikc {
    public static final String jtw = "SpecialEffectFiles";
    public static final String jtx = "SFX";
    public static final String jty = "Filename";
    public static final hhc ly = new hhc(0, 1, 0);
    private final SFSpecialEffectFactory gln = new SFSpecialEffectFactory();
    private final Map WD = hsj.bvZ();
    private final List jtz = kvs.cgy();

    public void bNL() {
        Object object;
        Object object2;
        Object object32;
        Document document = null;
        String string = "xml-files/common/specialeffect/specialeffects_for_objects_index.xml";
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file! -> " + kfc2);
            return;
        }
        if (document == null) {
            dkh.c(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file. Document is null!");
            return;
        }
        Node node = jqv.f(jtw, document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "parseAllEffects() : SFFile [" + string + "] is invalid!");
            assert (false);
            return;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(ly)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            return;
        }
        List list = jqv.h(jtx, node);
        ArrayList arrayList = kvs.cgy();
        for (Object object32 : list) {
            object2 = object32.getAttributes();
            object = object2.getNamedItem(jty);
            if (object != null) {
                Iterator iterator = object.getNodeValue();
                arrayList.add(iterator);
                continue;
            }
            assert (false) : "AttribNode is null";
        }
        Object object4 = "xml-files/common/specialeffect/specialeffects.xml";
        object32 = "xml-files/common/specialeffect/specialeffects_1air_arc_em_fm_gm.xml";
        object2 = "xml-files/common/specialeffect/specialeffects_2lm_nm_sc_wat_wc.xml";
        object = new jal();
        if (hip.bqA()) {
            ((jal)object).d((String)object4, hsj.bvN());
            ((jal)object).a((String)object32, hsj.bvN(), false, false);
            ((jal)object).a((String)object2, hsj.bvN(), false, false);
            hsj.bvM().clear();
            ((jal)object).e((String)object4, hsj.bvO());
            ((jal)object).e((String)object32, hsj.bvO());
            ((jal)object).e((String)object2, hsj.bvO());
            for (String string2 : arrayList) {
                object4 = "xml-files/common/specialeffect/effects_for_objects/" + string2;
                ((jal)object).a((String)object4, hsj.bvN(), false, true);
            }
        } else if (hip.bqD()) {
            ((jal)object).e((String)object4, hsj.bvO());
            ((jal)object).e((String)object32, hsj.bvO());
            ((jal)object).e((String)object2, hsj.bvO());
        } else {
            ((jal)object).d((String)object4, hsj.bvN());
            ((jal)object).a((String)object32, hsj.bvN(), false, false);
            ((jal)object).a((String)object2, hsj.bvN(), false, false);
            for (String string3 : arrayList) {
                object4 = "xml-files/common/specialeffect/effects_for_objects/" + string3;
                ((jal)object).a((String)object4, hsj.bvN(), false, true);
            }
        }
        lut.iu();
    }

    private void bNM() {
        assert (false);
        String string = "xml-files/common/specialeffect/specialeffects_worldbuilder.xml";
        dkh.c(0, this.getClass().getSimpleName(), "parseAllEffects() : File = " + string);
        jal jal2 = new jal();
        jal2.a(string, hsj.bvN(), false, true);
        String string2 = "^se_animaudio:.*:[0-9]{2}$";
        Map map2 = hsj.bvN();
        HashSet<String> hashSet = new HashSet<String>();
        for (SFSpecialEffect object : map2.values()) {
            String string3 = object.getSpecialEffectName();
            if (string3 == null || !Pattern.matches(string2, string3)) continue;
            dkh.c(0, this.getClass().getSimpleName(), "filterForAudioEffects() : Found an AudioEffect: " + string3);
            StringTokenizer stringTokenizer = new StringTokenizer(string3, ":");
            stringTokenizer.nextToken();
            String string4 = stringTokenizer.nextToken();
            dkh.c(0, this.getClass().getSimpleName(), "TEST_Split_Files() : AnimNamew = " + string4);
            hashSet.add(string4);
        }
        dkh.c(0, this.getClass().getSimpleName(), "TEST_Split_Files() : Done. This many Different Files: " + hashSet.size());
        for (String string5 : hashSet) {
            this.pc(string5);
        }
    }

    public void d(String string, Map map2) {
        this.a(string, map2, true, false);
    }

    public void a(String string, Map map2, boolean bl2, boolean bl3) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        if (map2 == null) {
            throw new cml("SpecialEffectMap is null.");
        }
        Document document = null;
        document = jqv.pK(string);
        jqv.c(document, ly);
        NodeList nodeList = document.getElementsByTagName("SFXML");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SFXML' node found.");
        }
        if (bl2) {
            map2.clear();
            hsj.bvM().clear();
        }
        try {
            List list = jqv.h("SFSpecialEffect", nodeList.item(0));
            if (list.isEmpty()) {
                dkh.c(2, "SFSpecialEffectParser", "parseSpecialEffects() No 'SFSpecialEffect' nodes found.");
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                Node node = (Node)list.get(i2);
                String string2 = null;
                try {
                    Node node2 = jqv.i("SFClassName", node);
                    String string3 = jqv.dJ(node2);
                    if (string3 == null || string3.trim().equals("")) {
                        throw new fwd("Node 'SFClassName' has invalid value.");
                    }
                    int n3 = lut.getEffectClassType(string3);
                    if (n3 <= 0) {
                        throw new fwd("EffectClassName '" + string3 + "' is invalid.");
                    }
                    node2 = jqv.i("SFName", node);
                    string2 = jqv.dJ(node2);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Node 'SFName' has invalid value.");
                    }
                    int n4 = this.r(string2, bl3);
                    Integer n5 = new Integer(n4);
                    this.c(n4, string2, bl3);
                    if (map2.containsKey(n5) && !bl3) {
                        throw new iyg("SpecialEffect '" + string2 + "' has already been added to the map.");
                    }
                    SFSpecialEffect sFSpecialEffect = this.a(n3, node);
                    sFSpecialEffect.setSpecialEffectType(n4);
                    Node node3 = jqv.f("SFContainerManager", node);
                    if (node3 != null) {
                        jsp jsp2 = this.ds(node3);
                        sFSpecialEffect.setContainerManager(jsp2);
                    }
                    map2.put(n5, sFSpecialEffect);
                    continue;
                }
                catch (iyg iyg2) {
                    if (string2 == null) {
                        throw new iyg("Parsing of specialeffect " + i2 + " failed.", iyg2);
                    }
                    throw new iyg("Parsing of specialeffect '" + string2 + "' failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private void c(int n2, String string, boolean bl2) {
        Integer n3 = new Integer(n2);
        Map map2 = hsj.bvM();
        if (!bl2) {
            if (map2.containsKey(string.toLowerCase())) {
                throw new iyg("A specialeffect with name='" + string + "' has already been addded to the map.");
            }
            if (map2.containsKey(n3)) {
                throw new iyg("A specialeffect with type=" + n2 + " has already been addded to the map.");
            }
        } else {
            if (!map2.containsKey(string.toLowerCase()) && map2.containsKey(n3)) {
                throw new iyg("A specialeffect '" + string + "' overriding type but not name.");
            }
            if (map2.containsKey(string.toLowerCase()) && !map2.containsKey(n3)) {
                throw new iyg("A specialeffect '" + string + "' overriding name but not type.");
            }
        }
        map2.put(n3, string);
        map2.put(string.toLowerCase(), n3);
    }

    public void e(String string, Map map2) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        if (map2 == null) {
            throw new cml("SpecialEffectMap is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        NodeList nodeList = document.getElementsByTagName("SFXML");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SFXML' node found.");
        }
        try {
            List list = jqv.h("SFSpecialEffect", nodeList.item(0));
            if (list.isEmpty()) {
                dkh.c(2, "SFSpecialEffectParser", "parseSpecialEffectsOnServer() No 'SFSpecialEffect' nodes found.");
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                Node node = (Node)list.get(i2);
                String string2 = null;
                try {
                    Node node2 = jqv.i("SFName", node);
                    string2 = jqv.dJ(node2);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Node 'SFName' has invalid value.");
                    }
                    int n3 = this.r(string2, false);
                    Integer n4 = new Integer(n3);
                    this.c(n3, string2, false);
                    if (map2.containsKey(n4)) {
                        throw new iyg("SpecialEffect '" + string2 + "' has already been added to the map.");
                    }
                    efh efh2 = this.dr(node);
                    efh2.SpecialEffectType = n3;
                    map2.put(n4, efh2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (string2 == null) {
                        throw new iyg("Parsing of specialeffect " + i2 + " failed.", iyg2);
                    }
                    throw new iyg("Parsing of specialeffect '" + string2 + "' failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void a(String string, Map map2, Map map3) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        NodeList nodeList = document.getElementsByTagName("XML");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'XML' node found.");
        }
        og og2 = (og)map2.get("SpecialEffectNodes".toLowerCase());
        try {
            List list = jqv.h("SpecialEffect", nodeList.item(0));
            if (list.isEmpty()) {
                dkh.c(2, "SFSpecialEffectParser", "parseSpecialEffectTree() No 'SpecialEffect' nodes found.");
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    this.a(og2, (Node)list.get(i2), map2, map3);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of specialeffect " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
        if (!map3.isEmpty()) {
            for (og og3 : map3.values()) {
                og2.add(og3);
            }
        }
    }

    private SFSpecialEffect a(int n2, Node node) {
        SFSpecialEffect sFSpecialEffect = this.gln.createSpecialEffect(n2);
        if (sFSpecialEffect == null) {
            throw new cml("EffectClassType " + n2 + " is not handled by factory.");
        }
        bqk bqk2 = (bqk)this.WD.get(sFSpecialEffect.getEffectClassName());
        if (bqk2 == null) {
            throw new cml("SFClass for EffectClass '" + sFSpecialEffect.getEffectClassName() + "' was not found.");
        }
        this.a(node, bqk2, sFSpecialEffect);
        Node node2 = jqv.f("SFSpecialEffectComponents", node);
        if (node2 != null) {
            List list = jqv.h("SFSpecialEffectComponent", node2);
            for (Node node3 : list) {
                Node node4 = jqv.i("SFClassName", node3);
                String string = jqv.dJ(node4);
                if (string == null) {
                    dkh.c(5, this.getClass().getName(), "createSpecialEffect() : class name is null ");
                    continue;
                }
                short s2 = lut.sj(string);
                if (s2 == -1) {
                    dkh.c(5, this.getClass().getName(), "createSpecialEffect() : " + string);
                    continue;
                }
                SFSpecialEffectComponent sFSpecialEffectComponent = SFSpecialEffectComponentFactory.createSpecialEffectComponent(s2);
                if (sFSpecialEffectComponent == null) {
                    dkh.c(5, this.getClass().getName(), "createSpecialEffect() : failed to create component " + string);
                    continue;
                }
                bqk bqk3 = (bqk)this.WD.get(string);
                if (bqk3 == null) {
                    dkh.c(5, this.getClass().getName(), "createSpecialEffect() : failed to find reflected class " + string);
                    continue;
                }
                this.a(node3, bqk3, sFSpecialEffectComponent);
                sFSpecialEffect.addComponent(sFSpecialEffectComponent);
            }
        }
        return sFSpecialEffect;
    }

    private efh dr(Node node) {
        efh efh2 = new efh();
        boolean bl2 = false;
        double d2 = -1.0;
        Node node2 = null;
        NodeList nodeList = node.getChildNodes();
        int n2 = nodeList.getLength();
        for (int i2 = 0; i2 < n2; ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("SFMainEffect")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFDuration") || !((d2 = jqv.dN(node2)) <= 0.0) || d2 == -2.0) continue;
            throw new fwd("Duration is invalid.");
        }
        efh2.MainEffect = bl2;
        efh2.Duration = d2;
        return efh2;
    }

    private jsp ds(Node node) {
        jsp jsp2 = new jsp();
        List list = jqv.h("SFSpecialEffect", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFSpecialEffect' nodes found. ContainerManager has no subeffects defined.");
        }
        SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[list.size()];
        int n2 = sFSpecialEffectArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Node node2 = (Node)list.get(i2);
            try {
                Node node3 = jqv.i("SFClassName", node2);
                String string = jqv.dJ(node3);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'SFClassName' has invalid value.");
                }
                int n3 = lut.getEffectClassType(string);
                if (n3 <= 0) {
                    throw new fwd("EffectClassName '" + string + "' is invalid.");
                }
                SFSpecialEffect sFSpecialEffect = this.gln.createSpecialEffect(n3);
                if (sFSpecialEffect == null) {
                    throw new fwd("EffectClassType " + n3 + " is not handled by factory.");
                }
                bqk bqk2 = (bqk)this.WD.get(sFSpecialEffect.getEffectClassName());
                if (bqk2 == null) {
                    throw new fwd("SFClass for EffectClass '" + sFSpecialEffect.getEffectClassName() + "' was not found.");
                }
                sFSpecialEffectArray[i2] = this.a(n3, node2);
                sFSpecialEffectArray[i2].setSubEffect(true);
                sFSpecialEffectArray[i2].setEffectInstanceID(i2 + 1);
                if (sFSpecialEffectArray[i2].isMainEffect()) {
                    throw new fwd("SubEffect '" + string + "' can't be a maineffect.");
                }
                Node node4 = jqv.f("SFContainerManager", node2);
                if (node4 == null) continue;
                jsp jsp3 = this.ds(node4);
                sFSpecialEffectArray[i2].setContainerManager(jsp3);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of subspecialeffect " + i2 + " failed.", iyg2);
            }
        }
        jsp2.a(sFSpecialEffectArray);
        return jsp2;
    }

    public void b(String string, String string2, double d2) {
        jtz jtz2 = new jtz(hip.igT + "xml-files/common/specialeffect/effects_for_objects/" + string);
        Document document = jqv.al(jtz2);
        NodeList nodeList = document.getElementsByTagName("SFName");
        if (nodeList.getLength() == 0) {
            throw new kfc("No 'SFName' node found.");
        }
        int n2 = nodeList.getLength();
        for (int i2 = 0; i2 < n2; ++i2) {
            Node node = kqo.m(nodeList.item(i2));
            if (node == null) {
                assert (false);
                return;
            }
            String string3 = node.getNodeValue();
            if (!string3.equals(string2)) continue;
            this.a(document, nodeList.item(i2).getParentNode(), jtz2, d2);
            return;
        }
    }

    private void a(Document document, Node node, jtz jtz2, double d2) {
        Node node2 = jqv.f("SFLooping", node);
        if (node2 == null) {
            throw new kfc("No 'SFLooping' node found.");
        }
        Node node3 = kqo.eD(node2);
        if (node3 == null) {
            assert (false);
            return;
        }
        boolean bl2 = Boolean.parseBoolean(node3.getNodeValue());
        if (bl2) {
            dkh.c(0, "SFSpecialEffectParser", "setDuration() Looping. Setting duration to INFINITE");
            d2 = -2.0;
        }
        if ((node2 = jqv.f("SFDuration", node)) == null) {
            throw new kfc("No 'SFXML' node found.");
        }
        node3 = kqo.eF(node2);
        if (node3 == null) {
            assert (false);
            return;
        }
        node3.setNodeValue("" + Double.toString(d2));
        gbw.b(document, jtz2);
    }

    public void a(String string, String string2, int n2, boolean bl2, SFSpecialEffectConstants$AudioEffectTypes sFSpecialEffectConstants$AudioEffectTypes, String string3, float f2) {
        String string4 = null;
        switch (sFSpecialEffectConstants$AudioEffectTypes) {
            case SINGLE_AUDIO: {
                string4 = "specialeffect_node_template.xml";
                break;
            }
            case RANDOM_SINGLE_AUDIO: {
                string4 = "specialeffect_node_random_single_template.xml";
                break;
            }
            case RANDOM_SINGLE_CHANCE_AUDIO: {
                string4 = "specialeffect_node_random_single_chance_template.xml";
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        jtz jtz2 = new jtz(hip.igT + "worldbuilder/templates/" + string4);
        Document document = jqv.al(jtz2);
        if (document == null) {
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFName");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SFXML' node found.");
        }
        Object object = kqo.m(nodeList.item(0));
        if (object == null) {
            assert (false);
            return;
        }
        object.setNodeValue(string2);
        switch (sFSpecialEffectConstants$AudioEffectTypes) {
            case SINGLE_AUDIO: {
                this.a(string, document);
                break;
            }
            case RANDOM_SINGLE_AUDIO: 
            case RANDOM_SINGLE_CHANCE_AUDIO: {
                this.b(string, document);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        nodeList = document.getElementsByTagName("SFType");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SFXML' node found.");
        }
        object = kqo.bm(nodeList.item(0));
        if (object == null) {
            assert (false);
            return;
        }
        object.setNodeValue(Integer.toString(n2));
        nodeList = document.getElementsByTagName("SFDuration");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SFXML' node found.");
        }
        object = kqo.eF(nodeList.item(0));
        if (object == null) {
            assert (false);
            return;
        }
        if (bl2) {
            object.setNodeValue("-2.0");
        } else {
            object.setNodeValue("" + Float.toString(f2));
        }
        nodeList = document.getElementsByTagName("SFLooping");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SFLooping' node found.");
        }
        object = kqo.eD(nodeList.item(0));
        if (object == null) {
            assert (false);
            return;
        }
        object.setNodeValue(Boolean.toString(bl2));
        string3 = string3.toLowerCase();
        if (!string3.endsWith(".xml")) {
            string3 = string3 + ".xml";
        }
        boolean bl3 = false;
        object = "xml-files/common/specialeffect/effects_for_objects/" + string3;
        Document document2 = null;
        try {
            document2 = jqv.pK((String)object);
        }
        catch (kfc kfc2) {
            dkh.c(3, this.getClass().getSimpleName(), "addSpecialEffectNode() : File not found. Creating new from template. File = " + (String)object);
            try {
                document2 = jqv.pK("xml-files/common/specialeffect/template.xml");
                bl3 = true;
            }
            catch (kfc kfc3) {
                dkh.c(5, "SFSpecialEffectParser", "addSpecialEffectNode() Could not parse Original Doc: ");
                kfc2.printStackTrace();
                dkh.c(0, "SFSpecialEffectParser", "addSpecialEffectNode() Could not parse Template file:" + kfc3.getMessage());
                return;
            }
        }
        Node node = jqv.f("SFXML", document2);
        Node node2 = document2.importNode(document.getDocumentElement(), true);
        node.appendChild(node2);
        gbw.p(document2, hip.igT + (String)object);
        if (bl3) {
            this.bNN();
        }
    }

    private void bNN() {
        jtz[] jtzArray;
        cuj cuj2 = new cuj();
        Document document = cuj2.ajB();
        Element element = cuj2.a(document, jtw, new hhc(0, 1, 0));
        document.appendChild(element);
        jtz jtz2 = new jtz(hip.igT + "/" + "xml-files/common/specialeffect/effects_for_objects/");
        for (jtz jtz3 : jtzArray = jtz2.a(new fyp("xml"))) {
            if (!jtz3.isFile() || !jtz3.getName().endsWith(".xml")) continue;
            Element element2 = document.createElement(jtx);
            element2.setAttribute(jty, jtz3.getName());
            element.appendChild(element2);
        }
        String string = hip.igT + "xml-files/common/specialeffect/" + "specialeffects_for_objects_index.xml";
        gbw.p(document, string);
    }

    private void a(String string, Document document) {
        NodeList nodeList = document.getElementsByTagName("SFXMLFileName");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SFXML' node found.");
        }
        Node node = kqo.m(nodeList.item(0));
        if (node == null) {
            assert (false);
            return;
        }
        node.setNodeValue(string);
    }

    private void b(String string, Document document) {
        String string2 = "SFXMLFileName";
        if ((string = string.toLowerCase()).endsWith(".xml")) {
            string = string.substring(0, string.lastIndexOf("."));
        }
        for (int i2 = 1; i2 <= 8; ++i2) {
            Object object;
            String string3 = null;
            if (i2 == 1) {
                string3 = string + ".xml";
                if (string.endsWith("1")) {
                    string = string.substring(0, string.length() - 1);
                }
            } else {
                string3 = string + i2 + ".xml";
                object = new File(hip.igT + "xml/" + "/" + string3);
                if (!((File)object).exists()) {
                    return;
                }
                dkh.c(0, this.getClass().getSimpleName(), "setMultiFilenameNode() : File for node [" + string3 + "] exists!");
            }
            if ((object = document.getElementsByTagName(string2 + i2)).getLength() != 1) {
                throw new kfc("No 'SFXML' node found.");
            }
            Node node = kqo.m(object.item(0));
            if (node == null) {
                assert (false);
                return;
            }
            node.setNodeValue(string3);
        }
    }

    public void pc(String string) {
        String string2 = "^se_animaudio:" + string + ":.*:[0-9]{2}$";
        Map map2 = hsj.bvN();
        Map map3 = kvs.cgz();
        for (SFSpecialEffect sFSpecialEffect : map2.values()) {
            String string3 = sFSpecialEffect.getSpecialEffectName();
            if (string3 == null || !Pattern.matches(string2, string3)) continue;
            dkh.c(0, this.getClass().getSimpleName(), "filterForAudioEffects() : Found an AudioEffect: " + string3);
            map3.put(new Integer(sFSpecialEffect.getSpecialEffectType()), sFSpecialEffect);
        }
        String string4 = hip.igT + "xml-files/common/specialeffect/effects_for_objects/" + string + ".xml";
        new agn().a(map3, string4);
    }

    public void f(jtz jtz2, String string) {
        Document document = jqv.al(jtz2);
        if (document == null) {
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SoundInformation");
        if (nodeList.getLength() != 1) {
            throw new kfc("No 'SoundInformation' node found.");
        }
        NamedNodeMap namedNodeMap = nodeList.item(0).getAttributes();
        Node node = namedNodeMap.getNamedItem("FileName");
        if (node == null) {
            assert (false);
            return;
        }
        node.setNodeValue(string);
        gbw.b(document, jtz2);
    }

    private void a(og og2, Node node, Map map2, Map map3) {
        assert (og2 != null);
        assert (node != null);
        assert (map2 != null);
        assert (map3 != null);
        og og3 = null;
        try {
            boolean bl2 = jqv.h(node, "Group");
            String string = jqv.e(node, "Name");
            if (string == null || string.trim().equals("")) {
                throw new fwd("Attribute 'Name' has invalid value.");
            }
            if (bl2) {
                og3 = new og(20, 0, string);
                if (map2.containsKey(og3.getName().toLowerCase())) {
                    throw new iyg("Group '" + string + "' already exists.");
                }
            } else {
                if (string.endsWith("*")) {
                    string = string.substring(0, string.length());
                    String[] stringArray = lut.lxB;
                    int n2 = stringArray.length;
                    for (int i2 = 0; i2 < n2; ++i2) {
                        String string2 = string + stringArray[i2];
                        og3 = (og)map3.remove(string2.toLowerCase());
                        if (og3 == null) continue;
                        og2.add(og3);
                    }
                } else {
                    og3 = (og)map3.remove(string.toLowerCase());
                    if (og3 == null) {
                        dkh.c(5, "SFSpecialEffectParser", "parseSpecialEffectNode() Could not find node for specialeffect '" + string + "'");
                        return;
                    }
                    og2.add(og3);
                }
                return;
            }
            og2.add(og3);
            map2.put(og3.getName().toLowerCase(), og3);
            List list = jqv.h("SpecialEffect", node);
            if (list.isEmpty()) {
                return;
            }
            int n3 = list.size();
            for (int i3 = 0; i3 < n3; ++i3) {
                try {
                    this.a(og3, (Node)list.get(i3), map2, map3);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of sub specialeffect " + i3 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            if (og3 == null) {
                throw new iyg("Parsing of group '" + og2.getName() + "' failed.", iyg3);
            }
            throw new iyg("Parsing of group '" + og3.getName() + "' failed.", iyg3);
        }
    }

    private int r(String string, boolean bl2) {
        int n2 = string.hashCode();
        n2 = Math.abs(n2);
        if (!bl2 && hip.iep) assert (!this.jtz.contains(n2));
        this.jtz.add(n2);
        return n2;
    }
}

