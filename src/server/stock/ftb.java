// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class ftb
implements ListSelectionListener {
    final /* synthetic */ JTable gRG;
    final /* synthetic */ jah dB;

    ftb(jah jah2, JTable jTable) {
        this.dB = jah2;
        this.gRG = jTable;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = this.gRG.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        Integer n3 = (Integer)jah.a(this.dB).get(n2);
        if (n3 < 0 || n3 >= jah.b(this.dB).length) {
            dkh.c(5, this.getClass().getName(), "createEffectListPanel() : filtered selection out of range");
            return;
        }
        int n4 = lut.Q(jah.b(this.dB)[n3].getName());
        jah.a(this.dB, n4);
        jah.m(this.dB).clearSelection();
    }
}

