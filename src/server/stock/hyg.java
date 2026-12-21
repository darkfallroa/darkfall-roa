// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class hyg
extends MouseAdapter {
    final /* synthetic */ hjg iFA;

    hyg(hjg hjg2) {
        this.iFA = hjg2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        hjg.a(this.iFA, mouseEvent);
    }
}

