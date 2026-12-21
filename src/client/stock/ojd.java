// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

public class ojd
extends AbstractAction {
    protected Action bxia;
    final /* synthetic */ oip bxib;

    public ojd(oip oip2, Action action) {
        this.bxib = oip2;
        super("", (ImageIcon)action.getValue("SmallIcon"));
        this.bxia = action;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        actionEvent = new ActionEvent(this.bxib.bxgv, actionEvent.getID(), actionEvent.getActionCommand(), actionEvent.getModifiers());
        this.bxia.actionPerformed(actionEvent);
    }
}

