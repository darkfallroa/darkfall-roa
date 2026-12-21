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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class owv
extends JDialog {
    JTextField bxtx;
    private JTextField byxl;
    private JButton bxty;
    private JButton byxm;
    private JPanel bxtz;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JPanel bwcf;
    private JPanel bwih;
    private JComboBox byxn;
    oxc bxuc;
    private nvt bwdk;
    private SFVector3 byxo;
    private String byxp;

    public owv(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bxtz = new JPanel();
        this.bwih = new JPanel();
        this.byxm = new JButton();
        this.bxty = new JButton();
        this.ick = new JLabel();
        this.byxn = new JComboBox();
        this.bwce = new JLabel();
        this.byxl = new JTextField();
        this.bxtx = new JTextField();
        this.icj = new JLabel();
        this.setDefaultCloseOperation(2);
        this.setTitle("Set Quest Marker");
        this.addWindowListener(new oww(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bxtz);
        this.bxtz.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 513, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 519, Short.MAX_VALUE));
        this.byxm.setText("Close & Set Marker");
        this.byxm.addActionListener(new owx(this));
        this.bxty.setText("Clear Marker");
        this.bxty.addActionListener(new owy(this));
        this.ick.setText("Marker Type:");
        this.byxn.setModel(new DefaultComboBoxModel<String>(new String[]{"None", "Target Reward Vendor", "Target Talk", "Target Delivery", "Target Kill", "Target Use Skill", "Target Gather"}));
        this.bwce.setText("Marker Caption:");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.byxm).addPreferredGap(0).add((Component)this.bxty)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.ick).addPreferredGap(0).add((Component)this.byxn, -2, 159, -2).add(4, 4, 4).add((Component)this.bwce).addPreferredGap(0).add((Component)this.byxl, -2, 191, -2))).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.ick).add((Component)this.byxn, -2, -1, -2).add((Component)this.bwce).add((Component)this.byxl, -2, -1, -2)).addPreferredGap(0, 15, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.byxm).add((Component)this.bxty))));
        this.bxtx.setEditable(false);
        this.icj.setText("Selected Tile:");
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(2).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bxtz, -1, -1, Short.MAX_VALUE)).add(1, (GroupLayout.Group)groupLayout3.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.icj).addPreferredGap(0).add((Component)this.bxtx, -2, 90, -2)).add((Component)this.bwih, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxtx, -2, -1, -2)).addPreferredGap(0).add((Component)this.bxtz, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addContainerGap(21, Short.MAX_VALUE)));
        this.pack();
    }

    void aaa(WindowEvent windowEvent) {
        this.byxo = null;
    }

    void adt(ActionEvent actionEvent) {
        this.bxuc.tte();
    }

    void aem(ActionEvent actionEvent) {
        this.tsu();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new owz());
    }

    private void tes() {
        this.bxuc = new oxc();
        this.bxuc.brm(false);
        this.bxuc.bro(true);
        this.bxtz.add((Component)this.bxuc, "Center");
        this.bxtz.repaint();
        String[] stringArray = new String[QuestMarkerTypes.values().length];
        for (int i = 0; i < QuestMarkerTypes.values().length; ++i) {
            stringArray[i] = QuestMarkerTypes.values()[i].getName();
        }
        this.byxn.setModel(new DefaultComboBoxModel<String>(stringArray));
        new Thread(new oxa(this)).start();
    }

    private void tsu() {
        if (this.byxn.getSelectedIndex() == -1 || this.byxn.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "No Type chosen!", "Marker not valid!", 0);
            return;
        }
        if (this.byxl.getText().length() == 0) {
            JOptionPane.showMessageDialog(this, "No Marker Caption set!", "Marker not valid!", 0);
            return;
        }
        if (this.byxo == null) {
            JOptionPane.showMessageDialog(this, "No Location chosen!", "Marker not valid!", 0);
            return;
        }
        this.dispose();
    }

    synchronized void tok() {
        Point point = this.bxuc.ttg();
        if (point == null) {
            this.byxo = null;
            return;
        }
        if (!this.bxuc.ttj()) {
            this.byxo = null;
            return;
        }
        List list = this.bxuc.tth();
        SFMinimapMarker sFMinimapMarker = new SFMinimapMarker();
        sFMinimapMarker.tpw().height = 10;
        sFMinimapMarker.tpw().width = 10;
        sFMinimapMarker.aaf(Color.cyan);
        sFMinimapMarker.aad(Color.cyan);
        sFMinimapMarker.aaa(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
        sFMinimapMarker.aai(point);
        list.clear();
        list.add(sFMinimapMarker);
        int n = 512;
        int n2 = 512;
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(this.bxtx.getText());
        SFVector3 sFVector32 = new SFVector3(point.x, 0.0f, point.y);
        int n3 = (int)(sFVector32.getX() * (SFDarkfallConfig.bpkg.getX() / (float)n));
        int n4 = (int)(SFDarkfallConfig.bpkg.getZ() - sFVector32.getZ() * (SFDarkfallConfig.bpkg.getZ() / (float)n2));
        sFVector32.x = n3;
        sFVector32.z = n4;
        sFVector32.add(sFVector3);
        if (n3 < 0 || n3 > n || n4 < 0 || n4 > n2) {
            // empty if block
        }
        this.byxo = sFVector32;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public String tsv() {
        return this.byxl.getText();
    }

    public String tsw() {
        return String.valueOf(this.byxn.getSelectedItem());
    }

    public SFVector3 tsx() {
        return this.byxo;
    }

    public void alb(SFVector3 sFVector3) {
        this.byxo = sFVector3;
    }

    public void tsy() {
        this.byxn.setVisible(false);
        this.ick.setVisible(false);
        this.byxl.setVisible(false);
        this.bwce.setVisible(false);
        this.byxm.setVisible(false);
        this.bxty.setVisible(false);
    }

    private void tsz() {
        this.dispose();
    }

    public void tta() {
        this.setTitle("Right Click To Select A Tile");
    }

    public void ttb() {
        this.bxuc.ttm();
        this.bxuc.ttl();
        this.bxuc.ttn();
    }

    public String ttc() {
        return this.bxuc.ttc();
    }
}

