// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import spenefett.gui.darkfall.SFGuiItemClass$Kind;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public abstract class SFGuiItemClass
implements IPersistable {
    protected static final hhq aocd = hhq.akxy;
    public static final IPersistor aoce = new hrw();
    public int Type;

    public static int aaa(int n, SFGuiItemClass$Kind sFGuiItemClass$Kind) {
        assert (n != -1);
        int n2 = n;
        if (sFGuiItemClass$Kind == SFGuiItemClass$Kind.Skill) {
            n2 = -(n2 + 1);
        }
        return n2;
    }

    public static int cxg(int n) {
        assert (n != -1);
        int n2 = n;
        if (n2 < -1) {
            n2 = -n2 - 1;
        }
        return n2;
    }

    public static SFGuiItemClass$Kind cxh(int n) {
        assert (n != -1);
        if (n < -1) {
            return SFGuiItemClass$Kind.Skill;
        }
        return SFGuiItemClass$Kind.Resource;
    }

    public static int aaa(SFGuiItemClass sFGuiItemClass) {
        if (sFGuiItemClass == null) {
            return -1;
        }
        SFGuiItemClass$Kind sFGuiItemClass$Kind = sFGuiItemClass instanceof hry ? SFGuiItemClass$Kind.Resource : SFGuiItemClass$Kind.Skill;
        return SFGuiItemClass.aaa(sFGuiItemClass.Type, sFGuiItemClass$Kind);
    }

    public static SFGuiItemClass cxi(int n) {
        assert (n != -1);
        int n2 = SFGuiItemClass.cxg(n);
        SFGuiItemClass$Kind sFGuiItemClass$Kind = SFGuiItemClass.cxh(n);
        return SFGuiItemClass.aab(n2, sFGuiItemClass$Kind);
    }

    public static SFGuiItemClass aab(int n, SFGuiItemClass$Kind sFGuiItemClass$Kind) {
        switch (sFGuiItemClass$Kind.ordinal()) {
            case 0: {
                assert (SFGamelogicInfo.sbz().dxh(n));
                return new hsa(n);
            }
            case 1: {
                assert (SFGamelogicInfo.sby().dxh(n));
                return new hry(n);
            }
        }
        assert (false);
        return null;
    }

    public SFGuiItemClass(int n) {
        assert (n != -1);
        assert (this.mix().dxj(n) != null);
        this.Type = n;
    }

    public SFGuiItemClass(int n, boolean bl) {
        assert (nfe.bpc(bl));
        this.Type = n;
    }

    public abstract SFGuiItemClass$Kind min();

    public final SFGuiItemClass mio() {
        ngx ngx2 = this.miy();
        if (ngx2 == null) {
            return null;
        }
        ngx2 = this.mix().aai(ngx2);
        if (ngx2 == null) {
            return null;
        }
        int n = ngx2.getType();
        return this.cxj(n);
    }

    public final boolean aab(SFGuiItemClass sFGuiItemClass) {
        return this.mix().aak(this.Type, sFGuiItemClass.Type, true);
    }

    public final boolean aac(hrv hrv2) {
        return this.aab(hrv2.aobs);
    }

    public final String mip() {
        ngx ngx2 = this.miy();
        if (ngx2 == null) {
            return "";
        }
        String string = ngx2.getName();
        if (string == null) {
            return "";
        }
        return string;
    }

    public final nlg miq() {
        return this.mil();
    }

    public final nlg mir() {
        ngx ngx2 = this.miy();
        if (ngx2 == null) {
            return nly.bube;
        }
        nlg nlg2 = ngx2.getDescriptionUtterance();
        if (nlg2 == null) {
            return nly.bube;
        }
        return nlg2;
    }

    public final boolean aac(SFGuiItemClass sFGuiItemClass) {
        return this.Type == sFGuiItemClass.Type;
    }

    public abstract nkh fja();

    public abstract nkh mis();

    public final nkh mit() {
        SFGuiItemClass sFGuiItemClass = this;
        do {
            nkh nkh2;
            if ((nkh2 = sFGuiItemClass.mis()) == null) continue;
            return nkh2;
        } while ((sFGuiItemClass = sFGuiItemClass.mio()) != null);
        return null;
    }

    public abstract boolean ftt();

    public abstract nei ftv();

    public abstract SFRectangle ftw();

    public abstract SFRectangle miu();

    public final boolean aai(SFPoint sFPoint) {
        return this.aga(sFPoint.X, sFPoint.Y);
    }

    public abstract boolean aga(int var1, int var2);

    public abstract hrv aaa(SFStore var1, SFGUID var2);

    public final SFGuiItemClass miv() {
        ngx ngx2 = this.miy();
        if (ngx2 == null) {
            return null;
        }
        ngx ngx3 = this.mix().aag(ngx2);
        if (ngx3 == null) {
            return null;
        }
        return this.cxj(ngx3.getType());
    }

    public final SFGuiItemClass miw() {
        ngx ngx2 = this.miy();
        if (ngx2 == null) {
            return null;
        }
        ngx ngx3 = this.mix().aah(ngx2);
        if (ngx3 == null) {
            return null;
        }
        return this.cxj(ngx3.getType());
    }

    public boolean equals(Object object) {
        if (object instanceof SFGuiItemClass) {
            return this.aac((SFGuiItemClass)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.Type;
    }

    public String toString() {
        return null;
    }

    protected abstract SFGuiItemClass cxj(int var1);

    protected abstract SFListItemTree mix();

    public nlg mil() {
        ngx ngx2 = this.miy();
        if (ngx2 == null) {
            return nly.bube;
        }
        String string = ngx2.getDisplayName();
        if (string != null) {
            nly nly2 = new nly(string);
            return nly2;
        }
        nlg nlg2 = ngx2.getNameUtterance();
        if (nlg2 == null) {
            return nly.bube;
        }
        return nlg2;
    }

    private ngx miy() {
        ngx ngx2 = this.mix().dxj(this.Type);
        if (ngx2 == null) {
            // empty if block
        }
        return ngx2;
    }
}

