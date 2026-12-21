// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import spenefett.tools.logviewer.SFLogViewFilter;

class mve
implements ListSelectionListener {
    final /* synthetic */ muz bnpb;

    mve(muz muz2) {
        this.bnpb = muz2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        if (this.bnpb.bnov.getSelectedIndex() == -1) {
            this.bnpb.bnoq.setSelectedIndex(0);
            this.bnpb.bnor.setSelectedIndex(0);
            this.bnpb.bnos.setSelectedIndex(0);
            this.bnpb.bnot.setText(null);
            this.bnpb.bnou.setSelected(false);
        } else {
            SFLogViewFilter sFLogViewFilter = (SFLogViewFilter)this.bnpb.bnov.getSelectedValue();
            this.bnpb.bnoq.setSelectedIndex(sFLogViewFilter.rre().ordinal());
            this.bnpb.bnor.setSelectedIndex(sFLogViewFilter.rrf().ordinal());
            this.bnpb.bnos.setSelectedIndex(sFLogViewFilter.rrg());
            this.bnpb.bnot.setText(sFLogViewFilter.rrh());
            this.bnpb.bnou.setSelected(sFLogViewFilter.isEnabled());
        }
    }
}

