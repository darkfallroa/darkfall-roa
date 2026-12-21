// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFVector3;

public class fju {
    public lpp gfA = null;
    public List gfB = null;
    public List gfC = null;
    public float gfD = 10.0f;
    public float gfE = 200.0f;
    public float gfF = 10.0f;
    public float gfG = 300.0f;

    public fju(String string, String string2) {
        this.gfA = lpp.rY(string);
        assert (this.gfA != null);
        this.gfB = new ArrayList();
        this.gfB.add(new gms(new SFVector3(-0.248333, 0.0, 0.989189), new SFVector3(-0.25, 0.0, 0.143784)));
        this.gfB.add(new gms(new SFVector3(-0.25, 0.0, 0.143784), new SFVector3(-1.0, 0.0, 0.035676)));
        this.gfB.add(new gms(new SFVector3(-0.25, 0.0, 0.143784), new SFVector3(0.103333, 0.0, 0.001081)));
        this.gfB.add(new gms(new SFVector3(-0.25, 0.0, 0.143784), new SFVector3(-0.383333, 0.0, -1.0)));
        this.gfB.add(new gms(new SFVector3(0.526667, 0.0, 1.0), new SFVector3(0.103333, 0.0, 0.001081)));
        this.gfB.add(new gms(new SFVector3(0.103333, 0.0, 0.001081), new SFVector3(1.0, 0.0, -0.003243)));
        this.gfB.add(new gms(new SFVector3(0.103333, 0.0, 0.001081), new SFVector3(0.1, 0.0, -1.0)));
        this.gfC = new ArrayList();
        this.gfC.add(new SFVector3(-0.624583, 0.0, 0.542162));
        this.gfC.add(new SFVector3(0.032917, 0.0, 0.533514));
        this.gfC.add(new SFVector3(0.6575, 0.0, 0.49946));
        this.gfC.add(new SFVector3(-0.658333, 0.0, -0.455135));
        this.gfC.add(new SFVector3(-0.1075, 0.0, -0.463784));
        this.gfC.add(new SFVector3(0.550833, 0.0, -0.50054));
    }
}

