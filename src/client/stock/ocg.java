// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;
import spenefett.util.SFDarkfallConfig;

public class ocg
extends JDialog {
    private JButton bojf;
    private JButton bwrc;
    private JCheckBox bwrd;
    private JTextField bwre;
    private JButton bwcz;
    private JComboBox bwrf;
    private JCheckBox bwfs;
    private JLabel icj;
    private JLabel bwce;
    private JPanel bwcf;

    public ocg(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bwce = new JLabel();
        this.icj = new JLabel();
        this.bwrd = new JCheckBox();
        this.bwre = new JTextField();
        this.bwrf = new JComboBox();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.bwfs = new JCheckBox();
        this.bwrc = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Add Audio Effect");
        this.bwce.setText("Effect type:");
        this.icj.setText("Effect Name:");
        this.bwrd.setText("Loop");
        this.bwrd.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bwrd.setMargin(new Insets(0, 0, 0, 0));
        this.bwre.setEditable(false);
        this.bwrf.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new och(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new oci(this));
        this.bwfs.setText("New");
        this.bwfs.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bwfs.setMargin(new Insets(0, 0, 0, 0));
        this.bwfs.addActionListener(new ocj(this));
        this.bwrc.setText("Choose existing..");
        this.bwrc.addActionListener(new ock(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.icj).add((Component)this.bwce)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.bwre, -1, 252, Short.MAX_VALUE).add(2, (Component)this.bwrf, 0, 252, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bwrd).add((Component)this.bwfs)).add(8, 8, 8)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0).add((Component)this.bojf).addPreferredGap(0, 151, Short.MAX_VALUE).add((Component)this.bwrc))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwce).add((Component)this.bwrd).add((Component)this.bwrf, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bwre, -2, -1, -2).add((Component)this.bwfs)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf).add((Component)this.bwrc))));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void abb(ActionEvent actionEvent) {
        this.thv();
    }

    void abc(ActionEvent actionEvent) {
        this.bwre.setEditable(this.bwfs.isSelected());
        this.bwrc.setEnabled(!this.bwfs.isSelected());
    }

    void aar(ActionEvent actionEvent) {
        this.bwre.setText("");
        this.dispose();
    }

    void aas(ActionEvent actionEvent) {
        this.tht();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new ocl());
    }

    private void tes() {
        this.bwrf.setModel(new DefaultComboBoxModel<SFSpecialEffectConstants$AudioEffectTypes>(SFSpecialEffectConstants$AudioEffectTypes.values()));
        this.bwrf.setSelectedIndex(0);
    }

    private void tht() {
        File file;
        if (!this.bwfs.isSelected() && !(file = new File(this.bwre.getText())).exists()) {
            JOptionPane.showMessageDialog(this, "New Effect not selected, but file [" + this.bwre.getText() + "] does not exist!", "Error", 0);
            return;
        }
        this.dispose();
    }

    public void bvr(String string) {
        this.bwre.setText(string);
    }

    public String getEffectName() {
        return this.bwre.getText();
    }

    public boolean isLooping() {
        return this.bwrd.isSelected();
    }

    public boolean thu() {
        return this.bwfs.isSelected();
    }

    private void thv() {
        String string = SFDarkfallConfig.bprh + "xml/audio/";
        nwx nwx2 = new nwx(string);
        nwx2.setDragEnabled(false);
        nwx2.setFileSelectionMode(2);
        int n = nwx2.showDialog(this, "Choose Audio XML");
        if (n != 0) {
            return;
        }
        lqo lqo2 = nwx2.tfa();
        if (!lqo2.isFile()) {
            return;
        }
        this.bwre.setText(lqo2.getAbsolutePath());
    }

    public SFSpecialEffectConstants$AudioEffectTypes thw() {
        return (SFSpecialEffectConstants$AudioEffectTypes)((Object)this.bwrf.getSelectedItem());
    }
}

