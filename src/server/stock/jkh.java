// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class jkh
extends JDialog {
    private JTextField hcZ;
    private JTextField jHB;
    private JButton hdd;
    private JButton bvk;
    private JPanel daL;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JPanel tV;
    private JPanel tX;
    private JComboBox jHC;
    private lfw hdh;
    private frh fx;
    private SFVector3 jHD;
    private String jHE;

    public jkh(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.daL = new JPanel();
        this.tX = new JPanel();
        this.bvk = new JButton();
        this.hdd = new JButton();
        this.Nx = new JLabel();
        this.jHC = new JComboBox();
        this.ajJ = new JLabel();
        this.jHB = new JTextField();
        this.hcZ = new JTextField();
        this.dv = new JLabel();
        this.setDefaultCloseOperation(2);
        this.setTitle("Set Quest Marker");
        this.addWindowListener(new fgf(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.daL);
        this.daL.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 513, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 519, Short.MAX_VALUE));
        this.bvk.setText("Close & Set Marker");
        this.bvk.addActionListener(new fgd(this));
        this.hdd.setText("Clear Marker");
        this.hdd.addActionListener(new fgj(this));
        this.Nx.setText("Marker Type:");
        this.jHC.setModel(new DefaultComboBoxModel<String>(new String[]{"None", "Target Reward Vendor", "Target Talk", "Target Delivery", "Target Kill", "Target Use Skill", "Target Gather"}));
        this.ajJ.setText("Marker Caption:");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bvk).addPreferredGap(0).add((Component)this.hdd)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.Nx).addPreferredGap(0).add((Component)this.jHC, -2, 159, -2).add(4, 4, 4).add((Component)this.ajJ).addPreferredGap(0).add((Component)this.jHB, -2, 191, -2))).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.Nx).add((Component)this.jHC, -2, -1, -2).add((Component)this.ajJ).add((Component)this.jHB, -2, -1, -2)).addPreferredGap(0, 15, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bvk).add((Component)this.hdd))));
        this.hcZ.setEditable(false);
        this.dv.setText("Selected Tile:");
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.daL, -1, -1, Short.MAX_VALUE)).add(1, (GroupLayout.Group)groupLayout3.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.dv).addPreferredGap(0).add((Component)this.hcZ, -2, 90, -2)).add((Component)this.tX, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.dv).add((Component)this.hcZ, -2, -1, -2)).addPreferredGap(0).add((Component)this.daL, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.tX, -2, -1, -2)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addContainerGap(21, Short.MAX_VALUE)));
        this.pack();
    }

    private void b(WindowEvent windowEvent) {
        this.jHD = null;
    }

    private void bW(ActionEvent actionEvent) {
        this.hdh.clo();
    }

    private void aV(ActionEvent actionEvent) {
        this.bRW();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new fgh());
    }

    private void it() {
        this.hdh = new lfw();
        this.hdh.oH(false);
        this.hdh.oJ(true);
        this.daL.add((Component)this.hdh, "Center");
        this.daL.repaint();
        String[] stringArray = new String[QuestMarkerTypes.values().length];
        for (int i2 = 0; i2 < QuestMarkerTypes.values().length; ++i2) {
            stringArray[i2] = QuestMarkerTypes.values()[i2].getName();
        }
        this.jHC.setModel(new DefaultComboBoxModel<String>(stringArray));
        new Thread(new hva(this, null)).start();
    }

    private void bRW() {
        if (this.jHC.getSelectedIndex() == -1 || this.jHC.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "No Type chosen!", "Marker not valid!", 0);
            return;
        }
        if (this.jHB.getText().length() == 0) {
            JOptionPane.showMessageDialog(this, "No Marker Caption set!", "Marker not valid!", 0);
            return;
        }
        if (this.jHD == null) {
            JOptionPane.showMessageDialog(this, "No Location chosen!", "Marker not valid!", 0);
            return;
        }
        this.dispose();
    }

    private synchronized void baG() {
        Point point = this.hdh.clq();
        if (point == null) {
            this.jHD = null;
            return;
        }
        if (!this.hdh.clt()) {
            this.jHD = null;
            return;
        }
        List list = this.hdh.clr();
        cq cq2 = new cq();
        cq2.getDefaultSize().height = 10;
        cq2.getDefaultSize().width = 10;
        cq2.c(Color.cyan);
        cq2.a(Color.cyan);
        cq2.a(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
        cq2.a(point);
        list.clear();
        list.add(cq2);
        int n2 = 512;
        int n3 = 512;
        SFVector3 sFVector3 = hip.lI(this.hcZ.getText());
        SFVector3 sFVector32 = new SFVector3(point.x, 0.0f, point.y);
        int n4 = (int)(sFVector32.getX() * (hip.idN.getX() / (float)n2));
        int n5 = (int)(hip.idN.getZ() - sFVector32.getZ() * (hip.idN.getZ() / (float)n3));
        sFVector32.x = n4;
        sFVector32.z = n5;
        sFVector32.add(sFVector3);
        if (n4 < 0 || n4 > n2 || n5 < 0 || n5 > n3) {
            // empty if block
        }
        this.jHD = sFVector32;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public String bRX() {
        return this.jHB.getText();
    }

    public String bRY() {
        return String.valueOf(this.jHC.getSelectedItem());
    }

    public SFVector3 bRZ() {
        return this.jHD;
    }

    public void cE(SFVector3 sFVector3) {
        this.jHD = sFVector3;
    }

    public void bSa() {
        this.jHC.setVisible(false);
        this.Nx.setVisible(false);
        this.jHB.setVisible(false);
        this.ajJ.setVisible(false);
        this.bvk.setVisible(false);
        this.hdd.setVisible(false);
    }

    private void bSb() {
        this.dispose();
    }

    public void bSc() {
        this.setTitle("Right Click To Select A Tile");
    }

    public void bSd() {
        this.hdh.clw();
        this.hdh.clv();
        this.hdh.clx();
    }

    public String bSe() {
        return this.hdh.bSe();
    }

    static /* synthetic */ void a(jkh jkh2, WindowEvent windowEvent) {
        jkh2.b(windowEvent);
    }

    static /* synthetic */ void a(jkh jkh2, ActionEvent actionEvent) {
        jkh2.aV(actionEvent);
    }

    static /* synthetic */ void b(jkh jkh2, ActionEvent actionEvent) {
        jkh2.bW(actionEvent);
    }

    static /* synthetic */ lfw a(jkh jkh2) {
        return jkh2.hdh;
    }

    static /* synthetic */ JTextField b(jkh jkh2) {
        return jkh2.hcZ;
    }

    static /* synthetic */ void c(jkh jkh2) {
        jkh2.baG();
    }
}

