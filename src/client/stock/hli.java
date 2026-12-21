// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class hli
extends lfz {
    private final ndk alrb = new hlj(this);
    private final lmr alrc;
    private final lmm alrd;
    private List alre;
    private final lgn alrf;
    private String crcl = "";
    static final /* synthetic */ boolean alrg;

    public final void coc(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim().toLowerCase();
        if (string2.equals(this.crcl)) {
            return;
        }
        this.crcl = string2;
        this.imx();
    }

    public final boolean xsg() {
        return this.crcl.length() > 0;
    }

    public hli(lmr lmr2, lmm lmm2) {
        this(lmr2, lmm2, new lgn());
    }

    private hli(lmr lmr2, lmm lmm2, lgn lgn2) {
        super(2, lgn2);
        this.alrc = lmr2;
        this.alrd = lmm2;
        this.alrf = lgn2;
        this.bat(true);
        this.imx();
    }

    public final void mai() {
        this.bat(false);
    }

    public lmi cxa(int n) {
        if (!(alrg || n >= 0 && n < this.alre.size())) {
            throw new AssertionError(n);
        }
        return (lmi)this.alre.get(n);
    }

    public boolean aaa(int n, lmi lmi2) {
        if (!alrg && !nfe.ahn(lmi2, new Integer(n))) {
            throw new AssertionError();
        }
        return false;
    }

    public String aaa(lmi lmi2, int n) {
        if (!(alrg || n >= 0 && n < 2)) {
            throw new AssertionError();
        }
        switch (n) {
            case 0: {
                nlg nlg2 = lmi2.qgv();
                nlg nlg3 = this.xsg() ? hla.aab(lmi2.bdjw) : null;
                return nlg3 == null ? nlg2.fjh() : nlg2.fjh() + "  (" + nlg3.fjh() + ")";
            }
            case 1: {
                lmn lmn2 = this.alrc.aaj(lmi2);
                nlg nlg4 = lmn2 == null ? nfb.bqdr : lmn2.qgx();
                return nlg4.fjh();
            }
        }
        if (!alrg) {
            throw new AssertionError(n);
        }
        return null;
    }

    void imx() {
        if (!this.xsg()) {
            this.alre = new ArrayList(this.alrc.aaa(this.alrd));
        } else {
            this.alre = new ArrayList();
            for (lmi lmi2 : this.alrc.aaa((lmm)null)) {
                if (hla.aab(lmi2.bdjw) == null || !lmi2.qgv().fjh().toLowerCase().contains(this.crcl) && !this.aaa(lmi2, 1).toLowerCase().contains(this.crcl)) continue;
                this.alre.add(lmi2);
            }
        }
        Collections.sort(this.alre);
        this.alrf.diz(this.alre.size());
        this.bbvo.say();
    }

    private void bat(boolean bl) {
        this.alrc.sqw().aaa(bl, this.alrb);
    }

    @Override
    public /* synthetic */ boolean aae(int n, Object object) {
        return this.aaa(n, (lmi)object);
    }

    @Override
    public /* synthetic */ Object cxb(int n) {
        return this.cxa(n);
    }

    static {
        alrg = !hla.class.desiredAssertionStatus();
    }
}

