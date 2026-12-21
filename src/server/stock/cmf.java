// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMainObject;

class cmf
extends DefaultTreeCellRenderer {
    private Color dMx = new Color(50, 190, 100);
    private Color dMy = new Color(65, 110, 245);
    private Color dMz = new Color(155, 55, 60);
    private Color dMA;
    private Color dMB = this.dMA = new Color(255, 0, 255);
    private Color ta = Color.BLACK;

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        og og2 = (og)object;
        switch (og2.getNodeType()) {
            case 19: {
                if (og2.getValue() instanceof SFSpecialEffectMainObject) {
                    this.setTextSelectionColor(this.dMx);
                    this.setTextNonSelectionColor(this.dMx);
                    break;
                }
                this.setTextSelectionColor(this.dMy);
                this.setTextNonSelectionColor(this.dMy);
                break;
            }
            case 20: {
                this.setTextSelectionColor(this.dMz);
                this.setTextNonSelectionColor(this.dMz);
                break;
            }
            case 21: {
                if (((SFSpecialEffect)og2.getValue()).isRelationEffect()) {
                    this.setTextSelectionColor(this.dMA);
                    this.setTextNonSelectionColor(this.dMA);
                    break;
                }
                this.setTextSelectionColor(this.dMB);
                this.setTextNonSelectionColor(this.dMB);
                break;
            }
            default: {
                this.setTextSelectionColor(this.ta);
                this.setTextNonSelectionColor(this.ta);
            }
        }
        super.getTreeCellRendererComponent(jTree, object, bl2, bl3, bl4, n2, bl5);
        return this;
    }
}

