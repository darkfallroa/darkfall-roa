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

public class nyo
extends JPanel {
    private boolean bwbu = false;
    SFVector3 bwgn = null;
    nym bwgi = null;
    nym bwgj = null;
    nym bwgl = null;
    private JLabel bwgo = new JLabel("no title");
    ActionListener bwgp;
    boolean bwgq = false;
    nyt bwgr;

    public nyo() {
        this("no title", new SFVector3(0.0f, 0.0f, 0.0f), false);
    }

    public nyo(String string, SFVector3 sFVector3) {
        this(string, sFVector3, true);
    }

    public nyo(String string, SFVector3 sFVector3, boolean bl) {
        this.addComponentListener(new nyp(this));
        assert (sFVector3 != null) : "The SFVector object must be non-null!";
        this.bwgn = sFVector3;
        this.setLayout(new FlowLayout(0));
        if (bl) {
            this.setBorder(new EtchedBorder());
        }
        this.bwgo = new JLabel(string);
        this.add(this.bwgo);
        this.bwgi = new nym("X", Float.toString(this.bwgn.getX()), false);
        this.bwgi.addKeyListener(new nyq(this));
        this.add(this.bwgi);
        this.bwgj = new nym("Y", Float.toString(this.bwgn.getY()), false);
        this.bwgj.addKeyListener(new nyr(this));
        this.add(this.bwgj);
        this.bwgl = new nym("Z", Float.toString(this.bwgn.getZ()), false);
        this.bwgl.addKeyListener(new nys(this));
        this.add(this.bwgl);
    }

    public nyo(String string) {
        this(string, new SFVector3());
    }

    public SFVector3 lhw() {
        float f = 0.0f;
        try {
            f = Float.parseFloat(this.bwgi.ter());
        }
        catch (Exception exception) {
            System.out.println("The XLnT string is not FLOAT compatible!");
            f = 0.0f;
        }
        this.bwgn.x = f;
        try {
            f = Float.parseFloat(this.bwgj.ter());
        }
        catch (Exception exception) {
            System.out.println("The YLnT string is not FLOAT compatible!");
            f = 0.0f;
        }
        this.bwgn.y = f;
        try {
            f = Float.parseFloat(this.bwgl.ter());
        }
        catch (Exception exception) {
            System.out.println("The ZLnT string is not FLOAT compatible!");
            f = 0.0f;
        }
        this.bwgn.z = f;
        return this.bwgn;
    }

    public void ahg(SFVector3 sFVector3) {
        if (sFVector3 != null) {
            this.bwgn = sFVector3;
            this.bwgi.bvb(Float.toString(this.bwgn.getX()));
            this.bwgj.bvb(Float.toString(this.bwgn.getY()));
            this.bwgl.bvb(Float.toString(this.bwgn.getZ()));
            this.bwbu = true;
        } else {
            this.bwgn = new SFVector3();
        }
    }

    public boolean nbh() {
        if (this.bwgi.nbh() || this.bwgj.nbh() || this.bwgl.nbh()) {
            this.bwbu = true;
        }
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.bwgi.setEnabled(bl);
        this.bwgj.setEnabled(bl);
        this.bwgl.setEnabled(bl);
    }

    public void bqt(boolean bl) {
        this.bwgi.bqt(bl);
        this.bwgj.bqt(bl);
        this.bwgl.bqt(bl);
    }

    public void aad(ActionListener actionListener) {
        this.bwgp = actionListener;
    }

    public void aaa(KeyListener keyListener) {
        this.bwgi.addKeyListener(keyListener);
        this.bwgj.addKeyListener(keyListener);
        this.bwgl.addKeyListener(keyListener);
    }

    public void setTitle(String string) {
        this.bwgo.setText(string);
    }

    public void tfu() {
        if (this.bwgq) {
            nhv.aav(4, this.getClass().getSimpleName(), "updateFromVector() : Updater Thread already started.");
            return;
        }
        this.bwgi.bqt(false);
        this.bwgj.bqt(false);
        this.bwgl.bqt(false);
        this.bwgr = new nyt(this);
        new Thread(this.bwgr).start();
        this.bwgq = true;
    }

    public void tfv() {
        if (this.bwgr != null) {
            this.bwgr.awv = false;
            this.bwgr = null;
            this.bwgq = false;
        }
    }

    @Override
    public void addNotify() {
        super.addNotify();
    }

    @Override
    public void removeNotify() {
        super.removeNotify();
        this.tfv();
    }
}

