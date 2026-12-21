// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dwn
extends kxu
implements ActionListener {
    private static final String eIk = "no frame";
    private gj eIl = null;
    private frh fx = null;
    private kof dxE = null;
    private final String eIm = "Attachpoints defined for Object: ";
    private lpf eIn = null;
    private JButton eIo = new JButton("Get SelectedObject");
    private JButton cBX = new JButton("New");
    private JButton cBY = new JButton("Delete");
    private JButton cBZ = new JButton("Save AttachPoints SFFile");
    private JButton eIp = new JButton("Copy From");
    private JButton eIq = new JButton("Copy To");
    private lbe eIr;
    private Dimension cnB = new Dimension(750, 600);
    String eIs = null;

    public dwn(frh frh2) {
        this.fx = frh2;
        this.eIl = new gj(this);
        this.eIr = new lbe(this);
        this.setTitle("Edit Attachpoints");
        this.setPreferredSize(this.cnB);
        this.setMinimumSize(this.cnB);
        this.setClosable(true);
        this.QR();
        this.pack();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public frh ca() {
        return this.fx;
    }

    private void QR() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        JPanel jPanel4 = new JPanel(new FlowLayout());
        this.eIn = new lpf(kvs.cgy(), "Attachpoints defined for Object: n/a", true);
        this.eIn.setVisibleRowCount(10);
        this.eIn.b(this.eIl);
        this.awG();
        jPanel2.add(this.eIn);
        this.eIo.addActionListener(new hfl(this));
        jPanel3.add(this.eIo);
        this.cBX.addActionListener(new hfm(this));
        jPanel3.add(this.cBX);
        this.eIp.addActionListener(new hfh(this));
        jPanel3.add(this.eIp);
        this.eIq.addActionListener(new hfk(this));
        jPanel3.add(this.eIq);
        this.cBY.addActionListener(new hfo(this));
        jPanel3.add(this.cBY);
        this.cBZ.addActionListener(new hfq(this));
        jPanel3.add(this.cBZ);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.addTab("Attach Points", jPanel);
        this.addTab("Mass Copy", new foy());
    }

    private void awE() {
        if (this.dxE == null) {
            dkh.c(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : No meshObject selected!");
            return;
        }
        String string = this.v(this.dxE);
        Map map2 = ezk.iG(string);
        if (map2 == null || map2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mesh [" + string + "] has no attachpoints!", "Error in CopyTo function.", 0);
            dkh.c(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Mesh [" + string + "] has no attachpoints!");
            return;
        }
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
        int n3 = 0;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            String string2 = kqo.qM(jtzArray[i2].getAbsolutePath().toLowerCase());
            assert (string2.startsWith(this.eIs));
            string2 = string2.substring(this.eIs.length());
            string2.replace("/", "/");
            dkh.c(0, this.getClass().getSimpleName(), "browseForFiles() : aFile = " + string2);
            Map map3 = ezk.iG(string2);
            if (map3 != null) {
                n2 = JOptionPane.showConfirmDialog(this, "File [" + string2 + "] already has attachpoints. Overwrite?");
                if (n2 != 0) continue;
                map3.clear();
            } else {
                map3 = kvs.cgz();
                ezk.c(string2, map3);
            }
            for (dqc dqc2 : map2.values()) {
                block12: {
                    try {
                        dqc2 = (dqc)dqc2.clone();
                    }
                    catch (CloneNotSupportedException cloneNotSupportedException) {
                        dkh.c(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Clone not supported for this object! [" + dqc2 + "]");
                        if (s) break block12;
                        throw new AssertionError();
                    }
                }
                map3.put(dqc2.getName(), dqc2);
            }
            ++n3;
        }
        JOptionPane.showMessageDialog(this, "Successfully copied from [" + string + "] to [" + n3 + "] other files.");
    }

    protected void awF() {
        if (this.dxE == null) {
            dkh.c(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : No meshObject!");
            return;
        }
        String string = this.v(this.dxE);
        Map map2 = ezk.iG(string);
        if (map2 != null) {
            int n2 = JOptionPane.showConfirmDialog(this, "Copying attachpoints from another Mesh will overwrite attachpoints for this mesh. Do you want to continue?");
            if (n2 != 0) {
                return;
            }
            map2.clear();
        } else {
            map2 = kvs.cgz();
            ezk.c(string, map2);
        }
        ArrayList arrayList = new ArrayList(hsj.bwc().keySet());
        Collections.sort(arrayList);
        Object[] objectArray = arrayList.toArray(new String[arrayList.size()]);
        int n3 = 0;
        String string2 = (String)JOptionPane.showInputDialog(this, "Select Mesh for Copy from", "Copy Attachpoints", -1, null, objectArray, objectArray[0]);
        if (string2 == null) {
            return;
        }
        dkh.c(0, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : This is teh AttachPoints: ");
        n3 = 0;
        Map map3 = ezk.iG(string2);
        if (map3 != null) {
            for (dqc dqc2 : map3.values()) {
                try {
                    dqc2 = (dqc)dqc2.clone();
                }
                catch (CloneNotSupportedException cloneNotSupportedException) {
                    dkh.c(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Clone not supported for this object! [" + dqc2 + "]");
                }
                map2.put(dqc2.getName(), dqc2);
                dkh.c(0, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : AttachPoint[" + n3 + "]  = " + dqc2);
                ++n3;
            }
            this.QS();
        } else {
            JOptionPane.showMessageDialog(this, "Could not get attachpoints from Mesh [" + string2 + "]!", "Error Copying Attachpoints", 0);
        }
    }

    protected void awG() {
        SFGUID sFGUID = act.sS();
        if (sFGUID == null) {
            return;
        }
        kof kof2 = this.fx.br(sFGUID);
        if (kof2 == null) {
            return;
        }
        if (kof2 instanceof bdf || kof2 instanceof izh) {
            this.dxE = kof2;
            this.QS();
        }
    }

    private void QS() {
        if (this.dxE == null) {
            dkh.c(5, this.getClass().getSimpleName(), "updateListData() : No meshObject!");
            return;
        }
        String string = this.v(this.dxE);
        List list = kvs.cgL();
        Map map2 = ezk.iG(string);
        if (map2 != null) {
            dkh.c(0, this.getClass().getSimpleName(), "updateListData() : This is teh AttachPoints: ");
            int n2 = 0;
            for (dqc dqc2 : map2.values()) {
                dkh.c(0, this.getClass().getSimpleName(), "updateListData() : AttachPoint[" + n2 + "]  = " + dqc2);
                ++n2;
                list.add(dqc2);
            }
        } else {
            dkh.c(4, this.getClass().getSimpleName(), "updateListData() : NO AttachPoints found for Mesh = " + string);
        }
        Collections.sort(list);
        this.eIn.setTitle("Attachpoints defined for Object: " + string);
        this.eIn.getList().setListData((Vector)list);
        this.eIn.revalidate();
    }

    protected void Ra() {
        Map map2;
        int n2;
        Object[] objectArray = this.eIn.getList().getSelectedValues();
        if (objectArray != null && (n2 = JOptionPane.showConfirmDialog(this, "Are you sure want to delete all [" + objectArray.length + "] AttachPoint(s) ?")) == 0 && (map2 = ezk.iG(this.v(this.dxE))) != null) {
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                dqc dqc2 = (dqc)objectArray[i2];
                map2.remove(dqc2.getName());
            }
            this.QS();
        }
    }

    protected void Rb() {
        if (!this.awH()) {
            return;
        }
        cym cym2 = new cym();
        cym2.i(hsj.bwc());
        JOptionPane.showMessageDialog(this, "AttachPoints SFFile Saved!");
    }

    private boolean awH() {
        String string = this.v(this.dxE);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            JOptionPane.showMessageDialog(this, "No attachpoints for Mesh = " + string);
            return false;
        }
        for (dqc dqc2 : map2.values()) {
            if (dqc2.getName().contains("Target Back 01")) {
                dkh.c(0, "SFAttachpointDialog", "checkAttachPoints() KKKv");
            }
            if (dqc2.ou() != 0 || dqc2.oo() != null && !dqc2.oo().equals(eIk)) continue;
            JOptionPane.showMessageDialog(this, "Cannot save Attachpoints. Attachpoint [" + dqc2.getName() + "] is Anim2Mesh, but has no Anim bone = [" + dqc2.oo() + "]", "Error Saving Attachpoints", 0);
            return false;
        }
        return true;
    }

    protected void Rd() {
        String string = this.v(this.dxE);
        dzh dzh2 = new dzh(null, true);
        dzh2.setLocationRelativeTo(this);
        dzh2.setVisible(true);
        String[] stringArray = dzh2.ayb();
        if (stringArray != null) {
            Map map2 = ezk.iG(string);
            if (map2 == null) {
                dkh.c(4, this.getClass().getSimpleName(), "attachPointNewButton_ActionPerformed() : NO AttachPoints found for Mesh = " + string + ", Creating New AttachPointsMap");
                map2 = kvs.cgz();
                ezk.c(string, map2);
            }
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                String string2 = stringArray[i2];
                Object object = map2.keySet().iterator();
                while (object.hasNext()) {
                    int n2;
                    if (object.next().equals(string2) && (n2 = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?")) == 0) continue;
                }
                object = new dqc();
                ((dqc)object).setName(string2);
                ((dqc)object).bd(eIk);
                ((dqc)object).setRotation(new SFVector3());
                ((dqc)object).s(new SFVector3());
                if (this.u(this.dxE)) {
                    ((dqc)object).cj(0);
                } else {
                    ((dqc)object).cj(1);
                }
                map2.put(((dqc)object).getName(), object);
                this.QS();
            }
            return;
        }
    }

    protected void a(dqc dqc2) {
        anb anb2 = new anb((Frame)this.fx, true);
        anb2.setLocationRelativeTo(this);
        anb2.setVisible(true);
        String string = anb2.getAttachPointName();
        if (string == null) {
            return;
        }
        boolean bl2 = anb2.Ab();
        SFVector3 sFVector3 = anb2.getOffset();
        String string2 = this.v(this.dxE);
        Map map2 = ezk.iG(string2);
        if (map2 == null) {
            dkh.c(4, this.getClass().getSimpleName(), "attachPointNewButton_ActionPerformed() : NO AttachPoints found for Mesh = " + string2 + ", Creating New AttachPointsMap");
            map2 = kvs.cgz();
            ezk.c(string2, map2);
        }
        Object object = map2.keySet().iterator();
        while (object.hasNext()) {
            if (!object.next().equals(string)) continue;
            int n2 = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?");
            if (n2 == 0) break;
            return;
        }
        object = new SFVector3(dqc2.kD());
        if (bl2) {
            SFVector3 sFVector32 = dqc2.getRotation();
            sFVector32.z = 0.0f;
            sFVector32.x = 0.0f;
            jei jei2 = new jei(sFVector32);
            sFVector3 = jei2.cx(sFVector3);
            ((SFVector3)object).add(sFVector3);
        } else {
            ((SFVector3)object).add(sFVector3);
        }
        dqc dqc3 = new dqc();
        dqc3.setName(string);
        dqc3.bd(dqc2.oo());
        dqc3.setRotation(new SFVector3(dqc2.getRotation()));
        dqc3.s((SFVector3)object);
        dqc3.cj(dqc2.ou());
        map2.put(dqc3.getName(), dqc3);
        this.QS();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Copy Attachpoint")) {
            dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : Copy Attachpoint!");
            dqc dqc2 = (dqc)this.eIn.getList().getSelectedValue();
            if (dqc2 != null) {
                this.a(dqc2);
            }
        }
    }

    private boolean u(kof kof2) {
        return kof2 instanceof igg;
    }

    private String v(kof kof2) {
        String string = null;
        string = kof2 instanceof bdf ? ((bdf)this.dxE).getFileName() : kof2.getObjectDescriptionFilename();
        return string;
    }

    static /* synthetic */ void a(dwn dwn2) {
        dwn2.awE();
    }

    static /* synthetic */ lpf b(dwn dwn2) {
        return dwn2.eIn;
    }

    static /* synthetic */ lbe c(dwn dwn2) {
        return dwn2.eIr;
    }

    static /* synthetic */ kof d(dwn dwn2) {
        return dwn2.dxE;
    }

    static /* synthetic */ boolean a(dwn dwn2, kof kof2) {
        return dwn2.u(kof2);
    }

    static /* synthetic */ frh e(dwn dwn2) {
        return dwn2.fx;
    }
}

