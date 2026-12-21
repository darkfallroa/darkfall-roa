// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bsu
extends bst {
    private bst[] muw = null;

    public bst[] eyl() {
        return this.muw;
    }

    void aaa(bst[] bstArray) {
        this.muw = bstArray;
    }

    public bsu() {
    }

    bsu(SFGUID sFGUID, String string, bst[] bstArray) {
        super(sFGUID, string, 0.0f, false);
        for (bst bst2 : this.muw = bstArray) {
            this.mut += bst2.eyh();
            this.muu |= bst2.eyi();
        }
    }

    @Override
    void aaa(float f, SFGUID sFGUID, String string, boolean bl) {
        int n = -1;
        for (int i = 0; i < this.muw.length; ++i) {
            if (!this.muw[i].getGUID().equals(sFGUID)) continue;
            n = i;
        }
        if (n < 0) {
            bst bst2 = new bst(sFGUID, string, 0.0f, false);
            bst[] bstArray = new bst[this.muw.length + 1];
            for (int i = 0; i < this.muw.length; ++i) {
                bstArray[i] = this.muw[i];
            }
            this.muw = bstArray;
            n = this.muw.length - 1;
            this.muw[n] = bst2;
        }
        this.mut += f;
        this.muu |= bl;
        this.muw[n].aaa(f, sFGUID, string, bl);
        this.eym();
    }

    private void eym() {
        int n = this.muw.length - 1;
        boolean bl = false;
        while (!bl) {
            bl = true;
            for (int i = 0; i < n; ++i) {
                if (!(this.muw[i].eyh() < this.muw[i + 1].eyh())) continue;
                bst bst2 = this.muw[i + 1];
                this.muw[i + 1] = this.muw[i];
                this.muw[i] = bst2;
                bl = false;
            }
            --n;
        }
    }

    public bsu eyn() {
        bst[] bstArray = new bst[this.muw.length];
        for (int i = 0; i < this.muw.length; ++i) {
            bstArray[i] = this.muw[i].eyk();
        }
        return new bsu(this.GUID, this.Name, bstArray);
    }

    @Override
    public /* synthetic */ bst eyk() {
        return this.eyn();
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.eyn();
    }
}

