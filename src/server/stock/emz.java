// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class emz
extends JMenu {
    private cjy fsO;
    private JMenuItem fsP = new JMenuItem("Cascade");
    private JMenuItem fsQ = new JMenuItem("Tile");
    private JMenuItem fsR = new JMenuItem("Restore Workspace");
    private JMenuItem fsS = new JMenuItem("Save Workspace");

    public emz(cjy cjy2) {
        this.fsO = cjy2;
        this.setText("Window");
        this.fsP.addActionListener(new hfy(this));
        this.fsQ.addActionListener(new hfx(this));
        this.fsR.addActionListener(new hfw(this));
        this.fsS.addActionListener(new hfu(this));
        this.addMenuListener(new hft(this));
    }

    private void aET() {
        JInternalFrame[] jInternalFrameArray = this.fsO.getAllFrames();
        this.add(this.fsP);
        this.add(this.fsQ);
        this.add(this.fsR);
        this.add(this.fsS);
        if (jInternalFrameArray.length > 0) {
            this.addSeparator();
        }
        this.fsP.setEnabled(jInternalFrameArray.length > 0);
        this.fsQ.setEnabled(jInternalFrameArray.length > 0);
        for (int i2 = 0; i2 < jInternalFrameArray.length; ++i2) {
            bxd bxd2 = new bxd(this, jInternalFrameArray[i2]);
            bxd2.setState(i2 == 0);
            bxd2.addActionListener(new hfs(this));
            bxd2.setIcon(jInternalFrameArray[i2].getFrameIcon());
            this.add(bxd2);
        }
    }

    static /* synthetic */ cjy a(emz emz2) {
        return emz2.fsO;
    }

    static /* synthetic */ void b(emz emz2) {
        emz2.aET();
    }
}

