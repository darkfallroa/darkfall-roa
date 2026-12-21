// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class gj
extends MouseAdapter {
    final /* synthetic */ dwn kP;

    gj(dwn dwn2) {
        this.kP = dwn2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        dqc dqc2;
        Component component = (Component)mouseEvent.getSource();
        if (mouseEvent.getModifiers() == 4) {
            if (component.equals(dwn.b(this.kP).getList())) {
                dwn.c(this.kP).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                int n2 = dwn.b(this.kP).getList().locationToIndex(new Point(mouseEvent.getX(), mouseEvent.getY()));
                dwn.b(this.kP).getList().setSelectedIndex(n2);
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && component.equals(dwn.b(this.kP).getList()) && (dqc2 = (dqc)dwn.b(this.kP).getList().getSelectedValue()) != null) {
            if (dwn.a(this.kP, dwn.d(this.kP))) {
                dqc2.cj(0);
            } else {
                dqc2.cj(1);
            }
            kfs kfs2 = new kfs(dwn.d(this.kP), dqc2);
            kfs2.a(dwn.e(this.kP));
            dwn.e(this.kP).aVC().add(kfs2);
            kfs2.setVisible(true);
        }
    }
}

