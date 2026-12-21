// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog$ServiceTypes;

public class pjl
extends JDialog {
    private JButton bwhl;
    private JButton bwhm;
    private JButton bxfs;
    private JList bwhn;
    private JPanel bwcf;
    private JScrollPane hzy;
    List Resources = ner.rzj();
    private String cahs = "";
    private SFVendorTrainerDialog$ServiceTypes caio;
    private JScrollPane cahh = new JScrollPane();
    JTree cahi;
    private DefaultTreeModel cahj;
    private DefaultMutableTreeNode bzfp;
    private SFListItemTree kps = SFGamelogicInfo.sbz();
    private ngx bods = this.kps.sgl();
    private nvt bwdk;

    public pjl(Frame frame, boolean bl, SFVendorTrainerDialog$ServiceTypes sFVendorTrainerDialog$ServiceTypes) {
        this(frame, bl);
        this.caio = sFVendorTrainerDialog$ServiceTypes;
    }

    public pjl(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.bxfs = new JButton();
        this.bwhl = new JButton();
        this.bwhm = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Edit Template");
        this.bwhn.setModel(new pjm(this));
        this.hzy.setViewportView(this.bwhn);
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(new pjn(this));
        this.bwhl.setText("Add");
        this.bwhl.addActionListener(new pjo(this));
        this.bwhm.setText("Remove");
        this.bwhm.addActionListener(new pjp(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 308, Short.MAX_VALUE).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwhl).addPreferredGap(0).add((Component)this.bwhm).addPreferredGap(0, 123, Short.MAX_VALUE).add((Component)this.bxfs))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hzy, -1, 290, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bxfs).add((Component)this.bwhl).add((Component)this.bwhm)).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aan(ActionEvent actionEvent) {
        this.removeResource();
    }

    void acn(ActionEvent actionEvent) {
        this.tqt();
    }

    void aam(ActionEvent actionEvent) {
        this.tyy();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new pjq());
    }

    private void tes() {
        this.tzd();
    }

    private void tyy() {
        pit pit2 = new pit((Frame)this.bwdk, true);
        pit2.setLocationRelativeTo(this);
        pit2.setVisible(true);
        String[] stringArray = pit2.tyz();
        if (stringArray == null) {
            return;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            String string = stringArray[i];
            SFVendorServiceSkillItem sFVendorServiceSkillItem = new SFVendorServiceSkillItem();
            sFVendorServiceSkillItem.SkillName = string;
            if (this.Resources.contains(sFVendorServiceSkillItem)) {
                nhv.aav(4, this.getClass().getSimpleName(), "addSkills() : Skill [" + string + "] already in list!");
                continue;
            }
            this.Resources.add(sFVendorServiceSkillItem);
        }
        this.tzd();
    }

    private void removeResource() {
        SFVendorServiceSkillItem sFVendorServiceSkillItem = (SFVendorServiceSkillItem)this.bwhn.getSelectedValue();
        if (sFVendorServiceSkillItem == null) {
            return;
        }
        this.Resources.remove(sFVendorServiceSkillItem);
        this.tzd();
    }

    public void abq(lqo lqo2) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFVendorServiceSkillItem.class});
        xStream.processAnnotations(SFVendorServiceSkillItem.class);
        String string = "";
        try {
            string = lqq.bez(lqo2.getAbsolutePath());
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
        this.Resources = new ArrayList<SFVendorServiceSkillItem>(Arrays.asList((SFVendorServiceSkillItem[])object));
        this.cahs = lqo2.getName();
        this.tzd();
    }

    private void tqt() {
        String string = JOptionPane.showInputDialog(this, "Template Name", this.cahs);
        if (string == null || string.equals("")) {
            return;
        }
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFVendorServiceSkillItem.class});
        xStream.processAnnotations(SFVendorServiceSkillItem.class);
        SFVendorServiceSkillItem[] sFVendorServiceSkillItemArray = this.Resources.toArray(new SFVendorServiceSkillItem[this.Resources.size()]);
        String string2 = SFDarkfallConfig.bprh + "/xml-files/server/vendor/";
        String string3 = xStream.toXML(sFVendorServiceSkillItemArray);
        Document document = lrq.bfy(string3);
        switch (this.caio) {
            case TRAINING: {
                lrr.aaa(document, new lqo(string2 + "trainingtemplates/" + string));
            }
        }
    }

    void tzd() {
        this.bwhn.setListData(this.Resources.toArray());
    }

    private void tzb() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Choose Resource");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Resource");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new pjr(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.tzc();
        jScrollPane.getViewport().add(this.cahi);
        jButton.addActionListener(new pjs(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocationRelativeTo(this);
        jDialog.setVisible(true);
        this.cahi.revalidate();
    }

    private void tzc() {
        this.bzfp = new DefaultMutableTreeNode(this.caio.toString().toLowerCase());
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        switch (this.caio) {
            case TRAINING: {
                this.aaa(this.bzfp, this.bods, this.kps);
            }
        }
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2, int n) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var5_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var5_6);
                } else {
                    var5_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var5_6);
                    this.aaa(var5_6, sFListItemTree, ngx3, n);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.cahi = new JTree(defaultMutableTreeNode);
        this.cahi.getSelectionModel().setSelectionMode(1);
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, ngx ngx2, SFListItemTree sFListItemTree) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            if (sFListItemTree.aag(ngx3) == null) {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
            } else {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
                this.aaa(var4_5, ngx3, sFListItemTree);
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.cahi = new JTree(defaultMutableTreeNode);
        this.cahi.getSelectionModel().setSelectionMode(1);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

