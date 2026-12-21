// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.io.File;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.filechooser.FileFilter;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class orr
extends JInternalFrame
implements njc {
    private JButton bynn;
    private JTextField byno;
    private JButton bwsk;
    private JButton bynp;
    private JTextField bynq;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private nvt bwdk;
    private lul bynr = new lul();

    public orr() {
        this.cpz();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bynq = new JTextField();
        this.bynp = new JButton();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.byno = new JTextField();
        this.bynn = new JButton();
        this.bwsk = new JButton();
        this.setClosable(true);
        this.setTitle("Quest Target Tool");
        this.bynq.setEditable(false);
        this.bynp.setText("..");
        this.bynp.setToolTipText("Choose the source file");
        this.bynp.addActionListener(new ors(this));
        this.icj.setText("Source File:");
        this.ick.setText("ResourceType:");
        this.bynn.setText("..");
        this.bynn.setToolTipText("Choose Resource Type");
        this.bynn.addActionListener(new ort(this));
        this.bwsk.setText("Save As..");
        this.bwsk.setToolTipText("Save as new Quest Target file");
        this.bwsk.addActionListener(new oru(this));
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.icj).addComponent(this.ick).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.byno, GroupLayout.Alignment.LEADING).addComponent(this.bynq, GroupLayout.Alignment.LEADING, -1, 332, Short.MAX_VALUE)).addGap(18, 18, 18).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bynn).addComponent(this.bynp)))).addContainerGap(-1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap(322, Short.MAX_VALUE).addComponent(this.bwsk).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bynq, -2, -1, -2).addComponent(this.bynp)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.byno, -2, -1, -2).addComponent(this.bynn)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE).addComponent(this.bwsk).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -2, -1, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    void aec(ActionEvent actionEvent) {
        this.tqt();
    }

    void aed(ActionEvent actionEvent) {
        this.tqv();
    }

    void aee(ActionEvent actionEvent) {
        this.tqu();
    }

    private void tqt() {
        Object object;
        lqo lqo2 = new lqo(this.bynq.getText());
        String string = this.byno.getText();
        if (!lqo2.exists()) {
            JOptionPane.showMessageDialog(this, "Source file does not exist: " + lqo2.getAbsolutePath(), "Source file not found", 0);
            return;
        }
        if (!SFGamelogicInfo.sby().aje(string)) {
            JOptionPane.showMessageDialog(this, "Resource does not exist: " + lqo2.getAbsolutePath(), "Resource  name invalid", 0);
            return;
        }
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/questtarget/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            nwx2.setApproveButtonText("Save Quest target");
            nwx2.setSelectedFile(new lqo(lqo2.getName()));
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object == null || n != 0) {
            return;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "saveFile() : SaveFile = " + String.valueOf(object));
        lqq.aaa((lqo)object, lqo2);
        this.bynr.aaf((lqo)object, string);
        lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml/prop/all/quest_targets/" + ((File)object).getName());
        lqq.aaa(lqo3, (lqo)object);
        nhv.aav(0, this.getClass().getSimpleName(), "saveFile() : DONE. SaveFile = " + String.valueOf(object) + ", ResourceName = " + string);
        JOptionPane.showMessageDialog(this, "New File saved. Remember to add & commit file:" + ((File)object).getAbsolutePath(), "New quest target created", 1);
    }

    private void tqu() {
        osa osa2 = new osa((Frame)this.bwdk, false, this);
        osa2.brj(true);
        osa2.setLocationRelativeTo(this);
        osa2.setVisible(true);
    }

    private void tqv() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object == null || n != 0) {
            nhv.aav(0, this.getClass().getSimpleName(), "chooseSourceFile() : No File Selected.");
            return;
        }
        String string = this.bynr.aav((lqo)object).toLowerCase();
        if (string == null) {
            JOptionPane.showMessageDialog(this, "Collision file is NULL. Choose another object.", "Error in Source File", 0);
            return;
        }
        this.bynq.setText(((File)object).getAbsolutePath());
    }

    @Override
    public void bst(String string) {
        this.byno.setText(string);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

