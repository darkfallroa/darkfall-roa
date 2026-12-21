// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.SpinnerNumberModel;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.event.ChangeEvent;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFInventoryFixer$SFInventoryFixerAction;

public class euo
extends JDialog {
    private Point fBx;
    private File fBy;
    private JComboBox fBz;
    private JSpinner fBA;
    private JLabel fBB;
    private JButton fBC;
    private JTextField fBD;
    private ButtonGroup fBE;
    private JButton fBF;
    private JDialog fBG;
    private JLabel fBH;
    private JTextArea fBI;
    private JRadioButton fBJ;
    private JRadioButton fBK;
    private JPanel avC;
    private JPanel avD;
    private JPanel cGC;
    private JScrollPane tZ;
    private JSeparator fzq;
    private JRadioButton fBL;
    private JTextField fBM;
    private JLabel fBN;

    public euo(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
    }

    private void hf() {
        this.fBE = new ButtonGroup();
        this.fBG = new JDialog();
        this.avD = new JPanel();
        this.tZ = new JScrollPane();
        this.fBI = new JTextArea();
        this.cGC = new JPanel();
        this.fBC = new JButton();
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel();
        this.fBB = new JLabel();
        this.fBH = new JLabel();
        JPanel jPanel3 = new JPanel();
        this.fBK = new JRadioButton();
        this.fBA = new JSpinner();
        JLabel jLabel = new JLabel();
        this.fBM = new JTextField();
        JLabel jLabel2 = new JLabel();
        this.fBz = new JComboBox();
        this.fBD = new JTextField();
        this.fBL = new JRadioButton();
        this.fBJ = new JRadioButton();
        this.fBF = new JButton();
        this.avC = new JPanel();
        this.fzq = new JSeparator();
        this.fBN = new JLabel();
        fao fao2 = new fao(this);
        this.fBG.setMinimumSize(new Dimension(507, 288));
        this.fBG.setModal(true);
        this.fBI.setColumns(20);
        this.fBI.setEditable(false);
        this.fBI.setFont(new Font("Monospaced", 0, 11));
        this.fBI.setRows(5);
        this.tZ.setViewportView(this.fBI);
        GroupLayout groupLayout = new GroupLayout(this.avD);
        this.avD.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 507, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.tZ, -1, 487, Short.MAX_VALUE).addContainerGap())));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 251, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.tZ, -1, 229, Short.MAX_VALUE).addContainerGap())));
        this.fBG.getContentPane().add((Component)this.avD, "Center");
        this.fBC.setText("Dismiss");
        this.fBC.addActionListener(fao2);
        GroupLayout groupLayout2 = new GroupLayout(this.cGC);
        this.cGC.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 507, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(0, 220, Short.MAX_VALUE).addComponent(this.fBC).addGap(0, 220, Short.MAX_VALUE))));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 37, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(0, 7, Short.MAX_VALUE).addComponent(this.fBC).addGap(0, 7, Short.MAX_VALUE))));
        this.fBG.getContentPane().add((Component)this.cGC, "Last");
        this.setDefaultCloseOperation(2);
        this.setAlwaysOnTop(true);
        this.setResizable(false);
        this.setUndecorated(true);
        this.addMouseListener(fao2);
        this.addMouseMotionListener(fao2);
        jPanel.setBackground(new Color(255, 255, 255));
        jPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2));
        jPanel.setLayout(new BorderLayout());
        jPanel2.setBackground(new Color(204, 255, 204));
        jPanel2.setLayout(new BorderLayout());
        this.fBB.setForeground(new Color(255, 51, 51));
        this.fBB.setText("close");
        this.fBB.addMouseListener(fao2);
        jPanel2.add((Component)this.fBB, "After");
        this.fBH.setForeground(new Color(0, 0, 255));
        this.fBH.setText("info");
        this.fBH.addMouseListener(fao2);
        jPanel2.add((Component)this.fBH, "Before");
        jPanel.add((Component)jPanel2, "First");
        jPanel3.setBackground(new Color(255, 255, 255));
        this.fBK.setBackground(new Color(255, 255, 255));
        this.fBE.add(this.fBK);
        this.fBK.setText("inventory file");
        this.fBK.setToolTipText("A single inventory file");
        this.fBK.addChangeListener(fao2);
        this.fBA.setModel(new SpinnerNumberModel((Number)0.0, Double.valueOf(0.0), null, (Number)0.1));
        this.fBA.setToolTipText("Amount to add/remove");
        this.fBA.setEnabled(false);
        jLabel.setText("Amount");
        this.fBM.setHorizontalAlignment(4);
        this.fBM.setToolTipText("Double-click to select a resource");
        this.fBM.addMouseListener(fao2);
        jLabel2.setText("Resource");
        this.fBz.setModel(new DefaultComboBoxModel<SFInventoryFixer$SFInventoryFixerAction>(SFInventoryFixer$SFInventoryFixerAction.values()));
        this.fBz.setSelectedItem((Object)SFInventoryFixer$SFInventoryFixerAction.MODULATE);
        this.fBz.setToolTipText("Choose what action to perform");
        this.fBz.addItemListener(fao2);
        this.fBD.setHorizontalAlignment(4);
        this.fBD.setToolTipText("Double-click to select a file");
        this.fBD.setEnabled(false);
        this.fBD.addMouseListener(fao2);
        this.fBL.setBackground(new Color(255, 255, 255));
        this.fBE.add(this.fBL);
        this.fBL.setText("load from file");
        this.fBL.setToolTipText("A file listing which inventories should be processed");
        this.fBL.addChangeListener(fao2);
        this.fBJ.setBackground(new Color(255, 255, 255));
        this.fBE.add(this.fBJ);
        this.fBJ.setSelected(true);
        this.fBJ.setText("all inventories");
        this.fBJ.setToolTipText("All monster inventories will be processed");
        this.fBJ.addChangeListener(fao2);
        this.fBF.setText("FIX!!!");
        this.fBF.addActionListener(fao2);
        GroupLayout groupLayout3 = new GroupLayout(jPanel3);
        jPanel3.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.fBJ).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.fBK).addComponent(this.fBL)).addGap(18, 18, 18).addComponent(this.fBD, -2, 182, -2)).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout3.createSequentialGroup().addComponent(jLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fBA)).addComponent(this.fBz, -2, 126, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(jLabel2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fBM, -2, 104, -2)).addComponent(this.fBF, GroupLayout.Alignment.TRAILING)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.fBJ).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fBK).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fBL)).addGroup(groupLayout3.createSequentialGroup().addGap(41, 41, 41).addComponent(this.fBD, -2, -1, -2))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.fBz, -2, -1, -2).addComponent(this.fBM, -2, -1, -2).addComponent(jLabel2)).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout3.createSequentialGroup().addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel).addComponent(this.fBA, -2, -1, -2)).addContainerGap(16, Short.MAX_VALUE)).addGroup(groupLayout3.createSequentialGroup().addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fBF).addContainerGap()))));
        jPanel.add((Component)jPanel3, "Center");
        this.avC.setLayout(new BorderLayout());
        this.avC.add((Component)this.fzq, "First");
        this.fBN.setText("Inventory Fixer v1.0");
        this.avC.add((Component)this.fBN, "Center");
        jPanel.add((Component)this.avC, "Last");
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel, GroupLayout.Alignment.TRAILING, -1, 179, Short.MAX_VALUE));
        this.pack();
    }

    private void d(MouseEvent mouseEvent) {
        this.fBx = mouseEvent.getPoint();
    }

    private void e(MouseEvent mouseEvent) {
        int n2 = mouseEvent.getX() - this.fBx.x;
        int n3 = mouseEvent.getY() - this.fBx.y;
        this.setLocation(this.getX() + n2, this.getY() + n3);
    }

    private void f(MouseEvent mouseEvent) {
        System.exit(0);
    }

    private void g(MouseEvent mouseEvent) {
        this.fBB.setForeground(Color.ORANGE);
    }

    private void h(MouseEvent mouseEvent) {
        this.fBB.setForeground(Color.RED);
    }

    private void f(ChangeEvent changeEvent) {
        if (this.fBK.isSelected()) {
            this.fBD.setEnabled(true);
        }
    }

    private void g(ChangeEvent changeEvent) {
        if (this.fBL.isSelected()) {
            this.fBD.setEnabled(true);
        }
    }

    private void h(ChangeEvent changeEvent) {
        if (this.fBJ.isSelected()) {
            this.fBD.setEnabled(false);
        }
    }

    private void i(MouseEvent mouseEvent) {
        if (this.fBD.isEnabled() && mouseEvent.getClickCount() == 2) {
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.setCurrentDirectory(new File(cok.dRy));
            int n2 = jFileChooser.showOpenDialog(this);
            if (n2 == 0) {
                this.fBy = jFileChooser.getSelectedFile();
                this.fBD.setText(this.fBy.getName());
            }
        }
    }

    private void j(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2) {
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.setCurrentDirectory(new File(cok.dRz));
            int n2 = jFileChooser.showOpenDialog(this);
            if (n2 == 0) {
                String string = jFileChooser.getSelectedFile().getName();
                this.fBM.setText(string.substring(0, string.lastIndexOf(46)));
            }
        }
    }

    private void a(ItemEvent itemEvent) {
        if (this.fBz.getSelectedItem() == SFInventoryFixer$SFInventoryFixerAction.PROBABILITY || this.fBz.getSelectedItem() == SFInventoryFixer$SFInventoryFixerAction.QUANTITY) {
            this.fBA.setEnabled(true);
        } else {
            this.fBA.setEnabled(false);
        }
    }

    private void bM(ActionEvent actionEvent) {
        if ((actionEvent.getModifiers() & 1) == 1) {
            cok.dRA = false;
        }
        this.fBF.setEnabled(false);
        this.fBN.setText("Fixing...");
        kfj kfj2 = new kfj(this);
        kfj2.start();
        this.fBN.setText(kfj2.get().toString());
    }

    private void bN(ActionEvent actionEvent) {
        this.fBG.setVisible(false);
    }

    private void k(MouseEvent mouseEvent) {
        this.fBH.setForeground(Color.CYAN);
    }

    private void l(MouseEvent mouseEvent) {
        this.fBH.setForeground(Color.BLUE);
    }

    private void m(MouseEvent mouseEvent) {
        this.fBI.setText(cok.eH(false));
        this.fBG.setLocationByPlatform(true);
        this.fBG.setVisible(true);
    }

    public static void main(String[] stringArray) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (ClassNotFoundException classNotFoundException) {
            Logger.getLogger(euo.class.getName()).log(Level.SEVERE, null, classNotFoundException);
        }
        catch (InstantiationException instantiationException) {
            Logger.getLogger(euo.class.getName()).log(Level.SEVERE, null, instantiationException);
        }
        catch (IllegalAccessException illegalAccessException) {
            Logger.getLogger(euo.class.getName()).log(Level.SEVERE, null, illegalAccessException);
        }
        catch (UnsupportedLookAndFeelException unsupportedLookAndFeelException) {
            Logger.getLogger(euo.class.getName()).log(Level.SEVERE, null, unsupportedLookAndFeelException);
        }
        EventQueue.invokeLater(new kfl());
    }

    static /* synthetic */ JButton a(euo euo2) {
        return euo2.fBF;
    }

    static /* synthetic */ void a(euo euo2, ActionEvent actionEvent) {
        euo2.bM(actionEvent);
    }

    static /* synthetic */ JButton b(euo euo2) {
        return euo2.fBC;
    }

    static /* synthetic */ void b(euo euo2, ActionEvent actionEvent) {
        euo2.bN(actionEvent);
    }

    static /* synthetic */ JComboBox c(euo euo2) {
        return euo2.fBz;
    }

    static /* synthetic */ void a(euo euo2, ItemEvent itemEvent) {
        euo2.a(itemEvent);
    }

    static /* synthetic */ JLabel d(euo euo2) {
        return euo2.fBB;
    }

    static /* synthetic */ void a(euo euo2, MouseEvent mouseEvent) {
        euo2.f(mouseEvent);
    }

    static /* synthetic */ JLabel e(euo euo2) {
        return euo2.fBH;
    }

    static /* synthetic */ void b(euo euo2, MouseEvent mouseEvent) {
        euo2.m(mouseEvent);
    }

    static /* synthetic */ JTextField f(euo euo2) {
        return euo2.fBM;
    }

    static /* synthetic */ void c(euo euo2, MouseEvent mouseEvent) {
        euo2.j(mouseEvent);
    }

    static /* synthetic */ JTextField g(euo euo2) {
        return euo2.fBD;
    }

    static /* synthetic */ void d(euo euo2, MouseEvent mouseEvent) {
        euo2.i(mouseEvent);
    }

    static /* synthetic */ void e(euo euo2, MouseEvent mouseEvent) {
        euo2.g(mouseEvent);
    }

    static /* synthetic */ void f(euo euo2, MouseEvent mouseEvent) {
        euo2.k(mouseEvent);
    }

    static /* synthetic */ void g(euo euo2, MouseEvent mouseEvent) {
        euo2.h(mouseEvent);
    }

    static /* synthetic */ void h(euo euo2, MouseEvent mouseEvent) {
        euo2.l(mouseEvent);
    }

    static /* synthetic */ void i(euo euo2, MouseEvent mouseEvent) {
        euo2.d(mouseEvent);
    }

    static /* synthetic */ void j(euo euo2, MouseEvent mouseEvent) {
        euo2.e(mouseEvent);
    }

    static /* synthetic */ JRadioButton h(euo euo2) {
        return euo2.fBK;
    }

    static /* synthetic */ void a(euo euo2, ChangeEvent changeEvent) {
        euo2.f(changeEvent);
    }

    static /* synthetic */ JRadioButton i(euo euo2) {
        return euo2.fBL;
    }

    static /* synthetic */ void b(euo euo2, ChangeEvent changeEvent) {
        euo2.g(changeEvent);
    }

    static /* synthetic */ JRadioButton j(euo euo2) {
        return euo2.fBJ;
    }

    static /* synthetic */ void c(euo euo2, ChangeEvent changeEvent) {
        euo2.h(changeEvent);
    }

    static /* synthetic */ JSpinner k(euo euo2) {
        return euo2.fBA;
    }

    static /* synthetic */ JLabel l(euo euo2) {
        return euo2.fBN;
    }

    static /* synthetic */ File m(euo euo2) {
        return euo2.fBy;
    }
}

