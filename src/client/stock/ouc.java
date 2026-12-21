// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ouc
extends JInternalFrame
implements njc {
    private JButton bysl;
    private JCheckBox bysm;
    private JTree bysn;
    private JButton bwcd;
    private JComboBox bwip;
    private JLabel icj;
    private JLabel ick;
    private JList bwhn;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JPanel ibi;
    private JPanel ibj;
    private JPanel ibk;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JScrollPane bxao;
    private JSplitPane byso;
    private JTextArea bxrp;
    List Resources = ner.rzj();
    private nvt bwdk;
    private boolean apuf = false;

    public ouc() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.byso = new JSplitPane();
        this.ibj = new JPanel();
        this.ibi = new JPanel();
        this.bxao = new JScrollPane();
        this.bysn = new JTree();
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.bysl = new JButton();
        this.icj = new JLabel();
        this.bwih = new JPanel();
        this.bwip = new JComboBox();
        this.ick = new JLabel();
        this.bysm = new JCheckBox();
        this.bwcd = new JButton();
        this.ibk = new JPanel();
        this.bwcg = new JPanel();
        this.hzz = new JScrollPane();
        this.bxrp = new JTextArea();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Create Structure nodes from template");
        this.byso.setDividerLocation(400);
        this.byso.setOrientation(0);
        this.ibi.setBorder(BorderFactory.createTitledBorder("Structure Info List"));
        this.bysn.addMouseListener(new oud(this));
        this.bxao.setViewportView(this.bysn);
        GroupLayout groupLayout = new GroupLayout((Container)this.ibi);
        this.ibi.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bxao, -1, 354, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bxao, -1, 328, Short.MAX_VALUE).addContainerGap()));
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Structures to add"));
        this.bwhn.addMouseListener(new oue(this));
        this.hzy.setViewportView(this.bwhn);
        this.bysl.setText("Choose Resources");
        this.bysl.addActionListener(new ouf(this));
        this.icj.setText("<html>Right-click on resources to delete them.</html>");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (Component)this.hzy, -1, 258, Short.MAX_VALUE).add((Component)this.icj, -1, 258, Short.MAX_VALUE).add((Component)this.bysl)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.icj).addPreferredGap(0).add((Component)this.hzy, -1, 274, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.bysl).addContainerGap()));
        this.bwip.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.ick.setText("Choose Template:");
        this.bysm.setText("Replace Old Nodes");
        this.bysm.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bysm.setMargin(new Insets(0, 0, 0, 0));
        this.bwcd.setText("Add to StructureList file");
        this.bwcd.addActionListener(new oug(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.ick).add((Component)this.bwip, 0, 167, Short.MAX_VALUE).add(2, (GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bysm).add((Component)this.bwcd))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.ick).addPreferredGap(0).add((Component)this.bwip, -2, -1, -2).addPreferredGap(0, 277, Short.MAX_VALUE).add((Component)this.bysm).add((Component)this.bwcd).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.ibj);
        this.ibj.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.ibi, -1, -1, Short.MAX_VALUE).add(18, 18, 18).add((Component)this.bwcf, -2, -1, -2).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).add((Component)this.ibi, -1, -1, Short.MAX_VALUE).add((Component)this.bwih, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        this.byso.setTopComponent(this.ibj);
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Result log"));
        this.bxrp.setColumns(20);
        this.bxrp.setRows(5);
        this.hzz.setViewportView(this.bxrp);
        GroupLayout groupLayout5 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.hzz, -1, 855, Short.MAX_VALUE).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.hzz, -1, 202, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout6 = new GroupLayout((Container)this.ibk);
        this.ibk.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.byso.setBottomComponent(this.ibk);
        GroupLayout groupLayout7 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.byso, -1, 909, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.byso, -1, 668, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void aao(MouseEvent mouseEvent) {
        this.mouseClicked(mouseEvent);
    }

    void aah(ActionEvent actionEvent) {
        this.trv();
    }

    void ael(ActionEvent actionEvent) {
        this.trb();
    }

    void aap(MouseEvent mouseEvent) {
        this.aaq(mouseEvent);
    }

    private void tes() {
        this.bwhn.setListData(new Vector());
        this.bysn.setModel(new DefaultTreeModel(this.trw()));
        this.aaa(this.bysn, new TreePath(this.bysn.getModel().getRoot()), true);
        this.tmy();
    }

    private void tmy() {
        File file = new File(SFDarkfallConfig.bprh + "xml-files/worldbuilder/structure-templates/");
        File[] fileArray = file.listFiles();
        Vector<String> vector = new Vector<String>();
        for (int i = 0; i < fileArray.length; ++i) {
            File file2 = fileArray[i];
            if (!file2.isFile()) continue;
            vector.add(file2.getName());
        }
        this.bwip.setModel(new DefaultComboBoxModel(vector));
    }

    private void aaq(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 3) {
            nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : right button clicked!");
            Point point = mouseEvent.getPoint();
            TreePath treePath = this.bysn.getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
            if (treePath == null) {
                return;
            }
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)treePath.getLastPathComponent();
            if (!defaultMutableTreeNode.isLeaf()) {
                return;
            }
            String string = (String)defaultMutableTreeNode.getUserObject();
            if (string == null) {
                return;
            }
            int n = JOptionPane.showConfirmDialog(this, "Delete Selected resource [" + string + "] from StructureInfoList file?");
            if (n != 0) {
                return;
            }
            lyv lyv2 = new lyv();
            try {
                lyv2.bkw(string);
                SFGamelogicInfo.sdp().clear();
                lyv2.bkv("xml-files/gamelogicinfo/structuresinfolist.xml");
                this.bysn.setModel(new DefaultTreeModel(this.trw()));
                this.bysn.revalidate();
                this.aaa(this.bysn, new TreePath(this.bysn.getModel().getRoot()), true);
            }
            catch (acf acf2) {
                nhv.aav(0, this.getClass().getSimpleName(), "addResources() : Exception when removing node from Structurinfolist \n" + String.valueOf(acf2));
            }
        }
    }

    private void aaa(JTree jTree, TreePath treePath, boolean bl) {
        TreeNode treeNode = (TreeNode)treePath.getLastPathComponent();
        if (treeNode.getChildCount() >= 0) {
            Enumeration enumeration = treeNode.children();
            while (enumeration.hasMoreElements()) {
                TreeNode treeNode2 = (TreeNode)enumeration.nextElement();
                TreePath treePath2 = treePath.pathByAddingChild(treeNode2);
                this.aaa(jTree, treePath2, bl);
            }
        }
        if (bl) {
            jTree.expandPath(treePath);
        } else {
            jTree.collapsePath(treePath);
        }
    }

    @Override
    public void bst(String string) {
        this.Resources.add(string);
        Object[] objectArray = this.Resources.toArray(new Object[this.Resources.size()]);
        this.bwhn.setListData(objectArray);
        this.bwhn.revalidate();
        this.bwhn.repaint();
    }

    private void trb() {
        osa osa2 = new osa((Frame)this.bwdk, false, this);
        osa2.setLocationRelativeTo(this);
        osa2.brj(true);
        osa2.bri(false);
        osa2.setVisible(true);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void trv() {
        boolean bl = this.bysm.isSelected();
        lyv lyv2 = new lyv();
        Object object = "";
        String string = (String)this.bwip.getSelectedItem();
        if (string == null) {
            string = "structtemplate.xml";
        }
        int n = 0;
        for (String string2 : this.Resources) {
            try {
                int n2 = SFGamelogicInfo.sby().arm(string2);
                ngx ngx2 = SFGamelogicInfo.sby().dxj(n2);
                boolean bl2 = SFGamelogicInfo.sby().aae(ngx2);
                if (bl2) {
                    boolean bl3 = lyv2.aac(string2, bl, string);
                    if (bl3) {
                        object = (String)object + "\nResource [" + string2 + "] added to structureInfoList file.";
                        ++n;
                        continue;
                    }
                    object = (String)object + "\nResource [" + string2 + "] already exists in structureInfoList file! Not added.";
                    continue;
                }
                List list = SFGamelogicInfo.sby().aaa(ngx2, true);
                for (ngx ngx3 : list) {
                    string2 = ngx3.getName();
                    boolean bl4 = lyv2.aaw(string2, bl);
                    if (bl4) {
                        object = (String)object + "\nResource [" + string2 + "] added to structureInfoList file.(rec)";
                        ++n;
                        continue;
                    }
                    object = (String)object + "\nResource [" + string2 + "] already exists in structureInfoList file! Not added.";
                }
            }
            catch (Exception exception) {
                nhv.aav(0, this.getClass().getSimpleName(), "addResources() : BLABLA -> " + String.valueOf(exception));
                return;
            }
        }
        object = (String)object + "\nAdded [" + n + "] nodes to structureInfoList file.";
        this.bxrp.setText((String)object);
        JOptionPane.showMessageDialog(this, "Added [" + n + "] resoure nodes to structureInfoList file.");
        this.Resources.clear();
        Object[] objectArray = this.Resources.toArray(new Object[this.Resources.size()]);
        this.bwhn.setListData(objectArray);
        this.bwhn.revalidate();
        this.bwhn.repaint();
        try {
            SFGamelogicInfo.sdp().clear();
            lyv2.bkv("xml-files/gamelogicinfo/structuresinfolist.xml");
            this.bysn.setModel(new DefaultTreeModel(this.trw()));
            this.bysn.revalidate();
            this.aaa(this.bysn, new TreePath(this.bysn.getModel().getRoot()), true);
        }
        catch (acf acf2) {
            nhv.aav(0, this.getClass().getSimpleName(), "addResources() : Exception parsing StructurInfoFile: \n" + String.valueOf(acf2));
        }
    }

    private DefaultMutableTreeNode trw() {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode("RootNode!");
        Map map2 = SFGamelogicInfo.sdp();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        nhv.aav(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Nr of Infos = " + map2.size());
        for (Integer n : map2.keySet()) {
            ArrayList arrayList = ner.rzj();
            ngx ngx2 = sFListItemTree.dxj(n);
            assert (ngx2 != null);
            arrayList.add(ngx2.getName());
            while (ngx2 != null && sFListItemTree.aai(ngx2) != null) {
                nhv.aav(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Add item = " + ngx2.getName() + ", parent = " + String.valueOf(sFListItemTree.aai(ngx2)));
                if ((ngx2 = sFListItemTree.aai(ngx2)) == null) continue;
                arrayList.add(ngx2.getName());
            }
            DefaultMutableTreeNode defaultMutableTreeNode2 = defaultMutableTreeNode;
            block2: for (int i = arrayList.size() - 1; i >= 0; --i) {
                String string = (String)arrayList.get(i);
                nhv.aav(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : ResName = " + string);
                boolean bl = true;
                while (bl) {
                    DefaultMutableTreeNode defaultMutableTreeNode3;
                    bl = false;
                    Enumeration enumeration = defaultMutableTreeNode2.children();
                    while (enumeration.hasMoreElements()) {
                        defaultMutableTreeNode3 = (DefaultMutableTreeNode)enumeration.nextElement();
                        if (!defaultMutableTreeNode3.getUserObject().equals(string)) continue;
                        nhv.aav(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Found Object in path equals = " + string);
                        defaultMutableTreeNode2 = defaultMutableTreeNode3;
                        bl = true;
                        continue block2;
                    }
                    if (bl) continue;
                    nhv.aav(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Node NOT Found. Adding  [" + string + "]  to  Parent = " + String.valueOf(defaultMutableTreeNode2.getUserObject()));
                    defaultMutableTreeNode3 = new DefaultMutableTreeNode(string);
                    defaultMutableTreeNode2.add(defaultMutableTreeNode3);
                    defaultMutableTreeNode2 = defaultMutableTreeNode3;
                }
            }
        }
        return defaultMutableTreeNode;
    }

    private void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 3) {
            nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : right button clicked!");
            Point point = mouseEvent.getPoint();
            int n = this.bwhn.locationToIndex(mouseEvent.getPoint());
            this.bwhn.setSelectedIndex(n);
            int n2 = JOptionPane.showConfirmDialog(this, "Delete Selected resource from list?");
            if (n2 == 0) {
                this.Resources.remove(n);
                Object[] objectArray = this.Resources.toArray(new Object[this.Resources.size()]);
                this.bwhn.setListData(objectArray);
                this.bwhn.revalidate();
                this.bwhn.repaint();
            }
        }
    }
}

