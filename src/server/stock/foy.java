// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;

public class foy
extends JPanel {
    private JButton gkS;
    private JButton gkT;
    private JButton alM;
    private JList gkU;
    private JList gkV;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JTextField dSm;
    Vector gkW = null;
    String eIs = null;

    public foy() {
        this.hf();
    }

    private void hf() {
        this.dv = new JLabel();
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.gkU = new JList();
        this.tW = new JPanel();
        this.gkS = new JButton();
        this.dSm = new JTextField();
        this.Nx = new JLabel();
        this.gkT = new JButton();
        this.alM = new JButton();
        this.tX = new JPanel();
        this.ua = new JScrollPane();
        this.gkV = new JList();
        this.dv.setText("<HTML>Attachpoint mass-copying. Press the \"Browse..\" button to select files. Only files with attachpoints will be show. Then you can change the common prefix to generate a new set of attachpoints based on the first set.</HTML>");
        this.tV.setBorder(BorderFactory.createTitledBorder("Original Attachpoints"));
        this.tZ.setViewportView(this.gkU);
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 309, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 320, Short.MAX_VALUE));
        this.gkS.setText("Browse..");
        this.gkS.addActionListener(new jwl(this));
        this.dSm.setEditable(false);
        this.Nx.setText("Common pattern:");
        this.gkT.setText("Create New Attachpoints");
        this.gkT.addActionListener(new jwn(this));
        this.alM.setText("Save");
        this.alM.addActionListener(new jwp(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.gkS).addPreferredGap(0).add((Component)this.Nx).addPreferredGap(0).add((Component)this.dSm, -1, 335, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.gkT).addPreferredGap(0).add((Component)this.alM).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.gkS).add((Component)this.gkT).add((Component)this.alM).add((Component)this.Nx).add((Component)this.dSm, -2, -1, -2)).addContainerGap()));
        this.tX.setBorder(BorderFactory.createTitledBorder("New Attachpoints"));
        this.ua.setViewportView(this.gkV);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.ua, -1, 387, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.ua, -1, 320, Short.MAX_VALUE));
        GroupLayout groupLayout4 = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.tX, -1, -1, Short.MAX_VALUE)).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.dv, -2, 509, -2).addPreferredGap(0, 225, Short.MAX_VALUE)))).add((Component)this.tW, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.dv, -2, 47, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tX, -1, -1, Short.MAX_VALUE).add((Component)this.tV, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addContainerGap()));
    }

    private void p(ActionEvent actionEvent) {
        this.aSq();
    }

    private void bQ(ActionEvent actionEvent) {
        this.aSp();
    }

    private void bR(ActionEvent actionEvent) {
        this.aSn();
    }

    private void aSn() {
        if (this.eIs == null) {
            this.eIs = hip.igT + "xml/";
        }
        this.eIs = kqo.qM(this.eIs.toLowerCase());
        krn krn2 = new krn(this.eIs);
        fez fez2 = new fez("xml", "XML Files");
        krn2.setMultiSelectionEnabled(true);
        krn2.ec(".xml");
        krn2.addChoosableFileFilter(fez2);
        krn2.setAcceptAllFileFilterUsed(false);
        krn2.setFileSelectionMode(0);
        int n2 = krn2.showDialog(this, "Choose Files");
        if (n2 != 0) {
            return;
        }
        jtz[] jtzArray = krn2.cft();
        if (jtzArray == null || jtzArray.length <= 0) {
            return;
        }
        Vector<String> vector = new Vector<String>();
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            String string = kqo.qM(jtzArray[i2].getAbsolutePath().toLowerCase());
            assert (string.startsWith(this.eIs));
            string = string.substring(this.eIs.length());
            string.replace("/", "/");
            dkh.c(0, this.getClass().getSimpleName(), "browseForFiles() : aFile = " + string);
            Map map2 = ezk.iG(string);
            if (map2 != null) {
                vector.add(string);
                continue;
            }
            dkh.c(4, this.getClass().getSimpleName(), "browseForFiles() : SFFile [" + string + "] has no attachpoints!");
        }
        this.gkU.setListData(vector);
        this.gkW = vector;
        this.aSo();
    }

    private void aSo() {
        if (this.gkW == null || this.gkW.isEmpty()) {
            dkh.c(5, this.getClass().getSimpleName(), "findPattern() : No source files!");
            return;
        }
        String string = "";
        String string2 = (String)this.gkW.get(0);
        boolean bl2 = true;
        int n2 = 0;
        block0: for (int i2 = 0; i2 < string2.length() && bl2; ++i2) {
            string = string + string2.charAt(n2);
            ++n2;
            for (String string3 : this.gkW) {
                if (string3.startsWith(string)) continue;
                bl2 = false;
                continue block0;
            }
        }
        if (!bl2) {
            string = string.substring(0, string.length() - 1);
        }
        dkh.c(0, this.getClass().getSimpleName(), "findPattern() : Pattern = " + string);
        this.dSm.setText(string);
    }

    private void aSp() {
        String string = this.dSm.getText();
        if (string.length() == 0) {
            JOptionPane.showMessageDialog(this, "No Common Prefix for the files!");
            return;
        }
        if (this.gkW == null || this.gkW.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No source files!");
            return;
        }
        String string2 = JOptionPane.showInputDialog(this, "Enter new Prefix:", string);
        if (string2 == null) {
            return;
        }
        Vector<String> vector = new Vector<String>();
        Iterator iterator = this.gkW.iterator();
        while (iterator.hasNext()) {
            String string3;
            String string4 = string3 = (String)iterator.next();
            string3 = string3.substring(string.length());
            String string5 = string2 + string3;
            jtz jtz2 = new jtz(this.eIs + "/" + string5);
            if (!jtz2.exists()) {
                dkh.c(5, this.getClass().getSimpleName(), "massCopy() : TargetFile does not exist: " + jtz2);
                continue;
            }
            vector.add(string5);
            this.z(string4, string5);
        }
        if (this.gkW.size() != vector.size()) {
            JOptionPane.showMessageDialog(this, "Some of the target files do not exist! Will not be copied! Check the output.");
        }
        this.gkV.setListData(vector);
    }

    private void z(String string, String string2) {
        assert (string2 != null);
        Map map2 = ezk.iG(string2);
        if (map2 != null) {
            dkh.c(4, this.getClass().getSimpleName(), "copyAttachpointsForFile() : Attachpoints already exist for file [" + string2 + "]. Not overwriting!");
            return;
        }
        map2 = kvs.cgz();
        ezk.c(string2, map2);
        ArrayList arrayList = new ArrayList(hsj.bwc().keySet());
        Collections.sort(arrayList);
        String[] stringArray = arrayList.toArray(new String[arrayList.size()]);
        int n2 = 0;
        dkh.c(0, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : This is teh AttachPoints: ");
        n2 = 0;
        Map map3 = ezk.iG(string);
        if (map3 == null) {
            JOptionPane.showMessageDialog(this, "Could not get attachpoints from Mesh [" + string + "]!", "Error Copying Attachpoints", 0);
            return;
        }
        for (dqc dqc2 : map3.values()) {
            try {
                dqc2 = (dqc)dqc2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Clone not supported for this object! [" + dqc2 + "]");
            }
            map2.put(dqc2.getName(), dqc2);
            dkh.c(0, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : AttachPoint[" + n2 + "]  = " + dqc2);
            ++n2;
        }
    }

    private void aSq() {
        cym cym2 = new cym();
        cym2.i(hsj.bwc());
        JOptionPane.showMessageDialog(this, "AttachPoints SFFile Saved!");
    }

    static /* synthetic */ void a(foy foy2, ActionEvent actionEvent) {
        foy2.bR(actionEvent);
    }

    static /* synthetic */ void b(foy foy2, ActionEvent actionEvent) {
        foy2.bQ(actionEvent);
    }

    static /* synthetic */ void c(foy foy2, ActionEvent actionEvent) {
        foy2.p(actionEvent);
    }
}

