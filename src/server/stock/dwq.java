// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.event.ChangeListener;

public class dwq
extends JPanel {
    private boolean awK = false;
    private JCheckBox aMJ = new JCheckBox();
    private FlowLayout dx = new FlowLayout(0);
    private boolean dy = true;

    public dwq() {
        this("no label", false, false);
    }

    public dwq(String string, boolean bl2) {
        this(string, bl2, true);
    }

    public dwq(String string, boolean bl2, boolean bl3) {
        this.dy = bl3;
        if (this.dy) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
        this.aMJ.setBorder(BorderFactory.createLoweredBevelBorder());
        this.aMJ.setText(string);
        this.aMJ.addChangeListener(new gxt(this, null));
        this.aMJ.setSelected(bl2);
        this.setLayout(this.dx);
        this.add((Component)this.aMJ, null);
    }

    public String ait() {
        return this.aMJ.getText();
    }

    public void k(String string) {
        this.aMJ.setText(string);
    }

    public boolean hasChanged() {
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }

    public boolean awL() {
        return this.aMJ.isSelected();
    }

    public void gs(boolean bl2) {
        this.aMJ.setSelected(bl2);
    }

    public void addChangeListener(ChangeListener changeListener) {
        if (this.aMJ != null) {
            this.aMJ.addChangeListener(changeListener);
        }
    }

    public void f(ActionListener actionListener) {
        if (this.aMJ != null) {
            this.aMJ.addActionListener(actionListener);
        }
    }

    static /* synthetic */ boolean a(dwq dwq2, boolean bl2) {
        dwq2.awK = bl2;
        return dwq2.awK;
    }
}

