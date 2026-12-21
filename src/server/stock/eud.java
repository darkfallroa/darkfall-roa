// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class eud
extends MouseAdapter {
    final /* synthetic */ hjq coB;

    eud(hjq hjq2) {
        this.coB = hjq2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        TreePath treePath = this.coB.dSS.getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
        if (treePath != null) {
            this.coB.dSS.setSelectionPath(treePath);
            if (SwingUtilities.isLeftMouseButton(mouseEvent) && mouseEvent.getClickCount() == 2) {
                og og2 = (og)treePath.getLastPathComponent();
                String string = og2.getName();
                String string2 = null;
                if (og2.getParent() != null) {
                    string2 = ((og)og2.getParent()).getName();
                }
                switch (og2.getNodeType()) {
                    case 1: {
                        break;
                    }
                    case 2: {
                        this.coB.Wu.c((kzt)((og)og2.getParent()).getValue());
                        this.coB.Wu.c((jie)og2.getValue());
                        break;
                    }
                    case 3: {
                        this.coB.Wu.c((kzt)((og)og2.getParent()).getValue());
                        this.coB.Wu.c((jie)og2.getValue());
                        break;
                    }
                    case 4: {
                        this.coB.Wu.F(string, string2);
                        break;
                    }
                    case 5: {
                        this.coB.Wu.b((atq)og2.getValue());
                        break;
                    }
                    case 6: {
                        this.coB.Wu.G(string, string2);
                        break;
                    }
                    case 7: {
                        this.coB.Wu.b((hou)og2.getValue());
                        break;
                    }
                    case 8: {
                        this.coB.Wu.c((kzt)((og)og2.getParent().getParent()).getValue());
                        this.coB.Wu.b((sd)og2.getValue());
                        break;
                    }
                    case 10: 
                    case 11: {
                        this.coB.Wu.c((kzt)og2.getValue());
                        break;
                    }
                    case 12: {
                        this.coB.Wu.d((aax)og2.getValue());
                        break;
                    }
                    case 13: {
                        this.coB.Wu.c((fnj)og2.getValue());
                        break;
                    }
                    case 14: {
                        this.coB.Wu.d((jhw)og2.getValue());
                        break;
                    }
                    case 15: {
                        this.coB.Wu.H(string, string2);
                        break;
                    }
                    case 16: {
                        break;
                    }
                    case 17: {
                        this.coB.Wu.I(string, string2);
                        break;
                    }
                    case 18: {
                        break;
                    }
                    case 19: {
                        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)og2.getValue();
                        this.coB.Wu.b(sFSpecialEffect, false);
                        break;
                    }
                    case 20: {
                        break;
                    }
                    case 21: {
                        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)og2.getValue();
                        this.coB.Wu.b(sFSpecialEffect, true);
                        break;
                    }
                    case 22: {
                        this.coB.Wu.c((kzt)((og)og2.getParent()).getValue());
                        this.coB.Wu.c((jie)og2.getValue());
                        break;
                    }
                }
            } else if (SwingUtilities.isRightMouseButton(mouseEvent)) {
                this.coB.a(mouseEvent);
            }
        }
    }
}

