// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class dfo
implements ActionListener,
FocusListener,
ChangeListener {
    final /* synthetic */ fjw epP;

    dfo(fjw fjw2) {
        this.epP = fjw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == this.epP.gfO) {
            this.epP.bO(actionEvent);
        } else if (actionEvent.getSource() == this.epP.akA) {
            this.epP.bP(actionEvent);
        }
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (focusEvent.getSource() == this.epP.gfP) {
            this.epP.b(focusEvent);
        }
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (changeEvent.getSource() == this.epP.cNr) {
            this.epP.i(changeEvent);
        }
    }
}

