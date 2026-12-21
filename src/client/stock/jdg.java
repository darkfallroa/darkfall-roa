// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;

public class jdg
extends jdb {
    public jdg(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, jdw jdw2, String string, String[] stringArray) {
        super(sFGuiDarkfall, sFPoint, jdw2);
        SFPoint sFPoint2 = new SFPoint(this.atkp, this.atkp);
        SFComponentText sFComponentText = this.aaa(new SFPoint(this.atkp, this.atkp), SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_DAMAGE.utterDisplayName());
        kvp kvp2 = jdj.aaa(sFGuiDarkfall, sFPoint2.newAdded(sFComponentText.ovt(), this.atkp), string, stringArray);
        this.aal(kvp2);
        this.ddw(this.ovt() + kvp2.ovt());
    }
}

