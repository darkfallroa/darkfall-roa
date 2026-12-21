// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentSortableList;
import spenefett.gui.framework.components.SFComponentSortableList$CROSS_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.SFComponentSortableList$MAIN_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.SFComponentSortableList$ORIENTATION;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jcy
extends kay {
    jcr atkf;
    private SFComponentSortableList atkg;
    private boolean atkh = false;
    private ndq atki = new jcz(this);
    private ndq atkj = new jda(this);

    public jcy(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    public void aaa(jrc jrc2) {
        if (this.atkh) {
            this.bal(false);
            if (this.atkg != null) {
                this.atkg.ous();
            }
        }
        this.atkf = jrc2.opn();
        SFPoint sFPoint = SFPoint.ZERO;
        this.abb(sFPoint);
        this.bal(true);
    }

    private void abb(SFPoint sFPoint) {
        this.atkg = new SFComponentSortableList(this.axfv, "AutoEquipConfigFiltersComponent", sFPoint, this.ovl(), SFComponentSortableList$CROSS_AXIS_RESIZE_MODE.RESIZE_CHILDREN_ON_CROSS_AXIS, SFComponentSortableList$MAIN_AXIS_RESIZE_MODE.RESIZE_TO_FIT_ALL_CHILDREN, SFComponentSortableList$ORIENTATION.VERTICAL);
        this.atkg.aab(this.lyt().awyn);
        this.atkg.abx(SFColorRGBA.BLACK);
        this.atkg.dhk(0);
        this.aal(this.atkg);
        jdf jdf2 = new jdf(this.lyt());
        for (jcu jcu2 : this.atkf.nsw()) {
            this.atkg.abe(jdf2.aaa(SFPoint.ZERO, jcu2));
        }
        this.aak(this.atkg.ovl());
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    public void bal(boolean bl) {
        this.atkg.pee().aaa(bl, this.atki);
        this.atkg.ppb().aaa(bl, this.atkj);
        this.atkh = bl;
    }
}

