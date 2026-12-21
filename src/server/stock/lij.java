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

public class lij
extends JInternalFrame
implements cba {
    private JButton lkw;
    private JCheckBox lkx;
    private JTree lky;
    private JButton tU;
    private JComboBox cAy;
    private JLabel dv;
    private JLabel Nx;
    private JList aJu;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JPanel avC;
    private JPanel avD;
    private JPanel cGC;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JScrollPane cGG;
    private JSplitPane lkz;
    private JTextArea gQM;
    List dHU = kvs.cgy();
    private frh fx;
    private boolean jNh = false;

    public lij() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.lkz = new JSplitPane();
        this.avD = new JPanel();
        this.avC = new JPanel();
        this.cGG = new JScrollPane();
        this.lky = new JTree();
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.lkw = new JButton();
        this.dv = new JLabel();
        this.tX = new JPanel();
        this.cAy = new JComboBox();
        this.Nx = new JLabel();
        this.lkx = new JCheckBox();
        this.tU = new JButton();
        this.cGC = new JPanel();
        this.tW = new JPanel();
        this.ua = new JScrollPane();
        this.gQM = new JTextArea();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Create Structure nodes from template");
        this.lkz.setDividerLocation(400);
        this.lkz.setOrientation(0);
        this.avC.setBorder(BorderFactory.createTitledBorder("Structure Info List"));
        this.lky.addMouseListener(new gfk(this));
        this.cGG.setViewportView(this.lky);
        GroupLayout groupLayout = new GroupLayout((Container)this.avC);
        this.avC.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.cGG, -1, 354, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.cGG, -1, 328, Short.MAX_VALUE).addContainerGap()));
        this.tV.setBorder(BorderFactory.createTitledBorder("Structures to add"));
        this.aJu.addMouseListener(new gfi(this));
        this.tZ.setViewportView(this.aJu);
        this.lkw.setText("Choose Resources");
        this.lkw.addActionListener(new gfj(this));
        this.dv.setText("<html>Right-click on resources to delete them.</html>");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (Component)this.tZ, -1, 258, Short.MAX_VALUE).add((Component)this.dv, -1, 258, Short.MAX_VALUE).add((Component)this.lkw)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.dv).addPreferredGap(0).add((Component)this.tZ, -1, 274, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.lkw).addContainerGap()));
        this.cAy.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.Nx.setText("Choose Template:");
        this.lkx.setText("Replace Old Nodes");
        this.lkx.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.lkx.setMargin(new Insets(0, 0, 0, 0));
        this.tU.setText("Add to StructureList file");
        this.tU.addActionListener(new gfg(this));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.Nx).add((Component)this.cAy, 0, 167, Short.MAX_VALUE).add(2, (GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.lkx).add((Component)this.tU))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.Nx).addPreferredGap(0).add((Component)this.cAy, -2, -1, -2).addPreferredGap(0, 277, Short.MAX_VALUE).add((Component)this.lkx).add((Component)this.tU).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.avD);
        this.avD.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.avC, -1, -1, Short.MAX_VALUE).add(18, 18, 18).add((Component)this.tV, -2, -1, -2).addPreferredGap(0).add((Component)this.tX, -2, -1, -2).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE).add((Component)this.avC, -1, -1, Short.MAX_VALUE).add((Component)this.tX, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        this.lkz.setTopComponent(this.avD);
        this.tW.setBorder(BorderFactory.createTitledBorder("Result log"));
        this.gQM.setColumns(20);
        this.gQM.setRows(5);
        this.ua.setViewportView(this.gQM);
        GroupLayout groupLayout5 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.ua, -1, 855, Short.MAX_VALUE).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.ua, -1, 202, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout6 = new GroupLayout((Container)this.cGC);
        this.cGC.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.tW, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.tW, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.lkz.setBottomComponent(this.cGC);
        GroupLayout groupLayout7 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.lkz, -1, 909, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.lkz, -1, 668, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    private void u(MouseEvent mouseEvent) {
        this.mouseClicked(mouseEvent);
    }

    private void a(ActionEvent actionEvent) {
        this.cma();
    }

    private void da(ActionEvent actionEvent) {
        this.bct();
    }

    private void v(MouseEvent mouseEvent) {
        this.w(mouseEvent);
    }

    private void it() {
        this.aJu.setListData(new Vector());
        this.lky.setModel(new DefaultTreeModel(this.cmb()));
        this.a(this.lky, new TreePath(this.lky.getModel().getRoot()), true);
        this.zV();
    }

    private void zV() {
        File file = new File(hip.igT + "xml-files/worldbuilder/structure-templates/");
        File[] fileArray = file.listFiles();
        Vector<String> vector = new Vector<String>();
        for (int i2 = 0; i2 < fileArray.length; ++i2) {
            File file2 = fileArray[i2];
            if (!file2.isFile()) continue;
            vector.add(file2.getName());
        }
        this.cAy.setModel(new DefaultComboBoxModel(vector));
    }

    private void w(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 3) {
            dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : right button clicked!");
            Point point = mouseEvent.getPoint();
            TreePath treePath = this.lky.getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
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
            int n2 = JOptionPane.showConfirmDialog(this, "Delete Selected resource [" + string + "] from StructureInfoList file?");
            if (n2 != 0) {
                return;
            }
            kdd kdd2 = new kdd();
            try {
                kdd2.qf(string);
                hsj.bwx().clear();
                kdd2.qe("xml-files/gamelogicinfo/structuresinfolist.xml");
                this.lky.setModel(new DefaultTreeModel(this.cmb()));
                this.lky.revalidate();
                this.a(this.lky, new TreePath(this.lky.getModel().getRoot()), true);
            }
            catch (iyg iyg2) {
                dkh.c(0, this.getClass().getSimpleName(), "addResources() : Exception when removing node from Structurinfolist \n" + iyg2);
            }
        }
    }

    private void a(JTree jTree, TreePath treePath, boolean bl2) {
        TreeNode treeNode = (TreeNode)treePath.getLastPathComponent();
        if (treeNode.getChildCount() >= 0) {
            Enumeration enumeration = treeNode.children();
            while (enumeration.hasMoreElements()) {
                TreeNode treeNode2 = (TreeNode)enumeration.nextElement();
                TreePath treePath2 = treePath.pathByAddingChild(treeNode2);
                this.a(jTree, treePath2, bl2);
            }
        }
        if (bl2) {
            jTree.expandPath(treePath);
        } else {
            jTree.collapsePath(treePath);
        }
    }

    @Override
    public void aT(String string) {
        this.dHU.add(string);
        Object[] objectArray = this.dHU.toArray(new Object[this.dHU.size()]);
        this.aJu.setListData(objectArray);
        this.aJu.revalidate();
        this.aJu.repaint();
    }

    private void bct() {
        hok hok2 = new hok((Frame)this.fx, false, this);
        hok2.setLocationRelativeTo(this);
        hok2.dq(true);
        hok2.lt(false);
        hok2.setVisible(true);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void cma() {
        boolean bl2 = this.lkx.isSelected();
        kdd kdd2 = new kdd();
        String string = "";
        String string2 = (String)this.cAy.getSelectedItem();
        if (string2 == null) {
            string2 = "structtemplate.xml";
        }
        int n2 = 0;
        for (String string3 : this.dHU) {
            try {
                int n3 = hsj.bvJ().getType(string3);
                fcv fcv2 = hsj.bvJ().pi(n3);
                boolean bl3 = hsj.bvJ().b(fcv2);
                if (bl3) {
                    boolean bl4 = kdd2.b(string3, bl2, string2);
                    if (bl4) {
                        string = string + "\nResource [" + string3 + "] added to structureInfoList file.";
                        ++n2;
                        continue;
                    }
                    string = string + "\nResource [" + string3 + "] already exists in structureInfoList file! Not added.";
                    continue;
                }
                List list = hsj.bvJ().a(fcv2, true);
                for (fcv fcv3 : list) {
                    string3 = fcv3.getName();
                    boolean bl5 = kdd2.s(string3, bl2);
                    if (bl5) {
                        string = string + "\nResource [" + string3 + "] added to structureInfoList file.(rec)";
                        ++n2;
                        continue;
                    }
                    string = string + "\nResource [" + string3 + "] already exists in structureInfoList file! Not added.";
                }
            }
            catch (Exception exception) {
                dkh.c(0, this.getClass().getSimpleName(), "addResources() : BLABLA -> " + exception);
                return;
            }
        }
        string = string + "\nAdded [" + n2 + "] nodes to structureInfoList file.";
        this.gQM.setText(string);
        JOptionPane.showMessageDialog(this, "Added [" + n2 + "] resoure nodes to structureInfoList file.");
        this.dHU.clear();
        Object[] objectArray = this.dHU.toArray(new Object[this.dHU.size()]);
        this.aJu.setListData(objectArray);
        this.aJu.revalidate();
        this.aJu.repaint();
        try {
            hsj.bwx().clear();
            kdd2.qe("xml-files/gamelogicinfo/structuresinfolist.xml");
            this.lky.setModel(new DefaultTreeModel(this.cmb()));
            this.lky.revalidate();
            this.a(this.lky, new TreePath(this.lky.getModel().getRoot()), true);
        }
        catch (iyg iyg2) {
            dkh.c(0, this.getClass().getSimpleName(), "addResources() : Exception parsing StructurInfoFile: \n" + iyg2);
        }
    }

    private DefaultMutableTreeNode cmb() {
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode("RootNode!");
        Map map2 = hsj.bwx();
        dux dux2 = hsj.bvJ();
        dkh.c(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Nr of Infos = " + map2.size());
        for (Integer n2 : map2.keySet()) {
            ArrayList arrayList = kvs.cgy();
            fcv fcv2 = dux2.pi(n2);
            assert (fcv2 != null);
            arrayList.add(fcv2.getName());
            while (fcv2 != null && dux2.f(fcv2) != null) {
                dkh.c(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Add item = " + fcv2.getName() + ", parent = " + dux2.f(fcv2));
                if ((fcv2 = dux2.f(fcv2)) == null) continue;
                arrayList.add(fcv2.getName());
            }
            DefaultMutableTreeNode defaultMutableTreeNode2 = defaultMutableTreeNode;
            block2: for (int i2 = arrayList.size() - 1; i2 >= 0; --i2) {
                String string = (String)arrayList.get(i2);
                dkh.c(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : ResName = " + string);
                boolean bl2 = true;
                while (bl2) {
                    DefaultMutableTreeNode defaultMutableTreeNode3;
                    bl2 = false;
                    Enumeration enumeration = defaultMutableTreeNode2.children();
                    while (enumeration.hasMoreElements()) {
                        defaultMutableTreeNode3 = (DefaultMutableTreeNode)enumeration.nextElement();
                        if (!defaultMutableTreeNode3.getUserObject().equals(string)) continue;
                        dkh.c(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Found Object in path equals = " + string);
                        defaultMutableTreeNode2 = defaultMutableTreeNode3;
                        bl2 = true;
                        continue block2;
                    }
                    if (bl2) continue;
                    dkh.c(0, this.getClass().getSimpleName(), "getStructureInfoRootNode() : Node NOT Found. Adding  [" + string + "]  to  Parent = " + defaultMutableTreeNode2.getUserObject());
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
            dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : right button clicked!");
            Point point = mouseEvent.getPoint();
            int n2 = this.aJu.locationToIndex(mouseEvent.getPoint());
            this.aJu.setSelectedIndex(n2);
            int n3 = JOptionPane.showConfirmDialog(this, "Delete Selected resource from list?");
            if (n3 == 0) {
                this.dHU.remove(n2);
                Object[] objectArray = this.dHU.toArray(new Object[this.dHU.size()]);
                this.aJu.setListData(objectArray);
                this.aJu.revalidate();
                this.aJu.repaint();
            }
        }
    }

    static /* synthetic */ void a(lij lij2, MouseEvent mouseEvent) {
        lij2.v(mouseEvent);
    }

    static /* synthetic */ void b(lij lij2, MouseEvent mouseEvent) {
        lij2.u(mouseEvent);
    }

    static /* synthetic */ void a(lij lij2, ActionEvent actionEvent) {
        lij2.da(actionEvent);
    }

    static /* synthetic */ void b(lij lij2, ActionEvent actionEvent) {
        lij2.a(actionEvent);
    }
}

