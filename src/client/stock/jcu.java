// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoCreatureAlteration;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public abstract class jcu
implements ndu {
    public abstract SFItemListSortAndFilterFactory$ItemListOperationType nte();

    public abstract List adv(List var1);

    protected float aay(hsc hsc2) {
        afu afu2 = hsc2.adb(640);
        return afu2 == null ? 0.0f : afu2.aom();
    }

    protected float aaz(hsc hsc2) {
        return SFResourceConstants.bsk(this.aba(hsc2));
    }

    protected float aac(hsc hsc2, boolean bl) {
        float f;
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(this.aba(hsc2));
        afu afu2 = hsc2.adb(624);
        float f2 = f = afu2 == null ? 0.0f : afu2.aom();
        if (sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.MAGIC_STAFF && !bl) {
            Float f3 = this.aad(hsc2, 816);
            float f4 = f3 == null ? 0.0f : f3.floatValue();
            return f4 + 250.0f * (f - 0.5f);
        }
        return f;
    }

    protected int aba(hsc hsc2) {
        return hsc2.mkj().getResourceType();
    }

    protected boolean abb(hsc hsc2) {
        return SFResourceConstants.buf(this.aba(hsc2));
    }

    protected SFInventoryConstants$WeaponTypes abc(hsc hsc2) {
        return SFInventoryConstants$WeaponTypes.getWeaponType(this.aba(hsc2));
    }

    private Float aad(hsc hsc2, int n) {
        int[] nArray;
        for (int n2 : nArray = new int[]{1600, 1584}) {
            azm azm2;
            aft aft2 = hsc2.cxr(n2);
            if (aft2 == null || (azm2 = aft2.getEnchantmentInfo()) == null || !(azm2 instanceof SFEnchantmentInfoCreatureAlteration) || ((SFEnchantmentInfoCreatureAlteration)azm2).AttributeType != n) continue;
            return Float.valueOf(aft2.aog());
        }
        return null;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return sFPersistence.isReading();
    }

    public abstract jdb aaa(SFPoint var1, jdf var2);
}

