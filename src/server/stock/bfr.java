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
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.InternalFrameEvent;
import org.jdesktop.layout.GroupLayout;

public class bfr
extends JInternalFrame {
    private JSlider coS;
    private JTextField coT;
    private bfz coU;
    private JTextField coV;
    private JPanel coW;
    private JPanel coX;
    private JSlider coY;
    private JTextField coZ;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JPanel tV;
    private JPanel tW;
    private cpp cpa = null;
    private frh fx = null;
    private lza cpb = null;
    private String aOc = ".jpg";

    public bfr() {
        this.hf();
    }

    public bfr(cpp cpp2) {
        this.cpa = cpp2;
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.coV = new JTextField();
        this.coU = new bfz();
        this.coX = new JPanel();
        this.Nx = new JLabel();
        this.coY = new JSlider();
        this.coZ = new JTextField();
        this.ajJ = new JLabel();
        this.coS = new JSlider();
        this.coT = new JTextField();
        this.tW = new JPanel();
        this.coW = new JPanel();
        this.setClosable(true);
        this.setTitle("ScatterObject Properties");
        this.addInternalFrameListener(new hgo(this));
        this.dv.setText("Filename:");
        this.coV.setEditable(false);
        GroupLayout groupLayout = new GroupLayout((Container)this.coX);
        this.coX.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 68, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 44, Short.MAX_VALUE));
        this.Nx.setText("Weighting(%):");
        this.coY.setMajorTickSpacing(20);
        this.coY.setMinorTickSpacing(5);
        this.coY.setPaintLabels(true);
        this.coY.setPaintTicks(true);
        this.coZ.setEditable(false);
        this.ajJ.setText("Distance(meters):");
        this.coS.setMajorTickSpacing(10);
        this.coS.setMaximum(30);
        this.coS.setMinorTickSpacing(2);
        this.coS.setPaintLabels(true);
        this.coS.setPaintTicks(true);
        this.coT.setEditable(false);
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((Component)this.dv).add((Component)this.Nx).add((Component)this.ajJ)).addPreferredGap(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.coV, -1, 278, Short.MAX_VALUE).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.coS, -1, 217, Short.MAX_VALUE).add((Component)this.coY, -1, 217, Short.MAX_VALUE)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.coZ, -1, 55, Short.MAX_VALUE).add((Component)this.coT, -1, 55, Short.MAX_VALUE))))).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.coU, -2, -1, -2).addPreferredGap(0).add((Component)this.coX, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.dv).add((Component)this.coV, -2, -1, -2)).add(33, 33, 33).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.Nx).add((Component)this.coY, -2, -1, -2).add((Component)this.coZ, -2, -1, -2)).add(33, 33, 33).add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.coS, -2, -1, -2)).add((Component)this.coT, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.coX, -1, -1, Short.MAX_VALUE).add((Component)this.coU, -1, 44, Short.MAX_VALUE)).addContainerGap()));
        this.tW.setBorder(BorderFactory.createTitledBorder("Thumbnail preview"));
        this.coW.setLayout(new BorderLayout());
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((Component)this.coW, -2, 293, -2)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.coW, -2, 273, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.tW, -2, 312, -2).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tW, -2, -1, -2).add((Component)this.tV, -2, -1, -2)).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    private void a(InternalFrameEvent internalFrameEvent) {
    }

    private void it() {
        if (this.cpa == null) {
            assert (false) : "Scatter object is null";
            return;
        }
        this.coZ.setText(Integer.toString(this.cpa.aiG()));
        this.coT.setText(Integer.toString((int)this.cpa.aiE()));
        Color color = this.cpa.aiF();
        Color color2 = new Color(color.getRed(), color.getGreen(), color.getBlue());
        this.coX.setBackground(color2);
        this.cpb = new lza(color2, "Choose Preview Type color for [" + this.cpa.aiD() + "]");
        this.cpb.getColorSelectionModel().addChangeListener(new hgl(this));
        this.coU.b(this);
        this.coU.a(this.cpb);
        this.coY.setMinimum(0);
        this.coY.setMaximum(100);
        this.coY.setValue(this.cpa.aiG());
        this.coY.addChangeListener(new hgq(this));
        this.coS.setMinimum(0);
        this.coS.setMaximum(30);
        this.coS.setValue((int)this.cpa.aiE());
        this.coS.addChangeListener(new hgp(this));
        this.coV.setText(this.cpa.aiD());
        String string = kqo.qM(this.cpa.aiD());
        string = kqo.qR(string) + ".xml";
        int n2 = string.lastIndexOf(".");
        if (n2 > 0) {
            File file = null;
            String string2 = hip.igT + "worldbuilder/thumbnails/" + string.substring(0, n2);
            if (!string.substring(n2).equalsIgnoreCase(this.aOc)) {
                file = new jtz(string2 + this.aOc);
            }
            if (this.cpa.aiJ() != null) {
                this.coW.add(new JLabel(this.cpa.aiJ()));
            }
            if (file != null && file.exists()) {
                this.coW.add(new JLabel(new ImageIcon(Toolkit.getDefaultToolkit().getImage(file.getAbsolutePath()))));
            } else {
                dkh.c(0, "SFScatterObjectDialog", "initDialog() File does not exist = " + file);
            }
        }
    }

    static /* synthetic */ void a(bfr bfr2, InternalFrameEvent internalFrameEvent) {
        bfr2.a(internalFrameEvent);
    }

    static /* synthetic */ lza a(bfr bfr2) {
        return bfr2.cpb;
    }

    static /* synthetic */ cpp b(bfr bfr2) {
        return bfr2.cpa;
    }

    static /* synthetic */ bfz c(bfr bfr2) {
        return bfr2.coU;
    }

    static /* synthetic */ JPanel d(bfr bfr2) {
        return bfr2.coX;
    }

    static /* synthetic */ JSlider e(bfr bfr2) {
        return bfr2.coY;
    }

    static /* synthetic */ JTextField f(bfr bfr2) {
        return bfr2.coZ;
    }

    static /* synthetic */ JSlider g(bfr bfr2) {
        return bfr2.coS;
    }

    static /* synthetic */ JTextField h(bfr bfr2) {
        return bfr2.coT;
    }
}

