// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

class gza
extends MouseAdapter {
    final /* synthetic */ boy hOO;

    gza(boy boy2) {
        this.hOO = boy2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component = (Component)mouseEvent.getSource();
        if (mouseEvent.getModifiers() == 16 && component.equals(boy.a(this.hOO).getList())) {
            String string = (String)boy.a(this.hOO).coX();
            if (string == null) {
                dkh.c(0, this.getClass().getSimpleName(), "mousePressed() : Nothing selected!");
                return;
            }
            List list = (List)act.agY.get(string);
            if (list != null) {
                boy.b(this.hOO).V(list);
                ((ica)boy.b(this.hOO).getModel()).F(0, (String)boy.a(this.hOO).coX());
                ((ica)boy.b(this.hOO).getModel()).fireTableDataChanged();
            } else {
                dkh.c(5, "SFMouseHandler.mousePressed()", "SetData is null!");
            }
        }
    }
}

