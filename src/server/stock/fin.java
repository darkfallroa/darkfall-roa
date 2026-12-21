// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class fin
extends esw
implements lct {
    private static final int gdu = 0;
    private final jbz RL = new jbz();
    private hfn gdv = null;
    private uc gdw = null;
    private yb gdx = null;
    public static final Map gdy = kvs.cgz();
    private double gdz = 0.0;
    private double gdA = 0.0;
    private static final boolean gdB = true;
    private double hT = 0.0;
    private double gdC = 0.1;
    private static final Map gdD = kvs.cgz();

    public fin() {
        hip.bqw();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 261: {
                this.a((khw)sFMiddlewareMessage);
                break;
            }
            case 260: {
                this.m((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(khw khw2) {
        if (this.MessageDelegator.aKm().bkz().cjP() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            dkh.c(5, "SFWebGateModule", "handleXMLDataMessage(): Ignoring xml message - module state is not == running");
            return;
        }
        String string = khw2.cbh();
        if (string == null) {
            assert (false);
            return;
        }
        SFGUID sFGUID = khw2.cC();
        if (sFGUID == null) {
            assert (false);
            return;
        }
        Map map2 = kvs.cgz();
        Document document = jqv.pM(string);
        if (document == null) {
            assert (false);
            return;
        }
        Node node = jqv.f("HTTPRequest", document);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = jqv.f("RemoteHost", node);
        if (node2 == null) {
            assert (false);
            return;
        }
        this.a(map2, node2);
        if (gdD.containsKey(map2.get(fin.iW("RemoteHost")))) {
            dkh.c(5, "SFWebGateModule", "handleXMLDataMessage() You can not make a request before  " + this.gdC + " ms from your last request");
            return;
        }
        gdD.put(map2.get(fin.iW("RemoteHost")), this.MessageDelegator.yx());
        Node node3 = jqv.f("RequestID", node);
        if (node3 == null) {
            assert (false);
            return;
        }
        this.a(map2, node3);
        Node node4 = jqv.f("RequestURI", node);
        if (node4 == null) {
            assert (false);
            return;
        }
        this.a(map2, node4);
        Node node5 = jqv.f("Parameters", node);
        if (node5 == null) {
            assert (false);
            return;
        }
        List list = jqv.h("Parameter", node5);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            Node node6 = (Node)list.get(i2);
            this.a(map2, node6);
        }
        this.c(map2, sFGUID);
    }

    private void a(Map map2, Node node) {
        assert (node != null);
        String string = node.getNodeName();
        String string2 = null;
        Node node2 = null;
        Node node3 = null;
        NamedNodeMap namedNodeMap = node.getAttributes();
        node3 = namedNodeMap.getNamedItem("Value");
        string2 = node3.getNodeValue();
        node2 = namedNodeMap.getNamedItem("Name");
        if (node2 != null) {
            String string3 = node2.getNodeValue();
            map2.put(string3, string2);
        } else {
            map2.put(string, string2);
        }
    }

    private void c(Map map2, SFGUID sFGUID) {
        String string;
        Object object;
        Iterator iterator = map2.entrySet().iterator();
        while (iterator.hasNext()) {
            object = iterator.next();
            string = (String)object.getValue();
            if (string != null) continue;
            dkh.c(5, this.getClass().getSimpleName(), "XMLMap value for " + (String)object.getKey() + " is null!Removed from Map.");
            iterator.remove();
        }
        object = SFWebGateRequestOwner.getValueByName((String)map2.get("RequestOwner"));
        if (object == null) {
            hee hee2;
            string = (String)map2.get("SessionKey");
            if (string != null && !string.trim().equals("") && (hee2 = this.RL.pg(string)) != null) {
                this.RL.pi(string);
                Collection collection = this.RL.kz(hee2.EC());
                if (collection == null || collection.isEmpty()) {
                    String string2 = String.valueOf(hee2.EC().getObjectSpaceGUID());
                    StringBuffer stringBuffer = new StringBuffer(string2.length());
                    stringBuffer.append(string2);
                }
            }
            this.gdv.a(map2, sFGUID, true);
            return;
        }
        switch (aq.bg[((Enum)object).ordinal()]) {
            case 1: {
                this.gdv.d(map2, sFGUID);
                return;
            }
            case 2: {
                if (!this.gdx.b(map2, sFGUID)) break;
                return;
            }
            case 3: {
                if (!this.gdw.a(map2, sFGUID)) break;
                return;
            }
        }
        this.gdv.a(map2, sFGUID, false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8713: {
                this.a((lgf)sFMessageBase);
                break;
            }
            case 11053: {
                this.a((fyh)sFMessageBase);
                break;
            }
            case 11054: {
                this.a((jhn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fyh fyh2) {
        String string = fyh2.OO;
        SFGUID sFGUID = fyh2.kT;
        this.RL.j(sFGUID, string);
    }

    private void a(jhn jhn2) {
        SFGUID sFGUID = jhn2.kT;
        this.RL.ky(sFGUID);
    }

    private void a(lgf lgf2) {
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.gA(this.gdw.getGUID());
        this.MessageDelegator.gA(this.gdx.getGUID());
        this.MessageDelegator.gA(this.gdv.getGUID());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.G(sFGameTime);
        this.F(sFGameTime);
        this.E(sFGameTime);
    }

    private void E(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.gdA < 15.0) {
            return;
        }
        this.RL.bOm();
        this.RL.bOl();
        this.gdA = sFGameTime.TotalTime;
    }

    private void F(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.gdz < 30.0) {
            return;
        }
        this.gdz = sFGameTime.TotalTime;
        List list = this.RL.bOp();
        if (list == null || list.isEmpty()) {
            return;
        }
        SFGUID sFGUID = null;
        Collection collection = null;
        ArrayList arrayList = kvs.Il(list.size());
        for (int i2 = 0; i2 < list.size(); ++i2) {
            sFGUID = bvd.jH((Integer)list.get(i2));
            collection = this.RL.kz(sFGUID);
            if (collection == null || collection.isEmpty()) continue;
            arrayList.add(list.get(i2));
        }
        if (!arrayList.isEmpty()) {
            list.removeAll(arrayList);
        }
        if (!list.isEmpty()) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i3 = 0; i3 < list.size(); ++i3) {
                if (stringBuffer.length() == 0) {
                    stringBuffer.append(list.get(i3));
                    continue;
                }
                stringBuffer.append("," + list.get(i3));
            }
            stringBuffer = null;
        }
        list = null;
        arrayList = null;
        collection = null;
        sFGUID = null;
    }

    private void G(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.hT < this.gdC) {
            return;
        }
        this.hT = sFGameTime.TotalTime;
        ArrayList arrayList = kvs.cgy();
        if (!gdD.isEmpty()) {
            for (String string : gdD.keySet()) {
                SFGameTime sFGameTime2 = (SFGameTime)gdD.get(string);
                if (!(sFGameTime.TotalTime - sFGameTime2.TotalTime >= this.gdC)) continue;
                arrayList.add(string);
            }
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                gdD.remove(arrayList.get(i2));
            }
        }
    }

    public static void iV(String string) {
        if (string == null) {
            return;
        }
        gdD.remove(string);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.gdv = new hfn(this.RL);
            this.gdv.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.gdv);
            this.gdw = new uc(this.RL);
            this.gdw.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.gdw);
            this.gdx = new yb(this.RL);
            this.gdx.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.gdx);
            jtz jtz2 = new jtz(hip.igT + hip.ikr);
            this.e(jtz2, hip.ikr);
            jtz jtz3 = new jtz(hip.igT + hip.iks);
            this.e(jtz3, hip.iks);
        }
    }

    private void m(ekn ekn2) {
        int n2 = ekn2.getContext();
        int n3 = ekn2.aDP().getErrorCode();
        String string = "Unknown";
        switch (n2) {
            case 0: {
                string = "Update Player Game State query";
            }
        }
        if (n3 != 0) {
            dkh.c(5, "SFWebGateModule", "handleMiddlewareSqlResultMessage() Query " + string + " failed!!!");
            assert (false);
        }
    }

    public static String iW(String string) {
        return string;
    }

    private void e(jtz jtz2, String string) {
        jtz[] jtzArray = jtz2.bUB();
        if (jtzArray == null) {
            dkh.c(5, "SFWebGateModule", "initialize() GamebrowserObjectsFiles == null");
            return;
        }
        if (jtzArray.length < 1) {
            dkh.c(5, "SFWebGateModule", "initialize() GamebrowserObjectsFiles length < 1");
            return;
        }
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            try {
                Node node;
                Node node2;
                String string2;
                Document document;
                if (!jtzArray[i2].isFile() || (document = jqv.pK(string + jtzArray[i2].getName())) == null || (string2 = jqv.dJ(node2 = jqv.f("ObjectName", node = jqv.f("RootNode", document)))) == null || string2.trim().equals("")) continue;
                gdy.put(string2, document);
                continue;
            }
            catch (kfc kfc2) {
                dkh.c(5, "SFWebGateModule", "initialize() Parse Document Exception  " + kfc2.getMessage() + " In File [" + jtzArray[i2] + "]");
            }
        }
    }
}

