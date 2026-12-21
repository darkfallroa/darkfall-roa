// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;

public class jdh
extends jdb {
    lez atla;
    private ndk atlb = new jdi(this);

    public jdh(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, jdx jdx2, String string, String[] stringArray) {
        super(sFGuiDarkfall, sFPoint, jdx2);
        SFPoint sFPoint2 = new SFPoint(this.atkp, this.atkp);
        SFComponentText sFComponentText = this.aaa(sFPoint2, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_SPEED.utterDisplayName());
        this.aal(jdj.aaa(sFGuiDarkfall, sFPoint2.newAdded(sFComponentText.ovt(), this.atkp), string, stringArray));
        sFPoint2 = sFPoint2.newAdded(0, sFComponentText.ovu());
        this.atla = this.aaa("Ignore casting time", sFPoint2, nfb.bruu);
        this.atla.bgn(jdx2.ntf());
        this.aal(this.atla);
        sFPoint2 = sFPoint2.newAdded(0, this.atla.ovu());
        int n = Math.max(sFComponentText.ovt(), this.atla.ovt());
        int n2 = sFPoint2.Y + this.atkp;
        this.ahm(n, n2);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.atla.pti().aaa(bl, this.atlb);
    }
}

