// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class lzm {
    public dpe bld(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        Document document = lrq.bfw(string);
        try {
            NodeList nodeList = document.getElementsByTagName("SFMeshKeyFrameTracks");
            if (nodeList.getLength() != 1) {
                throw new acn("No 'SFMeshKeyFrameTracks' node found.");
            }
            dpe dpe2 = new dpe();
            Node node = nodeList.item(0);
            nodeList = node.getChildNodes();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                Object object;
                Object object2;
                Node node2;
                NamedNodeMap namedNodeMap;
                Node node3 = nodeList.item(i);
                if (node3.getNodeName().equals("SFString")) {
                    namedNodeMap = node3.getAttributes();
                    node2 = namedNodeMap.getNamedItem("Name");
                    if (node2 == null) {
                        throw new acf("No 'Name' attribute found under node 'SFString'");
                    }
                    object2 = namedNodeMap.getNamedItem("Value");
                    if (object2 == null) {
                        throw new acf("No 'Value' attribute found under node 'SFString'");
                    }
                    object = object2.getNodeValue();
                    String string2 = node2.getNodeValue();
                    if (string2.equals("Name")) {
                        dpe2.setName((String)object);
                        continue;
                    }
                    if (!string2.equals("MeshName")) continue;
                    dpe2.setMeshName((String)object);
                    continue;
                }
                if (node3.getNodeName().equals("SFVector3")) {
                    namedNodeMap = node3.getAttributes();
                    node2 = namedNodeMap.getNamedItem("Name");
                    if (node2 == null) {
                        throw new acf("No 'Name' attribute found under node 'SFVector3'");
                    }
                    object2 = lrq.abh(node);
                    object = node2.getNodeValue();
                    if (!((String)object).equals("PivotPoint")) continue;
                    dpe2.afl((SFVector3)object2);
                    continue;
                }
                if (!node3.getNodeName().equals("SFTCBSpline")) continue;
                namedNodeMap = node3.getAttributes();
                node2 = namedNodeMap.getNamedItem("Type");
                if (node2 == null) {
                    throw new acf("No 'Type' attribute found under node 'SFTCBSpline'");
                }
                object2 = node2.getNodeValue();
                if (((String)object2).equals("SFQuaternion")) {
                    object = this.amf(node3);
                    dpe2.aaa((dpj)object);
                    continue;
                }
                if (!((String)object2).equals("SFVector3")) continue;
                object = this.amg(node3);
                dpe2.aaa((dpk)object);
            }
            if (dpe2.jeb() == null) {
                throw new acn("No SFQuaternion spline node found.");
            }
            if (dpe2.jea() == null) {
                throw new acn("No SFVector3 spline node found.");
            }
            return dpe2;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private dpj amf(Node node) {
        dpj dpj2 = new dpj();
        this.aaa(dpj2, node);
        Node node2 = node.getAttributes().getNamedItem("NumKeys");
        if (node2 == null) {
            throw new acf("No 'NumKeys' attribute found.");
        }
        int n = Integer.parseInt(node2.getNodeValue());
        if (n <= 0) {
            throw new aci("Attribute 'NumKeys' has invalid value.");
        }
        NodeList nodeList = node.getChildNodes();
        Node node3 = null;
        dpg[] dpgArray = new dpg[n];
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node3 = nodeList.item(i);
            if (!node3.getNodeName().equals("SFTCBKey")) continue;
            node2 = node3.getAttributes().getNamedItem("KeyNumber");
            if (node2 == null) {
                throw new acf("No 'KeyNumber' attribute found on node 'SFTCBKey'");
            }
            int n2 = Integer.parseInt(node2.getNodeValue());
            if (n2 < 0 || n2 > n) {
                throw new aci("Attribute 'KeyNumber' has invalid value.");
            }
            if (dpgArray[n2] != null) {
                throw new aci("Duplicate SFTCBKeyQuaternion with KeyNumber=" + n2);
            }
            dpgArray[n2] = this.amh(node3);
        }
        dpj2.aaa(dpgArray);
        return dpj2;
    }

    private dpk amg(Node node) {
        dpk dpk2 = new dpk();
        this.aaa(dpk2, node);
        Node node2 = node.getAttributes().getNamedItem("NumKeys");
        if (node2 == null) {
            throw new acf("No 'NumKeys' attribute found.");
        }
        int n = Integer.parseInt(node2.getNodeValue());
        if (n <= 0) {
            throw new aci("Attribute 'NumKeys' has invalid value.");
        }
        NodeList nodeList = node.getChildNodes();
        Node node3 = null;
        dph[] dphArray = new dph[n];
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node3 = nodeList.item(i);
            if (!node3.getNodeName().equals("SFTCBKey")) continue;
            node2 = node3.getAttributes().getNamedItem("KeyNumber");
            if (node2 == null) {
                throw new acf("No 'KeyNumber' attribute found on node 'SFTCBKey'");
            }
            int n2 = Integer.parseInt(node2.getNodeValue());
            if (n2 < 0 || n2 > n) {
                throw new aci("Attribute 'KeyNumber' has invalid value.");
            }
            if (dphArray[n2] != null) {
                throw new aci("Duplicate SFTCBKeyVector3 with KeyNumber=" + n2);
            }
            dphArray[n2] = this.ami(node3);
        }
        dpk2.aaa(dphArray);
        return dpk2;
    }

    private void aaa(dpi dpi2, Node node) {
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            String string;
            Node node2;
            Node node3;
            NamedNodeMap namedNodeMap;
            Node node4 = nodeList.item(i);
            if (node4.getNodeName().equals("SFFloat")) {
                namedNodeMap = node4.getAttributes();
                node3 = namedNodeMap.getNamedItem("Name");
                if (node3 == null) {
                    throw new acf("No 'Name' attribute found under node 'SFFloat'");
                }
                node2 = namedNodeMap.getNamedItem("Value");
                if (node2 == null) {
                    throw new acf("No 'Value' attribute found under node 'SFFloat'");
                }
                float f = Float.parseFloat(node2.getNodeValue());
                string = node3.getNodeValue();
                if (string.equals("Duration")) {
                    dpi2.setDuration(f);
                    continue;
                }
                if (!string.equals("TrackLength")) continue;
                dpi2.ank(f);
                continue;
            }
            if (!node4.getNodeName().equals("SFBool")) continue;
            namedNodeMap = node4.getAttributes();
            node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                throw new acf("No 'Name' attribute found under node 'SFBool'");
            }
            node2 = namedNodeMap.getNamedItem("Value");
            if (node2 == null) {
                throw new acf("No 'Value' attribute found under node 'SFBool'");
            }
            boolean bl = Boolean.parseBoolean(node2.getNodeValue());
            string = node3.getNodeValue();
            if (string.equals("TrackSmoothLoops")) {
                dpi2.ary(bl);
                continue;
            }
            if (string.equals("TrackRepeats")) {
                dpi2.arz(bl);
                continue;
            }
            if (string.equals("TrackLockX")) {
                dpi2.asa(bl);
                continue;
            }
            if (string.equals("TrackLockY")) {
                dpi2.asb(bl);
                continue;
            }
            if (string.equals("TrackLockZ")) {
                dpi2.asc(bl);
                continue;
            }
            if (string.equals("TrackNoLinkX")) {
                dpi2.asd(bl);
                continue;
            }
            if (string.equals("TrackNoLinkY")) {
                dpi2.ase(bl);
                continue;
            }
            if (!string.equals("TrackNoLinkZ")) continue;
            dpi2.asf(bl);
        }
    }

    private dpg amh(Node node) {
        dpg dpg2 = new dpg();
        this.aaa(dpg2, node);
        nir nir2 = lrq.abp(node);
        if (nir2 == null) {
            throw new acf("Failed to get SFQuaternion value from node.");
        }
        dpg2.abh(nir2);
        return dpg2;
    }

    private dph ami(Node node) {
        dph dph2 = new dph();
        this.aaa(dph2, node);
        SFVector3 sFVector3 = lrq.abh(node);
        if (sFVector3 == null) {
            throw new acf("Failed to get SFVector3 value from node.");
        }
        dph2.acz(sFVector3);
        return dph2;
    }

    private void aaa(dpf dpf2, Node node) {
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("SFFloat")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                throw new acf("No 'SFName' attribute found under node 'SFFloat'");
            }
            Node node4 = namedNodeMap.getNamedItem("Value");
            if (node4 == null) {
                throw new acf("No 'Value' attribute found under node 'SFFloat'");
            }
            float f = Float.parseFloat(node4.getNodeValue());
            String string = node3.getNodeValue();
            if (string.equals("Tension")) {
                dpf2.anf(f);
                continue;
            }
            if (string.equals("Continuity")) {
                dpf2.anf(f);
                continue;
            }
            if (string.equals("Bias")) {
                dpf2.anf(f);
                continue;
            }
            if (string.equals("EaseFrom")) {
                dpf2.anf(f);
                continue;
            }
            if (!string.equals("EaseTo")) continue;
            dpf2.anf(f);
        }
    }
}

