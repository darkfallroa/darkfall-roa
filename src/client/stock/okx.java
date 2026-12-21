// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.Icon;
import javax.swing.UIManager;

public class okx
implements Icon {
    public static final int bxmb = 0;
    public static final int bxmc = 1;
    private static final int bxmd = 11;
    private Color bxme;
    private Color bxmf;
    private Color bxmg;
    private int ezm;
    private int bxmh;

    public okx(int n, boolean bl, boolean bl2) {
        if (bl) {
            if (bl2) {
                this.aaa(UIManager.getColor("controlLtHighlight"), UIManager.getColor("controlDkShadow"), UIManager.getColor("controlShadow"), 11, n);
            } else {
                this.aaa(UIManager.getColor("controlHighlight"), UIManager.getColor("controlShadow"), UIManager.getColor("control"), 11, n);
            }
        } else if (bl2) {
            this.aaa(UIManager.getColor("controlDkShadow"), UIManager.getColor("controlLtHighlight"), UIManager.getColor("controlShadow"), 11, n);
        } else {
            this.aaa(UIManager.getColor("controlShadow"), UIManager.getColor("controlHighlight"), UIManager.getColor("control"), 11, n);
        }
    }

    public okx(Color color, Color color2, Color color3, int n, int n2) {
        this.aaa(color, color2, color3, n, n2);
    }

    @Override
    public void paintIcon(Component component, Graphics graphics, int n, int n2) {
        switch (this.bxmh) {
            case 1: {
                this.aac(graphics, n, n2);
                break;
            }
            case 0: {
                this.aad(graphics, n, n2);
            }
        }
    }

    @Override
    public int getIconWidth() {
        return this.ezm;
    }

    @Override
    public int getIconHeight() {
        return this.ezm;
    }

    private void aaa(Color color, Color color2, Color color3, int n, int n2) {
        this.bxme = color;
        this.bxmf = color2;
        this.bxmg = color3;
        this.ezm = n;
        this.bxmh = n2;
    }

    private void aac(Graphics graphics, int n, int n2) {
        graphics.setColor(this.bxme);
        graphics.drawLine(n, n2, n + this.ezm - 1, n2);
        graphics.drawLine(n, n2 + 1, n + this.ezm - 3, n2 + 1);
        graphics.setColor(this.bxmf);
        graphics.drawLine(n + this.ezm - 2, n2 + 1, n + this.ezm - 1, n2 + 1);
        int n3 = n + 1;
        int n4 = n2 + 2;
        int n5 = this.ezm - 6;
        while (n4 + 1 < n2 + this.ezm) {
            graphics.setColor(this.bxme);
            graphics.drawLine(n3, n4, n3 + 1, n4);
            graphics.drawLine(n3, n4 + 1, n3 + 1, n4 + 1);
            if (0 < n5) {
                graphics.setColor(this.bxmg);
                graphics.drawLine(n3 + 2, n4, n3 + 1 + n5, n4);
                graphics.drawLine(n3 + 2, n4 + 1, n3 + 1 + n5, n4 + 1);
            }
            graphics.setColor(this.bxmf);
            graphics.drawLine(n3 + n5 + 2, n4, n3 + n5 + 3, n4);
            graphics.drawLine(n3 + n5 + 2, n4 + 1, n3 + n5 + 3, n4 + 1);
            ++n3;
            n4 += 2;
            n5 -= 2;
        }
        graphics.setColor(this.bxme);
        graphics.drawLine(n + this.ezm / 2, n2 + this.ezm - 1, n + this.ezm / 2, n2 + this.ezm - 1);
    }

    private void aad(Graphics graphics, int n, int n2) {
        graphics.setColor(this.bxme);
        int n3 = n + this.ezm / 2;
        graphics.drawLine(n3, n2, n3, n2);
        --n3;
        int n4 = n2 + 1;
        int n5 = 0;
        while (n4 + 3 < n2 + this.ezm) {
            graphics.setColor(this.bxme);
            graphics.drawLine(n3, n4, n3 + 1, n4);
            graphics.drawLine(n3, n4 + 1, n3 + 1, n4 + 1);
            if (0 < n5) {
                graphics.setColor(this.bxmg);
                graphics.drawLine(n3 + 2, n4, n3 + 1 + n5, n4);
                graphics.drawLine(n3 + 2, n4 + 1, n3 + 1 + n5, n4 + 1);
            }
            graphics.setColor(this.bxmf);
            graphics.drawLine(n3 + n5 + 2, n4, n3 + n5 + 3, n4);
            graphics.drawLine(n3 + n5 + 2, n4 + 1, n3 + n5 + 3, n4 + 1);
            --n3;
            n4 += 2;
            n5 += 2;
        }
        graphics.setColor(this.bxme);
        graphics.drawLine(n, n2 + this.ezm - 3, n + 1, n2 + this.ezm - 3);
        graphics.setColor(this.bxmf);
        graphics.drawLine(n + 2, n2 + this.ezm - 2, n + this.ezm - 1, n2 + this.ezm - 2);
        graphics.drawLine(n, n2 + this.ezm - 1, n + this.ezm, n2 + this.ezm - 1);
    }
}

