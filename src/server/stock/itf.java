// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.event.SFGlobalEventSFX;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;

public class itf
extends esw
implements lct {
    private static final String mZ = "xml-files/server/globalevents/globalevents.xml";
    private boolean jfQ;
    private final List jfR = kvs.cgy();
    private final Map cMn = kvs.cgz();
    private boolean cIQ;
    private int jfS;

    public static XStream ms(boolean bl2) {
        XStream xStream = new XStream(new DomDriver());
        xStream.aliasType("SFGlobalEventSFX", SFGlobalEventSFX.class);
        xStream.aliasType("DayPeriod", SFGameTime$DayPeriods.class);
        xStream.registerConverter(new SFGlobalEventSFX(null));
        if (bl2) {
            xStream.setMode(1001);
        } else {
            xStream.setClassLoader(igi.iQm);
        }
        return xStream;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.cIQ && this.MessageDelegator.aKm().bkz().cjP() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            this.cIQ = true;
            if (!hip.bqA()) {
                hnq hnq2 = (hnq)this.MessageDelegator.a(11100, this.getGUID(), bvd.cWf);
                this.MessageDelegator.w(hnq2);
            } else {
                SFNodeInfo sFNodeInfo = new SFNodeInfo();
                sFNodeInfo.setNodeType("GameLogic");
                sFNodeInfo.setNodeID(300);
                SFNodeInfo[] sFNodeInfoArray = new SFNodeInfo[]{sFNodeInfo};
                gzc gzc2 = (gzc)this.MessageDelegator.a(11101, this.getGUID(), this.getGUID());
                gzc2.hOP = sFNodeInfoArray;
                this.receiveMessage(gzc2);
            }
        }
        if (this.jfQ) {
            return;
        }
        if (this.MessageDelegator.aKm().bkz().cjP() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING && !this.jfR.isEmpty()) {
            this.bIS();
            this.jfQ = true;
        }
    }

    public int bIR() {
        int n2 = ((SFNodeInfo)this.jfR.get((int)this.jfS)).NodeID;
        this.jfS = ++this.jfS >= this.jfR.size() ? 0 : this.jfS;
        return n2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11101: {
                this.a((gzc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void a(SFGlobalEvent sFGlobalEvent) {
        this.cMn.remove(sFGlobalEvent);
        this.bIT();
    }

    private void bIS() {
        XStream xStream = itf.ms(false);
        String string = null;
        try {
            string = kqo.qF(mZ);
            Object object = xStream.fromXML(string);
            this.cMn.putAll((Map)object);
            for (List list : this.cMn.values()) {
                for (SFGlobalEvent sFGlobalEvent : list) {
                    sFGlobalEvent.setGlobalEventManager(this);
                    sFGlobalEvent.setGUID(this.MessageDelegator.DT());
                    this.MessageDelegator.a(sFGlobalEvent);
                }
            }
        }
        catch (Exception exception) {
            System.err.println("Parsing of file 'xml-files/server/globalevents/globalevents.xml' failed.");
        }
    }

    private void a(gzc gzc2) {
        assert (gzc2.hOP != null);
        assert (gzc2.hOP.length > 0);
        ArrayList arrayList = kvs.cgy();
        for (SFNodeInfo sFNodeInfo : gzc2.hOP) {
            if (!sFNodeInfo.getNodeType().equals("GameLogic")) continue;
            arrayList.add(sFNodeInfo);
        }
        this.jfR.addAll(arrayList);
    }

    private void bIT() {
        XStream xStream = itf.ms(true);
        String string = xStream.toXML(this.cMn);
        Document document = jqv.pM(string);
        gbw.b(document, new jtz(hip.igT + mZ));
    }
}

