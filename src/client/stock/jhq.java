// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jhq
extends kvo {
    final /* synthetic */ hry atyp;
    final /* synthetic */ SFGuiDarkfall atyq;
    final /* synthetic */ nkh atyr;

    public jhq(SFComponentLoadoutPurchasePopup sFComponentLoadoutPurchasePopup, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, hry hry2, SFGuiDarkfall sFGuiDarkfall, nkh nkh3) {
        this.atyp = hry2;
        this.atyq = sFGuiDarkfall;
        this.atyr = nkh3;
        super(kbr2, string, sFPoint, sFSize, nkh2);
    }

    @Override
    public void lzu() {
        if (this.atyp == null) {
            super.lzu();
            return;
        }
        LinkedList linkedList = new LinkedList();
        this.atyq.aaa(null, this.atyp, linkedList);
        this.atyq.aaa(this.atyr, linkedList);
    }
}

