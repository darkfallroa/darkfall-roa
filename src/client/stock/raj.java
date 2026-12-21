// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashSet;
import java.util.Set;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class raj
implements ndu {
    private static final String ckpw = "tracked_quests.xml";
    public static final int ckpx = 4;
    private boolean jcl = false;
    private final Set ckpy = new LinkedHashSet();
    private final Set ckpz = new LinkedHashSet();
    private final nfo ckqa = new nfo();

    public final boolean ere(int n) {
        this.vwl();
        return this.ckpy.contains(n);
    }

    public final boolean erf(int n) {
        this.vwl();
        return this.ckpy.contains(n);
    }

    public final boolean wbd() {
        this.vwl();
        return this.ckpy.size() >= 4;
    }

    public final int wbe() {
        this.vwl();
        return this.ckpy.size();
    }

    public final boolean erg(int n) {
        this.vwl();
        if (this.ckpy.contains(n)) {
            return true;
        }
        if (this.ckpy.size() >= 4) {
            return false;
        }
        this.ckpy.add(n);
        this.ckpz.add(n);
        this.hkh();
        this.ckqa.say();
        return true;
    }

    public final void aac(int[] nArray, boolean bl) {
        int n;
        this.vwl();
        if (nArray == null) {
            return;
        }
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
        for (n = 0; n < nArray.length; ++n) {
            linkedHashSet.add(nArray[n]);
        }
        n = 0;
        if (bl) {
            n = this.ckpy.retainAll(linkedHashSet) ? 1 : 0;
            this.ckpz.retainAll(linkedHashSet);
        }
        for (int i = 0; i < nArray.length; ++i) {
            Integer n2 = nArray[i];
            if (!this.ckpz.add(n2) || this.ckpy.size() >= 4 || !this.ckpy.add(n2)) continue;
            n = 1;
        }
        if (n != 0) {
            this.hkh();
            this.ckqa.say();
        }
    }

    public final void erh(int n) {
        this.vwl();
        if (this.ckpy.remove(n)) {
            this.hkh();
            this.ckqa.say();
        }
    }

    public final Integer[] wbf() {
        this.vwl();
        return this.ckpy.toArray(new Integer[0]);
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, ckpw, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, ckpw, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    public final ndi wbg() {
        return this.ckqa;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        int n;
        if (sFPersistence.isReading()) {
            this.ckpy.clear();
            this.ckpz.clear();
        }
        int n2 = this.ckpy.size();
        n2 = sFPersistence.persist("Length", n2);
        Integer[] integerArray = sFPersistence.isReading() ? null : this.wbf();
        for (n = 0; n < n2; ++n) {
            int n3 = sFPersistence.isReading() ? 0 : integerArray[n];
            n3 = sFPersistence.persist("Item" + n, n3);
            if (!sFPersistence.isReading()) continue;
            this.ckpy.add(n3);
        }
        n = this.ckpz.size();
        n = sFPersistence.persist("KnownLength", n);
        Integer[] integerArray2 = sFPersistence.isReading() ? null : this.ckpz.toArray(new Integer[0]);
        for (int i = 0; i < n; ++i) {
            int n4 = sFPersistence.isReading() ? 0 : integerArray2[i];
            n4 = sFPersistence.persist("Known" + i, n4);
            if (!sFPersistence.isReading()) continue;
            this.ckpz.add(n4);
        }
        if (sFPersistence.isReading()) {
            this.ckpz.addAll(this.ckpy);
        }
        if (sFPersistence.isReading() && n2 > 0) {
            this.ckqa.say();
        }
        return sFPersistence.isReading();
    }
}

