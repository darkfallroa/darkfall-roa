// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFListItemTree$TreeTypes;

public class SFListItemTree {
    private SFListItemTree$TreeTypes bthk = null;
    private nky bbwi = null;
    private Map bthl = null;
    private Map bthm = null;
    private Map bthn = null;
    private boolean btho = false;
    private int bthp = 1;

    public SFListItemTree(SFListItemTree$TreeTypes sFListItemTree$TreeTypes) {
        this(sFListItemTree$TreeTypes, false);
    }

    public SFListItemTree(SFListItemTree$TreeTypes sFListItemTree$TreeTypes, boolean bl) {
        this.bthk = sFListItemTree$TreeTypes;
        this.btho = bl;
        this.bbwi = new nky();
        this.bthl = ner.rzk();
        this.bthm = ner.rzk();
        if (this.btho) {
            this.bthn = ner.rzk();
        }
    }

    public SFListItemTree$TreeTypes sge() {
        return this.bthk;
    }

    public Map sgf() {
        return this.bthl;
    }

    public String sgg() {
        return this.bthk.name();
    }

    public final void sgh() {
        this.aak(this.sgl());
        this.bthl.clear();
        this.bthm.clear();
        if (this.btho) {
            this.bthn.clear();
        }
    }

    public boolean dxh(int n) {
        if (n < 0) {
            nhv.aav(5, "SFListItemTree", "contains() Type is invalid.");
            return false;
        }
        return this.bthm.containsKey(n);
    }

    public boolean aje(String string) {
        if (string == null) {
            nhv.aav(5, "SFListItemTree", "contains() Name is null.");
            return false;
        }
        if (this.btho) {
            return this.bthn.containsKey(string.toLowerCase());
        }
        return this.bthl.containsKey(string);
    }

    public nhm[] sgi() {
        nhm[] nhmArray = new nhm[this.bthl.size()];
        int n = 0;
        for (ngx ngx2 : this.bthl.values()) {
            nhmArray[n] = new nhm();
            nhmArray[n].Name = ngx2.getName().toLowerCase();
            nhmArray[n].Value = ngx2.getType();
            ++n;
        }
        return nhmArray;
    }

    public List aaa(ngx ngx2, boolean bl) {
        return this.aaa(ngx2, bl, false);
    }

    public List aaa(ngx ngx2, boolean bl, boolean bl2) {
        ArrayList arrayList = ner.rzj();
        this.aaa(arrayList, ngx2, bl, bl2);
        return arrayList;
    }

    public String dww(int n) {
        ngx ngx2 = (ngx)this.bthm.get(n);
        if (ngx2 != null) {
            return ngx2.getName();
        }
        return null;
    }

    public int arm(String string) {
        ngx ngx2 = null;
        if (this.btho) {
            if (string == null) {
                nhv.aav(5, "SFListItemTree", "getType() Name is null.");
                return -1;
            }
            ngx2 = (ngx)this.bthn.get(string.toLowerCase());
        } else {
            ngx2 = (ngx)this.bthl.get(string);
        }
        if (ngx2 != null) {
            return ngx2.getType();
        }
        return -1;
    }

    public int dxi(int n) {
        ngx ngx2 = this.dxj(n);
        if (ngx2 != null && (ngx2 = this.aai(ngx2)) != null) {
            return ngx2.getType();
        }
        return -1;
    }

    public ngx dxj(int n) {
        return (ngx)this.bthm.get(n);
    }

    public ngx brf(String string) {
        if (string == null) {
            return null;
        }
        if (this.btho) {
            return (ngx)this.bthn.get(string.toLowerCase());
        }
        return (ngx)this.bthl.get(string);
    }

