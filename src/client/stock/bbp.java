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

class bbp
implements ActionListener,
MouseListener,
ChangeListener {
    final /* synthetic */ bbn iak;

    bbp(bbn bbn2) {
        this.iak = bbn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.iak.iaf) {
            this.iak.aaa(actionEvent);
        } else if (actionEvent.getSource() == this.iak.iai) {
            this.iak.aab(actionEvent);
        } else if (actionEvent.getSource() == this.iak.iag) {
            this.iak.aac(actionEvent);
        } else if (actionEvent.getSource() == this.iak.iaa) {
            this.iak.aad(actionEvent);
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
        if (mouseEvent.getSource() == this.iak.iac) {
            this.iak.aaa(mouseEvent);
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (changeEvent.getSource() == this.iak.iaj) {
            this.iak.aad(changeEvent);
        } else if (changeEvent.getSource() == this.iak.iad) {
            this.iak.aaa(changeEvent);
        } else if (changeEvent.getSource() == this.iak.iah) {
            this.iak.aab(changeEvent);
        } else if (changeEvent.getSource() == this.iak.iae) {
            this.iak.aac(changeEvent);
        }
    }
}

