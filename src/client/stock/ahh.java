// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ahh
extends ahf
implements cgj {
    public final SFGUID dho;
    private SFGUID dhp = null;
    private cjc dhq = null;

    public ahh(SFGUID sFGUID, float f) {
        super(f);
        this.dho = sFGUID;
    }

    protected ahh(SFGUID sFGUID, float f, int n, int n2) {
        super(f, n, n2);
        this.dho = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dhq = (cjc)this.MessageDelegator.kbw().kbs().aad(this.dho);
        this.Active = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dhp == null && this.dhq.isReadyToRun()) {
            this.Active = false;
            this.dhp = this.dhq.gau();
            this.adb(this.dhp);
        }
    }
}

