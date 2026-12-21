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
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class olg
extends JInternalFrame {
    private nyo bxnf;
    private JButton bojf;
    private JButton bxng;
    private JButton bwcz;
    private JTextField bxnh;
    private JLabel icj;
    private JPanel bwcf;
    private nvt bwdk;
    private SFVector3 Position;
    private String bxni;

    public olg() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bxnf = new nyo();
        this.bxng = new JButton();
        this.icj = new JLabel();
        this.bxnh = new JTextField();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.setTitle("Set Spawnposition for level");
        this.bxng.setText("Get Camera Position");
        this.bxng.addActionListener(new olh(this));
        this.icj.setText("Tile Name:");
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new oli(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new olj(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxnf, -2, -1, -2).addPreferredGap(0).add((Component)this.bxng)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.icj).addPreferredGap(0).add((Component)this.bxnh, -1, 379, Short.MAX_VALUE)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0, 323, Short.MAX_VALUE).add((Component)this.bojf))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxng).add((Component)this.bxnf, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxnh, -2, -1, -2)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    void acy(ActionEvent actionEvent) {
        this.bxnf.ahg(SFWorldbuilderGlobals.bvxf);
    }

    void aas(ActionEvent actionEvent) {
        this.tmr();
    }

    void aar(ActionEvent actionEvent) {
        this.tms();
    }

    private void tes() {
        this.bxnf.ahg(SFWorldbuilderGlobals.bvxf);
    }

    private void tmr() {
        this.taq();
        this.dispose();
    }

    private void tms() {
        this.Position = null;
        this.bxni = null;
        this.dispose();
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public String tmt() {
        return this.bxni;
    }

    private void taq() {
        SFVector3 sFVector3 = this.bxnf.lhw();
        String string = this.bxnh.getText();
        lvb lvb2 = new lvb();
        Map map2 = lvb2.qpj();
        List list = (List)map2.get(string = string.toLowerCase());
        if (list == null) {
            list = ner.rzj();
        }
        list.clear();
        list.add(sFVector3);
        map2.put(string, list);
        lwg lwg2 = new lwg();
        lwg2.abc(map2);
        JOptionPane.showMessageDialog(this, "Saved CamPos " + String.valueOf(sFVector3) + " for Tile Zone [" + string + "]");
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

