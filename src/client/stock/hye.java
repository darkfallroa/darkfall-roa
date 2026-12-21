// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DragSourceAdapter;
import java.awt.dnd.DragSourceDropEvent;

class hye
extends DragSourceAdapter {
    final /* synthetic */ int apch;
    final /* synthetic */ hyd apci;

    hye(hyd hyd2, int n) {
        this.apci = hyd2;
        this.apch = n;
    }

    @Override
    public void dragDropEnd(DragSourceDropEvent dragSourceDropEvent) {
        hyd.aaa(this.apci, dragSourceDropEvent.getLocation(), this.apch);
        hyd.aaa(this.apci);
    }
}

