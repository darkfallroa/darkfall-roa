// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashSet;
import java.util.Set;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class qif
implements ndu {
    private static final String cjyi = "tracked_skills.xml";
    private boolean jcl = false;
    private final Set cezj = new LinkedHashSet();
    private final nfo cezk = new nfo();

    public final boolean ejb(int n) {
        this.vwl();
        return this.cezj.contains(n);
    }

    public final void ejc(int n) {
        this.vwl();
        if (this.cezj.add(n)) {
            this.hkh();
            this.cezk.say();
        }
    }

    public final void ejd(int n) {
        this.vwl();
        if (this.cezj.remove(n)) {
            this.hkh();
            this.cezk.say();
        }
    }

    public final Integer[] uxr() {
        this.vwl();
        return this.cezj.toArray(new Integer[0]);
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, cjyi, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, cjyi, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    public final ndi uxs() {
        return this.cezk;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            this.cezj.clear();
        }
        int n = this.cezj.size();
        n = sFPersistence.persist("Length", n);
        Integer[] integerArray = sFPersistence.isReading() ? null : this.uxr();
        for (int i = 0; i < n; ++i) {
            int n2 = sFPersistence.isReading() ? 0 : integerArray[i];
            n2 = sFPersistence.persist("Item" + i, n2);
            if (!sFPersistence.isReading()) continue;
            this.cezj.add(n2);
        }
        if (sFPersistence.isReading() && n > 0) {
            this.cezk.say();
        }
        return sFPersistence.isReading();
    }
}

