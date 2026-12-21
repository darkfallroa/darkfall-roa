// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class joh {
    public static final nhw avdy = hhq.akxy;
    private final njj avdz;
    public final npg avea = new npg("Root", npc.bvew);
    public final npd aveb = this.avea.srq();
    final nou avec = null;
    private final ndf aved = new joi(this);
    private final ndf avee = new joj(this);

    public joh(njj njj2) {
        this.avdz = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.avdz.btpz.aab(bl, ftj.class, this.avee);
        this.avdz.btpz.aab(bl, fti.class, this.aved);
    }
}

