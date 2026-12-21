// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import java.text.DecimalFormat;
import java.util.Enumeration;
import java.util.Map;
import javax.swing.DefaultListModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class pml
extends JFrame {
    private static final String caqe = "Spawnpoints Modified";
    private static SFListItemTree hzm;
    JMenuItem caqf;
    JMenuItem caqg;
    private JMenuItem caqh;
    private final luy caqi = new luy();
    private final lwf caqj = new lwf();
    private JPopupMenu caqk;
    JButton caql;
    JFormattedTextField caqm;
    JFormattedTextField caqn;
    private JLabel caqo;
    JList caqp;
    JTree iac;
    JTextField caqq;
    DefaultListModel caqr;

    public pml() {
        this.cpz();
        this.aaa((DefaultMutableTreeNode)this.iac.getModel().getRoot());
        this.setTitle("Mass Modification 4 The Masses - God Edition");
        this.setLocationRelativeTo(null);
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode) {
        Object object;
        hzm = SFGamelogicInfo.sby();
        if (SFResourceConstants.ucn == 0) {
            object = new lsm();
            ((lsm)object).aaa("xml-files/gamelogicinfo/resourcetree.xml", hzm);
            SFResourceConstants.igi();
        }
        object = hzm.dxj(SFResourceConstants.ucn);
        this.aaa(defaultMutableTreeNode, hzm, (ngx)object);
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            if (sFListItemTree.aag(ngx3) == null) {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
            } else {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
                this.aaa(var4_5, sFListItemTree, ngx3);
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void cpz() {
        this.caqn = new JFormattedTextField();
        JLabel jLabel = new JLabel();
        JLabel jLabel2 = new JLabel();
        this.caqm = new JFormattedTextField();
        this.caql = new JButton();
        JPanel jPanel = new JPanel();
        this.caqo = new JLabel();
        JSeparator jSeparator = new JSeparator();
        JScrollPane jScrollPane = new JScrollPane();
        this.iac = new JTree(new DefaultMutableTreeNode("r_Monsters"));
        this.caqq = new JTextField();
        JScrollPane jScrollPane2 = new JScrollPane();
        this.caqr = new DefaultListModel();
        this.caqp = new JList(this.caqr);
        pmo pmo2 = new pmo(this);
        this.caqk = new JPopupMenu();
        this.caqf = new JMenuItem();
        this.caqg = new JMenuItem();
        this.caqh = new JMenuItem();
        this.caqf.setText("Remove");
        this.caqf.addActionListener(pmo2);
        this.caqg.setText("Remove All");
        this.caqg.addActionListener(pmo2);
        this.caqh.setText("Close");
        this.caqk.add(this.caqf);
        this.caqk.add(this.caqg);
        this.caqk.add(new JSeparator());
        this.caqk.add(this.caqh);
        this.setDefaultCloseOperation(3);
        this.caqn.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("0.0"))));
        this.caqn.setHorizontalAlignment(4);
        jLabel.setText("Min");
        jLabel2.setText("Max");
        this.caqm.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("0.0"))));
        this.caqm.setHorizontalAlignment(4);
        this.caql.setText("Go");
        this.caql.addActionListener(pmo2);
        this.caql.setEnabled(false);
        this.caqo.setHorizontalTextPosition(2);
        GroupLayout groupLayout = new GroupLayout(jPanel);
        jPanel.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.caqo, -2, 211, -2).addContainerGap(208, Short.MAX_VALUE)).addComponent(jSeparator, -1, 429, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(jSeparator, -2, 2, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.caqo, -2, 11, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.iac.addMouseListener(pmo2);
        jScrollPane.setViewportView(this.iac);
        this.caqq.setText("Search...");
        this.caqq.addActionListener(pmo2);
        this.caqp.addMouseListener(pmo2);
        jScrollPane2.setViewportView(this.caqp);
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addComponent(this.caqq, -2, 107, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE).addComponent(jLabel)).addComponent(jScrollPane, -1, 232, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.caqn, -2, 36, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.caqm, -2, 36, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.caql, -2, 65, -2)).addComponent(jScrollPane2, -1, 171, Short.MAX_VALUE)).addContainerGap()).addComponent(jPanel, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jScrollPane2, -1, 259, Short.MAX_VALUE).addComponent(jScrollPane, -1, 259, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel).addComponent(this.caqn, -2, -1, -2).addComponent(jLabel2).addComponent(this.caqm, -2, -1, -2).addComponent(this.caql).addComponent(this.caqq, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel, -2, -1, -2)));
        this.pack();
    }

    void uag() {
        String string = (String)this.caqp.getSelectedValue();
        if (string == null) {
            return;
        }
        int n = this.caqp.getSelectedIndex();
        this.caqr.remove(n);
        this.caql.setEnabled(this.caqr.getSize() > 0);
    }

    void ago(ActionEvent actionEvent) {
        if (this.caqr.isEmpty()) {
            return;
        }
        Number number = (Number)this.caqn.getValue();
        Number number2 = (Number)this.caqm.getValue();
        if (number == null || number2 == null) {
            return;
        }
        Object[] objectArray = this.caqr.toArray();
        float f = number.floatValue();
        float f2 = number2.floatValue();
        File file = new File(SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/");
        File[] fileArray = file.listFiles(new pmm(this, file));
        int n = 0;
        int n2 = 0;
        for (File file2 : fileArray) {
            if (!file2.isFile()) continue;
            ++n2;
            String string = file2.getName();
            SFAISpawnpoint sFAISpawnpoint = this.caqi.bis(string);
            Map map2 = sFAISpawnpoint.dia();
            for (Object object : objectArray) {
                if (!map2.containsKey(object.toString().toLowerCase())) continue;
                float f3 = SFAIConstants.aab(sFAISpawnpoint.dic());
                if (sFAISpawnpoint.dij() > f3) {
                    sFAISpawnpoint.aev(f3);
                }
                sFAISpawnpoint.aet(f);
                sFAISpawnpoint.aes(f2);
                ++n;
                try {
                    this.caqj.aaa(sFAISpawnpoint);
                }
                catch (Exception exception) {
                    SFAIConstants.jaj.bro(sFAISpawnpoint.toString() + " " + exception.getMessage());
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n);
        stringBuilder.append('/');
        stringBuilder.append(n2);
        stringBuilder.append(' ');
        stringBuilder.append(caqe);
        this.caqo.setText(stringBuilder.toString());
    }

    public static void main(String[] stringArray) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception exception) {
            // empty catch block
        }
        EventQueue.invokeLater(new pmn());
    }

    void agp(ActionEvent actionEvent) {
        this.uah();
    }

    void aas(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.iac.getLastSelectedPathComponent();
            if (((DefaultTreeModel)this.iac.getModel()).isLeaf(defaultMutableTreeNode) && !this.caqr.contains(defaultMutableTreeNode.toString())) {
                this.caqr.addElement(defaultMutableTreeNode.toString());
                if (!this.caql.isEnabled()) {
                    this.caql.setEnabled(true);
                }
            }
        }
    }

    private void uah() {
        this.iac.collapseRow(0);
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(((DefaultTreeModel)this.iac.getModel()).getRoot());
        Enumeration enumeration = ((DefaultMutableTreeNode)defaultMutableTreeNode.getUserObject()).depthFirstEnumeration();
        String string = this.caqq.getText();
        if (string == null || "".equalsIgnoreCase(string)) {
            return;
        }
        TreePath[] treePathArray = new TreePath[]{};
        while (enumeration.hasMoreElements()) {
            DefaultMutableTreeNode defaultMutableTreeNode2 = (DefaultMutableTreeNode)enumeration.nextElement();
            if (!((String)defaultMutableTreeNode2.getUserObject()).toLowerCase().contains(string.toLowerCase())) continue;
            Object[] objectArray = ((DefaultTreeModel)this.iac.getModel()).getPathToRoot(defaultMutableTreeNode2);
            TreePath treePath = new TreePath(objectArray);
            this.iac.scrollPathToVisible(treePath);
            TreePath[] treePathArray2 = new TreePath[treePathArray.length + 1];
            System.arraycopy(treePathArray, 0, treePathArray2, 0, treePathArray.length);
            treePathArray = treePathArray2;
            treePathArray[treePathArray.length - 1] = treePath;
        }
        this.iac.setSelectionPaths(treePathArray);
    }

    void aat(MouseEvent mouseEvent) {
        if (mouseEvent.isPopupTrigger()) {
            this.caqk.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
        }
    }
}

