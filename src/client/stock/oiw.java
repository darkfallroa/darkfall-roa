// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;
import javax.swing.ImageIcon;

class oiw
extends AbstractAction {
    final /* synthetic */ oip bxht;

    oiw(oip oip2, String string, Icon icon) {
        this.bxht = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ImageIcon imageIcon = null;
        this.bxht.bxgv.setPortsVisible(!this.bxht.bxgv.isPortsVisible());
        imageIcon = this.bxht.bxgv.isPortsVisible() ? new ImageIcon(this.bxht.bxhh + "ConnectOn.gif") : new ImageIcon(this.bxht.bxhh + "ConnectOff.gif");
        this.putValue("SmallIcon", imageIcon);
    }
}

