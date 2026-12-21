// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;

public class fox
extends JPanel {
    private JCheckBox gkM;
    private JTextField gkN;
    private JComboBox gkO;
    private JTextField gkP;
    private JButton avr;
    private JTextField gkQ;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private ch gkR;

    public fox() {
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.gkN = new JTextField();
        this.avr = new JButton();
        this.tW = new JPanel();
        this.dv = new JLabel();
        this.gkO = new JComboBox();
        this.Nx = new JLabel();
        this.gkQ = new JTextField();
        this.gkM = new JCheckBox();
        this.tX = new JPanel();
        this.ajJ = new JLabel();
        this.gkP = new JTextField();
        this.tV.setBorder(BorderFactory.createTitledBorder("File"));
        this.avr.setText("...");
        this.avr.addActionListener(new iru(this));
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap().addComponent(this.gkN, -1, 312, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.avr).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.gkN, -2, -1, -2).addComponent(this.avr)).addContainerGap(8, Short.MAX_VALUE)));
        this.tW.setBorder(BorderFactory.createTitledBorder("Time"));
        this.dv.setText("Hours:");
        this.gkO.setModel(new DefaultComboBoxModel<String>(new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"}));
        this.Nx.setText("Minutes:");
        this.gkQ.setText("00");
        GroupLayout groupLayout2 = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.gkO, -2, -1, -2).addGap(18, 18, 18).addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.gkQ, -2, 31, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.gkO, -2, -1, -2).addComponent(this.Nx).addComponent(this.gkQ, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.tX.setBorder(BorderFactory.createTitledBorder("Fade-in time"));
        this.ajJ.setText("Minutes:");
        this.gkP.setText("60");
        GroupLayout groupLayout3 = new GroupLayout(this.tX);
        this.tX.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.ajJ).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.gkP, -2, 35, -2).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.gkP, -2, -1, -2).addComponent(this.ajJ)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this);
        this.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.gkM).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tW, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tX, -2, -1, -2).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.gkM).addComponent(this.tW, -1, -1, Short.MAX_VALUE).addComponent(this.tX, -1, -1, Short.MAX_VALUE).addComponent(this.tV, 0, 58, Short.MAX_VALUE)).addContainerGap(-1, Short.MAX_VALUE)));
    }

    private void q(ActionEvent actionEvent) {
        this.aSl();
    }

    public void a(ch ch2) {
        this.gkR = ch2;
        this.gkN.setText(this.gkR.Filename);
        int n2 = this.gkR.dr;
        assert (n2 < 1440);
        int n3 = this.gkR.dr / 60;
        int n4 = this.gkR.dr % 60;
        String string = Integer.toString(n3);
        if (n3 < 10) {
            string = "0" + string;
        }
        this.gkO.setSelectedItem(string);
        this.gkQ.setText(Integer.toString(n4));
        this.gkP.setText(Integer.toString(this.gkR.ds));
    }

    public boolean aSk() {
        int n2 = -1;
        try {
            n2 = Integer.parseInt(this.gkQ.getText());
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
        int n3 = -1;
        try {
            n3 = Integer.parseInt((String)this.gkO.getSelectedItem());
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
        int n4 = -1;
        try {
            n4 = Integer.parseInt(this.gkP.getText());
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
        if (n2 == -1 || n3 == -1 || n4 == -1) {
            return false;
        }
        this.gkR.dr = n2 = n3 * 60 + n2;
        this.gkR.ds = n4;
        return true;
    }

    private void aSl() {
        jtz jtz2;
        krn krn2 = null;
        int n2 = 0;
        try {
            jtz2 = new jtz(hip.igT + "xml-files/objectspace/environment/");
            krn2 = new krn(jtz2);
            fez fez2 = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter(fez2);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showDialog(this, "Choose File");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz2 = krn2.lR();
        if (jtz2 == null || n2 != 0) {
            return;
        }
        this.gkR.Filename = jtz2.getName();
        this.gkN.setText(this.gkR.Filename);
    }

    public String ms() {
        return this.gkR.Filename;
    }

    public boolean aSm() {
        return this.gkM.isSelected();
    }

    static /* synthetic */ void a(fox fox2, ActionEvent actionEvent) {
        fox2.q(actionEvent);
    }
}

