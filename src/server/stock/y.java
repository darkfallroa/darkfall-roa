// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import javax.swing.JWindow;

public class y
extends JWindow {
    Image as;

    public y(Frame frame, Image image) {
        super(frame);
        this.as = image;
        this.setSize(650, 488);
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        Rectangle rectangle = this.getBounds();
        this.setLocation((dimension.width - rectangle.width) / 2, (dimension.height - rectangle.height) / 2);
        this.setVisible(true);
    }

    @Override
    public void paint(Graphics graphics) {
        if (this.as != null) {
            graphics.drawImage(this.as, 0, 0, this);
        }
    }
}

