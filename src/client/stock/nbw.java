// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class nbw
extends MouseAdapter {
    final /* synthetic */ nbu boly;

    nbw(nbu nbu2) {
        this.boly = nbu2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        TreePath treePath = this.boly.bolh.getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
        if (treePath != null) {
            this.boly.bolh.setSelectionPath(treePath);
            if (SwingUtilities.isLeftMouseButton(mouseEvent) && mouseEvent.getClickCount() == 2) {
                mys mys2 = (mys)treePath.getLastPathComponent();
                String string = mys2.getName();
                String string2 = null;
                if (mys2.getParent() != null) {
                    string2 = ((mys)mys2.getParent()).getName();
                }
                switch (mys2.aca()) {
                    case 1: {
                        break;
                    }
                    case 2: {
                        this.boly.bnxs.aab((cpo)((mys)mys2.getParent()).anl());
                        this.boly.bnxs.aad((SFMeshItem)mys2.anl());
                        break;
                    }
                    case 3: {
                        this.boly.bnxs.aab((cpo)((mys)mys2.getParent()).anl());
                        this.boly.bnxs.aad((SFMeshItem)mys2.anl());
                        break;
                    }
                    case 4: {
                        this.boly.bnxs.acn(string, string2);
                        break;
                    }
                    case 5: {
                        this.boly.bnxs.aaa((azq)mys2.anl());
                        break;
                    }
                    case 6: {
                        this.boly.bnxs.aco(string, string2);
                        break;
                    }
                    case 7: {
                        this.boly.bnxs.aaa((ddz)mys2.anl());
                        break;
                    }
                    case 8: {
                        this.boly.bnxs.aab((cpo)((mys)mys2.getParent().getParent()).anl());
                        this.boly.bnxs.aad((cpj)mys2.anl());
                        break;
                    }
                    case 10: 
                    case 11: {
                        this.boly.bnxs.aab((cpo)mys2.anl());
                        break;
                    }
                    case 12: {
                        this.boly.bnxs.aai((deh)mys2.anl());
                        break;
                    }
                    case 13: {
                        this.boly.bnxs.aaa((dei)mys2.anl());
                        break;
                    }
                    case 14: {
                        this.boly.bnxs.aac((dek)mys2.anl());
                        break;
                    }
                    case 15: {
                        this.boly.bnxs.acp(string, string2);
                        break;
                    }
                    case 16: {
                        break;
                    }
                    case 17: {
                        this.boly.bnxs.acq(string, string2);
                        break;
                    }
                    case 18: {
                        break;
                    }
                    case 19: {
                        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)mys2.anl();
                        this.boly.bnxs.aaa(sFSpecialEffect, false);
                        break;
                    }
                    case 20: {
                        break;
                    }
                    case 21: {
                        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)mys2.anl();
                        this.boly.bnxs.aaa(sFSpecialEffect, true);
                        break;
                    }
                    case 22: {
                        this.boly.bnxs.aab((cpo)((mys)mys2.getParent()).anl());
                        this.boly.bnxs.aad((SFMeshItem)mys2.anl());
                        break;
                    }
                }
            } else if (SwingUtilities.isRightMouseButton(mouseEvent)) {
                this.boly.aam(mouseEvent);
            }
        }
    }
}

