// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class kis {
    private hhc bi = new hhc(0, 1);
    private final String bj = "Could not parse Node = ";
    private List ktb;
    private List ktc;
    private List ktd;
    private int kte;
    private int ktf;
    private int ktg;

    public void do(String string) {
        this.ktb = kvs.cgy();
        this.ktc = kvs.cgy();
        this.ktd = kvs.cgy();
        String string2 = "xml-files/client/cc_config/" + string;
        Document document = null;
        try {
            document = jqv.pK(string2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            assert (false);
            return;
        }
        try {
            this.q(document, string);
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
    }

    private void q(Document document, String string) {
        assert (document != null);
        Node node = jqv.f("SFCharacterSkillSetConfig", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Vrong Version [" + hhc2 + "]. Supported Version = " + this.bi);
        }
        String string2 = "SkillList";
        Node node2 = jqv.f(string2, node);
        if (node2 == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        Object object = node2.getAttributes();
        Iterator iterator = object.getNamedItem("AvailiblePoints");
        this.kte = Integer.parseInt(iterator.getNodeValue());
        string2 = "Skill";
        object = jqv.h(string2, node2);
        if (object == null || object.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        this.b((List)object, this.ktb);
        string2 = "AttribList";
        node2 = jqv.f(string2, node);
        if (node2 == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        iterator = node2.getAttributes();
        Object object2 = iterator.getNamedItem("AvailiblePoints");
        this.ktf = Integer.parseInt(object2.getNodeValue());
        string2 = "Skill";
        object = jqv.h(string2, node2);
        if (object == null || object.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        this.b((List)object, this.ktc);
        string2 = "SpellList";
        node2 = jqv.f(string2, node);
        if (node2 == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        iterator = node2.getAttributes();
        object2 = iterator.getNamedItem("AvailiblePoints");
        this.ktg = Integer.parseInt(object2.getNodeValue());
        string2 = "Spell";
        object = jqv.h(string2, node2);
        if (object == null || object.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        iterator = object.iterator();
        while (iterator.hasNext()) {
            object2 = new jpu();
            node2 = (Node)iterator.next();
            NamedNodeMap namedNodeMap = node2.getAttributes();
            node2 = namedNodeMap.getNamedItem("Name");
            assert (node2 != null);
            ((jpu)object2).setName(node2.getNodeValue());
            this.ktd.add(object2);
        }
    }

    private void b(List list, List list2) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ktt ktt2 = new ktt();
            Node node = (Node)iterator.next();
            NamedNodeMap namedNodeMap = node.getAttributes();
            node = namedNodeMap.getNamedItem("Name");
            assert (node != null);
            ktt2.setName(node.getNodeValue());
            node = namedNodeMap.getNamedItem("MaxValue");
            assert (node != null);
            ktt2.If(Integer.parseInt(node.getNodeValue()));
            node = namedNodeMap.getNamedItem("MinValue");
            assert (node != null);
            ktt2.Ig(Integer.parseInt(node.getNodeValue()));
            node = namedNodeMap.getNamedItem("StartValue");
            assert (node != null);
            ktt2.Ih(Integer.parseInt(node.getNodeValue()));
            list2.add(ktt2);
        }
    }

    public List cbL() {
        return this.ktc;
    }

    public List cbM() {
        return this.ktb;
    }

    public List cbN() {
        return this.ktd;
    }

    public int cbO() {
        return this.ktf;
    }

    public int cbP() {
        return this.kte;
    }

    public int cbQ() {
        return this.ktg;
    }
}

