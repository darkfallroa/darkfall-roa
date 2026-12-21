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

public class jma
extends JInternalFrame
implements cba {
    private JButton jKo;
    private JTextField hgF;
    private JButton cBw;
    private JButton jKp;
    private JTextField jKq;
    private JLabel dv;
    private JLabel Nx;
    private JPanel tV;
    private frh fx;
    private rq nb = new rq();

    public jma() {
        this.hf();
    }

    private void hf() {
        this.tV = new JPanel();
        this.jKq = new JTextField();
        this.jKp = new JButton();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.hgF = new JTextField();
        this.jKo = new JButton();
        this.cBw = new JButton();
        this.setClosable(true);
        this.setTitle("Quest Target Tool");
        this.jKq.setEditable(false);
        this.jKp.setText("..");
        this.jKp.setToolTipText("Choose the source file");
        this.jKp.addActionListener(new jpa(this));
        this.dv.setText("Source File:");
        this.Nx.setText("ResourceType:");
        this.jKo.setText("..");
        this.jKo.setToolTipText("Choose Resource Type");
        this.jKo.addActionListener(new jpb(this));
        this.cBw.setText("Save As..");
        this.cBw.setToolTipText("Save as new Quest Target file");
        this.cBw.addActionListener(new joz(this));
        GroupLayout groupLayout = new GroupLayout(this.tV);
        this.tV.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.dv).addComponent(this.Nx).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.hgF, GroupLayout.Alignment.LEADING).addComponent(this.jKq, GroupLayout.Alignment.LEADING, -1, 332, Short.MAX_VALUE)).addGap(18, 18, 18).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jKo).addComponent(this.jKp)))).addContainerGap(-1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap(322, Short.MAX_VALUE).addComponent(this.cBw).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jKq, -2, -1, -2).addComponent(this.jKp)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.hgF, -2, -1, -2).addComponent(this.jKo)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE).addComponent(this.cBw).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.tV, -2, -1, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    private void cG(ActionEvent actionEvent) {
        this.afR();
    }

    private void cH(ActionEvent actionEvent) {
        this.bSs();
    }

    private void cI(ActionEvent actionEvent) {
        this.bSr();
    }

    private void afR() {
        Object object;
        jtz jtz2 = new jtz(this.jKq.getText());
        String string = this.hgF.getText();
        if (!jtz2.exists()) {
            JOptionPane.showMessageDialog(this, "Source file does not exist: " + jtz2.getAbsolutePath(), "Source file not found", 0);
            return;
        }
        if (!hsj.bvJ().contains(string)) {
            JOptionPane.showMessageDialog(this, "Resource does not exist: " + jtz2.getAbsolutePath(), "Resource  name invalid", 0);
            return;
        }
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/questtarget/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            krn2.setApproveButtonText("Save Quest target");
            krn2.setSelectedFile(new jtz(jtz2.getName()));
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object == null || n2 != 0) {
            return;
        }
        dkh.c(0, this.getClass().getSimpleName(), "saveFile() : SaveFile = " + object);
        kqo.c((jtz)object, jtz2);
        this.nb.b((jtz)object, string);
        jtz jtz3 = new jtz(hip.igT + "xml/prop/all/quest_targets/" + ((File)object).getName());
        kqo.c(jtz3, (jtz)object);
        dkh.c(0, this.getClass().getSimpleName(), "saveFile() : DONE. SaveFile = " + object + ", ResourceName = " + string);
        JOptionPane.showMessageDialog(this, "New File saved. Remember to add & commit file:" + ((File)object).getAbsolutePath(), "New quest target created", 1);
    }

    private void bSr() {
        hok hok2 = new hok((Frame)this.fx, false, this);
        hok2.dq(true);
        hok2.setLocationRelativeTo(this);
        hok2.setVisible(true);
    }

    private void bSs() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object == null || n2 != 0) {
            dkh.c(0, this.getClass().getSimpleName(), "chooseSourceFile() : No File Selected.");
            return;
        }
        String string = this.nb.p((jtz)object).toLowerCase();
        if (string == null) {
            JOptionPane.showMessageDialog(this, "Collision file is NULL. Choose another object.", "Error in Source File", 0);
            return;
        }
        this.jKq.setText(((File)object).getAbsolutePath());
    }

    @Override
    public void aT(String string) {
        this.hgF.setText(string);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(jma jma2, ActionEvent actionEvent) {
        jma2.cH(actionEvent);
    }

    static /* synthetic */ void b(jma jma2, ActionEvent actionEvent) {
        jma2.cI(actionEvent);
    }

    static /* synthetic */ void c(jma jma2, ActionEvent actionEvent) {
        jma2.cG(actionEvent);
    }
}

