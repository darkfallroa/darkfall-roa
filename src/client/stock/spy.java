// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

final class spy
extends JPanel {
    int cyvu = -1;
    int cyvv = -1;
    final /* synthetic */ spr cyvw;

    spy(spr spr2) {
        this.cyvw = spr2;
        this.setBackground(Color.BLACK);
        this.addMouseListener(new spz(this, spr2));
        this.addMouseMotionListener(new sqa(this, spr2));
    }

    private int yug() {
        return Math.min(this.getWidth(), this.getHeight());
    }

    private int fsx(int n) {
        return n * 70 / Math.max(1, this.yug());
    }

    private int fsy(int n) {
        return n * 70 / Math.max(1, this.yug());
    }

    void aaw(MouseEvent mouseEvent) {
        if (this.cyvw.cyvl == null) {
            return;
        }
        int n = this.fsx(mouseEvent.getX());
        int n2 = this.fsy(mouseEvent.getY());
        if (n < 0 || n2 < 0 || n >= 70 || n2 >= 70) {
            this.cyvw.cyvd.setText(" ");
            return;
        }
        float f = spq.fsv(n);
        float f2 = spq.fsw(n2);
        this.cyvw.cyvd.setText("   quad [" + n + "," + n2 + "]  local " + Math.round(f) + ", " + Math.round(f2) + (this.cyvw.cyvm[n][n2] ? "   below sea" : "") + (this.cyvw.cyvn[n][n2] ? "   cave under" : ""));
    }

    void aax(MouseEvent mouseEvent) {
        boolean bl;
        if (this.cyvw.cyvl == null) {
            return;
        }
        int n = this.fsx(mouseEvent.getX());
        int n2 = this.fsy(mouseEvent.getY());
        if (n < 0 || n2 < 0 || n >= 70 || n2 >= 70) {
            return;
        }
        if (n == this.cyvu && n2 == this.cyvv) {
            return;
        }
        this.cyvu = n;
        this.cyvv = n2;
        boolean bl2 = bl = !SwingUtilities.isRightMouseButton(mouseEvent);
        if (this.cyvw.cyvl[n][n2] != bl) {
            this.cyvw.cyvl[n][n2] = bl;
            this.cyvw.cdpl = true;
        }
        this.aaw(mouseEvent);
        this.repaint();
    }

    @Override
    public void paintComponent(Graphics graphics) {
        int n;
        int n2;
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D)graphics;
        int n3 = this.yug();
        if (this.cyvw.cyvk == null || this.cyvw.cyvl == null) {
            graphics2D.setColor(Color.LIGHT_GRAY);
            graphics2D.drawString("Load a tile to begin.", 12, 20);
            return;
        }
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        graphics2D.drawImage(this.cyvw.cyvk, 0, 0, n3, n3, null);
        float f = (float)n3 / 70.0f;
        for (n2 = 0; n2 < 70; ++n2) {
            for (n = 0; n < 70; ++n) {
                int n4 = Math.round((float)n2 * f);
                int n5 = Math.round((float)n * f);
                int n6 = Math.round((float)(n2 + 1) * f) - n4;
                int n7 = Math.round((float)(n + 1) * f) - n5;
                if (this.cyvw.cyvl[n2][n]) {
                    graphics2D.setColor(new Color(60, 150, 255, 90));
                    graphics2D.fillRect(n4, n5, n6, n7);
                } else {
                    graphics2D.setColor(new Color(255, 80, 60, 70));
                    graphics2D.drawLine(n4, n5, n4 + n6, n5 + n7);
                    graphics2D.drawLine(n4 + n6, n5, n4, n5 + n7);
                }
                if (this.cyvw.cyve.isSelected() && this.cyvw.cyvm[n2][n] && !this.cyvw.cyvl[n2][n]) {
                    graphics2D.setColor(new Color(255, 220, 40, 150));
                    graphics2D.drawRect(n4 + 1, n5 + 1, n6 - 3, n7 - 3);
                }
                if (!this.cyvw.cyvf.isSelected() || !this.cyvw.cyvn[n2][n]) continue;
                graphics2D.setColor(new Color(255, 140, 255, 190));
                graphics2D.fillOval(n4 + n6 / 2 - 2, n5 + n7 / 2 - 2, 4, 4);
            }
        }
        if (this.cyvw.cyvg.isSelected()) {
            graphics2D.setColor(new Color(255, 255, 255, 40));
            for (n2 = 0; n2 <= 70; ++n2) {
                n = Math.round((float)n2 * f);
                graphics2D.drawLine(n, 0, n, n3);
                graphics2D.drawLine(0, n, n3, n);
            }
        }
    }
}

