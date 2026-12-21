// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class pkj
extends JPanel {
    private JButton cakd;
    private JButton cake;
    private JButton cakf;
    private JButton cakg;
    private JList cakh;
    private JButton caki;
    private JButton cakj;
    private JButton cakk;
    private JList cakl;
    private JButton cakm;
    private JPanel bwcf;
    private JPanel bwih;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JSeparator ibl;
    private JTextField bwcu;
    private JTextField cakn;
    private nvt bwdk;
    private List cajz = ner.rzj();
    private List cako = ner.rzj();

    public pkj() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.cakl = new JList();
        this.cakk = new JButton();
        this.caki = new JButton();
        this.bwcu = new JTextField();
        this.cakm = new JButton();
        this.cakj = new JButton();
        this.ibl = new JSeparator();
        this.bwih = new JPanel();
        this.cakn = new JTextField();
        this.hzz = new JScrollPane();
        this.cakh = new JList();
        this.cakg = new JButton();
        this.cake = new JButton();
        this.cakd = new JButton();
        this.cakf = new JButton();
        this.cakl.setModel(new pkk(this));
        this.hzy.setViewportView(this.cakl);
        this.cakk.setText("Remove");
        this.cakk.addActionListener(new pkm(this));
        this.caki.setText("Edit");
        this.caki.addActionListener(new pkn(this));
        this.bwcu.setEditable(false);
        this.bwcu.setHorizontalAlignment(0);
        this.bwcu.setText("Training Templates");
        this.cakm.setText("Add");
        this.cakm.addActionListener(new pko(this));
        this.cakj.setText("New");
        this.cakj.addActionListener(new pkp(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bwcu, -1, 289, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.cakm).addPreferredGap(0).add((Component)this.cakk).addPreferredGap(0).add((Component)this.caki).addPreferredGap(0, 51, Short.MAX_VALUE).add((Component)this.cakj)).add((Component)this.hzy, -1, 289, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwcu, -2, 19, -2).addPreferredGap(0).add((Component)this.hzy, -1, 279, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cakm).add((Component)this.cakk).add((Component)this.caki).add((Component)this.cakj)).addContainerGap()));
        this.ibl.setOrientation(1);
        this.cakn.setEditable(false);
        this.cakn.setHorizontalAlignment(0);
        this.cakn.setText("Repair Templates");
        this.hzz.setViewportView(this.cakh);
        this.cakg.setText("Remove");
        this.cakg.addActionListener(new pkq(this));
        this.cake.setText("Edit");
        this.cake.addActionListener(new pkr(this));
        this.cakd.setText("Add");
        this.cakd.addActionListener(new pks(this));
        this.cakf.setText("New");
        this.cakf.addActionListener(new pkt(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.cakd).addPreferredGap(0).add((Component)this.cakg).addPreferredGap(0).add((Component)this.cake).addPreferredGap(0, 80, Short.MAX_VALUE).add((Component)this.cakf)).add((Component)this.cakn, -1, 318, Short.MAX_VALUE).add(2, (Component)this.hzz, -1, 318, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.cakn, -2, -1, -2).addPreferredGap(0).add((Component)this.hzz, -1, 279, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.cakd).add((Component)this.cakg).add((Component)this.cake).add((Component)this.cakf)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.ibl, -2, -1, -2).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (Component)this.bwcf, -1, -1, Short.MAX_VALUE).add((Component)this.ibl, -1, 344, Short.MAX_VALUE).add((Component)this.bwih, -1, -1, Short.MAX_VALUE)).addContainerGap()));
    }

    void agf(ActionEvent actionEvent) {
        this.aab(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    void agg(ActionEvent actionEvent) {
        this.aae(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    void agh(ActionEvent actionEvent) {
        this.aac(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    void agi(ActionEvent actionEvent) {
        this.aad(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    void agj(ActionEvent actionEvent) {
        this.aab(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    void agk(ActionEvent actionEvent) {
        this.aae(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    void agl(ActionEvent actionEvent) {
        this.aac(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    void agm(ActionEvent actionEvent) {
        this.aad(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    private void tes() {
        this.tzd();
    }

    private void aab(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        pjl pjl2 = new pjl((Frame)this.bwdk, false, sFVendorTrainerDialog$ServiceTypes);
        pjl2.setLocationRelativeTo(this);
        pjl2.setVisible(true);
    }

    private void aac(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        Object object;
        lqo lqo2 = null;
        switch (sFVendorTrainerDialog$ServiceTypes) {
            case TRAINING: {
                object = (String)this.cakl.getSelectedValue();
                if (object == null) {
                    return;
                }
                lqo2 = new lqo(SFDarkfallConfig.bprh + "/xml-files/server/vendor/trainingtemplates/" + (String)object);
                break;
            }
            case REPAIR: {
                object = (String)this.cakh.getSelectedValue();
                if (object == null) {
                    return;
                }
                lqo2 = new lqo(SFDarkfallConfig.bprh + "/xml-files/server/vendor/repairingtemplates/" + (String)object);
            }
        }
        object = new pjl((Frame)this.bwdk, false, sFVendorTrainerDialog$ServiceTypes);
        ((Window)object).setLocationRelativeTo(this);
        ((pjl)object).aaa(this.bwdk);
        ((pjl)object).abq(lqo2);
        ((Dialog)object).setVisible(true);
    }

    private void aad(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        switch (sFVendorTrainerDialog$ServiceTypes) {
            case TRAINING: {
                String string = (String)this.cakl.getSelectedValue();
                this.cajz.remove(string);
                this.tzd();
                break;
            }
            case REPAIR: {
                String string = (String)this.cakh.getSelectedValue();
                this.cako.remove(string);
                this.tzd();
            }
        }
    }

    private void aae(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        String string = SFDarkfallConfig.bprh + "/xml-files/server/vendor/";
        JFileChooser jFileChooser = new JFileChooser();
        switch (sFVendorTrainerDialog$ServiceTypes) {
            case TRAINING: {
                jFileChooser.setCurrentDirectory(new lqo(string + "trainingtemplates/"));
                break;
            }
            case REPAIR: {
                jFileChooser.setCurrentDirectory(new lqo(string + "repairingtemplates/"));
            }
        }
        int n = jFileChooser.showOpenDialog(this);
        if (n == 0) {
            String string2 = jFileChooser.getSelectedFile().getName();
            switch (sFVendorTrainerDialog$ServiceTypes) {
                case TRAINING: {
                    this.cajz.add(string2);
                    break;
                }
                case REPAIR: {
                    this.cako.add(string2);
                }
            }
            this.tzd();
        }
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public void agp(List list) {
        this.cajz = list;
        this.tzd();
    }

    public void agq(List list) {
        this.cako = list;
        this.tzd();
    }

    private void tzd() {
        this.cakl.setListData(this.cajz.toArray());
        this.cakh.setListData(this.cako.toArray());
    }
}

