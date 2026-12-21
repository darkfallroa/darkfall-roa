// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class omd
extends MouseAdapter {
    final /* synthetic */ olw bxpa;

    omd(olw olw2) {
        this.bxpa = olw2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        afk afk2;
        Component component = (Component)mouseEvent.getSource();
        if (mouseEvent.getModifiers() == 4) {
            if (component.equals(this.bxpa.bxoo.tfn())) {
                this.bxpa.bxos.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                int n = this.bxpa.bxoo.tfn().locationToIndex(new Point(mouseEvent.getX(), mouseEvent.getY()));
                this.bxpa.bxoo.tfn().setSelectedIndex(n);
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && component.equals(this.bxpa.bxoo.tfn()) && (afk2 = (afk)this.bxpa.bxoo.tfn().getSelectedValue()) != null) {
            if (this.bxpa.aav(this.bxpa.bxdv)) {
                afk2.acp(0);
            } else {
                afk2.acp(1);
            }
            ohg ohg2 = new ohg(this.bxpa.bxdv, afk2);
            ohg2.aac(this.bxpa.bwdk);
            this.bxpa.bwdk.tdt().add(ohg2);
            ohg2.setVisible(true);
        }
    }
}

