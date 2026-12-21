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

public class fws
extends dqj {
    lpf gXg;
    JButton gXh = new JButton("Clear Log");

    public fws() {
        super(false);
        this.setPreferredSize(new Dimension(800, 230));
        this.setTitle("Debug Message Log Dialog");
        this.initialize();
        this.pack();
    }

    private void initialize() {
        this.ezQ.setLayout(new BorderLayout());
        Vector vector = new Vector();
        this.gXg = new lpf(vector, "Debug Message Log", false);
        this.ezQ.add((Component)this.gXg, "Center");
        JPanel jPanel = new JPanel(new FlowLayout(0));
        this.gXh.addActionListener(new jkd(this));
        jPanel.add(this.gXh);
        this.ezQ.add((Component)jPanel, "South");
    }

    public void bV(ActionEvent actionEvent) {
        this.gXg.clear();
    }

    public void b(dst dst2) {
        this.gXg.addItem(dst2.auj());
    }

    public void c(bim bim2) {
        this.gXg.addItem(bim2);
    }

    public void ka(String string) {
        this.gXg.addItem(string);
    }
}

