// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.List;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JToggleButton;
import javax.swing.filechooser.FileFilter;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class oms
extends JInternalFrame {
    private nnr bxqa = null;
    private JButton bxqb;
    private JButton bxqc;
    private JButton bwcv;
    private JList bxqd;
    private JButton bxqe;
    private JCheckBox bxqf;
    private JCheckBox bxqg;
    private JButton bxqh;
    private nyo bxqi;
    private JButton bxqj;
    private nyo bxqk;
    private JButton bxfs;
    private JToggleButton bxql;
    private JButton bxqm;
    private JLabel bwce;
    private JLabel hzx;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JPanel ibi;
    private JPanel ibj;
    private JScrollPane hzy;
    JSlider bwyb;
    private nvt bwdk;
    nnq bvcu = new nnq();

    public oms() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.bxqd = new JList();
        this.bwce = new JLabel();
        this.bwcg = new JPanel();
        this.bxqg = new JCheckBox();
        this.bxqk = new nyo();
        this.bxqi = new nyo();
        this.bxqj = new JButton();
        this.bxqh = new JButton();
        this.bxqf = new JCheckBox();
        this.bwih = new JPanel();
        this.bxqb = new JButton();
        this.bxqe = new JButton();
        this.bxqc = new JButton();
        this.ibi = new JPanel();
        this.hzx = new JLabel();
        this.bwyb = new JSlider();
        this.ibj = new JPanel();
        this.bwcv = new JButton();
        this.bxfs = new JButton();
        this.bxqm = new JButton();
        this.bxql = new JToggleButton();
        this.setClosable(true);
        this.setTitle("Camera Path Dialog");
        this.hzy.setViewportView(this.bxqd);
        this.bwce.setText("List of points in current camera path");
        this.bwcg.setBorder(BorderFactory.createTitledBorder("rotation"));
        this.bxqg.setText("Rotate Camera");
        this.bxqg.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bxqg.setMargin(new Insets(0, 0, 0, 0));
        this.bxqg.addActionListener(new omt(this));
        this.bxqj.setText("Set Start Rot");
        this.bxqj.addActionListener(new omx(this));
        this.bxqh.setText("Set End Rot");
        this.bxqh.addActionListener(new omy(this));
        this.bxqf.setText("ReverseRotation");
        this.bxqf.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bxqf.setMargin(new Insets(0, 0, 0, 0));
        this.bxqf.addActionListener(new omz(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxqg).addPreferredGap(0).add((Component)this.bxqf)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.bxqk, -2, -1, -2).add((Component)this.bxqi, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxqj).add((Component)this.bxqh)))).addContainerGap(60, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxqk, -2, -1, -2).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.bxqj))).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.bxqi, -2, -1, -2).add((Component)this.bxqh)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bxqg).add((Component)this.bxqf)).addContainerGap()));
        this.bxqb.setText("Add Point");
        this.bxqb.addActionListener(new ona(this));
        this.bxqe.setText("Remove Point");
        this.bxqe.addActionListener(new onb(this));
        this.bxqc.setText("Clear Point List");
        this.bxqc.addActionListener(new onc(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bxqb).addPreferredGap(0).add((Component)this.bxqe).addPreferredGap(0).add((Component)this.bxqc).addContainerGap(153, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bxqb).add((Component)this.bxqe).add((Component)this.bxqc)).addContainerGap(-1, Short.MAX_VALUE)));
        this.hzx.setText("Path time (seconds):");
        this.bwyb.setMajorTickSpacing(10);
        this.bwyb.setMinorTickSpacing(5);
        this.bwyb.setPaintLabels(true);
        this.bwyb.setPaintTicks(true);
        this.bwyb.setValue(10);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.ibi);
        this.ibi.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.hzx).add(18, 18, 18).add((Component)this.bwyb, -1, 319, Short.MAX_VALUE).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bwyb, -2, -1, -2).add((Component)this.hzx)).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwcv.setText("Load");
        this.bwcv.addActionListener(new ond(this));
        this.bxfs.setText("Save");
        this.bxfs.addActionListener(new one(this));
        this.bxqm.setText("Test Path");
        this.bxqm.addActionListener(new omu(this));
        this.bxql.setText("Show trajectory");
        this.bxql.addActionListener(new omv(this));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.ibj);
        this.ibj.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwcv).addPreferredGap(0).add((Component)this.bxfs).addPreferredGap(0, 134, Short.MAX_VALUE).add((Component)this.bxql).addPreferredGap(0).add((Component)this.bxqm).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.bwcv).add((Component)this.bxfs).add((Component)this.bxqm).add((Component)this.bxql)).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).add((Component)this.ibi, -1, -1, Short.MAX_VALUE).add((Component)this.bwih, -1, -1, Short.MAX_VALUE).add((Component)this.hzy, -1, 456, Short.MAX_VALUE).add((Component)this.bwce, -2, 233, -2).add((Component)this.ibj, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.bwce).addPreferredGap(0).add((Component)this.hzy, -2, -1, -2).addPreferredGap(1).add((Component)this.bwih, -2, -1, -2).addPreferredGap(0).add((Component)this.ibi, -2, -1, -2).add(16, 16, 16).add((Component)this.bwcg, -2, -1, -2).addPreferredGap(0).add((Component)this.ibj, -1, -1, Short.MAX_VALUE)));
        GroupLayout groupLayout6 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((Component)this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    void adf(ActionEvent actionEvent) {
        this.bvcu.bqc(this.bxqf.isSelected());
    }

    void adg(ActionEvent actionEvent) {
        this.bvcu.bqb(this.bxqg.isSelected());
    }

    void adh(ActionEvent actionEvent) {
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxg;
        this.bxqk.ahg(sFVector3);
        this.bvcu.aki(sFVector3);
    }

    void adi(ActionEvent actionEvent) {
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxg;
        this.bxqi.ahg(sFVector3);
        this.bvcu.akh(sFVector3);
    }

    void adj(ActionEvent actionEvent) {
        assert (this.bwdk != null);
        SFGUID sFGUID = this.bwdk.kbu();
        nnr nnr2 = new nnr();
        nnr2.setGUID(sFGUID);
        nnr2.aaa(this.bvcu);
        this.bwdk.aac(nnr2);
    }

    void adk(ActionEvent actionEvent) {
        int n = this.bxqd.getSelectedIndex();
        if (n < 0) {
            return;
        }
        List list = this.bvcu.sqa();
        list.remove(n);
        this.bxqd.setListData(new Vector(list));
        this.bxqd.revalidate();
        this.bxqd.repaint();
    }

    void adl(ActionEvent actionEvent) {
        List list = this.bvcu.sqa();
        list.clear();
        this.bxqd.setListData(new Vector(list));
        this.bxqd.revalidate();
        this.bxqd.repaint();
    }

    void acn(ActionEvent actionEvent) {
        Object object;
        if (this.bvcu.sqa().size() < 3) {
            JOptionPane.showMessageDialog(this.bwdk.tdt(), "You need atleast 3 points to make a path!");
            return;
        }
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "worldbuilder/camera paths/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            nwx2.setDialogType(1);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            Object object2 = ((File)object).getName().toLowerCase();
            if (!((String)object2).endsWith(".xml")) {
                object2 = (String)object2 + ".xml";
            }
            lvq lvq2 = new lvq();
            lvq2.aaa((String)object2, this.bvcu);
        }
    }

    void abt(ActionEvent actionEvent) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "worldbuilder/camera paths/");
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
        nnq nnq2 = null;
        if (object != null && n == 0) {
            ltm ltm2 = new ltm();
            nnq2 = ltm2.aap((lqo)object);
        }
        if (nnq2 != null) {
            this.bvcu = nnq2;
            this.bxqd.setListData(new Vector(this.bvcu.sqa()));
            this.bxqd.revalidate();
            this.bxqd.repaint();
        }
        this.bxqk.ahg(this.bvcu.sqc());
        this.bxqi.ahg(this.bvcu.sqb());
        this.bwyb.setValue((int)this.bvcu.getDuration());
        this.bxqg.setSelected(this.bvcu.sqd());
    }

    void adm(ActionEvent actionEvent) {
        SFVector3 sFVector3 = new SFVector3(SFWorldbuilderGlobals.bvxf);
        List list = this.bvcu.sqa();
        list.add(sFVector3);
        this.bxqd.setListData(new Vector(list));
        this.bxqd.revalidate();
        this.bxqd.repaint();
    }

    void adn(ActionEvent actionEvent) {
        this.tnn();
    }

    private void tnn() {
        SFGUID sFGUID = this.bwdk.kbu();
        ekm ekm2 = this.bwdk.bnq(sFGUID);
        assert (ekm2 != null);
        if (this.bxqa != null) {
            this.bxqa.bvdd = true;
        }
        this.bxqa = new nnr();
        this.bxqa.setGUID(sFGUID);
        this.bxqa.bvdc = true;
        this.bxqa.aaa(this.bvcu);
        if (!this.bxql.isSelected()) {
            // empty if block
        }
        hfy hfy2 = (hfy)this.bwdk.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = this.bxqa;
        this.bwdk.aaa(hfy2);
    }

    private void tes() {
        this.bxqd.setListData(new Vector(this.bvcu.sqa()));
        this.bxqk.setTitle("Start Rotation");
        this.bxqi.setTitle("End Rotation");
        this.bwyb.addChangeListener(new omw(this));
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

