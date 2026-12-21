// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFObjectConvertType;
import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;

public class pyb {
    private boolean cbuk = false;
    private Map benh = ner.rzk();

    public void bsn(boolean bl) {
        this.cbuk = bl;
    }

    public void acv(lqo lqo2) {
        lul lul2 = new lul();
        this.benh.clear();
        ArrayList arrayList = ner.rzj();
        pyc pyc2 = new pyc(this);
        lqq.aaa(lqo2, (FileFilter)pyc2, arrayList, true);
        for (lqo lqo3 : arrayList) {
            if (!lqo3.isFile()) continue;
            String string = lqo3.getName().toLowerCase();
            List<lqo> list = null;
            Object object = lul2.aas(lqo3);
            if (object != null) {
                list = (List)this.benh.get(object);
                if (list == null) {
                    list = ner.rzj();
                    this.benh.put(object, list);
                }
                list.add(lqo3);
                if (((String)object).endsWith(".sfm")) {
                    list = (List)this.benh.get(object = ((String)object).substring(0, ((String)object).lastIndexOf(".")) + ".x");
                    if (list == null) {
                        list = ner.rzj();
                        this.benh.put(object, list);
                    }
                    list.add(lqo3);
                }
            }
            if (list != null) continue;
            list = ner.rzj();
            this.benh.put(string, list);
            list.add(lqo3);
        }
        nhv.aav(0, this.getClass().getSimpleName(), "populateCache() : done");
    }

    public void ugy() {
        assert (this.benh != null);
        this.benh.clear();
    }

