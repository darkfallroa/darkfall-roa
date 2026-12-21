// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class yw
extends kxu {
    private esw YZ = null;
    private frh fx = null;
    private djd Za = null;
    private gzz Zb = null;
    private cj Zc = null;
    private cj Zd = null;
    private cj Ze = null;
    private JPanel Zf = null;
    private lpf Zg = null;
    private JPanel Zh = null;
    private JButton Zi = null;
    private jzu Zj = null;
    private jzu Zk = null;

    public yw(esw esw2) {
        super(false);
        this.setTitle("Logicbject properties");
        this.setPreferredSize(new Dimension(450, 300));
        this.YZ = esw2;
        this.qw();
        this.setClosable(true);
        this.pack();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void qw() {
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.b(jPanel);
        this.addTab("General", jPanel);
    }

    private void b(JPanel jPanel) {
        cj cj2 = null;
        String string = this.YZ.getObjectDescriptionFilename();
        if (string == null) {
            string = "n/a";
        }
        cj2 = new cj("Object Name", string);
        jPanel.add(cj2);
        this.Zd = new cj("GUID", this.YZ.getGUID().toString());
        jPanel.add(this.Zd);
        this.Zc = new cj("Type", kiv.kxa[this.YZ.getObjectType()]);
        jPanel.add(this.Zc);
        this.Ze = new cj("XML SFFile:", this.YZ.getObjectDescriptionFilename());
        jPanel.add(this.Ze);
        cj cj3 = new cj("Active", Boolean.toString(this.YZ.isActive()));
        jPanel.add(cj3);
        Object object = new cj("ClassName ", this.YZ.getClass().getName());
        jPanel.add((Component)object);
        object = this.YZ.getObserverObjects();
        if (object != null && !object.isEmpty()) {
            lpf lpf2 = new lpf(object.toArray(), "Observers");
            jPanel.add(lpf2);
        }
    }

    @Override
    protected void qx() {
    }
}

