// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.DefaultDesktopManager;
import javax.swing.JComponent;
import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import javax.swing.JViewport;

class hcf
extends DefaultDesktopManager {
    private cjy fsO;

    public hcf(cjy cjy2) {
        this.fsO = cjy2;
    }

    @Override
    public void endResizingFrame(JComponent jComponent) {
        super.endResizingFrame(jComponent);
        this.bog();
    }

    @Override
    public void endDraggingFrame(JComponent jComponent) {
        super.endDraggingFrame(jComponent);
        this.bog();
    }

    public void boe() {
        JScrollPane jScrollPane = this.getScrollPane();
        int n2 = 0;
        int n3 = 0;
        Insets insets = this.bof();
        if (jScrollPane != null) {
            Dimension dimension = jScrollPane.getVisibleRect().getSize();
            if (jScrollPane.getBorder() != null) {
                dimension.setSize(dimension.getWidth() - (double)insets.left - (double)insets.right, dimension.getHeight() - (double)insets.top - (double)insets.bottom);
            }
            dimension.setSize(dimension.getWidth() - 20.0, dimension.getHeight() - 20.0);
            this.fsO.af(n2, n3);
            jScrollPane.invalidate();
            jScrollPane.validate();
        }
    }

    private Insets bof() {
        JScrollPane jScrollPane = this.getScrollPane();
        if (jScrollPane == null) {
            return new Insets(0, 0, 0, 0);
        }
        return this.getScrollPane().getBorder().getBorderInsets(jScrollPane);
    }

    private JScrollPane getScrollPane() {
        JViewport jViewport;
        if (this.fsO.getParent() instanceof JViewport && (jViewport = (JViewport)this.fsO.getParent()).getParent() instanceof JScrollPane) {
            return (JScrollPane)jViewport.getParent();
        }
        return null;
    }

    protected void bog() {
        int n2 = 0;
        int n3 = 0;
        JScrollPane jScrollPane = this.getScrollPane();
        Insets insets = this.bof();
        if (jScrollPane != null) {
            JInternalFrame[] jInternalFrameArray = this.fsO.getAllFrames();
            for (int i2 = 0; i2 < jInternalFrameArray.length; ++i2) {
                if (jInternalFrameArray[i2].getX() + jInternalFrameArray[i2].getWidth() > n2) {
                    n2 = jInternalFrameArray[i2].getX() + jInternalFrameArray[i2].getWidth();
                }
                if (jInternalFrameArray[i2].getY() + jInternalFrameArray[i2].getHeight() <= n3) continue;
                n3 = jInternalFrameArray[i2].getY() + jInternalFrameArray[i2].getHeight();
            }
            Dimension dimension = jScrollPane.getVisibleRect().getSize();
            if (jScrollPane.getBorder() != null) {
                dimension.setSize(dimension.getWidth() - (double)insets.left - (double)insets.right, dimension.getHeight() - (double)insets.top - (double)insets.bottom);
            }
            if ((double)n2 <= dimension.getWidth()) {
                n2 = (int)dimension.getWidth() - 20;
            }
            if ((double)n3 <= dimension.getHeight()) {
                n3 = (int)dimension.getHeight() - 20;
            }
            this.fsO.af(n2, n3);
            jScrollPane.invalidate();
            jScrollPane.validate();
        }
    }
}

