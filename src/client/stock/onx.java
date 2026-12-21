// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class onx
extends JTabbedPane {
    public onx(boolean bl) {
        System.out.println("*** Power User :" + bl);
        if (!bl) {
            this.setEnabled(false);
        }
    }

    public void aaa(String string, JPanel jPanel) {
        this.addTab(string, jPanel);
    }

    public void tog() {
        if (this.toi()) {
            int n = this.getSelectedIndex();
            if (n < this.getTabCount() - 1) {
                int n2 = n + 1;
                this.setSelectedIndex(n2);
            } else {
                this.setSelectedIndex(0);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Validation Failed.\nPlease Check if Everything Filled Correctly", "Error", 0);
        }
    }

    public void toh() {
        int n = this.getSelectedIndex();
        if (n > 0) {
            int n2 = n - 1;
            this.setSelectedIndex(n2);
        }
    }

    private boolean toi() {
        return true;
    }

    public boolean toj() {
        return this.getSelectedIndex() == this.getTabCount() - 1;
    }
}

