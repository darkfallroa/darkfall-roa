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

public class ajn
extends BasicFileChooserUI.DoubleClickListener {
    JList list;
    final /* synthetic */ hqc aDf;

    public ajn(hqc hqc2, JList jList) {
        this.aDf = hqc2;
        super(hqc2, jList);
        this.list = jList;
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        MouseListener[] mouseListenerArray = this.list.getMouseListeners();
        for (int i2 = 0; i2 < mouseListenerArray.length; ++i2) {
            if (!(mouseListenerArray[i2] instanceof MetalFileChooserUI.SingleClickListener)) continue;
        }
        super.mouseEntered(mouseEvent);
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        super.mouseClicked(mouseEvent);
        jtz jtz2 = this.aDf.aOg.lR();
        if (SwingUtilities.isLeftMouseButton(mouseEvent) && mouseEvent.getClickCount() == 2) {
            if (krn.a(this.aDf.aOg) != null) {
                krn.a(this.aDf.aOg).a(this.aDf.aOg, jtz2);
            } else if (krn.b(this.aDf.aOg) != null) {
                if (jtz2 != null && jtz2.isFile()) {
                    jtz jtz3 = jtz2;
                    if (dvi.I(jtz3)) {
                        dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : Object [" + jtz3.getName() + "] is blacklisted!");
                        int n2 = JOptionPane.showConfirmDialog(krn.b(this.aDf.aOg), "Are you sure you want to load this blacklisted file (" + jtz3.getName() + ")", "Blacklisted file", 0);
                        if (n2 == 1) {
                            return;
                        }
                    }
                    gky gky2 = (gky)krn.b(this.aDf.aOg).g(4097);
                    gky2.hD(bvd.cVT);
                    gky2.l(bvd.cUO);
                    gky2.wu(1);
                    gky2.setFileName(jtz3.getAbsolutePath().toLowerCase());
                    krn.b(this.aDf.aOg).a(gky2);
                    act.ahk = this.aDf.aOg.cfs();
                }
            } else {
                dkh.c(0, this.getClass().getName(), "mouseClicked() : WBDESKTOP IS NULL!");
            }
        }
        if (SwingUtilities.isRightMouseButton(mouseEvent) && mouseEvent.getClickCount() == 1 && jtz2 != null) {
            krn.c(this.aDf.aOg).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
        }
    }
}

