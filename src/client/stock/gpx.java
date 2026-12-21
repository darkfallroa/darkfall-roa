// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class gpx
extends gpu {
    public static int ajog = 1;
    public static int ajoh = 2;
    public static int ajoi = 3;
    public nje ajoj = null;
    public int ajok = SFPaperdollConstants$LayerTypes.LAYER_UNDEFINED.ordinal();
    public int ajol = 0;

    public gpx() {
        super(7689);
    }

    public nje llx() {
        return this.ajoj;
    }

    public void aaa(nje nje2) {
        this.ajoj = nje2;
    }

    public int cim() {
        return this.ajok;
    }

    public void aou(int n) {
        this.ajok = n;
    }

    public int getType() {
        return this.ajol;
    }

    public void setType(int n) {
        this.ajol = n;
    }
}

