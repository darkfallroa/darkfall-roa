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

public class kra
extends JFrame {
    private static final String kHF = "Spawnpoints Modified";
    private static dux fiN;
    JMenuItem kHG;
    JMenuItem kHH;
    private JMenuItem kHI;
    private final auy kHJ = new auy();
    private final jew kHK = new jew();
    private JPopupMenu popupMenu;
    JButton jto;
    JFormattedTextField kHL;
    JFormattedTextField kHM;
    private JLabel kHN;
    JList kHO;
    JTree fja;
    JTextField kHP;
    DefaultListModel kHQ;

    public kra() {
        this.hf();
        this.b((DefaultMutableTreeNode)this.fja.getModel().getRoot());
        this.setTitle("Mass Modification 4 The Masses - God Edition");
        this.setLocationRelativeTo(null);
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode) {
        Object object;
        fiN = hsj.bvJ();
        if (lft.kYd == 0) {
            object = new gwt();
            ((gwt)object).a("xml-files/gamelogicinfo/resourcetree.xml", fiN);
            lft.iu();
        }
        object = fiN.pi(lft.kYd);
        this.c(defaultMutableTreeNode, fiN, (fcv)object);
    }

    private void c(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            DefaultMutableTreeNode defaultMutableTreeNode2;
            if (dux2.d(fcv3) == null) {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
            } else {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.c(defaultMutableTreeNode2, dux2, fcv3);
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void hf() {
        this.kHM = new JFormattedTextField();
        JLabel jLabel = new JLabel();
        JLabel jLabel2 = new JLabel();
        this.kHL = new JFormattedTextField();
        this.jto = new JButton();
        JPanel jPanel = new JPanel();
        this.kHN = new JLabel();
        JSeparator jSeparator = new JSeparator();
        JScrollPane jScrollPane = new JScrollPane();
        this.fja = new JTree(new DefaultMutableTreeNode("r_Monsters"));
        this.kHP = new JTextField();
        JScrollPane jScrollPane2 = new JScrollPane();
        this.kHQ = new DefaultListModel();
        this.kHO = new JList(this.kHQ);
        hte hte2 = new hte(this);
        this.popupMenu = new JPopupMenu();
        this.kHG = new JMenuItem();
        this.kHH = new JMenuItem();
        this.kHI = new JMenuItem();
        this.kHG.setText("Remove");
        this.kHG.addActionListener(hte2);
        this.kHH.setText("Remove All");
        this.kHH.addActionListener(hte2);
        this.kHI.setText("Close");
        this.popupMenu.add(this.kHG);
        this.popupMenu.add(this.kHH);
        this.popupMenu.add(new JSeparator());
        this.popupMenu.add(this.kHI);
        this.setDefaultCloseOperation(3);
        this.kHM.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("0.0"))));
        this.kHM.setHorizontalAlignment(4);
        jLabel.setText("Min");
        jLabel2.setText("Max");
        this.kHL.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("0.0"))));
        this.kHL.setHorizontalAlignment(4);
        this.jto.setText("Go");
        this.jto.addActionListener(hte2);
        this.jto.setEnabled(false);
        this.kHN.setHorizontalTextPosition(2);
        GroupLayout groupLayout = new GroupLayout(jPanel);
        jPanel.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.kHN, -2, 211, -2).addContainerGap(208, Short.MAX_VALUE)).addComponent(jSeparator, -1, 429, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(jSeparator, -2, 2, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.kHN, -2, 11, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.fja.addMouseListener(hte2);
        jScrollPane.setViewportView(this.fja);
        this.kHP.setText("Search...");
        this.kHP.addActionListener(hte2);
        this.kHO.addMouseListener(hte2);
        jScrollPane2.setViewportView(this.kHO);
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addComponent(this.kHP, -2, 107, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE).addComponent(jLabel)).addComponent(jScrollPane, -1, 232, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.kHM, -2, 36, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.kHL, -2, 36, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jto, -2, 65, -2)).addComponent(jScrollPane2, -1, 171, Short.MAX_VALUE)).addContainerGap()).addComponent(jPanel, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jScrollPane2, -1, 259, Short.MAX_VALUE).addComponent(jScrollPane, -1, 259, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel).addComponent(this.kHM, -2, -1, -2).addComponent(jLabel2).addComponent(this.kHL, -2, -1, -2).addComponent(this.jto).addComponent(this.kHP, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel, -2, -1, -2)));
        this.pack();
    }

    void ceK() {
        String string = (String)this.kHO.getSelectedValue();
        if (string == null) {
            return;
        }
        int n2 = this.kHO.getSelectedIndex();
        this.kHQ.remove(n2);
        this.jto.setEnabled(this.kHQ.getSize() > 0);
    }

    void cY(ActionEvent actionEvent) {
        if (this.kHQ.isEmpty()) {
            return;
        }
        Number number = (Number)this.kHM.getValue();
        Number number2 = (Number)this.kHL.getValue();
        if (number == null || number2 == null) {
            return;
        }
        Object[] objectArray = this.kHQ.toArray();
        float f2 = number.floatValue();
        float f3 = number2.floatValue();
        File file = new File(hip.igT + "xml-files/object/spawnpoint/");
        File[] fileArray = file.listFiles(new cue(this, file));
        int n2 = 0;
        int n3 = 0;
        for (File file2 : fileArray) {
            if (!file2.isFile()) continue;
            ++n3;
            String string = file2.getName();
            eal eal2 = this.kHJ.cN(string);
            Map map2 = eal2.ayG();
            for (Object object : objectArray) {
                if (!map2.containsKey(object.toString().toLowerCase())) continue;
                float f4 = hpf.c(eal2.ayI());
                if (eal2.getRadius() > f4) {
                    eal2.setRadius(f4);
                }
                eal2.fr(f2);
                eal2.fq(f3);
                ++n2;
                try {
                    this.kHK.c(eal2);
                }
                catch (Exception exception) {
                    hpf.aP.error(eal2.toString() + " " + exception.getMessage());
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append('/');
        stringBuilder.append(n3);
        stringBuilder.append(' ');
        stringBuilder.append(kHF);
        this.kHN.setText(stringBuilder.toString());
    }

    public static void main(String[] stringArray) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception exception) {
            // empty catch block
        }
        EventQueue.invokeLater(new cui());
    }

    void cZ(ActionEvent actionEvent) {
        this.bNE();
    }

    void r(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.fja.getLastSelectedPathComponent();
            if (((DefaultTreeModel)this.fja.getModel()).isLeaf(defaultMutableTreeNode) && !this.kHQ.contains(defaultMutableTreeNode.toString())) {
                this.kHQ.addElement(defaultMutableTreeNode.toString());
                if (!this.jto.isEnabled()) {
                    this.jto.setEnabled(true);
                }
            }
        }
    }

    private void bNE() {
        this.fja.collapseRow(0);
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(((DefaultTreeModel)this.fja.getModel()).getRoot());
        Enumeration enumeration = ((DefaultMutableTreeNode)defaultMutableTreeNode.getUserObject()).depthFirstEnumeration();
        String string = this.kHP.getText();
        if (string == null || "".equalsIgnoreCase(string)) {
            return;
        }
        TreePath[] treePathArray = new TreePath[]{};
        while (enumeration.hasMoreElements()) {
            DefaultMutableTreeNode defaultMutableTreeNode2 = (DefaultMutableTreeNode)enumeration.nextElement();
            if (!((String)defaultMutableTreeNode2.getUserObject()).toLowerCase().contains(string.toLowerCase())) continue;
            Object[] objectArray = ((DefaultTreeModel)this.fja.getModel()).getPathToRoot(defaultMutableTreeNode2);
            TreePath treePath = new TreePath(objectArray);
            this.fja.scrollPathToVisible(treePath);
            TreePath[] treePathArray2 = new TreePath[treePathArray.length + 1];
            System.arraycopy(treePathArray, 0, treePathArray2, 0, treePathArray.length);
            treePathArray = treePathArray2;
            treePathArray[treePathArray.length - 1] = treePath;
        }
        this.fja.setSelectionPaths(treePathArray);
    }

    void s(MouseEvent mouseEvent) {
        if (mouseEvent.isPopupTrigger()) {
            this.popupMenu.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
        }
    }
}

