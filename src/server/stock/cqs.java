// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class cqs {
    private final boolean bX = false;
    hhc bi = new hhc(0, 2);
    String jF;

    public jny fD(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/states/" + string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        return this.e(document, kqo.qK(string));
    }

    private jny e(Document document, String string) {
        jny jny2 = null;
        Node node = jqv.f("SFAnimationStateTemplate", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFANIMATIONSTATE_TEMPLATE [" + string + "] is invalid!");
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (hhc2.equals(this.bi)) {
            jny2 = this.a(node, hhc2);
            jny2.aL(string);
        } else if (hhc2.equals(new hhc(0, 3))) {
            jny2 = this.a(node, hhc2);
            jny2.aL(string);
        } else {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
        }
        return jny2;
    }

    private jny a(Node node, hhc hhc2) {
        jny jny2 = new jny();
        Node node2 = null;
        String string = null;
        node2 = jqv.f("Name", node);
        if (node2 != null) {
            string = jqv.dJ(node2);
            jny2.setName(string);
        }
        node2 = jqv.f("AnimationStateList", node);
        NodeList nodeList = node2.getChildNodes();
        hb hb2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("AnimationState") || (hb2 = hhc2.equals(new hhc(0, 3)) ? this.aK(node2) : this.aL(node2)) == null) continue;
            this.a(hb2, this.jF);
            jny2.e(hb2);
        }
        return jny2;
    }

    private hb aK(Node node) {
        List list;
        List list2;
        List list3;
        String string = null;
        hb hb2 = new hb();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("ID");
        if (node2 != null) {
            hb2.ae(Integer.parseInt(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Loop")) != null) {
            hb2.setLooping(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Partial")) != null) {
            hb2.t(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Duration")) != null) {
            hb2.F(Float.parseFloat(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("RemovePartial")) != null) {
            hb2.u(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("SetName")) != null) {
            hb2.setSetName(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("PlaybackType")) != null) {
            hb2.ag(Integer.parseInt(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Speed")) != null) {
            hb2.B(Float.parseFloat(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("StopAtPosition")) != null) {
            hb2.v(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("FallbackState")) != null) {
            hb2.x(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("StopPositionNormalized")) != null) {
            float f2 = Float.parseFloat(node2.getNodeValue());
            if (f2 > 0.7f && f2 < 0.95f) {
                f2 = 0.95f;
            }
            hb2.G(f2);
        }
        if ((node2 = jqv.f(string = "AlternativeSets", node)) != null && (list3 = this.aO(node2)) != null && !list3.isEmpty()) {
            hb2.e(list3);
        }
        if ((node2 = jqv.f(string = "ChainedStates", node)) != null && (list2 = this.aP(node2)) != null && !list2.isEmpty()) {
            int[] nArray = new int[list2.size()];
            int n2 = 0;
            for (String string2 : list2) {
                nArray[n2] = Integer.parseInt(string2);
                ++n2;
            }
            hb2.c(nArray);
        }
        if ((node2 = jqv.f(string = "EffectList", node)) != null && (list = this.aN(node2)) != null && !list.isEmpty()) {
            hb2.f(list);
        }
        return hb2;
    }

    private hb aL(Node node) {
        assert (false);
        String string = null;
        hb hb2 = new hb();
        Node node2 = jqv.f("StateID", node);
        if (node2 != null) {
            hb2.ae(jqv.dO(node2));
        }
        if ((node2 = jqv.f("StateLoop", node)) != null) {
            hb2.setLooping(jqv.dQ(node2));
        }
        if ((node2 = jqv.f("StatePurePartial", node)) != null) {
            hb2.t(jqv.dQ(node2));
        }
        if ((node2 = jqv.f("StateDuration", node)) != null) {
            hb2.F(jqv.dL(node2));
        }
        node2 = jqv.f("StateInfoList", node);
        NodeList nodeList = node2.getChildNodes();
        Node node3 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            List list;
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("StateInfo")) continue;
            node3 = jqv.f("AnimationSetID", node2);
            if (node3 != null && !hb2.isPartial()) {
                hb2.setSetName(jqv.dJ(node3));
            }
            if ((node3 = jqv.f("AnimationExtraSetID", node2)) != null && hb2.isPartial()) {
                hb2.setSetName(jqv.dJ(node3));
            }
            if ((node3 = jqv.f("MainSetPlaybackType", node2)) != null && !hb2.isPartial()) {
                hb2.ag(jqv.dO(node3));
            }
            if ((node3 = jqv.f("ExtraSetPlaybackType", node2)) != null && hb2.isPartial()) {
                hb2.ag(jqv.dO(node3));
            }
            if ((node3 = jqv.f("ExtraSetPlaybackSpeed", node2)) != null && hb2.isPartial()) {
                hb2.B(jqv.dL(node3));
            }
            if ((node3 = jqv.f("MainSetPlaybackSpeed", node2)) != null && !hb2.isPartial()) {
                hb2.B(jqv.dL(node3));
            }
            if ((node3 = jqv.f(string = "MainSetAlternativeSets", node2)) != null && !hb2.isPartial() && (list = this.aM(node3)) != null && !list.isEmpty()) {
                hb2.e(list);
            }
            if ((node3 = jqv.f(string = "ExtraSetAlternativeSets", node2)) != null && hb2.isPartial() && (list = this.aM(node3)) != null && !list.isEmpty()) {
                hb2.e(list);
            }
            if ((node3 = jqv.f(string = "EffectList", node2)) == null || (list = this.aN(node3)) == null || list.isEmpty()) continue;
            hb2.f(list);
        }
        return hb2;
    }

    private List aM(Node node) {
        ArrayList arrayList = null;
        List list = jqv.h("AltSetID", node);
        if (list != null && !list.isEmpty()) {
            arrayList = kvs.cgy();
            for (Node node2 : list) {
                String string = jqv.dJ(node2);
                if (string != null) {
                    arrayList.add(string);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "getAlternativeSets() : Node AltSetID, is invalid!");
                assert (false);
            }
        }
        return arrayList;
    }

    private List aN(Node node) {
        ArrayList arrayList = null;
        List list = jqv.h("Effect", node);
        if (list != null && !list.isEmpty()) {
            arrayList = kvs.cgy();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                SFVector3 sFVector3;
                eyb eyb2 = new eyb();
                Node node2 = (Node)iterator.next();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                Node node3 = namedNodeMap.getNamedItem("ID");
                if (node3 != null) {
                    eyb2.rV(Integer.parseInt(node3.getNodeValue()));
                }
                if ((node3 = namedNodeMap.getNamedItem("StartTime")) != null) {
                    eyb2.setStartTime(Float.parseFloat(node3.getNodeValue()));
                }
                if ((node3 = namedNodeMap.getNamedItem("BoneName")) != null) {
                    eyb2.iB(node3.getNodeValue());
                }
                if ((sFVector3 = jqv.dS(node3 = jqv.f("Offset", node2))) != null) {
                    eyb2.setOffset(sFVector3);
                } else {
                    dkh.c(5, this.getClass().getName(), "getAnimationStateEffects() : Node Offset, is invalid!");
                    assert (false);
                }
                arrayList.add(eyb2);
            }
        }
        return arrayList;
    }

    private void a(hb hb2, String string) {
        if (string == null) {
            dkh.c(5, this.getClass().getSimpleName(), "addAnimationSpecialEffects() : AnimationFIlename is null!");
            assert (false);
            return;
        }
        if (!hip.iep) {
            String string2 = this.k(string, hb2.fk());
            DecimalFormat decimalFormat = new DecimalFormat("##");
            decimalFormat.setMinimumIntegerDigits(2);
            int n2 = 1;
            String string3 = decimalFormat.format(n2);
            String string4 = string2 + string3;
            if (lut.sm(string4)) {
                eyb eyb2 = new eyb();
                eyb2.rV(lut.Q(string4));
                List list = hb2.ft();
                if (list == null) {
                    list = kvs.Il(2);
                    hb2.f(list);
                }
                list.add(eyb2);
            }
        }
    }

    public String k(String string, int n2) {
        String string2 = string.toLowerCase();
        int n3 = string2.lastIndexOf(".");
        string2 = string2.substring(0, n3);
        String string3 = byg.ku(n2);
        String string4 = "se_animaudio:" + string2 + ":" + string3 + ":";
        return string4;
    }

    private List aO(Node node) {
        ArrayList arrayList = null;
        List list = jqv.h("AlternativeSet", node);
        if (list != null && !list.isEmpty()) {
            arrayList = kvs.cgy();
            for (Node node2 : list) {
                String string = node2.getAttributes().getNamedItem("SetName").getNodeValue();
                if (string != null) {
                    arrayList.add(string);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "getAlternativeSets() : Node AltSetID, is invalid!");
                assert (false);
            }
        }
        return arrayList;
    }

    private List aP(Node node) {
        ArrayList arrayList = null;
        List list = jqv.h("ChainedState", node);
        if (list != null && !list.isEmpty()) {
            arrayList = kvs.cgy();
            for (Node node2 : list) {
                String string = node2.getAttributes().getNamedItem("StateID").getNodeValue();
                if (string != null) {
                    arrayList.add(string);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "getChainedStates() : Node ChainedState, is invalid!");
                assert (false);
            }
        }
        return arrayList;
    }

    public void B(String string) {
        this.jF = string;
    }
}

