// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class lja
extends liq {
    private Map bcfj = ner.rzk();
    private Set bcfk = ner.rzl();
    private Set bcfl = ner.rzl();
    private Set bcfm = ner.rzl();

    @Override
    public void initialize() {
        super.initialize();
    }

    public boolean aab(String string, String ... stringArray) {
        Set set2 = ner.rzl();
        for (int i = 0; i < stringArray.length; ++i) {
            set2.add(stringArray[i]);
        }
        liz liz2 = new liz(set2, string);
        this.bcfk.add(liz2);
        Iterator iterator = liz2.pzt();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            Set set3 = (Set)this.bcfj.get(string2);
            if (set3 == null) {
                set3 = ner.rzl();
                this.bcfj.put(string2, set3);
            }
            set3.add(liz2);
        }
        return true;
    }

    public final void aak(String string, int n, int n2) {
        assert (!this.bcfm.contains(string));
        this.bcfm.add(string);
        Set set2 = (Set)this.bcfj.get(string);
        if (set2 == null) {
            return;
        }
        this.pzu();
    }

    public final void aal(String string, int n, int n2) {
        assert (this.bcfm.contains(string));
        this.bcfm.remove(string);
        Set set2 = (Set)this.bcfj.get(string);
        if (set2 == null) {
            return;
        }
        this.pzu();
    }

    public final void aaa(String string, int n, int n2, float f) {
        liz liz2;
        Set set2 = (Set)this.bcfj.get(string);
        if (set2 == null) {
            return;
        }
        Set set3 = ner.rzl();
        set3.addAll(this.bcfm);
        set3.add(string);
        Set set4 = ner.rzl();
        while ((liz2 = this.abd(set3)) != null) {
            if (set3.contains(string)) continue;
            this.aaa(liz2, f);
            break;
        }
    }

    public final void aab(String string, int n, int n2, float f) {
    }

    private final void pzu() {
        Object object;
        Set set2 = ner.rzl();
        set2.addAll(this.bcfm);
        Set set3 = ner.rzl();
        while ((object = this.abd(set2)) != null) {
            set3.add(object);
        }
        object = this.bcfl.iterator();
        while (object.hasNext()) {
            liz liz2 = (liz)object.next();
            if (set3.contains(liz2)) continue;
            object.remove();
            this.aab(liz2);
        }
        for (liz liz3 : set3) {
            if (this.bcfl.contains(liz3)) continue;
            this.bcfl.add(liz3);
            this.aaa(liz3);
        }
    }

    private liz abd(Set set2) {
        int n = 0;
        liz liz2 = null;
        for (liz liz3 : this.bcfk) {
            int n2;
            if (!liz3.abb(set2) || (n2 = liz3.pzs()) <= n) continue;
            n = n2;
            liz2 = liz3;
        }
        if (liz2 == null) {
            return null;
        }
        liz2.abc(set2);
        return liz2;
    }

    private final void aaa(liz liz2) {
        this.bcev.bcen.aar(liz2.bcfi, true);
    }

    private final void aab(liz liz2) {
        this.bcev.bcen.aar(liz2.bcfi, false);
    }

    private final void aaa(liz liz2, float f) {
        this.bcev.bcen.aad(liz2.bcfi, f);
    }
}

