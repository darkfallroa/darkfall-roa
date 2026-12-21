// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class avl {
    private avl gse = null;
    private List gsf = null;
    private avk gsg = null;

    public avl cbq() {
        return this.gse;
    }

    public void aac(avl avl2) {
        this.gse = avl2;
    }

    public List cbr() {
        return this.gsf;
    }

    public avk cbs() {
        return this.gsg;
    }

    public void aaa(avk avk2) {
        this.gsg = avk2;
    }

    public void aad(avl avl2) {
        assert (avl2 != null);
        assert (!this.aae(avl2));
        if (this.gsf == null) {
            this.gsf = ner.dwb(5);
        }
        assert (avl2.cbq() == null);
        assert (avl2.cbs() != null);
        avl2.aac(this);
        this.gsf.add(avl2);
    }

    public boolean aae(avl avl2) {
        assert (avl2 != null);
        if (this.gsf == null) {
            return false;
        }
        return this.gsf.contains(avl2);
    }

    public boolean cbt() {
        return this.gsf != null && !this.gsf.isEmpty();
    }

    public boolean equals(Object object) {
        assert (this.gsg != null);
        assert (this.gsg.cbm() != null);
        if (object instanceof avl) {
            avl avl2 = (avl)object;
            assert (avl2.cbs() != null);
            assert (avl2.cbs().cbm() != null);
            return this.gsg.equals(avl2.cbs());
        }
        return false;
    }

    public void aaf(avl avl2) {
        assert (avl2 != null);
        assert (this.aae(avl2));
        assert (this.gsf != null);
        assert (avl2.cbq() != null);
        assert (avl2.cbs() != null);
        avl2.aac(null);
        this.gsf.remove(avl2);
        if (this.gsf.isEmpty()) {
            this.gsf = null;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFItemNode: ");
        if (this.gsg != null) {
            stringBuilder.append(this.gsg);
        } else {
            stringBuilder.append("ItemBase=null");
        }
        return stringBuilder.toString();
    }
}

