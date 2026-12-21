// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Result;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class hot
extends esw
implements lct {
    private DocumentBuilder itx;
    private Transformer ity;
    private Map itz = kvs.cgz();
    private Map itA = kvs.cgz();
    private Set itB = kvs.cgK();
    private Map itC = kvs.cgz();
    private krk boi = null;
    private eka cRE = null;
    private boolean vJ = true;

    String[] btJ() {
        return this.itz.keySet().toArray(new String[0]);
    }

    SFExternalCommandManager$AccessLevel me(String string) {
        return (SFExternalCommandManager$AccessLevel)((Object)this.itA.get(string));
    }

    private void btK() {
        this.a(SFExternalCommandManager$AccessLevel.User, "sample", lu.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "disconnectclients", lhf.class);
        this.a(SFExternalCommandManager$AccessLevel.User, "list_commands", eeu.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "list_players", jmp.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "loginreq_set", cix.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "loginreq_query", cix.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "trafficmonitor_start", lzv.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "trafficmonitor_stop", lzv.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_start", jnd.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_stop", jnd.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_param", jnd.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_info", axj.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "admin_sendglobal_onscreen_message", fee.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "admin_sendpersonal_onscreen_message", hnp.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "admin_sendglobal_message", lrq.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "ai_config", gdc.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "spawn_watch", isn.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "resource_give_player", gic.class);
        this.a(SFExternalCommandManager$AccessLevel.Manager, "resource_give_character", lse.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "streamchat_start", bbm.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "streamchat_stop", bbm.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "print_objects", eam.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "engine_distr_test", lyy.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "engine_distr_test_params", cqv.class);
        this.a(kj.qp, "fetchbindstoneposition", kj.class);
        this.a(lqm.qp, lqm.cRD[0], lqm.class);
        this.a(lqm.qp, lqm.cRD[1], lqm.class);
        this.a(bup.qp, bup.cRD[0], bup.class);
        this.a(bup.qp, bup.cRD[1], bup.class);
        this.a(hcp.qp, "getplayerspawnposition", hcp.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "count_objects_on_nodes", jil.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "skill_level_set_player", fat.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "city_admin_management", gfb.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "attribute_value_set_player", fha.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "save_all", dos.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "yield", lxh.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "subscriptionproperty", fkc.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "submonitor_start", daj.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "submonitor_stop", daj.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "cf_configure", gcy.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "cf_execute", gcy.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "cf_quarantine", gcy.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "cf_add", gcy.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "cf_remove", gcy.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "cf_replace", gcy.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "unspawn_all", byq.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "weather_manager", ebu.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "conquest_extend_timers", fzt.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "update_shutdown_info", kty.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "alloc_dump", gyd.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "alloc_stats", gyd.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "persistence_get", csj.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "persistence_set", csj.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "abort_clan_challenge", imw.class);
        this.a(SFExternalCommandManager$AccessLevel.Admin, "remove_player_from_clan", cpn.class);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.boi != null) {
            this.MessageDelegator.bv(this.boi.getGUID());
            this.boi = null;
        }
    }

    public hot() {
        try {
            this.itx = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            this.ity = TransformerFactory.newInstance().newTransformer();
        }
        catch (Exception exception) {
            this.itx = null;
            this.ity = null;
        }
        this.btK();
    }

    private void a(SFExternalCommandManager$AccessLevel sFExternalCommandManager$AccessLevel, String string, Class clazz) {
        assert (!this.itz.containsKey(string));
        this.itz.put(string, clazz);
        this.itA.put(string, sFExternalCommandManager$AccessLevel);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.itB.isEmpty()) {
            for (SFGUID sFGUID : this.itB) {
                this.MessageDelegator.bv(sFGUID);
            }
            this.itB.clear();
        }
        if (this.vJ) {
            this.boi = new krk();
            this.boi.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.boi);
            jmp.boi = this.boi;
            axj.boi = this.boi;
            jnd.boi = this.boi;
            gdc.boi = this.boi;
            isn.boi = this.boi;
            gcy.boi = this.boi;
            this.cRE = new eka();
            this.cRE.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.cRE);
            lqm.cRE = this.cRE;
            bup.cRE = this.cRE;
            this.vJ = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6159: 
            case 11075: 
            case 11077: {
                this.boi.receiveMessage(sFMessageBase);
                break;
            }
            case 11059: {
                this.boi.receiveMessage(sFMessageBase);
                if (czv.eiO == null) break;
                czv.eiO.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.b((dky)sFMiddlewareMessage);
                break;
            }
            case 271: {
                this.a((dke)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    void b(dky dky2) {
        if (this.itC.get(dky2.euc) == null) {
            return;
        }
        LinkedList linkedList = kvs.cgD();
        linkedList.addAll((Collection)this.itC.get(dky2.euc));
        for (awl awl2 : linkedList) {
            awl2.FR();
        }
    }

    void a(awl awl2, String string) {
        this.itB.add(awl2.getGUID());
        this.b(awl2.bmL, awl2.bmM, awl2.bmJ, string);
        Set set = (Set)this.itC.get(awl2.bmL);
        if (set == null || !set.contains(awl2)) {
            return;
        }
        set.remove(awl2);
        if (set.isEmpty()) {
            this.itC.remove(awl2.bmL);
        }
    }

    void a(awl awl2) {
        this.itB.add(awl2.getGUID());
        Set set = (Set)this.itC.get(awl2.bmL);
        if (set == null || !set.contains(awl2)) {
            return;
        }
        set.remove(awl2);
        if (set.isEmpty()) {
            this.itC.remove(awl2.bmL);
        }
    }

    private void b(SFGUID sFGUID, String string, String string2, String string3) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("Error", string3);
        this.a(sFGUID, string, string2, treeMap);
    }

    void a(SFGUID sFGUID, String string, String string2, Map map2) {
        Object object2;
        daf daf2 = (daf)this.MessageDelegator.b(272, this.getGUID(), sFGUID);
        Document document = this.itx.newDocument();
        Element element = document.createElement("Response");
        document.appendChild(element);
        Element element2 = document.createElement("Command");
        if (string != null) {
            element2.setAttribute("Name", string);
        }
        if (string2 != null) {
            element2.setAttribute("ID", string2);
        }
        element.appendChild(element2);
        for (Object object2 : map2.keySet()) {
            element2 = document.createElement("Result");
            element2.setAttribute("Name", (String)object2);
            element2.setAttribute("Value", (String)map2.get(object2));
            element.appendChild(element2);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        object2 = new StreamResult(byteArrayOutputStream);
        DOMSource dOMSource = new DOMSource(document);
        try {
            this.ity.reset();
            this.ity.setOutputProperty("indent", "yes");
            this.ity.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            this.ity.setOutputProperty("encoding", "UTF-8");
            this.ity.setOutputProperty("omit-xml-declaration", "no");
            this.ity.transform(dOMSource, (Result)object2);
            byteArrayOutputStream.flush();
        }
        catch (Throwable throwable) {
            return;
        }
        daf2.XML = new String(byteArrayOutputStream.toByteArray(), Charset.forName("UTF-8"));
        this.MessageDelegator.b(daf2);
    }

    private void a(dke dke2) {
        Class clazz;
        Object object;
        Object object2;
        InputSource inputSource;
        Document document;
        if (dke2.XML == null) {
            this.b(dke2.cC(), null, null, "XML is null");
            assert (false);
            return;
        }
        if (this.itx == null) {
            this.b(dke2.cC(), null, null, "Builder is null");
            assert (false);
        }
        if ((document = this.a(inputSource = new InputSource(new ByteArrayInputStream(dke2.XML.getBytes())))) == null) {
            this.b(dke2.cC(), null, null, "Could not parse XML");
            return;
        }
        NodeList nodeList = document.getElementsByTagName("Command");
        if (nodeList == null || nodeList.getLength() != 1) {
            this.b(dke2.cC(), null, null, "Malformed XML, no or multiple Command elements");
            return;
        }
        Element element = (Element)nodeList.item(0);
        if (!element.hasAttribute("Name")) {
            this.b(dke2.cC(), null, null, "Malformed XML, Command element has no Name attribute");
            return;
        }
        String string = element.getAttribute("Name");
        String string2 = element.getAttribute("ID");
        nodeList = document.getElementsByTagName("Param");
        TreeMap treeMap = kvs.cgJ();
        if (nodeList != null) {
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                element = (Element)nodeList.item(i2);
                if (!element.hasAttribute("Name")) {
                    this.b(dke2.cC(), string, string2, "Malformed XML, Param element without Name attribute");
                    return;
                }
                if (!element.hasAttribute("Value")) {
                    this.b(dke2.cC(), string, string2, "Malformed XML, Param element without Value attribute");
                    return;
                }
                object2 = element.getAttribute("Name");
                object = element.getAttribute("Value");
                if (treeMap.containsKey(object2)) {
                    this.b(dke2.cC(), string, string2, "Malformed XML, duplicate Param '" + (String)object2 + "'");
                    return;
                }
                treeMap.put(object2, object);
            }
        }
        if ((clazz = (Class)this.itz.get(string)) == null) {
            this.b(dke2.cC(), string, string2, "No handler registered for '" + string + "'");
            return;
        }
        object2 = (SFExternalCommandManager$AccessLevel)((Object)this.itA.get(string));
        if (object2 == null) {
            object2 = SFExternalCommandManager$AccessLevel.Admin;
        }
        if (dke2.O < object2.ordinal()) {
            this.b(dke2.cC(), string, string2, "No handler registered for '" + string + "'");
            return;
        }
        object = null;
        try {
            object = (awl)clazz.newInstance();
        }
        catch (Throwable throwable) {
            this.b(dke2.cC(), string, string2, "" + throwable);
            return;
        }
        if (object == null) {
            assert (false) : "wtf?";
            return;
        }
        ((awl)object).bmM = string;
        ((awl)object).bmO = treeMap;
        ((awl)object).bmJ = string2;
        ((awl)object).bmL = dke2.cC();
        ((awl)object).bmK = this;
        ((awl)object).bmN = SFExternalCommandManager$AccessLevel.values()[dke2.O];
        ((kof)object).setGUID(this.MessageDelegator.DT());
        Set set = (Set)this.itC.get(((awl)object).bmL);
        if (set == null) {
            set = kvs.cgA();
            this.itC.put(((awl)object).bmL, set);
        }
        set.add(object);
        this.MessageDelegator.a((kof)object);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Document a(InputSource inputSource) {
        if (this.itx == null) {
            return null;
        }
        try {
            Document document = null;
            DocumentBuilder documentBuilder = this.itx;
            synchronized (documentBuilder) {
                document = this.itx.parse(inputSource);
                this.itx.reset();
            }
            return document;
        }
        catch (SAXException sAXException) {
            this.itx.reset();
            return null;
        }
        catch (IOException iOException) {
            this.itx.reset();
            return null;
        }
    }

    public krk agj() {
        return this.boi;
    }
}

