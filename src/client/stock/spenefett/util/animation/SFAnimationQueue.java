// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.animation;

import java.util.Iterator;
import java.util.Set;
import spenefett.util.SFGameTime;
import spenefett.util.animation.SFAnimationQueue$QueueTypes;
import spenefett.util.animation.SFAnimationStateManipulator;
import spenefett.util.animation.SFAnimationStateManipulator$AnimStateTypes;

public class SFAnimationQueue {
    private SFAnimationQueue$QueueTypes bugk;
    private boolean abf = false;
    private Set bugl = ner.rzu();
    private final double bugm = 0.005;

    public SFAnimationQueue(SFAnimationQueue$QueueTypes sFAnimationQueue$QueueTypes) {
        this.bugk = sFAnimationQueue$QueueTypes;
    }

    public SFAnimationStateManipulator acv(SFGameTime sFGameTime) {
        if (this.bugl.isEmpty()) {
            return null;
        }
        Iterator iterator = this.bugl.iterator();
        while (iterator.hasNext()) {
            SFAnimationStateManipulator sFAnimationStateManipulator = (SFAnimationStateManipulator)iterator.next();
            if (!(sFAnimationStateManipulator.buhv <= sFGameTime.TotalTime + 0.005)) continue;
            if (this.abf) {
                nhv.aav(0, this.getClass().getName(), "getNextAnimation() : Found Pending Animation to Start. QueType = " + String.valueOf((Object)this.bugk) + ", StartTime = " + sFAnimationStateManipulator.buhv + ", CurrentTime = " + sFGameTime.TotalTime + ", Animation = " + String.valueOf(sFAnimationStateManipulator));
            }
            iterator.remove();
            return sFAnimationStateManipulator;
        }
        return null;
    }

    public int snx() {
        return this.bugl.size();
    }

    public void aac(SFAnimationStateManipulator sFAnimationStateManipulator) {
        if (this.abf) {
            nhv.aav(0, this.getClass().getSimpleName(), "addAnimationWithStartTime() : Adding State to Queue = " + String.valueOf(sFAnimationStateManipulator));
        }
        this.bugl.add(sFAnimationStateManipulator);
    }

    public void aad(SFAnimationStateManipulator sFAnimationStateManipulator) {
        if (this.bugk == SFAnimationQueue$QueueTypes.PARTIAL) {
            return;
        }
        if (this.bugl.isEmpty()) {
            return;
        }
        if (sFAnimationStateManipulator.buhu != SFAnimationStateManipulator$AnimStateTypes.PRIMARY) {
            return;
        }
        for (SFAnimationStateManipulator sFAnimationStateManipulator2 : this.bugl) {
            if (sFAnimationStateManipulator2.buhu != SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL && sFAnimationStateManipulator2.buhu != SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL) continue;
            if (this.abf) {
                nhv.aav(0, this.getClass().getSimpleName(), "addAnimationWithStartTime() : RemovePartial in Queue! Changing Primary anim to removePartial");
            }
            sFAnimationStateManipulator.buhu = SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL;
            break;
        }
    }

    public void pkh() {
        if (this.abf) {
            nhv.aav(4, this.getClass().getSimpleName(), "clearQueue() : Type = " + String.valueOf((Object)this.bugk));
        }
        if (this.bugl.isEmpty()) {
            return;
        }
        if (this.abf) {
            nhv.aav(0, this.getClass().getSimpleName(), "clearQueue() : Queue size = " + this.bugl.size());
            for (SFAnimationStateManipulator sFAnimationStateManipulator : this.bugl) {
                nhv.aav(0, this.getClass().getSimpleName(), "clearQueue() : Removing: " + String.valueOf(sFAnimationStateManipulator));
            }
        }
        this.bugl.clear();
    }

    public SFAnimationStateManipulator aaa(SFAnimationStateManipulator sFAnimationStateManipulator, SFGameTime sFGameTime, neg neg2, nni nni2, nno nno2) {
        double d;
        Object object;
        nnh nnh2 = null;
        double d2 = sFGameTime.TotalTime;
        if (!this.bugl.isEmpty()) {
            object = this.bugl.iterator();
            int n = 0;
            while (object.hasNext()) {
                SFAnimationStateManipulator sFAnimationStateManipulator2 = (SFAnimationStateManipulator)object.next();
                if (sFAnimationStateManipulator2.buhv > sFGameTime.TotalTime + 0.005 && n == 0) {
                    d2 = sFAnimationStateManipulator2.buhv;
                    nnh2 = nni2.dzd(sFAnimationStateManipulator2.buhd);
                    if (this.abf) {
                        nhv.aav(0, this.getClass().getName(), "queueAnimation() : LatestStarting Anim at index[" + n + "] Set [" + sFAnimationStateManipulator2.buhd + "] has StartTime = " + sFAnimationStateManipulator2.buhv);
                    }
                    break;
                }
                ++n;
            }
        } else {
            nnh2 = nni2.dzd(sFAnimationStateManipulator.buhd);
        }
        if (nnh2 == null) {
            nhv.aav(5, this.getClass().getName(), "queueAnimation() : NewAnimation state [" + sFAnimationStateManipulator.buhd + "] is invalid!");
            return null;
        }
        object = null;
        double d3 = 0.0;
        if (!nnh2.soj()) {
            object = neg2.booy;
            d3 = neg2.bopa;
        } else {
            object = neg2.booz;
            d3 = neg2.bopb;
        }
        if (object == null) {
            return sFAnimationStateManipulator;
        }
        if (d2 != sFGameTime.TotalTime) {
            if (this.abf) {
                nhv.aav(5, this.getClass().getSimpleName(), "queueAnimation() : THERE is something in the Queue? Size = " + this.bugl.size() + ", AbsReference will be used!");
            }
            d3 = d2;
        }
        nnn nnn2 = nno2.aaa(true, nnh2, neg2);
        double d4 = 0.0;
        if (((nnh)object).kps() != 0.0f && sFAnimationStateManipulator.Speed != 0.0f) {
            d4 = (double)(((nnh)object).sok() / (((nnh)object).kps() * neg2.blvq)) - nnn2.spt() * 2.0;
            if (this.abf) {
                nhv.aav(0, this.getClass().getSimpleName(), "queueAnimation() : DelayValue = " + d4 + ", AnimLength = " + ((nnh)object).sok() + ", TrackSpeed = " + ((nnh)object).kps() + ", SpeedMultiuplier = " + neg2.blvq);
            }
        }
        if (d4 < 0.0) {
            d4 = 0.0;
        }
        if ((d = d3 + d4) < sFGameTime.TotalTime) {
            if (this.abf) {
                nhv.aav(0, this.getClass().getName(), "queueAnimation() : DelayTime < CurrentTime, so starting queued anim NOW.");
            }
            return sFAnimationStateManipulator;
        }
        sFAnimationStateManipulator.buhv = d3 + d4;
        boolean bl = this.bugl.add(sFAnimationStateManipulator);
        if (this.abf) {
            nhv.aav(0, this.getClass().getSimpleName(), "queueAnimation() : Result of QueueAdd = " + bl + ", DelayValue = " + d4 + ", StartTime = " + d + ", Current TotalTime  =" + sFGameTime.TotalTime);
        }
        return null;
    }

    public void bpr(boolean bl) {
        this.abf = bl;
    }
}

