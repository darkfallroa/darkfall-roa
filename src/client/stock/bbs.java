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
import spenefett.gamelogic.framework.object.ai.ai_tools.SFInventoryFixer;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFInventoryFixer$SFInventoryFixerAction;

public class bbs
extends JDialog {
    private Point iau;
    File iav;
    JComboBox iaw;
    JSpinner iax;
    JLabel iay;
    JButton iaz;
    JTextField iba;
    private ButtonGroup ibb;
    JButton ibc;
    private JDialog ibd;
    JLabel ibe;
    private JTextArea ibf;
    JRadioButton ibg;
    JRadioButton ibh;
    private JPanel ibi;
    private JPanel ibj;
    private JPanel ibk;
    private JScrollPane hzy;
    private JSeparator ibl;
    JRadioButton ibm;
    JTextField ibn;
    JLabel ibo;

    public bbs(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
    }

    private void cpz() {
        this.ibb = new ButtonGroup();
        this.ibd = new JDialog();
        this.ibj = new JPanel();
        this.hzy = new JScrollPane();
        this.ibf = new JTextArea();
        this.ibk = new JPanel();
        this.iaz = new JButton();
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel();
        this.iay = new JLabel();
        this.ibe = new JLabel();
        JPanel jPanel3 = new JPanel();
        this.ibh = new JRadioButton();
        this.iax = new JSpinner();
        JLabel jLabel = new JLabel();
        this.ibn = new JTextField();
        JLabel jLabel2 = new JLabel();
        this.iaw = new JComboBox();
        this.iba = new JTextField();
        this.ibm = new JRadioButton();
        this.ibg = new JRadioButton();
        this.ibc = new JButton();
        this.ibi = new JPanel();
        this.ibl = new JSeparator();
        this.ibo = new JLabel();
        bbx bbx2 = new bbx(this);
        this.ibd.setMinimumSize(new Dimension(507, 288));
        this.ibd.setModal(true);
        this.ibf.setColumns(20);
        this.ibf.setEditable(false);
        this.ibf.setFont(new Font("Monospaced", 0, 11));
        this.ibf.setRows(5);
        this.hzy.setViewportView(this.ibf);
        GroupLayout groupLayout = new GroupLayout(this.ibj);
        this.ibj.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 507, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.hzy, -1, 487, Short.MAX_VALUE).addContainerGap())));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 251, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.hzy, -1, 229, Short.MAX_VALUE).addContainerGap())));
        this.ibd.getContentPane().add((Component)this.ibj, "Center");
        this.iaz.setText("Dismiss");
        this.iaz.addActionListener(bbx2);
        GroupLayout groupLayout2 = new GroupLayout(this.ibk);
        this.ibk.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 507, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(0, 220, Short.MAX_VALUE).addComponent(this.iaz).addGap(0, 220, Short.MAX_VALUE))));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 37, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGap(0, 7, Short.MAX_VALUE).addComponent(this.iaz).addGap(0, 7, Short.MAX_VALUE))));
        this.ibd.getContentPane().add((Component)this.ibk, "Last");
        this.setDefaultCloseOperation(2);
        this.setAlwaysOnTop(true);
        this.setResizable(false);
        this.setUndecorated(true);
        this.addMouseListener(bbx2);
        this.addMouseMotionListener(bbx2);
        jPanel.setBackground(new Color(255, 255, 255));
        jPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 2));
        jPanel.setLayout(new BorderLayout());
        jPanel2.setBackground(new Color(204, 255, 204));
        jPanel2.setLayout(new BorderLayout());
        this.iay.setForeground(new Color(255, 51, 51));
        this.iay.setText("close");
        this.iay.addMouseListener(bbx2);
        jPanel2.add((Component)this.iay, "After");
        this.ibe.setForeground(new Color(0, 0, 255));
        this.ibe.setText("info");
        this.ibe.addMouseListener(bbx2);
        jPanel2.add((Component)this.ibe, "Before");
        jPanel.add((Component)jPanel2, "First");
        jPanel3.setBackground(new Color(255, 255, 255));
        this.ibh.setBackground(new Color(255, 255, 255));
        this.ibb.add(this.ibh);
        this.ibh.setText("inventory file");
        this.ibh.setToolTipText("A single inventory file");
        this.ibh.addChangeListener(bbx2);
        this.iax.setModel(new SpinnerNumberModel((Number)0.0, Double.valueOf(0.0), null, (Number)0.1));
        this.iax.setToolTipText("Amount to add/remove");
        this.iax.setEnabled(false);
        jLabel.setText("Amount");
        this.ibn.setHorizontalAlignment(4);
        this.ibn.setToolTipText("Double-click to select a resource");
        this.ibn.addMouseListener(bbx2);
        jLabel2.setText("Resource");
        this.iaw.setModel(new DefaultComboBoxModel<SFInventoryFixer$SFInventoryFixerAction>(SFInventoryFixer$SFInventoryFixerAction.values()));
        this.iaw.setSelectedItem((Object)SFInventoryFixer$SFInventoryFixerAction.MODULATE);
        this.iaw.setToolTipText("Choose what action to perform");
        this.iaw.addItemListener(bbx2);
        this.iba.setHorizontalAlignment(4);
        this.iba.setToolTipText("Double-click to select a file");
        this.iba.setEnabled(false);
        this.iba.addMouseListener(bbx2);
        this.ibm.setBackground(new Color(255, 255, 255));
        this.ibb.add(this.ibm);
        this.ibm.setText("load from file");
        this.ibm.setToolTipText("A file listing which inventories should be processed");
        this.ibm.addChangeListener(bbx2);
        this.ibg.setBackground(new Color(255, 255, 255));
        this.ibb.add(this.ibg);
        this.ibg.setSelected(true);
        this.ibg.setText("all inventories");
        this.ibg.setToolTipText("All monster inventories will be processed");
        this.ibg.addChangeListener(bbx2);
        this.ibc.setText("FIX!!!");
        this.ibc.addActionListener(bbx2);
        GroupLayout groupLayout3 = new GroupLayout(jPanel3);
        jPanel3.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.ibg).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.ibh).addComponent(this.ibm)).addGap(18, 18, 18).addComponent(this.iba, -2, 182, -2)).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout3.createSequentialGroup().addComponent(jLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iax)).addComponent(this.iaw, -2, 126, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(jLabel2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ibn, -2, 104, -2)).addComponent(this.ibc, GroupLayout.Alignment.TRAILING)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.ibg).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ibh).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ibm)).addGroup(groupLayout3.createSequentialGroup().addGap(41, 41, 41).addComponent(this.iba, -2, -1, -2))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.iaw, -2, -1, -2).addComponent(this.ibn, -2, -1, -2).addComponent(jLabel2)).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout3.createSequentialGroup().addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel).addComponent(this.iax, -2, -1, -2)).addContainerGap(16, Short.MAX_VALUE)).addGroup(groupLayout3.createSequentialGroup().addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ibc).addContainerGap()))));
        jPanel.add((Component)jPanel3, "Center");
        this.ibi.setLayout(new BorderLayout());
        this.ibi.add((Component)this.ibl, "First");
        this.ibo.setText("Inventory Fixer v1.0");
        this.ibi.add((Component)this.ibo, "Center");
        jPanel.add((Component)this.ibi, "Last");
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel, GroupLayout.Alignment.TRAILING, -1, 179, Short.MAX_VALUE));
        this.pack();
    }

    void aab(MouseEvent mouseEvent) {
        this.iau = mouseEvent.getPoint();
    }

    void aac(MouseEvent mouseEvent) {
        int n = mouseEvent.getX() - this.iau.x;
        int n2 = mouseEvent.getY() - this.iau.y;
        this.setLocation(this.getX() + n, this.getY() + n2);
    }

    void aad(MouseEvent mouseEvent) {
        System.exit(0);
    }

    void aae(MouseEvent mouseEvent) {
        this.iay.setForeground(Color.ORANGE);
    }

    void aaf(MouseEvent mouseEvent) {
        this.iay.setForeground(Color.RED);
    }

    void aae(ChangeEvent changeEvent) {
        if (this.ibh.isSelected()) {
            this.iba.setEnabled(true);
        }
    }

    void aaf(ChangeEvent changeEvent) {
        if (this.ibm.isSelected()) {
            this.iba.setEnabled(true);
        }
    }

    void aag(ChangeEvent changeEvent) {
        if (this.ibg.isSelected()) {
            this.iba.setEnabled(false);
        }
    }

    void aag(MouseEvent mouseEvent) {
        if (this.iba.isEnabled() && mouseEvent.getClickCount() == 2) {
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.setCurrentDirectory(new File(SFInventoryFixer.iam));
            int n = jFileChooser.showOpenDialog(this);
            if (n == 0) {
                this.iav = jFileChooser.getSelectedFile();
                this.iba.setText(this.iav.getName());
            }
        }
    }

    void aah(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2) {
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.setCurrentDirectory(new File(SFInventoryFixer.ian));
            int n = jFileChooser.showOpenDialog(this);
            if (n == 0) {
                String string = jFileChooser.getSelectedFile().getName();
                this.ibn.setText(string.substring(0, string.lastIndexOf(46)));
            }
        }
    }

    void aaa(ItemEvent itemEvent) {
        if (this.iaw.getSelectedItem() == SFInventoryFixer$SFInventoryFixerAction.PROBABILITY || this.iaw.getSelectedItem() == SFInventoryFixer$SFInventoryFixerAction.QUANTITY) {
            this.iax.setEnabled(true);
        } else {
            this.iax.setEnabled(false);
        }
    }

    void aae(ActionEvent actionEvent) {
        if ((actionEvent.getModifiers() & 1) == 1) {
            SFInventoryFixer.iao = false;
        }
        this.ibc.setEnabled(false);
        this.ibo.setText("Fixing...");
        bbt bbt2 = new bbt(this);
        bbt2.bmb();
        this.ibo.setText(bbt2.dwt().toString());
    }

    void aaf(ActionEvent actionEvent) {
        this.ibd.setVisible(false);
    }

    void aai(MouseEvent mouseEvent) {
        this.ibe.setForeground(Color.CYAN);
    }

    void aaj(MouseEvent mouseEvent) {
        this.ibe.setForeground(Color.BLUE);
    }

    void aak(MouseEvent mouseEvent) {
        this.ibf.setText(SFInventoryFixer.aft(false));
        this.ibd.setLocationByPlatform(true);
        this.ibd.setVisible(true);
    }

    public static void main(String[] stringArray) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (ClassNotFoundException classNotFoundException) {
            Logger.getLogger(bbs.class.getName()).log(Level.SEVERE, null, classNotFoundException);
        }
        catch (InstantiationException instantiationException) {
            Logger.getLogger(bbs.class.getName()).log(Level.SEVERE, null, instantiationException);
        }
        catch (IllegalAccessException illegalAccessException) {
            Logger.getLogger(bbs.class.getName()).log(Level.SEVERE, null, illegalAccessException);
        }
        catch (UnsupportedLookAndFeelException unsupportedLookAndFeelException) {
            Logger.getLogger(bbs.class.getName()).log(Level.SEVERE, null, unsupportedLookAndFeelException);
        }
        EventQueue.invokeLater(new bbv());
    }
}

