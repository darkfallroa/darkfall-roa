// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class ghc
extends fse {
    public boolean hnK = false;
    public static final String hnL = "MEMBER_MAX_NUM_3D_SOUNDS";
    public static final String hnM = "MEMBER_AMBIENCE_VOLUME";
    public static final String hnN = "MEMBER_HITSOUND_ENABLED";
    public static final String hnO = "MEMBER_SOUND_VOLUME";
    public static final String hnP = "MEMBER_PRIVATE_MESSAGE_SOUND_ENABLED";

    public ghc() {
        super(lea.kVK);
    }

    @Override
    protected boolean a(iie iie2) {
        this.hnK = ((ghc)iie2).hnK;
        return super.a(iie2);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.hnK = true;
        boolean bl2 = super.persistentPersist(sFPersistence);
        this.hnK = false;
        return bl2;
    }

    public bk bec() {
        return (bk)this.hx(hnL);
    }

    public bk bed() {
        return (bk)this.hx(hnM);
    }

    public lqt bee() {
        return (lqt)this.hx(hnN);
    }

    public lqt bef() {
        return (lqt)this.hx(hnP);
    }

    public bk beg() {
        return (bk)this.hx(hnO);
    }
}

