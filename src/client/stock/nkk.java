// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class nkk
extends nkj {
    private double btyh;
    private double btyi;
    private Random dcn = new Random();

    public nkk(double d, double d2, double d3) {
        this.btyh = d2;
        this.btyi = d3;
        this.aiq(d);
    }

    @Override
    public void aiq(double d) {
        this.gcg = d + this.btyh + this.dcn.nextDouble() * this.btyi;
    }
}

