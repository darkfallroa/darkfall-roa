// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.util.HashSet;
import javax.swing.DefaultListModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.LayoutStyle;
import javax.swing.SpinnerNumberModel;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.util.SFVector3;

public class mcl
extends mcm {
    private final SFLawLessTilesConfig fYs = hsj.cwG();
    private JList lKG;
    private JPanel hfO;
    private JScrollPane lKH;
    private JLabel lKI;
    private JSpinner lKJ;
    private JLabel lKK;
    private JSpinner lKL;
    private JCheckBox lKM;
    private JCheckBox lKN;
    private DefaultListModel lKO;

    public mcl(JFrame jFrame, int n2, jyb jyb2) {
        super(jFrame, n2, jyb2);
        this.hf();
        this.bOO();
    }

    private void hf() {
        this.hfO = new JPanel();
        this.lKH = new JScrollPane();
        this.lKO = new DefaultListModel();
        this.lKG = new JList(this.lKO);
        this.lKI = new JLabel();
        this.lKM = new JCheckBox();
        this.lKJ = new JSpinner(new SpinnerNumberModel(1, 1, 60, 1));
        this.lKN = new JCheckBox();
        this.lKK = new JLabel();
        this.lKL = new JSpinner(new SpinnerNumberModel(1, 1, 60, 1));
        this.Ns = new JButton();
    }

    private void bOO() {
        this.lKH.setViewportView(this.lKG);
        GroupLayout groupLayout = new GroupLayout(this.hfO);
        this.hfO.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.lKH, -1, 273, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.lKH, -1, 300, Short.MAX_VALUE));
        this.lKI.setText("Before Rogue");
        this.lKM.setText("System Enabled");
        this.lKN.setText("Use Default File");
        this.lKK.setText("Check Delay");
        this.Ns.setText("Cancel");
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.hfO, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.lKK).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.lKL, -1, 88, Short.MAX_VALUE).addContainerGap()).addGroup(groupLayout2.createSequentialGroup().addComponent(this.lKI).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.lKJ, -1, 88, Short.MAX_VALUE).addGap(10, 10, 10)).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.lKN).addComponent(this.lKM, -1, 168, Short.MAX_VALUE)).addContainerGap()).addGroup(groupLayout2.createSequentialGroup().addComponent(this.lLb, -2, 93, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.Ns).addContainerGap()))));
        groupLayout2.linkSize(0, this.lKK, this.lKI);
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.hfO, -1, -1, Short.MAX_VALUE).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.lKI).addComponent(this.lKJ, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.lKK).addComponent(this.lKL, -2, -1, -2)).addGap(3, 3, 3).addComponent(this.lKM).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.lKN).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 157, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.lLb).addComponent(this.Ns)).addContainerGap()));
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(2);
        this.pack();
    }

    @Override
    protected void cwe() {
        Object object;
        int n2 = this.lKG.getModel().getSize();
        this.fYs.getLawLessTiles().clear();
        for (int i2 = 0; i2 < n2; ++i2) {
            object = this.lKG.getModel().getElementAt(i2).toString().toLowerCase();
            this.fYs.getLawLessTiles().add(((String)object).toLowerCase());
        }
        Object object2 = this.lKJ.getValue();
        if (object2 != null) {
            this.fYs.setSecondsBeforeRogue(Integer.valueOf(object2.toString()));
        }
        this.fYs.setSystemEnabled(this.lKM.isSelected());
        this.fYs.setUseDefaultValues(this.lKN.isSelected());
        object = this.lKL.getValue();
        if (object != null) {
            this.fYs.setSecondsCheckDelay(Integer.valueOf(object.toString()));
        }
        String string = this.lLc.toXML(this.fYs);
        Document document = jqv.pM(string);
        gbw.b(document, new jtz(this.mZ));
    }

    @Override
    public void sw(String string) {
        if (this.isVisible()) {
            if (string == null) {
                return;
            }
            this.lKO.addElement(string.toLowerCase());
            this.lKG.repaint();
            return;
        }
        this.dispose();
    }

    @Override
    public void sx(String string) {
        if (this.isVisible()) {
            if (string == null) {
                return;
            }
            this.lKO.removeElement(string.toLowerCase());
            this.lKG.repaint();
            return;
        }
        this.dispose();
    }

    @Override
    public void cwB() {
        HashSet hashSet = (HashSet)kvs.cgA();
        for (String string : this.fYs.getLawLessTiles()) {
            this.sw(string);
            SFVector3 sFVector3 = hip.lI(string);
            if (sFVector3 == null) continue;
            Point point = new Point((int)(sFVector3.x / 1024.0f + 16.0f), (int)(sFVector3.z / 1024.0f + 16.0f));
            hashSet.add(point);
        }
        this.lKJ.setValue(this.fYs.getSecondsBeforeRogue());
        this.lKM.setSelected(this.fYs.isSystemEnabled());
        this.lKN.setSelected(this.fYs.isUseDefaultValues());
        this.lKL.setValue(this.fYs.getSecondsCheckDelay());
        this.cwF().a(hashSet);
    }

    @Override
    public void cwC() {
        if (this.isVisible()) {
            this.fYs.getLawLessTiles().clear();
            this.lKO.removeAllElements();
            this.lKG.repaint();
            return;
        }
        this.dispose();
    }
}

