// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.FocusEvent;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dpp
extends JInternalFrame {
    private JButton akz;
    private JButton ezf;
    private JTextField ezg;
    private JTextField coV;
    private JMenuItem ezh;
    private JTextField ezi;
    private JCheckBox ezj;
    private jzu ezk;
    private JButton ezl;
    private JButton akA;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JPopupMenu ezm;
    private JScrollPane tZ;
    private JTable dAL;
    private gjn ezn = null;
    private frh fx;

    public dpp() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.ezm = new JPopupMenu();
        this.ezh = new JMenuItem();
        this.tV = new JPanel();
        this.ezk = new jzu();
        this.tW = new JPanel();
        this.ezj = new JCheckBox();
        this.dv = new JLabel();
        this.ezi = new JTextField();
        this.ezf = new JButton();
        this.Nx = new JLabel();
        this.ajJ = new JLabel();
        this.coV = new JTextField();
        this.ezg = new JTextField();
        this.tX = new JPanel();
        this.tZ = new JScrollPane();
        this.dAL = new JTable();
        this.akz = new JButton();
        this.akA = new JButton();
        this.ezl = new JButton();
        this.ezh.setText("Go To Object TargetPosition");
        this.ezh.addActionListener(new duy(this));
        this.ezm.add(this.ezh);
        this.setClosable(true);
        this.setTitle("Portal Properties");
        this.tW.setBorder(BorderFactory.createTitledBorder("Key Properties"));
        this.ezj.setText("Needs a key");
        this.ezj.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.ezj.setMargin(new Insets(0, 0, 0, 0));
        this.ezj.addActionListener(new duw(this));
        this.dv.setText("Key Resource Type:");
        this.ezf.setText("Choose..");
        this.ezf.addActionListener(new dvb(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.ezj).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dv).addPreferredGap(0).add((Component)this.ezi, -1, 272, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.ezf))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.ezj).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.ezf).add((Component)this.ezi, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.Nx.setText("Filename:");
        this.ajJ.setText("DisplayName:");
        this.coV.setEditable(false);
        this.ezg.addFocusListener(new duz(this));
        this.tX.setBorder(BorderFactory.createTitledBorder("Targets"));
        this.dAL.setComponentPopupMenu(this.ezm);
        this.dAL.setModel(new eeh(this, new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, new String[]{"TargetPosition", "Tile"}));
        this.dAL.addMouseListener(new eeg(this));
        this.tZ.setViewportView(this.dAL);
        this.akz.setText("Add");
        this.akz.addActionListener(new eej(this));
        this.akA.setText("Remove");
        this.akA.addActionListener(new eei(this));
        this.ezl.setText("Refresh Target List");
        this.ezl.addActionListener(new eel(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tZ, -1, 456, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.akz).addPreferredGap(0).add((Component)this.akA).addPreferredGap(1).add((Component)this.ezl))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.tZ, -1, 160, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.akz).add((Component)this.akA).add((Component)this.ezl)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (Component)this.Nx).add(2, (Component)this.ajJ)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.coV, -1, 223, Short.MAX_VALUE).add((Component)this.ezg, -1, 223, Short.MAX_VALUE)).add(206, 206, 206)).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.ezk, -2, -1, -2).addContainerGap(215, Short.MAX_VALUE)).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add(1, (Component)this.tX, -1, -1, Short.MAX_VALUE).add((Component)this.tW, -1, -1, Short.MAX_VALUE)).addContainerGap()))));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.Nx).add((Component)this.coV, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.ezg, -2, -1, -2)).addPreferredGap(0).add((Component)this.ezk, -2, -1, -2).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addPreferredGap(0).add((Component)this.tX, -1, -1, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void a(FocusEvent focusEvent) {
        this.ezn.setDisplayName(this.ezg.getText());
        dkh.c(0, this.getClass().getSimpleName(), "DisplayNameTextFieldFocusLost() : done");
    }

    private void bg(ActionEvent actionEvent) {
        boolean bl2 = this.ezj.isSelected();
        this.ezf.setEnabled(bl2);
        this.ezi.setEnabled(bl2);
        this.ezn.fz(bl2);
    }

    private void bh(ActionEvent actionEvent) {
        this.asm();
    }

    private void aD(ActionEvent actionEvent) {
        this.aso();
    }

    private void aE(ActionEvent actionEvent) {
        this.asn();
    }

    private void bi(ActionEvent actionEvent) {
        this.asp();
    }

    private void b(MouseEvent mouseEvent) {
    }

    private void bj(ActionEvent actionEvent) {
        this.asl();
    }

    private void it() {
        this.ezk.setTitle("Position");
        this.ezk.setEditable(false);
    }

    private void asl() {
        int n2 = this.dAL.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        dzc dzc2 = (dzc)this.ezn.beT().get(n2);
        SFGUID sFGUID = dzc2.getGUID();
        gky gky2 = (gky)this.fx.g(4097);
        gky2.wu(115);
        gky2.c(sFGUID);
        this.fx.a(gky2);
    }

    private void asm() {
        hok hok2 = new hok((Frame)this.fx, true, new loy(this));
        hok2.setLocationRelativeTo(this);
        hok2.setVisible(true);
    }

    private void asn() {
        this.ezn.bK(new SFVector3(act.agL));
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.asp();
    }

    private void aso() {
        int n2 = this.dAL.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        dzc dzc2 = (dzc)this.ezn.beT().get(n2);
        SFGUID sFGUID = dzc2.getGUID();
        aon aon2 = (aon)this.fx.g(1027);
        aon2.c(sFGUID);
        aon2.eE(aon.aMk);
        aon2.l(bvd.cVT);
        aon2.hD(sFGUID);
        this.fx.a(aon2);
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.asp();
    }

    private void asp() {
        assert (this.ezn != null);
        Vector<String> vector = new Vector<String>();
        Vector vector2 = new Vector();
        vector.add("Position");
        vector.add("Tile Loc");
        List list = this.ezn.beT();
        for (dzc dzc2 : list) {
            Vector<String> vector3 = new Vector<String>();
            vector3.add(dzc2.getPosition().toString());
            String string = hip.bY(dzc2.getPosition());
            vector3.add(string);
            vector2.add(vector3);
        }
        DefaultTableModel defaultTableModel = new DefaultTableModel(vector2, vector);
        this.dAL.setModel(defaultTableModel);
    }

    public gjn asq() {
        return this.ezn;
    }

    public void a(gjn gjn2) {
        assert (gjn2 != null);
        this.ezn = gjn2;
        this.asp();
        this.coV.setText(gjn2.getObjectDescriptionFilename());
        this.ezg.setText(this.ezn.getDisplayName());
        this.ezk.ad(this.ezn.getPosition());
        boolean bl2 = this.ezn.asO();
        this.ezj.setSelected(bl2);
        this.ezf.setEnabled(bl2);
        this.ezi.setEnabled(bl2);
        this.ezi.setText(this.ezn.beU());
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(dpp dpp2, ActionEvent actionEvent) {
        dpp2.bj(actionEvent);
    }

    static /* synthetic */ void b(dpp dpp2, ActionEvent actionEvent) {
        dpp2.bg(actionEvent);
    }

    static /* synthetic */ void c(dpp dpp2, ActionEvent actionEvent) {
        dpp2.bh(actionEvent);
    }

    static /* synthetic */ void a(dpp dpp2, FocusEvent focusEvent) {
        dpp2.a(focusEvent);
    }

    static /* synthetic */ void a(dpp dpp2, MouseEvent mouseEvent) {
        dpp2.b(mouseEvent);
    }

    static /* synthetic */ void d(dpp dpp2, ActionEvent actionEvent) {
        dpp2.aE(actionEvent);
    }

    static /* synthetic */ void e(dpp dpp2, ActionEvent actionEvent) {
        dpp2.aD(actionEvent);
    }

    static /* synthetic */ void f(dpp dpp2, ActionEvent actionEvent) {
        dpp2.bi(actionEvent);
    }

    static /* synthetic */ JTextField a(dpp dpp2) {
        return dpp2.ezi;
    }

    static /* synthetic */ gjn b(dpp dpp2) {
        return dpp2.ezn;
    }
}

