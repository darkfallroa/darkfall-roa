// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.lang.invoke.CallSite;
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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class olk
extends JPanel {
    private JButton bxnm;
    private JButton bxnn;
    private JButton bxfs;
    private JList bxno;
    private JList bxnp;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JTextField bwcu;
    Vector bxnq = null;
    String bxnr = null;

    public olk() {
        this.cpz();
    }

    private void cpz() {
        this.icj = new JLabel();
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bxno = new JList();
        this.bwcg = new JPanel();
        this.bxnm = new JButton();
        this.bwcu = new JTextField();
        this.ick = new JLabel();
        this.bxnn = new JButton();
        this.bxfs = new JButton();
        this.bwih = new JPanel();
        this.hzz = new JScrollPane();
        this.bxnp = new JList();
        this.icj.setText("<HTML>Attachpoint mass-copying. Press the \"Browse..\" button to select files. Only files with attachpoints will be show. Then you can change the common prefix to generate a new set of attachpoints based on the first set.</HTML>");
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Original Attachpoints"));
        this.hzy.setViewportView(this.bxno);
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 309, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 320, Short.MAX_VALUE));
        this.bxnm.setText("Browse..");
        this.bxnm.addActionListener(new oll(this));
        this.bwcu.setEditable(false);
        this.ick.setText("Common pattern:");
        this.bxnn.setText("Create New Attachpoints");
        this.bxnn.addActionListener(new olm(this));
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(new oln(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bxnm).addPreferredGap(0).add((Component)this.ick).addPreferredGap(0).add((Component)this.bwcu, -1, 335, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bxnn).addPreferredGap(0).add((Component)this.bxfs).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bxnm).add((Component)this.bxnn).add((Component)this.bxfs).add((Component)this.ick).add((Component)this.bwcu, -2, -1, -2)).addContainerGap()));
        this.bwih.setBorder(BorderFactory.createTitledBorder("New Attachpoints"));
        this.hzz.setViewportView(this.bxnp);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.hzz, -1, 387, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.hzz, -1, 320, Short.MAX_VALUE));
        GroupLayout groupLayout4 = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwih, -1, -1, Short.MAX_VALUE)).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.icj, -2, 509, -2).addPreferredGap(0, 225, Short.MAX_VALUE)))).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.icj, -2, 47, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwih, -1, -1, Short.MAX_VALUE).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.bwcg, -2, -1, -2).addContainerGap()));
    }

    void acn(ActionEvent actionEvent) {
        this.tmx();
    }

    void acz(ActionEvent actionEvent) {
        this.tmw();
    }

    void ada(ActionEvent actionEvent) {
        this.tmu();
    }

    private void tmu() {
        if (this.bxnr == null) {
            this.bxnr = SFDarkfallConfig.bprh + "xml/";
        }
        this.bxnr = lqq.bfe(this.bxnr.toLowerCase());
        nwx nwx2 = new nwx(this.bxnr);
        pxa pxa2 = new pxa("xml", "XML Files");
        nwx2.setMultiSelectionEnabled(true);
        nwx2.bve(".xml");
        nwx2.addChoosableFileFilter(pxa2);
        nwx2.setAcceptAllFileFilterUsed(false);
        nwx2.setFileSelectionMode(0);
        int n = nwx2.showDialog(this, "Choose Files");
        if (n != 0) {
            return;
        }
        lqo[] lqoArray = nwx2.tfc();
        if (lqoArray == null || lqoArray.length <= 0) {
            return;
        }
        Vector<String> vector = new Vector<String>();
        for (int i = 0; i < lqoArray.length; ++i) {
            String string = lqq.bfe(lqoArray[i].getAbsolutePath().toLowerCase());
            assert (string.startsWith(this.bxnr));
            string = string.substring(this.bxnr.length());
            string.replace("/", "/");
            nhv.aav(0, this.getClass().getSimpleName(), "browseForFiles() : aFile = " + string);
            Map map2 = afl.acb(string);
            if (map2 != null) {
                vector.add(string);
                continue;
            }
            nhv.aav(4, this.getClass().getSimpleName(), "browseForFiles() : SFFile [" + string + "] has no attachpoints!");
        }
        this.bxno.setListData(vector);
        this.bxnq = vector;
        this.tmv();
    }

    private void tmv() {
        if (this.bxnq == null || this.bxnq.isEmpty()) {
            nhv.aav(5, this.getClass().getSimpleName(), "findPattern() : No source files!");
            return;
        }
        Object object = "";
        String string = (String)this.bxnq.get(0);
        boolean bl = true;
        int n = 0;
        block0: for (int i = 0; i < string.length() && bl; ++i) {
            object = (String)object + string.charAt(n);
            ++n;
            for (String string2 : this.bxnq) {
                if (string2.startsWith((String)object)) continue;
                bl = false;
                continue block0;
            }
        }
        if (!bl) {
            object = ((String)object).substring(0, ((String)object).length() - 1);
        }
        nhv.aav(0, this.getClass().getSimpleName(), "findPattern() : Pattern = " + (String)object);
        this.bwcu.setText((String)object);
    }

    private void tmw() {
        String string = this.bwcu.getText();
        if (string.length() == 0) {
            JOptionPane.showMessageDialog(this, "No Common Prefix for the files!");
            return;
        }
        if (this.bxnq == null || this.bxnq.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No source files!");
            return;
        }
        String string2 = JOptionPane.showInputDialog(this, "Enter new Prefix:", string);
        if (string2 == null) {
            return;
        }
        Vector<CallSite> vector = new Vector<CallSite>();
        Iterator iterator = this.bxnq.iterator();
        while (iterator.hasNext()) {
            String string3;
            String string4 = string3 = (String)iterator.next();
            String string5 = string2 + (string3 = string3.substring(string.length()));
            lqo lqo2 = new lqo(this.bxnr + "/" + string5);
            if (!lqo2.exists()) {
                nhv.aav(5, this.getClass().getSimpleName(), "massCopy() : TargetFile does not exist: " + String.valueOf(lqo2));
                continue;
            }
            vector.add((CallSite)((Object)string5));
            this.adg(string4, string5);
        }
        if (this.bxnq.size() != vector.size()) {
            JOptionPane.showMessageDialog(this, "Some of the target files do not exist! Will not be copied! Check the output.");
        }
        this.bxnp.setListData(vector);
    }

    private void adg(String string, String string2) {
        assert (string2 != null);
        Map map2 = afl.acb(string2);
        if (map2 != null) {
            nhv.aav(4, this.getClass().getSimpleName(), "copyAttachpointsForFile() : Attachpoints already exist for file [" + string2 + "]. Not overwriting!");
            return;
        }
        map2 = ner.rzk();
        afl.aaa(string2, map2);
        ArrayList arrayList = new ArrayList(SFGamelogicInfo.scq().keySet());
        Collections.sort(arrayList);
        String[] stringArray = arrayList.toArray(new String[arrayList.size()]);
        int n = 0;
        nhv.aav(0, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : This is teh AttachPoints: ");
        n = 0;
        Map map3 = afl.acb(string);
        if (map3 == null) {
            JOptionPane.showMessageDialog(this, "Could not get attachpoints from Mesh [" + string + "]!", "Error Copying Attachpoints", 0);
            return;
        }
        for (afk afk2 : map3.values()) {
            try {
                afk2 = (afk)afk2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Clone not supported for this object! [" + String.valueOf(afk2) + "]");
            }
            map2.put(afk2.getName(), afk2);
            nhv.aav(0, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : AttachPoint[" + n + "]  = " + String.valueOf(afk2));
            ++n;
        }
    }

    private void tmx() {
        lxq lxq2 = new lxq();
        lxq2.abe(SFGamelogicInfo.scq());
        JOptionPane.showMessageDialog(this, "AttachPoints SFFile Saved!");
    }
}

