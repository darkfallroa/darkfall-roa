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
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;

@XStreamAlias(value="SFGlobalEventSFX")
public class SFGlobalEventSFX
extends SFGlobalEvent {
    private long Duration = 120000L;
    private long Frequency = 3000L;
    private int SpecialEffectType;
    private jei Rotation = new jei(0.0f, 0.0f, 0.0f, 1.0f);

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
        long l2 = this.MessageDelegator.aKo().getTimeInMillis();
        if (this.EndingDate > 0L && this.EndingDate < l2) {
            this.removeEvent();
        }
        if (this.NextActivationTime > l2) {
            return;
        }
        if (l2 > this.NextActivationTime + this.Duration) {
            this.NextActivationTime += this.Interval;
            return;
        }
        if (l2 < this.ActualEventTime) {
            return;
        }
        double d2 = this.OneOff ? (double)this.Frequency : (double)this.Frequency + Math.random() * (double)this.Frequency;
        this.ActualEventTime = (long)((double)l2 + d2);
        boolean bl2 = false;
        SFGameTime$DayPeriods sFGameTime$DayPeriods = sFGameTime.getDayPeriod();
        for (SFGameTime$DayPeriods sFGameTime$DayPeriods2 : this.InGameEventTimes) {
            if (sFGameTime$DayPeriods != sFGameTime$DayPeriods2) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        Object var8_7 = null;
        if (hip.bqA()) {
            SFGUID sFGUID = bvd.cZc;
        } else {
            int n2 = this.GlobalEventManager.bIR();
            SFGUID sFGUID = bvd.i(bvd.cZc, n2);
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, (SFGUID)var8_10);
        gmp2.TargetPosition = this.Position;
        gmp2.TargetObjectGUID = null;
        gmp2.SourceObjectGUID = null;
        gmp2.SpecialEffectType = this.SpecialEffectType;
        gmp2.SourceRotation = this.Rotation;
        gmp2.hsW |= 4;
        this.MessageDelegator.w(gmp2);
    }

    public long getDuration() {
        return this.Duration;
    }

    public void setDuration(long l2) {
        this.Duration = l2;
    }

    public long getFrequency() {
        return this.Frequency;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setFrequency(long l2) {
        this.Frequency = l2;
    }

    public int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public void setSpecialEffectType(int n2) {
        this.SpecialEffectType = n2;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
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
        String string = lut.N(sFGlobalEventSFX.SpecialEffectType);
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
        int n2 = Integer.valueOf(hierarchicalStreamReader.getAttribute("VersionGlobalEventSFX"));
        hierarchicalStreamReader.moveDown();
        String string = (String)unmarshallingContext.convertAnother(sFGlobalEventSFX, String.class);
        sFGlobalEventSFX.SpecialEffectType = lut.Q(string);
        if (sFGlobalEventSFX.SpecialEffectType == -1) {
            dkh.c(5, this.getClass().getName(), "unmarshal() :speciale effect" + string + " not found!");
        }
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEventSFX.Rotation = (jei)unmarshallingContext.convertAnother(sFGlobalEventSFX, jei.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEventSFX.Duration = (Long)unmarshallingContext.convertAnother(sFGlobalEventSFX, Long.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEventSFX.Frequency = (Long)unmarshallingContext.convertAnother(sFGlobalEventSFX, Long.class);
        hierarchicalStreamReader.moveUp();
        if (n2 >= 1) {
            // empty if block
        }
        if (n2 >= 2) {
            // empty if block
        }
        return sFGlobalEventSFX;
    }

    @Override
    protected void removeEvent() {
        this.selfDestruct();
        this.GlobalEventManager.a(this);
        this.MessageDelegator.gA(this.GUID);
    }
}

