// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall.environment;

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
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.gui.darkfall.environment.SFEnvironmentControllerDialog$CycleTime;

public class SFEnvironmentControllerDialog
extends JInternalFrame {
    private JButton bzjs;
    private JTextField bzjt;
    private JComboBox bzju;
    private JButton bzjv;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private JPanel bwcg;
    nvt bwdk;

    public SFEnvironmentControllerDialog() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.bzju = new JComboBox();
        this.ick = new JLabel();
        this.bzjt = new JTextField();
        this.bzjs = new JButton();
        this.bwcg = new JPanel();
        this.bzjv = new JButton();
        this.setTitle("Environment Controller");
        this.icj.setText("Cycle Time:");
        this.bzju.setModel(new DefaultComboBoxModel<String>(new String[]{"1", "5", "10"}));
        this.bzju.addActionListener(new pbp(this));
        this.ick.setText("Active Config:");
        this.bzjt.setEditable(false);
        this.bzjs.setText("..");
        this.bzjs.addActionListener(new pbq(this));
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.ick).addComponent(this.icj)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bzju, -2, 163, -2).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.bzjt, -1, 408, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bzjs))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bzju, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bzjt, -2, -1, -2).addComponent(this.bzjs)).addContainerGap(-1, Short.MAX_VALUE)));
        this.bzjv.setText("Enable EnvironmentSystem");
        this.bzjv.addActionListener(new pbr(this));
        GroupLayout groupLayout2 = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bzjv).addContainerGap(380, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.bzjv).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwcg, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.bwcf, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwcg, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    public void afl(ActionEvent actionEvent) {
        this.twd();
    }

    public void afm(ActionEvent actionEvent) {
        this.twe();
    }

    public void afn(ActionEvent actionEvent) {
        this.twc();
    }

    private void tes() {
        if (SFDarkfallConfig.bplk) {
            this.bzjv.setEnabled(false);
        }
        this.bzju.setModel(new DefaultComboBoxModel<SFEnvironmentControllerDialog$CycleTime>(SFEnvironmentControllerDialog$CycleTime.values()));
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void twc() {
        SFEnvironmentControllerDialog$CycleTime sFEnvironmentControllerDialog$CycleTime = (SFEnvironmentControllerDialog$CycleTime)((Object)this.bzju.getSelectedItem());
        if (sFEnvironmentControllerDialog$CycleTime == null) {
            return;
        }
        int n = 10;
        switch (sFEnvironmentControllerDialog$CycleTime.ordinal()) {
            case 0: {
                n = 1440;
                break;
            }
            case 1: {
                n = 288;
                break;
            }
            case 2: {
                n = 48;
                break;
            }
            case 3: {
                n = 24;
                break;
            }
            case 4: {
                n = 4;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        SFDarkfallConfig.bpzt = n;
    }

    private void twd() {
        Object object;
        lqo lqo2;
        nwx nwx2 = null;
        int n = 0;
        try {
            lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/environment/");
            nwx2 = new nwx(lqo2);
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo2 = nwx2.tfa();
        if (lqo2 == null || n != 0) {
            return;
        }
        object = new SFEnvironment();
        String string = "xml-files/object/environment/" + lqo2.getName();
        lty lty2 = new lty();
        lty2.aaa(string, (SFEnvironment)object);
        if (((SFEnvironment)object).evz() == 0) {
            return;
        }
        flr flr2 = (flr)this.bwdk.aac(1805);
        flr2.bfa(net.bpfd);
        flr2.aal(net.bowf);
        flr2.ahqv = object;
        flr2.ahqw = 2.0f;
        this.bwdk.aaa(flr2);
    }

    private void twe() {
        if (SFDarkfallConfig.bplk) {
            return;
        }
        SFDarkfallConfig.bplk = true;
        this.bzjv.setEnabled(false);
        brm brm2 = new brm();
        brm2.setGUID(net.bpfd);
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = brm2;
        this.bwdk.aaa(hfy2);
    }
}

