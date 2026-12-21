// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.event;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.converters.MarshallingContext;
import com.thoughtworks.xstream.converters.UnmarshallingContext;
import com.thoughtworks.xstream.io.HierarchicalStreamReader;
import com.thoughtworks.xstream.io.HierarchicalStreamWriter;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.event.SFGlobalEventType;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;

@XStreamAlias(value="SFGlobalEventSFX")
public class SFGlobalEventSFX
extends SFGlobalEvent {
    private long Duration = 120000L;
    private long Frequency = 3000L;
    private int SpecialEffectType;
    private nir Rotation = new nir(0.0f, 0.0f, 0.0f, 1.0f);

    public SFGlobalEventSFX(SFGlobalEventType sFGlobalEventType) {
        super(sFGlobalEventType);
    }

    @Override
    public boolean canConvert(Class clazz) {
        return clazz.equals(SFGlobalEventSFX.class);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void doTick(SFGameTime sFGameTime) {
        void var8_10;
        long l = this.MessageDelegator.kbz().getTimeInMillis();
        if (this.EndingDate > 0L && this.EndingDate < l) {
            this.removeEvent();
        }
        if (this.NextActivationTime > l) {
            return;
        }
        if (l > this.NextActivationTime + this.Duration) {
            this.NextActivationTime += this.Interval;
            return;
        }
        if (l < this.ActualEventTime) {
            return;
        }
        double d = this.OneOff ? (double)this.Frequency : (double)this.Frequency + Math.random() * (double)this.Frequency;
        this.ActualEventTime = (long)((double)l + d);
        boolean bl = false;
        SFGameTime$DayPeriods sFGameTime$DayPeriods = sFGameTime.getDayPeriod();
        for (SFGameTime$DayPeriods sFGameTime$DayPeriods2 : this.InGameEventTimes) {
            if (sFGameTime$DayPeriods != sFGameTime$DayPeriods2) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return;
        }
        Object var8_7 = null;
        if (SFDarkfallConfig.sah()) {
            SFGUID sFGUID = net.bpfx;
        } else {
            int n = this.GlobalEventManager.eyb();
            SFGUID sFGUID = net.acu(net.bpfx, n);
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, (SFGUID)var8_10);
        gsk2.TargetPosition = this.Position;
        gsk2.TargetObjectGUID = null;
        gsk2.SourceObjectGUID = null;
        gsk2.SpecialEffectType = this.SpecialEffectType;
        gsk2.SourceRotation = this.Rotation;
        gsk2.ajtk |= 4;
        this.MessageDelegator.abd(gsk2);
    }

    public long getDuration() {
        return this.Duration;
    }

    public void setDuration(long l) {
        this.Duration = l;
    }

    public long getFrequency() {
        return this.Frequency;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setFrequency(long l) {
        this.Frequency = l;
    }

    public int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public void setSpecialEffectType(int n) {
        this.SpecialEffectType = n;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.OneOff) {
            this.Duration = 1000L;
            this.Frequency = this.Interval;
        }
        if (this.Duration > this.Interval) {
            this.removeEvent();
            return;
        }
    }

    @Override
    public void marshal(Object object, HierarchicalStreamWriter hierarchicalStreamWriter, MarshallingContext marshallingContext) {
        SFGlobalEventSFX sFGlobalEventSFX = (SFGlobalEventSFX)object;
        hierarchicalStreamWriter.addAttribute("VersionGlobalEventSFX", "0");
        super.marshal(sFGlobalEventSFX, hierarchicalStreamWriter, marshallingContext);
        String string = SFSpecialEffectConstants.cch(sFGlobalEventSFX.SpecialEffectType);
        this.writeNode("SFXName", string, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("Rotation", sFGlobalEventSFX.Rotation, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("Duration", sFGlobalEventSFX.Duration, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("Frequency", sFGlobalEventSFX.Frequency, hierarchicalStreamWriter, marshallingContext);
    }

    @Override
    public Object unmarshal(HierarchicalStreamReader hierarchicalStreamReader, UnmarshallingContext unmarshallingContext) {
        SFGlobalEventSFX sFGlobalEventSFX = (SFGlobalEventSFX)super.unmarshal(hierarchicalStreamReader, unmarshallingContext);
        if (sFGlobalEventSFX == null) {
            return null;
        }
        int n = Integer.valueOf(hierarchicalStreamReader.getAttribute("VersionGlobalEventSFX"));
        hierarchicalStreamReader.moveDown();
        String string = (String)unmarshallingContext.convertAnother(sFGlobalEventSFX, String.class);
        sFGlobalEventSFX.SpecialEffectType = SFSpecialEffectConstants.ago(string);
        if (sFGlobalEventSFX.SpecialEffectType == -1) {
            nhv.aav(5, this.getClass().getName(), "unmarshal() :speciale effect" + string + " not found!");
        }
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEventSFX.Rotation = (nir)unmarshallingContext.convertAnother(sFGlobalEventSFX, nir.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEventSFX.Duration = (Long)unmarshallingContext.convertAnother(sFGlobalEventSFX, Long.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEventSFX.Frequency = (Long)unmarshallingContext.convertAnother(sFGlobalEventSFX, Long.class);
        hierarchicalStreamReader.moveUp();
        if (n >= 1) {
            // empty if block
        }
        if (n >= 2) {
            // empty if block
        }
        return sFGlobalEventSFX;
    }

    @Override
    protected void removeEvent() {
        this.selfDestruct();
        this.GlobalEventManager.aaa(this);
        this.MessageDelegator.bel(this.GUID);
    }
}

