// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fdt
extends fdq {
    public static final int agtr = 1;
    public static final int agts = 2;
    public static final int agtt = 3;
    public static final int agtu = 4;
    public static final int agtv = 5;
    public static final int agtw = 6;
    private int agtx = 0;
    private SFGUID agty = null;
    private SFVector3 Position = null;
    private SFVector3 Rotation = null;
    private ngl agtz = null;
    private ngl agua = null;
    private ngl mdj = null;
    private ngl agub = null;

    fdt() {
        super(9474);
    }

    public int kws() {
        return this.agtx;
    }

    public void clz(int n) {
        this.agtx = n;
    }

    public SFGUID kwt() {
        return this.agty;
    }

    public void bgv(SFGUID sFGUID) {
        this.agty = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public ngl kwu() {
        return this.agua;
    }

    public void aag(ngl ngl2) {
        this.agua = ngl2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public ngl kwv() {
        return this.agtz;
    }

    public void aah(ngl ngl2) {
        this.agtz = ngl2;
    }

    public ngl esx() {
        return this.mdj;
    }

    public void aac(ngl ngl2) {
        this.mdj = ngl2;
    }

    public ngl kww() {
        return this.agub;
    }

    public void aae(ngl ngl2) {
        this.agub = ngl2;
    }
}

