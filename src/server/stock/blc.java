// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.filechooser.FileFilter;
import spenefett.worldbuilder.gui.darkfall.environment.SFEnvironmentControllerDialog$CycleTime;

public class blc
extends JInternalFrame {
    private JButton cCF;
    private JTextField cCG;
    private JComboBox cCH;
    private JButton cCI;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private JPanel tW;
    frh fx;

    public blc() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.cCH = new JComboBox();
        this.Nx = new JLabel();
        this.cCG = new JTextField();
        this.cCF = new JButton();
        this.tW = new JPanel();
        this.cCI = new JButton();
        this.setTitle("Environment Controller");
        this.dv.setText("Cycle Time:");
        this.cCH.setModel(new DefaultComboBoxModel<String>(new String[]{"1", "5", "10"}));
        this.cCH.addActionListener(new fxw(this));
        this.Nx.setText("Active Config:");
        this.cCG.setEditable(false);
        this.cCF.setText("..");
        this.cCF.addActionListener(new fxu(this));
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.Nx).addComponent(this.dv)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cCH, -2, 163, -2).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.cCG, -1, 408, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cCF))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.cCH, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.cCG, -2, -1, -2).addComponent(this.cCF)).addContainerGap(-1, Short.MAX_VALUE)));
        this.cCI.setText("Enable EnvironmentSystem");
        this.cCI.addActionListener(new fya(this));
        GroupLayout groupLayout2 = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.cCI).addContainerGap(380, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.cCI).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.tW, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.tV, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.tW, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void ad(ActionEvent actionEvent) {
        this.Rr();
    }

    private void ae(ActionEvent actionEvent) {
        this.Rs();
    }

    private void af(ActionEvent actionEvent) {
        this.Rq();
    }

    private void it() {
        if (hip.ier) {
            this.cCI.setEnabled(false);
        }
        this.cCH.setModel(new DefaultComboBoxModel<SFEnvironmentControllerDialog$CycleTime>(SFEnvironmentControllerDialog$CycleTime.values()));
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void Rq() {
        SFEnvironmentControllerDialog$CycleTime sFEnvironmentControllerDialog$CycleTime = (SFEnvironmentControllerDialog$CycleTime)((Object)this.cCH.getSelectedItem());
        if (sFEnvironmentControllerDialog$CycleTime == null) {
            return;
        }
        int n2 = 10;
        switch (sFEnvironmentControllerDialog$CycleTime) {
            case ONE_MINUTE: {
                n2 = 1440;
                break;
            }
            case FIVE_MINUTES: {
                n2 = 288;
                break;
            }
            case THIRTY_MINUTES: {
                n2 = 48;
                break;
            }
            case ONE_HOUR: {
                n2 = 24;
                break;
            }
            case FIVE_HOURS: {
                n2 = 4;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        hip.ikP = n2;
    }

    private void Rr() {
        Object object;
        jtz jtz2;
        krn krn2 = null;
        int n2 = 0;
        try {
            jtz2 = new jtz(hip.igT + "xml-files/object/environment/");
            krn2 = new krn(jtz2);
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz2 = krn2.lR();
        if (jtz2 == null || n2 != 0) {
            return;
        }
        object = new fvx();
        String string = "xml-files/object/environment/" + jtz2.getName();
        btu btu2 = new btu();
        btu2.a(string, (fvx)object);
        if (((fvx)object).aWP() == 0) {
            return;
        }
        kod kod2 = (kod)this.fx.g(1805);
        kod2.hD(bvd.cYI);
        kod2.l(bvd.cUO);
        kod2.kFk = object;
        kod2.kFl = 2.0f;
        this.fx.a(kod2);
    }

    private void Rs() {
        if (hip.ier) {
            return;
        }
        hip.ier = true;
        this.cCI.setEnabled(false);
        inf inf2 = new inf();
        inf2.setGUID(bvd.cYI);
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = inf2;
        this.fx.a(jlp2);
    }

    static /* synthetic */ void a(blc blc2, ActionEvent actionEvent) {
        blc2.af(actionEvent);
    }

    static /* synthetic */ void b(blc blc2, ActionEvent actionEvent) {
        blc2.ad(actionEvent);
    }

    static /* synthetic */ void c(blc blc2, ActionEvent actionEvent) {
        blc2.ae(actionEvent);
    }
}

