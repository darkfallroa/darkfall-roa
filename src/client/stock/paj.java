// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class paj
implements ActionListener {
    final /* synthetic */ ozk bzhl;

    paj(ozk ozk2) {
        this.bzhl = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        pbd pbd2;
        int n;
        if (actionEvent.getSource() instanceof pbd && (n = (pbd2 = (pbd)actionEvent.getSource()).getSelectedIndex()) != -1) {
            mxp.aaa(pbd2.tvv(), this.bzhl.tvo(), n);
            this.bzhl.tvh();
        }
    }
}

