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

public class geo
extends JInternalFrame
implements cba {
    private JButton hgD;
    private JTextField hgE;
    private JTextField hgF;
    private JButton ayS;
    private JButton hgG;
    private JButton hgH;
    private JCheckBox hgI;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private frh fx;
    private jtz[] hgJ = null;

    public geo() {
        this.hf();
    }

    private void hf() {
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.hgE = new JTextField();
        this.hgF = new JTextField();
        this.hgH = new JButton();
        this.hgG = new JButton();
        this.ayS = new JButton();
        this.tV = new JPanel();
        this.hgD = new JButton();
        this.hgI = new JCheckBox();
        this.setClosable(true);
        this.setTitle("Change Resource for file");
        this.dv.setText("Mesh filename:");
        this.Nx.setText("Resource type name:");
        this.hgH.setText("Select ResourceType");
        this.hgH.addActionListener(new ccy(this));
        this.hgG.setText("Select file");
        this.hgG.addActionListener(new ccz(this));
        this.ayS.setText("Save file");
        this.ayS.addActionListener(new ccv(this));
        this.tV.setBorder(BorderFactory.createTitledBorder("Super-user options"));
        this.hgD.setText("Generate mesh resourcetypes");
        this.hgD.setToolTipText("Sets the ResourceType for meshes that match types in the resource tree");
        this.hgD.addActionListener(new ccw(this));
        this.hgI.setSelected(true);
        this.hgI.setText("Test-run");
        this.hgI.setToolTipText("If checked, then the Results of the \"Generate mesh resourcetypes\" button will not be saved");
        this.hgI.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hgI.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.hgD).addPreferredGap(0).add((Component)this.hgI).addContainerGap(182, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.hgD).add((Component)this.hgI)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (Component)this.tV, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.dv).add((Component)this.Nx)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1, false).add(2, (Component)this.hgE, -1, 203, Short.MAX_VALUE).add(2, (Component)this.hgF)).add((GroupLayout.Group)groupLayout2.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(7, 7, 7).add((Component)this.hgH)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addPreferredGap(0).add((Component)this.hgG, -1, -1, Short.MAX_VALUE)))).add((Component)this.ayS))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.dv).add((Component)this.hgE, -2, -1, -2).add((Component)this.hgG)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.Nx).add((Component)this.hgH).add((Component)this.hgF, -2, -1, -2)).addPreferredGap(0).add((Component)this.ayS).addPreferredGap(0, -1, Short.MAX_VALUE).add((Component)this.tV, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void bZ(ActionEvent actionEvent) {
        this.bcu();
    }

    private void ca(ActionEvent actionEvent) {
        this.afR();
    }

    private void cb(ActionEvent actionEvent) {
        this.selectFile();
    }

    private void cc(ActionEvent actionEvent) {
        this.bct();
    }

    private void afR() {
        if (this.hgJ == null) {
            JOptionPane.showMessageDialog(this, "Nothing to save");
            return;
        }
        rq rq2 = new rq();
        if (this.hgF.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "No Resource Selected");
            return;
        }
        String string = this.hgF.getText();
        int n2 = 0;
        for (int i2 = 0; i2 < this.hgJ.length; ++i2) {
            jtz jtz2 = this.hgJ[i2];
            if (!jtz2.exists()) {
                JOptionPane.showMessageDialog(this, "SFFile [" + jtz2 + "] does not exist!");
                continue;
            }
            if (jtz2.isDirectory()) {
                ArrayList arrayList = kvs.cgy();
                kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList, true);
                for (jtz jtz3 : arrayList) {
                    if (!jtz3.isFile()) continue;
                    rq2.b(jtz3, string);
                    ++n2;
                }
                continue;
            }
            ++n2;
            rq2.b(jtz2, string);
        }
        JOptionPane.showMessageDialog(this, "Saved " + n2 + " file(s) with ResourceType: " + string);
        this.hgJ = null;
    }

    private void selectFile() {
        jtz[] jtzArray = this.kn(hip.igT + "xml/");
        if (jtzArray == null || jtzArray.length == 0) {
            return;
        }
        this.hgJ = jtzArray;
        if (this.hgJ.length == 1) {
            this.hgE.setText(this.hgJ[0].getAbsolutePath());
        } else {
            this.hgE.setText(this.hgJ[0].getAbsolutePath() + "...");
        }
        if (this.hgJ.length == 1 && this.hgJ[0].isFile()) {
            rq rq2 = new rq();
            String string = rq2.s(this.hgJ[0]);
            if (string == null) {
                dkh.c(5, this.getClass().getSimpleName(), "selectFile() : No ResourceType for Mesh!");
                return;
            }
            this.hgF.setText(string);
        } else {
            this.hgF.setText("");
        }
    }

    private void bct() {
        if (this.hgE.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "No SFFile(s) Selected");
            return;
        }
        hok hok2 = new hok((Frame)this.fx, false, this);
        hok2.setLocationRelativeTo(this);
        hok2.setVisible(true);
    }

    private jtz[] kn(String string) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            krn2.setDialogType(0);
            krn2.setMultiSelectionEnabled(true);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return null;
        }
        jtz[] jtzArray = krn2.cft();
        if (jtzArray != null && n2 == 0) {
            return jtzArray;
        }
        return null;
    }

    @Override
    public void aT(String string) {
        this.hgF.setText(string);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void bcu() {
        String string;
        String string22;
        Object object2;
        dux dux2 = hsj.bvJ();
        Map map2 = dux2.awd();
        Map map3 = kvs.cgz();
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        for (Object object2 : map2.values()) {
            assert (object2 instanceof cex);
            string22 = ((fcv)object2).getName().toLowerCase();
            string = ((cex)object2).bv().toLowerCase();
            if ((string = string.replace("//", "/")).equals("smallcube.xml") || string.equals("mesh_of_doom.xml")) continue;
            if (map3.containsKey(string)) {
                arrayList.add("Mesh [" + string + "] mapped to [" + string22 + "] ALREADY --> *WARNING*");
            }
            map3.put(string, string22);
            arrayList.add("Mesh [" + string + "] mapped to [" + string22 + "]");
        }
        Object object3 = "";
        Collections.sort(arrayList);
        for (String string22 : arrayList) {
            object3 = (String)object3 + "\n" + string22;
        }
        object3 = (String)object3 + "\n------------------Check for file existance ------------------------";
        object2 = hip.igT + "xml" + "/";
        string22 = (String)object2 + "animations" + "/";
        string = ".\\dump\\dfdata/";
        arrayList.clear();
        Iterator<Object> iterator = map3.keySet().iterator();
        while (iterator.hasNext()) {
            boolean bl2 = false;
            String string3 = (String)iterator.next();
            if (!string3.endsWith(".xml")) {
                arrayList.add("ERROR: SFFile [" + string3 + "] is not an xml mesh file! FIX THIS");
                continue;
            }
            jtz jtz2 = new jtz((String)object2 + string3);
            if (jtz2.exists()) {
                arrayList.add("SFFile Found = [" + jtz2 + "]");
            } else {
                jtz2 = new jtz(string22 + string3);
                if (jtz2.exists()) {
                    arrayList.add("Animation SFFile Found = [" + jtz2 + "]");
                    bl2 = true;
                } else {
                    jtz2 = null;
                }
            }
            if (jtz2 == null) {
                arrayList.add("ERROR: SFFile does not exist: [" + string3 + "]");
                continue;
            }
            arrayList.add("xCopying SFFile to Dump Dir: [" + string3 + "]");
            if (this.hgI.isSelected()) continue;
            rq rq2 = new rq();
            rq2.b(jtz2, (String)map3.get(string3));
            String string4 = ".\\dump\\dfdata/" + string3;
            if (bl2) {
                string4 = ".\\dump\\dfdata/animations/" + string3;
            }
            jtz jtz3 = new jtz(string4);
            kqo.c(jtz3, jtz2);
        }
        Collections.sort(arrayList);
        for (String string5 : arrayList) {
            object3 = (String)object3 + "\n" + string5;
        }
        object3 = (String)object3 + "\n------------------done ------------------------";
        this.j("Checked ResourceTree!", (String)object3);
    }

    private void j(String string, String string2) {
        mi mi2 = new mi(null, true);
        mi2.setLocationRelativeTo(this.fx);
        mi2.ac(string);
        mi2.ab(string2);
        mi2.setVisible(true);
    }

    static /* synthetic */ void a(geo geo2, ActionEvent actionEvent) {
        geo2.cc(actionEvent);
    }

    static /* synthetic */ void b(geo geo2, ActionEvent actionEvent) {
        geo2.cb(actionEvent);
    }

    static /* synthetic */ void c(geo geo2, ActionEvent actionEvent) {
        geo2.ca(actionEvent);
    }

    static /* synthetic */ void d(geo geo2, ActionEvent actionEvent) {
        geo2.bZ(actionEvent);
    }
}

