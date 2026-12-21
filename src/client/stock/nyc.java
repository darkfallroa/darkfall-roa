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

public class nyc
extends JPanel {
    boolean bwbu = false;
    private JCheckBox bwfs = new JCheckBox();
    private FlowLayout bwbw = new FlowLayout(0);
    private boolean bwbx = true;

    public nyc() {
        this("no label", false, false);
    }

    public nyc(String string, boolean bl) {
        this(string, bl, true);
    }

    public nyc(String string, boolean bl, boolean bl2) {
        this.bwbx = bl2;
        if (this.bwbx) {
            this.setBorder(BorderFactory.createEtchedBorder());
        }
        this.bwfs.setBorder(BorderFactory.createLoweredBevelBorder());
        this.bwfs.setText(string);
        this.bwfs.addChangeListener(new nyd(this));
        this.bwfs.setSelected(bl);
        this.setLayout(this.bwbw);
        this.add((Component)this.bwfs, null);
    }

    public String ter() {
        return this.bwfs.getText();
    }

    public void bvb(String string) {
        this.bwfs.setText(string);
    }

    public boolean nbh() {
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }

    public boolean tfp() {
        return this.bwfs.isSelected();
    }

    public void bqs(boolean bl) {
        this.bwfs.setSelected(bl);
    }

    public void aaa(ChangeListener changeListener) {
        if (this.bwfs != null) {
            this.bwfs.addChangeListener(changeListener);
        }
    }

    public void aac(ActionListener actionListener) {
        if (this.bwfs != null) {
            this.bwfs.addActionListener(actionListener);
        }
    }
}

