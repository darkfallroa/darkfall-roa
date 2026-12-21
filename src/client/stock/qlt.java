// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class qlt {
    private static final long cfru = 5000L;
    private final njj cfrv;
    private final Map cfrw = new HashMap();
    private final Map bcjp = new HashMap();
    private final List cfrx = new LinkedList();
    private final ndf cfry = new qlu(this);

    public qlt(njj njj2) {
        this.cfrv = njj2;
        this.cfrv.btpz.aab(true, qhd.class, this.cfry);
    }

    public void dispose() {
        this.cfrv.btpz.aab(false, qhd.class, this.cfry);
    }

    public void aaa(qlv qlv2) {
        this.cfrx.add(qlv2);
    }

    public void aab(qlv qlv2) {
        this.cfrx.remove(qlv2);
    }

    public String[] bqb(SFGUID sFGUID) {
        return sFGUID == null ? null : (String[])this.cfrw.get(sFGUID);
    }

    public void adf(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        Long l = (Long)this.bcjp.get(sFGUID2);
        if (l != null && System.currentTimeMillis() - l < 5000L) {
            return;
        }
        this.bcjp.put(sFGUID2, System.currentTimeMillis());
        qhc qhc2 = (qhc)this.cfrv.btqa.atl(8017);
        qhc2.bfa(sFGUID);
        qhc2.ahup = sFGUID2;
        this.cfrv.btqb.aah(qhc2);
    }

    public void abu(hsc hsc2) {
        htr htr2;
        if (hsc2 == null) {
            return;
        }
        SFGUID sFGUID = hsc2.mjy();
        if (sFGUID == null) {
            return;
        }
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        htr htr3 = htr2 = sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofy == null ? null : sFGuiManagerDarkfall.aofy.bko(sFGUID);
        if (htr2 != null && (htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_BANK || htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) {
            SFGUID sFGUID2;
            SFGUID sFGUID3 = sFGUID2 = sFGuiManagerDarkfall.aohg == null ? null : sFGuiManagerDarkfall.aohg.vcd();
            if (sFGUID2 != null) {
                this.adf(sFGUID2, hsc2.aobr);
            }
            return;
        }
        int n = net.dwk(sFGUID.getObjectSpaceGUID());
        SFGUID sFGUID4 = new SFGUID(n, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        this.adf(sFGUID4, hsc2.aobr);
    }

    void aaa(qhd qhd2) {
        if (qhd2.ahup == null) {
            return;
        }
        this.bcjp.remove(qhd2.ahup);
        if (!qhd2.agf || qhd2.cewk == null) {
            return;
        }
        this.cfrw.put(qhd2.ahup, qlt.acu(qhd2.cewk));
        for (qlv qlv2 : this.cfrx) {
            qlv2.bpz(qhd2.ahup);
        }
    }

    private static String[] acu(String[] stringArray) {
        String[] stringArray2 = new String[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            String string;
            String string2 = stringArray[i];
            int n = string2.indexOf("x #");
            int n2 = string2.indexOf(124);
            stringArray2[i] = string2;
            if (n <= 0 || n2 <= n) continue;
            String string3 = string = string2.substring(n2 + 1);
            try {
                hry hry2 = hry.cxk(Integer.parseInt(string2.substring(n + 3, n2)));
                if (hry2 != null && hry2.miq() != null) {
                    string3 = hry2.miq().fjh();
                }
            }
            catch (RuntimeException runtimeException) {
                string3 = string;
            }
            stringArray2[i] = string2.substring(0, n + 2) + (string3 == null || string3.isEmpty() ? string : string3);
        }
        return stringArray2;
    }
}

