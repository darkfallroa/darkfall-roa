// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class isy
extends MouseAdapter {
    final /* synthetic */ dsl jfL;

    isy(dsl dsl2) {
        this.jfL = dsl2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        dsl.a(this.jfL, mouseEvent.getPoint());
    }
}

