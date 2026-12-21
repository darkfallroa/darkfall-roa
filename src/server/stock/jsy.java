// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.JLabel;

public class jsy
implements FocusListener {
    public JLabel jPO;
    private Color jPP = Color.BLACK;
    private Color jPQ = Color.WHITE;
    private Color jPR = new Color(241, 239, 226);

    @Override
    public void focusGained(FocusEvent focusEvent) {
        if (this.jPO != null) {
            this.jPO.setBackground(this.jPP);
            this.jPO.setForeground(this.jPQ);
        }
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.jPO != null) {
            this.jPO.setBackground(this.jPR);
            this.jPO.setForeground(this.jPP);
        }
    }

    public jsy(JLabel jLabel) {
        this.jPO = jLabel;
    }

    public void a(JLabel jLabel) {
        this.jPO = jLabel;
    }
}

