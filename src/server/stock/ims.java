// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.border.SoftBevelBorder;

public class ims
extends JInternalFrame {
    private JButton iXB;
    private JButton iXC;
    private JCheckBox iXD;
    private JCheckBox iXE;
    private JCheckBox iXF;
    private JComboBox iXG;
    private JSlider iXH;
    private JSlider iXI;
    private JSlider iXJ;
    private JTextField iXK;
    private JTextField iXL;
    private JTextField iXM;
    private JTextField iXN;
    private JTextField iXO;
    private JTextField iXP;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JLabel cGA;
    private JLabel cGB;
    private JLabel dLA;
    private JPanel tV;
    public static ims iXQ = null;
    private ibx iXR = null;
    public static final float iXS = 4.0f;
    private boolean iXT = false;

    public ims() {
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.iXN = new JTextField();
        this.Nx = new JLabel();
        this.iXM = new JTextField();
        this.ajJ = new JLabel();
        this.iXP = new JTextField();
        this.iXC = new JButton();
        this.iXB = new JButton();
        this.iXI = new JSlider();
        this.ajK = new JLabel();
        this.cGA = new JLabel();
        this.cGB = new JLabel();
        this.iXL = new JTextField();
        this.iXO = new JTextField();
        this.iXE = new JCheckBox();
        this.iXF = new JCheckBox();
        this.iXH = new JSlider();
        this.iXJ = new JSlider();
        this.iXK = new JTextField();
        this.iXD = new JCheckBox();
        this.iXG = new JComboBox();
        this.dLA = new JLabel();
        this.setTitle("Sound Emitter Properties...");
        this.tV.setBorder(new SoftBevelBorder(0));
        this.dv.setText("Min Radius:");
        this.Nx.setText("Max Radius:");
        this.iXM.addActionListener(new hbo(this));
        this.ajJ.setText("Sound Xml:");
        this.iXC.setText("Set Max Radius From Camera");
        this.iXB.setText("Pick");
        this.ajK.setText("Inner Cone Angle:");
        this.cGA.setText("Outer Cone Angle:");
        this.cGB.setText("Outside Cone Volume:");
        this.iXL.setText("360");
        this.iXO.setText("360");
        this.iXE.setText("Display Min Sphere");
        this.iXF.setText("Silence all other Sound Emitters");
        this.iXD.setText("Display Max Sphere");
        this.dLA.setText("RollOff Type:");
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.iXE, -1, 408, Short.MAX_VALUE).addComponent(this.iXD, -1, 408, Short.MAX_VALUE).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.ajJ, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.Nx, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.dv, GroupLayout.Alignment.LEADING)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.iXP, -1, 276, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iXB, -2, 63, -2)).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.iXN, GroupLayout.Alignment.LEADING).addComponent(this.iXM, GroupLayout.Alignment.LEADING, -1, 78, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.iXC, -1, 261, Short.MAX_VALUE).addComponent(this.iXI, -1, 261, Short.MAX_VALUE))))).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.ajK, GroupLayout.Alignment.LEADING).addComponent(this.cGA, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.iXO).addComponent(this.iXL, -1, 59, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.iXH, -2, -1, -2).addComponent(this.iXJ, -2, -1, -2))).addGroup(groupLayout.createSequentialGroup().addComponent(this.cGB).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iXK, -2, 74, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 224, Short.MAX_VALUE)).addGroup(groupLayout.createSequentialGroup().addComponent(this.dLA).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iXG, -2, 147, -2)).addComponent(this.iXF)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajJ).addComponent(this.iXP, -2, -1, -2).addComponent(this.iXB)).addGap(31, 31, 31).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.iXN, -2, -1, -2)).addComponent(this.iXI, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.iXM, -2, -1, -2).addComponent(this.iXC)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajK).addComponent(this.iXL, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cGA).addComponent(this.iXO, -2, -1, -2))).addGroup(groupLayout.createSequentialGroup().addComponent(this.iXH, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addComponent(this.iXJ, -2, -1, -2))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cGB).addComponent(this.iXK, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.iXE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iXD).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iXF).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dLA).addComponent(this.iXG, -2, -1, -2)).addContainerGap(24, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    private void cx(ActionEvent actionEvent) {
    }

    public void it() {
        iXQ = this;
        haw haw2 = new haw(this);
        this.iXP.addActionListener(haw2);
        this.iXN.addActionListener(haw2);
        this.iXM.addActionListener(haw2);
        this.iXL.addActionListener(haw2);
        this.iXO.addActionListener(haw2);
        this.iXK.addActionListener(haw2);
        this.iXD.addActionListener(haw2);
        this.iXE.addActionListener(haw2);
        this.iXF.addActionListener(haw2);
        this.iXH.setMinimum(0);
        this.iXH.setMaximum(360);
        this.iXJ.setMinimum(0);
        this.iXJ.setMaximum(360);
        this.iXI.setMinimum(0);
        this.iXI.setMaximum(10000);
        haz haz2 = new haz(this);
        this.iXI.addChangeListener(haz2);
        this.iXH.addChangeListener(haz2);
        this.iXJ.addChangeListener(haz2);
        this.iXB.addActionListener(new hbb(this));
        this.setClosable(true);
        this.iXB.setVisible(false);
        this.addInternalFrameListener(new hbd(this));
        this.iXC.addActionListener(new hat(this));
        this.addInternalFrameListener(new hav(this));
        this.iXG.addItem("Logarithimic");
        this.iXG.addItem("Linear");
        this.iXG.setSelectedIndex(0);
        this.iXG.addActionListener(haw2);
    }

    public ibx bGt() {
        return this.iXR;
    }

    public void c(ibx ibx2) {
        this.iXR = ibx2;
        ibx.b(this.iXR);
        this.bGu();
    }

    public void bGu() {
        bia bia2 = this.iXR.bAV();
        this.iXP.setText(bia2.MY());
        this.iXN.setText(String.valueOf(bia2.MZ()));
        this.iXM.setText(String.valueOf(bia2.getMaxRadius()));
        this.iXL.setText(String.valueOf(bia2.MU()));
        this.iXO.setText(String.valueOf(bia2.MW()));
        this.iXK.setText(String.valueOf(bia2.getConeOutsideVolume()));
        this.iXE.setSelected(ibx.bAZ());
        this.iXD.setSelected(this.iXR.bAW());
        this.iXF.setSelected(ibx.bAX());
        this.iXG.setSelectedIndex(bia2.getRollOffType());
        if (bia2.getRollOffType() == 0) {
            this.iXM.setEnabled(false);
        } else {
            this.iXM.setEnabled(true);
        }
        this.bGv();
    }

    private void bGv() {
        this.iXT = true;
        bia bia2 = this.iXR.bAV();
        this.iXH.setValue(bia2.MU());
        this.iXJ.setValue(bia2.MW());
        this.iXI.setValue((int)bia2.MZ() * 100);
        this.iXT = false;
    }

    private void bGw() {
        if (this.iXR.isCleanedUp()) {
            return;
        }
        if (this.iXT) {
            return;
        }
        this.iXN.setText(String.valueOf((float)this.iXI.getValue() / 100.0f));
        this.iXL.setText(String.valueOf(this.iXH.getValue()));
        this.iXO.setText(String.valueOf(this.iXJ.getValue()));
        this.bGx();
    }

    public void bGx() {
        if (this.iXR.isCleanedUp()) {
            return;
        }
        bia bia2 = this.iXR.bAV();
        bia2.dO(this.iXP.getText());
        bia2.co(Float.valueOf(this.iXN.getText()).floatValue());
        if (bia2.getRollOffType() == 0) {
            bia2.setMaxRadius(bia2.MZ() * 4.0f);
            this.iXM.setText(String.valueOf(bia2.getMaxRadius()));
        } else {
            bia2.setMaxRadius(Float.valueOf(this.iXM.getText()).floatValue());
        }
        bia2.hL(Integer.valueOf(this.iXL.getText()));
        bia2.hM(Integer.valueOf(this.iXO.getText()));
        bia2.setConeOutsideVolume(Long.valueOf(this.iXK.getText()));
        bia2.setRollOffType(this.iXG.getSelectedIndex());
        ibx.lO(this.iXE.isSelected());
        this.iXR.lM(this.iXD.isSelected());
        ibx.lN(this.iXF.isSelected());
        if (bia2.getRollOffType() == 0) {
            this.iXM.setEnabled(false);
        } else {
            this.iXM.setEnabled(true);
        }
        this.bGv();
        this.iXR.bAT();
    }

    static /* synthetic */ void a(ims ims2, ActionEvent actionEvent) {
        ims2.cx(actionEvent);
    }

    static /* synthetic */ void a(ims ims2) {
        ims2.bGw();
    }

    static /* synthetic */ ibx b(ims ims2) {
        return ims2.iXR;
    }
}

