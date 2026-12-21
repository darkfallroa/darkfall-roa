// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class oqq
extends nzd
implements ActionListener,
KeyListener,
ListSelectionListener {
    private Map aahb = null;
    private nvt bwdk;
    private JTextField bwkk;
    private JTable byii;
    Vector bjhm = new Vector();

    public oqq(nvt nvt2, Map map2) {
        super(false);
        this.aahb = map2;
        this.bwdk = nvt2;
        this.setClosable(true);
        this.bwkk = new JTextField("");
        this.bwhv.add((Component)this.bwkk, "First");
        this.bwkk.addActionListener(this);
        this.bwkk.requestFocus();
        this.byii = new JTable(new oqu(this));
        JScrollPane jScrollPane = new JScrollPane(this.byii);
        this.bwhv.add((Component)jScrollPane, "Center");
        this.byii.getColumnModel().getColumn(0).setHeaderValue("GUID");
        this.byii.getColumnModel().getColumn(1).setHeaderValue("ResourceType");
        this.byii.getColumnModel().getColumn(2).setHeaderValue("ObjectSpace");
        this.byii.getColumnModel().getColumn(3).setHeaderValue("ObjectType");
        this.byii.getColumnModel().getColumn(0).setPreferredWidth(75);
        this.byii.getColumnModel().getColumn(1).setPreferredWidth(300);
        this.byii.getColumnModel().getColumn(2).setPreferredWidth(50);
        this.byii.getColumnModel().getColumn(3).setPreferredWidth(75);
        this.byii.setSelectionMode(2);
        this.byii.getSelectionModel().addListSelectionListener(this);
        this.byii.addMouseListener(new oqt(this));
        this.byii.addKeyListener(this);
        this.bwkk.addKeyListener(this);
        this.bwl("");
        this.setSize(500, 600);
        JPanel jPanel = new JPanel(new BorderLayout());
        JLabel jLabel = new JLabel("Drop a prop here:");
        JTextField jTextField = new JTextField();
        Dimension dimension = new Dimension(140, 18);
        jTextField.setMinimumSize(dimension);
        jTextField.setSize(dimension);
        jTextField.setPreferredSize(dimension);
        JButton jButton = new JButton("Replace Selected");
        jPanel.add((Component)jLabel, "West");
        jPanel.add((Component)jTextField, "Center");
        jPanel.add((Component)jButton, "East");
        jPanel.setBorder(BorderFactory.createTitledBorder("Replace Options..."));
        jButton.addActionListener(new oqr(this, jTextField));
        JButton jButton2 = new JButton("Delete");
        jButton2.addActionListener(new oqs(this));
        JPanel jPanel2 = new JPanel(new BorderLayout());
        jPanel2.add((Component)jPanel, "Center");
        jPanel2.add((Component)jButton2, "East");
        this.bwhv.add((Component)jPanel2, "South");
    }

    void tqe() {
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected objects?") != 0) {
            return;
        }
        int[] nArray = this.byii.getSelectedRows();
        for (int i = 0; i < nArray.length; ++i) {
            SFObject sFObject = (SFObject)this.bjhm.get(nArray[i]);
            if (sFObject.isScheduledForRemoval()) continue;
            gdg gdg2 = (gdg)this.bwdk.aac(1027);
            gdg2.cqn(gdg.aiux);
            gdg2.ahm(sFObject.getGUID());
            gdg2.bfa(sFObject.getGUID());
            gdg2.aal(net.boyu);
            this.bwdk.aaa(gdg2);
        }
        try {
            Thread.sleep(200L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.bwdk.bdu(null);
        this.byii.clearSelection();
        this.bwl(this.bwkk.getText());
        this.byii.updateUI();
    }

    void bwk(String string) {
        Object object;
        Object object2;
        Object object3;
        File file = new File(string);
        if (!file.exists() || !string.endsWith(".xml")) {
            JOptionPane.showMessageDialog(this, "Could not find file " + string + " or file not an xml file");
            return;
        }
        Map map2 = ner.rzk();
        int[] nArray = this.byii.getSelectedRows();
        dxg dxg2 = (dxg)this.bwdk.aby().get(SFWorldbuilderGlobals.bvwm);
        if (dxg2 == null) {
            JOptionPane.showMessageDialog(this, "no valid object space is selected to put the new objects in. Aborting...");
            return;
        }
        for (int i = 0; i < nArray.length; ++i) {
            SFObject object4 = (SFObject)this.bjhm.get(nArray[i]);
            if (object4.isScheduledForRemoval() || !(object4 instanceof bbj)) continue;
            object3 = (bbj)((Object)object4);
            object2 = (gdg)this.bwdk.aac(1027);
            ((gdg)object2).cqn(gdg.aiux);
            ((gdg)object2).ahm(object4.getGUID());
            ((SFMessageBase)object2).bfa(object4.getGUID());
            ((SFMessageBase)object2).aal(net.boyu);
            this.bwdk.aaa((SFMessageBase)object2);
            object = (hge)this.bwdk.aac(4097);
            SFGUID sFGUID = dxg2.kbu();
            ((hge)object).ahm(sFGUID);
            ((SFMessageBase)object).bfa(net.boyu);
            ((SFMessageBase)object).aal(net.boyu);
            ((hge)object).cvj(1);
            ((hge)object).setFileName(string.toLowerCase());
            ((hge)object).setPosition(object3.getPosition());
            ((hge)object).setRotation(object3.getRotation().shq());
            this.bwdk.aaa((SFMessageBase)object);
            map2.put(sFGUID, object4);
        }
        try {
            Thread.sleep(200L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.bwdk.bdu(null);
        try {
            Thread.sleep(200L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.bwl(this.bwkk.getText());
        this.byii.updateUI();
        block5: for (Map.Entry entry : map2.entrySet()) {
            object3 = this.bwdk.aad((SFGUID)entry.getKey());
            object2 = (SFObject)entry.getValue();
            if (!(object3 instanceof bps)) continue;
            object = (bps)object3;
            for (int i = 0; i < ((bps)object).esm().size(); ++i) {
                SFObject sFObject = (SFObject)((bps)object).esm().get(i);
                if (!sFObject.getObjectDescriptionFilename().equals(((SFObject)object2).getObjectDescriptionFilename())) continue;
                bpt bpt2 = (bpt)((bps)object).esg().get(i);
                SFVector3 sFVector3 = bpt2.est().createCopy();
                sFVector3.negate();
                nsk nsk2 = new nsk();
                nsk2.akj(sFVector3);
                nsk nsk3 = new nsk();
                nsk3.acs(((duw)object).getRotation());
                nsk2.aac(nsk3);
                nsk nsk4 = new nsk();
                nsk4.akj(((bps)object).getPosition());
                nsk2.aac(nsk4);
                SFVector3 sFVector32 = ((bps)object).getPosition();
                SFVector3 sFVector33 = new SFVector3();
                nir nir2 = new nir();
                nsk2.aaz(sFVector33, nir2);
                nir2.normalize();
                ((bps)object).setPosition(sFVector33);
                ((duw)object).setRotation(nir2);
                ((duw)object).ati(true);
                continue block5;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void bwl(String string) {
        this.bjhm.clear();
        Map map2 = this.aahb;
        synchronized (map2) {
            for (dxg dxg2 : this.aahb.values()) {
                for (SFObject sFObject : dxg2.kbr()) {
                    String string2 = oqq.aaw(sFObject);
                    if (string2 == null || !string2.toLowerCase().contains(string.toLowerCase())) continue;
                    boolean bl = false;
                    if (sFObject instanceof cgf) {
                        cgf cgf2 = (cgf)sFObject;
                        for (SFGUID sFGUID : cgf2.getObserverObjects()) {
                            SFObject sFObject2 = this.bwdk.aad(sFGUID);
                            if (sFObject2 == null || !(sFObject2 instanceof bps)) continue;
                            bl = true;
                        }
                    }
                    if (bl) continue;
                    this.bjhm.add(sFObject);
                }
            }
        }
        this.setTitle("Object QuickFind (" + this.bjhm.size() + " objects...)");
    }

    public static String aaw(SFObject sFObject) {
        if (sFObject instanceof bps) {
            return ((bps)sFObject).esl();
        }
        if (sFObject instanceof dwx) {
            return ((dwx)sFObject).fjx();
        }
        if (sFObject.getObjectType() == 28) {
            return sFObject.getClass().getSimpleName() + " (" + sFObject.getObjectDescriptionFilename() + ")";
        }
        return sFObject.getObjectDescriptionFilename();
    }

    public void tqf() {
        this.bwkk.requestFocus();
    }

    public void tqg() {
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwl(this.bwkk.getText());
        this.byii.updateUI();
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.byii.getSelectedRow();
        if (n == -1) {
            return;
        }
        prf.aaa((SFObject)this.bjhm.get(n), this.bwdk);
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        int n;
        if (keyEvent.getKeyCode() == 32 && keyEvent.getSource() != this.bwkk && (n = this.byii.getSelectedRow()) != -1) {
            prf.aaa((SFObject)this.bjhm.get(n), this.bwdk, true);
        }
        if (keyEvent.getKeyCode() == 27) {
            this.setVisible(false);
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

