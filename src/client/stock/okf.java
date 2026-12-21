// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

class okf
implements TableModelListener {
    final /* synthetic */ oka bxlc;

    okf(oka oka2) {
        this.bxlc = oka2;
    }

    @Override
    public void tableChanged(TableModelEvent tableModelEvent) {
        nhv.aav(0, this.getClass().getSimpleName(), "tableChanged() changed!");
        this.bxlc.tme();
    }
}

