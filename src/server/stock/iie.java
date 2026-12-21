// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFPersistence;

public abstract class iie
extends iya {
    private final List iSQ;
    private final List iSR;
    private final hcz iSS = new gec(this);
    private int iST;

    public iie(hdu hdu2, List list) {
        super(hdu2);
        this.iSQ = list;
        this.iSR = Collections.unmodifiableList(this.iSQ);
        for (iya iya2 : this.iSQ) {
            if (iya2 == null) continue;
            this.a(true, iya2);
        }
    }

    public final List bEQ() {
        return this.iSR;
    }

    public final hdu bER() {
        return (hdu)this.bLE();
    }

    public final boolean b(iie iie2) {
        if (!this.bLE().b(iie2.bLE())) {
            return false;
        }
        if (this.iSQ.size() != iie2.iSQ.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.iSQ.size(); ++i2) {
            if (eoq.f(this.iSQ.get(i2), iie2.iSQ.get(i2))) continue;
            return false;
        }
        return true;
    }

    public final void c(iie iie2) {
        if (this.a(iie2)) {
            this.bLH();
        }
    }

    public final String CK(int n2) {
        return this.pl(n2);
    }

    public final chz CL(int n2) {
        return this.pm(n2);
    }

    @Override
    protected final boolean a(iya iya2) {
        assert (iya2 instanceof iie);
        return this.a((iie)iya2);
    }

    @Override
    protected final boolean b(iya iya2) {
        if (iya2 instanceof iie) {
            return this.b((iie)iya2);
        }
        return false;
    }

    @Override
    protected final boolean a(SFPersistence sFPersistence) {
        boolean bl2 = false;
        ++this.iST;
        for (int i2 = 0; i2 < this.iSQ.size(); ++i2) {
            bl2 |= sFPersistence.persist(this.pl(i2), (djv)this.iSQ.get(i2));
        }
        --this.iST;
        return bl2;
    }

    @Override
    protected String av() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < this.iSQ.size(); ++i2) {
            iya iya2 = (iya)this.iSQ.get(i2);
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            String string = this.pl(i2);
            stringBuilder.append(string);
            stringBuilder.append("=");
            String string2 = iya2 == null ? "null" : iya2.aqY();
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }

    protected abstract String pl(int var1);

    protected abstract chz pm(int var1);

    protected boolean a(iie iie2) {
        iya iya2;
        int n2;
        boolean bl2 = false;
        ++this.iST;
        int n3 = Math.min(this.iSQ.size(), iie2.iSQ.size());
        for (n2 = 0; n2 < n3; ++n2) {
            iya2 = (iya)iie2.iSQ.get(n2);
            bl2 |= this.a(n2, iya2);
        }
        while (n2 < this.iSQ.size()) {
            bl2 = this.CM(n3);
            ++n2;
        }
        while (n2 < iie2.iSQ.size()) {
            iya2 = (iya)iie2.iSQ.get(n2);
            bl2 = this.b(n2, iya2);
            ++n2;
        }
        --this.iST;
        return bl2;
    }

    private boolean a(int n2, iya iya2) {
        iya iya3 = (iya)this.iSQ.get(n2);
        if (iya3 != null && iya2 != null) {
            return iya3.i(iya2);
        }
        return this.c(n2, iya2);
    }

    protected final boolean b(int n2, iya iya2) {
        this.iSQ.add(n2, iya2);
        if (iya2 != null) {
            this.a(true, iya2);
        }
        return true;
    }

    protected final boolean CM(int n2) {
        iya iya2 = (iya)this.iSQ.get(n2);
        if (iya2 != null) {
            this.a(false, iya2);
        }
        this.iSQ.remove(n2);
        return true;
    }

    protected final boolean c(int n2, iya iya2) {
        iya iya3 = (iya)this.iSQ.get(n2);
        if (iya3 != null) {
            this.a(false, iya3);
        }
        this.iSQ.set(n2, iya2);
        if (iya2 != null) {
            this.a(true, iya2);
        }
        return !eoq.f(iya3, iya2);
    }

    protected final void a(boolean bl2, iya iya2) {
        iya2.gO().a(bl2, this.iSS);
    }

    static /* synthetic */ int d(iie iie2) {
        return iie2.iST;
    }
}