    public List aaa(lqo lqo2, lqo lqo3, SFObjectConvertType sFObjectConvertType, boolean bl) {
        if (lqo2 == null || lqo3 == null || !lqo3.isDirectory()) {
            if (lqo2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "createNewMeshXML() : MeshFile is null!");
            }
            if (lqo3 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "createNewMeshXML() : SaveDir is null.");
            }
            if (lqo3 != null && !lqo3.isDirectory()) {
                nhv.aav(5, this.getClass().getSimpleName(), "createNewMeshXML() : SaveDir does not exist: " + String.valueOf(lqo3));
            }
            return null;
        }
        String string = lqo2.getName();
        Object object = lqo2.getName();
        int n = ((String)object).lastIndexOf(".");
        if (n > 0) {
            object = ((String)object).substring(0, n);
        }
        object = (String)object + ".xml";
        lqo lqo4 = new lqo(String.valueOf(lqo3) + "/" + (String)object);
        lqo lqo5 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/templates/mesh_template.xml");
        List list = null;
        if (bl && ((list = this.aad(new lqo(SFDarkfallConfig.bprh + File.separator + "xml/"), lqo2.getName(), true)) == null || list.isEmpty())) {
            nhv.aav(0, this.getClass().getSimpleName(), "createNewMeshXML() : SFFile not found. Creating new from Template");
        }
        if (list == null || list.isEmpty()) {
            list = ner.rzj();
            list.add(lqo4);
            Document document = this.acw(lqo5);
            assert (document != null);
            this.aaw(document, sFObjectConvertType.syc());
            this.aay(document, sFObjectConvertType.sya().getXMLType());
            if (sFObjectConvertType.syb() == SFObjectConvertType$ConvertTypes.TERRAIN) {
                this.aaw(document);
            }
            this.aax(document, string);
            this.aac(document, lqo4);
        }
        return list;
    }

    private List aad(lqo lqo2, String string, boolean bl) {
        List<lqo> list = null;
        string = string.toLowerCase();
        if (!lqo2.isDirectory()) {
            nhv.aav(5, this.getClass().getSimpleName(), "findFile() : [" + String.valueOf(lqo2) + "] is not directory!");
            return null;
        }
        if (this.cbuk && !this.benh.isEmpty() && (list = (List)this.benh.get(string)) != null && !list.isEmpty()) {
            nhv.aav(0, this.getClass().getSimpleName(), "findFile() : Using Cache. Found [" + list.size() + "] files matching in cache");
            return list;
        }
        list = ner.rzj();
        ArrayList arrayList = ner.rzj();
        lqq.aaa(lqo2, null, arrayList, bl);
        Object object = string;
        int n = ((String)object).lastIndexOf(".");
        object = ((String)object).substring(0, n);
        object = (String)object + ".xml";
        for (lqo lqo3 : arrayList) {
            if (!lqo3.getName().equalsIgnoreCase((String)object)) continue;
            list.add(lqo3);
        }
        return list;
    }

    public lqo aaa(lqo lqo2, lqo lqo3, String[] stringArray, String[] stringArray2) {
        if (lqo2 == null || lqo3 == null || !lqo3.isDirectory()) {
            nhv.aav(5, this.getClass().getSimpleName(), "createMeshXMLFile() : MeshFile = " + String.valueOf(lqo2) + ", SaveDir = " + String.valueOf(lqo3));
            if (lqo2 != null && lqo3 != null) {
                nhv.aav(5, this.getClass().getSimpleName(), "createMeshXMLFile() : MeshFile.isFile = " + lqo2.isFile() + ", SaveDir.isDirectory = " + lqo3.isDirectory());
            }
            return null;
        }
        Object object = lqo2.getName();
        int n = ((String)object).lastIndexOf(".");
        if (n > 0) {
            object = ((String)object).substring(0, n);
        }
        object = (String)object + ".xml";
        lqo lqo4 = new lqo(String.valueOf(lqo3) + "/" + (String)object);
        Document document = null;
        if (lqo4.exists()) {
            document = this.acw(lqo4);
        } else {
            lqo lqo5 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/templates/animation_template.xml");
            document = this.acw(lqo5);
        }
        this.aaa(document, stringArray, stringArray2);
        this.aac(document, lqo4);
        return lqo4;
    }

    private void aac(Document document, lqo lqo2) {
        if (document == null || lqo2 == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        lrr.aaa(document, lqo2);
    }

    private Document acw(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        if (document == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseConfigurationFile() Invalid Document: [" + String.valueOf(lqo2) + "]");
        }
        return document;
    }

    private void aaw(Document document, String string) {
        String string2 = "ShaderDefault.xml";
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "getActiveGlobalShader() : XML SFFile is not SFObject file! -> " + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = lrq.aaa("RenderInformation", node);
        node = lrq.aaa("Shaders", node);
        Node node2 = lrq.aaa("ActiveVersion", node);
        String string3 = lrq.aay(node2);
        node = lrq.aaa(string3, node);
        if (!lrq.abf(node = lrq.aaa("GlobalShader", node))) {
            nhv.aav(4, "spenefett.io.xml.objectdescparser.SFMeshFileparser", "getActiveGlobalShader() : MeshFile not using GlobalShader. Returning DefaultShader [" + string2 + "]");
            return;
        }
        Node node3 = lqq.aas(node);
        node3.setNodeValue(string);
    }

    private void aax(Document document, String string) {
        Object var3_3 = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "getActiveMeshFilename() : XML FILE is not a SFObject file! ->" + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = lrq.aaa("RenderInformation", node);
        node = lrq.aaa("FileName", node);
        Node node2 = lrq.aaa("ActiveVersion", node);
        String string2 = lrq.aay(node2);
        node = lrq.aaa(string2, node);
        Node node3 = lqq.aas(node);
        node3.setNodeValue(string);
    }

    private void aaa(Document document, String[] stringArray, String[] stringArray2) {
        Element element;
        int n;
        lrs lrs2 = new lrs();
        Object var5_5 = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "getActiveMeshFilename() : XML FILE is not a SFObject file! ->" + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = lrq.aaa("RenderInformation", node);
        node = lrq.aaa("FileName", node);
        Node node2 = lrq.aaa("ActiveVersion", node);
        String string = lrq.aay(node2);
        Node node3 = lrq.aaa(string, node);
        node3.appendChild(lrs2.aaa(document, false));
        Node node4 = lrq.aaa("Meshes", node3);
        assert (node4 != null);
        Element element2 = document.createElement("Meshes");
        element2.appendChild(lrs2.aaa(document, stringArray.length, "NumberOfSets"));
        for (n = 0; n < stringArray.length; ++n) {
            element = document.createElement("Set" + n);
            element.appendChild(lrs2.aab(document, stringArray[n] + ".sfam"));
            element2.appendChild(element);
        }
        node3.replaceChild(element2, node4);
        node4 = lrq.aaa("Animations", node3);
        assert (node4 != null);
        element2 = document.createElement("Animations");
        element2.appendChild(lrs2.aaa(document, stringArray2.length, "NumberOfSets"));
        for (n = 0; n < stringArray2.length; ++n) {
            element = document.createElement("Set" + n);
            element.appendChild(lrs2.aab(document, stringArray2[n]));
            element2.appendChild(element);
        }
        node3.replaceChild(element2, node4);
    }

    private void aay(Document document, String string) {
        Object var3_3 = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "getActiveMeshFilename() : XML FILE is not a SFObject file! ->" + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = lrq.aaa("PhysicsInformation", node);
        node = lrq.aaa("PhysicsObjectType", node);
        assert (node instanceof Element);
        assert (string != null);
        ((Element)node).setAttribute("Value", string);
    }

    public void aaw(Document document) {
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node != null) {
            lrs lrs2 = new lrs();
            Node node2 = lrq.aaa("Extras", node = lrq.aaa("RenderInformation", node));
            if (node2 != null) {
                nhv.aav(5, this.getClass().getSimpleName(), "addTileExtrasNode() : ExtrasNode already exists for SFFile [" + document.getNamespaceURI() + "]. Not adding.");
                return;
            }
            node2 = document.createElement("Extras");
            node2.appendChild(lrs2.aaa(document, true, "Veg"));
            node2.appendChild(lrs2.aaa(document, true, "DetailTextures"));
            node.appendChild(node2);
        }
    }
}

