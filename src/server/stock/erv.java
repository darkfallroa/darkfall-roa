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
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class erv
extends JPanel {
    private JButton fzg;
    private JButton fzh;
    private JButton fzi;
    private JButton fzj;
    private JList fzk;
    private JButton fzl;
    private JButton fzm;
    private JButton fzn;
    private JList fzo;
    private JButton fzp;
    private JPanel tV;
    private JPanel tX;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JSeparator fzq;
    private JTextField dSm;
    private JTextField fzr;
    private frh fx;
    private List pm = kvs.cgy();
    private List fzs = kvs.cgy();

    public erv() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.fzo = new JList();
        this.fzn = new JButton();
        this.fzl = new JButton();
        this.dSm = new JTextField();
        this.fzp = new JButton();
        this.fzm = new JButton();
        this.fzq = new JSeparator();
        this.tX = new JPanel();
        this.fzr = new JTextField();
        this.ua = new JScrollPane();
        this.fzk = new JList();
        this.fzj = new JButton();
        this.fzh = new JButton();
        this.fzg = new JButton();
        this.fzi = new JButton();
        this.fzo.setModel(new dcs(this));
        this.tZ.setViewportView(this.fzo);
        this.fzn.setText("Remove");
        this.fzn.addActionListener(new dcu(this));
        this.fzl.setText("Edit");
        this.fzl.addActionListener(new dcv(this));
        this.dSm.setEditable(false);
        this.dSm.setHorizontalAlignment(0);
        this.dSm.setText("Training Templates");
        this.fzp.setText("Add");
        this.fzp.addActionListener(new dcz(this));
        this.fzm.setText("New");
        this.fzm.addActionListener(new dco(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dSm, -1, 289, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.fzp).addPreferredGap(0).add((Component)this.fzn).addPreferredGap(0).add((Component)this.fzl).addPreferredGap(0, 51, Short.MAX_VALUE).add((Component)this.fzm)).add((Component)this.tZ, -1, 289, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dSm, -2, 19, -2).addPreferredGap(0).add((Component)this.tZ, -1, 279, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.fzp).add((Component)this.fzn).add((Component)this.fzl).add((Component)this.fzm)).addContainerGap()));
        this.fzq.setOrientation(1);
        this.fzr.setEditable(false);
        this.fzr.setHorizontalAlignment(0);
        this.fzr.setText("Repair Templates");
        this.ua.setViewportView(this.fzk);
        this.fzj.setText("Remove");
        this.fzj.addActionListener(new dcp(this));
        this.fzh.setText("Edit");
        this.fzh.addActionListener(new dcq(this));
        this.fzg.setText("Add");
        this.fzg.addActionListener(new dcr(this));
        this.fzi.setText("New");
        this.fzi.addActionListener(new dcn(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.fzg).addPreferredGap(0).add((Component)this.fzj).addPreferredGap(0).add((Component)this.fzh).addPreferredGap(0, 80, Short.MAX_VALUE).add((Component)this.fzi)).add((Component)this.fzr, -1, 318, Short.MAX_VALUE).add(2, (Component)this.ua, -1, 318, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.fzr, -2, -1, -2).addPreferredGap(0).add((Component)this.ua, -1, 279, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.fzg).add((Component)this.fzj).add((Component)this.fzh).add((Component)this.fzi)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.fzq, -2, -1, -2).addPreferredGap(0).add((Component)this.tX, -2, -1, -2).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (Component)this.tV, -1, -1, Short.MAX_VALUE).add((Component)this.fzq, -1, 344, Short.MAX_VALUE).add((Component)this.tX, -1, -1, Short.MAX_VALUE)).addContainerGap()));
    }

    private void bE(ActionEvent actionEvent) {
        this.a(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    private void bF(ActionEvent actionEvent) {
        this.d(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    private void bG(ActionEvent actionEvent) {
        this.b(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    private void bH(ActionEvent actionEvent) {
        this.c(SFVendorTrainerDialog$ServiceTypes.REPAIR);
    }

    private void bI(ActionEvent actionEvent) {
        this.a(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    private void bJ(ActionEvent actionEvent) {
        this.d(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    private void bK(ActionEvent actionEvent) {
        this.b(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    private void bL(ActionEvent actionEvent) {
        this.c(SFVendorTrainerDialog$ServiceTypes.TRAINING);
    }

    private void it() {
        this.afS();
    }

    private void a(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        cku cku2 = new cku((Frame)this.fx, false, sFVendorTrainerDialog$ServiceTypes);
        cku2.setLocationRelativeTo(this);
        cku2.setVisible(true);
    }

    private void b(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        Object object;
        jtz jtz2 = null;
        switch (sFVendorTrainerDialog$ServiceTypes) {
            case TRAINING: {
                object = (String)this.fzo.getSelectedValue();
                if (object == null) {
                    return;
                }
                jtz2 = new jtz(hip.igT + "/" + "xml-files/server/vendor/" + "trainingtemplates/" + (String)object);
                break;
            }
            case REPAIR: {
                object = (String)this.fzk.getSelectedValue();
                if (object == null) {
                    return;
                }
                jtz2 = new jtz(hip.igT + "/" + "xml-files/server/vendor/" + "repairingtemplates/" + (String)object);
            }
        }
        object = new cku((Frame)this.fx, false, sFVendorTrainerDialog$ServiceTypes);
        ((Window)object).setLocationRelativeTo(this);
        ((cku)object).a(this.fx);
        ((cku)object).v(jtz2);
        ((Dialog)object).setVisible(true);
    }

    private void c(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        switch (sFVendorTrainerDialog$ServiceTypes) {
            case TRAINING: {
                String string = (String)this.fzo.getSelectedValue();
                this.pm.remove(string);
                this.afS();
                break;
            }
            case REPAIR: {
                String string = (String)this.fzk.getSelectedValue();
                this.fzs.remove(string);
                this.afS();
            }
        }
    }

    private void d(SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        String string = hip.igT + "/" + "xml-files/server/vendor/";
        JFileChooser jFileChooser = new JFileChooser();
        switch (sFVendorTrainerDialog$ServiceTypes) {
            case TRAINING: {
                jFileChooser.setCurrentDirectory(new jtz(string + "trainingtemplates/"));
                break;
            }
            case REPAIR: {
                jFileChooser.setCurrentDirectory(new jtz(string + "repairingtemplates/"));
            }
        }
        int n2 = jFileChooser.showOpenDialog(this);
        if (n2 == 0) {
            String string2 = jFileChooser.getSelectedFile().getName();
            switch (sFVendorTrainerDialog$ServiceTypes) {
                case TRAINING: {
                    this.pm.add(string2);
                    break;
                }
                case REPAIR: {
                    this.fzs.add(string2);
                }
            }
            this.afS();
        }
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public void ag(List list) {
        this.pm = list;
        this.afS();
    }

    public void ah(List list) {
        this.fzs = list;
        this.afS();
    }

    private void afS() {
        this.fzo.setListData(this.pm.toArray());
        this.fzk.setListData(this.fzs.toArray());
    }

    static /* synthetic */ void a(erv erv2, ActionEvent actionEvent) {
        erv2.bL(actionEvent);
    }

    static /* synthetic */ void b(erv erv2, ActionEvent actionEvent) {
        erv2.bK(actionEvent);
    }

    static /* synthetic */ void c(erv erv2, ActionEvent actionEvent) {
        erv2.bJ(actionEvent);
    }

    static /* synthetic */ void d(erv erv2, ActionEvent actionEvent) {
        erv2.bI(actionEvent);
    }

    static /* synthetic */ void e(erv erv2, ActionEvent actionEvent) {
        erv2.bH(actionEvent);
    }

    static /* synthetic */ void f(erv erv2, ActionEvent actionEvent) {
        erv2.bG(actionEvent);
    }

    static /* synthetic */ void g(erv erv2, ActionEvent actionEvent) {
        erv2.bF(actionEvent);
    }

    static /* synthetic */ void h(erv erv2, ActionEvent actionEvent) {
        erv2.bE(actionEvent);
    }
}

