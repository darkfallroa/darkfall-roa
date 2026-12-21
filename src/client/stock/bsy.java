// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bsy {
    public static final int mvp = 0;
    public static final int mvq = 1;
    public static final int mvr = 2;
    public static final int mvs = 3;
    public static final int mvt = 4;
    public static final int mvu = 5;
    public static final int mvv = 6;
    public static final int mvw = 7;
    private SFGUID mvx;
    private String dqb;
    private String aoo;
    private String mvy;
    private SFVector3 mvz = new SFVector3();
    private boolean mwa = false;
    private int Type = 0;
    private int Race;
    private int mwb;
    private int NodeID;

    public SFGUID eyp() {
        return this.mvx;
    }

    public void aot(SFGUID sFGUID) {
        this.mvx = sFGUID;
    }

    public String eyq() {
        return this.mvy;
    }

    public void akm(String string) {
        if (string == null) {
            return;
        }
        this.mvy = string;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public String awb() {
        return this.dqb;
    }

    public void akn(String string) {
        if (string == null) {
            return;
        }
        this.dqb = string;
    }

    public String aen() {
        return this.aoo;
    }

    public void aaz(String string) {
        if (string == null) {
            return;
        }
        this.aoo = string;
    }

    public SFVector3 eyr() {
        return this.mvz;
    }

    public void ada(SFVector3 sFVector3) {
        this.mvz = sFVector3;
    }

    public boolean eys() {
        return this.mwa;
    }

    public void ajn(boolean bl) {
        this.mwa = bl;
    }

    public final int eyt() {
        return this.Race;
    }

    public final void aye(int n) {
        this.Race = n;
    }

    public final int eyu() {
        return this.mwb;
    }

    public final void ayf(int n) {
        this.mwb = n;
    }

    public int getNodeID() {
        return this.NodeID;
    }

    public void setNodeID(int n) {
        this.NodeID = n;
    }
}

