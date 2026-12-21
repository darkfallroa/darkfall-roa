// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

class hon
implements TableModelListener {
    final /* synthetic */ aoq ii;

    hon(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public void tableChanged(TableModelEvent tableModelEvent) {
        dkh.c(0, this.getClass().getSimpleName(), "tableChanged() changed!");
        aoq.d(this.ii);
    }
}

