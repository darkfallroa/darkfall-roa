// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;

class ozo
implements ListSelectionListener {
    final /* synthetic */ JTable bzgm;
    final /* synthetic */ ozk bzgn;

    ozo(ozk ozk2, JTable jTable) {
        this.bzgn = ozk2;
        this.bzgm = jTable;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.bzgm.getSelectedRow();
        if (n == -1) {
            return;
        }
        Integer n2 = (Integer)this.bzgn.bzfn.get(n);
        if (n2 < 0 || n2 >= this.bzgn.bwwm.length) {
            nhv.aav(5, this.getClass().getName(), "createEffectListPanel() : filtered selection out of range");
            return;
        }
        int n3 = SFSpecialEffectConstants.ago(this.bzgn.bwwm[n2].getName());
        this.bzgn.aba(n3);
        this.bzgn.bzgc.clearSelection();
    }
}

