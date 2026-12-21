// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class jbt
extends MouseAdapter {
    final /* synthetic */ dee juA;

    jbt(dee dee2) {
        this.juA = dee2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2) {
            try {
                dee.a(this.juA, dee.a(this.juA), dee.a(this.juA).lS(), dee.a(this.juA).lR().getName());
            }
            catch (Exception exception) {
                dkh.c(0, this.getClass().getName(), "Directory");
            }
        }
    }
}

