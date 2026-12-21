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
import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;

public class crp {
    private boolean dXK = false;
    private Map dXL = kvs.cgz();

    public void eM(boolean bl2) {
        this.dXK = bl2;
    }

    public void D(jtz jtz2) {
        rq rq2 = new rq();
        this.dXL.clear();
        ArrayList arrayList = kvs.cgy();
        ug ug2 = new ug(this);
        kqo.a(jtz2, (FileFilter)ug2, arrayList, true);
        for (jtz jtz3 : arrayList) {
            if (!jtz3.isFile()) continue;
            String string = jtz3.getName().toLowerCase();
            List<jtz> list = null;
            String string2 = rq2.m(jtz3);
            if (string2 != null) {
                list = (List)this.dXL.get(string2);
                if (list == null) {
                    list = kvs.cgy();
                    this.dXL.put(string2, list);
                }
                list.add(jtz3);
                if (string2.endsWith(".sfm")) {
                    list = (List)this.dXL.get(string2 = string2.substring(0, string2.lastIndexOf(".")) + ".x");
                    if (list == null) {
                        list = kvs.cgy();
                        this.dXL.put(string2, list);
                    }
                    list.add(jtz3);
                }
            }
            if (list != null) continue;
            list = kvs.cgy();
            this.dXL.put(string, list);
            list.add(jtz3);
        }
        dkh.c(0, this.getClass().getSimpleName(), "populateCache() : done");
    }

    public void clearCache() {
        assert (this.dXL != null);
        this.dXL.clear();
    }

