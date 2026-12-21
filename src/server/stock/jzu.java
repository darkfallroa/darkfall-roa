// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;
import spenefett.util.SFVector3;

public class jzu
extends JPanel {
    private boolean awK = false;
    private SFVector3 jXh = null;
    private gzz cEs = null;
    private gzz cEt = null;
    private gzz fGz = null;
    private JLabel jXi = new JLabel("no title");
    ActionListener jXj;
    private boolean jXk = false;
    private cnb jXl;

    public jzu() {
        this("no title", new SFVector3(0.0f, 0.0f, 0.0f), false);
    }

    public jzu(String string, SFVector3 sFVector3) {
        this(string, sFVector3, true);
    }

    public jzu(String string, SFVector3 sFVector3, boolean bl2) {
        this.addComponentListener(new feb(this));
        assert (sFVector3 != null) : "The SFVector object must be non-null!";
        this.jXh = sFVector3;
        this.setLayout(new FlowLayout(0));
        if (bl2) {
            this.setBorder(new EtchedBorder());
        }
        this.jXi = new JLabel(string);
        this.add(this.jXi);
        this.cEs = new gzz("X", Float.toString(this.jXh.getX()), false);
        this.cEs.addKeyListener(new fae(this));
        this.add(this.cEs);
        this.cEt = new gzz("Y", Float.toString(this.jXh.getY()), false);
        this.cEt.addKeyListener(new fab(this));
        this.add(this.cEt);
        this.fGz = new gzz("Z", Float.toString(this.jXh.getZ()), false);
        this.fGz.addKeyListener(new ezz(this));
        this.add(this.fGz);
    }

    public jzu(String string) {
        this(string, new SFVector3());
    }

    public SFVector3 aaq() {
        float f2 = 0.0f;
        try {
            f2 = Float.parseFloat(this.cEs.ait());
        }
        catch (Exception exception) {
            System.out.println("The XLnT string is not FLOAT compatible!");
            f2 = 0.0f;
        }
        this.jXh.x = f2;
        try {
            f2 = Float.parseFloat(this.cEt.ait());
        }
        catch (Exception exception) {
            System.out.println("The YLnT string is not FLOAT compatible!");
            f2 = 0.0f;
        }
        this.jXh.y = f2;
        try {
            f2 = Float.parseFloat(this.fGz.ait());
        }
        catch (Exception exception) {
            System.out.println("The ZLnT string is not FLOAT compatible!");
            f2 = 0.0f;
        }
        this.jXh.z = f2;
        return this.jXh;
    }

    public void ad(SFVector3 sFVector3) {
        if (sFVector3 != null) {
            this.jXh = sFVector3;
            this.cEs.k(Float.toString(this.jXh.getX()));
            this.cEt.k(Float.toString(this.jXh.getY()));
            this.fGz.k(Float.toString(this.jXh.getZ()));
            this.awK = true;
        } else {
            this.jXh = new SFVector3();
        }
    }

    public boolean hasChanged() {
        if (this.cEs.hasChanged() || this.cEt.hasChanged() || this.fGz.hasChanged()) {
            this.awK = true;
        }
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.cEs.setEnabled(bl2);
        this.cEt.setEnabled(bl2);
        this.fGz.setEnabled(bl2);
    }

    public void setEditable(boolean bl2) {
        this.cEs.setEditable(bl2);
        this.cEt.setEditable(bl2);
        this.fGz.setEditable(bl2);
    }

    public void g(ActionListener actionListener) {
        this.jXj = actionListener;
    }

    public void b(KeyListener keyListener) {
        this.cEs.addKeyListener(keyListener);
        this.cEt.addKeyListener(keyListener);
        this.fGz.addKeyListener(keyListener);
    }

    public void setTitle(String string) {
        this.jXi.setText(string);
    }

    public void bWb() {
        if (this.jXk) {
            dkh.c(4, this.getClass().getSimpleName(), "updateFromVector() : Updater Thread already started.");
            return;
        }
        this.cEs.setEditable(false);
        this.cEt.setEditable(false);
        this.fGz.setEditable(false);
        this.jXl = new cnb(this, null);
        new Thread(this.jXl).start();
        this.jXk = true;
    }

    public void bWc() {
        if (this.jXl != null) {
            this.jXl.dNH = false;
            this.jXl = null;
            this.jXk = false;
        }
    }

    @Override
    public void addNotify() {
        super.addNotify();
    }

    @Override
    public void removeNotify() {
        super.removeNotify();
        this.bWc();
    }

    static /* synthetic */ cnb a(jzu jzu2) {
        return jzu2.jXl;
    }

    static /* synthetic */ cnb a(jzu jzu2, cnb cnb2) {
        jzu2.jXl = cnb2;
        return jzu2.jXl;
    }

    static /* synthetic */ boolean b(jzu jzu2) {
        return jzu2.jXk;
    }

    static /* synthetic */ boolean a(jzu jzu2, boolean bl2) {
        jzu2.jXk = bl2;
        return jzu2.jXk;
    }

    static /* synthetic */ SFVector3 c(jzu jzu2) {
        return jzu2.jXh;
    }

    static /* synthetic */ gzz d(jzu jzu2) {
        return jzu2.cEs;
    }

    static /* synthetic */ gzz e(jzu jzu2) {
        return jzu2.cEt;
    }

    static /* synthetic */ gzz f(jzu jzu2) {
        return jzu2.fGz;
    }
}

