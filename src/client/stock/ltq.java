// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class ltq {
    private nmk hlo = new nmk(0, 1);
    private final String bhvf = "Could not parse Node = ";
    private List bhvg;
    private List bhvh;
    private List bhvi;
    private int bhvj;
    private int bhvk;
    private int bhvl;

    public void bgd(String string) {
        this.bhvg = ner.rzj();
        this.bhvh = ner.rzj();
        this.bhvi = ner.rzj();
        String string2 = "xml-files/client/cc_config/" + string;
        Document document = null;
        try {
            document = lrq.bfw(string2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            assert (false);
            return;
        }
        try {
            this.aaj(document, string);
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
    }

    private void aaj(Document document, String string) {
        assert (document != null);
        Node node = lrq.aaa("SFCharacterSkillSetConfig", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Vrong Version [" + String.valueOf(nmk2) + "]. Supported Version = " + String.valueOf(this.hlo));
        }
        String string2 = "SkillList";
        Node node2 = lrq.aaa(string2, node);
        if (node2 == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        Object object = node2.getAttributes();
        Iterator iterator = object.getNamedItem("AvailiblePoints");
        this.bhvj = Integer.parseInt(iterator.getNodeValue());
        string2 = "Skill";
        object = lrq.aac(string2, node2);
        if (object == null || object.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        this.aae((List)object, this.bhvg);
        string2 = "AttribList";
        node2 = lrq.aaa(string2, node);
        if (node2 == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        iterator = node2.getAttributes();
        Object object2 = iterator.getNamedItem("AvailiblePoints");
        this.bhvk = Integer.parseInt(object2.getNodeValue());
        string2 = "Skill";
        object = lrq.aac(string2, node2);
        if (object == null || object.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        this.aae((List)object, this.bhvh);
        string2 = "SpellList";
        node2 = lrq.aaa(string2, node);
        if (node2 == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        iterator = node2.getAttributes();
        object2 = iterator.getNamedItem("AvailiblePoints");
        this.bhvl = Integer.parseInt(object2.getNodeValue());
        string2 = "Spell";
        object = lrq.aac(string2, node2);
        if (object == null || object.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        iterator = object.iterator();
        while (iterator.hasNext()) {
            object2 = new ads();
            node2 = (Node)iterator.next();
            NamedNodeMap namedNodeMap = node2.getAttributes();
            node2 = namedNodeMap.getNamedItem("Name");
            assert (node2 != null);
            ((ads)object2).setName(node2.getNodeValue());
            this.bhvi.add(object2);
        }
    }

    private void aae(List list, List list2) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            adt adt2 = new adt();
            Node node = (Node)iterator.next();
            NamedNodeMap namedNodeMap = node.getAttributes();
            node = namedNodeMap.getNamedItem("Name");
            assert (node != null);
            adt2.setName(node.getNodeValue());
            node = namedNodeMap.getNamedItem("MaxValue");
            assert (node != null);
            adt2.aca(Integer.parseInt(node.getNodeValue()));
            node = namedNodeMap.getNamedItem("MinValue");
            assert (node != null);
            adt2.acb(Integer.parseInt(node.getNodeValue()));
            node = namedNodeMap.getNamedItem("StartValue");
            assert (node != null);
            adt2.acc(Integer.parseInt(node.getNodeValue()));
            list2.add(adt2);
        }
    }

    public List qof() {
        return this.bhvh;
    }

    public List qog() {
        return this.bhvg;
    }

    public List qoh() {
        return this.bhvi;
    }

    public int qoi() {
        return this.bhvk;
    }

    public int qoj() {
        return this.bhvj;
    }

    public int qok() {
        return this.bhvl;
    }
}