    public List a(jtz jtz2, jtz jtz3, boa boa2, boolean bl2) {
        if (jtz2 == null || jtz3 == null || !jtz3.isDirectory()) {
            if (jtz2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "createNewMeshXML() : MeshFile is null!");
            }
            if (jtz3 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "createNewMeshXML() : SaveDir is null.");
            }
            if (jtz3 != null && !jtz3.isDirectory()) {
                dkh.c(5, this.getClass().getSimpleName(), "createNewMeshXML() : SaveDir does not exist: " + jtz3);
            }
            return null;
        }
        String string = jtz2.getName();
        String string2 = jtz2.getName();
        int n2 = string2.lastIndexOf(".");
        if (n2 > 0) {
            string2 = string2.substring(0, n2);
        }
        string2 = string2 + ".xml";
        jtz jtz4 = new jtz(jtz3 + "/" + string2);
        jtz jtz5 = new jtz(hip.igT + "worldbuilder/templates/" + "mesh_template.xml");
        List list = null;
        if (bl2 && ((list = this.a(new jtz(hip.igT + File.separator + "xml/"), jtz2.getName(), true)) == null || list.isEmpty())) {
            dkh.c(0, this.getClass().getSimpleName(), "createNewMeshXML() : SFFile not found. Creating new from Template");
        }
        if (list == null || list.isEmpty()) {
            list = kvs.cgy();
            list.add(jtz4);
            Document document = this.E(jtz5);
            assert (document != null);
            this.f(document, boa2.TW());
            this.h(document, boa2.TU().getXMLType());
            if (boa2.TV() == SFObjectConvertType$ConvertTypes.TERRAIN) {
                this.l(document);
            }
            this.g(document, string);
            this.a(document, jtz4);
        }
        return list;
    }

    private List a(jtz jtz2, String string, boolean bl2) {
        List<jtz> list = null;
        string = string.toLowerCase();
        if (!jtz2.isDirectory()) {
            dkh.c(5, this.getClass().getSimpleName(), "findFile() : [" + jtz2 + "] is not directory!");
            return null;
        }
        if (this.dXK && !this.dXL.isEmpty() && (list = (List)this.dXL.get(string)) != null && !list.isEmpty()) {
            dkh.c(0, this.getClass().getSimpleName(), "findFile() : Using Cache. Found [" + list.size() + "] files matching in cache");
            return list;
        }
        list = kvs.cgy();
        ArrayList arrayList = kvs.cgy();
        kqo.a(jtz2, null, arrayList, bl2);
        String string2 = string;
        int n2 = string2.lastIndexOf(".");
        string2 = string2.substring(0, n2);
        string2 = string2 + ".xml";
        for (jtz jtz3 : arrayList) {
            if (!jtz3.getName().equalsIgnoreCase(string2)) continue;
            list.add(jtz3);
        }
        return list;
    }

    public jtz a(jtz jtz2, jtz jtz3, String[] stringArray, String[] stringArray2) {
        if (jtz2 == null || jtz3 == null || !jtz3.isDirectory()) {
            dkh.c(5, this.getClass().getSimpleName(), "createMeshXMLFile() : MeshFile = " + jtz2 + ", SaveDir = " + jtz3);
            if (jtz2 != null && jtz3 != null) {
                dkh.c(5, this.getClass().getSimpleName(), "createMeshXMLFile() : MeshFile.isFile = " + jtz2.isFile() + ", SaveDir.isDirectory = " + jtz3.isDirectory());
            }
            return null;
        }
        String string = jtz2.getName();
        int n2 = string.lastIndexOf(".");
        if (n2 > 0) {
            string = string.substring(0, n2);
        }
        string = string + ".xml";
        jtz jtz4 = new jtz(jtz3 + "/" + string);
        Document document = null;
        if (jtz4.exists()) {
            document = this.E(jtz4);
        } else {
            jtz jtz5 = new jtz(hip.igT + "worldbuilder/templates/" + "animation_template.xml");
            document = this.E(jtz5);
        }
        this.a(document, stringArray, stringArray2);
        this.a(document, jtz4);
        return jtz4;
    }

    private void a(Document document, jtz jtz2) {
        if (document == null || jtz2 == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        gbw.b(document, jtz2);
    }

    private Document E(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (document == null) {
            dkh.c(5, this.getClass().getSimpleName(), "parseConfigurationFile() Invalid Document: [" + jtz2 + "]");
        }
        return document;
    }

    private void f(Document document, String string) {
        String string2 = "ShaderDefault.xml";
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "getActiveGlobalShader() : XML SFFile is not SFObject file! -> " + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = jqv.f("RenderInformation", node);
        node = jqv.f("Shaders", node);
        Node node2 = jqv.f("ActiveVersion", node);
        String string3 = jqv.dJ(node2);
        node = jqv.f(string3, node);
        if (!jqv.dQ(node = jqv.f("GlobalShader", node))) {
            dkh.c(4, "spenefett.io.xml.objectdescparser.SFMeshFileparser", "getActiveGlobalShader() : MeshFile not using GlobalShader. Returning DefaultShader [" + string2 + "]");
            return;
        }
        Node node3 = kqo.m(node);
        node3.setNodeValue(string);
    }

    private void g(Document document, String string) {
        Object var3_3 = null;
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "getActiveMeshFilename() : XML FILE is not a SFObject file! ->" + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = jqv.f("RenderInformation", node);
        node = jqv.f("FileName", node);
        Node node2 = jqv.f("ActiveVersion", node);
        String string2 = jqv.dJ(node2);
        node = jqv.f(string2, node);
        Node node3 = kqo.m(node);
        node3.setNodeValue(string);
    }

    private void a(Document document, String[] stringArray, String[] stringArray2) {
        Element element;
        int n2;
        cuj cuj2 = new cuj();
        Object var5_5 = null;
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "getActiveMeshFilename() : XML FILE is not a SFObject file! ->" + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = jqv.f("RenderInformation", node);
        node = jqv.f("FileName", node);
        Node node2 = jqv.f("ActiveVersion", node);
        String string = jqv.dJ(node2);
        Node node3 = jqv.f(string, node);
        node3.appendChild(cuj2.a(document, false));
        Node node4 = jqv.f("Meshes", node3);
        assert (node4 != null);
        Element element2 = document.createElement("Meshes");
        element2.appendChild(cuj2.c(document, stringArray.length, "NumberOfSets"));
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            element = document.createElement("Set" + n2);
            element.appendChild(cuj2.j(document, stringArray[n2] + ".sfam"));
            element2.appendChild(element);
        }
        node3.replaceChild(element2, node4);
        node4 = jqv.f("Animations", node3);
        assert (node4 != null);
        element2 = document.createElement("Animations");
        element2.appendChild(cuj2.c(document, stringArray2.length, "NumberOfSets"));
        for (n2 = 0; n2 < stringArray2.length; ++n2) {
            element = document.createElement("Set" + n2);
            element.appendChild(cuj2.j(document, stringArray2[n2]));
            element2.appendChild(element);
        }
        node3.replaceChild(element2, node4);
    }

    private void h(Document document, String string) {
        Object var3_3 = null;
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "getActiveMeshFilename() : XML FILE is not a SFObject file! ->" + document.getNamespaceURI());
            assert (false);
            return;
        }
        node = jqv.f("PhysicsInformation", node);
        node = jqv.f("PhysicsObjectType", node);
        assert (node instanceof Element);
        assert (string != null);
        ((Element)node).setAttribute("Value", string);
    }

    public void l(Document document) {
        Node node = jqv.f("SFObject", document);
        if (node != null) {
            cuj cuj2 = new cuj();
            Node node2 = jqv.f("Extras", node = jqv.f("RenderInformation", node));
            if (node2 != null) {
                dkh.c(5, this.getClass().getSimpleName(), "addTileExtrasNode() : ExtrasNode already exists for SFFile [" + document.getNamespaceURI() + "]. Not adding.");
                return;
            }
            node2 = document.createElement("Extras");
            node2.appendChild(cuj2.a(document, true, "Veg"));
            node2.appendChild(cuj2.a(document, true, "DetailTextures"));
            node.appendChild(node2);
        }
    }
}

