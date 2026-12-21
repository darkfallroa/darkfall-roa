// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

public class hrw
implements IPersistor {
    static final /* synthetic */ boolean aocg;

    public SFGuiItemClass aaa(SFPersistence sFPersistence, SFGuiItemClass sFGuiItemClass) {
        int n;
        int n2 = SFGuiItemClass.aaa(sFGuiItemClass);
        if (n2 == (n = sFPersistence.persist("Type", n2))) {
            return sFGuiItemClass;
        }
        n2 = n;
        if (n2 == -1) {
            return null;
        }
        if (!aocg && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return SFGuiItemClass.cxi(n2);
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (SFGuiItemClass)iPersistable);
    }

    static {
        aocg = !SFGuiItemClass.class.desiredAssertionStatus();
    }
}

