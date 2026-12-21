// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class ltr {
    private nmk hlo = new nmk(0, 1);
    public static List bhvn = ner.rzj();
    public static List bhvo = ner.rzj();

    public void qoa() {
        String string = "xml-files/client/cc_config/equipment.xml";
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            assert (false);
            return;
        }
        try {
            this.aaj(document, lqq.bfc(string));
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
    }

    private void aaj(Document document, String string) {
        assert (document != null);
        Node node = lrq.aaa("SFCharacterFeatureSetConfig", (Node)document);
        if (node == null) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Vrong Version [" + String.valueOf(nmk2) + "]. Supported Version = " + String.valueOf(this.hlo));
        }
        this.adt(node);
        this.adu(node);
    }

    private void adt(Node node) {
        String string = "DressList";
        List list = lrq.aac(string, node);
        if (list == null || list.isEmpty()) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ArrayList arrayList = ner.rzj();
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = lrq.aac(string, node2);
            if (list2 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            for (Node node3 : list2) {
                if (node3 == null) continue;
                arrayList.add(lrq.aay(node3));
            }
            bhvo.add(arrayList);
        }
    }

    private void adu(Node node) {
        String string = "DressFeatureList";
        List list = lrq.aac(string, node);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ArrayList arrayList = ner.rzj();
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = lrq.aac(string, node2);
            if (list2 == null) {
                // empty if block
            }
            if (list2 != null) {
                for (Node node3 : list2) {
                    if (node3 == null) continue;
                    arrayList.add(lrq.aay(node3));
                }
            }
            bhvn.add(arrayList);
        }
    }

    public List qol() {
        return bhvo;
    }

    public List qom() {
        return bhvn;
    }

    public static List qon() {
        return (List)bhvo.get(new Random().nextInt(bhvo.size()));
    }

    public static List qoo() {
        return (List)bhvn.get(new Random().nextInt(bhvn.size()));
    }
}

