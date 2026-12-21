// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class nvl
extends JMenu {
    nvg bvzi;
    private JMenuItem bvzp = new JMenuItem("Cascade");
    private JMenuItem bvzq = new JMenuItem("Tile");
    private JMenuItem bvzr = new JMenuItem("Restore Workspace");
    private JMenuItem bvzs = new JMenuItem("Save Workspace");

    public nvl(nvg nvg2) {
        this.bvzi = nvg2;
        this.setText("Window");
        this.bvzp.addActionListener(new nvm(this));
        this.bvzq.addActionListener(new nvn(this));
        this.bvzr.addActionListener(new nvo(this));
        this.bvzs.addActionListener(new nvp(this));
        this.addMenuListener(new nvq(this));
    }

    void syt() {
        JInternalFrame[] jInternalFrameArray = this.bvzi.getAllFrames();
        this.add(this.bvzp);
        this.add(this.bvzq);
        this.add(this.bvzr);
        this.add(this.bvzs);
        if (jInternalFrameArray.length > 0) {
            this.addSeparator();
        }
        this.bvzp.setEnabled(jInternalFrameArray.length > 0);
        this.bvzq.setEnabled(jInternalFrameArray.length > 0);
        for (int i = 0; i < jInternalFrameArray.length; ++i) {
            nvs nvs2 = new nvs(this, jInternalFrameArray[i]);
            nvs2.setState(i == 0);
            nvs2.addActionListener(new nvr(this));
            nvs2.setIcon(jInternalFrameArray[i].getFrameIcon());
            this.add(nvs2);
        }
    }
}

