// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lzj
extends lwu {
    public static final String bitl = "SpecialEffectFiles";
    public static final String bitm = "SFX";
    public static final String bitn = "Filename";
    public static final nmk bito = new nmk(0, 1, 0);
    private final SFSpecialEffectFactory bitp = new SFSpecialEffectFactory();
    private final Map bitq = SFGamelogicInfo.scn();
    private final List bitr = ner.rzj();

    public void qqe() {
        Object object;
        Object object2;
        Object object32;
        Document document = null;
        String string = "xml-files/common/specialeffect/specialeffects_for_objects_index.xml";
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file! -> " + String.valueOf(acn2));
            return;
        }
        if (document == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseAllEffects() : Error Parsing SFX Index file. Document is null!");
            return;
        }
        Node node = lrq.aaa(bitl, (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "parseAllEffects() : SFFile [" + string + "] is invalid!");
            assert (false);
            return;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(bito)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return;
        }
        List list = lrq.aac(bitm, node);
        ArrayList arrayList = ner.rzj();
        for (Object object32 : list) {
            object2 = object32.getAttributes();
            object = object2.getNamedItem(bitn);
            if (object != null) {
                String string2 = object.getNodeValue();
                arrayList.add(string2);
                continue;
            }
            assert (false) : "AttribNode is null";
        }
        String string3 = "xml-files/common/specialeffect/specialeffects.xml";
        object32 = "xml-files/common/specialeffect/specialeffects_1air_arc_em_fm_gm.xml";
        object2 = "xml-files/common/specialeffect/specialeffects_2lm_nm_sc_wat_wc.xml";
        object = new lzj();
        if (SFDarkfallConfig.sah()) {
            ((lzj)object).aaf(string3, SFGamelogicInfo.jde());
            ((lzj)object).aaa((String)object32, SFGamelogicInfo.jde(), false, false);
            ((lzj)object).aaa((String)object2, SFGamelogicInfo.jde(), false, false);
            SFGamelogicInfo.scb().clear();
            ((lzj)object).aag(string3, SFGamelogicInfo.scc());
            ((lzj)object).aag((String)object32, SFGamelogicInfo.scc());
            ((lzj)object).aag((String)object2, SFGamelogicInfo.scc());
            this.aaa((lzj)object, arrayList);
        } else if (SFDarkfallConfig.sal()) {
            ((lzj)object).aag(string3, SFGamelogicInfo.scc());
            ((lzj)object).aag((String)object32, SFGamelogicInfo.scc());
            ((lzj)object).aag((String)object2, SFGamelogicInfo.scc());
        } else {
            ((lzj)object).aaf(string3, SFGamelogicInfo.jde());
            ((lzj)object).aaa((String)object32, SFGamelogicInfo.jde(), false, false);
            ((lzj)object).aaa((String)object2, SFGamelogicInfo.jde(), false, false);
            this.aaa((lzj)object, arrayList);
        }
        SFSpecialEffectConstants.jcy();
    }

    private void aaa(lzj lzj2, List list) {
        int n = 0;
        for (String string : list) {
            String string2 = "xml-files/common/specialeffect/effects_for_objects/" + string;
            try {
                lzj2.aaa(string2, SFGamelogicInfo.jde(), false, true);
            }
            catch (acf | RuntimeException exception) {
                ++n;
                nhv.aav(5, "SFSpecialEffectParser", "parseObjectEffects() [" + string2 + "], named by specialeffects_for_objects_index.xml, did not load - its effects are missing, every other object's still load: " + String.valueOf(exception));
            }
        }
        if (n > 0) {
            nhv.aav(5, "SFSpecialEffectParser", "parseObjectEffects() " + n + " of " + list.size() + " object effect files did not load - see the lines above.");
        }
    }

    private void qqf() {
        assert (false);
        String string = "xml-files/common/specialeffect/specialeffects_worldbuilder.xml";
        nhv.aav(0, this.getClass().getSimpleName(), "parseAllEffects() : File = " + string);
        lzj lzj2 = new lzj();
        lzj2.aaa(string, SFGamelogicInfo.jde(), false, true);
        String string2 = "^se_animaudio:.*:[0-9]{2}$";
        Map map2 = SFGamelogicInfo.jde();
        HashSet<String> hashSet = new HashSet<String>();
        for (SFSpecialEffect object : map2.values()) {
            String string3 = object.getSpecialEffectName();
            if (string3 == null || !Pattern.matches(string2, string3)) continue;
            nhv.aav(0, this.getClass().getSimpleName(), "filterForAudioEffects() : Found an AudioEffect: " + string3);
            StringTokenizer stringTokenizer = new StringTokenizer(string3, ":");
            stringTokenizer.nextToken();
            String string4 = stringTokenizer.nextToken();
            nhv.aav(0, this.getClass().getSimpleName(), "TEST_Split_Files() : AnimNamew = " + string4);
            hashSet.add(string4);
        }
        nhv.aav(0, this.getClass().getSimpleName(), "TEST_Split_Files() : Done. This many Different Files: " + hashSet.size());
        for (String string5 : hashSet) {
            this.blc(string5);
        }
    }

    public void aaf(String string, Map map2) {
        this.aaa(string, map2, true, false);
    }

    public void aaa(String string, Map map2, boolean bl, boolean bl2) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        if (map2 == null) {
            throw new ach("SpecialEffectMap is null.");
        }
        Document document = null;
        document = lrq.bfw(string);
        lrq.aaa(document, bito);
        NodeList nodeList = document.getElementsByTagName("SFXML");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SFXML' node found.");
        }
        if (bl) {
            map2.clear();
            SFGamelogicInfo.scb().clear();
        }
        try {
            List list = lrq.aac("SFSpecialEffect", nodeList.item(0));
            if (list.isEmpty()) {
                nhv.aav(2, "SFSpecialEffectParser", "parseSpecialEffects() No 'SFSpecialEffect' nodes found.");
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                Node node = (Node)list.get(i);
                String string2 = null;
                try {
                    Node node2 = lrq.aad("SFClassName", node);
                    String string3 = lrq.aay(node2);
                    if (string3 == null || string3.trim().equals("")) {
                        throw new aci("Node 'SFClassName' has invalid value.");
                    }
                    int n2 = SFSpecialEffectConstants.getEffectClassType(string3);
                    if (n2 <= 0) {
                        throw new aci("EffectClassName '" + string3 + "' is invalid.");
                    }
                    node2 = lrq.aad("SFName", node);
                    string2 = lrq.aay(node2);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Node 'SFName' has invalid value.");
                    }
                    int n3 = this.aax(string2, bl2);
                    Integer n4 = new Integer(n3);
                    this.aab(n3, string2, bl2);
                    if (map2.containsKey(n4) && !bl2) {
                        throw new acf("SpecialEffect '" + string2 + "' has already been added to the map.");
                    }
                    SFSpecialEffect sFSpecialEffect = this.aac(n2, node);
                    sFSpecialEffect.setSpecialEffectType(n3);
                    Node node3 = lrq.aaa("SFContainerManager", node);
                    if (node3 != null) {
                        dpo dpo2 = this.ame(node3);
                        sFSpecialEffect.setContainerManager(dpo2);
                    }
                    map2.put(n4, sFSpecialEffect);
                    continue;
                }
                catch (acf acf2) {
                    if (string2 == null) {
                        throw new acf("Parsing of specialeffect " + i + " failed.", acf2);
                    }
                    throw new acf("Parsing of specialeffect '" + string2 + "' failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private void aab(int n, String string, boolean bl) {
        Integer n2 = new Integer(n);
        Map map2 = SFGamelogicInfo.scb();
        if (!bl) {
            if (map2.containsKey(string.toLowerCase())) {
                throw new acf("A specialeffect with name='" + string + "' has already been addded to the map.");
            }
            if (map2.containsKey(n2)) {
                throw new acf("A specialeffect with type=" + n + " has already been addded to the map.");
            }
        } else {
            if (!map2.containsKey(string.toLowerCase()) && map2.containsKey(n2)) {
                throw new acf("A specialeffect '" + string + "' overriding type but not name.");
            }
            if (map2.containsKey(string.toLowerCase()) && !map2.containsKey(n2)) {
                throw new acf("A specialeffect '" + string + "' overriding name but not type.");
            }
        }
        map2.put(n2, string);
        map2.put(string.toLowerCase(), n2);
    }

    public void aag(String string, Map map2) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        if (map2 == null) {
            throw new ach("SpecialEffectMap is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bito);
        NodeList nodeList = document.getElementsByTagName("SFXML");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SFXML' node found.");
        }
        try {
            List list = lrq.aac("SFSpecialEffect", nodeList.item(0));
            if (list.isEmpty()) {
                nhv.aav(2, "SFSpecialEffectParser", "parseSpecialEffectsOnServer() No 'SFSpecialEffect' nodes found.");
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                Node node = (Node)list.get(i);
                String string2 = null;
                try {
                    Node node2 = lrq.aad("SFName", node);
                    string2 = lrq.aay(node2);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Node 'SFName' has invalid value.");
                    }
                    int n2 = this.aax(string2, false);
                    Integer n3 = new Integer(n2);
                    this.aab(n2, string2, false);
                    if (map2.containsKey(n3)) {
                        throw new acf("SpecialEffect '" + string2 + "' has already been added to the map.");
                    }
                    dpb dpb2 = this.amd(node);
                    dpb2.SpecialEffectType = n2;
                    map2.put(n3, dpb2);
                    continue;
                }
                catch (acf acf2) {
                    if (string2 == null) {
                        throw new acf("Parsing of specialeffect " + i + " failed.", acf2);
                    }
                    throw new acf("Parsing of specialeffect '" + string2 + "' failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void aaa(String string, Map map2, Map map3) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bito);
        NodeList nodeList = document.getElementsByTagName("XML");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'XML' node found.");
        }
        mys mys2 = (mys)map2.get("SpecialEffectNodes".toLowerCase());
        try {
            List list = lrq.aac("SpecialEffect", nodeList.item(0));
            if (list.isEmpty()) {
                nhv.aav(2, "SFSpecialEffectParser", "parseSpecialEffectTree() No 'SpecialEffect' nodes found.");
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    this.aaa(mys2, (Node)list.get(i), map2, map3);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of specialeffect " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
        if (!map3.isEmpty()) {
            for (mys mys3 : map3.values()) {
                mys2.add(mys3);
            }
        }
    }

    private SFSpecialEffect aac(int n, Node node) {
        SFSpecialEffect sFSpecialEffect = this.bitp.createSpecialEffect(n);
        if (sFSpecialEffect == null) {
            throw new ach("EffectClassType " + n + " is not handled by factory.");
        }
        dyl dyl2 = (dyl)this.bitq.get(sFSpecialEffect.getEffectClassName());
        if (dyl2 == null) {
            throw new ach("SFClass for EffectClass '" + sFSpecialEffect.getEffectClassName() + "' was not found.");
        }
        this.aaa(node, dyl2, sFSpecialEffect);
        Node node2 = lrq.aaa("SFSpecialEffectComponents", node);
        if (node2 != null) {
            List list = lrq.aac("SFSpecialEffectComponent", node2);
            for (Node node3 : list) {
                Node node4 = lrq.aad("SFClassName", node3);
                String string = lrq.aay(node4);
                if (string == null) {
                    nhv.aav(5, this.getClass().getName(), "createSpecialEffect() : class name is null ");
                    continue;
                }
                short s = SFSpecialEffectConstants.ari(string);
                if (s == -1) {
                    nhv.aav(5, this.getClass().getName(), "createSpecialEffect() : " + string);
                    continue;
                }
                SFSpecialEffectComponent sFSpecialEffectComponent = SFSpecialEffectComponentFactory.createSpecialEffectComponent(s);
                if (sFSpecialEffectComponent == null) {
                    nhv.aav(5, this.getClass().getName(), "createSpecialEffect() : failed to create component " + string);
                    continue;
                }
                dyl dyl3 = (dyl)this.bitq.get(string);
                if (dyl3 == null) {
                    nhv.aav(5, this.getClass().getName(), "createSpecialEffect() : failed to find reflected class " + string);
                    continue;
                }
                this.aaa(node3, dyl3, sFSpecialEffectComponent);
                sFSpecialEffect.addComponent(sFSpecialEffectComponent);
            }
        }
        return sFSpecialEffect;
    }

    private dpb amd(Node node) {
        dpb dpb2 = new dpb();
        boolean bl = false;
        double d = -1.0;
        Node node2 = null;
        NodeList nodeList = node.getChildNodes();
        int n = nodeList.getLength();
        for (int i = 0; i < n; ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("SFMainEffect")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (!node2.getNodeName().equals("SFDuration") || !((d = lrq.abc(node2)) <= 0.0) || d == -2.0) continue;
            throw new aci("Duration is invalid.");
        }
        dpb2.MainEffect = bl;
        dpb2.Duration = d;
        return dpb2;
    }

    private dpo ame(Node node) {
        dpo dpo2 = new dpo();
        List list = lrq.aac("SFSpecialEffect", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFSpecialEffect' nodes found. ContainerManager has no subeffects defined.");
        }
        SFSpecialEffect[] sFSpecialEffectArray = new SFSpecialEffect[list.size()];
        int n = sFSpecialEffectArray.length;
        for (int i = 0; i < n; ++i) {
            Node node2 = (Node)list.get(i);
            try {
                Node node3 = lrq.aad("SFClassName", node2);
                String string = lrq.aay(node3);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'SFClassName' has invalid value.");
                }
                int n2 = SFSpecialEffectConstants.getEffectClassType(string);
                if (n2 <= 0) {
                    throw new aci("EffectClassName '" + string + "' is invalid.");
                }
                SFSpecialEffect sFSpecialEffect = this.bitp.createSpecialEffect(n2);
                if (sFSpecialEffect == null) {
                    throw new aci("EffectClassType " + n2 + " is not handled by factory.");
                }
                dyl dyl2 = (dyl)this.bitq.get(sFSpecialEffect.getEffectClassName());
                if (dyl2 == null) {
                    throw new aci("SFClass for EffectClass '" + sFSpecialEffect.getEffectClassName() + "' was not found.");
                }
                sFSpecialEffectArray[i] = this.aac(n2, node2);
                sFSpecialEffectArray[i].setSubEffect(true);
                sFSpecialEffectArray[i].setEffectInstanceID(i + 1);
                if (sFSpecialEffectArray[i].isMainEffect()) {
                    throw new aci("SubEffect '" + string + "' can't be a maineffect.");
                }
                Node node4 = lrq.aaa("SFContainerManager", node2);
                if (node4 == null) continue;
                dpo dpo3 = this.ame(node4);
                sFSpecialEffectArray[i].setContainerManager(dpo3);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of subspecialeffect " + i + " failed.", acf2);
            }
        }
        dpo2.aaa(sFSpecialEffectArray);
        return dpo2;
    }

    public void aaa(String string, String string2, double d) {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/common/specialeffect/effects_for_objects/" + string);
        Document document = lrq.aan(lqo2);
        NodeList nodeList = document.getElementsByTagName("SFName");
        if (nodeList.getLength() == 0) {
            throw new acn("No 'SFName' node found.");
        }
        int n = nodeList.getLength();
        for (int i = 0; i < n; ++i) {
            Node node = lqq.aas(nodeList.item(i));
            if (node == null) {
                assert (false);
                return;
            }
            String string3 = node.getNodeValue();
            if (!string3.equals(string2)) continue;
            this.aaa(document, nodeList.item(i).getParentNode(), lqo2, d);
            return;
        }
    }

    private void aaa(Document document, Node node, lqo lqo2, double d) {
        Node node2 = lrq.aaa("SFLooping", node);
        if (node2 == null) {
            throw new acn("No 'SFLooping' node found.");
        }
        Node node3 = lqq.aat(node2);
        if (node3 == null) {
            assert (false);
            return;
        }
        boolean bl = Boolean.parseBoolean(node3.getNodeValue());
        if (bl) {
            nhv.aav(0, "SFSpecialEffectParser", "setDuration() Looping. Setting duration to INFINITE");
            d = -2.0;
        }
        if ((node2 = lrq.aaa("SFDuration", node)) == null) {
            throw new acn("No 'SFXML' node found.");
        }
        node3 = lqq.aaw(node2);
        if (node3 == null) {
            assert (false);
            return;
        }
        node3.setNodeValue(Double.toString(d));
        lrr.aaa(document, lqo2);
    }

    public void aaa(String string, String string2, int n, boolean bl, SFSpecialEffectConstants$AudioEffectTypes sFSpecialEffectConstants$AudioEffectTypes, String object, float f) {
        String string3 = null;
        switch (sFSpecialEffectConstants$AudioEffectTypes) {
            case SINGLE_AUDIO: {
                string3 = "specialeffect_node_template.xml";
                break;
            }
            case RANDOM_SINGLE_AUDIO: {
                string3 = "specialeffect_node_random_single_template.xml";
                break;
            }
            case RANDOM_SINGLE_CHANCE_AUDIO: {
                string3 = "specialeffect_node_random_single_chance_template.xml";
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/templates/" + string3);
        Document document = lrq.aan(lqo2);
        if (document == null) {
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFName");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SFXML' node found.");
        }
        Object object2 = lqq.aas(nodeList.item(0));
        if (object2 == null) {
            assert (false);
            return;
        }
        object2.setNodeValue(string2);
        switch (sFSpecialEffectConstants$AudioEffectTypes) {
            case SINGLE_AUDIO: {
                this.aad(string, document);
                break;
            }
            case RANDOM_SINGLE_AUDIO: 
            case RANDOM_SINGLE_CHANCE_AUDIO: {
                this.aae(string, document);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        nodeList = document.getElementsByTagName("SFType");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SFXML' node found.");
        }
        object2 = lqq.aau(nodeList.item(0));
        if (object2 == null) {
            assert (false);
            return;
        }
        object2.setNodeValue(Integer.toString(n));
        nodeList = document.getElementsByTagName("SFDuration");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SFXML' node found.");
        }
        object2 = lqq.aaw(nodeList.item(0));
        if (object2 == null) {
            assert (false);
            return;
        }
        if (bl) {
            object2.setNodeValue("-2.0");
        } else {
            object2.setNodeValue(Float.toString(f));
        }
        nodeList = document.getElementsByTagName("SFLooping");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SFLooping' node found.");
        }
        object2 = lqq.aat(nodeList.item(0));
        if (object2 == null) {
            assert (false);
            return;
        }
        object2.setNodeValue(Boolean.toString(bl));
        object = ((String)object).toLowerCase();
        if (!((String)object).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        boolean bl2 = false;
        object2 = "xml-files/common/specialeffect/effects_for_objects/" + (String)object;
        Document document2 = null;
        try {
            document2 = lrq.bfw((String)object2);
        }
        catch (acn acn2) {
            nhv.aav(3, this.getClass().getSimpleName(), "addSpecialEffectNode() : File not found. Creating new from template. File = " + (String)object2);
            try {
                document2 = lrq.bfw("xml-files/common/specialeffect/template.xml");
                bl2 = true;
            }
            catch (acn acn3) {
                nhv.aav(5, "SFSpecialEffectParser", "addSpecialEffectNode() Could not parse Original Doc: ");
                acn2.printStackTrace();
                nhv.aav(0, "SFSpecialEffectParser", "addSpecialEffectNode() Could not parse Template file:" + acn3.getMessage());
                return;
            }
        }
        Node node = lrq.aaa("SFXML", (Node)document2);
        Node node2 = document2.importNode(document.getDocumentElement(), true);
        node.appendChild(node2);
        lrr.aaa(document2, SFDarkfallConfig.bprh + (String)object2);
        if (bl2) {
            this.qqg();
        }
    }

    private void qqg() {
        lqo[] lqoArray;
        lrs lrs2 = new lrs();
        Document document = lrs2.qnj();
        Element element = lrs2.aaa(document, bitl, new nmk(0, 1, 0));
        document.appendChild(element);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "/xml-files/common/specialeffect/effects_for_objects/");
        for (lqo lqo3 : lqoArray = lqo2.aaa(new lrb("xml"))) {
            if (!lqo3.isFile() || !lqo3.getName().endsWith(".xml")) continue;
            Element element2 = document.createElement(bitm);
            element2.setAttribute(bitn, lqo3.getName());
            element.appendChild(element2);
        }
        String string = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/specialeffects_for_objects_index.xml";
        lrr.aaa(document, string);
    }

    private void aad(String string, Document document) {
        NodeList nodeList = document.getElementsByTagName("SFXMLFileName");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SFXML' node found.");
        }
        Node node = lqq.aas(nodeList.item(0));
        if (node == null) {
            assert (false);
            return;
        }
        node.setNodeValue(string);
    }

    private void aae(String string, Document document) {
        String string2 = "SFXMLFileName";
        if ((string = string.toLowerCase()).endsWith(".xml")) {
            string = string.substring(0, string.lastIndexOf("."));
        }
        for (int i = 1; i <= 8; ++i) {
            Object object;
            String string3 = null;
            if (i == 1) {
                string3 = string + ".xml";
                if (string.endsWith("1")) {
                    string = string.substring(0, string.length() - 1);
                }
            } else {
                string3 = string + i + ".xml";
                object = new File(SFDarkfallConfig.bprh + "xml//" + string3);
                if (!((File)object).exists()) {
                    return;
                }
                nhv.aav(0, this.getClass().getSimpleName(), "setMultiFilenameNode() : File for node [" + string3 + "] exists!");
            }
            if ((object = document.getElementsByTagName(string2 + i)).getLength() != 1) {
                throw new acn("No 'SFXML' node found.");
            }
            Node node = lqq.aas(object.item(0));
            if (node == null) {
                assert (false);
                return;
            }
            node.setNodeValue(string3);
        }
    }

    public void blc(String string) {
        String string2 = "^se_animaudio:" + string + ":.*:[0-9]{2}$";
        Map map2 = SFGamelogicInfo.jde();
        Map map3 = ner.rzk();
        for (SFSpecialEffect sFSpecialEffect : map2.values()) {
            String string3 = sFSpecialEffect.getSpecialEffectName();
            if (string3 == null || !Pattern.matches(string2, string3)) continue;
            nhv.aav(0, this.getClass().getSimpleName(), "filterForAudioEffects() : Found an AudioEffect: " + string3);
            map3.put(new Integer(sFSpecialEffect.getSpecialEffectType()), sFSpecialEffect);
        }
        String string4 = SFDarkfallConfig.bprh + "xml-files/common/specialeffect/effects_for_objects/" + string + ".xml";
        new lzl().aah(map3, string4);
    }

    public void aah(lqo lqo2, String string) {
        Document document = lrq.aan(lqo2);
        if (document == null) {
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SoundInformation");
        if (nodeList.getLength() != 1) {
            throw new acn("No 'SoundInformation' node found.");
        }
        NamedNodeMap namedNodeMap = nodeList.item(0).getAttributes();
        Node node = namedNodeMap.getNamedItem("FileName");
        if (node == null) {
            assert (false);
            return;
        }
        node.setNodeValue(string);
        lrr.aaa(document, lqo2);
    }

    private void aaa(mys mys2, Node node, Map map2, Map map3) {
        assert (mys2 != null);
        assert (node != null);
        assert (map2 != null);
        assert (map3 != null);
        mys mys3 = null;
        try {
            boolean bl = lrq.aad(node, "Group");
            String string = lrq.aaa(node, "Name");
            if (string == null || string.trim().equals("")) {
                throw new aci("Attribute 'Name' has invalid value.");
            }
            if (bl) {
                mys3 = new mys(20, 0, string);
                if (map2.containsKey(mys3.getName().toLowerCase())) {
                    throw new acf("Group '" + string + "' already exists.");
                }
            } else {
                if (string.endsWith("*")) {
                    string = string.substring(0, string.length());
                    String[] stringArray = SFSpecialEffectConstants.ycj;
                    int n = stringArray.length;
                    for (int i = 0; i < n; ++i) {
                        String string2 = string + stringArray[i];
                        mys3 = (mys)map3.remove(string2.toLowerCase());
                        if (mys3 == null) continue;
                        mys2.add(mys3);
                    }
                } else {
                    mys3 = (mys)map3.remove(string.toLowerCase());
                    if (mys3 == null) {
                        nhv.aav(5, "SFSpecialEffectParser", "parseSpecialEffectNode() Could not find node for specialeffect '" + string + "'");
                        return;
                    }
                    mys2.add(mys3);
                }
                return;
            }
            mys2.add(mys3);
            map2.put(mys3.getName().toLowerCase(), mys3);
            List list = lrq.aac("SpecialEffect", node);
            if (list.isEmpty()) {
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    this.aaa(mys3, (Node)list.get(i), map2, map3);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of sub specialeffect " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            if (mys3 == null) {
                throw new acf("Parsing of group '" + mys2.getName() + "' failed.", acf3);
            }
            throw new acf("Parsing of group '" + mys3.getName() + "' failed.", acf3);
        }
    }

    private int aax(String string, boolean bl) {
        int n = string.hashCode();
        n = Math.abs(n);
        if (!bl && SFDarkfallConfig.bpli) assert (!this.bitr.contains(n));
        this.bitr.add(n);
        return n;
    }
}

