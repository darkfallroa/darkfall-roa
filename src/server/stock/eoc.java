// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class eoc
extends zc {
    public static final int ftW = 1;
    public static final int ftX = 2;
    public static final int pF = 4;
    public static final int ftY = 8;
    public static final int ftZ = 16;
    public static final int fua = 32;
    public static final int fub = 64;
    public int fuc = 0;
    public boolean V = false;
    public boolean Active = true;
    public fqp fud = null;
    public ltu fue = null;
    public fhy fuf = null;
    public SFVector3 ForceDirection = null;
    public float DirectionalAcceleration = 1.0f;
    public float RadialAcceleration = 1.0f;

    public eoc() {
        this.cd(3340);
    }

    public void a(eoc eoc2) {
        this.fuc = eoc2.fuc;
        this.V = eoc2.V;
        this.Active = eoc2.Active;
        this.fud = eoc2.fud;
        this.fue = eoc2.fue;
        this.fuf = eoc2.fuf;
        this.ForceDirection = eoc2.ForceDirection;
        this.DirectionalAcceleration = eoc2.DirectionalAcceleration;
        this.RadialAcceleration = eoc2.RadialAcceleration;
        super.a(eoc2);
    }
}

