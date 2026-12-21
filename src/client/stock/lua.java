// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lua {
    public static final String bhyo = "SFFortressSystem";
    public static final String bhyp = "Name";
    public static final String bhyq = "Type";
    public static final String bhyr = "ElementInfoList";
    public static final String bhys = "ElementInfo";
    public static final String bhyt = "ResourceTypeName";
    public static final nmk bhyu = new nmk(0, 1);
    private int bhyv = -1;

    private SFGUID dlv(int n) {
        assert (this.bhyv != -1);
        assert (n != -1);
        return new SFGUID(0, this.bhyv, n);
    }

    public bvn bhy(String object) {
        if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        if (!lqq.bey((String)(object = "xml-files/server/fortresssystem/" + (String)object))) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.bfw((String)object);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aam(document, lqq.bfc((String)object));
    }

    private bvn aam(Document document, String string) {
        bvn bvn2 = new bvn();
        Node node = lrq.aaa(bhyo, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(bhyu)) {
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bhyq);
        if (node2 != null) {
            int n = Integer.parseInt(node2.getNodeValue());
            bvn2.aaa(SFFortressSystemType.getValueByOrdinal(n));
        } else assert (false);
        bvn2.aky(string);
        node2 = namedNodeMap.getNamedItem(bhyp);
        if (node2 != null) {
            String string2 = node2.getNodeValue();
            bvn2.akx(string2);
        } else assert (false);
        Node node3 = lrq.aaa("ObjectSpaceGuid", node);
        assert (node3 != null);
        this.bhyv = lrq.abd(node3);
        Node node4 = lrq.aaa("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.dlv(lrq.abd(node4));
        bvn2.apl(sFGUID);
        ArrayList arrayList = ner.rzj();
        Node node5 = lrq.aaa(bhyr, node);
        assert (node5 != null);
        List list = lrq.aac(bhys, node5);
        for (Node node6 : list) {
            bvl bvl2 = this.aei(node6);
            assert (bvl2 != null);
            arrayList.add(bvl2);
        }
        bvn2.abx(arrayList);
        return bvn2;
    }

    private bvl aei(Node node) {
        Object object;
        bvl bvl2 = new bvl();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bhyt);
        if (node2 != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            bvl2.akw((String)object);
            bvl2.ayk(SFGamelogicInfo.sby().arm((String)object));
        } else assert (false);
        object = lrq.aaa("SFPosition", node);
        SFVector3 sFVector3 = lrq.abh((Node)object);
        bvl2.adb(sFVector3);
        Node node3 = lrq.aaa("SFRotation", node);
        nir nir2 = lrq.abp(node3);
        bvl2.aad(nir2);
        Node node4 = lrq.aaa("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.dlv(lrq.abd(node4));
        bvl2.apk(sFGUID);
        return bvl2;
    }
}

