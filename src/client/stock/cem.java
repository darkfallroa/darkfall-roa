// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGUID;

public class cem {
    private cem ore = null;
    private List gsf = null;
    private ceh orf = null;

    public final cem fru() {
        return this.ore;
    }

    public final void aai(cem cem2) {
        this.ore = cem2;
    }

    public final List frv() {
        return this.gsf;
    }

    public final ceh frw() {
        return this.orf;
    }

    public final void aab(ceh ceh2) {
        this.orf = ceh2;
    }

    public final boolean aaj(cem cem2) {
        if (cem2 == null) {
            nhv.aav(5, "SFItemNode", "addChildNode() ChildNode is null.");
            return false;
        }
        if (this.aal(cem2)) {
            nhv.aav(5, "SFItemNode", "addChildNode() ChildNode has already been added: " + String.valueOf(cem2));
            return false;
        }
        if (cem2.equals(this)) {
            nhv.aav(5, "SFItemNode", "addChildNode(): ChildNode == this: " + String.valueOf(cem2));
            assert (false);
            return false;
        }
        if (this.aak(cem2)) {
            nhv.aav(5, "SFItemNode", "addChildNode(): ChildNode is in parent chain: " + String.valueOf(cem2));
            assert (false);
            return false;
        }
        if (this.gsf == null) {
            this.gsf = ner.dwb(5);
        }
        assert (cem2.fru() == null);
        assert (cem2.frw() != null);
        cem2.aai(this);
        this.gsf.add(cem2);
        return true;
    }

    public final boolean atr(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFItemNode", "containsChildNode() ItemGUID is null.");
            return false;
        }
        if (this.gsf != null) {
            int n = this.gsf.size();
            for (int i = 0; i < n; ++i) {
                cem cem2 = (cem)this.gsf.get(i);
                if (!cem2.frw().getGUID().equals(sFGUID)) continue;
                return true;
            }
        }
        return false;
    }

    public final boolean aak(cem cem2) {
        if (cem2 == null) {
            return false;
        }
        cem cem3 = this.fru();
        while (cem3 != null) {
            if (cem2.equals(cem3)) {
                return true;
            }
            cem3 = cem3.ore;
        }
        return false;
    }

    public final boolean aal(cem cem2) {
        if (cem2 == null) {
            nhv.aav(5, "SFItemNode", "containsChildNode() ItemNode is null.");
            return false;
        }
        if (this.gsf == null) {
            return false;
        }
        return this.gsf.contains(cem2);
    }

    public final boolean frx() {
        return this.gsf != null && !this.gsf.isEmpty();
    }

    public final List fry() {
        if (this.gsf == null) {
            return null;
        }
        ArrayList arrayList = ner.dwb(this.gsf.size());
        int n = this.gsf.size();
        for (int i = 0; i < n; ++i) {
            arrayList.add((cem)this.gsf.get(i));
        }
        return arrayList;
    }

    public final cem frz() {
        assert (this.orf != null);
        cem cem2 = new cem();
        cem2.aab(this.orf.flo());
        cem2.frw().aab(cem2);
        return cem2;
    }

    public final cfc fsa() {
        return new cfc(this);
    }

    public final boolean equals(Object object) {
        assert (this.orf != null);
        if (object instanceof cem) {
            cem cem2 = (cem)object;
            assert (cem2.frw() != null);
            if (!(cem2.frw() instanceof cco) && !(cem2.frw() instanceof ccq)) {
                assert (this.orf.getGUID() != null);
                assert (cem2.frw().getGUID() != null);
            }
            return this.orf.equals(cem2.frw());
        }
        return false;
    }

    public final cem ats(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.gsf != null) {
            int n = this.gsf.size();
            for (int i = 0; i < n; ++i) {
                cem cem2 = (cem)this.gsf.get(i);
                if (!cem2.frw().getGUID().equals(sFGUID)) continue;
                return cem2;
            }
        }
        nhv.aav(5, "SFItemNode", "getChildNode() Could not find childnode " + String.valueOf(sFGUID) + " in node " + String.valueOf(this.orf.getGUID()));
        return null;
    }

    public final int fsb() {
        cfc cfc2 = this.fsa();
        return cfc2.ftp().size();
    }

    public final int fsc() {
        if (this.gsf == null) {
            return 1;
        }
        int n = 0;
        int n2 = this.gsf.size();
        for (int i = 0; i < n2; ++i) {
            cem cem2 = (cem)this.gsf.get(i);
            int n3 = cem2.fsc();
            if (n >= n3) continue;
            n = n3;
        }
        return n + 1;
    }

    public final int fsd() {
        if (this.gsf == null) {
            return 1;
        }
        int n = 0;
        int n2 = this.gsf.size();
        for (int i = 0; i < n2; ++i) {
            cem cem2 = (cem)this.gsf.get(i);
            n += cem2.fsd();
        }
        return n + 1;
    }

    public final boolean fse() {
        for (cem cem2 = this.ore; cem2 != null; cem2 = cem2.fru()) {
            if (!(cem2.frw() instanceof cct)) continue;
            return true;
        }
        return false;
    }

    public final boolean aam(cem cem2) {
        if (cem2 == null) {
            nhv.aav(5, "SFItemNode", "removeChildNode() ChildNode is null.");
            return false;
        }
        if (!this.aal(cem2)) {
            nhv.aav(5, "SFItemNode", "removeChildNode() ChildNode was not found: " + String.valueOf(cem2));
            return false;
        }
        assert (this.gsf != null);
        assert (cem2.fru() != null);
        assert (cem2.frw() != null);
        cem2.aai(null);
        this.gsf.remove(cem2);
        if (this.gsf.isEmpty()) {
            this.gsf = null;
        }
        return true;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFItemNode: ");
        if (this.orf != null) {
            stringBuilder.append(this.orf);
        } else {
            stringBuilder.append("ItemBase=null");
        }
        return stringBuilder.toString();
    }
}

