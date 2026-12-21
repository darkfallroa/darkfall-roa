// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class afz
extends afs {
    private List cxw = null;
    private boolean cxx = false;
    private boolean cxu = true;
    private SFGUID cxy = null;
    private int cxz = 0;

    public final boolean apc() {
        return this.cxu;
    }

    public final void ace(boolean bl) {
        if (this.cxu == bl) {
            return;
        }
        if (!bl || this.cap == null) {
            this.cxu = bl;
            return;
        }
        assert (bl);
        this.apj();
        this.cxu = true;
        this.cap.aaa(this, this.aoa());
    }

    public SFGUID apd() {
        return this.cxy;
    }

    public void abl(SFGUID sFGUID) {
        this.cxy = sFGUID;
    }

    public int ape() {
        return this.cxz;
    }

    public void aeu(int n) {
        this.cxz = n;
    }

    @Override
    public final afm anj() {
        afz afz2 = new afz();
        this.aaa(afz2);
        return afz2;
    }

    @Override
    public final boolean aoa() {
        if (this.cxw != null) {
            return this.cxx;
        }
        return this.cxf;
    }

    public final boolean apf() {
        return this.cxf;
    }

    public final void apg() {
        this.cxx = this.cxf;
    }

    @Override
    public final void acc(boolean bl) {
        if (this.cxf == bl) {
            return;
        }
        if (this.cap == null) {
            this.cxf = bl;
            return;
        }
        boolean bl2 = this.cxf;
        this.cxf = bl;
        if (this.cxw == null && this.cxu) {
            this.cap.aaa(this, bl2);
        }
    }

    public final void aab(azy azy2) {
        assert (this.cap != null);
        if (azy2 == null) {
            nhv.aav(5, "SFModifiableBooleanAttribute", "addModifier() Modifier is null for attribute '" + this.anh() + "'");
            return;
        }
        assert (azy2.cif() == this.Type);
        if (this.cxw == null) {
            this.cxw = ner.dwb(1);
        }
        this.cxw.add(azy2);
        if (this.Type == 1376) {
            this.cxy = null;
            this.cxz = 0;
        }
        this.apj();
    }

    public final azy abm(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFModifiableBooleanAttribute", "getModifier() ModifierGUID is null for attribute '" + this.anh() + "'");
            return null;
        }
        if (this.cxw != null) {
            int n = this.cxw.size();
            for (int i = 0; i < n; ++i) {
                azy azy2 = (azy)this.cxw.get(i);
                if (!azy2.cik().equals(sFGUID)) continue;
                return (azy)this.cxw.get(i);
            }
        }
        return null;
    }

    public final List aph() {
        return this.cxw;
    }

    public final azy abn(SFGUID sFGUID) {
        assert (this.cap != null);
        if (sFGUID == null) {
            nhv.aav(5, "SFModifiableBooleanAttribute", "removeModifier() ModifierGUID is null for attribute '" + this.anh() + "'");
            return null;
        }
        azy azy2 = null;
        if (this.cxw != null) {
            int n = this.cxw.size();
            for (int i = 0; i < n; ++i) {
                azy2 = (azy)this.cxw.get(i);
                if (!azy2.cik().equals(sFGUID)) continue;
                this.cxw.remove(i);
                this.apj();
                break;
            }
            if (this.cxw.isEmpty()) {
                this.cxw = null;
            }
        }
        if (azy2 == null) {
            nhv.aav(5, "SFModifiableBooleanAttribute", "removeModifier() Could not find modifier " + String.valueOf(sFGUID));
        }
        return azy2;
    }

    private boolean api() {
        if (this.cxw == null) {
            return false;
        }
        int n = 0;
        int n2 = this.cxw.size();
        for (int i = 0; i < n2; ++i) {
            azy azy2 = (azy)this.cxw.get(i);
            if (azy2.cig()) {
                ++n;
                continue;
            }
            --n;
        }
        if (n > 0) {
            return true;
        }
        if (n < 0) {
            return false;
        }
        return this.cxf;
    }

    private void apj() {
        boolean bl = this.api();
        if (bl == this.cxx) {
            return;
        }
        boolean bl2 = this.cxx;
        this.cxx = bl;
        if (this.cxu) {
            this.cap.aaa(this, bl2);
        }
    }
}

