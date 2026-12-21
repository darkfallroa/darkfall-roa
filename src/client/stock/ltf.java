// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.task.SFTaskDefinition;
import spenefett.util.SFGamelogicInfo;

public class ltf {
    private final nmk bhty = new nmk(0, 1);

    public List qnu() {
        Object object;
        Object object2;
        Node node;
        Object object3;
        Object object42;
        Document document;
        ArrayList arrayList = ner.rzj();
        lte lte2 = new lte();
        String string = "xml-files/server/tasks/taskindex.xml";
        try {
            document = lrq.bfw("xml-files/server/tasks/taskindex.xml");
        }
        catch (acn acn2) {
            return arrayList;
        }
        if (document == null) {
            return arrayList;
        }
        Node node2 = lrq.aaa("TaskIndex", (Node)document);
        if (node2 == null) {
            assert (false);
            return arrayList;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.bhty)) {
            assert (false);
            return arrayList;
        }
        Node node3 = lrq.aaa("SimpleTasks", node2);
        List list = lrq.aac("SimpleTask", node3);
        for (Object object42 : list) {
            object3 = object42.getAttributes();
            node = object3.getNamedItem("Filename");
            if (node != null) {
                object2 = node.getNodeValue();
                try {
                    object = lte2.bhf((String)object2);
                    arrayList.add(object);
                    continue;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    assert (false);
                    continue;
                }
            }
            assert (false);
        }
        Node node4 = lrq.aaa("ComplexTasks", node2);
        object42 = lrq.aac("ComplexTask", node4);
        object3 = object42.iterator();
        while (object3.hasNext()) {
            node = (Node)object3.next();
            object2 = node.getAttributes();
            object = object2.getNamedItem("Filename");
            if (object != null) {
                String string2 = object.getNodeValue();
                try {
                    SFTaskDefinition sFTaskDefinition = lte2.bhg(string2);
                    arrayList.add(sFTaskDefinition);
                    continue;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    assert (false);
                    continue;
                }
            }
            assert (false);
        }
        return arrayList;
    }

    private String ace(String string, String string2) {
        String string3 = null;
        String string4 = null;
        Object object = "";
        int n = -1;
        int n2 = -1;
        if (string != null && string.contains("{$") && string.contains("}")) {
            while (string.contains("{$")) {
                n = string.indexOf("{$");
                n2 = string.indexOf("}");
                try {
                    string3 = string.substring(n, n2 + 1);
                    string4 = string3.substring(2, string3.length() - 1);
                    if (string4 != null) {
                        for (int i = 0; i < string4.toCharArray().length; ++i) {
                            if (!Character.isDigit(string4.toCharArray()[i])) continue;
                            object = (String)object + string4.toCharArray()[i];
                        }
                    } else assert (false);
                }
                catch (NullPointerException nullPointerException) {
                    return string;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    return string;
                }
                if (string4 == null || string4.trim().length() <= 0) continue;
                String string5 = (String)SFGamelogicInfo.sdw().get(string4.toLowerCase());
                if (string5 != null) {
                    string = string.replace(string3, string5);
                    continue;
                }
                string = string.replace(string3, "Unknown Area");
                nhv.aav(5, this.getClass().getSimpleName(), "setTileName() Task : " + string2 + " contains as Tile Parameter [" + string4 + "] which is invalid");
            }
        }
        return string;
    }
}

