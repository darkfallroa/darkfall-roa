// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.gui.darkfall.equipmentfilters.component.SFComponentAutoEquipConfigFilterByWeaponTypes;
import spenefett.util.SFPoint;

public class jdf {
    private SFGuiDarkfall anzq;

    public SFGuiDarkfall ntp() {
        return this.anzq;
    }

    public jdf(SFGuiDarkfall sFGuiDarkfall) {
        this.anzq = sFGuiDarkfall;
    }

    public jdb aaa(SFPoint sFPoint, jcu jcu2) {
        return jcu2.aaa(sFPoint, this);
    }

    public jdb aaa(SFPoint sFPoint, jdw jdw2) {
        String[] stringArray = new String[]{nfb.brwf.fjh(), nfb.bruv.fjh(), nfb.brwf.fjh(), nfb.bruw.fjh(), nfb.brwf.fjh(), nfb.brux.fjh(), nfb.brwf.fjh(), nfb.bruy.fjh()};
        return new jdg(this.anzq, sFPoint, jdw2, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_DAMAGE.utterDisplayName(), stringArray);
    }

    public jdb aaa(SFPoint sFPoint, jdy jdy2) {
        String[] stringArray = new String[]{nfb.brwf.fjh(), nfb.bruz.fjh(), nfb.brwf.fjh(), nfb.brva.fjh(), nfb.brwf.fjh(), nfb.brvb.fjh(), nfb.brwf.fjh(), nfb.brvc.fjh()};
        return new SFComponentAutoEquipConfigFilterByWeaponTypes(this.anzq, sFPoint, jdy2, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_TYPES.utterDisplayName(), true, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_TYPES.utterDisplayName(), stringArray);
    }

    public jdb aaa(SFPoint sFPoint, jdx jdx2) {
        String[] stringArray = new String[]{nfb.brwf.fjh(), nfb.brvd.fjh(), nfb.brwf.fjh(), nfb.brve.fjh(), nfb.brwf.fjh(), nfb.brvf.aad(nfb.bruu).fjh(), nfb.brwf.fjh(), nfb.brvg.fjh()};
        return new jdh(this.anzq, sFPoint, jdx2, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_SPEED.utterDisplayName(), stringArray);
    }

    public jdb aaa(SFPoint sFPoint, jdq jdq2) {
        return this.aab(sFPoint, jdq2);
    }

    public jdb aaa(SFPoint sFPoint, jdu jdu2) {
        return this.aab(sFPoint, jdu2);
    }

    public jdb aaa(SFPoint sFPoint, jds jds2) {
        return this.aab(sFPoint, jds2);
    }

    public jdb aaa(SFPoint sFPoint, jdl jdl2) {
        return this.aab(sFPoint, jdl2);
    }

    public jdb aaa(SFPoint sFPoint, jdn jdn2) {
        String[] stringArray = new String[]{nfb.brwf.fjh(), nfb.brvi.fjh(), nfb.brwf.fjh(), nfb.brvj.fjh()};
        return new SFComponentAutoEquipConfigFilterByWeaponTypes(this.anzq, sFPoint, jdn2, SFItemListSortAndFilterFactory$ItemListOperationType.FILTER_BY_WEAPON_TYPES.utterDisplayName(), false, nfb.brvh.fjh(), stringArray);
    }

    public jdb aaa(SFPoint sFPoint, jdm jdm2) {
        return this.aab(sFPoint, jdm2);
    }

    public jdb aaa(SFPoint sFPoint, jdk jdk2) {
        return this.aab(sFPoint, jdk2);
    }

    public jdb aaa(SFPoint sFPoint, jdo jdo2) {
        return this.aab(sFPoint, jdo2);
    }

    public jdb aab(SFPoint sFPoint, jcu jcu2) {
        assert (false);
        return new jdb(this.anzq, sFPoint, jcu2);
    }
}

