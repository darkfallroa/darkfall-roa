// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;

final class ids
implements jzy {
    public final SFGuiDarkfall aptg;
    public final hkh apth;
    static final /* synthetic */ boolean apti;

    public ids(SFGuiDarkfall sFGuiDarkfall, hkh hkh2) {
        this.aptg = sFGuiDarkfall;
        this.apth = hkh2;
    }

    @Override
    public String getName() {
        int n = (int)this.apth.almk.mjl();
        nlg nlg2 = nfb.brdt.aad(this.apth.almk.miq(), new nli(n));
        return nlg2.fjh();
    }

    @Override
    public nkh fja() {
        return this.apth.almk.fja();
    }

    @Override
    public void adk(List list) {
        this.aptg.aaa(null, this.apth.almk, list);
    }

    public boolean aaa(ids ids2) {
        return this.apth.aaa(ids2.apth);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof ids) {
            return this.aaa((ids)object);
        }
        if (!apti) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.apth.hashCode();
    }

    static {
        apti = !idl.class.desiredAssertionStatus();
    }
}

