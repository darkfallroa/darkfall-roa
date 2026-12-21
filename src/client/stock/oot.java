// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.filechooser.FileFilter;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class oot
extends JInternalFrame {
    private JTextField bxpg;
    private JButton bojf;
    private JButton bwcz;
    private JButton bxpi;
    private JTextField bxpj;
    private JTextField bxpk;
    private JLabel icj;
    private JLabel bwce;
    private JLabel hzx;
    private JPanel bwcf;
    private nvt bwdk;
    private SFVector3 bxpl;

    public oot() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.bxpg = new JTextField();
        this.bxpi = new JButton();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.bwce = new JLabel();
        this.bxpk = new JTextField();
        this.hzx = new JLabel();
        this.bxpj = new JTextField();
        this.setClosable(true);
        this.setTitle("Add Guard Tower");
        this.icj.setText("Guard Tower file:");
        this.bxpi.setText("..");
        this.bxpi.addActionListener(new oou(this));
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new oov(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new oow(this));
        this.bwce.setText("Tile Location:");
        this.bxpk.setEditable(false);
        this.hzx.setText("ResourceType:");
        this.bxpj.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bwcz).addPreferredGap(0, 265, Short.MAX_VALUE).add((Component)this.bojf)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.icj).add((Component)this.hzx).add((Component)this.bwce)).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxpg, -1, 255, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bxpi)).add((Component)this.bxpk, -2, 46, -2).add((Component)this.bxpj, -1, 302, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxpi).add((Component)this.bxpg, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bxpj, -2, -1, -2).add((Component)this.hzx)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bxpk, -2, -1, -2).add((Component)this.bwce)).addContainerGap(47, Short.MAX_VALUE)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap(86, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void ade(ActionEvent actionEvent) {
        this.tnk();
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
    }

    private void tnk() {
        Object object;
        String string = SFDarkfallConfig.bprh + "xml//prop/all/starting_village_props";
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            n = nwx2.showDialog(this, "Choose Guard Tower");
        }
        catch (Exception exception) {
            return;
        }
        if (n != 0) {
            return;
        }
        object = nwx2.tfa();
        if (object == null) {
            return;
        }
        this.bxpg.setText(((File)object).getAbsolutePath());
        lul lul2 = new lul();
        String string2 = lul2.aay((lqo)object);
        this.bxpj.setText(string2);
        int n2 = SFGamelogicInfo.sby().arm(string2);
        if (n2 < 0) {
            JOptionPane.showMessageDialog(this, "ResourceType [" + string2 + "] is invalid!", "ResourceType Error", 0);
            return;
        }
    }

    private void tmr() {
        assert (this.bxpl != null);
        String string = this.bxpj.getText();
        int n = SFGamelogicInfo.sby().arm(string);
        if (n < 0) {
            JOptionPane.showMessageDialog(this, "ResourceType [" + string + "] is invalid! Not Adding!", "ResourceType Error", 0);
            return;
        }
        if (!SFGamelogicInfo.sdv().containsKey(n)) {
            JOptionPane.showMessageDialog(this, "ResourceType [" + string + "] has no entry in guardtowerinfolist.xml! Not Adding!", "ResourceType Error", 0);
            return;
        }
        String string2 = this.bxpg.getText();
        if (string2.equals("")) {
            JOptionPane.showMessageDialog(this, "No guard tower selected! Not Adding!", "ResourceType Error", 0);
            return;
        }
        if (SFWorldbuilderGlobals.bvwm == null) {
            JOptionPane.showMessageDialog(this, "No objectspace selected! Not Adding!", "ObjectSpace Error", 0);
            return;
        }
        Object object = SFDarkfallConfig.bprh + "xml/";
        if (!(string2 = lqq.bfe(string2).toLowerCase()).startsWith((String)(object = lqq.bfe((String)object).toLowerCase()))) {
            JOptionPane.showMessageDialog(this, "SFFile is not in dfdata/xml directory! Not Adding!", "Filename Error", 0);
            return;
        }
        string2 = string2.substring(((String)object).length());
        assert (this.bwdk != null);
        if (SFWorldbuilderGlobals.bvwm == null) {
            JOptionPane.showMessageDialog(this, "No ObjectSpace Selected! Not inserting Gaurd Tower.", "Error", 0);
            return;
        }
        dwp dwp2 = new dwp();
        dwp2.setGUID(this.bwdk.azx(SFWorldbuilderGlobals.bvwm));
        dwp2.setObjectType(120);
        dwp2.setPosition(SFWorldbuilderGlobals.bvxf);
        dwp2.setRotation(new nir());
        dwp2.setObjectDescriptionFilename(string2);
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.bfa(net.boyu);
        hfy2.aknb = dwp2;
        this.bwdk.aaa(hfy2);
        this.dispose();
    }

    private void tms() {
        this.dispose();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

