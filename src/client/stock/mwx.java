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

class mwx
extends DefaultTreeCellRenderer {
    private Color bnww = new Color(50, 190, 100);
    private Color bnwx = new Color(65, 110, 245);
    private Color bnwy = new Color(155, 55, 60);
    private Color bnwz;
    private Color bnxa = this.bnwz = new Color(255, 0, 255);
    private Color bnwl = Color.BLACK;

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        mys mys2 = (mys)object;
        switch (mys2.aca()) {
            case 19: {
                if (mys2.anl() instanceof SFSpecialEffectMainObject) {
                    this.setTextSelectionColor(this.bnww);
                    this.setTextNonSelectionColor(this.bnww);
                    break;
                }
                this.setTextSelectionColor(this.bnwx);
                this.setTextNonSelectionColor(this.bnwx);
                break;
            }
            case 20: {
                this.setTextSelectionColor(this.bnwy);
                this.setTextNonSelectionColor(this.bnwy);
                break;
            }
            case 21: {
                if (((SFSpecialEffect)mys2.anl()).isRelationEffect()) {
                    this.setTextSelectionColor(this.bnwz);
                    this.setTextNonSelectionColor(this.bnwz);
                    break;
                }
                this.setTextSelectionColor(this.bnxa);
                this.setTextNonSelectionColor(this.bnxa);
                break;
            }
            default: {
                this.setTextSelectionColor(this.bnwl);
                this.setTextNonSelectionColor(this.bnwl);
            }
        }
        super.getTreeCellRendererComponent(jTree, object, bl, bl2, bl3, n, bl4);
        return this;
    }
}

