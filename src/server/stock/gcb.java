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
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class gcb
extends JInternalFrame {
    private JTextField hcZ;
    private JCheckBox hda;
    private JCheckBox hdb;
    private JCheckBox hdc;
    private JButton hdd;
    private JButton ayo;
    private JPanel daL;
    private JButton hde;
    private JTextField hdf;
    private JTextField hdg;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JPanel tX;
    private lfw hdh;
    private frh fx;

    public gcb() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.daL = new JPanel();
        this.tX = new JPanel();
        this.ayo = new JButton();
        this.hde = new JButton();
        this.hdd = new JButton();
        this.hdb = new JCheckBox();
        this.hdg = new JTextField();
        this.Nx = new JLabel();
        this.hda = new JCheckBox();
        this.hdc = new JCheckBox();
        this.hdf = new JTextField();
        this.dv = new JLabel();
        this.hcZ = new JTextField();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("Make Minimap Setup Dialog");
        GroupLayout groupLayout = new GroupLayout((Container)this.daL);
        this.daL.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 665, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 526, Short.MAX_VALUE));
        this.ayo.setText("Save Minimap Generation Config");
        this.ayo.addActionListener(new imt(this));
        this.hde.setText("Select All");
        this.hde.addActionListener(new imq(this));
        this.hdd.setText("Clear All");
        this.hdd.addActionListener(new imo(this));
        this.hdb.setText("Only Terrain");
        this.hdg.setText("768");
        this.Nx.setText("Size:");
        this.hda.setText("LoadNeighbours");
        this.hdc.setText("Replace Water Shaders");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.ayo).addPreferredGap(0, 320, Short.MAX_VALUE).add((Component)this.hdd).addPreferredGap(0).add((Component)this.hde)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.hdb).add(23, 23, 23).add((Component)this.Nx).addPreferredGap(1).add((Component)this.hdg, -2, 34, -2).addPreferredGap(1).add((Component)this.hda).addPreferredGap(0).add((Component)this.hdc).addContainerGap(236, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap(11, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.hdb).add((Component)this.hdg, -2, -1, -2).add((Component)this.Nx).add((Component)this.hda).add((Component)this.hdc)).addPreferredGap(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.ayo).add((Component)this.hde).add((Component)this.hdd))));
        this.hdf.setEditable(false);
        this.dv.setText("Selected Tile(s):");
        this.hcZ.setEditable(false);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.dv).addPreferredGap(0).add((Component)this.hdf, -2, 333, -2).addPreferredGap(0, 151, Short.MAX_VALUE).add((Component)this.hcZ, -2, 90, -2)).add(2, (Component)this.daL, -1, -1, Short.MAX_VALUE).add(2, (Component)this.tX, -1, -1, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.dv).add((Component)this.hdf, -2, -1, -2).add((Component)this.hcZ, -2, -1, -2)).addPreferredGap(0).add((Component)this.daL, -1, -1, Short.MAX_VALUE).add(12, 12, 12).add((Component)this.tX, -2, -1, -2)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    private void bW(ActionEvent actionEvent) {
        this.hdh.clo();
    }

    private void bX(ActionEvent actionEvent) {
        this.hdh.selectAll();
    }

    private void bY(ActionEvent actionEvent) {
        this.baH();
    }

    private void it() {
        this.hdh = new lfw();
        this.daL.add((Component)this.hdh, "Center");
        this.daL.repaint();
        new Thread(new dyq(this, null)).start();
    }

    private synchronized void baG() {
        Point point = this.hdh.clq();
        if (point == null) {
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
        this.hdh.k(null);
    }

    private void baH() {
        ArrayList arrayList = kvs.cgy();
        int[][] nArray = this.hdh.clp();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            for (int i3 = 0; i3 < nArray[i2].length; ++i3) {
                if (nArray[i2][i3] == 0) continue;
                String string = hip.i(new o(i2, i3)).toLowerCase();
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SFMinimapGeneratorConfig sFMinimapGeneratorConfig = new SFMinimapGeneratorConfig();
        sFMinimapGeneratorConfig.MinimapsToGenerate = arrayList.toArray(new String[arrayList.size()]);
        sFMinimapGeneratorConfig.OnlyTerrain = this.hdb.isSelected();
        sFMinimapGeneratorConfig.Size = Integer.valueOf(this.hdg.getText());
        sFMinimapGeneratorConfig.LoadNeighbours = this.hda.isSelected();
        sFMinimapGeneratorConfig.ReplaceWaterShaders = this.hdc.isSelected();
        try {
            jnh.a(sFMinimapGeneratorConfig);
        }
        catch (iyg iyg2) {
            iyg2.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error setting up minimap generating. Check log!", "Setup error.", 0);
            return;
        }
        JOptionPane.showMessageDialog(this, "Setup ready to generate [" + arrayList.size() + "] minimaps", "Setup finished.", 1);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(gcb gcb2, ActionEvent actionEvent) {
        gcb2.bY(actionEvent);
    }

    static /* synthetic */ void b(gcb gcb2, ActionEvent actionEvent) {
        gcb2.bX(actionEvent);
    }

    static /* synthetic */ void c(gcb gcb2, ActionEvent actionEvent) {
        gcb2.bW(actionEvent);
    }

    static /* synthetic */ lfw a(gcb gcb2) {
        return gcb2.hdh;
    }

    static /* synthetic */ JTextField b(gcb gcb2) {
        return gcb2.hdf;
    }

    static /* synthetic */ JTextField c(gcb gcb2) {
        return gcb2.hcZ;
    }

    static /* synthetic */ void d(gcb gcb2) {
        gcb2.baG();
    }
}

