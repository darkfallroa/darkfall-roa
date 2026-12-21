// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;

public class pni
extends JInternalFrame {
    private JTextField catf;
    private JLabel icj;
    private JLabel ick;
    private JPanel bwcf;
    private JSlider bwyb;
    private nyo catg;
    private SFSphereShapeRepresentationObject cath;

    public pni() {
        this.cpz();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.catg = new nyo();
        this.icj = new JLabel();
        this.bwyb = new JSlider();
        this.ick = new JLabel();
        this.catf = new JTextField();
        this.setClosable(true);
        this.setTitle("Sphere Shape Properties");
        this.icj.setText("Radius:");
        this.bwyb.setMajorTickSpacing(100);
        this.bwyb.setMaximum(500);
        this.bwyb.setMinorTickSpacing(50);
        this.bwyb.setPaintLabels(true);
        this.bwyb.setPaintTicks(true);
        this.bwyb.addChangeListener(new pnj(this));
        this.ick.setText("GUID:");
        this.catf.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.catg, -2, -1, -2).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.ick).add(11, 11, 11).add((Component)this.catf, -2, 137, -2)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.icj).addPreferredGap(0).add((Component)this.bwyb, -1, 314, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.catg, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.catf, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.icj).add((Component)this.bwyb, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -2, -1, -2).addContainerGap(23, Short.MAX_VALUE)));
        this.pack();
    }

    void aam(ChangeEvent changeEvent) {
        this.ube();
    }

    private void ube() {
        if (this.cath != null) {
            this.cath.setRadius(this.bwyb.getValue());
        }
    }

    public void aaa(SFSphereShapeRepresentationObject sFSphereShapeRepresentationObject) {
        assert (sFSphereShapeRepresentationObject != null);
        this.cath = sFSphereShapeRepresentationObject;
        this.catf.setText(this.cath.getGUID().toString());
        this.catg.ahg(this.cath.getPosition());
    }
}

