// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

class pmo
implements ActionListener,
MouseListener {
    final /* synthetic */ pml caqt;

    pmo(pml pml2) {
        this.caqt = pml2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.caqt.caql) {
            Cursor cursor = new Cursor(3);
            this.caqt.setCursor(cursor);
            this.caqt.ago(actionEvent);
            Cursor cursor2 = new Cursor(0);
            this.caqt.setCursor(cursor2);
        } else if (actionEvent.getSource() == this.caqt.caqq) {
            this.caqt.agp(actionEvent);
        } else if (actionEvent.getSource() == this.caqt.caqf) {
            this.caqt.uag();
        } else if (actionEvent.getSource() == this.caqt.caqg) {
            this.caqt.caql.setEnabled(false);
            this.caqt.caqr.clear();
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.caqt.iac) {
            this.caqt.aas(mouseEvent);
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
        if (mouseEvent.getSource() == this.caqt.caqp) {
            this.caqt.aat(mouseEvent);
        }
    }
}

