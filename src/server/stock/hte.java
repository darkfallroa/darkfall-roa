// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

class hte
implements ActionListener,
MouseListener {
    final /* synthetic */ kra eab;

    hte(kra kra2) {
        this.eab = kra2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.eab.jto) {
            Cursor cursor = new Cursor(3);
            this.eab.setCursor(cursor);
            this.eab.cY(actionEvent);
            Cursor cursor2 = new Cursor(0);
            this.eab.setCursor(cursor2);
        } else if (actionEvent.getSource() == this.eab.kHP) {
            this.eab.cZ(actionEvent);
        } else if (actionEvent.getSource() == this.eab.kHG) {
            this.eab.ceK();
        } else if (actionEvent.getSource() == this.eab.kHH) {
            this.eab.jto.setEnabled(false);
            this.eab.kHQ.clear();
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.eab.fja) {
            this.eab.r(mouseEvent);
        }
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.eab.kHO) {
            this.eab.s(mouseEvent);
        }
    }
}

