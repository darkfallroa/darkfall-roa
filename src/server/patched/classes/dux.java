// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFListItemTree;

public class dux {
    private SFListItemTree.TreeTypes eHp = null;
    private ge eHq = null;
    private Map eHr = null;
    private Map eHs = null;
    private Map eHt = null;
    private boolean eHu = false;
    private int eHv = 1;

    public dux(SFListItemTree.TreeTypes treeTypes) {
        this(treeTypes, false);
    }

    public dux(SFListItemTree.TreeTypes treeTypes, boolean bl) {
        this.eHp = treeTypes;
        this.eHu = bl;
        this.eHq = new ge();
        this.eHr = kvs.cgz();
        this.eHs = kvs.cgz();
        if (this.eHu) {
            this.eHt = kvs.cgz();
        }
    }

    public SFListItemTree.TreeTypes awc() {
        return this.eHp;
    }

    public Map awd() {
        return this.eHr;
    }

    public String awe() {
        return this.eHp.name();
    }

    public final void clear() {
        this.h(this.awh());
        this.eHr.clear();
        this.eHs.clear();
        if (this.eHu) {
            this.eHt.clear();
        }
    }

    public boolean contains(int n) {
        if (n < 0) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"contains() Type is invalid.");
            return false;
        }
        return this.eHs.containsKey(n);
    }

    public boolean contains(String string) {
        if ((string = DfSkillAliases.resolve(string, this)) == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"contains() Name is null.");
            return false;
        }
        if (this.eHu) {
            return this.eHt.containsKey(string.toLowerCase());
        }
        return this.eHr.containsKey(string);
    }

    public bue[] awf() {
        bue[] bueArray = new bue[this.eHr.size()];
        int n = 0;
        for (fcv fcv2 : this.eHr.values()) {
            bueArray[n] = new bue();
            bueArray[n].Name = fcv2.getName().toLowerCase();
            bueArray[n].Value = fcv2.getType();
            ++n;
        }
        return bueArray;
    }

    public List a(fcv fcv2, boolean bl) {
        return this.a(fcv2, bl, false);
    }

    public List a(fcv fcv2, boolean bl, boolean bl2) {
        ArrayList arrayList = kvs.cgy();
        this.a(arrayList, fcv2, bl, bl2);
        return arrayList;
    }

    public String getName(int n) {
        fcv fcv2 = (fcv)this.eHs.get(n);
        if (fcv2 != null) {
            return fcv2.getName();
        }
        return null;
    }

    public int getType(String string) {
        string = DfSkillAliases.resolve(string, this);
        fcv fcv2 = null;
        if (this.eHu) {
            if (string == null) {
                dkh.c((int)5, (String)"SFListItemTree", (String)"getType() Name is null.");
                return -1;
            }
            fcv2 = (fcv)this.eHt.get(string.toLowerCase());
        } else {
            fcv2 = (fcv)this.eHr.get(string);
        }
        if (fcv2 != null) {
            return fcv2.getType();
        }
        return -1;
    }

    public int ph(int n) {
        fcv fcv2 = this.pi(n);
        if (fcv2 != null && (fcv2 = this.f(fcv2)) != null) {
            return fcv2.getType();
        }
        return -1;
    }

    public fcv pi(int n) {
        return (fcv)this.eHs.get(n);
    }

    public fcv hv(String string) {
        if (string == null) {
            return null;
        }
        if (this.eHu) {
            return (fcv)this.eHt.get(string.toLowerCase());
        }
        return (fcv)this.eHr.get(string);
    }

    public cex q(int n, String string) {
        if (this.eHp != SFListItemTree.TreeTypes.RESOURCE_TREE) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"getListItemForMeshFileName() This method can only be used for the resourcetree.");
            return null;
        }
        if (n < 0) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"getListItemForMeshFileName() ResourceType is invalid.");
            return null;
        }
        if (string == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"getListItemForMeshFileName() MeshFileName is null.");
            return null;
        }
        cex cex2 = (cex)this.pi(n);
        if (cex2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)("getListItemForMeshFileName() Could not find resource with type=" + n));
            return null;
        }
        return this.a(cex2, string);
    }

    public int awg() {
        ++this.eHv;
        return this.eHv;
    }

    public boolean aw(int n, int n2) {
        fcv fcv2 = this.pi(n2);
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)("isChildNode() ParentType=" + n2 + " is invalid."));
            return false;
        }
        if (n == n2) {
            return false;
        }
        fcv fcv3 = this.d(fcv2);
        while (fcv3 != null) {
            if (fcv3.getType() == n) {
                return true;
            }
            fcv3 = this.e(fcv3);
        }
        return false;
    }

    public boolean isDescendant(int n, int n2) {
        return this.b(n, n2, true);
    }

    public boolean b(int n, int n2, boolean bl) {
        if (n == n2) {
            return bl;
        }
        if (n2 == 0) {
            return this.contains(n);
        }
        fcv fcv2 = this.pi(n);
        while (fcv2 != null) {
            if (fcv2.getType() == 0) {
                return false;
            }
            if (fcv2.getType() == n2) {
                return true;
            }
            fcv2 = this.f(fcv2);
        }
        return false;
    }

    public boolean b(fcv fcv2) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"isLeafNode() ListItem is null.");
            return false;
        }
        return this.eHq.c((Object)fcv2);
    }

    public void a(fcv fcv2, String string) {
        assert (fcv2 != null);
        assert (string != null);
        assert (this.c(fcv2));
        assert (!this.contains(string));
        this.eHr.remove(fcv2.getName());
        fcv2.setName(string);
        this.eHr.put(fcv2.getName(), fcv2);
    }

    public void a(fcv fcv2, fcv fcv3, fcv fcv4) {
        if (fcv3 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"addNode() NodeToInsert is null.");
            assert (false);
            return;
        }
        if (this.eHr.containsKey(fcv3.getName())) {
            dkh.c((int)5, (String)"SFListItemTree", (String)("addNode() ListItem with name " + fcv3.getName() + " already exists."));
            dkh.c((int)5, (String)"SFListItemTree", (String)("addNode() Existing listitem is: " + this.eHr.get(fcv3.getName())));
            assert (false);
            return;
        }
        if (this.eHs.containsKey(fcv3.getType())) {
            dkh.c((int)5, (String)"SFListItemTree", (String)("addNode() ListItem with value " + fcv3.getType() + " already exists."));
            dkh.c((int)5, (String)"SFListItemTree", (String)("addNode() Existing listitem is: " + this.eHs.get(fcv3.getType())));
            assert (false);
            return;
        }
        if (this.eHu && this.eHt.containsKey(fcv3.getName().toLowerCase())) {
            dkh.c((int)5, (String)"SFListItemTree", (String)("addNode() ListItem with name " + fcv3.getName() + " but different case already exists."));
            dkh.c((int)5, (String)"SFListItemTree", (String)("addNode() Existing listitem is: " + this.eHr.get(fcv3.getName())));
            assert (false);
            return;
        }
        this.eHq.a((Object)fcv3, (Object)fcv2, (Object)fcv4);
        this.eHr.put(fcv3.getName(), fcv3);
        this.eHs.put(fcv3.getType(), fcv3);
        if (this.eHu) {
            this.eHt.put(fcv3.getName().toLowerCase(), fcv3);
        }
        if (this.eHv < fcv3.getType()) {
            this.eHv = fcv3.getType();
        }
    }

    public boolean c(fcv fcv2) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"contains() Node is null!");
            return false;
        }
        return this.eHq.contains((Object)fcv2);
    }

    public fcv d(fcv fcv2) {
        return (fcv)this.eHq.a((Object)fcv2);
    }

    public fcv e(fcv fcv2) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"getNextSibling() Node is null!");
            return null;
        }
        return (fcv)this.eHq.b((Object)fcv2);
    }

    public fcv f(fcv fcv2) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"getParent() Node is null!");
            return null;
        }
        return (fcv)this.eHq.getParent((Object)fcv2);
    }

    public fcv awh() {
        return (fcv)this.eHq.ew();
    }

    public void a(fcv fcv2, fcv fcv3) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"moveSubtree() NodeToMove is null.");
            return;
        }
        if (fcv3 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"moveSubtree() NewParentNode is null.");
            return;
        }
        this.eHq.b((Object)fcv2, (Object)fcv3, null);
    }

    public void g(fcv fcv2) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"getParent() NodeToRemove is null!");
            return;
        }
        if (this.eHq.a((Object)fcv2) == null) {
            this.eHq.e((Object)fcv2);
            this.eHs.remove(fcv2.getType());
            this.eHr.remove(fcv2.getName());
        } else {
            this.h(fcv2);
        }
    }

    public void h(fcv fcv2) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"removeNodeRecursive() NodeToRemove is null!");
            return;
        }
        fcv fcv3 = (fcv)this.eHq.a((Object)fcv2);
        fcv fcv4 = null;
        while (fcv3 != null) {
            fcv4 = (fcv)this.eHq.b((Object)fcv3);
            this.g(fcv3);
            fcv3 = fcv4;
        }
        this.g(fcv2);
    }

    public void b(fcv fcv2, fcv fcv3) {
        if (fcv2 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"replaceNode() OldNode is null!");
            assert (false);
            return;
        }
        if (fcv3 == null) {
            dkh.c((int)5, (String)"SFListItemTree", (String)"replaceNode() NewNode is null!");
            assert (false);
            return;
        }
        this.eHq.c((Object)fcv2, (Object)fcv3);
    }

    public void a(PrintStream printStream) {
        printStream.println("  " + this.awh().toString());
        this.a(printStream, "    ", this.awh());
    }

    private void a(PrintStream printStream, String string, fcv fcv2) {
        fcv fcv3 = this.d(fcv2);
        while (fcv3 != null) {
            printStream.println(string + fcv3.toString());
            this.a(printStream, string + "  ", fcv3);
            fcv3 = this.e(fcv3);
        }
    }

    private cex a(cex cex2, String string) {
        cex cex3 = (cex)this.d((fcv)cex2);
        while (cex3 != null) {
            if (cex3.bv() != null && kqo.ad((String)string, (String)cex3.bv())) {
                return cex3;
            }
            cex cex4 = this.a(cex3, string);
            if (cex4 != null) {
                return cex4;
            }
            cex3 = (cex)this.e((fcv)cex3);
        }
        return null;
    }

    private void a(List list, fcv fcv2, boolean bl, boolean bl2) {
        fcv fcv3 = this.d(fcv2);
        while (fcv3 != null) {
            if (this.b(fcv3)) {
                list.add(fcv3);
            } else if (bl) {
                if (bl2) {
                    list.add(fcv3);
                }
                this.a(list, fcv3, bl, bl2);
            }
            fcv3 = this.e(fcv3);
        }
    }
}

