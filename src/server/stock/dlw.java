// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class dlw
implements ListSelectionListener {
    final /* synthetic */ cvi evC;

    dlw(cvi cvi2) {
        this.evC = cvi2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        if (cvi.h(this.evC).getSelectedIndex() == -1) {
            cvi.a(this.evC).setSelectedIndex(0);
            cvi.b(this.evC).setSelectedIndex(0);
            cvi.c(this.evC).setSelectedIndex(0);
            cvi.d(this.evC).setText(null);
            cvi.e(this.evC).setSelected(false);
        } else {
            eoe eoe2 = (eoe)cvi.h(this.evC).getSelectedValue();
            cvi.a(this.evC).setSelectedIndex(eoe2.aFg().ordinal());
            cvi.b(this.evC).setSelectedIndex(eoe2.aFh().ordinal());
            cvi.c(this.evC).setSelectedIndex(eoe2.aFi());
            cvi.d(this.evC).setText(eoe2.getExpression());
            cvi.e(this.evC).setSelected(eoe2.isEnabled());
        }
    }
}

