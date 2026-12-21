// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class etr
extends AbstractAction {
    final /* synthetic */ hjq coB;

    etr(hjq hjq2, String string) {
        this.coB = hjq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        iic iic2 = new iic(this.coB, this.coB.Wu.getLocation());
        if (this.coB instanceof dsq) {
            iic2.setTitle("ActionTree SearchDialog");
        } else if (this.coB instanceof lnr) {
            iic2.setTitle("EffectTree SearchDialog");
        } else if (this.coB instanceof bgy) {
            iic2.setTitle("FunctionTree SearchDialog");
        } else if (this.coB instanceof cfh) {
            iic2.setTitle("ObjectTree SearchDialog");
        } else if (this.coB instanceof hhn) {
            iic2.setTitle("PaperDollTree SearchDialog");
        } else if (this.coB instanceof dgu) {
            iic2.setTitle("ResourceTree SearchDialog");
        } else if (this.coB instanceof epf) {
            iic2.setTitle("SkillTree SearchDialog");
        } else {
            iic2.setTitle("TreeView SearchDialog");
        }
    }
}

