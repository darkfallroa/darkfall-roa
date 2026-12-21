// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qkb {
    private qkb() {
    }

    public static void aaa(SFGuiDarkfall sFGuiDarkfall, hus hus2, SFComponentInventory sFComponentInventory) {
        SFPoint sFPoint = hus2.uxt();
        if (sFPoint == null) {
            return;
        }
        SFSize sFSize = hus2.uxu();
        SFPoint sFPoint2 = hus2.abj(new SFPoint(sFPoint.X, sFPoint.Y + sFSize.H));
        kay[] kayArray = new kay[1];
        qkc qkc2 = new qkc(sFGuiDarkfall, kayArray);
        ArrayList<isl> arrayList = new ArrayList<isl>();
        arrayList.add(new isl(new qkd(sFComponentInventory, qkc2), new nmc("Sort")));
        isj isj2 = new isj(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.anou, 80, arrayList, qkc2);
        hvf hvf2 = sFGuiDarkfall.anow;
        SFSize sFSize2 = isj2.ovl().aau(hvf2.aorp.axdw.axud.piq());
        hus hus3 = new hus(sFGuiDarkfall, null, sFPoint2, sFSize2, hvf2, new kea[0]);
        hus3.aaz(isj2);
        qke qke2 = new qke(sFGuiDarkfall, sFGuiDarkfall.axln.ovl(), hus3, qkc2);
        kayArray[0] = qke2;
        sFGuiDarkfall.aaa("Inventory Options", (SFComponent)qke2);
    }
}

