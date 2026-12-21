// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nca
extends AbstractAction {
    final /* synthetic */ nbu bomc;

    nca(nbu nbu2, String string) {
        this.bomc = nbu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nas nas2 = new nas(this.bomc, this.bomc.bnxs.getLocation());
        if (this.bomc instanceof mwz) {
            nas2.setTitle("ActionTree SearchDialog");
        } else if (this.bomc instanceof mxq) {
            nas2.setTitle("EffectTree SearchDialog");
        } else if (this.bomc instanceof myj) {
            nas2.setTitle("FunctionTree SearchDialog");
        } else if (this.bomc instanceof myv) {
            nas2.setTitle("ObjectTree SearchDialog");
        } else if (this.bomc instanceof mzd) {
            nas2.setTitle("PaperDollTree SearchDialog");
        } else if (this.bomc instanceof nan) {
            nas2.setTitle("ResourceTree SearchDialog");
        } else if (this.bomc instanceof nbh) {
            nas2.setTitle("SkillTree SearchDialog");
        } else {
            nas2.setTitle("TreeView SearchDialog");
        }
    }
}

