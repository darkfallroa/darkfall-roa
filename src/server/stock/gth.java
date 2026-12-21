// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

class gth
extends AbstractAction {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ggg hFB;

    gth(ggg ggg2) {
        this.hFB = ggg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = ggg.g(this.hFB).getText();
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFXMLResourcePropertyView", "createResourcePane() TextureFileName is null.");
            return;
        }
        boolean bl2 = ggg.h(this.hFB).isSelected();
        SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions = SFInventoryConstants$ActivatableActions.getActivatableAction((String)ggg.i(this.hFB).getSelectedItem());
        String string2 = (String)ggg.j(this.hFB).getSelectedItem();
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.valueOf(string2);
        if (!s) {
            throw new AssertionError();
        }
        ggg.k(this.hFB).a(sFInventoryConstants$ActivatableActions);
        ggg.k(this.hFB).a(sFPaperdollConstants$LayerTypes);
    }

    static {
        s = !ggg.class.desiredAssertionStatus();
    }
}

