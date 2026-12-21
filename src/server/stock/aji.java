// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGUID;

public class aji {
    private aji aCW = null;
    private List aCX = null;
    private jyq GT = null;

    public final aji xy() {
        return this.aCW;
    }

    public final void a(aji aji2) {
        this.aCW = aji2;
    }

    public final List xz() {
        return this.aCX;
    }

    public final jyq xA() {
        return this.GT;
    }

    public final void a(jyq jyq2) {
        this.GT = jyq2;
    }

    public final boolean b(aji aji2) {
        if (aji2 == null) {
            dkh.c(5, "SFItemNode", "addChildNode() ChildNode is null.");
            return false;
        }
        if (this.d(aji2)) {
            dkh.c(5, "SFItemNode", "addChildNode() ChildNode has already been added: " + aji2);
            return false;
        }
        if (aji2.equals(this)) {
            dkh.c(5, "SFItemNode", "addChildNode(): ChildNode == this: " + aji2);
            assert (false);
            return false;
        }
        if (this.c(aji2)) {
            dkh.c(5, "SFItemNode", "addChildNode(): ChildNode is in parent chain: " + aji2);
            assert (false);
            return false;
        }
        if (this.aCX == null) {
            this.aCX = kvs.Il(5);
        }
        assert (aji2.xy() == null);
        assert (aji2.xA() != null);
        aji2.a(this);
        this.aCX.add(aji2);
        return true;
    }

    public final boolean bn(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFItemNode", "containsChildNode() ItemGUID is null.");
            return false;
        }
        if (this.aCX != null) {
            int n2 = this.aCX.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                aji aji2 = (aji)this.aCX.get(i2);
                if (!aji2.xA().getGUID().equals(sFGUID)) continue;
                return true;
            }
        }
        return false;
    }

    public final boolean c(aji aji2) {
        if (aji2 == null) {
            return false;
        }
        aji aji3 = this.xy();
        while (aji3 != null) {
            if (aji2.equals(aji3)) {
                return true;
            }
            aji3 = aji3.aCW;
        }
        return false;
    }

    public final boolean d(aji aji2) {
        if (aji2 == null) {
            dkh.c(5, "SFItemNode", "containsChildNode() ItemNode is null.");
            return false;
        }
        if (this.aCX == null) {
            return false;
        }
        return this.aCX.contains(aji2);
    }

    public final boolean xB() {
        return this.aCX != null && !this.aCX.isEmpty();
    }

    public final List xC() {
        if (this.aCX == null) {
            return null;
        }
        ArrayList arrayList = kvs.Il(this.aCX.size());
        int n2 = this.aCX.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            arrayList.add(this.aCX.get(i2));
        }
        return arrayList;
    }

    public final aji xD() {
        assert (this.GT != null);
        aji aji2 = new aji();
        aji2.a(this.GT.vz());
        aji2.xA().l(aji2);
        return aji2;
    }

    public final akp xE() {
        return new akp(this);
    }

    public final boolean equals(Object object) {
        assert (this.GT != null);
        if (object instanceof aji) {
            aji aji2 = (aji)object;
            assert (aji2.xA() != null);
            if (!(aji2.xA() instanceof cip) && !(aji2.xA() instanceof ifq)) {
                assert (this.GT.getGUID() != null);
                assert (aji2.xA().getGUID() != null);
            }
            return this.GT.equals(aji2.xA());
        }
        return false;
    }

    public final aji bo(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.aCX != null) {
            int n2 = this.aCX.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                aji aji2 = (aji)this.aCX.get(i2);
                if (!aji2.xA().getGUID().equals(sFGUID)) continue;
                return aji2;
            }
        }
        dkh.c(5, "SFItemNode", "getChildNode() Could not find childnode " + sFGUID + " in node " + this.GT.getGUID());
        return null;
    }

    public final int getDepth() {
        akp akp2 = this.xE();
        return akp2.ye().size();
    }

    public final int xF() {
        if (this.aCX == null) {
            return 1;
        }
        int n2 = 0;
        int n3 = this.aCX.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            aji aji2 = (aji)this.aCX.get(i2);
            int n4 = aji2.xF();
            if (n2 >= n4) continue;
            n2 = n4;
        }
        return n2 + 1;
    }

    public final int xG() {
        if (this.aCX == null) {
            return 1;
        }
        int n2 = 0;
        int n3 = this.aCX.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            aji aji2 = (aji)this.aCX.get(i2);
            n2 += aji2.xG();
        }
        return n2 + 1;
    }

    public final boolean xH() {
        for (aji aji2 = this.aCW; aji2 != null; aji2 = aji2.xy()) {
            if (!(aji2.xA() instanceof lbi)) continue;
            return true;
        }
        return false;
    }

    public final boolean e(aji aji2) {
        if (aji2 == null) {
            dkh.c(5, "SFItemNode", "removeChildNode() ChildNode is null.");
            return false;
        }
        if (!this.d(aji2)) {
            dkh.c(5, "SFItemNode", "removeChildNode() ChildNode was not found: " + aji2);
            return false;
        }
        assert (this.aCX != null);
        assert (aji2.xy() != null);
        assert (aji2.xA() != null);
        aji2.a((aji)null);
        this.aCX.remove(aji2);
        if (this.aCX.isEmpty()) {
            this.aCX = null;
        }
        return true;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFItemNode: ");
        if (this.GT != null) {
            stringBuilder.append(this.GT);
        } else {
            stringBuilder.append("ItemBase=null");
        }
        return stringBuilder.toString();
    }
}

