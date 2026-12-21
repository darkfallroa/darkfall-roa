// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

public class cqj
extends AbstractAction {
    protected Action dTq;
    final /* synthetic */ aia dTr;

    public cqj(aia aia2, Action action) {
        this.dTr = aia2;
        super("", (ImageIcon)action.getValue("SmallIcon"));
        this.dTq = action;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        actionEvent = new ActionEvent(aia.a(this.dTr), actionEvent.getID(), actionEvent.getActionCommand(), actionEvent.getModifiers());
        this.dTq.actionPerformed(actionEvent);
    }
}

