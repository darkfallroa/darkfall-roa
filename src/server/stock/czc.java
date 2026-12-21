// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.util.SFGameTime;
import spenefett.util.animation.SFAnimationQueue$QueueTypes;
import spenefett.util.animation.SFAnimationStateManipulator$AnimStateTypes;

public class czc {
    private SFAnimationQueue$QueueTypes ehZ;
    private boolean bX = false;
    private Set eia = kvs.cgK();
    private final double eib = 0.005;

    public czc(SFAnimationQueue$QueueTypes queueTypes) {
        this.ehZ = queueTypes;
    }

    public jth C(SFGameTime sFGameTime) {
        if (this.eia.isEmpty()) {
            return null;
        }
        Iterator iterator = this.eia.iterator();
        while (iterator.hasNext()) {
            jth jth2 = (jth)iterator.next();
            if (!(jth2.jQi <= sFGameTime.TotalTime + 0.005)) continue;
            if (this.bX) {
                dkh.c(0, this.getClass().getName(), "getNextAnimation() : Found Pending Animation to Start. QueType = " + (Object)((Object)this.ehZ) + ", StartTime = " + jth2.jQi + ", CurrentTime = " + sFGameTime.TotalTime + ", Animation = " + jth2);
            }
            iterator.remove();
            return jth2;
        }
        return null;
    }

    public int getQueueLength() {
        return this.eia.size();
    }

    public void a(jth jth2) {
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "addAnimationWithStartTime() : Adding State to Queue = " + jth2);
        }
        this.eia.add(jth2);
    }

    public void b(jth jth2) {
        if (this.ehZ == SFAnimationQueue$QueueTypes.PARTIAL) {
            return;
        }
        if (this.eia.isEmpty()) {
            return;
        }
        if (jth2.jQh != SFAnimationStateManipulator$AnimStateTypes.PRIMARY) {
            return;
        }
        for (jth jth3 : this.eia) {
            if (jth3.jQh != SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL && jth3.jQh != SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL) continue;
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "addAnimationWithStartTime() : RemovePartial in Queue! Changing Primary anim to removePartial");
            }
            jth2.jQh = SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL;
            break;
        }
    }

    public void amp() {
        if (this.bX) {
            dkh.c(4, this.getClass().getSimpleName(), "clearQueue() : Type = " + (Object)((Object)this.ehZ));
        }
        if (this.eia.isEmpty()) {
            return;
        }
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "clearQueue() : Queue size = " + this.eia.size());
            for (jth jth2 : this.eia) {
                dkh.c(0, this.getClass().getSimpleName(), "clearQueue() : Removing: " + jth2);
            }
        }
        this.eia.clear();
    }

    public jth a(jth jth2, SFGameTime sFGameTime, igo igo2, jny jny2, ijv ijv2) {
        double d2;
        Object object;
        hb hb2 = null;
        double d3 = sFGameTime.TotalTime;
        if (!this.eia.isEmpty()) {
            object = this.eia.iterator();
            int n2 = 0;
            while (object.hasNext()) {
                jth jth3 = (jth)object.next();
                if (jth3.jQi > sFGameTime.TotalTime + 0.005 && n2 == 0) {
                    d3 = jth3.jQi;
                    hb2 = jny2.FF(jth3.lW);
                    if (this.bX) {
                        dkh.c(0, this.getClass().getName(), "queueAnimation() : LatestStarting Anim at index[" + n2 + "] Set [" + jth3.lW + "] has StartTime = " + jth3.jQi);
                    }
                    break;
                }
                ++n2;
            }
        } else {
            hb2 = jny2.FF(jth2.lW);
        }
        if (hb2 == null) {
            dkh.c(5, this.getClass().getName(), "queueAnimation() : NewAnimation state [" + jth2.lW + "] is invalid!");
            return null;
        }
        object = null;
        double d4 = 0.0;
        if (!hb2.isPartial()) {
            object = igo2.iQE;
            d4 = igo2.iQG;
        } else {
            object = igo2.iQF;
            d4 = igo2.iQH;
        }
        if (object == null) {
            return jth2;
        }
        if (d3 != sFGameTime.TotalTime) {
            if (this.bX) {
                dkh.c(5, this.getClass().getSimpleName(), "queueAnimation() : THERE is something in the Queue? Size = " + this.eia.size() + ", AbsReference will be used!");
            }
            d4 = d3;
        }
        hsb hsb2 = ijv2.a(true, hb2, igo2);
        double d5 = 0.0;
        if (((hb)object).dP() != 0.0f && jth2.Speed != 0.0f) {
            d5 = (double)(((hb)object).fl() / (((hb)object).dP() * igo2.iQI)) - hsb2.axw() * 2.0;
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "queueAnimation() : DelayValue = " + d5 + ", AnimLength = " + ((hb)object).fl() + ", TrackSpeed = " + ((hb)object).dP() + ", SpeedMultiuplier = " + igo2.iQI);
            }
        }
        if (d5 < 0.0) {
            d5 = 0.0;
        }
        if ((d2 = d4 + d5) < sFGameTime.TotalTime) {
            if (this.bX) {
                dkh.c(0, this.getClass().getName(), "queueAnimation() : DelayTime < CurrentTime, so starting queued anim NOW.");
            }
            return jth2;
        }
        jth2.jQi = d4 + d5;
        boolean bl2 = this.eia.add(jth2);
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "queueAnimation() : Result of QueueAdd = " + bl2 + ", DelayValue = " + d5 + ", StartTime = " + d2 + ", Current TotalTime  =" + sFGameTime.TotalTime);
        }
        return null;
    }

    public void fa(boolean bl2) {
        this.bX = bl2;
    }
}

