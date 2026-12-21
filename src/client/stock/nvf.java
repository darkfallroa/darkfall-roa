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

class nvf
extends DefaultDesktopManager {
    private nvg bvzi;

    public nvf(nvg nvg2) {
        this.bvzi = nvg2;
    }

    @Override
    public void endResizingFrame(JComponent jComponent) {
        super.endResizingFrame(jComponent);
        this.syo();
    }

    @Override
    public void endDraggingFrame(JComponent jComponent) {
        super.endDraggingFrame(jComponent);
        this.syo();
    }

    public void syl() {
        JScrollPane jScrollPane = this.syn();
        int n = 0;
        int n2 = 0;
        Insets insets = this.sym();
        if (jScrollPane != null) {
            Dimension dimension = jScrollPane.getVisibleRect().getSize();
            if (jScrollPane.getBorder() != null) {
                dimension.setSize(dimension.getWidth() - (double)insets.left - (double)insets.right, dimension.getHeight() - (double)insets.top - (double)insets.bottom);
            }
            dimension.setSize(dimension.getWidth() - 20.0, dimension.getHeight() - 20.0);
            this.bvzi.akh(n, n2);
            jScrollPane.invalidate();
            jScrollPane.validate();
        }
    }

    private Insets sym() {
        JScrollPane jScrollPane = this.syn();
        if (jScrollPane == null) {
            return new Insets(0, 0, 0, 0);
        }
        return this.syn().getBorder().getBorderInsets(jScrollPane);
    }

    private JScrollPane syn() {
        JViewport jViewport;
        if (this.bvzi.getParent() instanceof JViewport && (jViewport = (JViewport)this.bvzi.getParent()).getParent() instanceof JScrollPane) {
            return (JScrollPane)jViewport.getParent();
        }
        return null;
    }

    protected void syo() {
        int n = 0;
        int n2 = 0;
        JScrollPane jScrollPane = this.syn();
        Insets insets = this.sym();
        if (jScrollPane != null) {
            JInternalFrame[] jInternalFrameArray = this.bvzi.getAllFrames();
            for (int i = 0; i < jInternalFrameArray.length; ++i) {
                if (jInternalFrameArray[i].getX() + jInternalFrameArray[i].getWidth() > n) {
                    n = jInternalFrameArray[i].getX() + jInternalFrameArray[i].getWidth();
                }
                if (jInternalFrameArray[i].getY() + jInternalFrameArray[i].getHeight() <= n2) continue;
                n2 = jInternalFrameArray[i].getY() + jInternalFrameArray[i].getHeight();
            }
            Dimension dimension = jScrollPane.getVisibleRect().getSize();
            if (jScrollPane.getBorder() != null) {
                dimension.setSize(dimension.getWidth() - (double)insets.left - (double)insets.right, dimension.getHeight() - (double)insets.top - (double)insets.bottom);
            }
            if ((double)n <= dimension.getWidth()) {
                n = (int)dimension.getWidth() - 20;
            }
            if ((double)n2 <= dimension.getHeight()) {
                n2 = (int)dimension.getHeight() - 20;
            }
            this.bvzi.akh(n, n2);
            jScrollPane.invalidate();
            jScrollPane.validate();
        }
    }
}

