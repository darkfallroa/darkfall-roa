// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class pie
extends nzy {
    private cgf caft = null;
    private nvt bwdk = null;
    private pnh cafu = null;
    private nym cafv = null;
    private nyf cafw = null;
    private nyf cafx = null;
    private nyf cafy = null;
    private JPanel cafz = null;
    private nxx caga = null;
    private JPanel cagb = null;
    private JButton cagc = null;
    private nyo cagd = null;
    private nyo bxee = null;

    public pie(cgf cgf2) {
        super(false);
        this.setTitle("Logicbject properties");
        this.setPreferredSize(new Dimension(450, 300));
        this.caft = cgf2;
        this.tyt();
        this.setClosable(true);
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void tyt() {
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aaj(jPanel);
        this.aaa("General", jPanel);
    }

    private void aaj(JPanel jPanel) {
        nyf nyf2 = null;
        String string = this.caft.getObjectDescriptionFilename();
        if (string == null) {
            string = "n/a";
        }
        nyf2 = new nyf("Object Name", string);
        jPanel.add(nyf2);
        this.cafx = new nyf("GUID", this.caft.getGUID().toString());
        jPanel.add(this.cafx);
        this.cafw = new nyf("Type", bbi.hxo[this.caft.getObjectType()]);
        jPanel.add(this.cafw);
        this.cafy = new nyf("XML SFFile:", this.caft.getObjectDescriptionFilename());
        jPanel.add(this.cafy);
        nyf nyf3 = new nyf("Active", Boolean.toString(this.caft.isActive()));
        jPanel.add(nyf3);
        Object object = new nyf("ClassName ", this.caft.getClass().getName());
        jPanel.add((Component)object);
        object = this.caft.getObserverObjects();
        if (object != null && !object.isEmpty()) {
            nxx nxx2 = new nxx(object.toArray(), "Observers");
            jPanel.add(nxx2);
        }
    }

    @Override
    protected void tgg() {
    }
}

