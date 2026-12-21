// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class osi
extends JInternalFrame
implements njc {
    private JButton bypd;
    private JTextField bype;
    private JTextField byno;
    private JButton bwpt;
    private JButton bypf;
    private JButton bypg;
    private JCheckBox byph;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private nvt bwdk;
    private lqo[] bypi = null;

    public osi() {
        this.cpz();
    }

    private void cpz() {
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bype = new JTextField();
        this.byno = new JTextField();
        this.bypg = new JButton();
        this.bypf = new JButton();
        this.bwpt = new JButton();
        this.bwcf = new JPanel();
        this.bypd = new JButton();
        this.byph = new JCheckBox();
        this.setClosable(true);
        this.setTitle("Change Resource for file");
        this.icj.setText("Mesh filename:");
        this.ick.setText("Resource type name:");
        this.bypg.setText("Select ResourceType");
        this.bypg.addActionListener(new osj(this));
        this.bypf.setText("Select file");
        this.bypf.addActionListener(new osk(this));
        this.bwpt.setText("Save file");
        this.bwpt.addActionListener(new osl(this));
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Super-user options"));
        this.bypd.setText("Generate mesh resourcetypes");
        this.bypd.setToolTipText("Sets the ResourceType for meshes that match types in the resource tree");
        this.bypd.addActionListener(new osm(this));
        this.byph.setSelected(true);
        this.byph.setText("Test-run");
        this.byph.setToolTipText("If checked, then the Results of the \"Generate mesh resourcetypes\" button will not be saved");
        this.byph.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.byph.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bypd).addPreferredGap(0).add((Component)this.byph).addContainerGap(182, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bypd).add((Component)this.byph)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (Component)this.bwcf, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.icj).add((Component)this.ick)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1, false).add(2, (Component)this.bype, -1, 203, Short.MAX_VALUE).add(2, (Component)this.byno)).add((GroupLayout.Group)groupLayout2.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(7, 7, 7).add((Component)this.bypg)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addPreferredGap(0).add((Component)this.bypf, -1, -1, Short.MAX_VALUE)))).add((Component)this.bwpt))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.icj).add((Component)this.bype, -2, -1, -2).add((Component)this.bypf)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.ick).add((Component)this.bypg).add((Component)this.byno, -2, -1, -2)).addPreferredGap(0).add((Component)this.bwpt).addPreferredGap(0, -1, Short.MAX_VALUE).add((Component)this.bwcf, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    void aeg(ActionEvent actionEvent) {
        this.trc();
    }

    void aeh(ActionEvent actionEvent) {
        this.tqt();
    }

    void aei(ActionEvent actionEvent) {
        this.tra();
    }

    void aej(ActionEvent actionEvent) {
        this.trb();
    }

    private void tqt() {
        if (this.bypi == null) {
            JOptionPane.showMessageDialog(this, "Nothing to save");
            return;
        }
        lul lul2 = new lul();
        if (this.byno.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "No Resource Selected");
            return;
        }
        String string = this.byno.getText();
        int n = 0;
        for (int i = 0; i < this.bypi.length; ++i) {
            lqo lqo2 = this.bypi[i];
            if (!lqo2.exists()) {
                JOptionPane.showMessageDialog(this, "SFFile [" + String.valueOf(lqo2) + "] does not exist!");
                continue;
            }
            if (lqo2.isDirectory()) {
                ArrayList arrayList = ner.rzj();
                lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList, true);
                for (lqo lqo3 : arrayList) {
                    if (!lqo3.isFile()) continue;
                    lul2.aaf(lqo3, string);
                    ++n;
                }
                continue;
            }
            ++n;
            lul2.aaf(lqo2, string);
        }
        JOptionPane.showMessageDialog(this, "Saved " + n + " file(s) with ResourceType: " + string);
        this.bypi = null;
    }

    private void tra() {
        lqo[] lqoArray = this.bwo(SFDarkfallConfig.bprh + "xml/");
        if (lqoArray == null || lqoArray.length == 0) {
            return;
        }
        this.bypi = lqoArray;
        if (this.bypi.length == 1) {
            this.bype.setText(this.bypi[0].getAbsolutePath());
        } else {
            this.bype.setText(this.bypi[0].getAbsolutePath() + "...");
        }
        if (this.bypi.length == 1 && this.bypi[0].isFile()) {
            lul lul2 = new lul();
            String string = lul2.aay(this.bypi[0]);
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "selectFile() : No ResourceType for Mesh!");
                return;
            }
            this.byno.setText(string);
        } else {
            this.byno.setText("");
        }
    }

    private void trb() {
        if (this.bype.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "No SFFile(s) Selected");
            return;
        }
        osa osa2 = new osa((Frame)this.bwdk, false, this);
        osa2.setLocationRelativeTo(this);
        osa2.setVisible(true);
    }

    private lqo[] bwo(String string) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            nwx2.setDialogType(0);
            nwx2.setMultiSelectionEnabled(true);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return null;
        }
        lqo[] lqoArray = nwx2.tfc();
        if (lqoArray != null && n == 0) {
            return lqoArray;
        }
        return null;
    }

    @Override
    public void bst(String string) {
        this.byno.setText(string);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void trc() {
        String string;
        Object object4;
        Object object22;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        Map map2 = sFListItemTree.sgf();
        Map map3 = ner.rzk();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (Object object22 : map2.values()) {
            assert (object22 instanceof njb);
            object4 = ((ngx)object22).getName().toLowerCase();
            string = ((njb)object22).kfe().toLowerCase();
            if ((string = string.replace("//", "/")).equals("smallcube.xml") || string.equals("mesh_of_doom.xml")) continue;
            if (map3.containsKey(string)) {
                arrayList.add("Mesh [" + string + "] mapped to [" + (String)object4 + "] ALREADY --> *WARNING*");
            }
            map3.put(string, object4);
            arrayList.add("Mesh [" + string + "] mapped to [" + (String)object4 + "]");
        }
        Object object3 = "";
        Collections.sort(arrayList);
        for (Object object4 : arrayList) {
            object3 = (String)object3 + "\n" + (String)object4;
        }
        object3 = (String)object3 + "\n------------------Check for file existance ------------------------";
        object22 = SFDarkfallConfig.bprh + "xml/";
        object4 = (String)object22 + "animations/";
        string = ".\\dump\\dfdata/";
        arrayList.clear();
        Iterator<Object> iterator = map3.keySet().iterator();
        while (iterator.hasNext()) {
            boolean bl = false;
            String string2 = (String)iterator.next();
            if (!string2.endsWith(".xml")) {
                arrayList.add("ERROR: SFFile [" + string2 + "] is not an xml mesh file! FIX THIS");
                continue;
            }
            lqo lqo2 = new lqo((String)object22 + string2);
            if (lqo2.exists()) {
                arrayList.add("SFFile Found = [" + String.valueOf(lqo2) + "]");
            } else {
                lqo2 = new lqo((String)object4 + string2);
                if (lqo2.exists()) {
                    arrayList.add("Animation SFFile Found = [" + String.valueOf(lqo2) + "]");
                    bl = true;
                } else {
                    lqo2 = null;
                }
            }
            if (lqo2 == null) {
                arrayList.add("ERROR: SFFile does not exist: [" + string2 + "]");
                continue;
            }
            arrayList.add("xCopying SFFile to Dump Dir: [" + string2 + "]");
            if (this.byph.isSelected()) continue;
            lul lul2 = new lul();
            lul2.aaf(lqo2, (String)map3.get(string2));
            String string3 = ".\\dump\\dfdata/" + string2;
            if (bl) {
                string3 = ".\\dump\\dfdata/animations/" + string2;
            }
            lqo lqo3 = new lqo(string3);
            lqq.aaa(lqo3, lqo2);
        }
        Collections.sort(arrayList);
        for (String string4 : arrayList) {
            object3 = (String)object3 + "\n" + string4;
        }
        object3 = (String)object3 + "\n------------------done ------------------------";
        this.adj("Checked ResourceTree!", (String)object3);
    }

    private void adj(String string, String string2) {
        nzh nzh2 = new nzh(null, true);
        nzh2.setLocationRelativeTo(this.bwdk);
        nzh2.bvm(string);
        nzh2.bvl(string2);
        nzh2.setVisible(true);
    }
}

