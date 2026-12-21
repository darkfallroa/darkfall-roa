// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

class ces
implements IPersistor {
    ces() {
    }

    public cer aaa(SFPersistence sFPersistence, cer cer2) {
        if (cer2 == null) {
            cer2 = new cer();
        }
        boolean bl = sFPersistence.persist("DowngradeResources", cer2.orp);
        boolean bl2 = sFPersistence.persist("UseAnyFoodType", cer2.orq);
        boolean bl3 = sFPersistence.persist("KeepAspectedItems", cer2.orr);
        boolean bl4 = sFPersistence.persist("KeepPoisonedWeapons", cer2.ors);
        int n = sFPersistence.persist("EntryCount", cer2.oro.length);
        SFPersistence sFPersistence2 = sFPersistence.newScope("Entries");
        ArrayList<cet> arrayList = sFPersistence.isReading() ? new ArrayList<cet>() : null;
        for (int i = 0; i < n; ++i) {
            String string = String.format("Entry%d", i);
            if (sFPersistence.isReading()) {
                cet cet2 = (cet)sFPersistence2.persist(string, null, cet.ose);
                arrayList.add(cet2);
                continue;
            }
            sFPersistence2.persist(string, cer2.oro[i], cet.ose);
        }
        if (sFPersistence.isReading()) {
            return new cer(arrayList.toArray(new cet[arrayList.size()]), bl, bl2, bl3, bl4);
        }
        return cer2;
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (cer)iPersistable);
    }
}

