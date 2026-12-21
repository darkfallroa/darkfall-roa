// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class oqm
extends JInternalFrame {
    private JTextField byib;
    private JButton bojf;
    private JButton bwcz;
    private JTextField bxpk;
    private JSlider byic;
    private JTextField byid;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JPanel bwcf;
    private nvt bwdk;
    private SFVector3 bxpl;

    public oqm() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.byib = new JTextField();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.bwce = new JLabel();
        this.bxpk = new JTextField();
        this.byid = new JTextField();
        this.byic = new JSlider();
        this.byic.setMinimum(100);
        this.byic.setMaximum(1000);
        this.byic.setSnapToTicks(true);
        this.byic.setMinorTickSpacing(10);
        this.byic.addChangeListener(new oqn(this));
        this.hzx = new JLabel();
        this.setClosable(true);
        this.setTitle("Add Npc City");
        this.icj.setText("Bindstone file:");
        this.ick.setText("NPC city name:");
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new oqo(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new oqp(this));
        this.bwce.setText("Tile Location:");
        this.bxpk.setEditable(false);
        this.byid.setEditable(false);
        this.hzx.setText("Radius:");
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bwcz).addPreferredGap(0, 265, Short.MAX_VALUE).add((Component)this.bojf)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.ick).add((Component)this.hzx).add((Component)this.bwce)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxpk, -2, 46, -2).add((Component)this.byic, -2, -1, -2).add((Component)this.byid, -2, 46, -2).add((Component)this.byib, -1, 301, Short.MAX_VALUE).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addPreferredGap(0))))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.byib, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.hzx).add((Component)this.byic, -2, -1, -2).add((Component)this.byid, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwce).add((Component)this.bxpk, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, 142, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void tqd() {
        this.byid.setText(String.valueOf(this.byic.getValue()));
    }

    void aar(ActionEvent actionEvent) {
        this.tms();
    }

    void aas(ActionEvent actionEvent) {
        this.tmr();
    }

    private void tes() {
        this.bxpl = new SFVector3(SFWorldbuilderGlobals.bvxf);
        ngk ngk2 = SFDarkfallConfig.ajg(this.bxpl);
        assert (ngk2 != null);
        String string = SFDarkfallConfig.aag(ngk2);
        assert (string != null);
        this.bxpk.setText(string);
        if (SFGamelogicInfo.sdw() == null || SFGamelogicInfo.sdw().isEmpty()) {
            lvb lvb2 = new lvb();
            try {
                String string2 = "xml-files/gamelogicinfo/tileinfomap.xml";
                lvb2.biz(string2);
            }
            catch (acf acf2) {
                acf2.printStackTrace();
            }
        }
        this.byib.setText((String)SFGamelogicInfo.sdw().get(string.toLowerCase()));
    }

    private void tmr() {
        assert (this.bxpl != null);
        String string = this.byib.getText();
        if (string.equals("")) {
            JOptionPane.showMessageDialog(this, "No bindstone selected! Not Adding!", "ResourceType Error", 0);
            return;
        }
        if (SFWorldbuilderGlobals.bvwm == null) {
            JOptionPane.showMessageDialog(this, "No objectspace selected! Not Adding!", "ObjectSpace Error", 0);
            return;
        }
        assert (this.bwdk != null);
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(52);
        hge2.aaj(string);
        hge2.agg(this.byic.getValue());
        this.bwdk.aaa(hge2);
        this.dispose();
    }

    private void tms() {
        this.dispose();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

