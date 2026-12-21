// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class bbn
extends JFrame {
    private static final float hzk = 0.95f;
    private static final String hzl = "xml-files/gamelogicinfo/creaturemovementspeedlist.xml";
    private static SFListItemTree hzm;
    private final SFMovementSpeedInfo hzn;
    private final bbq hzo = new bbq(this);
    private SFMovementSpeedInfo hzp;
    private boolean hzq;
    private final Map hzr = ner.rzk();
    private int hzs;
    private int hzt;
    private int hzu;
    private final DecimalFormat hzv = new DecimalFormat();
    private int hzw;
    JLabel hzx;
    JScrollPane hzy;
    JScrollPane hzz;
    JButton iaa;
    JList iab;
    JTree iac;
    JSlider iad;
    JSlider iae;
    JButton iaf;
    JTextField iag;
    JSlider iah;
    JButton iai;
    JSlider iaj;

    public bbn() {
        this.cpz();
        this.hzv.setMaximumFractionDigits(1);
        this.aaa((DefaultMutableTreeNode)this.iac.getModel().getRoot());
        this.cpy();
        this.hzn = this.hzo.agy(hzm.dww(SFResourceConstants.ucs));
        String string = hzm.dww(SFResourceConstants.uck);
        SFMovementSpeedInfo sFMovementSpeedInfo = this.hzo.agy(string);
        if (sFMovementSpeedInfo == null) {
            sFMovementSpeedInfo = this.hzo.agz(string);
            sFMovementSpeedInfo.scale(this.hzn, 0.95f);
            sFMovementSpeedInfo.ResourceName = string;
            sFMovementSpeedInfo.ResourceType = SFResourceConstants.uck;
            this.aaa(sFMovementSpeedInfo);
        }
        this.hzp = sFMovementSpeedInfo.clone();
        this.aab(this.hzp);
        this.afs(true);
    }

    private void aaa(SFMovementSpeedInfo sFMovementSpeedInfo) {
        sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocityClimbing));
        sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocityCrouchWalk));
        sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocityRun));
        sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocityRunStrafe));
        sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocitySprint));
        sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocitySwim));
        sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocitySwimFast));
        sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.hzv.format(sFMovementSpeedInfo.ContactVelocityWalk));
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode) {
        Object object;
        hzm = SFGamelogicInfo.sby();
        if (SFResourceConstants.uck == 0) {
            object = new lsm();
            ((lsm)object).aaa("xml-files/gamelogicinfo/resourcetree.xml", hzm);
            SFResourceConstants.igi();
        }
        object = hzm.dxj(SFResourceConstants.uck);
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

    private boolean cpy() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFMovementSpeedInfo.class});
        xStream.processAnnotations(SFMovementSpeedInfo.class);
        String string = null;
        try {
            string = lqq.bex(hzl);
            Object object = xStream.fromXML(string);
            this.hzo.aap((List)object);
            return true;
        }
        catch (Exception exception) {
            System.err.println("Parsing of file 'xml-files/gamelogicinfo/creaturemovementspeedlist.xml' failed.");
            return false;
        }
    }

    private void afs(boolean bl) {
        this.iaj.setEnabled(!bl);
        this.iad.setEnabled(!bl);
        this.iae.setEnabled(!bl);
        this.iah.setEnabled(!bl);
    }

    private void cpz() {
        this.hzy = new JScrollPane();
        this.iac = new JTree(new DefaultMutableTreeNode("r_Grounded Monsters"));
        this.iaj = new JSlider();
        this.iad = new JSlider();
        this.iah = new JSlider();
        this.iae = new JSlider();
        this.hzz = new JScrollPane();
        this.iab = new JList(new DefaultListModel());
        this.iaf = new JButton();
        this.iai = new JButton();
        this.hzx = new JLabel();
        this.iag = new JTextField();
        this.iaa = new JButton();
        bbp bbp2 = new bbp(this);
        this.setDefaultCloseOperation(3);
        this.setTitle("Creature Speed Info Modifier");
        this.iac.addMouseListener(bbp2);
        this.hzy.setViewportView(this.iac);
        this.iaj.setMajorTickSpacing(25);
        this.iaj.setMaximum(300);
        this.iaj.setMinorTickSpacing(5);
        this.iaj.setPaintLabels(true);
        this.iaj.setPaintTicks(true);
        this.iaj.setSnapToTicks(true);
        this.iaj.setToolTipText("% relative to players");
        this.iaj.setValue(100);
        this.iaj.setBorder(BorderFactory.createTitledBorder(null, "Walk", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.iaj.addChangeListener(bbp2);
        this.iad.setMajorTickSpacing(25);
        this.iad.setMaximum(300);
        this.iad.setMinorTickSpacing(5);
        this.iad.setPaintLabels(true);
        this.iad.setPaintTicks(true);
        this.iad.setSnapToTicks(true);
        this.iad.setToolTipText("% relative to players");
        this.iad.setValue(100);
        this.iad.setBorder(BorderFactory.createTitledBorder(null, "Run", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.iad.addChangeListener(bbp2);
        this.iah.setMajorTickSpacing(25);
        this.iah.setMaximum(300);
        this.iah.setMinorTickSpacing(5);
        this.iah.setPaintLabels(true);
        this.iah.setPaintTicks(true);
        this.iah.setSnapToTicks(true);
        this.iah.setToolTipText("% relative to players");
        this.iah.setValue(100);
        this.iah.setBorder(BorderFactory.createTitledBorder(null, "Sprint", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.iah.addChangeListener(bbp2);
        this.iae.setMajorTickSpacing(25);
        this.iae.setMaximum(300);
        this.iae.setMinorTickSpacing(5);
        this.iae.setPaintLabels(true);
        this.iae.setPaintTicks(true);
        this.iae.setSnapToTicks(true);
        this.iae.setToolTipText("% relative to players");
        this.iae.setValue(100);
        this.iae.setBorder(BorderFactory.createTitledBorder(null, "Run Strafe", 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.iae.addChangeListener(bbp2);
        this.hzz.setViewportView(this.iab);
        this.iaf.setText("Save Selected");
        this.iaf.addActionListener(bbp2);
        this.iai.setText("Undo Selected");
        this.iai.addActionListener(bbp2);
        this.hzx.setText("Search:");
        this.iag.addActionListener(bbp2);
        this.iaa.setText("Load Speed File");
        this.iaa.addActionListener(bbp2);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.iaa).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, groupLayout.createSequentialGroup().addComponent(this.hzx).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iag, -1, 248, Short.MAX_VALUE)).addComponent(this.hzy, -1, 289, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED))).addGap(6, 6, 6).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout.createSequentialGroup().addComponent(this.iai).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iaf)).addComponent(this.iah, GroupLayout.Alignment.LEADING, -1, 334, Short.MAX_VALUE).addComponent(this.iae, GroupLayout.Alignment.LEADING, -1, 334, Short.MAX_VALUE).addComponent(this.hzz, GroupLayout.Alignment.LEADING, -1, 334, Short.MAX_VALUE).addComponent(this.iad, -1, 334, Short.MAX_VALUE).addComponent(this.iaj, -1, 334, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.iaa).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.iaj, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iad, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iah, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iae, -2, 67, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hzz, -2, 147, -2)).addComponent(this.hzy, -1, 439, Short.MAX_VALUE)).addGap(11, 11, 11).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.iag, -2, -1, -2).addComponent(this.hzx).addComponent(this.iaf).addComponent(this.iai)).addContainerGap()));
        this.pack();
    }

    protected void aaa(ChangeEvent changeEvent) {
        int n = this.iad.getValue();
        if (!this.iad.getValueIsAdjusting()) {
            if (this.hzs != n && !this.hzq) {
                String string = this.hzp.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.hzo.agy(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.hzo.agz(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.hzp.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.hzn, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityClimbing * (float)this.iaj.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityCrouchWalk * (float)this.iaj.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRun * (float)n / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRunStrafe * (float)this.iae.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySprint * (float)this.iah.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwim * (float)this.iaj.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwimFast * (float)this.iah.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityWalk * (float)this.iaj.getValue() / 100.0f));
                if (!this.hzr.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.iab.getModel();
                    defaultListModel.addElement(string);
                    this.hzr.put(string, sFMovementSpeedInfo2);
                }
                this.iaf.setEnabled(true);
            }
            this.hzs = n;
        }
        float f = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRun * (float)n / 100.0f));
        this.iad.setBorder(BorderFactory.createTitledBorder(null, "Run " + n + "% " + f, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.hzq = false;
    }

    protected void aab(ChangeEvent changeEvent) {
        int n = this.iah.getValue();
        if (!this.iah.getValueIsAdjusting()) {
            if (this.hzt != n && !this.hzq) {
                String string = this.hzp.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.hzo.agy(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.hzo.agz(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.hzp.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.hzn, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                int n2 = this.iad.getValue() > 105 ? 105 : this.iad.getValue();
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityClimbing * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityCrouchWalk * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRun * (float)this.iad.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRunStrafe * (float)this.iae.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySprint * (float)n / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwim * (float)n2 / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwimFast * (float)n / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityWalk * (float)n2 / 100.0f));
                if (!this.hzr.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.iab.getModel();
                    defaultListModel.addElement(string);
                    this.hzr.put(string, sFMovementSpeedInfo2);
                }
                this.iaf.setEnabled(true);
            }
            this.hzt = n;
        }
        this.hzq = false;
        float f = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySprint * (float)n / 100.0f));
        this.iah.setBorder(BorderFactory.createTitledBorder(null, "Sprint " + this.iah.getValue() + "% " + f, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
    }

    protected void aac(ChangeEvent changeEvent) {
        int n = this.iae.getValue();
        if (!this.iae.getValueIsAdjusting()) {
            if (this.hzu != n && !this.hzq) {
                String string = this.hzp.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.hzo.agy(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.hzo.agz(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.hzp.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.hzn, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityClimbing * (float)this.iaj.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityCrouchWalk * (float)this.iaj.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRun * (float)this.iad.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRunStrafe * (float)n / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySprint * (float)this.iah.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwim * (float)this.iaj.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwimFast * (float)this.iah.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityWalk * (float)this.iaj.getValue() / 100.0f));
                if (!this.hzr.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.iab.getModel();
                    defaultListModel.addElement(string);
                    this.hzr.put(string, sFMovementSpeedInfo2);
                }
                this.iaf.setEnabled(true);
            }
            this.hzu = n;
        }
        this.hzq = false;
        float f = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRunStrafe * (float)n / 100.0f));
        this.iae.setBorder(BorderFactory.createTitledBorder(null, "Run Strafe " + this.iae.getValue() + "% " + f, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
    }

    protected void aaa(ActionEvent actionEvent) {
        Object object;
        ArrayList<Object> arrayList = new ArrayList<Object>(Arrays.asList(this.iab.getSelectedValues()));
        if (arrayList.size() == 0) {
            return;
        }
        ArrayList<Object> arrayList2 = new ArrayList<Object>(Arrays.asList(((DefaultListModel)this.iab.getModel()).toArray()));
        for (Object iterator : arrayList) {
            if (!(iterator instanceof String)) continue;
            Object object2 = (String)iterator;
            this.hzr.remove(object2);
            object = this.hzo.agy(hzm.dww(SFResourceConstants.uck));
            SFMovementSpeedInfo sFMovementSpeedInfo = this.hzo.agy((String)object2);
            if (((SFMovementSpeedInfo)object).hasSameSpeedValues(sFMovementSpeedInfo)) {
                this.hzo.aha((String)object2);
            }
            ((DefaultListModel)this.iab.getModel()).removeElement(object2);
        }
        arrayList2.removeAll(arrayList);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.hzo.cqa());
        for (Object object2 : arrayList2) {
            if (!(object2 instanceof String)) continue;
            object = (String)object2;
            arrayList3.remove(this.hzo.agy((String)object));
        }
        this.iaf.setEnabled(this.hzr.size() > 0);
        this.abh(arrayList3);
    }

    protected void aab(ActionEvent actionEvent) {
        Object[] objectArray = this.iab.getSelectedValues();
        if (objectArray == null || objectArray.length == 0) {
            return;
        }
        for (Object object : objectArray) {
            if (!(object instanceof String)) continue;
            String string = (String)object;
            SFMovementSpeedInfo sFMovementSpeedInfo = (SFMovementSpeedInfo)this.hzr.remove(string);
            if (this.hzo.agy(hzm.dww(SFResourceConstants.uck)).hasSameSpeedValues(sFMovementSpeedInfo)) {
                this.hzo.aha(string);
            } else {
                this.hzo.agy(string).copy(sFMovementSpeedInfo);
            }
            ((DefaultListModel)this.iab.getModel()).removeElement(string);
            if (this.hzp == null || !string.equalsIgnoreCase(this.hzp.ResourceName)) continue;
            this.hzp = sFMovementSpeedInfo;
        }
        if (this.hzp != null) {
            this.aab(this.hzp);
        }
        this.iaf.setEnabled(this.hzr.size() > 0);
    }

    protected void aac(ActionEvent actionEvent) {
        this.iac.collapseRow(0);
        DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(((DefaultTreeModel)this.iac.getModel()).getRoot());
        Enumeration enumeration = ((DefaultMutableTreeNode)defaultMutableTreeNode.getUserObject()).depthFirstEnumeration();
        String string = this.iag.getText();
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

    protected void aad(ActionEvent actionEvent) {
        this.cpy();
    }

    void aaa(MouseEvent mouseEvent) {
        int[] nArray = this.iac.getSelectionRows();
        if (nArray != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.iac.getLastSelectedPathComponent();
            String string = defaultMutableTreeNode.toString();
            if (string == null) {
                return;
            }
            this.hzp = this.aak(string, string).clone();
            if (string.equals("r_Grounded Monsters")) {
                this.afs(true);
            } else {
                this.afs(false);
            }
            this.hzp.ResourceName = string;
            this.hzp.ResourceType = hzm.arm(string);
            this.aab(this.hzp);
        }
    }

    void aad(ChangeEvent changeEvent) {
        int n = this.iaj.getValue();
        if (!this.iaj.getValueIsAdjusting()) {
            if (this.hzw != n && !this.hzq) {
                String string = this.hzp.getResourceName();
                SFMovementSpeedInfo sFMovementSpeedInfo = this.hzo.agy(string);
                SFMovementSpeedInfo sFMovementSpeedInfo2 = new SFMovementSpeedInfo();
                if (sFMovementSpeedInfo == null) {
                    sFMovementSpeedInfo = this.hzo.agz(string);
                    sFMovementSpeedInfo.ResourceName = string;
                    sFMovementSpeedInfo.ResourceType = this.hzp.ResourceType;
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                    sFMovementSpeedInfo2.scale(this.hzn, 0.95f);
                } else {
                    sFMovementSpeedInfo2 = sFMovementSpeedInfo.clone();
                }
                sFMovementSpeedInfo.ContactVelocityClimbing = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityClimbing * (float)n / 100.0f));
                sFMovementSpeedInfo.ContactVelocityCrouchWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityCrouchWalk * (float)n / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRun = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRun * (float)this.iad.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityRunStrafe = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityRunStrafe * (float)this.iae.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySprint = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySprint * (float)this.iah.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwim = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwim * (float)n / 100.0f));
                sFMovementSpeedInfo.ContactVelocitySwimFast = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocitySwimFast * (float)this.iah.getValue() / 100.0f));
                sFMovementSpeedInfo.ContactVelocityWalk = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityWalk * (float)n / 100.0f));
                if (!this.hzr.containsKey(string)) {
                    DefaultListModel defaultListModel = (DefaultListModel)this.iab.getModel();
                    defaultListModel.addElement(string);
                    this.hzr.put(string, sFMovementSpeedInfo2);
                }
                this.iaf.setEnabled(true);
            }
            this.hzw = n;
        }
        float f = Float.parseFloat(this.hzv.format(this.hzn.ContactVelocityWalk * (float)n / 100.0f));
        this.iaj.setBorder(BorderFactory.createTitledBorder(null, "Walk " + n + "% " + f, 0, 0, new Font("Tahoma", 0, 11), new Color(255, 0, 0)));
        this.hzq = false;
    }

    private void aab(SFMovementSpeedInfo sFMovementSpeedInfo) {
        int n = (int)(sFMovementSpeedInfo.ContactVelocityWalk * 100.0f / this.hzn.ContactVelocityWalk);
        int n2 = (int)(sFMovementSpeedInfo.ContactVelocityRun * 100.0f / this.hzn.ContactVelocityRun);
        int n3 = (int)(sFMovementSpeedInfo.ContactVelocitySprint * 100.0f / this.hzn.ContactVelocitySprint);
        int n4 = (int)(sFMovementSpeedInfo.ContactVelocityRunStrafe * 100.0f / this.hzn.ContactVelocityRunStrafe);
        if (this.iaj.getValue() != n) {
            this.hzq = true;
            this.iaj.setValue(n);
            this.iaj.setValueIsAdjusting(false);
        }
        if (this.iad.getValue() != n2) {
            this.hzq = true;
            this.iad.setValue(n2);
            this.iad.setValueIsAdjusting(false);
        }
        if (this.iah.getValue() != n3) {
            this.hzq = true;
            this.iah.setValue(n3);
            this.iah.setValueIsAdjusting(false);
        }
        if (this.iae.getValue() != n4) {
            this.hzq = true;
            this.iae.setValue(n4);
            this.iae.setValueIsAdjusting(false);
        }
    }

    private SFMovementSpeedInfo aak(String string, String string2) {
        SFMovementSpeedInfo sFMovementSpeedInfo = this.hzo.agy(string);
        if (sFMovementSpeedInfo == null) {
            int n = hzm.dxi(hzm.arm(string));
            if (n < 0) {
                return this.hzo.agz(string2);
            }
            String string3 = hzm.dww(n);
            return this.aak(string3, string2);
        }
        return sFMovementSpeedInfo;
    }

    private void abh(List list) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setMode(1001);
        xStream.allowTypes(new Class[]{SFMovementSpeedInfo.class});
        xStream.omitField(SFMovementSpeedInfo.class, "ResourceType");
        xStream.processAnnotations(SFMovementSpeedInfo.class);
        String string = xStream.toXML(list);
        Document document = lrq.bfy(string);
        lrr.aaa(document, new lqo(SFDarkfallConfig.bprh + hzl));
    }

    public static void main(String[] stringArray) {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        EventQueue.invokeLater(new bbo());
    }
}

