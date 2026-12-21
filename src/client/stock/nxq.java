// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicFileChooserUI;
import javax.swing.plaf.metal.MetalFileChooserUI;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class nxq
extends BasicFileChooserUI.DoubleClickListener {
    JList bwfb;
    final /* synthetic */ nxp bwfc;

    public nxq(nxp nxp2, JList jList) {
        this.bwfc = nxp2;
        super(nxp2, jList);
        this.bwfb = jList;
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        MouseListener[] mouseListenerArray = this.bwfb.getMouseListeners();
        for (int i = 0; i < mouseListenerArray.length; ++i) {
            if (!(mouseListenerArray[i] instanceof MetalFileChooserUI.SingleClickListener)) continue;
        }
        super.mouseEntered(mouseEvent);
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        super.mouseClicked(mouseEvent);
        lqo lqo2 = this.bwfc.bwfa.tfa();
        if (SwingUtilities.isLeftMouseButton(mouseEvent) && mouseEvent.getClickCount() == 2) {
            if (this.bwfc.bwfa.bwdo != null) {
                this.bwfc.bwfa.bwdo.aaa(this.bwfc.bwfa, lqo2);
            } else if (this.bwfc.bwfa.bwdk != null) {
                if (lqo2 != null && lqo2.isFile()) {
                    lqo lqo3 = lqo2;
                    if (pxi.acn(lqo3)) {
                        nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : Object [" + lqo3.getName() + "] is blacklisted!");
                        int n = JOptionPane.showConfirmDialog(this.bwfc.bwfa.bwdk, "Are you sure you want to load this blacklisted file (" + lqo3.getName() + ")", "Blacklisted file", 0);
                        if (n == 1) {
                            return;
                        }
                    }
                    hge hge2 = (hge)this.bwfc.bwfa.bwdk.aac(4097);
                    hge2.bfa(net.boyu);
                    hge2.aal(net.bowf);
                    hge2.cvj(1);
                    hge2.setFileName(lqo3.getAbsolutePath().toLowerCase());
                    this.bwfc.bwfa.bwdk.aaa(hge2);
                    SFWorldbuilderGlobals.bvyd = this.bwfc.bwfa.tfb();
                }
            } else {
                nhv.aav(0, this.getClass().getName(), "mouseClicked() : WBDESKTOP IS NULL!");
            }
        }
        if (SwingUtilities.isRightMouseButton(mouseEvent) && mouseEvent.getClickCount() == 1 && lqo2 != null) {
            this.bwfc.bwfa.bwdl.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
        }
    }
}

