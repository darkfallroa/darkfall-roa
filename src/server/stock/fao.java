// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class fao
implements ActionListener,
ItemListener,
MouseListener,
MouseMotionListener,
ChangeListener {
    final /* synthetic */ euo fTM;

    fao(euo euo2) {
        this.fTM = euo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == euo.a(this.fTM)) {
            euo.a(this.fTM, actionEvent);
        } else if (actionEvent.getSource() == euo.b(this.fTM)) {
            euo.b(this.fTM, actionEvent);
        }
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (itemEvent.getSource() == euo.c(this.fTM)) {
            euo.a(this.fTM, itemEvent);
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == euo.d(this.fTM)) {
            euo.a(this.fTM, mouseEvent);
        } else if (mouseEvent.getSource() == euo.e(this.fTM)) {
            euo.b(this.fTM, mouseEvent);
        } else if (mouseEvent.getSource() == euo.f(this.fTM)) {
            euo.c(this.fTM, mouseEvent);
        } else if (mouseEvent.getSource() == euo.g(this.fTM)) {
            euo.d(this.fTM, mouseEvent);
        }
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == euo.d(this.fTM)) {
            euo.e(this.fTM, mouseEvent);
        } else if (mouseEvent.getSource() == euo.e(this.fTM)) {
            euo.f(this.fTM, mouseEvent);
        }
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == euo.d(this.fTM)) {
            euo.g(this.fTM, mouseEvent);
        } else if (mouseEvent.getSource() == euo.e(this.fTM)) {
            euo.h(this.fTM, mouseEvent);
        }
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.fTM) {
            euo.i(this.fTM, mouseEvent);
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.fTM) {
            euo.j(this.fTM, mouseEvent);
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (changeEvent.getSource() == euo.h(this.fTM)) {
            euo.a(this.fTM, changeEvent);
        } else if (changeEvent.getSource() == euo.i(this.fTM)) {
            euo.b(this.fTM, changeEvent);
        } else if (changeEvent.getSource() == euo.j(this.fTM)) {
            euo.c(this.fTM, changeEvent);
        }
    }
}

