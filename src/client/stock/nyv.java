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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class nyv
extends nzz {
    private final SFLawLessTilesConfig bwgz = SFGamelogicInfo.seu();
    private JList bwha;
    private JPanel bwhb;
    private JScrollPane bwhc;
    private JLabel bwhd;
    private JSpinner bwhe;
    private JLabel bwhf;
    private JSpinner bwhg;
    private JCheckBox bwhh;
    private JCheckBox bwhi;
    private DefaultListModel bwhj;

    public nyv(JFrame jFrame, int n, oac oac2) {
        super(jFrame, n, oac2);
        this.cpz();
        this.tfx();
    }

    private void cpz() {
        this.bwhb = new JPanel();
        this.bwhc = new JScrollPane();
        this.bwhj = new DefaultListModel();
        this.bwha = new JList(this.bwhj);
        this.bwhd = new JLabel();
        this.bwhh = new JCheckBox();
        this.bwhe = new JSpinner(new SpinnerNumberModel(1, 1, 60, 1));
        this.bwhi = new JCheckBox();
        this.bwhf = new JLabel();
        this.bwhg = new JSpinner(new SpinnerNumberModel(1, 1, 60, 1));
        this.bojf = new JButton();
    }

    private void tfx() {
        this.bwhc.setViewportView(this.bwha);
        GroupLayout groupLayout = new GroupLayout(this.bwhb);
        this.bwhb.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwhc, -1, 273, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwhc, -1, 300, Short.MAX_VALUE));
        this.bwhd.setText("Before Rogue");
        this.bwhh.setText("System Enabled");
        this.bwhi.setText("Use Default File");
        this.bwhf.setText("Check Delay");
        this.bojf.setText("Cancel");
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.bwhb, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.bwhf).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwhg, -1, 88, Short.MAX_VALUE).addContainerGap()).addGroup(groupLayout2.createSequentialGroup().addComponent(this.bwhd).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwhe, -1, 88, Short.MAX_VALUE).addGap(10, 10, 10)).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwhi).addComponent(this.bwhh, -1, 168, Short.MAX_VALUE)).addContainerGap()).addGroup(groupLayout2.createSequentialGroup().addComponent(this.bwkd, -2, 93, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bojf).addContainerGap()))));
        groupLayout2.linkSize(0, this.bwhf, this.bwhd);
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwhb, -1, -1, Short.MAX_VALUE).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwhd).addComponent(this.bwhe, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwhf).addComponent(this.bwhg, -2, -1, -2)).addGap(3, 3, 3).addComponent(this.bwhh).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwhi).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 157, Short.MAX_VALUE).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwkd).addComponent(this.bojf)).addContainerGap()));
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(2);
        this.pack();
    }

    @Override
    protected void tfy() {
        Object object;
        int n = this.bwha.getModel().getSize();
        this.bwgz.getLawLessTiles().clear();
        for (int i = 0; i < n; ++i) {
            object = this.bwha.getModel().getElementAt(i).toString().toLowerCase();
            this.bwgz.getLawLessTiles().add(((String)object).toLowerCase());
        }
        Object object2 = this.bwhe.getValue();
        if (object2 != null) {
            this.bwgz.setSecondsBeforeRogue(Integer.valueOf(object2.toString()));
        }
        this.bwgz.setSystemEnabled(this.bwhh.isSelected());
        this.bwgz.setUseDefaultValues(this.bwhi.isSelected());
        object = this.bwhg.getValue();
        if (object != null) {
            this.bwgz.setSecondsCheckDelay(Integer.valueOf(object.toString()));
        }
        String string = this.bwke.toXML(this.bwgz);
        Document document = lrq.bfy(string);
        lrr.aaa(document, new lqo(this.bwka));
    }

    @Override
    public void bvj(String string) {
        if (this.isVisible()) {
            if (string == null) {
                return;
            }
            this.bwhj.addElement(string.toLowerCase());
            this.bwha.repaint();
            return;
        }
        this.dispose();
    }

    @Override
    public void bvk(String string) {
        if (this.isVisible()) {
            if (string == null) {
                return;
            }
            this.bwhj.removeElement(string.toLowerCase());
            this.bwha.repaint();
            return;
        }
        this.dispose();
    }

    @Override
    public void tfz() {
        HashSet hashSet = (HashSet)ner.rzl();
        for (String string : this.bwgz.getLawLessTiles()) {
            this.bvj(string);
            SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
            if (sFVector3 == null) continue;
            Point point = new Point((int)(sFVector3.x / 1024.0f + 16.0f), (int)(sFVector3.z / 1024.0f + 16.0f));
            hashSet.add(point);
        }
        this.bwhe.setValue(this.bwgz.getSecondsBeforeRogue());
        this.bwhh.setSelected(this.bwgz.isSystemEnabled());
        this.bwhi.setSelected(this.bwgz.isUseDefaultValues());
        this.bwhg.setValue(this.bwgz.getSecondsCheckDelay());
        this.tgn().aaa(hashSet);
    }

    @Override
    public void tga() {
        if (this.isVisible()) {
            this.bwgz.getLawLessTiles().clear();
            this.bwhj.removeAllElements();
            this.bwha.repaint();
            return;
        }
        this.dispose();
    }
}

