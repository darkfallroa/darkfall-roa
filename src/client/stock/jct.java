// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;

public class jct {
    private htz atju;
    private Collection atjv = null;
    private List atjw = null;
    private List atjx = null;

    public jct(htz htz2) {
        this.atju = htz2;
    }

    public List nsz() {
        if (this.atjw == null) {
            this.nta();
        }
        return new ArrayList(this.atjw);
    }

    private void nta() {
        this.ntd();
        this.atjw = SFItemListSortAndFilterFactory.ntl().adv(new ArrayList(this.atjv));
    }

    public List ntb() {
        if (this.atjx == null) {
            this.ntc();
        }
        return new ArrayList(this.atjx);
    }

    private void ntc() {
        this.ntd();
        this.atjx = SFItemListSortAndFilterFactory.dbh(SFResourceConstants.ulo).adv(new ArrayList(this.atjv));
    }

    private void ntd() {
        if (this.atjv == null) {
            Collection collection = this.atju.mmo();
            this.atjv = nle.aaa(collection, hsc.class);
        }
    }
}

