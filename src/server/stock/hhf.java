// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class hhf
extends JPanel {
    private boolean awK = false;
    private JLabel dv = new JLabel();
    private JTextField dSm = new JTextField(2);
    private FlowLayout dx = new FlowLayout();
    private Dimension cpn = new Dimension(30, 20);

    public hhf(String string, String string2) {
        this.dv.setText(string);
        this.dSm.setBorder(BorderFactory.createLoweredBevelBorder());
        this.dSm.setText(string2);
        this.dSm.addKeyListener(new cbd(this, null));
        this.setLayout(this.dx);
        this.add((Component)this.dv, null);
        this.add((Component)this.dSm, null);
    }

    public String aW() {
        return this.dv.getText();
    }

    public String ait() {
        return this.dSm.getText();
    }

    public void k(String string) {
        this.dSm.setText(string);
    }

    public boolean hasChanged() {
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }

    static /* synthetic */ boolean a(hhf hhf2, boolean bl2) {
        hhf2.awK = bl2;
        return hhf2.awK;
    }
}

