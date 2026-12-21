// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;

class euc
implements TreeSelectionListener {
    final /* synthetic */ hjq coB;

    euc(hjq hjq2) {
        this.coB = hjq2;
    }

    @Override
    public void valueChanged(TreeSelectionEvent treeSelectionEvent) {
        og og2 = (og)treeSelectionEvent.getPath().getLastPathComponent();
    }
}

