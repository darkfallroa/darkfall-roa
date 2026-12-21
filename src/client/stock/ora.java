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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class ora
extends JInternalFrame {
    private JButton bwhl;
    private JButton bymh;
    private JTextField bymi;
    private JTextField bxjl;
    private JMenuItem bymj;
    JTextField bymk;
    private JCheckBox byml;
    private nyo bymm;
    private JButton bymn;
    private JButton bwhm;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JPopupMenu bymo;
    private JScrollPane hzy;
    private JTable bymp;
    dwr bymq = null;
    private nvt bwdk;

    public ora() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bymo = new JPopupMenu();
        this.bymj = new JMenuItem();
        this.bwcf = new JPanel();
        this.bymm = new nyo();
        this.bwcg = new JPanel();
        this.byml = new JCheckBox();
        this.icj = new JLabel();
        this.bymk = new JTextField();
        this.bymh = new JButton();
        this.ick = new JLabel();
        this.bwce = new JLabel();
        this.bxjl = new JTextField();
        this.bymi = new JTextField();
        this.bwih = new JPanel();
        this.hzy = new JScrollPane();
        this.bymp = new JTable();
        this.bwhl = new JButton();
        this.bwhm = new JButton();
        this.bymn = new JButton();
        this.bymj.setText("Go To Object TargetPosition");
        this.bymj.addActionListener(new orb(this));
        this.bymo.add(this.bymj);
        this.setClosable(true);
        this.setTitle("Portal Properties");
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Key Properties"));
        this.byml.setText("Needs a key");
        this.byml.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byml.setMargin(new Insets(0, 0, 0, 0));
        this.byml.addActionListener(new ord(this));
        this.icj.setText("Key Resource Type:");
        this.bymh.setText("Choose..");
        this.bymh.addActionListener(new ore(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.byml).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.icj).addPreferredGap(0).add((Component)this.bymk, -1, 272, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bymh))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.byml).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bymh).add((Component)this.bymk, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.ick.setText("Filename:");
        this.bwce.setText("DisplayName:");
        this.bxjl.setEditable(false);
        this.bymi.addFocusListener(new orf(this));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Targets"));
        this.bymp.setComponentPopupMenu(this.bymo);
        this.bymp.setModel(new org(this, new Object[][]{{null, null}, {null, null}, {null, null}, {null, null}}, new String[]{"TargetPosition", "Tile"}));
        this.bymp.addMouseListener(new orh(this));
        this.hzy.setViewportView(this.bymp);
        this.bwhl.setText("Add");
        this.bwhl.addActionListener(new ori(this));
        this.bwhm.setText("Remove");
        this.bwhm.addActionListener(new orj(this));
        this.bymn.setText("Refresh Target List");
        this.bymn.addActionListener(new ork(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.hzy, -1, 456, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwhl).addPreferredGap(0).add((Component)this.bwhm).addPreferredGap(1).add((Component)this.bymn))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.hzy, -1, 160, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwhl).add((Component)this.bwhm).add((Component)this.bymn)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (Component)this.ick).add(2, (Component)this.bwce)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bxjl, -1, 223, Short.MAX_VALUE).add((Component)this.bymi, -1, 223, Short.MAX_VALUE)).add(206, 206, 206)).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bymm, -2, -1, -2).addContainerGap(215, Short.MAX_VALUE)).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add(1, (Component)this.bwih, -1, -1, Short.MAX_VALUE).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE)).addContainerGap()))));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.ick).add((Component)this.bxjl, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.bwce).add((Component)this.bymi, -2, -1, -2)).addPreferredGap(0).add((Component)this.bymm, -2, -1, -2).addPreferredGap(0).add((Component)this.bwcg, -2, -1, -2).addPreferredGap(0).add((Component)this.bwih, -1, -1, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aaa(FocusEvent focusEvent) {
        this.bymq.setDisplayName(this.bymi.getText());
        nhv.aav(0, this.getClass().getSimpleName(), "DisplayNameTextFieldFocusLost() : done");
    }

    void adx(ActionEvent actionEvent) {
        boolean bl = this.byml.isSelected();
        this.bymh.setEnabled(bl);
        this.bymk.setEnabled(bl);
        this.bymq.aph(bl);
    }

    void ady(ActionEvent actionEvent) {
        this.tqi();
    }

    void aan(ActionEvent actionEvent) {
        this.tqk();
    }

    void aam(ActionEvent actionEvent) {
        this.tqj();
    }

    void adz(ActionEvent actionEvent) {
        this.tql();
    }

    void aan(MouseEvent mouseEvent) {
    }

    void aea(ActionEvent actionEvent) {
        this.tqh();
    }

    private void tes() {
        this.bymm.setTitle("Position");
        this.bymm.bqt(false);
    }

    private void tqh() {
        int n = this.bymp.getSelectedRow();
        if (n == -1) {
            return;
        }
        dwz dwz2 = (dwz)this.bymq.dgj().get(n);
        SFGUID sFGUID = dwz2.getGUID();
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.cvj(115);
        hge2.ahm(sFGUID);
        this.bwdk.aaa(hge2);
    }

    private void tqi() {
        osa osa2 = new osa((Frame)this.bwdk, true, new orc(this));
        osa2.setLocationRelativeTo(this);
        osa2.setVisible(true);
    }

    private void tqj() {
        this.bymq.agp(new SFVector3(SFWorldbuilderGlobals.bvxf));
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.tql();
    }

    private void tqk() {
        int n = this.bymp.getSelectedRow();
        if (n == -1) {
            return;
        }
        dwz dwz2 = (dwz)this.bymq.dgj().get(n);
        SFGUID sFGUID = dwz2.getGUID();
        gdg gdg2 = (gdg)this.bwdk.aac(1027);
        gdg2.ahm(sFGUID);
        gdg2.cqn(gdg.aiuy);
        gdg2.aal(net.boyu);
        gdg2.bfa(sFGUID);
        this.bwdk.aaa(gdg2);
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.tql();
    }

    private void tql() {
        assert (this.bymq != null);
        Vector<String> vector = new Vector<String>();
        Vector vector2 = new Vector();
        vector.add("Position");
        vector.add("Tile Loc");
        List list = this.bymq.dgj();
        for (dwz dwz2 : list) {
            Vector<String> vector3 = new Vector<String>();
            vector3.add(dwz2.getPosition().toString());
            String string = SFDarkfallConfig.ajh(dwz2.getPosition());
            vector3.add(string);
            vector2.add(vector3);
        }
        DefaultTableModel defaultTableModel = new DefaultTableModel(vector2, vector);
        this.bymp.setModel(defaultTableModel);
    }

    public dwr tqm() {
        return this.bymq;
    }

    public void aaa(dwr dwr2) {
        assert (dwr2 != null);
        this.bymq = dwr2;
        this.tql();
        this.bxjl.setText(dwr2.getObjectDescriptionFilename());
        this.bymi.setText(this.bymq.getDisplayName());
        this.bymm.ahg(this.bymq.getPosition());
        boolean bl = this.bymq.hlp();
        this.byml.setSelected(bl);
        this.bymh.setEnabled(bl);
        this.bymk.setEnabled(bl);
        this.bymk.setText(this.bymq.jyn());
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

