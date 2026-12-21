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
import spenefett.util.SFGameTime$DayPeriods;
import spenefett.util.SFVector3;

public class egh
extends dqj {
    private jta fjD = null;
    private JCheckBox fjE = null;
    private JTextField fjF = null;
    private JTextField fjG = null;
    private JSpinner fjH = null;
    private JSpinner fjI = null;
    private JTextField fjJ = null;
    private JTextField fjK = null;
    private JTextField fjL = null;
    private JTextField fjM = null;
    private JCheckBox fjN = null;
    private Vector fjO = null;
    private JPanel fjP = null;

    public egh(jta jta2) {
        super(true);
        this.setTitle("Global Event Properties");
        this.setSize(new Dimension(200, 400));
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        this.fjD = jta2;
        jPanel.add(this.aCf());
        if (jta2.bUo() instanceof SFGlobalEventSFX) {
            jPanel.add(this.aCg());
        }
        this.fjP = jPanel;
        this.ezQ.add((Component)this.aCe(), "North");
        this.ezQ.add((Component)this.fjP, "Center");
        this.pack();
        this.setClosable(true);
        this.aCi();
    }

    private JPanel aCe() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        JLabel jLabel = new JLabel(this.fjD.bUm());
        jLabel.setHorizontalTextPosition(4);
        jLabel.setPreferredSize(new Dimension(240, 20));
        jLabel.setSize(new Dimension(240, 20));
        jLabel.setMinimumSize(new Dimension(240, 20));
        jLabel.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        this.fjN = new JCheckBox("Overide");
        this.fjN.setSelected(this.fjD.bUn());
        if (this.fjD.bUm().length() == 0) {
            this.fjN.setEnabled(false);
        }
        this.fjN.addActionListener(new fpx(this));
        JButton jButton = new JButton("Save as template");
        jButton.addActionListener(new fpz(this));
        jPanel.add(new JLabel("Template:"));
        jPanel.add(jLabel);
        jPanel.add(this.fjN);
        jPanel.add(jButton);
        return jPanel;
    }

    private JPanel aCf() {
        SFGlobalEvent sFGlobalEvent = this.fjD.bUo();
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
        this.fjH = jSpinner;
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
        this.fjI = jSpinner2;
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.fjG = new JTextField();
        this.fjG.setSize(new Dimension(120, 20));
        this.fjG.setPreferredSize(new Dimension(120, 20));
        this.fjG.setText(String.valueOf(sFGlobalEvent.getInterval() / 1000L));
        jPanel4.add(new JLabel("Interval(sec):"));
        jPanel4.add(this.fjG);
        jPanel.add(jPanel2);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        this.fjE = new JCheckBox("One Off");
        jPanel.add(this.fjE);
        this.fjE.setSelected(sFGlobalEvent.isOneOff());
        jPanel.add(new JLabel("Allowed Game Times:"));
        this.fjO = new Vector();
        SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray = sFGlobalEvent.getInGameEventTimes();
        for (int i2 = 0; i2 < SFGameTime$DayPeriods.values().length; ++i2) {
            JCheckBox jCheckBox = new JCheckBox(SFGameTime$DayPeriods.values()[i2].toString());
            boolean bl2 = false;
            for (int i3 = 0; i3 < sFGameTime$DayPeriodsArray.length; ++i3) {
                if (sFGameTime$DayPeriodsArray[i3] == null || !sFGameTime$DayPeriodsArray[i3].equals((Object)SFGameTime$DayPeriods.values()[i2])) continue;
                bl2 = true;
                break;
            }
            jCheckBox.setSelected(bl2);
            jPanel.add(jCheckBox);
            this.fjO.add(jCheckBox);
        }
        return jPanel;
    }

    private JPanel aCg() {
        SFGlobalEventSFX sFGlobalEventSFX = (SFGlobalEventSFX)this.fjD.bUo();
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("Global Event SFX Properties "));
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(new JLabel("SFX to Play:"));
        this.fjF = new JTextField();
        this.fjF.setSize(new Dimension(120, 20));
        this.fjF.setPreferredSize(new Dimension(120, 20));
        this.fjF.setText(lut.N(sFGlobalEventSFX.getSpecialEffectType()));
        jPanel2.add(this.fjF);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        this.fjJ = new JTextField();
        this.fjJ.setSize(new Dimension(120, 20));
        this.fjJ.setPreferredSize(new Dimension(120, 20));
        this.fjJ.setText(String.valueOf(sFGlobalEventSFX.getDuration() / 1000L));
        jPanel3.add(new JLabel("Duration(sec):"));
        jPanel3.add(this.fjJ);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.fjK = new JTextField();
        this.fjK.setSize(new Dimension(120, 20));
        this.fjK.setPreferredSize(new Dimension(120, 20));
        this.fjK.setText(String.valueOf(sFGlobalEventSFX.getFrequency() / 1000L));
        jPanel4.add(new JLabel("Frequency(sec):"));
        jPanel4.add(this.fjK);
        JPanel jPanel5 = new JPanel(new FlowLayout(0));
        jPanel5.add(new JLabel("Rotation(radians) Yaw:"));
        this.fjL = new JTextField();
        this.fjL.setPreferredSize(new Dimension(100, 20));
        this.fjL.setSize(new Dimension(100, 20));
        jPanel5.add(this.fjL);
        jPanel5.add(new JLabel("Pitch:"));
        this.fjM = new JTextField();
        this.fjM.setPreferredSize(new Dimension(100, 20));
        this.fjM.setSize(new Dimension(100, 20));
        jPanel5.add(this.fjM);
        SFVector3 sFVector3 = sFGlobalEventSFX.getRotation().bPb();
        String string = String.valueOf(sFVector3.x);
        this.fjL.setText(string);
        this.fjM.setText(String.valueOf(sFVector3.y));
        jPanel.add(jPanel2);
        jPanel.add(jPanel5);
        jPanel.add(jPanel3);
        jPanel.add(jPanel4);
        return jPanel;
    }

    @Override
    public void qx() {
        SFGlobalEvent sFGlobalEvent = this.fjD.bUo();
        this.fjD.nm(this.fjN.isSelected());
        Date date = (Date)this.fjH.getValue();
        sFGlobalEvent.setStartingDate(date.getTime());
        Date date2 = (Date)this.fjI.getValue();
        sFGlobalEvent.setEndingDate(date2.getTime());
        sFGlobalEvent.setInterval(Long.valueOf(this.fjG.getText()) * 1000L);
        sFGlobalEvent.setIsOneOff(this.fjE.isSelected());
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < this.fjO.size(); ++i2) {
            if (!((JCheckBox)this.fjO.get(i2)).isSelected()) continue;
            arrayList.add(SFGameTime$DayPeriods.Values.get(i2));
        }
        SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray = new SFGameTime$DayPeriods[arrayList.size()];
        arrayList.toArray(sFGameTime$DayPeriodsArray);
        sFGlobalEvent.setInGameEventTimes(sFGameTime$DayPeriodsArray);
        if (sFGlobalEvent instanceof SFGlobalEventSFX) {
            SFGlobalEventSFX sFGlobalEventSFX = (SFGlobalEventSFX)sFGlobalEvent;
            int n2 = lut.Q(this.fjF.getText());
            if (n2 != -1) {
                sFGlobalEventSFX.setSpecialEffectType(n2);
            }
            sFGlobalEventSFX.setDuration(Long.valueOf(this.fjJ.getText()) * 1000L);
            sFGlobalEventSFX.setFrequency(Long.valueOf(this.fjK.getText()) * 1000L);
            SFVector3 sFVector3 = sFGlobalEventSFX.getRotation().bPb();
            sFVector3.x = Float.valueOf(this.fjL.getText()).floatValue();
            sFVector3.y = Float.valueOf(this.fjM.getText()).floatValue();
            jei jei2 = new jei();
            jei2.cw(sFVector3);
            sFGlobalEventSFX.setRotation(jei2);
        }
    }

    private void aCh() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/globalevent/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        object = krn2.lR();
        this.qx();
        this.fjD.am((jtz)object);
    }

    private void aCi() {
        if (this.fjP != null && this.fjN != null) {
            this.a(this.fjP, this.fjN.isSelected());
        }
    }

    private void a(JComponent jComponent, boolean bl2) {
        jComponent.setEnabled(bl2);
        for (Component component : jComponent.getComponents()) {
            if (!(component instanceof JComponent)) continue;
            this.a((JComponent)component, bl2);
        }
    }

    static /* synthetic */ void a(egh egh2) {
        egh2.aCi();
    }

    static /* synthetic */ void b(egh egh2) {
        egh2.aCh();
    }
}

