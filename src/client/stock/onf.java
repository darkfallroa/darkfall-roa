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
import spenefett.gamelogic.framework.object.city.SFCityConverter;
import spenefett.gamelogic.framework.object.city.SFCityConverter$CityRace;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class onf
extends JInternalFrame {
    private JButton bxra;
    private JTextField bxrb;
    private JTextField bxrc;
    private JTextField bxrd;
    private JTextField bxre;
    private JTextField bxrf;
    private JButton bxrg;
    private JButton bxrh;
    private JTextField bxri;
    private JComboBox bxrj;
    private JTextField bxrk;
    private JTextField bxrl;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JLabel bphl;
    private JLabel bphm;
    private JLabel bxrm;
    private JLabel bxrn;
    private JLabel bxro;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JScrollPane hzy;
    private JTextArea bxrp;
    private SFGUID bxrq = null;
    private bml bxrr = null;

    public onf() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bwce = new JLabel();
        this.bxrc = new JTextField();
        this.bxrb = new JTextField();
        this.bxre = new JTextField();
        this.hzx = new JLabel();
        this.bxrd = new JTextField();
        this.bxrh = new JButton();
        this.bphl = new JLabel();
        this.bxrk = new JTextField();
        this.bxra = new JButton();
        this.bphm = new JLabel();
        this.bxri = new JTextField();
        this.bxrm = new JLabel();
        this.bxrl = new JTextField();
        this.bxrn = new JLabel();
        this.bxrf = new JTextField();
        this.bxro = new JLabel();
        this.bxrj = new JComboBox();
        this.bwcg = new JPanel();
        this.bxrg = new JButton();
        this.bwih = new JPanel();
        this.hzy = new JScrollPane();
        this.bxrp = new JTextArea();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("City Converter");
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Details.."));
        this.icj.setText("City OS:");
        this.ick.setText("City name:");
        this.bwce.setText("City Radius:");
        this.bxrc.setEditable(false);
        this.bxre.setEditable(false);
        this.bxre.setText("100");
        this.hzx.setText("Position:");
        this.bxrd.setEditable(false);
        this.bxrh.setText("Get Seleted ObjectSpace");
        this.bxrh.addActionListener(new ong(this));
        this.bphl.setText("Strategic Value:");
        this.bxrk.setText("0");
        this.bxra.setText("Calc Powercost value");
        this.bxra.addActionListener(new onh(this));
        this.bphm.setText("PowerCost Value: ");
        this.bxri.setEditable(false);
        this.bxrm.setText("TOTAL VALUE:");
        this.bxrl.setEditable(false);
        this.bxrn.setText("City Type:");
        this.bxrf.setEditable(false);
        this.bxrf.setText("none");
        this.bxro.setText("City Race Type:");
        this.bxrj.setModel(new DefaultComboBoxModel<String>(new String[]{"Select..", "Alfar", "Dwarf", "Human", "Mahirim", "Mirdain", "Ork"}));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.bxro).add(2, (Component)this.bphm).add(2, (Component)this.bphl).add(2, (Component)this.hzx).add(2, (Component)this.bwce).add(2, (Component)this.ick).add(2, (Component)this.icj)).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add(4, 4, 4).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxrk, -1, 254, Short.MAX_VALUE).add((Component)this.bxrd, -1, 254, Short.MAX_VALUE).add((Component)this.bxre, -1, 254, Short.MAX_VALUE).add((Component)this.bxrb, -1, 254, Short.MAX_VALUE).add((Component)this.bxrc, -1, 254, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1, false).add((Component)this.bxrh).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxrn).addPreferredGap(0).add((Component)this.bxrf)))).add((GroupLayout.Group)groupLayout.createSequentialGroup().addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxri, -1, 109, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bxra).addPreferredGap(0).add((Component)this.bxrm).addPreferredGap(0).add((Component)this.bxrl, -2, 85, -2)).add((Component)this.bxrj, -2, 156, -2)))).add(189, 189, 189)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxrc, -2, -1, -2).add((Component)this.bxrh)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.bxrb, -2, -1, -2).add((Component)this.bxrn).add((Component)this.bxrf, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.bwce).add((Component)this.bxre, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.hzx).add((Component)this.bxrd, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bphl).add((Component)this.bxrk, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bphm).add((Component)this.bxri, -2, -1, -2).add((Component)this.bxra).add((Component)this.bxrm).add((Component)this.bxrl, -2, -1, -2)).addPreferredGap(1).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bxro).add((Component)this.bxrj, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Actions"));
        this.bxrg.setText("Convert To City File");
        this.bxrg.addActionListener(new oni(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bxrg).addContainerGap(567, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bxrg).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Log.."));
        this.bxrp.setColumns(20);
        this.bxrp.setRows(5);
        this.hzy.setViewportView(this.bxrp);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.hzy, -1, 704, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.hzy, -1, 213, Short.MAX_VALUE));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add(1, (Component)this.bwcf, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bwih, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bwcg, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addPreferredGap(0).add((Component)this.bwcg, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((Component)this.bwih, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    void ado(ActionEvent actionEvent) {
        this.tnr();
    }

    void adp(ActionEvent actionEvent) {
        this.tnp();
    }

    void adq(ActionEvent actionEvent) {
        this.tno();
    }

    private void tes() {
        this.bxrj.setModel(new DefaultComboBoxModel<SFCityConverter$CityRace>(SFCityConverter$CityRace.values()));
    }

    private void tno() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/objectspace/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            nwx2.setDialogType(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object == null || n != 0) {
            return;
        }
        String string = ((File)object).getAbsolutePath().toLowerCase().replace('/', '\\');
        Object object2 = SFDarkfallConfig.bprh + "xml-files/objectspace/";
        if (!string.startsWith((String)(object2 = ((String)object2).toLowerCase().replace('/', '\\')))) {
            JOptionPane.showMessageDialog(this, "SFFile must be in Objectspace directory!");
            return;
        }
        string = string.substring(((String)object2).length(), string.length());
        this.bxrc.setText(string);
    }

    private void tnp() {
        this.bxrr = null;
        if (this.bxrb.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "City needs a name to be converted!");
            return;
        }
        if (this.bxrc.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "City needs an ObjectSpace to be converted from!");
            return;
        }
        SFCityConverter$CityRace sFCityConverter$CityRace = (SFCityConverter$CityRace)((Object)this.bxrj.getSelectedItem());
        if (sFCityConverter$CityRace == null || sFCityConverter$CityRace == SFCityConverter$CityRace.UNKNOWN) {
            JOptionPane.showMessageDialog(this, "Select Race for City!");
            return;
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/" + this.bxrc.getText());
        luo luo2 = new luo();
        Map map2 = luo2.aac(lqo2, true);
        ArrayList arrayList = new ArrayList(map2.values());
        SFCityConverter sFCityConverter = new SFCityConverter();
        this.bxrr = sFCityConverter.aaa(arrayList, sFCityConverter$CityRace);
        this.bxrp.setText(sFCityConverter.dxl());
        this.bxrp.revalidate();
        if (this.bxrr == null) {
            return;
        }
        this.bxrf.setText(SFCityType.Values[this.bxrr.dzz()].name());
        this.bxri.setText(Float.toString(sFCityConverter.dxm()));
        this.bxre.setText(Float.toString(this.bxrr.dxb()));
        int n = 0;
        try {
            n = Integer.parseInt(this.bxrk.getText());
        }
        catch (NumberFormatException numberFormatException) {
            JOptionPane.showMessageDialog(this, "Stratigic value must be an interger number! Not saving");
            return;
        }
        int n2 = (int)sFCityConverter.dxm() + n;
        this.bxrr.atu(n2);
        this.bxrl.setText(Integer.toString(n2));
        this.tnq();
    }

    private void tnq() {
        if (this.bxrr == null) {
            JOptionPane.showMessageDialog(this, "No city converted in memory. Convert a city first!");
            return;
        }
        this.bxrr.aev(this.bxrb.getText());
        String string = this.bxrr.dxa() + ".xml";
        lvr lvr2 = new lvr();
        lvr2.bjj(string);
        lvs lvs2 = new lvs();
        lvs2.aaa(string, this.bxrr);
        String string2 = "City saved as [" + string + "]";
        JOptionPane.showMessageDialog(this, string2);
        this.bxrp.setText(this.bxrp.getText() + "\n" + string2);
    }

    private void tnr() {
        if (this.bxrr == null) {
            JOptionPane.showMessageDialog(this, "No city converted in memory. Convert a city first!");
            return;
        }
        float f = Float.parseFloat(this.bxri.getText());
        int n = 0;
        try {
            n = Integer.parseInt(this.bxrk.getText());
        }
        catch (NumberFormatException numberFormatException) {
            JOptionPane.showMessageDialog(this, "Stratigic value must be an interger number! Not saving");
            return;
        }
        int n2 = (int)f + n;
        this.bxrr.atu(n2);
        this.bxrl.setText(Integer.toString(n2));
        this.tnq();
    }
}

