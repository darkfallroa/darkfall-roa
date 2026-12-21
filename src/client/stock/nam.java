// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

class nam
extends AbstractAction {
    static final /* synthetic */ boolean boiu;
    final /* synthetic */ nai boiv;

    nam(nai nai2) {
        this.boiv = nai2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.boiv.boii.getText();
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFXMLResourcePropertyView", "createResourcePane() TextureFileName is null.");
            return;
        }
        boolean bl = this.boiv.boij.isSelected();
        SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions = SFInventoryConstants$ActivatableActions.getActivatableAction((String)this.boiv.boik.getSelectedItem());
        String string2 = (String)this.boiv.boil.getSelectedItem();
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.valueOf(string2);
        if (!boiu) {
            throw new AssertionError();
        }
        this.boiv.boip.aaa(sFInventoryConstants$ActivatableActions);
        this.boiv.boip.aac(sFPaperdollConstants$LayerTypes);
    }

    static {
        boiu = !nai.class.desiredAssertionStatus();
    }
}

