// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.beans.PropertyVetoException;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;

public class cjy
extends JDesktopPane {
    private static int dHa = 20;
    private hcf dHb = new hcf(this);

    public cjy() {
        this.setDesktopManager(this.dHb);
        this.setDragMode(1);
    }

    @Override
    public void setBounds(int n2, int n3, int n4, int n5) {
        super.setBounds(n2, n3, n4, n5);
        this.aeB();
    }

    public Component c(JInternalFrame jInternalFrame) {
        Point point;
        JInternalFrame[] jInternalFrameArray = this.getAllFrames();
        Component component = super.add(jInternalFrame);
        this.aeB();
        if (jInternalFrameArray.length > 0) {
            point = jInternalFrameArray[0].getLocation();
            point.x += dHa;
            point.y += dHa;
        } else {
            point = new Point(0, 0);
        }
        jInternalFrame.setLocation(point.x, point.y);
        if (jInternalFrame.isResizable()) {
            int n2 = this.getWidth() - this.getWidth() / 3;
            int n3 = this.getHeight() - this.getHeight() / 3;
            if ((double)n2 < jInternalFrame.getMinimumSize().getWidth()) {
                n2 = (int)jInternalFrame.getMinimumSize().getWidth();
            }
            if ((double)n3 < jInternalFrame.getMinimumSize().getHeight()) {
                n3 = (int)jInternalFrame.getMinimumSize().getHeight();
            }
            jInternalFrame.setSize(n2, n3);
        }
        this.moveToFront(jInternalFrame);
        jInternalFrame.setVisible(true);
        try {
            jInternalFrame.setSelected(true);
        }
        catch (PropertyVetoException propertyVetoException) {
            jInternalFrame.toBack();
        }
        return component;
    }

    @Override
    public void remove(Component component) {
        super.remove(component);
        this.aeB();
    }

    public void aez() {
        int n2 = 0;
        int n3 = 0;
        JInternalFrame[] jInternalFrameArray = this.getAllFrames();
        this.dHb.boe();
        int n4 = this.getBounds().height - 5 - jInternalFrameArray.length * dHa;
        int n5 = this.getBounds().width - 5 - jInternalFrameArray.length * dHa;
        for (int i2 = jInternalFrameArray.length - 1; i2 >= 0; --i2) {
            jInternalFrameArray[i2].setSize(n5, n4);
            jInternalFrameArray[i2].setLocation(n2, n3);
            n2 += dHa;
            n3 += dHa;
        }
    }

    public void aeA() {
        JInternalFrame[] jInternalFrameArray = this.getAllFrames();
        this.dHb.boe();
        int n2 = this.getBounds().height / jInternalFrameArray.length;
        int n3 = 0;
        for (int i2 = 0; i2 < jInternalFrameArray.length; ++i2) {
            jInternalFrameArray[i2].setSize(this.getBounds().width, n2);
            jInternalFrameArray[i2].setLocation(0, n3);
            n3 += n2;
        }
    }

    public void a(Dimension dimension) {
        this.setMinimumSize(dimension);
        this.setMaximumSize(dimension);
        this.setPreferredSize(dimension);
    }

    public void af(int n2, int n3) {
        this.a(new Dimension(n2, n3));
    }

    private void aeB() {
        if (this.getParent() != null && this.isVisible()) {
            this.dHb.bog();
        }
    }
}

