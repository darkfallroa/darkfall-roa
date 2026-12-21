// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.JLabel;

public class onr
implements FocusListener {
    public JLabel bxsp;
    private Color bxsq = Color.BLACK;
    private Color bxsr = Color.WHITE;
    private Color bxss = new Color(241, 239, 226);

    @Override
    public void focusGained(FocusEvent focusEvent) {
        if (this.bxsp != null) {
            this.bxsp.setBackground(this.bxsq);
            this.bxsp.setForeground(this.bxsr);
        }
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.bxsp != null) {
            this.bxsp.setBackground(this.bxss);
            this.bxsp.setForeground(this.bxsq);
        }
    }

    public onr(JLabel jLabel) {
        this.bxsp = jLabel;
    }

    public void aaa(JLabel jLabel) {
        this.bxsp = jLabel;
    }
}

