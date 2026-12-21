// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;

class nbv
implements TreeSelectionListener {
    nbv(nbu nbu2) {
    }

    @Override
    public void valueChanged(TreeSelectionEvent treeSelectionEvent) {
        mys mys2 = (mys)treeSelectionEvent.getPath().getLastPathComponent();
    }
}

