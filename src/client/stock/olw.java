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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class olw
extends nzy
implements ActionListener {
    private static final String bxol = "no frame";
    private omd bxom = null;
    nvt bwdk = null;
    SFObject bxdv = null;
    private final String bxon = "Attachpoints defined for Object: ";
    nxx bxoo = null;
    private JButton bxop = new JButton("Get SelectedObject");
    private JButton bwtl = new JButton("New");
    private JButton bwtm = new JButton("Delete");
    private JButton bwtn = new JButton("Save AttachPoints SFFile");
    private JButton bxoq = new JButton("Copy From");
    private JButton bxor = new JButton("Copy To");
    ome bxos;
    private Dimension bwry = new Dimension(750, 600);
    String bxnr = null;

    public olw(nvt nvt2) {
        this.bwdk = nvt2;
        this.bxom = new omd(this);
        this.bxos = new ome(this);
        this.setTitle("Edit Attachpoints");
        this.setPreferredSize(this.bwry);
        this.setMinimumSize(this.bwry);
        this.setClosable(true);
        this.tid();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public nvt thc() {
        return this.bwdk;
    }

    private void tid() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        JPanel jPanel4 = new JPanel(new FlowLayout());
        this.bxoo = new nxx(ner.rzj(), "Attachpoints defined for Object: n/a", true);
        this.bxoo.ebw(10);
        this.bxoo.aaa(this.bxom);
        this.tng();
        jPanel2.add(this.bxoo);
        this.bxop.addActionListener(new olx(this));
        jPanel3.add(this.bxop);
        this.bwtl.addActionListener(new oly(this));
        jPanel3.add(this.bwtl);
        this.bxoq.addActionListener(new olz(this));
        jPanel3.add(this.bxoq);
        this.bxor.addActionListener(new oma(this));
        jPanel3.add(this.bxor);
        this.bwtm.addActionListener(new omb(this));
        jPanel3.add(this.bwtm);
        this.bwtn.addActionListener(new omc(this));
        jPanel3.add(this.bwtn);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.aaa("Attach Points", jPanel);
        this.aaa("Mass Copy", new olk());
    }

    void tne() {
        if (this.bxdv == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : No meshObject selected!");
            return;
        }
        String string = this.aau(this.bxdv);
        Map map2 = afl.acb(string);
        if (map2 == null || map2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mesh [" + string + "] has no attachpoints!", "Error in CopyTo function.", 0);
            nhv.aav(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Mesh [" + string + "] has no attachpoints!");
            return;
        }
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
        int n2 = 0;
        for (int i = 0; i < lqoArray.length; ++i) {
            String string2 = lqq.bfe(lqoArray[i].getAbsolutePath().toLowerCase());
            assert (string2.startsWith(this.bxnr));
            string2 = string2.substring(this.bxnr.length());
            string2.replace("/", "/");
            nhv.aav(0, this.getClass().getSimpleName(), "browseForFiles() : aFile = " + string2);
            Map map3 = afl.acb(string2);
            if (map3 != null) {
                n = JOptionPane.showConfirmDialog(this, "File [" + string2 + "] already has attachpoints. Overwrite?");
                if (n != 0) continue;
                map3.clear();
            } else {
                map3 = ner.rzk();
                afl.aaa(string2, map3);
            }
            for (afk afk2 : map2.values()) {
                block12: {
                    try {
                        afk2 = (afk)afk2.clone();
                    }
                    catch (CloneNotSupportedException cloneNotSupportedException) {
                        nhv.aav(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : Clone not supported for this object! [" + String.valueOf(afk2) + "]");
                        if (bxot) break block12;
                        throw new AssertionError();
                    }
                }
                map3.put(afk2.getName(), afk2);
            }
            ++n2;
        }
        JOptionPane.showMessageDialog(this, "Successfully copied from [" + string + "] to [" + n2 + "] other files.");
    }

    protected void tnf() {
        if (this.bxdv == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : No meshObject!");
            return;
        }
        String string = this.aau(this.bxdv);
        Map map2 = afl.acb(string);
        if (map2 != null) {
            int n = JOptionPane.showConfirmDialog(this, "Copying attachpoints from another Mesh will overwrite attachpoints for this mesh. Do you want to continue?");
            if (n != 0) {
                return;
            }
            map2.clear();
        } else {
            map2 = ner.rzk();
            afl.aaa(string, map2);
        }
        ArrayList arrayList = new ArrayList(SFGamelogicInfo.scq().keySet());
        Collections.sort(arrayList);
        Object[] objectArray = arrayList.toArray(new String[arrayList.size()]);
        int n = 0;
        String string2 = (String)JOptionPane.showInputDialog(this, "Select Mesh for Copy from", "Copy Attachpoints", -1, null, objectArray, objectArray[0]);
        if (string2 == null) {
            return;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "attachPointCopyButton_ActionPerformed() : This is teh AttachPoints: ");
        n = 0;
        Map map3 = afl.acb(string2);
        if (map3 != null) {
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
            this.tie();
        } else {
            JOptionPane.showMessageDialog(this, "Could not get attachpoints from Mesh [" + string2 + "]!", "Error Copying Attachpoints", 0);
        }
    }

    protected void tng() {
        SFGUID sFGUID = SFWorldbuilderGlobals.syg();
        if (sFGUID == null) {
            return;
        }
        SFObject sFObject = this.bwdk.aad(sFGUID);
        if (sFObject == null) {
            return;
        }
        if (sFObject instanceof cjc || sFObject instanceof duw) {
            this.bxdv = sFObject;
            this.tie();
        }
    }

    private void tie() {
        if (this.bxdv == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "updateListData() : No meshObject!");
            return;
        }
        String string = this.aau(this.bxdv);
        List list = ner.rzv();
        Map map2 = afl.acb(string);
        if (map2 != null) {
            nhv.aav(0, this.getClass().getSimpleName(), "updateListData() : This is teh AttachPoints: ");
            int n = 0;
            for (afk afk2 : map2.values()) {
                nhv.aav(0, this.getClass().getSimpleName(), "updateListData() : AttachPoint[" + n + "]  = " + String.valueOf(afk2));
                ++n;
                list.add(afk2);
            }
        } else {
            nhv.aav(4, this.getClass().getSimpleName(), "updateListData() : NO AttachPoints found for Mesh = " + string);
        }
        Collections.sort(list);
        this.bxoo.setTitle("Attachpoints defined for Object: " + string);
        this.bxoo.tfn().setListData((Vector)list);
        this.bxoo.revalidate();
    }

    protected void tim() {
        Map map2;
        int n;
        Object[] objectArray = this.bxoo.tfn().getSelectedValues();
        if (objectArray != null && (n = JOptionPane.showConfirmDialog(this, "Are you sure want to delete all [" + objectArray.length + "] AttachPoint(s) ?")) == 0 && (map2 = afl.acb(this.aau(this.bxdv))) != null) {
            for (int i = 0; i < objectArray.length; ++i) {
                afk afk2 = (afk)objectArray[i];
                map2.remove(afk2.getName());
            }
            this.tie();
        }
    }

    protected void tin() {
        if (!this.tlb()) {
            return;
        }
        lxq lxq2 = new lxq();
        lxq2.abe(SFGamelogicInfo.scq());
        JOptionPane.showMessageDialog(this, "AttachPoints SFFile Saved!");
    }

    private boolean tlb() {
        String string = this.aau(this.bxdv);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            JOptionPane.showMessageDialog(this, "No attachpoints for Mesh = " + string);
            return false;
        }
        for (afk afk2 : map2.values()) {
            if (afk2.getName().contains("Target Back 01")) {
                nhv.aav(0, "SFAttachpointDialog", "checkAttachPoints() KKKv");
            }
            if (afk2.amw() != 0 || afk2.amx() != null && !afk2.amx().equals(bxol)) continue;
            JOptionPane.showMessageDialog(this, "Cannot save Attachpoints. Attachpoint [" + afk2.getName() + "] is Anim2Mesh, but has no Anim bone = [" + afk2.amx() + "]", "Error Saving Attachpoints", 0);
            return false;
        }
        return true;
    }

    protected void tip() {
        String string = this.aau(this.bxdv);
        omf omf2 = new omf(null, true);
        omf2.setLocationRelativeTo(this);
        omf2.setVisible(true);
        String[] stringArray = omf2.tnj();
        if (stringArray != null) {
            Map map2 = afl.acb(string);
            if (map2 == null) {
                nhv.aav(4, this.getClass().getSimpleName(), "attachPointNewButton_ActionPerformed() : NO AttachPoints found for Mesh = " + string + ", Creating New AttachPointsMap");
                map2 = ner.rzk();
                afl.aaa(string, map2);
            }
            for (int i = 0; i < stringArray.length; ++i) {
                String string2 = stringArray[i];
                Object object = map2.keySet().iterator();
                while (object.hasNext()) {
                    int n;
                    if (object.next().equals(string2) && (n = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?")) == 0) continue;
                }
                object = new afk();
                ((afk)object).setName(string2);
                ((afk)object).aby(bxol);
                ((afk)object).setRotation(new SFVector3());
                ((afk)object).aas(new SFVector3());
                if (this.aav(this.bxdv)) {
                    ((afk)object).acp(0);
                } else {
                    ((afk)object).acp(1);
                }
                map2.put(((afk)object).getName(), object);
                this.tie();
            }
            return;
        }
    }

    protected void aab(afk afk2) {
        olo olo2 = new olo((Frame)this.bwdk, true);
        olo2.setLocationRelativeTo(this);
        olo2.setVisible(true);
        String string = olo2.getAttachPointName();
        if (string == null) {
            return;
        }
        boolean bl = olo2.tnd();
        SFVector3 sFVector3 = olo2.getOffset();
        String string2 = this.aau(this.bxdv);
        Map map2 = afl.acb(string2);
        if (map2 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "attachPointNewButton_ActionPerformed() : NO AttachPoints found for Mesh = " + string2 + ", Creating New AttachPointsMap");
            map2 = ner.rzk();
            afl.aaa(string2, map2);
        }
        Object object = map2.keySet().iterator();
        while (object.hasNext()) {
            if (!object.next().equals(string)) continue;
            int n = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?");
            if (n == 0) break;
            return;
        }
        object = new SFVector3(afk2.amy());
        if (bl) {
            SFVector3 sFVector32 = afk2.getRotation();
            sFVector32.z = 0.0f;
            sFVector32.x = 0.0f;
            nir nir2 = new nir(sFVector32);
            sFVector3 = nir2.akc(sFVector3);
            ((SFVector3)object).add(sFVector3);
        } else {
            ((SFVector3)object).add(sFVector3);
        }
        afk afk3 = new afk();
        afk3.setName(string);
        afk3.aby(afk2.amx());
        afk3.setRotation(new SFVector3(afk2.getRotation()));
        afk3.aas((SFVector3)object);
        afk3.acp(afk2.amw());
        map2.put(afk3.getName(), afk3);
        this.tie();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Copy Attachpoint")) {
            nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : Copy Attachpoint!");
            afk afk2 = (afk)this.bxoo.tfn().getSelectedValue();
            if (afk2 != null) {
                this.aab(afk2);
            }
        }
    }

    boolean aav(SFObject sFObject) {
        return sFObject instanceof SFAnimatedMeshObjectClient;
    }

    private String aau(SFObject sFObject) {
        String string = null;
        string = sFObject instanceof cjc ? ((cjc)this.bxdv).getFileName() : sFObject.getObjectDescriptionFilename();
        return string;
    }
}

