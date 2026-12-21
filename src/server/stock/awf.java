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
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class awf
extends dqj
implements ActionListener,
KeyListener,
ListSelectionListener {
    private Map aFv = null;
    private frh fx;
    private JTextField bmC;
    private JTable bmD;
    private Vector bmE = new Vector();

    public awf(frh frh2, Map map2) {
        super(false);
        this.aFv = map2;
        this.fx = frh2;
        this.setClosable(true);
        this.bmC = new JTextField("");
        this.ezQ.add((Component)this.bmC, "First");
        this.bmC.addActionListener(this);
        this.bmC.requestFocus();
        this.bmD = new JTable(new gug(this, null));
        JScrollPane jScrollPane = new JScrollPane(this.bmD);
        this.ezQ.add((Component)jScrollPane, "Center");
        this.bmD.getColumnModel().getColumn(0).setHeaderValue("GUID");
        this.bmD.getColumnModel().getColumn(1).setHeaderValue("ResourceType");
        this.bmD.getColumnModel().getColumn(2).setHeaderValue("ObjectSpace");
        this.bmD.getColumnModel().getColumn(3).setHeaderValue("ObjectType");
        this.bmD.getColumnModel().getColumn(0).setPreferredWidth(75);
        this.bmD.getColumnModel().getColumn(1).setPreferredWidth(300);
        this.bmD.getColumnModel().getColumn(2).setPreferredWidth(50);
        this.bmD.getColumnModel().getColumn(3).setPreferredWidth(75);
        this.bmD.setSelectionMode(2);
        this.bmD.getSelectionModel().addListSelectionListener(this);
        this.bmD.addMouseListener(new afp(this, null));
        this.bmD.addKeyListener(this);
        this.bmC.addKeyListener(this);
        this.cT("");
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
        jButton.addActionListener(new kkm(this, jTextField));
        JButton jButton2 = new JButton("Delete");
        jButton2.addActionListener(new kkj(this));
        JPanel jPanel2 = new JPanel(new BorderLayout());
        jPanel2.add((Component)jPanel, "Center");
        jPanel2.add((Component)jButton2, "East");
        this.ezQ.add((Component)jPanel2, "South");
    }

    private void FN() {
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the selected objects?") != 0) {
            return;
        }
        int[] nArray = this.bmD.getSelectedRows();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            kof kof2 = (kof)this.bmE.get(nArray[i2]);
            if (kof2.isScheduledForRemoval()) continue;
            aon aon2 = (aon)this.fx.g(1027);
            aon2.eE(aon.aMj);
            aon2.c(kof2.getGUID());
            aon2.hD(kof2.getGUID());
            aon2.l(bvd.cVT);
            this.fx.a(aon2);
        }
        try {
            Thread.sleep(200L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.fx.dD(null);
        this.bmD.clearSelection();
        this.cT(this.bmC.getText());
        this.bmD.updateUI();
    }

    private void cS(String string) {
        Object object;
        Object object2;
        Object object3;
        File file = new File(string);
        if (!file.exists() || !string.endsWith(".xml")) {
            JOptionPane.showMessageDialog(this, "Could not find file " + string + " or file not an xml file");
            return;
        }
        Map map2 = kvs.cgz();
        int[] nArray = this.bmD.getSelectedRows();
        guv guv2 = (guv)this.fx.yw().get(act.ags);
        if (guv2 == null) {
            JOptionPane.showMessageDialog(this, "no valid object space is selected to put the new objects in. Aborting...");
            return;
        }
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            kof object4 = (kof)this.bmE.get(nArray[i2]);
            if (object4.isScheduledForRemoval() || !(object4 instanceof bnz)) continue;
            object3 = (bnz)((Object)object4);
            object2 = (aon)this.fx.g(1027);
            ((aon)object2).eE(aon.aMj);
            ((aon)object2).c(object4.getGUID());
            ((SFMessageBase)object2).hD(object4.getGUID());
            ((SFMessageBase)object2).l(bvd.cVT);
            this.fx.a((SFMessageBase)object2);
            object = (gky)this.fx.g(4097);
            SFGUID sFGUID = guv2.DT();
            ((gky)object).c(sFGUID);
            ((SFMessageBase)object).hD(bvd.cVT);
            ((SFMessageBase)object).l(bvd.cVT);
            ((gky)object).wu(1);
            ((gky)object).setFileName(string.toLowerCase());
            ((gky)object).setPosition(object3.getPosition());
            ((gky)object).setRotation(object3.getRotation().bPb());
            this.fx.a((SFMessageBase)object);
            map2.put(sFGUID, object4);
        }
        try {
            Thread.sleep(200L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.fx.dD(null);
        try {
            Thread.sleep(200L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.cT(this.bmC.getText());
        this.bmD.updateUI();
        block5: for (Map.Entry entry : map2.entrySet()) {
            object3 = this.fx.br((SFGUID)entry.getKey());
            object2 = (kof)entry.getValue();
            if (!(object3 instanceof gqn)) continue;
            object = (gqn)object3;
            for (int i2 = 0; i2 < ((gqn)object).bih().size(); ++i2) {
                kof kof2 = (kof)((gqn)object).bih().get(i2);
                if (!kof2.getObjectDescriptionFilename().equals(((kof)object2).getObjectDescriptionFilename())) continue;
                cxw cxw2 = (cxw)((gqn)object).bib().get(i2);
                SFVector3 sFVector3 = cxw2.alD().createCopy();
                sFVector3.negate();
                eii eii2 = new eii();
                eii2.aI(sFVector3);
                eii eii3 = new eii();
                eii3.y(((izh)object).getRotation());
                eii2.c(eii3);
                eii eii4 = new eii();
                eii4.aI(((gqn)object).getPosition());
                eii2.c(eii4);
                SFVector3 sFVector32 = ((gqn)object).getPosition();
                SFVector3 sFVector33 = new SFVector3();
                jei jei2 = new jei();
                eii2.n(sFVector33, jei2);
                jei2.normalize();
                ((gqn)object).setPosition(sFVector33);
                ((izh)object).setRotation(jei2);
                ((izh)object).mM(true);
                continue block5;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void cT(String string) {
        this.bmE.clear();
        Map map2 = this.aFv;
        synchronized (map2) {
            for (guv guv2 : this.aFv.values()) {
                for (kof kof2 : guv2.bky()) {
                    String string2 = awf.g(kof2);
                    if (string2 == null || !string2.toLowerCase().contains(string.toLowerCase())) continue;
                    boolean bl2 = false;
                    if (kof2 instanceof esw) {
                        esw esw2 = (esw)kof2;
                        for (SFGUID sFGUID : esw2.getObserverObjects()) {
                            kof kof3 = this.fx.br(sFGUID);
                            if (kof3 == null || !(kof3 instanceof gqn)) continue;
                            bl2 = true;
                        }
                    }
                    if (bl2) continue;
                    this.bmE.add(kof2);
                }
            }
        }
        this.setTitle("Object QuickFind (" + this.bmE.size() + " objects...)");
    }

    public static String g(kof kof2) {
        if (kof2 instanceof gqn) {
            return ((gqn)kof2).big();
        }
        if (kof2 instanceof hnl) {
            return ((hnl)kof2).btD();
        }
        if (kof2.getObjectType() == 28) {
            return kof2.getClass().getSimpleName() + " (" + kof2.getObjectDescriptionFilename() + ")";
        }
        return kof2.getObjectDescriptionFilename();
    }

    public void focus() {
        this.bmC.requestFocus();
    }

    public void FO() {
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cT(this.bmC.getText());
        this.bmD.updateUI();
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = this.bmD.getSelectedRow();
        if (n2 == -1) {
            return;
        }
        bqa.a((kof)this.bmE.get(n2), this.fx);
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        int n2;
        if (keyEvent.getKeyCode() == 32 && keyEvent.getSource() != this.bmC && (n2 = this.bmD.getSelectedRow()) != -1) {
            bqa.a((kof)this.bmE.get(n2), this.fx, true);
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

    static /* synthetic */ void a(awf awf2, String string) {
        awf2.cS(string);
    }

    static /* synthetic */ void a(awf awf2) {
        awf2.FN();
    }

    static /* synthetic */ Vector b(awf awf2) {
        return awf2.bmE;
    }
}

