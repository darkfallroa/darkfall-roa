// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import org.jdesktop.layout.GroupLayout;
import org.w3c.dom.Document;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class cku
extends JDialog {
    private JButton akz;
    private JButton akA;
    private JButton alM;
    private JList aJu;
    private JPanel tV;
    private JScrollPane tZ;
    private List dHU = kvs.cgy();
    private String dHV = "";
    private SFVendorTrainerDialog$ServiceTypes dHW;
    private JScrollPane dHX = new JScrollPane();
    private JTree dHY;
    private DefaultTreeModel dHZ;
    private DefaultMutableTreeNode dIa;
    private dux Xl = hsj.bvK();
    private fcv dIb = this.Xl.awh();
    private frh fx;

    public cku(Frame frame, boolean bl2, SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        this(frame, bl2);
        this.dHW = sFVendorTrainerDialog$ServiceTypes;
    }

    public cku(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.alM = new JButton();
        this.akz = new JButton();
        this.akA = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Edit Template");
        this.aJu.setModel(new yi(this));
        this.tZ.setViewportView(this.aJu);
        this.alM.setText("Save");
        this.alM.addActionListener(new yj(this));
        this.akz.setText("Add");
        this.akz.addActionListener(new yk(this));
        this.akA.setText("Remove");
        this.akA.addActionListener(new yl(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 308, Short.MAX_VALUE).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.akz).addPreferredGap(0).add((Component)this.akA).addPreferredGap(0, 123, Short.MAX_VALUE).add((Component)this.alM))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.tZ, -1, 290, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.alM).add((Component)this.akz).add((Component)this.akA)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void aD(ActionEvent actionEvent) {
        this.removeResource();
    }

    private void p(ActionEvent actionEvent) {
        this.afR();
    }

    private void aE(ActionEvent actionEvent) {
        this.afQ();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new ym());
    }

    private void it() {
        this.afS();
    }

    private void afQ() {
        ifi ifi2 = new ifi((Frame)this.fx, true);
        ifi2.setLocationRelativeTo(this);
        ifi2.setVisible(true);
        String[] stringArray = ifi2.bCx();
        if (stringArray == null) {
            return;
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string = stringArray[i2];
            SFVendorServiceSkillItem sFVendorServiceSkillItem = new SFVendorServiceSkillItem();
            sFVendorServiceSkillItem.SkillName = string;
            if (this.dHU.contains(sFVendorServiceSkillItem)) {
                dkh.c(4, this.getClass().getSimpleName(), "addSkills() : Skill [" + string + "] already in list!");
                continue;
            }
            this.dHU.add(sFVendorServiceSkillItem);
        }
        this.afS();
    }

    private void removeResource() {
        SFVendorServiceSkillItem sFVendorServiceSkillItem = (SFVendorServiceSkillItem)this.aJu.getSelectedValue();
        if (sFVendorServiceSkillItem == null) {
            return;
        }
        this.dHU.remove(sFVendorServiceSkillItem);
        this.afS();
    }

    public void v(jtz jtz2) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFVendorServiceSkillItem.class);
        String string = "";
        try {
            string = kqo.qH(jtz2.getAbsolutePath());
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        Object object = xStream.fromXML(string);
        assert (object instanceof SFVendorServiceSkillItem[]);
        this.dHU = new ArrayList<SFVendorServiceSkillItem>(Arrays.asList((SFVendorServiceSkillItem[])object));
        this.dHV = jtz2.getName();
        this.afS();
    }

    private void afR() {
        String string = JOptionPane.showInputDialog(this, "Template Name", this.dHV);
        if (string == null || string.equals("")) {
            return;
        }
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFVendorServiceSkillItem.class);
        SFVendorServiceSkillItem[] sFVendorServiceSkillItemArray = this.dHU.toArray(new SFVendorServiceSkillItem[this.dHU.size()]);
        String string2 = hip.igT + "/" + "xml-files/server/vendor/";
        String string3 = xStream.toXML(sFVendorServiceSkillItemArray);
        Document document = jqv.pM(string3);
        switch (this.dHW) {
            case TRAINING: {
                gbw.b(document, new jtz(string2 + "trainingtemplates/" + string));
            }
        }
    }

    private void afS() {
        this.aJu.setListData(this.dHU.toArray());
    }

    private void afT() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Choose Resource");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Resource");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new yn(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.afU();
        jScrollPane.getViewport().add(this.dHY);
        jButton.addActionListener(new yo(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocationRelativeTo(this);
        jDialog.setVisible(true);
        this.dHY.revalidate();
    }

    private void afU() {
        this.dIa = new DefaultMutableTreeNode(this.dHW.toString().toLowerCase());
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        switch (this.dHW) {
            case TRAINING: {
                this.a(this.dIa, this.dIb, this.Xl);
            }
        }
    }

    private void a(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2, int n2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                DefaultMutableTreeNode defaultMutableTreeNode2;
                if (dux2.d(fcv3) == null) {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                } else {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                    this.a(defaultMutableTreeNode2, dux2, fcv3, n2);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.dHY = new JTree(defaultMutableTreeNode);
        this.dHY.getSelectionModel().setSelectionMode(1);
    }

    private void a(DefaultMutableTreeNode defaultMutableTreeNode, fcv fcv2, dux dux2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            DefaultMutableTreeNode defaultMutableTreeNode2;
            if (dux2.d(fcv3) == null) {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
            } else {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.a(defaultMutableTreeNode2, fcv3, dux2);
            }
            fcv3 = dux2.e(fcv3);
        }
        this.dHY = new JTree(defaultMutableTreeNode);
        this.dHY.getSelectionModel().setSelectionMode(1);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(cku cku2, ActionEvent actionEvent) {
        cku2.p(actionEvent);
    }

    static /* synthetic */ void b(cku cku2, ActionEvent actionEvent) {
        cku2.aE(actionEvent);
    }

    static /* synthetic */ void c(cku cku2, ActionEvent actionEvent) {
        cku2.aD(actionEvent);
    }

    static /* synthetic */ JTree a(cku cku2) {
        return cku2.dHY;
    }

    static /* synthetic */ List b(cku cku2) {
        return cku2.dHU;
    }

    static /* synthetic */ void c(cku cku2) {
        cku2.afS();
    }
}

