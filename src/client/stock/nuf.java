// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFVector3;

public class nuf {
    public nuc bvsp = null;
    public List bvsq = null;
    public List bvsr = null;
    public float bvss = 10.0f;
    public float bvst = 200.0f;
    public float bvsu = 10.0f;
    public float bvsv = 300.0f;

    public nuf(String string, String string2) {
        this.bvsp = nuc.but(string);
        assert (this.bvsp != null);
        this.bvsq = new ArrayList();
        this.bvsq.add(new nhz(new SFVector3(-0.248333, 0.0, 0.989189), new SFVector3(-0.25, 0.0, 0.143784)));
        this.bvsq.add(new nhz(new SFVector3(-0.25, 0.0, 0.143784), new SFVector3(-1.0, 0.0, 0.035676)));
        this.bvsq.add(new nhz(new SFVector3(-0.25, 0.0, 0.143784), new SFVector3(0.103333, 0.0, 0.001081)));
        this.bvsq.add(new nhz(new SFVector3(-0.25, 0.0, 0.143784), new SFVector3(-0.383333, 0.0, -1.0)));
        this.bvsq.add(new nhz(new SFVector3(0.526667, 0.0, 1.0), new SFVector3(0.103333, 0.0, 0.001081)));
        this.bvsq.add(new nhz(new SFVector3(0.103333, 0.0, 0.001081), new SFVector3(1.0, 0.0, -0.003243)));
        this.bvsq.add(new nhz(new SFVector3(0.103333, 0.0, 0.001081), new SFVector3(0.1, 0.0, -1.0)));
        this.bvsr = new ArrayList();
        this.bvsr.add(new SFVector3(-0.624583, 0.0, 0.542162));
        this.bvsr.add(new SFVector3(0.032917, 0.0, 0.533514));
        this.bvsr.add(new SFVector3(0.6575, 0.0, 0.49946));
        this.bvsr.add(new SFVector3(-0.658333, 0.0, -0.455135));
        this.bvsr.add(new SFVector3(-0.1075, 0.0, -0.463784));
        this.bvsr.add(new SFVector3(0.550833, 0.0, -0.50054));
    }
}

