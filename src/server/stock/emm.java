// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class emm
implements ActionListener,
MouseListener,
ChangeListener {
    final /* synthetic */ ega brY;

    emm(ega ega2) {
        this.brY = ega2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.brY.cuy) {
            this.brY.bA(actionEvent);
        } else if (actionEvent.getSource() == this.brY.fjf) {
            this.brY.bB(actionEvent);
        } else if (actionEvent.getSource() == this.brY.fjd) {
            this.brY.bC(actionEvent);
        } else if (actionEvent.getSource() == this.brY.fiY) {
            this.brY.bD(actionEvent);
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.brY.fja) {
            ega.a(this.brY, mouseEvent);
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (changeEvent.getSource() == this.brY.fjg) {
            ega.a(this.brY, changeEvent);
        } else if (changeEvent.getSource() == this.brY.fjb) {
            this.brY.b(changeEvent);
        } else if (changeEvent.getSource() == this.brY.fje) {
            this.brY.c(changeEvent);
        } else if (changeEvent.getSource() == this.brY.fjc) {
            this.brY.d(changeEvent);
        }
    }
}

