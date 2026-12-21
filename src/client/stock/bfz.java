// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;

public class bfz
implements Comparable {
    private static final int jeq = 2;
    private static final int jer = 1;
    private static final int jes = 4;
    private float jet;
    private byte jeu;
    private byte jev;
    private byte jew;
    private byte jex;
    public float jey;
    final /* synthetic */ SFAINavMeshGenerator jez;

    public bfz(SFAINavMeshGenerator sFAINavMeshGenerator, float f, boolean bl, boolean bl2) {
        this.jez = sFAINavMeshGenerator;
        this.jey = f;
        this.jet = f;
        if (bl) {
            this.jeu = (byte)(this.jeu | 1);
        }
        if (bl2) {
            this.jeu = (byte)(this.jeu | 2);
        }
        this.ahj(false);
        this.dnl();
    }

    public int aaa(bfz bfz2) {
        if (this.equals(bfz2)) {
            return 0;
        }
        return (int)Math.signum(bfz2.jey - this.jey);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        bfz bfz2 = (bfz)object;
        return Float.floatToIntBits(this.jey) == Float.floatToIntBits(bfz2.jey);
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + Float.floatToIntBits(this.jey);
        return n2;
    }

    public void aaa(int n, byte by) {
        switch (n) {
            case 0: {
                this.jev = by;
                break;
            }
            case 1: {
                this.jew = by;
                break;
            }
            case 2: {
                this.jex = by;
            }
        }
    }

    public boolean afd(float f) {
        if (this.dnq()) {
            return false;
        }
        if (f >= this.jey) {
            float f2 = f - this.jey;
            if (f2 > this.jez.jdy) {
                return false;
            }
            this.jey = f;
        } else if (f < this.jet) {
            float f3 = this.jet - f;
            if (f3 > this.jez.jdy) {
                return false;
            }
            this.jet = f;
        }
        return true;
    }

    public void dnl() {
        this.jex = (byte)-1;
        this.jew = (byte)-1;
        this.jev = (byte)-1;
    }

    public float dnm() {
        return this.jet;
    }

    public byte asx(int n) {
        switch (n) {
            case 0: {
                return this.jev;
            }
            case 1: {
                return this.jew;
            }
            case 2: {
                return this.jex;
            }
        }
        return -1;
    }

    public float dnn() {
        return this.jey;
    }

    public boolean dno() {
        if (this.jev < 0) {
            return false;
        }
        if (this.jew < 0) {
            return false;
        }
        return this.jex >= 0;
    }

    public boolean dnp() {
        return (this.jeu & 2) == 2;
    }

    public boolean dnq() {
        return (this.jeu & 1) == 1;
    }

    public boolean dnr() {
        return (this.jeu & 4) == 4;
    }

    public void afe(float f) {
        this.jet = f;
    }

    public void aff(float f) {
        this.jey = f;
    }

    public void ahj(boolean bl) {
        this.jeu = (byte)(this.jeu | 4);
        if (!bl) {
            this.jeu = (byte)(this.jeu ^ 4);
        }
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((bfz)object);
    }
}

