// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFVector3;

public class gtb
extends JInternalFrame {
    private jzu hFv;
    private JButton Ns;
    private JButton hFw;
    private JButton Nv;
    private JTextField hFx;
    private JLabel dv;
    private JPanel tV;
    private frh fx;
    private SFVector3 Position;
    private String hFy;

    public gtb() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.hFv = new jzu();
        this.hFw = new JButton();
        this.dv = new JLabel();
        this.hFx = new JTextField();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.setTitle("Set Spawnposition for level");
        this.hFw.setText("Get Camera Position");
        this.hFw.addActionListener(new aoi(this));
        this.dv.setText("Tile Name:");
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new aoj(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new aom(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.hFv, -2, -1, -2).addPreferredGap(0).add((Component)this.hFw)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dv).addPreferredGap(0).add((Component)this.hFx, -1, 379, Short.MAX_VALUE)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0, 323, Short.MAX_VALUE).add((Component)this.Ns))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hFw).add((Component)this.hFv, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.hFx, -2, -1, -2)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    private void ck(ActionEvent actionEvent) {
        this.hFv.ad(act.agL);
    }

    private void c(ActionEvent actionEvent) {
        this.mT();
    }

    private void d(ActionEvent actionEvent) {
        this.mU();
    }

    private void it() {
        this.hFv.ad(act.agL);
    }

    private void mT() {
        this.aTZ();
        this.dispose();
    }

    private void mU() {
        this.Position = null;
        this.hFy = null;
        this.dispose();
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public String bjr() {
        return this.hFy;
    }

    private void aTZ() {
        SFVector3 sFVector3 = this.hFv.aaq();
        String string = this.hFx.getText();
        oi oi2 = new oi();
        Map map2 = oi2.lp();
        List list = (List)map2.get(string = string.toLowerCase());
        if (list == null) {
            list = kvs.cgy();
        }
        list.clear();
        list.add(sFVector3);
        map2.put(string, list);
        jpj jpj2 = new jpj();
        jpj2.x(map2);
        JOptionPane.showMessageDialog(this, "Saved CamPos " + sFVector3 + " for Tile Zone [" + string + "]");
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(gtb gtb2, ActionEvent actionEvent) {
        gtb2.ck(actionEvent);
    }

    static /* synthetic */ void b(gtb gtb2, ActionEvent actionEvent) {
        gtb2.c(actionEvent);
    }

    static /* synthetic */ void c(gtb gtb2, ActionEvent actionEvent) {
        gtb2.d(actionEvent);
    }
}