    public njb aca(int n, String string) {
        if (this.bthk != SFListItemTree$TreeTypes.RESOURCE_TREE) {
            nhv.aav(5, "SFListItemTree", "getListItemForMeshFileName() This method can only be used for the resourcetree.");
            return null;
        }
        if (n < 0) {
            nhv.aav(5, "SFListItemTree", "getListItemForMeshFileName() ResourceType is invalid.");
            return null;
        }
        if (string == null) {
            nhv.aav(5, "SFListItemTree", "getListItemForMeshFileName() MeshFileName is null.");
            return null;
        }
        njb njb2 = (njb)this.dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFListItemTree", "getListItemForMeshFileName() Could not find resource with type=" + n);
            return null;
        }
        return this.aaa(njb2, string);
    }

    public int sgj() {
        ++this.bthp;
        return this.bthp;
    }

    public int sgk() {
        return this.bthp;
    }

    public boolean ajv(int n, int n2) {
        ngx ngx2 = this.dxj(n2);
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "isChildNode() ParentType=" + n2 + " is invalid.");
            return false;
        }
        if (n == n2) {
            return false;
        }
        ngx ngx3 = this.aag(ngx2);
        while (ngx3 != null) {
            if (ngx3.getType() == n) {
                return true;
            }
            ngx3 = this.aah(ngx3);
        }
        return false;
    }

    public boolean adz(int n, int n2) {
        return this.aak(n, n2, true);
    }

    public boolean aak(int n, int n2, boolean bl) {
        if (n == n2) {
            return bl;
        }
        if (n2 == 0) {
            return this.dxh(n);
        }
        ngx ngx2 = this.dxj(n);
        while (ngx2 != null) {
            if (ngx2.getType() == 0) {
                return false;
            }
            if (ngx2.getType() == n2) {
                return true;
            }
            ngx2 = this.aai(ngx2);
        }
        return false;
    }

    public boolean aae(ngx ngx2) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "isLeafNode() ListItem is null.");
            return false;
        }
        return this.bbwi.aca(ngx2);
    }

    public void aaa(ngx ngx2, String string) {
        assert (ngx2 != null);
        assert (string != null);
        assert (this.aaf(ngx2));
        assert (!this.aje(string));
        this.bthl.remove(ngx2.getName());
        ngx2.setName(string);
        this.bthl.put(ngx2.getName(), ngx2);
    }

    public void aaa(ngx ngx2, ngx ngx3, ngx ngx4) {
        if (ngx3 == null) {
            nhv.aav(5, "SFListItemTree", "addNode() NodeToInsert is null.");
            assert (false);
            return;
        }
        if (this.bthl.containsKey(ngx3.getName())) {
            nhv.aav(5, "SFListItemTree", "addNode() ListItem with name " + ngx3.getName() + " already exists.");
            nhv.aav(5, "SFListItemTree", "addNode() Existing listitem is: " + String.valueOf(this.bthl.get(ngx3.getName())));
            assert (false);
            return;
        }
        if (this.bthm.containsKey(ngx3.getType())) {
            nhv.aav(5, "SFListItemTree", "addNode() ListItem with value " + ngx3.getType() + " already exists.");
            nhv.aav(5, "SFListItemTree", "addNode() Existing listitem is: " + String.valueOf(this.bthm.get(ngx3.getType())));
            assert (false);
            return;
        }
        if (this.btho && this.bthn.containsKey(ngx3.getName().toLowerCase())) {
            nhv.aav(5, "SFListItemTree", "addNode() ListItem with name " + ngx3.getName() + " but different case already exists.");
            nhv.aav(5, "SFListItemTree", "addNode() Existing listitem is: " + String.valueOf(this.bthl.get(ngx3.getName())));
            assert (false);
            return;
        }
        this.bbwi.aaa((Object)ngx3, (Object)ngx2, (Object)ngx4);
        this.bthl.put(ngx3.getName(), ngx3);
        this.bthm.put(ngx3.getType(), ngx3);
        if (this.btho) {
            this.bthn.put(ngx3.getName().toLowerCase(), ngx3);
        }
        if (this.bthp < ngx3.getType()) {
            this.bthp = ngx3.getType();
        }
    }

    public boolean aaf(ngx ngx2) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "contains() Node is null!");
            return false;
        }
        return this.bbwi.abz(ngx2);
    }

    public ngx aag(ngx ngx2) {
        return (ngx)this.bbwi.abw(ngx2);
    }

    public ngx aah(ngx ngx2) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "getNextSibling() Node is null!");
            return null;
        }
        return (ngx)this.bbwi.abx(ngx2);
    }

    public ngx aai(ngx ngx2) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "getParent() Node is null!");
            return null;
        }
        return (ngx)this.bbwi.aby(ngx2);
    }

    public ngx sgl() {
        return (ngx)this.bbwi.slt();
    }

    public void aab(ngx ngx2, ngx ngx3) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "moveSubtree() NodeToMove is null.");
            return;
        }
        if (ngx3 == null) {
            nhv.aav(5, "SFListItemTree", "moveSubtree() NewParentNode is null.");
            return;
        }
        this.bbwi.aab((Object)ngx2, (Object)ngx3, null);
    }

    public void aaj(ngx ngx2) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "getParent() NodeToRemove is null!");
            return;
        }
        if (this.bbwi.abw(ngx2) == null) {
            this.bbwi.acc(ngx2);
            this.bthm.remove(ngx2.getType());
            this.bthl.remove(ngx2.getName());
        } else {
            this.aak(ngx2);
        }
    }

    public void aak(ngx ngx2) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "removeNodeRecursive() NodeToRemove is null!");
            return;
        }
        ngx ngx3 = (ngx)this.bbwi.abw(ngx2);
        ngx ngx4 = null;
        while (ngx3 != null) {
            ngx4 = (ngx)this.bbwi.abx(ngx3);
            this.aaj(ngx3);
            ngx3 = ngx4;
        }
        this.aaj(ngx2);
    }

    public void aac(ngx ngx2, ngx ngx3) {
        if (ngx2 == null) {
            nhv.aav(5, "SFListItemTree", "replaceNode() OldNode is null!");
            assert (false);
            return;
        }
        if (ngx3 == null) {
            nhv.aav(5, "SFListItemTree", "replaceNode() NewNode is null!");
            assert (false);
            return;
        }
        this.bbwi.aai(ngx2, ngx3);
    }

    public void aaa(PrintStream printStream) {
        printStream.println("  " + this.sgl().toString());
        this.aaa(printStream, "    ", this.sgl());
    }

    private void aaa(PrintStream printStream, String string, ngx ngx2) {
        ngx ngx3 = this.aag(ngx2);
        while (ngx3 != null) {
            printStream.println(string + ngx3.toString());
            this.aaa(printStream, string + "  ", ngx3);
            ngx3 = this.aah(ngx3);
        }
    }

    private njb aaa(njb njb2, String string) {
        njb njb3 = (njb)this.aag(njb2);
        while (njb3 != null) {
            if (njb3.kfe() != null && lqq.acb(string, njb3.kfe())) {
                return njb3;
            }
            njb njb4 = this.aaa(njb3, string);
            if (njb4 != null) {
                return njb4;
            }
            njb3 = (njb)this.aah(njb3);
        }
        return null;
    }

    private void aaa(List list, ngx ngx2, boolean bl, boolean bl2) {
        ngx ngx3 = this.aag(ngx2);
        while (ngx3 != null) {
            if (this.aae(ngx3)) {
                list.add(ngx3);
            } else if (bl) {
                if (bl2) {
                    list.add(ngx3);
                }
                this.aaa(list, ngx3, bl, bl2);
            }
            ngx3 = this.aah(ngx3);
        }
    }
}

