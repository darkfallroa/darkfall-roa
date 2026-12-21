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
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class lvn {
    private final boolean bign = false;
    nmk hlo = new nmk(0, 2);
    String gpx;

    public nni bjg(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/states/" + string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        return this.aau(document, lqq.bfc(string));
    }

    private nni aau(Document document, String string) {
        nni nni2 = null;
        Node node = lrq.aaa("SFAnimationStateTemplate", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFANIMATIONSTATE_TEMPLATE [" + string + "] is invalid!");
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (nmk2.equals(this.hlo)) {
            nni2 = this.aab(node, nmk2);
            nni2.avo(string);
        } else if (nmk2.equals(new nmk(0, 3))) {
            nni2 = this.aab(node, nmk2);
            nni2.avo(string);
        } else {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
        }
        return nni2;
    }

    private nni aab(Node node, nmk nmk2) {
        nni nni2 = new nni();
        Node node2 = null;
        String string = null;
        node2 = lrq.aaa("Name", node);
        if (node2 != null) {
            string = lrq.aay(node2);
            nni2.setName(string);
        }
        node2 = lrq.aaa("AnimationStateList", node);
        NodeList nodeList = node2.getChildNodes();
        nnh nnh2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("AnimationState") || (nnh2 = nmk2.equals(new nmk(0, 3)) ? this.agx(node2) : this.agy(node2)) == null) continue;
            this.aaa(nnh2, this.gpx);
            nni2.aab(nnh2);
        }
        return nni2;
    }

    private nnh agx(Node node) {
        List list;
        List list2;
        List list3;
        String string = null;
        nnh nnh2 = new nnh();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("ID");
        if (node2 != null) {
            nnh2.dyy(Integer.parseInt(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Loop")) != null) {
            nnh2.setLooping(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Partial")) != null) {
            nnh2.bps(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Duration")) != null) {
            nnh2.ayo(Float.parseFloat(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("RemovePartial")) != null) {
            nnh2.bpt(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("SetName")) != null) {
            nnh2.setSetName(node2.getNodeValue());
        }
        if ((node2 = namedNodeMap.getNamedItem("PlaybackType")) != null) {
            nnh2.dza(Integer.parseInt(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("Speed")) != null) {
            nnh2.ari(Float.parseFloat(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("StopAtPosition")) != null) {
            nnh2.bpu(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("FallbackState")) != null) {
            nnh2.bpw(Boolean.parseBoolean(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("StopPositionNormalized")) != null) {
            float f = Float.parseFloat(node2.getNodeValue());
            if (f > 0.7f && f < 0.95f) {
                f = 0.95f;
            }
            nnh2.ayp(f);
        }
        if ((node2 = lrq.aaa(string = "AlternativeSets", node)) != null && (list3 = this.ahb(node2)) != null && !list3.isEmpty()) {
            nnh2.afl(list3);
        }
        if ((node2 = lrq.aaa(string = "ChainedStates", node)) != null && (list2 = this.ahc(node2)) != null && !list2.isEmpty()) {
            int[] nArray = new int[list2.size()];
            int n = 0;
            for (String string2 : list2) {
                nArray[n] = Integer.parseInt(string2);
                ++n;
            }
            nnh2.adg(nArray);
        }
        if ((node2 = lrq.aaa(string = "EffectList", node)) != null && (list = this.aha(node2)) != null && !list.isEmpty()) {
            nnh2.afm(list);
        }
        return nnh2;
    }

    private nnh agy(Node node) {
        assert (false);
        String string = null;
        nnh nnh2 = new nnh();
        Node node2 = lrq.aaa("StateID", node);
        if (node2 != null) {
            nnh2.dyy(lrq.abd(node2));
        }
        if ((node2 = lrq.aaa("StateLoop", node)) != null) {
            nnh2.setLooping(lrq.abf(node2));
        }
        if ((node2 = lrq.aaa("StatePurePartial", node)) != null) {
            nnh2.bps(lrq.abf(node2));
        }
        if ((node2 = lrq.aaa("StateDuration", node)) != null) {
            nnh2.ayo(lrq.aba(node2));
        }
        node2 = lrq.aaa("StateInfoList", node);
        NodeList nodeList = node2.getChildNodes();
        Node node3 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            List list;
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("StateInfo")) continue;
            node3 = lrq.aaa("AnimationSetID", node2);
            if (node3 != null && !nnh2.soj()) {
                nnh2.setSetName(lrq.aay(node3));
            }
            if ((node3 = lrq.aaa("AnimationExtraSetID", node2)) != null && nnh2.soj()) {
                nnh2.setSetName(lrq.aay(node3));
            }
            if ((node3 = lrq.aaa("MainSetPlaybackType", node2)) != null && !nnh2.soj()) {
                nnh2.dza(lrq.abd(node3));
            }
            if ((node3 = lrq.aaa("ExtraSetPlaybackType", node2)) != null && nnh2.soj()) {
                nnh2.dza(lrq.abd(node3));
            }
            if ((node3 = lrq.aaa("ExtraSetPlaybackSpeed", node2)) != null && nnh2.soj()) {
                nnh2.ari(lrq.aba(node3));
            }
            if ((node3 = lrq.aaa("MainSetPlaybackSpeed", node2)) != null && !nnh2.soj()) {
                nnh2.ari(lrq.aba(node3));
            }
            if ((node3 = lrq.aaa(string = "MainSetAlternativeSets", node2)) != null && !nnh2.soj() && (list = this.agz(node3)) != null && !list.isEmpty()) {
                nnh2.afl(list);
            }
            if ((node3 = lrq.aaa(string = "ExtraSetAlternativeSets", node2)) != null && nnh2.soj() && (list = this.agz(node3)) != null && !list.isEmpty()) {
                nnh2.afl(list);
            }
            if ((node3 = lrq.aaa(string = "EffectList", node2)) == null || (list = this.aha(node3)) == null || list.isEmpty()) continue;
            nnh2.afm(list);
        }
        return nnh2;
    }

    private List agz(Node node) {
        ArrayList arrayList = null;
        List list = lrq.aac("AltSetID", node);
        if (list != null && !list.isEmpty()) {
            arrayList = ner.rzj();
            for (Node node2 : list) {
                String string = lrq.aay(node2);
                if (string != null) {
                    arrayList.add(string);
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "getAlternativeSets() : Node AltSetID, is invalid!");
                assert (false);
            }
        }
        return arrayList;
    }

    private List aha(Node node) {
        ArrayList arrayList = null;
        List list = lrq.aac("Effect", node);
        if (list != null && !list.isEmpty()) {
            arrayList = ner.rzj();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                SFVector3 sFVector3;
                nnf nnf2 = new nnf();
                Node node2 = (Node)iterator.next();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                Node node3 = namedNodeMap.getNamedItem("ID");
                if (node3 != null) {
                    nnf2.dyx(Integer.parseInt(node3.getNodeValue()));
                }
                if ((node3 = namedNodeMap.getNamedItem("StartTime")) != null) {
                    nnf2.setStartTime(Float.parseFloat(node3.getNodeValue()));
                }
                if ((node3 = namedNodeMap.getNamedItem("BoneName")) != null) {
                    nnf2.bqi(node3.getNodeValue());
                }
                if ((sFVector3 = lrq.abh(node3 = lrq.aaa("Offset", node2))) != null) {
                    nnf2.setOffset(sFVector3);
                } else {
                    nhv.aav(5, this.getClass().getName(), "getAnimationStateEffects() : Node Offset, is invalid!");
                    assert (false);
                }
                arrayList.add(nnf2);
            }
        }
        return arrayList;
    }

    private void aaa(nnh nnh2, String string) {
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "addAnimationSpecialEffects() : AnimationFIlename is null!");
            assert (false);
            return;
        }
        if (!SFDarkfallConfig.bpli) {
            String string2 = this.abf(string, nnh2.soi());
            DecimalFormat decimalFormat = new DecimalFormat("##");
            decimalFormat.setMinimumIntegerDigits(2);
            int n = 1;
            String string3 = decimalFormat.format(n);
            String string4 = string2 + string3;
            if (SFSpecialEffectConstants.arl(string4)) {
                nnf nnf2 = new nnf();
                nnf2.dyx(SFSpecialEffectConstants.ago(string4));
                List list = nnh2.sos();
                if (list == null) {
                    list = ner.dwb(2);
                    nnh2.afm(list);
                }
                list.add(nnf2);
            }
        }
    }

    public String abf(String string, int n) {
        String string2 = string.toLowerCase();
        int n2 = string2.lastIndexOf(".");
        string2 = string2.substring(0, n2);
        String string3 = nnk.dzk(n);
        String string4 = "se_animaudio:" + string2 + ":" + string3 + ":";
        return string4;
    }

    private List ahb(Node node) {
        ArrayList arrayList = null;
        List list = lrq.aac("AlternativeSet", node);
        if (list != null && !list.isEmpty()) {
            arrayList = ner.rzj();
            for (Node node2 : list) {
                String string = node2.getAttributes().getNamedItem("SetName").getNodeValue();
                if (string != null) {
                    arrayList.add(string);
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "getAlternativeSets() : Node AltSetID, is invalid!");
                assert (false);
            }
        }
        return arrayList;
    }

    private List ahc(Node node) {
        ArrayList arrayList = null;
        List list = lrq.aac("ChainedState", node);
        if (list != null && !list.isEmpty()) {
            arrayList = ner.rzj();
            for (Node node2 : list) {
                String string = node2.getAttributes().getNamedItem("StateID").getNodeValue();
                if (string != null) {
                    arrayList.add(string);
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "getChainedStates() : Node ChainedState, is invalid!");
                assert (false);
            }
        }
        return arrayList;
    }

    public void aet(String string) {
        this.gpx = string;
    }
}

