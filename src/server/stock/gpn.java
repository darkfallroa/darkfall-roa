// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;
import javax.swing.ImageIcon;

class gpn
extends AbstractAction {
    final /* synthetic */ aia dTr;

    gpn(aia aia2, String string, Icon icon) {
        this.dTr = aia2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ImageIcon imageIcon = null;
        aia.a(this.dTr).setPortsVisible(!aia.a(this.dTr).isPortsVisible());
        imageIcon = aia.a(this.dTr).isPortsVisible() ? new ImageIcon(aia.d(this.dTr) + "ConnectOn.gif") : new ImageIcon(aia.d(this.dTr) + "ConnectOff.gif");
        this.putValue("SmallIcon", imageIcon);
    }
}

