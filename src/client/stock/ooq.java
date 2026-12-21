// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.filechooser.FileFilter;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.event.SFGlobalEventSFX;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime$DayPeriods;
import spenefett.util.SFVector3;

public class ooq
extends nzd {
    private dwo bxwj = null;
    private JCheckBox bxwk = null;
    private JTextField bxwl = null;
    private JTextField bxwm = null;
    private JSpinner bxwn = null;
    private JSpinner bxwo = null;
    private JTextField bxwp = null;
    private JTextField bxwq = null;
    private JTextField bxwr = null;
    private JTextField bxws = null;
    private JCheckBox bxwt = null;
    private Vector bxwu = null;
    private JPanel bxwv = null;

    public ooq(dwo dwo2) {
        super(true);
        this.setTitle("Global Event Properties");
        this.setSize(new Dimension(200, 400));
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        this.bxwj = dwo2;
        jPanel.add(this.tou());
        if (dwo2.jyj() instanceof SFGlobalEventSFX) {
            jPanel.add(this.tov());
        }
        this.bxwv = jPanel;
        this.bwhv.add((Component)this.tot(), "North");
        this.bwhv.add((Component)this.bxwv, "Center");
        this.pack();
        this.setClosable(true);
        this.tox();
    }

    private JPanel tot() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        JLabel jLabel = new JLabel(this.bxwj.jyh());
        jLabel.setHorizontalTextPosition(4);
        jLabel.setPreferredSize(new Dimension(240, 20));
        jLabel.setSize(new Dimension(240, 20));
        jLabel.setMinimumSize(new Dimension(240, 20));
        jLabel.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        this.bxwt = new JCheckBox("Overide");
        this.bxwt.setSelected(this.bxwj.jyi());
        if (this.bxwj.jyh().length() == 0) {
            this.bxwt.setEnabled(false);
        }
        this.bxwt.addActionListener(new oor(this));
        JButton jButton = new JButton("Save as template");
        jButton.addActionListener(new oos(this));
        jPanel.add(new JLabel("Template:"));
        jPanel.add(jLabel);
        jPanel.add(this.bxwt);
        jPanel.add(jButton);
        return jPanel;
    }

    private JPanel tou() {
        SFGlobalEvent sFGlobalEvent = this.bxwj.jyj();
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Global Event Properties "));
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        Date date = null;
        date = sFGlobalEvent.getStartingDate() > 0L ? new Date(sFGlobalEvent.getStartingDate()) : new Date();
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JSpinner jSpinner = new JSpinner();
        jSpinner.setModel(new SpinnerDateModel());
        jSpinner.setValue(date);
        jSpinner.setPreferredSize(new Dimension(120, 20));
        jSpinner.setMinimumSize(new Dimension(120, 20));
        jSpinner.setSize(new Dimension(120, 20));
        jPanel2.add(new JLabel("Start Time"));
        jPanel2.add(jSpinner);
        this.bxwn = jSpinner;
        Date date2 = null;
        date2 = sFGlobalEvent.getEndingDate() > 0L ? new Date(sFGlobalEvent.getEndingDate()) : new Date();
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        JSpinner jSpinner2 = new JSpinner();
        jSpinner2.setModel(new SpinnerDateModel());
        jSpinner2.setValue(date2);
        jSpinner2.setPreferredSize(new Dimension(120, 20));
        jSpinner2.setMinimumSize(new Dimension(120, 20));
        jSpinner2.setSize(new Dimension(120, 20));
        jPanel3.add(new JLabel("End Time"));
        jPanel3.add(jSpinner2);
        this.bxwo = jSpinner2;
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.bxwm = new JTextField();
        this.bxwm.setSize(new Dimension(120, 20));
        this.bxwm.setPreferredSize(new Dimension(120, 20));
        this.bxwm.setText(String.valueOf(sFGlobalEvent.getInterval() / 1000L));
        jPanel4.add(new JLabel("Interval(sec):"));
        jPanel4.add(this.bxwm);
        jPanel.add(jPanel2);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        this.bxwk = new JCheckBox("One Off");
        jPanel.add(this.bxwk);
        this.bxwk.setSelected(sFGlobalEvent.isOneOff());
        jPanel.add(new JLabel("Allowed Game Times:"));
        this.bxwu = new Vector();
        SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray = sFGlobalEvent.getInGameEventTimes();
        for (int i = 0; i < SFGameTime$DayPeriods.values().length; ++i) {
            JCheckBox jCheckBox = new JCheckBox(SFGameTime$DayPeriods.values()[i].toString());
            boolean bl = false;
            for (int j = 0; j < sFGameTime$DayPeriodsArray.length; ++j) {
                if (sFGameTime$DayPeriodsArray[j] == null || !sFGameTime$DayPeriodsArray[j].equals((Object)SFGameTime$DayPeriods.values()[i])) continue;
                bl = true;
                break;
            }
            jCheckBox.setSelected(bl);
            jPanel.add(jCheckBox);
            this.bxwu.add(jCheckBox);
        }
        return jPanel;
    }

    private JPanel tov() {
        SFGlobalEventSFX sFGlobalEventSFX = (SFGlobalEventSFX)this.bxwj.jyj();
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Global Event SFX Properties "));
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("SFX to Play:"));
        this.bxwl = new JTextField();
        this.bxwl.setSize(new Dimension(120, 20));
        this.bxwl.setPreferredSize(new Dimension(120, 20));
        this.bxwl.setText(SFSpecialEffectConstants.cch(sFGlobalEventSFX.getSpecialEffectType()));
        jPanel2.add(this.bxwl);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        this.bxwp = new JTextField();
        this.bxwp.setSize(new Dimension(120, 20));
        this.bxwp.setPreferredSize(new Dimension(120, 20));
        this.bxwp.setText(String.valueOf(sFGlobalEventSFX.getDuration() / 1000L));
        jPanel3.add(new JLabel("Duration(sec):"));
        jPanel3.add(this.bxwp);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.bxwq = new JTextField();
        this.bxwq.setSize(new Dimension(120, 20));
        this.bxwq.setPreferredSize(new Dimension(120, 20));
        this.bxwq.setText(String.valueOf(sFGlobalEventSFX.getFrequency() / 1000L));
        jPanel4.add(new JLabel("Frequency(sec):"));
        jPanel4.add(this.bxwq);
        JPanel jPanel5 = new JPanel(new FlowLayout(0));
        jPanel5.add(new JLabel("Rotation(radians) Yaw:"));
        this.bxwr = new JTextField();
        this.bxwr.setPreferredSize(new Dimension(100, 20));
        this.bxwr.setSize(new Dimension(100, 20));
        jPanel5.add(this.bxwr);
        jPanel5.add(new JLabel("Pitch:"));
        this.bxws = new JTextField();
        this.bxws.setPreferredSize(new Dimension(100, 20));
        this.bxws.setSize(new Dimension(100, 20));
        jPanel5.add(this.bxws);
        SFVector3 sFVector3 = sFGlobalEventSFX.getRotation().shq();
        String string = String.valueOf(sFVector3.x);
        this.bxwr.setText(string);
        this.bxws.setText(String.valueOf(sFVector3.y));
        jPanel.add(jPanel2);
        jPanel.add(jPanel5);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        return jPanel;
    }

    @Override
    public void tgg() {
        SFGlobalEvent sFGlobalEvent = this.bxwj.jyj();
        this.bxwj.aud(this.bxwt.isSelected());
        Date date = (Date)this.bxwn.getValue();
        sFGlobalEvent.setStartingDate(date.getTime());
        Date date2 = (Date)this.bxwo.getValue();
        sFGlobalEvent.setEndingDate(date2.getTime());
        sFGlobalEvent.setInterval(Long.valueOf(this.bxwm.getText()) * 1000L);
        sFGlobalEvent.setIsOneOff(this.bxwk.isSelected());
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < this.bxwu.size(); ++i) {
            if (!((JCheckBox)this.bxwu.get(i)).isSelected()) continue;
            arrayList.add((SFGameTime$DayPeriods)((Object)SFGameTime$DayPeriods.Values.get(i)));
        }
        SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray = new SFGameTime$DayPeriods[arrayList.size()];
        arrayList.toArray(sFGameTime$DayPeriodsArray);
        sFGlobalEvent.setInGameEventTimes(sFGameTime$DayPeriodsArray);
        if (sFGlobalEvent instanceof SFGlobalEventSFX) {
            SFGlobalEventSFX sFGlobalEventSFX = (SFGlobalEventSFX)sFGlobalEvent;
            int n = SFSpecialEffectConstants.ago(this.bxwl.getText());
            if (n != -1) {
                sFGlobalEventSFX.setSpecialEffectType(n);
            }
            sFGlobalEventSFX.setDuration(Long.valueOf(this.bxwp.getText()) * 1000L);
            sFGlobalEventSFX.setFrequency(Long.valueOf(this.bxwq.getText()) * 1000L);
            SFVector3 sFVector3 = sFGlobalEventSFX.getRotation().shq();
            sFVector3.x = Float.valueOf(this.bxwr.getText()).floatValue();
            sFVector3.y = Float.valueOf(this.bxws.getText()).floatValue();
            nir nir2 = new nir();
            nir2.akb(sFVector3);
            sFGlobalEventSFX.setRotation(nir2);
        }
    }

    void tow() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/globalevent/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            throw new acr(exception);
        }
        object = nwx2.tfa();
        this.tgg();
        this.bxwj.aab((lqo)object);
    }

    void tox() {
        if (this.bxwv != null && this.bxwt != null) {
            this.aaa(this.bxwv, this.bxwt.isSelected());
        }
    }

    private void aaa(JComponent jComponent, boolean bl) {
        jComponent.setEnabled(bl);
        for (Component component : jComponent.getComponents()) {
            if (!(component instanceof JComponent)) continue;
            this.aaa((JComponent)component, bl);
        }
    }
}

