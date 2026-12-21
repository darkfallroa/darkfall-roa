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

class bbx
implements ActionListener,
ItemListener,
MouseListener,
MouseMotionListener,
ChangeListener {
    final /* synthetic */ bbs ibq;

    bbx(bbs bbs2) {
        this.ibq = bbs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.ibq.ibc) {
            this.ibq.aae(actionEvent);
        } else if (actionEvent.getSource() == this.ibq.iaz) {
            this.ibq.aaf(actionEvent);
        }
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (itemEvent.getSource() == this.ibq.iaw) {
            this.ibq.aaa(itemEvent);
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.ibq.iay) {
            this.ibq.aad(mouseEvent);
        } else if (mouseEvent.getSource() == this.ibq.ibe) {
            this.ibq.aak(mouseEvent);
        } else if (mouseEvent.getSource() == this.ibq.ibn) {
            this.ibq.aah(mouseEvent);
        } else if (mouseEvent.getSource() == this.ibq.iba) {
            this.ibq.aag(mouseEvent);
        }
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.ibq.iay) {
            this.ibq.aae(mouseEvent);
        } else if (mouseEvent.getSource() == this.ibq.ibe) {
            this.ibq.aai(mouseEvent);
        }
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.ibq.iay) {
            this.ibq.aaf(mouseEvent);
        } else if (mouseEvent.getSource() == this.ibq.ibe) {
            this.ibq.aaj(mouseEvent);
        }
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.ibq) {
            this.ibq.aab(mouseEvent);
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == this.ibq) {
            this.ibq.aac(mouseEvent);
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (changeEvent.getSource() == this.ibq.ibh) {
            this.ibq.aae(changeEvent);
        } else if (changeEvent.getSource() == this.ibq.ibm) {
            this.ibq.aaf(changeEvent);
        } else if (changeEvent.getSource() == this.ibq.ibg) {
            this.ibq.aag(changeEvent);
        }
    }
}

