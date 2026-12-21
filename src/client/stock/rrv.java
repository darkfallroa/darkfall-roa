// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class rrv
extends cgf
implements dfk {
    public static final String cqkf = "SFTriggerVolume";
    private static final float cqkg = 0.1f;
    private static final double cqkh = 1.0;
    private final SFTriggerVolumeDefinition cqki;
    private dfl cqkj = null;
    private double cqkk = 0.0;
    private final Map cqkl = ner.rzk();
    private final Set cqkm = ner.rzl();

    public rrv(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        this.cqki = sFTriggerVolumeDefinition;
    }

    public SFTriggerVolumeDefinition xqj() {
        return this.cqki;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cqkj = new dfl(0.1f, this.cqki.xqm(), this.cqki.Position, this);
        this.cqkj.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cqkj);
        nhv.aav(3, cqkf, "initialize() Armed " + String.valueOf(this.cqki));
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.cqkj != null && this.cqkj.getGUID() != null) {
            this.MessageDelegator.aoi(this.cqkj.getGUID());
        }
        this.cqkj = null;
        this.cqkm.clear();
        this.cqkl.clear();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.cqki.Enabled) {
            return;
        }
        if (this.cqkm.isEmpty()) {
            return;
        }
        if (sFGameTime.TotalTime < this.cqkk) {
            return;
        }
        this.cqkk = sFGameTime.TotalTime + 1.0;
        Iterator iterator = new ArrayList(this.cqkm).iterator();
        while (iterator.hasNext()) {
            this.aaa((SFGUID)iterator.next(), sFGameTime);
        }
    }

    private void aaa(SFGUID sFGUID, SFGameTime sFGameTime) {
        if (sFGUID == null) {
            return;
        }
        Double d = (Double)this.cqkl.get(sFGUID);
        if (d != null && sFGameTime.TotalTime < d) {
            return;
        }
        aiq aiq2 = this.bxr(sFGUID);
        if (aiq2 == null) {
            return;
        }
        if (!aiq2.aaa(this.cqki)) {
            return;
        }
        if (this.cqki.cqlf > 0.0f) {
            this.cqkl.put(sFGUID, sFGameTime.TotalTime + (double)this.cqki.cqlf);
        }
        nhv.aav(3, cqkf, "checkPlayer() Volume [" + this.cqki.Name + "] fired for " + String.valueOf(sFGUID));
    }

    private aiq bxr(SFGUID sFGUID) {
        if (this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            return null;
        }
        if (!(sFObject instanceof aiq)) {
            nhv.aav(5, cqkf, "findLocalPSO() " + String.valueOf(sFGUID) + " is not a PSO but a " + sFObject.getClass().getSimpleName());
            return null;
        }
        return (aiq)sFObject;
    }

    @Override
    public void avo(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.cqkm.add(sFGUID);
        if (this.cqki.Enabled && this.MessageDelegator != null) {
            this.aaa(sFGUID, this.MessageDelegator.fcs());
        }
    }

    @Override
    public void avp(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.cqkm.remove(sFGUID);
        this.cqkl.remove(sFGUID);
    }

    @Override
    public void aas(Collection collection) {
        this.cqkm.clear();
        this.cqkl.clear();
    }
}

