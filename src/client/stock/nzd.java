// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;

public abstract class nzd
extends JInternalFrame {
    protected Dimension bwht = new Dimension(250, 200);
    protected JPanel bwhu = new JPanel();
    protected JPanel bwhv = new JPanel();
    protected JPanel bwhw = new JPanel();
    protected BorderLayout bwhx = new BorderLayout();
    protected BorderLayout bwhy = new BorderLayout();
    protected BorderLayout bwhz = new BorderLayout();
    protected FlowLayout bwbw = new FlowLayout();
    protected JButton bwcz = new JButton();
    protected JButton bojf = new JButton();
    protected JButton bwia = new JButton();
    private boolean bwib = true;

    public nzd(boolean bl) {
        this.bwib = bl;
        this.tge();
    }

    public nzd() {
        this.tge();
    }

    private void tge() {
        this.setTitle("SFPlainDialog");
        this.setClosable(false);
        this.setResizable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(2);
        this.setMinimumSize(this.bwht);
        this.getContentPane().setLayout(this.bwhx);
        this.bwhu.setLayout(this.bwhy);
        this.bwhw.setLayout(this.bwbw);
        this.bwbw.setAlignment(0);
        this.bwhv.setLayout(this.bwhz);
        this.getContentPane().add((Component)this.bwhu, "Center");
        this.bwhu.add((Component)this.bwhw, "South");
        if (this.bwib) {
            this.bwcz.setToolTipText("Close dialog and apply changes");
            this.bwcz.setText("OK");
            this.bwcz.addActionListener(new nze(this));
            this.bojf.setToolTipText("Discard changes since last apply");
            this.bojf.setText("Cancel");
            this.bojf.addActionListener(new nzf(this));
            this.bwia.setToolTipText("Apply changes");
            this.bwia.setText("Apply");
            this.bwia.addActionListener(new nzg(this));
            this.bwhw.add((Component)this.bwcz, null);
            this.bwhw.add((Component)this.bojf, null);
            this.bwhw.add((Component)this.bwia, null);
        }
        this.bwhu.add((Component)this.bwhv, "Center");
        this.pack();
    }

    public boolean tgf() {
        return this.bwib;
    }

    public void bqu(boolean bl) {
        this.bwib = bl;
    }

    protected void aaj(ActionEvent actionEvent) {
        this.tgg();
        this.dispose();
    }

    protected void aao(ActionEvent actionEvent) {
        this.tgg();
    }

    protected void aak(ActionEvent actionEvent) {
        this.dispose();
    }

    protected void tgg() {
        nhv.aav(5, "spenefett.worldbuilder.gui.component.SFPlainDialog", "ApplyChanges() : Applying no changes here!");
    }
}

