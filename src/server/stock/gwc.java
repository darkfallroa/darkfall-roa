// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class gwc {
    public static final hhc ly = new hhc(0, 1, 0);
    private static final String hKx = "SFAttributeInfoHarvester [-f:<filename>] [-w]";
    private final kkn sh = new kkn();
    private final dux ResourceTree = hsj.bvJ();
    private final cuj bB = new cuj();
    private final aex cKx = new aex();
    private final bpk hKy = new bpk();
    private Map hKz = kvs.cgz();
    private final Map hKA = kvs.cgz();
    private final Map hKB = kvs.cgz();
    private boolean hKC = false;
    private final StringBuilder hKD = new StringBuilder();

    public gwc(boolean bl2) {
        this.hKC = bl2;
    }

    public static void main(String[] stringArray) {
        hip.ieO = 20;
        dkh.aqz().a(SFOutSocket$OutSocketTypes.ATTRIBUTEINFOHARVESTER);
        String string = SFJNIUtils.getBasePath();
        if (!string.endsWith("\\")) {
            string = string + "/";
        }
        hip.igT = string + "dfdata" + "/";
        dkh.c(0, "SFAttributeInfoHarvester", "main() '" + hip.igT + "'");
        try {
            String string2 = hip.igT + "xml-files/server/resource/";
            boolean bl2 = false;
            boolean bl3 = true;
            String string3 = null;
            if (stringArray != null) {
                int n2 = stringArray.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (stringArray[i2].startsWith("-f")) {
                        bl3 = false;
                        string3 = stringArray[i2].substring(3, stringArray[i2].length());
                        continue;
                    }
                    if (stringArray[i2].startsWith("-w")) {
                        bl2 = true;
                        continue;
                    }
                    dkh.c(5, "SFAttributeInfoHarvester", "main() Invalid arguments provided.");
                    dkh.c(5, "", hKx);
                    return;
                }
            }
            gwc gwc2 = new gwc(false);
            if (bl3) {
                gwc2.a(string2, bl2, true);
            } else {
                gwc2.kZ(string3);
            }
        }
        catch (Exception exception) {
            dkh.log("SFAttributeInfoHarvester", exception);
        }
        try {
            Thread.sleep(1000L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        dkh.c(0, "SFAttributeInfoHarvester", "main() Done..");
    }

    public String getErrorString() {
        String string = this.hKD.toString();
        this.hKD.delete(0, this.hKD.length());
        return string;
    }

    public void kZ(String string) {
        this.c(2, "SFAttributeInfoHarvester", "harvestDataFromFile() Starting harvester...");
        this.kS(true);
        try {
            this.do(string);
        }
        catch (iyg iyg2) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg2);
        }
        this.c(2, "SFAttributeInfoHarvester", "harvestDataFromFile() Finished harvesting");
    }

    public void a(String string, boolean bl2, boolean bl3) {
        this.c(2, "SFAttributeInfoHarvester", "harvestDataFromDirectory() Starting harvester...");
        this.kS(bl3);
        try {
            this.l(string, !bl2);
        }
        catch (iyg iyg2) {
            throw new haf("Parsing of directory '" + string + "' failed.", iyg2);
        }
        if (bl2) {
            String string2 = hip.igT + "xml-files/common/crafting/" + "resourceattributeinfo.xml";
            this.la(string2);
            string2 = hip.igT + "xml-files/common/crafting/" + "resourcevendorinfo.xml";
            this.lb(string2);
        }
        this.c(2, "SFAttributeInfoHarvester", "harvestDataFromDirectory() Finished harvesting");
    }

    private void l(String string, boolean bl2) {
        if (string == null || string.trim().equals("")) {
            throw new iyg("DirectoryPath is invalid.");
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            throw new iyg("DirectoryPath '" + string + "' is invalid.");
        }
        jtz[] jtzArray = jtz2.a(new gzk(this));
        this.a(jtzArray, bl2);
    }

    private void do(String string) {
        String string2;
        jtz jtz2;
        if (string == null || string.trim().equals("")) {
            throw new iyg("DirectoryPath is invalid.");
        }
        if (!string.endsWith(".xml")) {
            string = string + ".xml";
        }
        if (!(jtz2 = new jtz(string2 = hip.igT + "xml-files/server/resource/" + string.trim())).exists()) {
            throw new iyg("FilePath '" + string2 + "' is invalid.");
        }
        this.a(new jtz[]{jtz2}, false);
    }

    private void c(int n2, String string, String string2) {
        if (this.hKC) {
            this.hKD.append("(");
            this.hKD.append(dkh.etx[n2]);
            this.hKD.append(") ");
            this.hKD.append(string);
            this.hKD.append(": ");
            this.hKD.append(string2);
            this.hKD.append("\n");
        }
        dkh.c(n2, string, string2);
    }

    private void b(String string, Throwable throwable) {
        if (this.hKC) {
            this.hKD.append("(");
            this.hKD.append(dkh.etx[5]);
            this.hKD.append(") ");
            this.hKD.append(string);
            this.hKD.append(": ");
            this.hKD.append(dkh.a(string, throwable));
            this.hKD.append("\n");
        }
        dkh.log(string, throwable);
    }

    private boolean f(int n2, List list) {
        assert (n2 > 0);
        assert (list != null);
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            dsy dsy2 = (dsy)list.get(i2);
            if (dsy2.getType() != n2) continue;
            return true;
        }
        return false;
    }

    private boolean aL(List list) {
        Map map2 = kvs.cgz();
        for (dsy dsy2 : list) {
            if (map2.containsKey(dsy2.getType())) {
                this.c(5, "SFAttributeInfoHarvester", "containsDuplicateAttributes() Duplicate attribute found: '" + dsy2.getName() + "'");
                return true;
            }
            map2.put(dsy2.getType(), dsy2);
        }
        return false;
    }

    private void a(int n2, lqh lqh2, List list) {
        assert (n2 > 0);
        assert (lqh2 != null);
        assert (list != null);
        assert (!list.isEmpty());
        fua[] fuaArray = list.iterator();
        block5: while (fuaArray.hasNext()) {
            dsy dsy2 = (dsy)fuaArray.next();
            if (lqh2.kP(dsy2.getType())) continue;
            fuaArray.remove();
            if (!nc.aZ(dsy2.getType())) continue;
            if (dsy2.getDataType() == 1) {
                if (lft.Jf(n2)) continue;
                throw new iyg("Resource '" + this.ResourceTree.getName(n2) + " contains illegal enchantment attribute.");
            }
            switch (lqh2.lqZ) {
                case ALL_ATTRIBUTES: {
                    continue block5;
                }
                case ONLY_REQUIRED_AND_PROTECTION_ATTRIBUTES: {
                    if (nc.bq(dsy2.getType())) continue block5;
                    this.c(5, "SFAttributeInfoHarvester", "filterAttributeList() Attribute '" + dsy2.getName() + "' should be removed.");
                    continue block5;
                }
                case ONLY_REQUIRED_ATTRIBUTES: {
                    this.c(5, "SFAttributeInfoHarvester", "filterAttributeList() Attribute '" + dsy2.getName() + "' should be removed.");
                    continue block5;
                }
            }
            throw new iyg("Invalid attributeconfigtype found: " + (Object)((Object)lqh2.lqZ));
        }
        if (list.isEmpty()) {
            throw new iyg("AttributeList is empty after filtering.");
        }
        if (!lqh2.cph() && list.size() != lqh2.lra.length) {
            this.c(5, "SFAttributeInfoHarvester", "filterAttributeList() AttList.size=" + list.size() + " RuleForProperties.Length=" + lqh2.lra.length);
        }
        fuaArray = lqh2.lra;
        int n3 = fuaArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            boolean bl2 = false;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                dsy dsy3 = (dsy)iterator.next();
                if (!fuaArray[i2].kP(dsy3.getType())) continue;
                bl2 = true;
                if (fuaArray[i2].gUk) break;
                iterator.remove();
                break;
            }
            if (bl2) continue;
            this.c(5, "SFAttributeInfoHarvester", "filterAttributeList() Attribute '" + fuaArray[i2].getPropertyName() + "' was not found.");
        }
    }

    private List a(int n2, lqh lqh2, jtz jtz2) {
        assert (n2 > 0);
        assert (lqh2 != null);
        if (jtz2 == null) {
            throw new iyg("ResourceFile is null.");
        }
        if (!jtz2.exists()) {
            throw new iyg("SFFile '" + jtz2 + "' was not found.");
        }
        try {
            Document document = jqv.al(jtz2);
            jqv.c(document, ly);
            Node node = jqv.i("SFResource", document);
            List list = this.sh.ex(node);
            if (list == null || list.isEmpty()) {
                this.c(0, "SFAttributeInfoHarvester", "getAttributes() Resource '" + this.ResourceTree.getName(n2) + "' contains no attributes.");
                return kvs.Il(0);
            }
            if (this.aL(list)) {
                throw new iyg("Resource '" + this.ResourceTree.getName(n2) + "' contains a duplicate attribute.");
            }
            this.a(n2, lqh2, list);
            return list;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + jtz2.getName() + "' failed.", iyg2);
        }
    }

    private lqh xN(int n2) {
        int n3 = n2;
        do {
            Integer n4;
            lqh lqh2;
            if ((lqh2 = (lqh)this.hKz.get(n4 = new Integer(n3))) == null || lqh2.LE(n3)) continue;
            return lqh2;
        } while ((n3 = this.ResourceTree.ph(n3)) > 0);
        return null;
    }

    private int a(int n2, jtz jtz2) {
        assert (n2 > 0);
        if (jtz2 == null) {
            throw new iyg("ResourceFile is null.");
        }
        if (!jtz2.exists()) {
            throw new iyg("SFFile '" + jtz2 + "' was not found.");
        }
        try {
            Document document = jqv.al(jtz2);
            jqv.c(document, ly);
            Node node = jqv.i("SFResource", document);
            Node node2 = jqv.i("SFQuantity", node);
            int n3 = jqv.dO(node2);
            if (n3 <= 0) {
                throw new iyg("Resource '" + this.ResourceTree.getName(n2) + "' has invalid quantity.");
            }
            return n3;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + jtz2.getName() + "' failed.", iyg2);
        }
    }

    private void kS(boolean bl2) {
        Object object;
        String string;
        if (bl2) {
            string = "xml-files/gamelogicinfo/effecttree.xml";
            object = new gwt();
            ((gwt)object).ld(string);
            string = "xml-files/gamelogicinfo/resourcetree.xml";
            ((gwt)object).lg(string);
            string = "xml-files/gamelogicinfo/skilltree.xml";
            ((gwt)object).lh(string);
            try {
                string = "xml-files/common/enchanting/enchanting info list.xml";
                evh evh2 = new evh();
                evh2.is(string);
            }
            catch (iyg iyg2) {
                throw new haf("Parsing of file '" + string + "' failed.", iyg2);
            }
        }
        string = hip.igT + "xml-files/common/crafting/" + "attribute harvester rules.xml";
        try {
            object = new dtx();
            this.hKz = ((dtx)object).fF(string);
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private void a(jtz[] jtzArray, boolean bl2) {
        if (jtzArray == null || jtzArray.length == 0) {
            throw new iyg("Files array is null or empty.");
        }
        List list = kvs.cgy();
        String string = null;
        int n2 = jtzArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                string = jtzArray[i2].getName();
                string = string.substring(0, string.length() - 4);
                int n3 = this.ResourceTree.getType(string);
                if (n3 <= 0) {
                    this.c(1, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Skipping file '" + string + "'");
                    continue;
                }
                if (this.ResourceTree.isDescendant(n3, lft.lgX)) {
                    this.c(1, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Skipping file '" + string + "'");
                    continue;
                }
                cex cex2 = (cex)this.ResourceTree.pi(n3);
                if (!cex2.acY()) {
                    dkh.c(5, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Resource '" + cex2.getName() + "' should not have a resourcefile.");
                    continue;
                }
                if (this.xO(n3)) continue;
                lqh lqh2 = this.xN(n3);
                if (lqh2 == null) {
                    throw new iyg("No filterrule defined for resource '" + this.ResourceTree.getName(n3) + "'");
                }
                assert (lqh2.lra != null);
                list = this.a(n3, lqh2, jtzArray[i2]);
                boolean bl3 = true;
                if (list.isEmpty() && (bl3 = lqh2.cpg())) {
                    throw new iyg("Resource '" + string + "' contains no attributes.");
                }
                Integer n4 = new Integer(n3);
                if (this.hKA.containsKey(n4)) {
                    throw new iyg("ResourceAttributeInfoMap already contains info for resource '" + string + "'");
                }
                dsy[] dsyArray = new dsy[list.size()];
                int n5 = 0;
                Object object = list.iterator();
                while (object.hasNext()) {
                    dsyArray[n5] = (dsy)object.next();
                    if (dsyArray[n5] instanceof bka) {
                        dsyArray[n5] = dsyArray[n5].FF();
                    }
                    ++n5;
                }
                if (bl3) {
                    object = new ltj(n3);
                    ((ltj)object).a(dsyArray);
                    this.hKA.put(n4, object);
                    this.c(0, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Added " + object);
                } else {
                    this.c(2, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Checked resource '" + this.ResourceTree.getName(n3) + "'");
                }
                int n6 = this.a(n3, jtzArray[i2]);
                if (n6 <= 1) continue;
                if (this.hKB.containsKey(n4)) {
                    throw new iyg("ResourceVendorInfoMap already contains info for resource '" + string + "'");
                }
                dgl dgl2 = new dgl(n3, n6);
                this.hKB.put(n4, dgl2);
                this.c(0, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Added " + dgl2);
                continue;
            }
            catch (iyg iyg2) {
                if (bl2) {
                    this.c(5, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Parsing of file '" + string + "' failed.");
                    this.b("SFAttributeInfoHarvester", iyg2);
                    continue;
                }
                throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
            }
        }
    }

    private boolean xO(int n2) {
        return n2 < 0;
    }

    private Element a(Document document, ltj ltj2) {
        assert (ltj2.ey() != null);
        assert (ltj2.ey().length > 0);
        Element element = document.createElement("SFResourceAttributeInfo");
        element.appendChild(this.hKy.b(document, ltj2.ResourceType));
        int n2 = ltj2.ey().length;
        for (int i2 = 0; i2 < n2; ++i2) {
            element.appendChild(this.cKx.a(document, ltj2.ey()[i2]));
        }
        return element;
    }

    private Element a(Document document, dgl dgl2) {
        assert (dgl2.ResourceType > 0);
        assert (dgl2.jW > 0);
        Element element = document.createElement("ResourceVendorInfo");
        element.setAttribute("ResourceName", dgl2.getResourceName());
        element.setAttribute("Quantity", Integer.toString(dgl2.jW));
        return element;
    }

    private void la(String string) {
        assert (string != null);
        this.c(1, "SFAttributeInfoHarvester", "writeResourceAttributeInfoMap() FilePath='" + string + "'");
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "XML", ly);
        document.appendChild(element);
        for (ltj ltj2 : this.hKA.values()) {
            element.appendChild(this.a(document, ltj2));
        }
        gbw.b(document, new jtz(string));
    }

    private void lb(String string) {
        assert (string != null);
        this.c(1, "SFAttributeInfoHarvester", "writeResourceVendorInfoMap() FilePath='" + string + "'");
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "XML", ly);
        document.appendChild(element);
        for (dgl dgl2 : this.hKB.values()) {
            element.appendChild(this.a(document, dgl2));
        }
        gbw.b(document, new jtz(string));
    }
}

