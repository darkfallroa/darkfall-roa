// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;

public class ruv
implements ndu {
    private static final String crum = "nodrop_drawer.xml";
    private static final String crun = ",";
    private static final String cruo = ":";
    private static final int crup = 2000;
    private static final String cruq = "-";
    public static final ruv crur = new ruv();
    private final LinkedHashMap crus = new LinkedHashMap();
    private boolean crut = false;
    private boolean jcl = false;

    private ruv() {
    }

    public final boolean aby(hsc hsc2) {
        if (!SFComponentInventory.acc(hsc2)) {
            return false;
        }
        this.vwl();
        String string = ruv.abx(hsc2);
        if (string != null && this.crus.containsKey(string)) {
            return true;
        }
        return !this.crut;
    }

    public static boolean abz(hsc hsc2) {
        return ruv.abx(hsc2) != null;
    }

    public final boolean aaa(hsc hsc2, boolean bl, SFPoint sFPoint) {
        boolean bl2;
        String string = ruv.abx(hsc2);
        if (string == null) {
            return false;
        }
        this.vwl();
        if (bl) {
            bl2 = this.aaa(string, sFPoint);
        } else {
            boolean bl3 = bl2 = this.crus.remove(string) != null;
        }
        if (bl2) {
            this.hkh();
        }
        return true;
    }

    public final SFPoint aca(hsc hsc2) {
        String string = ruv.abx(hsc2);
        if (string == null) {
            return null;
        }
        this.vwl();
        SFPoint sFPoint = (SFPoint)this.crus.get(string);
        return sFPoint == null ? null : new SFPoint(sFPoint.X, sFPoint.Y);
    }

    public final void aad(hsc hsc2, SFPoint sFPoint) {
        if (this.aae(hsc2, sFPoint)) {
            this.hkh();
        }
    }

    public final void acn(Map map2) {
        boolean bl = false;
        for (Map.Entry entry : map2.entrySet()) {
            bl |= this.aae((hsc)entry.getKey(), (SFPoint)entry.getValue());
        }
        if (bl) {
            this.hkh();
        }
    }

    private boolean aae(hsc hsc2, SFPoint sFPoint) {
        String string = ruv.abx(hsc2);
        if (string == null || sFPoint == null) {
            return false;
        }
        this.vwl();
        if (!this.crus.containsKey(string)) {
            return false;
        }
        SFPoint sFPoint2 = (SFPoint)this.crus.get(string);
        if (sFPoint2 != null && sFPoint2.X == sFPoint.X && sFPoint2.Y == sFPoint.Y) {
            return false;
        }
        this.crus.put(string, new SFPoint(sFPoint.X, sFPoint.Y));
        return true;
    }

    public final boolean xwj() {
        this.vwl();
        return this.crut;
    }

    public final void aco(Map map2) {
        this.vwl();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                String string = ruv.abx((hsc)entry.getKey());
                if (string == null || !SFComponentInventory.acc((hsc)entry.getKey())) continue;
                this.aaa(string, (SFPoint)entry.getValue());
            }
        }
        this.crut = true;
        this.hkh();
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        String string = sFPersistence.persist("InDrawer", sFPersistence.isReading() ? "" : this.vws());
        boolean bl = sFPersistence.persist("Migrated", this.crut);
        if (sFPersistence.isReading()) {
            this.cok(string);
            this.crut = bl;
        }
        return sFPersistence.isReading();
    }

    private boolean aaa(String string, SFPoint sFPoint) {
        SFPoint sFPoint2 = (SFPoint)this.crus.get(string);
        boolean bl = this.crus.containsKey(string);
        if (sFPoint == null && bl) {
            return false;
        }
        if (bl && sFPoint2 != null && sFPoint != null && sFPoint2.X == sFPoint.X && sFPoint2.Y == sFPoint.Y) {
            return false;
        }
        this.crus.remove(string);
        this.crus.put(string, sFPoint == null ? null : new SFPoint(sFPoint.X, sFPoint.Y));
        Iterator iterator = this.crus.keySet().iterator();
        while (this.crus.size() > 2000 && iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }
        return true;
    }

    private static String abx(hsc hsc2) {
        if (hsc2 == null) {
            return null;
        }
        huf huf2 = hsc2.mib();
        if (huf2 == null || huf2.moj()) {
            return null;
        }
        return huf2.moi();
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, crum, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, crum, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void cok(String string) {
        this.crus.clear();
        if (string == null || string.length() == 0) {
            return;
        }
        String[] stringArray = string.split(crun);
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray2 = stringArray[i].trim().split(cruo);
            if (stringArray2.length == 0 || stringArray2[0].length() == 0) continue;
            SFPoint sFPoint = null;
            if (stringArray2.length >= 3) {
                try {
                    sFPoint = new SFPoint(Integer.parseInt(stringArray2[1]), Integer.parseInt(stringArray2[2]));
                }
                catch (NumberFormatException numberFormatException) {
                    sFPoint = null;
                }
            }
            this.crus.put(stringArray2[0], sFPoint);
        }
    }

    private String vws() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : this.crus.entrySet()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(crun);
            }
            stringBuilder.append((String)entry.getKey()).append(cruo);
            SFPoint sFPoint = (SFPoint)entry.getValue();
            if (sFPoint == null) {
                stringBuilder.append(cruq);
                continue;
            }
            stringBuilder.append(sFPoint.X).append(cruo).append(sFPoint.Y);
        }
        return stringBuilder.toString();
    }
}

