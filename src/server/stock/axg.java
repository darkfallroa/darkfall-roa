// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import org.jdesktop.layout.GroupLayout;

public class axg
extends JInternalFrame {
    private JTextField bof;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JSlider avE;
    private jzu bog;
    private jrm boh;

    public axg() {
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.bog = new jzu();
        this.dv = new JLabel();
        this.avE = new JSlider();
        this.Nx = new JLabel();
        this.bof = new JTextField();
        this.setClosable(true);
        this.setTitle("Sphere Shape Properties");
        this.dv.setText("Radius:");
        this.avE.setMajorTickSpacing(100);
        this.avE.setMaximum(500);
        this.avE.setMinorTickSpacing(50);
        this.avE.setPaintLabels(true);
        this.avE.setPaintTicks(true);
        this.avE.addChangeListener(new hxt(this));
        this.Nx.setText("GUID:");
        this.bof.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bog, -2, -1, -2).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nx).add(11, 11, 11).add((Component)this.bof, -2, 137, -2)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dv).addPreferredGap(0).add((Component)this.avE, -1, 314, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bog, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.bof, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dv).add((Component)this.avE, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addContainerGap(23, Short.MAX_VALUE)));
        this.pack();
    }

    private void a(ChangeEvent changeEvent) {
        this.Ge();
    }

    private void Ge() {
        if (this.boh != null) {
            this.boh.setRadius(this.avE.getValue());
        }
    }

    public void a(jrm jrm2) {
        assert (jrm2 != null);
        this.boh = jrm2;
        this.bof.setText(this.boh.getGUID().toString());
        this.bog.ad(this.boh.getPosition());
    }

    static /* synthetic */ void a(axg axg2, ChangeEvent changeEvent) {
        axg2.a(changeEvent);
    }
}

