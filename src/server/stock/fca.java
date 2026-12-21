// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class fca {
    public jso iL(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        Document document = jqv.pK(string);
        try {
            NodeList nodeList = document.getElementsByTagName("SFMeshKeyFrameTracks");
            if (nodeList.getLength() != 1) {
                throw new kfc("No 'SFMeshKeyFrameTracks' node found.");
            }
            jso jso2 = new jso();
            Node node = nodeList.item(0);
            nodeList = node.getChildNodes();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                Object object;
                Object object2;
                Node node2;
                NamedNodeMap namedNodeMap;
                Node node3 = nodeList.item(i2);
                if (node3.getNodeName().equals("SFString")) {
                    namedNodeMap = node3.getAttributes();
                    node2 = namedNodeMap.getNamedItem("Name");
                    if (node2 == null) {
                        throw new iyg("No 'Name' attribute found under node 'SFString'");
                    }
                    object2 = namedNodeMap.getNamedItem("Value");
                    if (object2 == null) {
                        throw new iyg("No 'Value' attribute found under node 'SFString'");
                    }
                    object = object2.getNodeValue();
                    String string2 = node2.getNodeValue();
                    if (string2.equals("Name")) {
                        jso2.setName((String)object);
                        continue;
                    }
                    if (!string2.equals("MeshName")) continue;
                    jso2.setMeshName((String)object);
                    continue;
                }
                if (node3.getNodeName().equals("SFVector3")) {
                    namedNodeMap = node3.getAttributes();
                    node2 = namedNodeMap.getNamedItem("Name");
                    if (node2 == null) {
                        throw new iyg("No 'Name' attribute found under node 'SFVector3'");
                    }
                    object2 = jqv.dS(node);
                    object = node2.getNodeValue();
                    if (!((String)object).equals("PivotPoint")) continue;
                    jso2.cF((SFVector3)object2);
                    continue;
                }
                if (!node3.getNodeName().equals("SFTCBSpline")) continue;
                namedNodeMap = node3.getAttributes();
                node2 = namedNodeMap.getNamedItem("Type");
                if (node2 == null) {
                    throw new iyg("No 'Type' attribute found under node 'SFTCBSpline'");
                }
                object2 = node2.getNodeValue();
                if (((String)object2).equals("SFQuaternion")) {
                    object = this.br(node3);
                    jso2.b((igx)object);
                    continue;
                }
                if (!((String)object2).equals("SFVector3")) continue;
                object = this.bs(node3);
                jso2.b((bly)object);
            }
            if (jso2.bUf() == null) {
                throw new kfc("No SFQuaternion spline node found.");
            }
            if (jso2.bUe() == null) {
                throw new kfc("No SFVector3 spline node found.");
            }
            return jso2;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private igx br(Node node) {
        igx igx2 = new igx();
        this.a(igx2, node);
        Node node2 = node.getAttributes().getNamedItem("NumKeys");
        if (node2 == null) {
            throw new iyg("No 'NumKeys' attribute found.");
        }
        int n2 = Integer.parseInt(node2.getNodeValue());
        if (n2 <= 0) {
            throw new fwd("Attribute 'NumKeys' has invalid value.");
        }
        NodeList nodeList = node.getChildNodes();
        Node node3 = null;
        dxp[] dxpArray = new dxp[n2];
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node3 = nodeList.item(i2);
            if (!node3.getNodeName().equals("SFTCBKey")) continue;
            node2 = node3.getAttributes().getNamedItem("KeyNumber");
            if (node2 == null) {
                throw new iyg("No 'KeyNumber' attribute found on node 'SFTCBKey'");
            }
            int n3 = Integer.parseInt(node2.getNodeValue());
            if (n3 < 0 || n3 > n2) {
                throw new fwd("Attribute 'KeyNumber' has invalid value.");
            }
            if (dxpArray[n3] != null) {
                throw new fwd("Duplicate SFTCBKeyQuaternion with KeyNumber=" + n3);
            }
            dxpArray[n3] = this.bt(node3);
        }
        igx2.a(dxpArray);
        return igx2;
    }

    private bly bs(Node node) {
        bly bly2 = new bly();
        this.a(bly2, node);
        Node node2 = node.getAttributes().getNamedItem("NumKeys");
        if (node2 == null) {
            throw new iyg("No 'NumKeys' attribute found.");
        }
        int n2 = Integer.parseInt(node2.getNodeValue());
        if (n2 <= 0) {
            throw new fwd("Attribute 'NumKeys' has invalid value.");
        }
        NodeList nodeList = node.getChildNodes();
        Node node3 = null;
        jae[] jaeArray = new jae[n2];
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node3 = nodeList.item(i2);
            if (!node3.getNodeName().equals("SFTCBKey")) continue;
            node2 = node3.getAttributes().getNamedItem("KeyNumber");
            if (node2 == null) {
                throw new iyg("No 'KeyNumber' attribute found on node 'SFTCBKey'");
            }
            int n3 = Integer.parseInt(node2.getNodeValue());
            if (n3 < 0 || n3 > n2) {
                throw new fwd("Attribute 'KeyNumber' has invalid value.");
            }
            if (jaeArray[n3] != null) {
                throw new fwd("Duplicate SFTCBKeyVector3 with KeyNumber=" + n3);
            }
            jaeArray[n3] = this.bu(node3);
        }
        bly2.a(jaeArray);
        return bly2;
    }

    private void a(lze lze2, Node node) {
        NodeList nodeList = node.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            String string;
            Node node2;
            Node node3;
            NamedNodeMap namedNodeMap;
            Node node4 = nodeList.item(i2);
            if (node4.getNodeName().equals("SFFloat")) {
                namedNodeMap = node4.getAttributes();
                node3 = namedNodeMap.getNamedItem("Name");
                if (node3 == null) {
                    throw new iyg("No 'Name' attribute found under node 'SFFloat'");
                }
                node2 = namedNodeMap.getNamedItem("Value");
                if (node2 == null) {
                    throw new iyg("No 'Value' attribute found under node 'SFFloat'");
                }
                float f2 = Float.parseFloat(node2.getNodeValue());
                string = node3.getNodeValue();
                if (string.equals("Duration")) {
                    lze2.setDuration(f2);
                    continue;
                }
                if (!string.equals("TrackLength")) continue;
                lze2.km(f2);
                continue;
            }
            if (!node4.getNodeName().equals("SFBool")) continue;
            namedNodeMap = node4.getAttributes();
            node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                throw new iyg("No 'Name' attribute found under node 'SFBool'");
            }
            node2 = namedNodeMap.getNamedItem("Value");
            if (node2 == null) {
                throw new iyg("No 'Value' attribute found under node 'SFBool'");
            }
            boolean bl2 = Boolean.parseBoolean(node2.getNodeValue());
            string = node3.getNodeValue();
            if (string.equals("TrackSmoothLoops")) {
                lze2.pz(bl2);
                continue;
            }
            if (string.equals("TrackRepeats")) {
                lze2.pA(bl2);
                continue;
            }
            if (string.equals("TrackLockX")) {
                lze2.pB(bl2);
                continue;
            }
            if (string.equals("TrackLockY")) {
                lze2.pC(bl2);
                continue;
            }
            if (string.equals("TrackLockZ")) {
                lze2.pD(bl2);
                continue;
            }
            if (string.equals("TrackNoLinkX")) {
                lze2.pE(bl2);
                continue;
            }
            if (string.equals("TrackNoLinkY")) {
                lze2.pF(bl2);
                continue;
            }
            if (!string.equals("TrackNoLinkZ")) continue;
            lze2.pG(bl2);
        }
    }

    private dxp bt(Node node) {
        dxp dxp2 = new dxp();
        this.a(dxp2, node);
        jei jei2 = jqv.ea(node);
        if (jei2 == null) {
            throw new iyg("Failed to get SFQuaternion value from node.");
        }
        dxp2.u(jei2);
        return dxp2;
    }

    private jae bu(Node node) {
        jae jae2 = new jae();
        this.a(jae2, node);
        SFVector3 sFVector3 = jqv.dS(node);
        if (sFVector3 == null) {
            throw new iyg("Failed to get SFVector3 value from node.");
        }
        jae2.ap(sFVector3);
        return jae2;
    }

    private void a(haa haa2, Node node) {
        NodeList nodeList = node.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("SFFloat")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                throw new iyg("No 'SFName' attribute found under node 'SFFloat'");
            }
            Node node4 = namedNodeMap.getNamedItem("Value");
            if (node4 == null) {
                throw new iyg("No 'Value' attribute found under node 'SFFloat'");
            }
            float f2 = Float.parseFloat(node4.getNodeValue());
            String string = node3.getNodeValue();
            if (string.equals("Tension")) {
                haa2.gS(f2);
                continue;
            }
            if (string.equals("Continuity")) {
                haa2.gS(f2);
                continue;
            }
            if (string.equals("Bias")) {
                haa2.gS(f2);
                continue;
            }
            if (string.equals("EaseFrom")) {
                haa2.gS(f2);
                continue;
            }
            if (!string.equals("EaseTo")) continue;
            haa2.gS(f2);
        }
    }
}

