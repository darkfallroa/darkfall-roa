// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import javax.swing.JInternalFrame;

class hfs
implements ActionListener {
    final /* synthetic */ emz ddF;

    hfs(emz emz2) {
        this.ddF = emz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JInternalFrame jInternalFrame = ((bxd)actionEvent.getSource()).Ys();
        if (jInternalFrame.isIcon()) {
            try {
                jInternalFrame.setIcon(false);
            }
            catch (PropertyVetoException propertyVetoException) {
                propertyVetoException.printStackTrace();
            }
        }
        jInternalFrame.moveToFront();
        try {
            jInternalFrame.setSelected(true);
        }
        catch (PropertyVetoException propertyVetoException) {
            propertyVetoException.printStackTrace();
        }
    }
}

