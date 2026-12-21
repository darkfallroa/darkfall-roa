// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.event;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.converters.Converter;
import com.thoughtworks.xstream.converters.MarshallingContext;
import com.thoughtworks.xstream.converters.UnmarshallingContext;
import com.thoughtworks.xstream.io.HierarchicalStreamReader;
import com.thoughtworks.xstream.io.HierarchicalStreamWriter;
import java.sql.Timestamp;
import java.util.Arrays;
import spenefett.gamelogic.framework.object.event.SFGlobalEventType;
import spenefett.util.SFGameTime$DayPeriods;
import spenefett.util.SFVector3;

@XStreamAlias(value="SFGlobalEvent")
public abstract class SFGlobalEvent
extends cgf
implements cgj,
Converter {
    private boolean TimersValidated;
    protected long ActualEventTime;
    protected long EndingDate;
    protected bsq GlobalEventManager;
    protected long Interval;
    protected long NextActivationTime;
    protected SFVector3 Position = new SFVector3();
    protected long StartingDate;
    protected final SFGlobalEventType Type;
    protected boolean OneOff;
    protected SFGameTime$DayPeriods[] InGameEventTimes = SFGameTime$DayPeriods.values();

    public SFGlobalEvent(SFGlobalEventType sFGlobalEventType) {
        this.Type = sFGlobalEventType;
    }

    public boolean isOneOff() {
        return this.OneOff;
    }

    public void setIsOneOff(boolean bl) {
        this.OneOff = bl;
    }

    public void setInGameEventTimes(SFGameTime$DayPeriods ... sFGameTime$DayPeriodsArray) {
        this.InGameEventTimes = Arrays.copyOf(sFGameTime$DayPeriodsArray, sFGameTime$DayPeriodsArray.length);
    }

    public SFGameTime$DayPeriods[] getInGameEventTimes() {
        return this.InGameEventTimes;
    }

    public long getEndingDate() {
        return this.EndingDate;
    }

    public long getInterval() {
        return this.Interval;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public long getStartingDate() {
        return this.StartingDate;
    }

    public SFGlobalEventType getType() {
        return this.Type;
    }

    @Deprecated
    public boolean initialiseEventTimers(long l, long l2, long l3) {
        this.StartingDate = l;
        this.EndingDate = l2;
        this.Interval = l3;
        return this.validateEventTimers();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (!this.validateEventTimers()) {
            this.removeEvent();
            return;
        }
        long l = this.MessageDelegator.kbz().getTimeInMillis();
        this.NextActivationTime = l <= this.StartingDate || this.Interval == 0L ? this.StartingDate : this.StartingDate + (long)(Math.floor((l - this.StartingDate) / this.Interval) * (double)this.Interval);
    }

    @Override
    public void marshal(Object object, HierarchicalStreamWriter hierarchicalStreamWriter, MarshallingContext marshallingContext) {
        SFGlobalEvent sFGlobalEvent = (SFGlobalEvent)object;
        hierarchicalStreamWriter.addAttribute("VersionGlobalEvent", "0");
        this.writeNode("EventType", (Object)sFGlobalEvent.Type, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("Position", sFGlobalEvent.Position, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("StartingDate", sFGlobalEvent.StartingDate, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("OneOff", sFGlobalEvent.OneOff, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("EndingDate", sFGlobalEvent.EndingDate, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("Interval", sFGlobalEvent.Interval, hierarchicalStreamWriter, marshallingContext);
        this.writeNode("InGameTimes", sFGlobalEvent.InGameEventTimes, hierarchicalStreamWriter, marshallingContext);
    }

    public void setEndingDate(long l) {
        this.EndingDate = l;
    }

    public void setGlobalEventManager(bsq bsq2) {
        this.GlobalEventManager = bsq2;
    }

    public void setInterval(long l) {
        this.Interval = l;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public void setStartingDate(long l) {
        this.StartingDate = l;
    }

    @Override
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        stringBuffer.append((Object)this.Type);
        stringBuffer.append(',');
        stringBuffer.append(new Timestamp(this.StartingDate).toString());
        stringBuffer.append(',');
        stringBuffer.append(new Timestamp(this.EndingDate).toString());
        stringBuffer.append(',');
        stringBuffer.append(this.Position.toString());
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    @Override
    public Object unmarshal(HierarchicalStreamReader hierarchicalStreamReader, UnmarshallingContext unmarshallingContext) {
        int n = Integer.valueOf(hierarchicalStreamReader.getAttribute("VersionGlobalEvent"));
        hierarchicalStreamReader.moveDown();
        SFGlobalEventType sFGlobalEventType = SFGlobalEventType.valueOf(hierarchicalStreamReader.getValue());
        hierarchicalStreamReader.moveUp();
        if (sFGlobalEventType == null) {
            return null;
        }
        SFGlobalEvent sFGlobalEvent = bso.aaa(sFGlobalEventType);
        hierarchicalStreamReader.moveDown();
        sFGlobalEvent.Position = (SFVector3)unmarshallingContext.convertAnother(sFGlobalEvent, SFVector3.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEvent.StartingDate = (Long)unmarshallingContext.convertAnother(sFGlobalEvent, Long.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEvent.OneOff = (Boolean)unmarshallingContext.convertAnother(sFGlobalEvent, Boolean.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEvent.EndingDate = (Long)unmarshallingContext.convertAnother(sFGlobalEvent, Long.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEvent.Interval = (Long)unmarshallingContext.convertAnother(sFGlobalEvent, Long.class);
        hierarchicalStreamReader.moveUp();
        hierarchicalStreamReader.moveDown();
        sFGlobalEvent.InGameEventTimes = (SFGameTime$DayPeriods[])unmarshallingContext.convertAnother(sFGlobalEvent, SFGameTime$DayPeriods[].class);
        hierarchicalStreamReader.moveUp();
        if (n >= 1) {
            // empty if block
        }
        if (n >= 2) {
            // empty if block
        }
        return sFGlobalEvent;
    }

    private boolean validateEventTimers() {
        if (this.TimersValidated) {
            return true;
        }
        if (this.EndingDate > 0L) {
            if (this.StartingDate > this.EndingDate) {
                return false;
            }
            if (this.StartingDate + this.Interval > this.EndingDate) {
                return false;
            }
        }
        this.TimersValidated = true;
        return true;
    }

    protected abstract void removeEvent();

    protected void writeNode(String string, Object object, HierarchicalStreamWriter hierarchicalStreamWriter, MarshallingContext marshallingContext) {
        hierarchicalStreamWriter.startNode(string);
        marshallingContext.convertAnother(object);
        hierarchicalStreamWriter.endNode();
    }
}

