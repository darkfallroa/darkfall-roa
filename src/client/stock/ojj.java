// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JPanel;

public class ojj
extends nzd {
    nxx bxie;
    JButton bxif = new JButton("Clear Log");

    public ojj() {
        super(false);
        this.setPreferredSize(new Dimension(800, 230));
        this.setTitle("Debug Message Log Dialog");
        this.initialize();
        this.pack();
    }

    private void initialize() {
        this.bwhv.setLayout(new BorderLayout());
        Vector vector = new Vector();
        this.bxie = new nxx(vector, "Debug Message Log", false);
        this.bwhv.add((Component)this.bxie, "Center");
        JPanel jPanel = new JPanel(new FlowLayout(0));
        this.bxif.addActionListener(new ojk(this));
        jPanel.add(this.bxif);
        this.bwhv.add((Component)jPanel, "South");
    }

    public void aco(ActionEvent actionEvent) {
        this.bxie.clear();
    }

    public void aac(gxh gxh2) {
        this.bxie.ael(gxh2.lot());
    }

    public void aad(hhc hhc2) {
        this.bxie.ael(hhc2);
    }

    public void bwc(String string) {
        this.bxie.ael(string);
    }
}

