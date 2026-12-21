// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.filechooser.FileFilter;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFVector3;

public class itw
extends JInternalFrame {
    private JTextField ajF;
    private JTextField ilV;
    private JButton Ns;
    private JButton Nv;
    private JButton ajG;
    private JTextField ajH;
    private JTextField ajI;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JPanel tV;
    private frh fx;
    private SFVector3 ajL;

    public itw() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.ajF = new JTextField();
        this.ilV = new JTextField();
        this.ajG = new JButton();
        this.Nv = new JButton();
        this.ajJ = new JLabel();
        this.ajI = new JTextField();
        this.ajK = new JLabel();
        this.ajH = new JTextField();
        this.Ns = new JButton();
        this.setClosable(true);
        this.setTitle("Add Portal");
        this.dv.setText("Portal file:");
        this.Nx.setText("Portal name:");
        this.ajG.setText("..");
        this.ajG.addActionListener(new eqk(this));
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new eqm(this));
        this.ajJ.setText("Tile Location:");
        this.ajI.setEditable(false);
        this.ajK.setText("ResourceType:");
        this.ajH.setEditable(false);
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new eqh(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.dv).add(2, (Component)this.Nx).add(2, (Component)this.ajJ).add(2, (GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.Nv).add((Component)this.ajK))).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.ajF, -1, 261, Short.MAX_VALUE).add((Component)this.ilV, -1, 261, Short.MAX_VALUE).add((Component)this.ajH, -1, 261, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.ajG).addContainerGap()).add(1, (Component)this.ajI, -2, 46, -2).add((Component)this.Ns))));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.ajG).add((Component)this.ajF, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.ilV, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajK).add((Component)this.ajH, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.ajI, -2, -1, -2)).addPreferredGap(0, 29, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns))));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    private void h(ActionEvent actionEvent) {
        this.tS();
    }

    private void d(ActionEvent actionEvent) {
        this.mU();
    }

    private void c(ActionEvent actionEvent) {
        this.mT();
    }

    private void it() {
        this.ajL = new SFVector3(act.agL);
        o o2 = hip.bX(this.ajL);
        assert (o2 != null);
        String string = hip.i(o2);
        assert (string != null);
        this.ajI.setText(string);
        if (hsj.bwC() == null || hsj.bwC().isEmpty()) {
            oi oi2 = new oi();
            try {
                String string2 = "xml-files/gamelogicinfo/tileinfomap.xml";
                oi2.at(string2);
            }
            catch (iyg iyg2) {
                iyg2.printStackTrace();
            }
        }
        this.ilV.setText((String)hsj.bwC().get(string.toLowerCase()));
    }

    private void tS() {
        Object object;
        String string = hip.igT + "xml/" + "prop/all/portals";
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            n2 = krn2.showDialog(this, "Choose Bindstone");
        }
        catch (Exception exception) {
            dkh.print("FileChooser exception: " + exception);
            return;
        }
        if (n2 != 0) {
            return;
        }
        object = krn2.lR();
        if (object == null) {
            return;
        }
        this.ajF.setText(((File)object).getAbsolutePath());
        rq rq2 = new rq();
        String string2 = rq2.s((jtz)object);
        this.ajH.setText(string2);
        int n3 = hsj.bvJ().getType(string2);
        if (n3 < 0) {
            JOptionPane.showMessageDialog(this, "ResourceType [" + string2 + "] is invalid!", "ResourceType Error", 0);
            return;
        }
    }

    private void mT() {
        assert (this.ajL != null);
        String string = this.ajH.getText().toLowerCase();
        int n2 = hsj.bvJ().getType(string);
        if (n2 < 0) {
            JOptionPane.showMessageDialog(this, "ResourceType [" + string + "] is invalid! Not Adding!", "ResourceType Error", 0);
            return;
        }
        if (!string.contains("portal")) {
            JOptionPane.showMessageDialog(this, "ResourceType [" + string + "] is not a Portal! Not Adding!", "ResourceType Error", 0);
            return;
        }
        String string2 = this.ajF.getText();
        String string3 = this.ilV.getText();
        if (string3.equals("") || string2.equals("")) {
            JOptionPane.showMessageDialog(this, "No bindstone selected! Not Adding!", "ResourceType Error", 0);
            return;
        }
        if (act.ags == null) {
            JOptionPane.showMessageDialog(this, "No objectspace selected! Not Adding!", "ObjectSpace Error", 0);
            return;
        }
        String string4 = hip.igT + "xml/";
        if (!(string2 = kqo.qM(string2.toLowerCase())).startsWith(string4 = kqo.qM(string4.toLowerCase()))) {
            dkh.c(4, this.getClass().getSimpleName(), "okButtonPressed() : Directory = " + string4);
            dkh.c(4, this.getClass().getSimpleName(), "okButtonPressed() : Filename = " + string2);
            JOptionPane.showMessageDialog(this, "SFFile [" + string2 + "] is not in [" + string4 + "] Not Adding!", "Filename Error", 0);
            return;
        }
        string2 = string2.substring(string4.length());
        dkh.c(0, this.getClass().getSimpleName(), "okButtonPressed() : Filename = " + string2);
        assert (this.fx != null);
        gjn gjn2 = new gjn();
        gjn2.setGUID(this.fx.bk(act.ags));
        gjn2.setPosition(act.agL);
        gjn2.setRotation(new jei());
        gjn2.setObjectDescriptionFilename(string2);
        gjn2.setDisplayName(string3);
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = gjn2;
        this.fx.a(jlp2);
        this.dispose();
    }

    private void mU() {
        this.dispose();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(itw itw2, ActionEvent actionEvent) {
        itw2.h(actionEvent);
    }

    static /* synthetic */ void b(itw itw2, ActionEvent actionEvent) {
        itw2.c(actionEvent);
    }

    static /* synthetic */ void c(itw itw2, ActionEvent actionEvent) {
        itw2.d(actionEvent);
    }
}

