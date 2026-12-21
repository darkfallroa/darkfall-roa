// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;

public class bsq
extends cgf
implements cgj {
    private static final String mty = "xml-files/server/globalevents/globalevents.xml";
    private boolean mtz;
    private final List mua = ner.rzj();
    private final Map mub = ner.rzk();
    private boolean muc;
    private int mud;

    public static XStream ajk(boolean bl) {
        XStream xStream = new XStream(new DomDriver());
        xStream.aliasType("SFGlobalEventSFX", SFGlobalEventSFX.class);
        xStream.aliasType("DayPeriod", SFGameTime$DayPeriods.class);
        xStream.registerConverter(new SFGlobalEventSFX(null));
        if (bl) {
            xStream.setMode(1001);
        } else {
            xStream.setClassLoader(NativeClassLoader.Instance);
        }
        return xStream;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.muc && this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            this.muc = true;
            if (!SFDarkfallConfig.sah()) {
                gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
                this.MessageDelegator.abd(gyb2);
            } else {
                SFNodeInfo sFNodeInfo = new SFNodeInfo();
                sFNodeInfo.setNodeType("GameLogic");
                sFNodeInfo.setNodeID(300);
                SFNodeInfo[] sFNodeInfoArray = new SFNodeInfo[]{sFNodeInfo};
                gyc gyc2 = (gyc)this.MessageDelegator.aap(11101, this.getGUID(), this.getGUID());
                gyc2.akco = sFNodeInfoArray;
                this.receiveMessage(gyc2);
            }
        }
        if (this.mtz) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING && !this.mua.isEmpty()) {
            this.eyc();
            this.mtz = true;
        }
    }

    public int eyb() {
        int n = ((SFNodeInfo)this.mua.get((int)this.mud)).NodeID;
        this.mud = ++this.mud >= this.mua.size() ? 0 : this.mud;
        return n;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11101: {
                this.aaa((gyc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(SFGlobalEvent sFGlobalEvent) {
        this.mub.remove(sFGlobalEvent);
        this.eyd();
    }

    private void eyc() {
        XStream xStream = bsq.ajk(false);
        String string = null;
        try {
            string = lqq.bex(mty);
            Object object = xStream.fromXML(string);
            this.mub.putAll((Map)object);
            for (List list : this.mub.values()) {
                for (SFGlobalEvent sFGlobalEvent : list) {
                    sFGlobalEvent.setGlobalEventManager(this);
                    sFGlobalEvent.setGUID(this.MessageDelegator.kbu());
                    this.MessageDelegator.aaa(sFGlobalEvent);
                }
            }
        }
        catch (Exception exception) {
            System.err.println("Parsing of file 'xml-files/server/globalevents/globalevents.xml' failed.");
        }
    }

    private void aaa(gyc gyc2) {
        assert (gyc2.akco != null);
        assert (gyc2.akco.length > 0);
        ArrayList arrayList = ner.rzj();
        for (SFNodeInfo sFNodeInfo : gyc2.akco) {
            if (!sFNodeInfo.getNodeType().equals("GameLogic")) continue;
            arrayList.add(sFNodeInfo);
        }
        this.mua.addAll(arrayList);
    }

    private void eyd() {
        XStream xStream = bsq.ajk(true);
        String string = xStream.toXML(this.mub);
        Document document = lrq.bfy(string);
        lrr.aaa(document, new lqo(SFDarkfallConfig.bprh + mty));
    }
}

