// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ars
extends cgf
implements cgj {
    private final aiq ggn;
    private final int ggo;
    private final SFGUID ggp;
    private double ggq = -1.0;

    public ars(aiq aiq2, int n, SFGUID sFGUID) {
        this.ggn = aiq2;
        this.ggo = n;
        this.ggp = sFGUID;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.ggq > 10.0) {
            this.ggq = sFGameTime.TotalTime;
            this.bxq();
        }
    }

    private void bxq() {
        SFVector3 sFVector3 = this.bxr();
        if (sFVector3 == null) {
            nhv.acz("SFObeliskOnPlayerPositionReporter", "Failed to get player position!");
            return;
        }
        gcs gcs2 = (gcs)this.MessageDelegator.aap(30722, this.GUID, net.bpau);
        gcs2.chy(7);
        gcs2.avr(this.ggp);
        gcs2.avt(this.ggn.getGUID());
        gcs2.aeg(sFVector3);
        gcs2.aai(this.ggo);
        this.MessageDelegator.abd(gcs2);
    }

    private SFVector3 bxr() {
        if (this.ggn == null) {
            return null;
        }
        if (this.ggn.axi() == null) {
            return null;
        }
        if (this.ggn.axi().gdz() == null) {
            return null;
        }
        return this.ggn.axi().gdz().gaw();
    }
}

