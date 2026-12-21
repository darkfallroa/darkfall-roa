// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFPersistence;

public class lzf
extends iya {
    private final Map lCF = new HashMap();
    private final Map lCG = new HashMap();

    public lzf(cxs cxs2) {
        super(cxs2);
        this.csy();
    }

    public lzf(lzf lzf2) {
        this(lzf2.csw());
        this.b(lzf2);
    }

    public final cxs csw() {
        return (cxs)this.bLE();
    }

    public final bet b(lmh lmh2) {
        assert (lmh2 != null);
        return (bet)this.lCF.get(lmh2);
    }

    public final lmh e(bet bet2) {
        assert (bet2 != null);
        assert (this.lCG.containsKey(bet2)) : bet2;
        return (lmh)this.lCG.get(bet2);
    }

    public final void a(bet bet2, lmh lmh2) {
        if (this.b(bet2, lmh2)) {
            this.bLH();
        }
    }

    public final void f(bet bet2) {
        assert (!this.lCG.containsKey(bet2));
        this.lCG.put(bet2, null);
        this.bLH();
    }

    public final void g(bet bet2) {
        assert (this.lCG.containsKey(bet2));
        this.lCG.remove(bet2);
        this.bLH();
    }

    public final boolean a(lzf lzf2) {
        if (!this.csw().b(lzf2.csw())) {
            return false;
        }
        if (!((Object)this.lCG.keySet()).equals(lzf2.lCG.keySet())) {
            return false;
        }
        for (bet bet2 : this.lCG.keySet()) {
            if (eoq.f(this.lCG.get(bet2), lzf2.lCG.get(bet2))) continue;
            return false;
        }
        return true;
    }

    public final void b(lzf lzf2) {
        if (this.c(lzf2)) {
            this.bLH();
        }
    }

    public final bet sq(String string) {
        for (bet bet2 : this.lCG.keySet()) {
            if (!bet2.Name.equals(string)) continue;
            return bet2;
        }
        return null;
    }

    @Override
    protected boolean a(iya iya2) {
        assert (iya2 instanceof lzf);
        return this.c((lzf)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        assert (iya2 instanceof lzf);
        return this.a((lzf)iya2);
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        boolean bl2 = false;
        boolean bl3 = false;
        if (sFPersistence.isReading()) {
            this.lCG.clear();
            this.lCF.clear();
            this.csy();
        }
        int n2 = this.lCG.size();
        n2 = sFPersistence.persist("Count", n2);
        if (sFPersistence.isReading()) {
            Object object;
            for (int i2 = 0; i2 < n2; ++i2) {
                lmh lmh2;
                String string;
                object = sFPersistence.newScope("binding" + i2);
                String string2 = ((SFPersistence)object).persist("Name", "");
                if (string2.length() == 0) continue;
                if (string2.equalsIgnoreCase("screenshot")) {
                    bl3 = true;
                    continue;
                }
                bet bet2 = this.sq(string2);
                if (bet2 == null) {
                    bet2 = new fbs(string2);
                }
                if ((string = ((SFPersistence)object).persist("Binding", "")).length() == 0) {
                    lmh2 = null;
                } else {
                    try {
                        lmh2 = lmh.a(string, this.csw().egg);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        lmh2 = null;
                    }
                }
                bl2 |= this.b(bet2, lmh2);
            }
            if (bl3) {
                try {
                    bet bet3 = this.sq("a_Screenshot");
                    object = lmh.a("LEFT_ALT+S", this.csw().egg);
                    bl2 |= this.b(bet3, (lmh)object);
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
        } else {
            assert (sFPersistence.isWriting());
            int n3 = 0;
            for (bet bet4 : this.lCG.keySet()) {
                SFPersistence sFPersistence2 = sFPersistence.newScope("binding" + n3);
                lmh lmh3 = (lmh)this.lCG.get(bet4);
                sFPersistence2.persist("Name", bet4.Name);
                sFPersistence2.persist("Binding", lmh3 == null ? "" : lmh3.aqY());
                ++n3;
            }
        }
        return bl2;
    }

    @Override
    protected String av() {
        return "";
    }

    private boolean b(bet bet2, lmh lmh2) {
        Object object;
        assert (bet2 != null);
        boolean bl2 = false;
        if (lmh2 != null) {
            object = (bet)this.lCF.get(lmh2);
            if (bet2 == object) {
                return false;
            }
            if (object != null) {
                assert (this.lCF.get(lmh2) == object);
                this.lCF.remove(lmh2);
                this.lCG.put(object, null);
                bl2 = true;
            }
        }
        if ((object = (lmh)this.lCG.get(bet2)) != null) {
            assert (this.lCF.get(object) == bet2);
            this.lCF.remove(object);
            this.lCG.put(bet2, null);
            bl2 = true;
        }
        if (lmh2 != null) {
            this.lCF.put(lmh2, bet2);
            this.lCG.put(bet2, lmh2);
            bl2 = true;
        }
        return bl2;
    }

    private boolean c(lzf lzf2) {
        assert (this.bLE().b(lzf2.bLE()));
        if (this.a(lzf2)) {
            return false;
        }
        this.lCF.clear();
        this.lCF.putAll(lzf2.lCF);
        this.lCG.clear();
        this.lCG.putAll(lzf2.lCG);
        return true;
    }

    private void csx() {
        assert (false);
        int n2 = 0;
        for (bet bet2 : this.csw().egh) {
            assert (this.lCG.containsKey(bet2));
            lmh lmh2 = (lmh)this.lCG.get(bet2);
            if (lmh2 == null) {
                assert (!this.lCF.containsKey(lmh2));
                continue;
            }
            assert (this.lCF.get(lmh2) == bet2);
            ++n2;
        }
    }

    private void csy() {
        assert (this.lCG.size() == 0);
        assert (this.lCF.size() == 0);
        cxs cxs2 = this.csw();
        for (Object object : cxs2.egh) {
            assert (object != null);
            assert (!this.lCG.containsKey(object));
            this.lCG.put(object, null);
            assert (this.lCG.containsKey(object));
        }
        jav jav2 = cxs2.egg;
        for (bet bet2 : cxs2.egh) {
            lmh lmh2;
            if (bet2.cnP == null || bet2.cnP.length() == 0) continue;
            try {
                lmh2 = lmh.a(bet2.cnP, jav2);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                continue;
            }
            this.a(bet2, lmh2);
        }
    }

    public Collection a(gq gq2) {
        if (gq2 == null) {
            return this.lCG.keySet();
        }
        ArrayList<bet> arrayList = new ArrayList<bet>();
        for (bet bet2 : this.lCG.keySet()) {
            if (bet2.cnO != gq2) continue;
            arrayList.add(bet2);
        }
        return Collections.unmodifiableCollection(arrayList);
    }
}

