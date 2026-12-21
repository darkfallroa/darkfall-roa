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

public abstract class dqj
extends JInternalFrame {
    protected Dimension ezO = new Dimension(250, 200);
    protected JPanel ezP = new JPanel();
    protected JPanel ezQ = new JPanel();
    protected JPanel ezR = new JPanel();
    protected BorderLayout ezS = new BorderLayout();
    protected BorderLayout ezT = new BorderLayout();
    protected BorderLayout ezU = new BorderLayout();
    protected FlowLayout dx = new FlowLayout();
    protected JButton Nv = new JButton();
    protected JButton Ns = new JButton();
    protected JButton ezV = new JButton();
    private boolean ezW = true;

    public dqj(boolean bl2) {
        this.ezW = bl2;
        this.bX();
    }

    public dqj() {
        this.bX();
    }

    private void bX() {
        this.setTitle("SFPlainDialog");
        this.setClosable(false);
        this.setResizable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(2);
        this.setMinimumSize(this.ezO);
        this.getContentPane().setLayout(this.ezS);
        this.ezP.setLayout(this.ezT);
        this.ezR.setLayout(this.dx);
        this.dx.setAlignment(0);
        this.ezQ.setLayout(this.ezU);
        this.getContentPane().add((Component)this.ezP, "Center");
        this.ezP.add((Component)this.ezR, "South");
        if (this.ezW) {
            this.Nv.setToolTipText("Close dialog and apply changes");
            this.Nv.setText("OK");
            this.Nv.addActionListener(new ieu(this));
            this.Ns.setToolTipText("Discard changes since last apply");
            this.Ns.setText("Cancel");
            this.Ns.addActionListener(new ies(this));
            this.ezV.setToolTipText("Apply changes");
            this.ezV.setText("Apply");
            this.ezV.addActionListener(new ier(this));
            this.ezR.add((Component)this.Nv, null);
            this.ezR.add((Component)this.Ns, null);
            this.ezR.add((Component)this.ezV, null);
        }
        this.ezP.add((Component)this.ezQ, "Center");
        this.pack();
    }

    public boolean asK() {
        return this.ezW;
    }

    public void setControlButtonsAreShown(boolean bl2) {
        this.ezW = bl2;
    }

    protected void e(ActionEvent actionEvent) {
        this.qx();
        this.dispose();
    }

    protected void f(ActionEvent actionEvent) {
        this.qx();
    }

    protected void g(ActionEvent actionEvent) {
        this.dispose();
    }

    protected void qx() {
        dkh.c(5, "spenefett.worldbuilder.gui.component.SFPlainDialog", "ApplyChanges() : Applying no changes here!");
    }
}

