// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.filechooser.FileFilter;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.city.SFCityConverter$CityRace;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;

public class fsd
extends JInternalFrame {
    private JButton gQB;
    private JTextField gQC;
    private JTextField gQD;
    private JTextField gQE;
    private JTextField gQF;
    private JTextField gQG;
    private JButton gQH;
    private JButton gQI;
    private JTextField gQJ;
    private JComboBox dWt;
    private JTextField gQK;
    private JTextField gQL;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JLabel cGA;
    private JLabel cGB;
    private JLabel dLA;
    private JLabel dLB;
    private JLabel dLC;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JScrollPane tZ;
    private JTextArea gQM;
    private SFGUID gQN = null;
    private alr gQO = null;

    public fsd() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.ajJ = new JLabel();
        this.gQD = new JTextField();
        this.gQC = new JTextField();
        this.gQF = new JTextField();
        this.ajK = new JLabel();
        this.gQE = new JTextField();
        this.gQI = new JButton();
        this.cGA = new JLabel();
        this.gQK = new JTextField();
        this.gQB = new JButton();
        this.cGB = new JLabel();
        this.gQJ = new JTextField();
        this.dLA = new JLabel();
        this.gQL = new JTextField();
        this.dLB = new JLabel();
        this.gQG = new JTextField();
        this.dLC = new JLabel();
        this.dWt = new JComboBox();
        this.tW = new JPanel();
        this.gQH = new JButton();
        this.tX = new JPanel();
        this.tZ = new JScrollPane();
        this.gQM = new JTextArea();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("City Converter");
        this.tV.setBorder(BorderFactory.createTitledBorder("Details.."));
        this.dv.setText("City OS:");
        this.Nx.setText("City name:");
        this.ajJ.setText("City Radius:");
        this.gQD.setEditable(false);
        this.gQF.setEditable(false);
        this.gQF.setText("100");
        this.ajK.setText("Position:");
        this.gQE.setEditable(false);
        this.gQI.setText("Get Seleted ObjectSpace");
        this.gQI.addActionListener(new gch(this));
        this.cGA.setText("Strategic Value:");
        this.gQK.setText("0");
        this.gQB.setText("Calc Powercost value");
        this.gQB.addActionListener(new gcg(this));
        this.cGB.setText("PowerCost Value: ");
        this.gQJ.setEditable(false);
        this.dLA.setText("TOTAL VALUE:");
        this.gQL.setEditable(false);
        this.dLB.setText("City Type:");
        this.gQG.setEditable(false);
        this.gQG.setText("none");
        this.dLC.setText("City Race Type:");
        this.dWt.setModel(new DefaultComboBoxModel<String>(new String[]{"Select..", "Alfar", "Dwarf", "Human", "Mahirim", "Mirdain", "Ork"}));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.dLC).add(2, (Component)this.cGB).add(2, (Component)this.cGA).add(2, (Component)this.ajK).add(2, (Component)this.ajJ).add(2, (Component)this.Nx).add(2, (Component)this.dv)).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add(4, 4, 4).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.gQK, -1, 254, Short.MAX_VALUE).add((Component)this.gQE, -1, 254, Short.MAX_VALUE).add((Component)this.gQF, -1, 254, Short.MAX_VALUE).add((Component)this.gQC, -1, 254, Short.MAX_VALUE).add((Component)this.gQD, -1, 254, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.gQI).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dLB).addPreferredGap(0).add((Component)this.gQG)))).add((GroupLayout.Group)groupLayout.createSequentialGroup().addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.gQJ, -1, 109, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.gQB).addPreferredGap(0).add((Component)this.dLA).addPreferredGap(0).add((Component)this.gQL, -2, 85, -2)).add((Component)this.dWt, -2, 156, -2)))).add(189, 189, 189)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.gQD, -2, -1, -2).add((Component)this.gQI)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.gQC, -2, -1, -2).add((Component)this.dLB).add((Component)this.gQG, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.ajJ).add((Component)this.gQF, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajK).add((Component)this.gQE, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cGA).add((Component)this.gQK, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cGB).add((Component)this.gQJ, -2, -1, -2).add((Component)this.gQB).add((Component)this.dLA).add((Component)this.gQL, -2, -1, -2)).addPreferredGap(1).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dLC).add((Component)this.dWt, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.tW.setBorder(BorderFactory.createTitledBorder("Actions"));
        this.gQH.setText("Convert To City File");
        this.gQH.addActionListener(new gci(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.gQH).addContainerGap(567, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.gQH).addContainerGap(-1, Short.MAX_VALUE)));
        this.tX.setBorder(BorderFactory.createTitledBorder("Log.."));
        this.gQM.setColumns(20);
        this.gQM.setRows(5);
        this.tZ.setViewportView(this.gQM);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.tZ, -1, 704, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.tZ, -1, 213, Short.MAX_VALUE));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add(1, (Component)this.tV, -1, -1, Short.MAX_VALUE).add(1, (Component)this.tX, -1, -1, Short.MAX_VALUE).add(1, (Component)this.tW, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((Component)this.tX, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void bS(ActionEvent actionEvent) {
        this.aWb();
    }

    private void bT(ActionEvent actionEvent) {
        this.aVZ();
    }

    private void bU(ActionEvent actionEvent) {
        this.aVY();
    }

    private void it() {
        this.dWt.setModel(new DefaultComboBoxModel<SFCityConverter$CityRace>(SFCityConverter$CityRace.values()));
    }

    private void aVY() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/objectspace/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            krn2.setDialogType(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object == null || n2 != 0) {
            return;
        }
        String string = ((File)object).getAbsolutePath().toLowerCase().replace('/', '\\');
        String string2 = hip.igT + "xml-files/objectspace/";
        if (!string.startsWith(string2 = string2.toLowerCase().replace('/', '\\'))) {
            JOptionPane.showMessageDialog(this, "SFFile must be in Objectspace directory!");
            return;
        }
        string = string.substring(string2.length(), string.length());
        this.gQD.setText(string);
    }

    private void aVZ() {
        this.gQO = null;
        if (this.gQC.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "City needs a name to be converted!");
            return;
        }
        if (this.gQD.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "City needs an ObjectSpace to be converted from!");
            return;
        }
        SFCityConverter$CityRace sFCityConverter$CityRace = (SFCityConverter$CityRace)((Object)this.dWt.getSelectedItem());
        if (sFCityConverter$CityRace == null || sFCityConverter$CityRace == SFCityConverter$CityRace.UNKNOWN) {
            JOptionPane.showMessageDialog(this, "Select Race for City!");
            return;
        }
        jtz jtz2 = new jtz(hip.igT + "xml-files/objectspace/" + this.gQD.getText());
        ktd ktd2 = new ktd();
        Map map2 = ktd2.f(jtz2, true);
        ArrayList arrayList = new ArrayList(map2.values());
        rs rs2 = new rs();
        this.gQO = rs2.a(arrayList, sFCityConverter$CityRace);
        this.gQM.setText(rs2.mK());
        this.gQM.revalidate();
        if (this.gQO == null) {
            return;
        }
        this.gQG.setText(SFCityType.Values[this.gQO.pf()].name());
        this.gQJ.setText(Float.toString(rs2.mL()));
        this.gQF.setText(Float.toString(this.gQO.zn()));
        int n2 = 0;
        try {
            n2 = Integer.parseInt(this.gQK.getText());
        }
        catch (NumberFormatException numberFormatException) {
            JOptionPane.showMessageDialog(this, "Stratigic value must be an interger number! Not saving");
            return;
        }
        int n3 = (int)rs2.mL() + n2;
        this.gQO.ct(n3);
        this.gQL.setText(Integer.toString(n3));
        this.aWa();
    }

    private void aWa() {
        if (this.gQO == null) {
            JOptionPane.showMessageDialog(this, "No city converted in memory. Convert a city first!");
            return;
        }
        this.gQO.bp(this.gQC.getText());
        String string = this.gQO.pe() + ".xml";
        ipx ipx2 = new ipx();
        ipx2.of(string);
        nz nz2 = new nz();
        nz2.a(string, this.gQO);
        String string2 = "City saved as [" + string + "]";
        JOptionPane.showMessageDialog(this, string2);
        this.gQM.setText(this.gQM.getText() + "\n" + string2);
    }

    private void aWb() {
        if (this.gQO == null) {
            JOptionPane.showMessageDialog(this, "No city converted in memory. Convert a city first!");
            return;
        }
        float f2 = Float.parseFloat(this.gQJ.getText());
        int n2 = 0;
        try {
            n2 = Integer.parseInt(this.gQK.getText());
        }
        catch (NumberFormatException numberFormatException) {
            JOptionPane.showMessageDialog(this, "Stratigic value must be an interger number! Not saving");
            return;
        }
        int n3 = (int)f2 + n2;
        this.gQO.ct(n3);
        this.gQL.setText(Integer.toString(n3));
        this.aWa();
    }

    static /* synthetic */ void a(fsd fsd2, ActionEvent actionEvent) {
        fsd2.bU(actionEvent);
    }

    static /* synthetic */ void b(fsd fsd2, ActionEvent actionEvent) {
        fsd2.bS(actionEvent);
    }

    static /* synthetic */ void c(fsd fsd2, ActionEvent actionEvent) {
        fsd2.bT(actionEvent);
    }
}

