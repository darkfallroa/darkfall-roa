// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorConfig;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class oqh
extends JInternalFrame {
    JTextField bxtx;
    private JCheckBox byhi;
    private JCheckBox byhj;
    private JCheckBox byhk;
    private JButton bxty;
    private JButton bwop;
    private JPanel bxtz;
    private JButton bxft;
    JTextField bxub;
    private JTextField byhl;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private JPanel bwih;
    oxc bxuc;
    private nvt bwdk;

    public oqh() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bxtz = new JPanel();
        this.bwih = new JPanel();
        this.bwop = new JButton();
        this.bxft = new JButton();
        this.bxty = new JButton();
        this.byhj = new JCheckBox();
        this.byhl = new JTextField();
        this.ick = new JLabel();
        this.byhi = new JCheckBox();
        this.byhk = new JCheckBox();
        this.bxub = new JTextField();
        this.icj = new JLabel();
        this.bxtx = new JTextField();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("Make Minimap Setup Dialog");
        GroupLayout groupLayout = new GroupLayout((Container)this.bxtz);
        this.bxtz.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 665, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 526, Short.MAX_VALUE));
        this.bwop.setText("Save Minimap Generation Config");
        this.bwop.addActionListener(new oqi(this));
        this.bxft.setText("Select All");
        this.bxft.addActionListener(new oqj(this));
        this.bxty.setText("Clear All");
        this.bxty.addActionListener(new oqk(this));
        this.byhj.setText("Only Terrain");
        this.byhl.setText("768");
        this.ick.setText("Size:");
        this.byhi.setText("LoadNeighbours");
        this.byhk.setText("Replace Water Shaders");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwop).addPreferredGap(0, 320, Short.MAX_VALUE).add((Component)this.bxty).addPreferredGap(0).add((Component)this.bxft)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.byhj).add(23, 23, 23).add((Component)this.ick).addPreferredGap(1).add((Component)this.byhl, -2, 34, -2).addPreferredGap(1).add((Component)this.byhi).addPreferredGap(0).add((Component)this.byhk).addContainerGap(236, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap(11, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.byhj).add((Component)this.byhl, -2, -1, -2).add((Component)this.ick).add((Component)this.byhi).add((Component)this.byhk)).addPreferredGap(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwop).add((Component)this.bxft).add((Component)this.bxty))));
        this.bxub.setEditable(false);
        this.icj.setText("Selected Tile(s):");
        this.bxtx.setEditable(false);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.icj).addPreferredGap(0).add((Component)this.bxub, -2, 333, -2).addPreferredGap(0, 151, Short.MAX_VALUE).add((Component)this.bxtx, -2, 90, -2)).add(2, (Component)this.bxtz, -1, -1, Short.MAX_VALUE).add(2, (Component)this.bwih, -1, -1, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxub, -2, -1, -2).add((Component)this.bxtx, -2, -1, -2)).addPreferredGap(0).add((Component)this.bxtz, -1, -1, Short.MAX_VALUE).add(12, 12, 12).add((Component)this.bwih, -2, -1, -2)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void adt(ActionEvent actionEvent) {
        this.bxuc.tte();
    }

    void acl(ActionEvent actionEvent) {
        this.bxuc.mvn();
    }

    void ads(ActionEvent actionEvent) {
        this.tpr();
    }

    private void tes() {
        this.bxuc = new oxc();
        this.bxtz.add((Component)this.bxuc, "Center");
        this.bxtz.repaint();
        new Thread(new oql(this)).start();
    }

    synchronized void tok() {
        Point point = this.bxuc.ttg();
        if (point == null) {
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
        this.bxuc.aak(null);
    }

    private void tpr() {
        ArrayList arrayList = ner.rzj();
        int[][] nArray = this.bxuc.ttf();
        for (int i = 0; i < nArray.length; ++i) {
            for (int j = 0; j < nArray[i].length; ++j) {
                if (nArray[i][j] == 0) continue;
                String string = SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase();
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SFMinimapGeneratorConfig sFMinimapGeneratorConfig = new SFMinimapGeneratorConfig();
        sFMinimapGeneratorConfig.MinimapsToGenerate = arrayList.toArray(new String[arrayList.size()]);
        sFMinimapGeneratorConfig.OnlyTerrain = this.byhj.isSelected();
        sFMinimapGeneratorConfig.Size = Integer.valueOf(this.byhl.getText());
        sFMinimapGeneratorConfig.LoadNeighbours = this.byhi.isSelected();
        sFMinimapGeneratorConfig.ReplaceWaterShaders = this.byhk.isSelected();
        try {
            pxn.aaa(sFMinimapGeneratorConfig);
        }
        catch (acf acf2) {
            acf2.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error setting up minimap generating. Check log!", "Setup error.", 0);
            return;
        }
        JOptionPane.showMessageDialog(this, "Setup ready to generate [" + arrayList.size() + "] minimaps", "Setup finished.", 1);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

