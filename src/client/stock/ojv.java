// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.Toolkit;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.InternalFrameEvent;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;

public class ojv
extends JInternalFrame {
    JSlider bxji;
    JTextField bxjj;
    nyj bxjk;
    private JTextField bxjl;
    private JPanel bxjm;
    JPanel bxjn;
    JSlider bxjo;
    JTextField bxjp;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JPanel bwcf;
    private JPanel bwcg;
    oju bxjq = null;
    private nvt bwdk = null;
    nwe bxjr = null;
    private String bwef = ".jpg";

    public ojv() {
        this.cpz();
    }

    public ojv(oju oju2) {
        this.bxjq = oju2;
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.bxjl = new JTextField();
        this.bxjk = new nyj();
        this.bxjn = new JPanel();
        this.ick = new JLabel();
        this.bxjo = new JSlider();
        this.bxjp = new JTextField();
        this.bwce = new JLabel();
        this.bxji = new JSlider();
        this.bxjj = new JTextField();
        this.bwcg = new JPanel();
        this.bxjm = new JPanel();
        this.setClosable(true);
        this.setTitle("ScatterObject Properties");
        this.addInternalFrameListener(new ojw(this));
        this.icj.setText("Filename:");
        this.bxjl.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.bxjn);
        this.bxjn.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 68, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 44, Short.MAX_VALUE));
        this.ick.setText("Weighting(%):");
        this.bxjo.setMajorTickSpacing(20);
        this.bxjo.setMinorTickSpacing(5);
        this.bxjo.setPaintLabels(true);
        this.bxjo.setPaintTicks(true);
        this.bxjp.setEditable(false);
        this.bwce.setText("Distance(meters):");
        this.bxji.setMajorTickSpacing(10);
        this.bxji.setMaximum(30);
        this.bxji.setMinorTickSpacing(2);
        this.bxji.setPaintLabels(true);
        this.bxji.setPaintTicks(true);
        this.bxjj.setEditable(false);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((Component)this.icj).add((Component)this.ick).add((Component)this.bwce)).addPreferredGap(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bxjl, -1, 278, Short.MAX_VALUE).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bxji, -1, 217, Short.MAX_VALUE).add((Component)this.bxjo, -1, 217, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bxjp, -1, 55, Short.MAX_VALUE).add((Component)this.bxjj, -1, 55, Short.MAX_VALUE))))).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bxjk, -2, -1, -2).addPreferredGap(0).add((Component)this.bxjn, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.icj).add((Component)this.bxjl, -2, -1, -2)).add(33, 33, 33).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.ick).add((Component)this.bxjo, -2, -1, -2).add((Component)this.bxjp, -2, -1, -2)).add(33, 33, 33).add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwce).add((Component)this.bxji, -2, -1, -2)).add((Component)this.bxjj, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bxjn, -1, -1, Short.MAX_VALUE).add((Component)this.bxjk, -1, 44, Short.MAX_VALUE)).addContainerGap()));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Thumbnail preview"));
        this.bxjm.setLayout(new BorderLayout());
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((Component)this.bxjm, -2, 293, -2)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bxjm, -2, 273, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwcg, -2, 312, -2).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcg, -2, -1, -2).add((Component)this.bwcf, -2, -1, -2)).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    void aac(InternalFrameEvent internalFrameEvent) {
    }

    private void tes() {
        if (this.bxjq == null) {
            assert (false) : "Scatter object is null";
            return;
        }
        this.bxjp.setText(Integer.toString(this.bxjq.tma()));
        this.bxjj.setText(Integer.toString((int)this.bxjq.tly()));
        Color color = this.bxjq.tlz();
        Color color2 = new Color(color.getRed(), color.getGreen(), color.getBlue());
        this.bxjn.setBackground(color2);
        this.bxjr = new nwe(color2, "Choose Preview Type color for [" + this.bxjq.tlx() + "]");
        this.bxjr.tel().addChangeListener(new ojx(this));
        this.bxjk.aac(this);
        this.bxjk.aaa(this.bxjr);
        this.bxjo.setMinimum(0);
        this.bxjo.setMaximum(100);
        this.bxjo.setValue(this.bxjq.tma());
        this.bxjo.addChangeListener(new ojy(this));
        this.bxji.setMinimum(0);
        this.bxji.setMaximum(30);
        this.bxji.setValue((int)this.bxjq.tly());
        this.bxji.addChangeListener(new ojz(this));
        this.bxjl.setText(this.bxjq.tlx());
        Object object = lqq.bfe(this.bxjq.tlx());
        object = lqq.bfj((String)object) + ".xml";
        int n = ((String)object).lastIndexOf(".");
        if (n > 0) {
            lqo lqo2 = null;
            String string = SFDarkfallConfig.bprh + "worldbuilder/thumbnails/" + ((String)object).substring(0, n);
            if (!((String)object).substring(n).equalsIgnoreCase(this.bwef)) {
                lqo2 = new lqo(string + this.bwef);
            }
            if (this.bxjq.tmc() != null) {
                this.bxjm.add(new JLabel(this.bxjq.tmc()));
            }
            if (lqo2 != null && lqo2.exists()) {
                this.bxjm.add(new JLabel(new ImageIcon(Toolkit.getDefaultToolkit().getImage(lqo2.getAbsolutePath()))));
            } else {
                nhv.aav(0, "SFScatterObjectDialog", "initDialog() File does not exist = " + String.valueOf(lqo2));
            }
        }
    }
}

