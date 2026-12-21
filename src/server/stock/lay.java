// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class lay
extends irf {
    private double kTr;
    private double kTs;
    private Random gmU = new Random();

    public lay(double d2, double d3, double d4) {
        this.kTr = d3;
        this.kTs = d4;
        this.bt(d2);
    }

    @Override
    public void bt(double d2) {
        this.aDn = d2 + this.kTr + this.gmU.nextDouble() * this.kTs;
    }
}

