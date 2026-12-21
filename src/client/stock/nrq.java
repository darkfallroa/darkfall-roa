// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFPersistence;

public abstract class nrq
extends now {
    private final List bvjt;
    private final List bvju;
    private final ndk bvjv = new nrr(this);
    int bvjw;

    public nrq(nrs nrs2, List list) {
        super(nrs2);
        this.bvjt = list;
        this.bvju = Collections.unmodifiableList(this.bvjt);
        for (now now2 : this.bvjt) {
            if (now2 == null) continue;
            this.aaa(true, now2);
        }
    }

    public final List suc() {
        return this.bvju;
    }

    public final nrs sud() {
        return (nrs)this.sqv();
    }

    public final boolean aab(nrq nrq2) {
        if (!this.sqv().aab(nrq2.sqv())) {
            return false;
        }
        if (this.bvjt.size() != nrq2.bvjt.size()) {
            return false;
        }
        for (int i = 0; i < this.bvjt.size(); ++i) {
            if (nle.aaj(this.bvjt.get(i), nrq2.bvjt.get(i))) continue;
            return false;
        }
        return true;
    }

    public final void aac(nrq nrq2) {
        if (this.aaa(nrq2)) {
            this.srb();
        }
    }

    public final String eam(int n) {
        return this.dzu(n);
    }

    public final nov ean(int n) {
        return this.dzv(n);
    }

    @Override
    protected final boolean aae(now now2) {
        assert (now2 instanceof nrq);
        return this.aaa((nrq)now2);
    }

    @Override
    protected final boolean aaf(now now2) {
        if (now2 instanceof nrq) {
            return this.aab((nrq)now2);
        }
        return false;
    }

    @Override
    protected final boolean aac(SFPersistence sFPersistence) {
        boolean bl = false;
        ++this.bvjw;
        for (int i = 0; i < this.bvjt.size(); ++i) {
            bl |= sFPersistence.persist(this.dzu(i), (ndu)this.bvjt.get(i));
        }
        --this.bvjw;
        return bl;
    }

    @Override
    protected String qha() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.bvjt.size(); ++i) {
            now now2 = (now)this.bvjt.get(i);
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            String string = this.dzu(i);
            stringBuilder.append(string);
            stringBuilder.append("=");
            String string2 = now2 == null ? "null" : now2.sqy();
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }

    protected abstract String dzu(int var1);

    protected abstract nov dzv(int var1);

    public boolean aaa(nrq nrq2) {
        now now2;
        int n;
        boolean bl = false;
        ++this.bvjw;
        int n2 = Math.min(this.bvjt.size(), nrq2.bvjt.size());
        for (n = 0; n < n2; ++n) {
            now2 = (now)nrq2.bvjt.get(n);
            bl |= this.aab(n, now2);
        }
        while (n < this.bvjt.size()) {
            bl = this.eao(n2);
            ++n;
        }
        while (n < nrq2.bvjt.size()) {
            now2 = (now)nrq2.bvjt.get(n);
            bl = this.aac(n, now2);
            ++n;
        }
        --this.bvjw;
        return bl;
    }

    private boolean aab(int n, now now2) {
        now now3 = (now)this.bvjt.get(n);
        if (now3 != null && now2 != null) {
            return now3.aai(now2);
        }
        return this.aad(n, now2);
    }

    protected final boolean aac(int n, now now2) {
        this.bvjt.add(n, now2);
        if (now2 != null) {
            this.aaa(true, now2);
        }
        return true;
    }

    protected final boolean eao(int n) {
        now now2 = (now)this.bvjt.get(n);
        if (now2 != null) {
            this.aaa(false, now2);
        }
        this.bvjt.remove(n);
        return true;
    }

    protected final boolean aad(int n, now now2) {
        now now3 = (now)this.bvjt.get(n);
        if (now3 != null) {
            this.aaa(false, now3);
        }
        this.bvjt.set(n, now2);
        if (now2 != null) {
            this.aaa(true, now2);
        }
        return !nle.aaj(now3, now2);
    }

    protected final void aaa(boolean bl, now now2) {
        now2.sqw().aaa(bl, this.bvjv);
    }
}

