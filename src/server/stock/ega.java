// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.event.ChangeEvent;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;

public class ega
extends JFrame {
    private static final float fiM = 0.95f;
    private static final String mZ = "xml-files/gamelogicinfo/creaturemovementspeedlist.xml";
    private static dux fiN;
    private final SFMovementSpeedInfo fiO;
    private final azw fiP = new azw(this);
    private SFMovementSpeedInfo fiQ;
    private boolean fiR;
    private final Map fiS = kvs.cgz();
    private int fiT;
    private int fiU;
    private int fiV;
    private final DecimalFormat fiW = new DecimalFormat();
    private int fiX;
    JLabel ajK;
    JScrollPane tZ;
    JScrollPane ua;
    JButton fiY;
    JList fiZ;
    JTree fja;
    JSlider fjb;
    JSlider fjc;
    JButton cuy;
    JTextField fjd;
    JSlider fje;
    JButton fjf;
    JSlider fjg;

    public ega() {
        this.hf();
        this.fiW.setMaximumFractionDigits(1);
        this.b((DefaultMutableTreeNode)this.fja.getModel().getRoot());
        this.aBT();
        this.fiO = this.fiP.dl(fiN.getName(lft.kYg));
        String string = fiN.getName(lft.kYa);
        SFMovementSpeedInfo sFMovementSpeedInfo = this.fiP.dl(string);
        if (sFMovementSpeedInfo == null) {
            sFMovementSpeedInfo = this.fiP.dm(string);
            sFMovementSpeedInfo.scale(this.fiO, 0.95f);
            sFMovementSpeedInfo.ResourceName = string;
            sFMovementSpeedInfo.ResourceType = lft.kYa;
            this.a(sFMovementSpeedInfo);
        }
        this.fiQ = sFMovementSpeedInfo.clone();
        this.b(this.fiQ);
        this.gT(true);
    }

    private void a(SFMovementSpeedInfo sFMovementSpeedInfo) {
        sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocityClimbing));
        sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocityCrouchWalk));
        sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocityRun));
        sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocityRunStrafe));
        sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocitySprint));
        sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocitySwim));
        sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocitySwimFast));
        sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.fiW.format(sFMovementSpeedInfo.ContactVelocityWalk));
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode) {
        Object object;
        fiN = hsj.bvJ();
        if (lft.kYa == 0) {
            object = new gwt();
            ((gwt)object).a("xml-files/gamelogicinfo/resourcetree.xml", fiN);
            lft.iu();
        }
        object = fiN.pi(lft.kYa);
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

    private boolean aBT() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFMovementSpeedInfo.class);
        String string = null;
        try {
            string = kqo.qF(mZ);
            Object object = xStream.fromXML(string);
            this.fiP.e((List)object);
            return true;
        }
        catch (Exception exception) {
            System.err.println("Parsing of file 'xml-files/gamelogicinfo/creaturemovementspeedlist.xml' failed.");
            return false;
        }
    }

    private void gT(boolean bl2) {
        this.fjg.setEnabled(!bl2);
        this.fjb.setEnabled(!bl2);
        this.fjc.setEnabled(!bl2);
        this.fje.setEnabled(!bl2);
    }

    private void hf() {
        this.tZ = new JScrollPane();
        this.fja = new JTree(new DefaultMutableTreeNode("r_Grounded Monsters"));
        this.fjg = new JSlider();
        this.fjb = new JSlider();
        this.fje = new JSlider();
        this.fjc = new JSlider();
        this.ua = new JScrollPane();
        this.fiZ = new JList(new DefaultListModel());
        this.cuy = new JButton();
        this.fjf = new JButton();
        this.ajK = new JLabel();
        this.fjd = new JTextField();
        this.fiY = new JButton();
        emm emm2 = new emm(this);
        this.setDefaultCloseOperation(3);
        this.setTitle("Creature Speed Info Modifier");
        this.fja.addMouseListener(emm2);
        this.tZ.setViewportView(this.fja);
        this.fjg.setMajorTickSpacing(25);
        this.fjg.setMaximum(300);
        this.fjg.setMinorTickSpacing(5);
        this.fjg.setPaintLabels(true);
        this.fjg.setPaintTicks(true);
        this.fjg.setSnapToTicks(true);
        this.fjg.setToolTipText("% relative to players");
        this.fjg.setValue(100);
        this.fjg.setBorder(BorderFactory.createTitledBorder(null, "Walk", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.fjg.addChangeListener(emm2);
        this.fjb.setMajorTickSpacing(25);
        this.fjb.setMaximum(300);
        this.fjb.setMinorTickSpacing(5);
        this.fjb.setPaintLabels(true);
        this.fjb.setPaintTicks(true);
        this.fjb.setSnapToTicks(true);
        this.fjb.setToolTipText("% relative to players");
        this.fjb.setValue(100);
        this.fjb.setBorder(BorderFactory.createTitledBorder(null, "Run", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.fjb.addChangeListener(emm2);
        this.fje.setMajorTickSpacing(25);
        this.fje.setMaximum(300);
        this.fje.setMinorTickSpacing(5);
        this.fje.setPaintLabels(true);
        this.fje.setPaintTicks(true);
        this.fje.setSnapToTicks(true);
        this.fje.setToolTipText("% relative to players");
        this.fje.setValue(100);
        this.fje.setBorder(BorderFactory.createTitledBorder(null, "Sprint", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.fje.addChangeListener(emm2);
        this.fjc.setMajorTickSpacing(25);
        this.fjc.setMaximum(300);
        this.fjc.setMinorTickSpacing(5);
        this.fjc.setPaintLabels(true);
        this.fjc.setPaintTicks(true);
        this.fjc.setSnapToTicks(true);
        this.fjc.setToolTipText("% relative to players");
        this.fjc.setValue(100);
        this.fjc.setBorder(BorderFactory.createTitledBorder(null, "Run Strafe", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.fjc.addChangeListener(emm2);
        this.ua.setViewportView(this.fiZ);
        this.cuy.setText("Save Selected");
        this.cuy.addActionListener(emm2);
        this.fjf.setText("Undo Selected");
        this.fjf.addActionListener(emm2);
        this.ajK.setText("Search:");
        this.fjd.addActionListener(emm2);
        this.fiY.setText("Load Speed File");
        this.fiY.addActionListener(emm2);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.fiY).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, groupLayout.createSequentialGroup().addComponent(this.ajK).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fjd, -1, 248, Short.MAX_VALUE)).addComponent(this.tZ, -1, 289, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED))).addGap(6, 6, 6).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout.createSequentialGroup().addComponent(this.fjf).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cuy)).addComponent(this.fje, GroupLayout.Alignment.LEADING, -1, 334, Short.MAX_VALUE).addComponent(this.fjc, GroupLayout.Alignment.LEADING, -1, 334, Short.MAX_VALUE).addComponent(this.ua, GroupLayout.Alignment.LEADING, -1, 334, Short.MAX_VALUE).addComponent(this.fjb, -1, 334, Short.MAX_VALUE).addComponent(this.fjg, -1, 334, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.fiY).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.fjg, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fjb, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fje, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fjc, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ua, -2, 147, -2)).addComponent(this.tZ, -1, 439, Short.MAX_VALUE)).addGap(11, 11, 11).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.fjd, -2, -1, -2).addComponent(this.ajK).addComponent(this.cuy).addComponent(this.fjf)).addContainerGap()));
        this.pack();
    }

    protected void b(ChangeEvent changeEvent) {
        int n2 = this.fjb.getValue();
        if (!this.fjb.getValueIsAdjusting()) {
            if (this.fiT != n2 && !this.fiR) {
                String string = this.fiQ.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.fiP.dl(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.fiP.dm(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.fiQ.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.fiO, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityClimbing * (float)this.fjg.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityCrouchWalk * (float)this.fjg.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRun * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRunStrafe * (float)this.fjc.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySprint * (float)this.fje.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwim * (float)this.fjg.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwimFast * (float)this.fje.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityWalk * (float)this.fjg.getValue() / 100.0f));
                if (!this.fiS.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.fiZ.getModel();
                    defaultListModel.addElement(string);
                    this.fiS.put(string, sFMovementSpeedInfo2);
                }
                this.cuy.setEnabled(true);
            }
            this.fiT = n2;
        }
        float f2 = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRun * (float)n2 / 100.0f));
        this.fjb.setBorder(BorderFactory.createTitledBorder(null, "Run " + n2 + "% " + f2, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.fiR = false;
    }

    protected void c(ChangeEvent changeEvent) {
        int n2 = this.fje.getValue();
        if (!this.fje.getValueIsAdjusting()) {
            if (this.fiU != n2 && !this.fiR) {
                String string = this.fiQ.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.fiP.dl(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.fiP.dm(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.fiQ.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.fiO, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                int n3 = this.fjb.getValue() > 105 ? 105 : this.fjb.getValue();
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityClimbing * (float)n3 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityCrouchWalk * (float)n3 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRun * (float)this.fjb.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRunStrafe * (float)this.fjc.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySprint * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwim * (float)n3 / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwimFast * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityWalk * (float)n3 / 100.0f));
                if (!this.fiS.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.fiZ.getModel();
                    defaultListModel.addElement(string);
                    this.fiS.put(string, sFMovementSpeedInfo2);
                }
                this.cuy.setEnabled(true);
            }
            this.fiU = n2;
        }
        this.fiR = false;
        float f2 = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySprint * (float)n2 / 100.0f));
        this.fje.setBorder(BorderFactory.createTitledBorder(null, "Sprint " + this.fje.getValue() + "% " + f2, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
    }

    protected void d(ChangeEvent changeEvent) {
        int n2 = this.fjc.getValue();
        if (!this.fjc.getValueIsAdjusting()) {
            if (this.fiV != n2 && !this.fiR) {
                String string = this.fiQ.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.fiP.dl(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.fiP.dm(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.fiQ.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.fiO, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityClimbing * (float)this.fjg.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityCrouchWalk * (float)this.fjg.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRun * (float)this.fjb.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRunStrafe * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySprint * (float)this.fje.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwim * (float)this.fjg.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwimFast * (float)this.fje.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityWalk * (float)this.fjg.getValue() / 100.0f));
                if (!this.fiS.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.fiZ.getModel();
                    defaultListModel.addElement(string);
                    this.fiS.put(string, sFMovementSpeedInfo2);
                }
                this.cuy.setEnabled(true);
            }
            this.fiV = n2;
        }
        this.fiR = false;
        float f2 = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRunStrafe * (float)n2 / 100.0f));
        this.fjc.setBorder(BorderFactory.createTitledBorder(null, "Run Strafe " + this.fjc.getValue() + "% " + f2, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
    }

    protected void bA(ActionEvent actionEvent) {
        Object object;
        ArrayList<Object> arrayList = new ArrayList<Object>(Arrays.asList(this.fiZ.getSelectedValues()));
        if (arrayList.size() == 0) {
            return;
        }
        ArrayList<Object> arrayList2 = new ArrayList<Object>(Arrays.asList(((DefaultListModel)this.fiZ.getModel()).toArray()));
        for (Object iterator : arrayList) {
            if (!(iterator instanceof String)) continue;
            Object object2 = (String)iterator;
            this.fiS.remove(object2);
            object = this.fiP.dl(fiN.getName(lft.kYa));
            SFMovementSpeedInfo sFMovementSpeedInfo = this.fiP.dl((String)object2);
            if (((SFMovementSpeedInfo)object).hasSameSpeedValues(sFMovementSpeedInfo)) {
                this.fiP.dn((String)object2);
            }
            ((DefaultListModel)this.fiZ.getModel()).removeElement(object2);
        }
        arrayList2.removeAll(arrayList);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.fiP.Ho());
        for (Object object2 : arrayList2) {
            if (!(object2 instanceof String)) continue;
            object = (String)object2;
            arrayList3.remove(this.fiP.dl((String)object));
        }
        this.cuy.setEnabled(this.fiS.size() > 0);
        this.ad(arrayList3);
    }

    protected void bB(ActionEvent actionEvent) {
        Object[] objectArray = this.fiZ.getSelectedValues();
        if (objectArray == null || objectArray.length == 0) {
            return;
        }
        for (Object object : objectArray) {
            if (!(object instanceof String)) continue;
            String string = (String)object;
            SFMovementSpeedInfo sFMovementSpeedInfo = (SFMovementSpeedInfo)this.fiS.remove(string);
            if (this.fiP.dl(fiN.getName(lft.kYa)).hasSameSpeedValues(sFMovementSpeedInfo)) {
                this.fiP.dn(string);
            } else {
                this.fiP.dl(string).copy(sFMovementSpeedInfo);
            }
            ((DefaultListModel)this.fiZ.getModel()).removeElement(string);
            if (this.fiQ == null || !string.equalsIgnoreCase(this.fiQ.ResourceName)) continue;
            this.fiQ = sFMovementSpeedInfo;
        }
        if (this.fiQ != null) {
            this.b(this.fiQ);
        }
        this.cuy.setEnabled(this.fiS.size() > 0);
    }

    protected void bC(ActionEvent actionEvent) {
        this.fja.collapseRow(0);
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(((DefaultTreeModel)this.fja.getModel()).getRoot());
        Enumeration enumeration = ((DefaultMutableTreeNode)defaultMutableTreeNode.getUserObject()).depthFirstEnumeration();
        String string = this.fjd.getText();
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

    protected void bD(ActionEvent actionEvent) {
        this.aBT();
    }

    private void c(MouseEvent mouseEvent) {
        int[] nArray = this.fja.getSelectionRows();
        if (nArray != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.fja.getLastSelectedPathComponent();
            String string = defaultMutableTreeNode.toString();
            if (string == null) {
                return;
            }
            this.fiQ = this.q(string, string).clone();
            if (string.equals("r_Grounded Monsters")) {
                this.gT(true);
            } else {
                this.gT(false);
            }
            this.fiQ.ResourceName = string;
            this.fiQ.ResourceType = fiN.getType(string);
            this.b(this.fiQ);
        }
    }

    private void e(ChangeEvent changeEvent) {
        int n2 = this.fjg.getValue();
        if (!this.fjg.getValueIsAdjusting()) {
            if (this.fiX != n2 && !this.fiR) {
                String string = this.fiQ.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.fiP.dl(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.fiP.dm(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.fiQ.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.fiO, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityClimbing * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityCrouchWalk * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRun * (float)this.fjb.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityRunStrafe * (float)this.fjc.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySprint * (float)this.fje.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwim * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocitySwimFast * (float)this.fje.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityWalk * (float)n2 / 100.0f));
                if (!this.fiS.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.fiZ.getModel();
                    defaultListModel.addElement(string);
                    this.fiS.put(string, sFMovementSpeedInfo2);
                }
                this.cuy.setEnabled(true);
            }
            this.fiX = n2;
        }
        float f2 = Float.parseFloat(this.fiW.format(this.fiO.ContactVelocityWalk * (float)n2 / 100.0f));
        this.fjg.setBorder(BorderFactory.createTitledBorder(null, "Walk " + n2 + "% " + f2, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.fiR = false;
    }

    private void b(SFMovementSpeedInfo sFMovementSpeedInfo) {
        int n2 = (int)(sFMovementSpeedInfo.ContactVelocityWalk * 100.0f / this.fiO.ContactVelocityWalk);
        int n3 = (int)(sFMovementSpeedInfo.ContactVelocityRun * 100.0f / this.fiO.ContactVelocityRun);
        int n4 = (int)(sFMovementSpeedInfo.ContactVelocitySprint * 100.0f / this.fiO.ContactVelocitySprint);
        int n5 = (int)(sFMovementSpeedInfo.ContactVelocityRunStrafe * 100.0f / this.fiO.ContactVelocityRunStrafe);
        if (this.fjg.getValue() != n2) {
            this.fiR = true;
            this.fjg.setValue(n2);
            this.fjg.setValueIsAdjusting(false);
        }
        if (this.fjb.getValue() != n3) {
            this.fiR = true;
            this.fjb.setValue(n3);
            this.fjb.setValueIsAdjusting(false);
        }
        if (this.fje.getValue() != n4) {
            this.fiR = true;
            this.fje.setValue(n4);
            this.fje.setValueIsAdjusting(false);
        }
        if (this.fjc.getValue() != n5) {
            this.fiR = true;
            this.fjc.setValue(n5);
            this.fjc.setValueIsAdjusting(false);
        }
    }

    private SFMovementSpeedInfo q(String string, String string2) {
        SFMovementSpeedInfo sFMovementSpeedInfo = this.fiP.dl(string);
        if (sFMovementSpeedInfo == null) {
            int n2 = fiN.ph(fiN.getType(string));
            if (n2 < 0) {
                return this.fiP.dm(string2);
            }
            String string3 = fiN.getName(n2);
            return this.q(string3, string2);
        }
        return sFMovementSpeedInfo;
    }

    private void ad(List list) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setMode(1001);
        Annotations.configureAliases(xStream, SFMovementSpeedInfo.class);
        xStream.omitField(SFMovementSpeedInfo.class, "ResourceType");
        String string = xStream.toXML(list);
        Document document = jqv.pM(string);
        gbw.b(document, new jtz(hip.igT + mZ));
    }

    public static void main(String[] stringArray) {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        EventQueue.invokeLater(new acg());
    }

    static /* synthetic */ void a(ega ega2, MouseEvent mouseEvent) {
        ega2.c(mouseEvent);
    }

    static /* synthetic */ void a(ega ega2, ChangeEvent changeEvent) {
        ega2.e(changeEvent);
    }
}

