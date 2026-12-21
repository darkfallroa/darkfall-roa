// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nbt
extends AbstractAction {
    final /* synthetic */ nbo bole;

    nbt(nbo nbo2, String string) {
        this.bole = nbo2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bole.bnxs.abg(this.bole.yii);
    }
}

