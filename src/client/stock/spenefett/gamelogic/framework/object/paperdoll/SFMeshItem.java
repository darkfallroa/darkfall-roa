// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;

public abstract class SFMeshItem {
    private final SFMeshItem$MeshItemTypes qoc;
    private int gpt = 0;
    private cpj[] qod = null;
    public String qmh = null;

    public SFMeshItem(SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes) {
        this.qoc = sFMeshItem$MeshItemTypes;
    }

    public final SFMeshItem$MeshItemTypes grk() {
        return this.qoc;
    }

    public final int grl() {
        return this.gpt;
    }

    public final void bgv(int n) {
        this.gpt = n;
    }

    public final cpj[] grm() {
        return this.qod;
    }

    public final void aaa(cpj[] cpjArray) {
        this.qod = cpjArray;
    }

    public final SFMeshItem grn() {
        SFMeshItem sFMeshItem = null;
        try {
            Class<?> clazz = this.getClass();
            sFMeshItem = (SFMeshItem)clazz.newInstance();
            this.aaa(sFMeshItem);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return sFMeshItem;
    }

    public final String gro() {
        return this.qoc.name();
    }

    public final String grp() {
        return SFPaperdollConstants.bhb(this.gpt);
    }

    public final boolean grq() {
        return this.qoc == SFMeshItem$MeshItemTypes.SUBSET_MESHITEM;
    }

    public String toString() {
        assert (this.qod != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Subset='");
        stringBuilder.append(this.grp());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public void aaa(SFMeshItem sFMeshItem) {
        assert (this.qod != null);
        sFMeshItem.bgv(this.gpt);
        sFMeshItem.aaa(this.grs());
    }

    public final void aaa(cpj cpj2) {
        assert (this.qod != null);
        assert (cpj2 != null);
        if (this.bgx(cpj2.gra()) >= 0) {
            return;
        }
        cpj[] cpjArray = new cpj[this.qod.length + 1];
        for (cpj cpjArray[var3_3] : this.qod) {
        }
        cpjArray[this.qod.length] = cpj2;
        this.qod = cpjArray;
    }

    public final int grr() {
        assert (this.qod != null);
        int n = 0;
        while (true) {
            boolean bl = true;
            int n2 = this.qod.length;
            for (int i = 0; i < n2; ++i) {
                if (this.qod[i].gra() != n) continue;
                bl = false;
            }
            if (bl) {
                return n;
            }
            ++n;
        }
    }

    public final cpj bgw(int n) {
        assert (this.qod != null);
        int n2 = this.bgx(n);
        if (n2 < 0) {
            return null;
        }
        return this.qod[n2];
    }

    public final cpj[] grs() {
        if (this.qod == null) {
            return null;
        }
        cpj[] cpjArray = new cpj[this.qod.length];
        int n = cpjArray.length;
        for (int i = 0; i < n; ++i) {
            cpjArray[i] = this.qod[i].grj();
        }
        return cpjArray;
    }

    public final void aab(cpj cpj2) {
        assert (this.qod != null);
        assert (cpj2 != null);
        cpj[] cpjArray = new cpj[this.qod.length - 1];
        int n = 0;
        boolean bl = false;
        int n2 = this.qod.length;
        for (int i = 0; i < n2; ++i) {
            if (this.qod[i].equals(cpj2)) {
                bl = true;
                continue;
            }
            cpjArray[n] = this.qod[i];
            ++n;
        }
        if (!bl) {
            return;
        }
        this.qod = cpjArray;
    }

    private int bgx(int n) {
        assert (this.qod != null);
        int n2 = this.qod.length;
        for (int i = 0; i < n2; ++i) {
            if (this.qod[i].gra() != n) continue;
            return i;
        }
        return -1;
    }
}

