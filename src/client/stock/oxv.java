// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Graphics;
import javax.swing.JLabel;

class oxv
extends JLabel {
    final /* synthetic */ oxh bzao;

    oxv(oxh oxh2) {
        this.bzao = oxh2;
    }

    @Override
    public void paintComponent(Graphics graphics) {
        int n;
        int n2;
        super.paintComponent(graphics);
        graphics.drawImage(this.bzao.byxu, 0, 0, this);
        if (this.bzao.byxz) {
            for (n2 = 0; n2 < this.bzao.byzj.length; ++n2) {
                for (n = 0; n < this.bzao.byzj.length; ++n) {
                    if (this.bzao.byzj[n2][n] == 0) continue;
                    int n3 = n2 * 24;
                    int n4 = n * 24;
                    graphics.setColor(this.bzao.byxy);
                    graphics.fillRect(n3 + 0, n4 + 0, 24, 24);
                }
            }
        }
        if (this.bzao.byya && this.bzao.byxw != null) {
            n2 = this.bzao.byxw.x * 24;
            n = this.bzao.byxw.y * 24;
            graphics.setColor(this.bzao.byhr);
            graphics.drawRoundRect(n2 + 0, n + 0, 24, 24, 2, 2);
        }
    }
}

