// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

class ceu
implements IPersistor {
    ceu() {
    }

    public cet aaa(SFPersistence sFPersistence, cet cet2) {
        if (cet2 == null) {
            cet2 = new cet();
        }
        int n = sFPersistence.persist("ResourceType", cet2.ResourceType);
        int n2 = sFPersistence.persist("Quantity", cet2.gjm);
        int n3 = sFPersistence.persist("MaterialVariant", cet2.oru);
        int n4 = sFPersistence.persist("EnchantTypeFilter", cet2.orv);
        float f = sFPersistence.persist("MinEnchantLevel", cet2.orw);
        float f2 = sFPersistence.persist("MaxEnchantLevel", cet2.orx);
        int n5 = sFPersistence.persist("EnchantTypeFilter2", cet2.ory);
        float f3 = sFPersistence.persist("MinEnchantLevel2", cet2.orz);
        float f4 = sFPersistence.persist("MaxEnchantLevel2", cet2.osa);
        float f5 = sFPersistence.persist("MinDurabilityPercent", cet2.osb);
        float f6 = sFPersistence.persist("MaxDurabilityPercent", cet2.osc);
        boolean bl = sFPersistence.persist("AllowEquivalents", cet2.osd);
        if (sFPersistence.isReading()) {
            cet cet3 = new cet(n, n2, n3);
            cet3.orv = n4;
            cet3.orw = f;
            cet3.orx = f2;
            cet3.ory = n5;
            cet3.orz = f3;
            cet3.osa = f4;
            cet3.osb = f5;
            cet3.osc = f6;
            cet3.osd = bl;
            return cet3;
        }
        return cet2;
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (cet)iPersistable);
    }
}

