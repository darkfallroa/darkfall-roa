// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;

public class jcr
implements IPersistable {
    boolean owh = false;
    List atjm = new ArrayList();
    public static final int cvfq = -1;
    public static final int cvfr = 0;
    public static final int cvfs = 1;
    public static final int cvft = 2;
    public static final int cvfu = 3;
    private static final int cvfv = 4;
    public static final IPersistor atjn = new jcs();

    public boolean isEnabled() {
        return this.owh;
    }

    public void setEnabled(boolean bl) {
        this.owh = bl;
    }

    public jcr() {
    }

    public jcr(boolean bl, List list) {
        this.owh = bl;
        this.atjm = list;
    }

    public List nsw() {
        return this.atjm;
    }

    public void adt(List list) {
        this.atjm = list;
    }

    public void aaa(jcu jcu2) {
        this.atjm.add(jcu2);
    }

    public hsc adu(List list) {
        list = jcr.ajh(list);
        for (jcu jcu2 : this.atjm) {
            list = jcu2.adv(list);
        }
        if (list.size() == 0) {
            return null;
        }
        return (hsc)list.get(0);
    }

    public boolean nsx() {
        return this.owh && this.atjm != null && this.atjm.size() > 0;
    }

    private static List ajh(List list) {
        int n;
        Object object;
        int n2 = list.size();
        int[] nArray = new int[n2];
        boolean[] blArray = new boolean[n2];
        float[] fArray = new float[n2];
        for (int i = 0; i < n2; ++i) {
            object = (hsc)list.get(i);
            n = ((hsc)object).mkj().getResourceType();
            nArray[i] = jcr.aae(SFInventoryConstants$WeaponTypes.getWeaponType(n));
            blArray[i] = SFResourceConstants.buf(n);
            afu afu2 = ((hsc)object).adb(640);
            fArray[i] = afu2 == null ? 0.0f : afu2.aom();
        }
        boolean[] blArray2 = jcr.aaa(nArray, blArray, fArray);
        object = new ArrayList(n2);
        for (n = 0; n < n2; ++n) {
            if (blArray2[n]) continue;
            object.add((hsc)list.get(n));
        }
        return object;
    }

    public static boolean[] aaa(int[] nArray, boolean[] blArray, float[] fArray) {
        int n;
        float[] fArray2 = new float[4];
        for (n = 0; n < 4; ++n) {
            fArray2[n] = -1.0f;
        }
        for (n = 0; n < nArray.length; ++n) {
            if (!blArray[n] || nArray[n] == -1) continue;
            fArray2[nArray[n]] = Math.max(fArray2[nArray[n]], fArray[n]);
        }
        boolean[] blArray2 = new boolean[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            blArray2[i] = !blArray[i] && nArray[i] != -1 && fArray[i] < fArray2[nArray[i]];
        }
        return blArray2;
    }

    private static int aae(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        if (sFInventoryConstants$WeaponTypes == null) {
            return -1;
        }
        if (SFAutoEquipConfigFactory.atjq.contains(sFInventoryConstants$WeaponTypes)) {
            return 0;
        }
        if (SFAutoEquipConfigFactory.atjo.contains(sFInventoryConstants$WeaponTypes)) {
            return 1;
        }
        if (sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.BOW) {
            return 2;
        }
        if (sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.MAGIC_STAFF) {
            return 3;
        }
        return -1;
    }
}

