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

public class lmr
extends now {
    private final Map bdkr = new HashMap();
    private final Map bdks = new HashMap();

    public lmr(lms lms2) {
        super(lms2);
        this.qhc();
    }

    public lmr(lmr lmr2) {
        this(lmr2.qgz());
        this.aab(lmr2);
    }

    public final lms qgz() {
        return (lms)this.sqv();
    }

    public final lmi aac(lmn lmn2) {
        assert (lmn2 != null);
        return (lmi)this.bdkr.get(lmn2);
    }

    public final lmn aaj(lmi lmi2) {
        assert (lmi2 != null);
        assert (this.bdks.containsKey(lmi2)) : lmi2;
        return (lmn)this.bdks.get(lmi2);
    }

    public final void aaa(lmi lmi2, lmn lmn2) {
        if (this.aab(lmi2, lmn2)) {
            this.srb();
        }
    }

    public final void aak(lmi lmi2) {
        assert (!this.bdks.containsKey(lmi2));
        this.bdks.put(lmi2, null);
        this.srb();
    }

    public final void aal(lmi lmi2) {
        assert (this.bdks.containsKey(lmi2));
        this.bdks.remove(lmi2);
        this.srb();
    }

    public final boolean aaa(lmr lmr2) {
        if (!this.qgz().aab(lmr2.qgz())) {
            return false;
        }
        if (!this.bdks.keySet().equals(lmr2.bdks.keySet())) {
            return false;
        }
        for (lmi lmi2 : this.bdks.keySet()) {
            if (nle.aaj(this.bdks.get(lmi2), lmr2.bdks.get(lmi2))) continue;
            return false;
        }
        return true;
    }

    public final void aab(lmr lmr2) {
        if (this.aac(lmr2)) {
            this.srb();
        }
    }

    public final lmi beo(String string) {
        for (lmi lmi2 : this.bdks.keySet()) {
            if (!lmi2.bdjx.equals(string)) continue;
            return lmi2;
        }
        return null;
    }

    @Override
    protected boolean aae(now now2) {
        assert (now2 instanceof lmr);
        return this.aac((lmr)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        assert (now2 instanceof lmr);
        return this.aaa((lmr)now2);
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = false;
        boolean bl2 = false;
        if (sFPersistence.isReading()) {
            this.bdks.clear();
            this.bdkr.clear();
            this.qhc();
        }
        int n = this.bdks.size();
        n = sFPersistence.persist("Count", n);
        if (sFPersistence.isReading()) {
            Object object;
            for (int i = 0; i < n; ++i) {
                lmn lmn2;
                String string;
                object = sFPersistence.newScope("binding" + i);
                String string2 = ((SFPersistence)object).persist("Name", "");
                if (string2.length() == 0) continue;
                if (string2.equalsIgnoreCase("screenshot")) {
                    bl2 = true;
                    continue;
                }
                lmi lmi2 = this.beo(string2);
                if (lmi2 == null) {
                    if (lll.chp(string2)) continue;
                    lmi2 = new lmj(string2);
                }
                if ((string = lmr.agd(string2, ((SFPersistence)object).persist("Binding", ""))).length() == 0) {
                    lmn2 = null;
                } else {
                    try {
                        lmn2 = lmn.aaa(string, this.qgz().bdku);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        lmn2 = null;
                    }
                }
                bl |= this.aab(lmi2, lmn2);
            }
            if (bl2) {
                try {
                    lmi lmi3 = this.beo("a_Screenshot");
                    object = lmn.aaa("SYSRQ", this.qgz().bdku);
                    bl |= this.aab(lmi3, (lmn)object);
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
        } else {
            assert (sFPersistence.isWriting());
            int n2 = 0;
            for (lmi lmi4 : this.bdks.keySet()) {
                SFPersistence sFPersistence2 = sFPersistence.newScope("binding" + n2);
                lmn lmn3 = (lmn)this.bdks.get(lmi4);
                sFPersistence2.persist("Name", lmi4.bdjx);
                sFPersistence2.persist("Binding", lmn3 == null ? "" : lmn3.qgy());
                ++n2;
            }
        }
        return bl;
    }

    @Override
    protected String qha() {
        return "";
    }

    private boolean aab(lmi lmi2, lmn lmn2) {
        Object object;
        assert (lmi2 != null);
        boolean bl = false;
        if (lmn2 != null) {
            object = (lmi)this.bdkr.get(lmn2);
            if (lmi2 == object) {
                return false;
            }
            if (object != null) {
                assert (this.bdkr.get(lmn2) == object);
                this.bdkr.remove(lmn2);
                this.bdks.put(object, null);
                bl = true;
            }
        }
        if ((object = (lmn)this.bdks.get(lmi2)) != null) {
            assert (this.bdkr.get(object) == lmi2);
            this.bdkr.remove(object);
            this.bdks.put(lmi2, null);
            bl = true;
        }
        if (lmn2 != null) {
            this.bdkr.put(lmn2, lmi2);
            this.bdks.put(lmi2, lmn2);
            bl = true;
        }
        return bl;
    }

    private boolean aac(lmr lmr2) {
        assert (this.sqv().aab(lmr2.sqv()));
        if (this.aaa(lmr2)) {
            return false;
        }
        this.bdkr.clear();
        this.bdkr.putAll(lmr2.bdkr);
        this.bdks.clear();
        this.bdks.putAll(lmr2.bdks);
        return true;
    }

    private void qhb() {
        assert (false);
        int n = 0;
        for (lmi lmi2 : this.qgz().bdkv) {
            assert (this.bdks.containsKey(lmi2));
            lmn lmn2 = (lmn)this.bdks.get(lmi2);
            if (lmn2 == null) {
                assert (!this.bdkr.containsKey(lmn2));
                continue;
            }
            assert (this.bdkr.get(lmn2) == lmi2);
            ++n;
        }
    }

    private static String agd(String string, String string2) {
        if ("a_Screenshot".equals(string) && "LEFT_ALT+S".equals(string2)) {
            return "SYSRQ";
        }
        if ("a_Select_Default_Skill".equals(string) && "LEFT_ALT+D".equals(string2)) {
            return "";
        }
        return string2;
    }

    private void qhc() {
        assert (this.bdks.size() == 0);
        assert (this.bdkr.size() == 0);
        lms lms2 = this.qgz();
        for (Object object : lms2.bdkv) {
            assert (object != null);
            assert (!this.bdks.containsKey(object));
            this.bdks.put(object, null);
            assert (this.bdks.containsKey(object));
        }
        lnd lnd2 = lms2.bdku;
        for (lmi lmi2 : lms2.bdkv) {
            lmn lmn2;
            if (lmi2.bdjy == null || lmi2.bdjy.length() == 0) continue;
            try {
                lmn2 = lmn.aaa(lmi2.bdjy, lnd2);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                continue;
            }
            this.aaa(lmi2, lmn2);
        }
    }

    public Collection aaa(lmm lmm2) {
        if (lmm2 == null) {
            return this.bdks.keySet();
        }
        ArrayList<lmi> arrayList = new ArrayList<lmi>();
        for (lmi lmi2 : this.bdks.keySet()) {
            if (lmi2.bdjw != lmm2) continue;
            arrayList.add(lmi2);
        }
        return Collections.unmodifiableCollection(arrayList);
    }
}

