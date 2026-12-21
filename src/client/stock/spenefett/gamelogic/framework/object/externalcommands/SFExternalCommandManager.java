// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.externalcommands;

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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFExternalCommandManager
extends cgf
implements cgj {
    private DocumentBuilder ndh;
    private Transformer ndi;
    private Map ndj = ner.rzk();
    private Map ndk = ner.rzk();
    private Set ndl = ner.rzu();
    private Map ndm = ner.rzk();
    private bsz dgg = null;
    private bvb ndn = null;
    private boolean aih = true;

    public String[] ezw() {
        return this.ndj.keySet().toArray(new String[0]);
    }

    public SFExternalCommandManager$AccessLevel akv(String string) {
        return (SFExternalCommandManager$AccessLevel)((Object)this.ndk.get(string));
    }

    private void ezx() {
        this.aaa(SFExternalCommandManager$AccessLevel.User, "sample", buh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "disconnectclients", btr.class);
        this.aaa(SFExternalCommandManager$AccessLevel.User, "list_commands", btu.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "list_players", btw.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "loginreq_set", btx.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "loginreq_query", btx.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "eac_enforce_set", ris.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "eac_enforce_query", ris.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "trafficmonitor_start", buu.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "trafficmonitor_stop", buu.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_start", buq.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_stop", buq.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_param", buq.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "streamplayers_info", btq.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "admin_sendglobal_onscreen_message", bui.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "admin_sendpersonal_onscreen_message", buj.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "admin_sendglobal_message", btt.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "ai_config", btf.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "spawn_watch", bun.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "worldevent_trigger", buy.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "worldevent_state", rit.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "nodevault", pzv.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "resource_give_player", bug.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Manager, "resource_give_character", buf.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "streamchat_start", buo.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "streamchat_stop", buo.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gmchat_send", qbr.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gmchat_channel_send", qbr.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gmchat_stream_start", qbr.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gmchat_stream_stop", qbr.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_kick", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_ban", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_unban", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_mute", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_unmute", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_voicemute", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_voiceunmute", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_newplayer_mute", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_newplayer_unmute", qdh.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "gm_reset_camp", qdi.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "print_objects", buc.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "engine_distr_test", but.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "engine_distr_test_params", btz.class);
        this.aaa(bvf.nek, "fetchbindstoneposition", bvf.class);
        this.aaa(bve.neh, bve.neg[0], bve.class);
        this.aaa(bve.neh, bve.neg[1], bve.class);
        this.aaa(bvh.nep, bvh.neo[0], bvh.class);
        this.aaa(bvh.nep, bvh.neo[1], bvh.class);
        this.aaa(bvg.nen, "getplayerspawnposition", bvg.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "count_objects_on_nodes", btv.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "skill_level_set_player", buk.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "city_admin_management", bty.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "attribute_value_set_player", btd.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "save_all", buv.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "yield", buz.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "subscriptionproperty", bus.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "submonitor_start", bur.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "submonitor_stop", bur.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "cf_configure", bti.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "cf_execute", bti.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "cf_quarantine", bti.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "cf_add", bti.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "cf_remove", bti.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "cf_replace", bti.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "unspawn_all", buw.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "weather_manager", btj.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "conquest_extend_timers", bts.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "update_shutdown_info", bux.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "alloc_dump", bth.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "alloc_stats", bth.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "persistence_get", bua.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "persistence_set", bua.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "remove_player_from_clan", bue.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "skill_xp_gain_modifier_print", bul.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "skill_xp_gain_modifier_set", bum.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "performance_analysis_query_object", bud.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "conquest_abort_city", btk.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "conquest_abort_clan", btl.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "conquest_config_set", btn.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "conquest_adjust_timer", btm.class);
        this.aaa(SFExternalCommandManager$AccessLevel.Admin, "conquest_set_grace_period", btp.class);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.dgg != null) {
            this.MessageDelegator.aoi(this.dgg.getGUID());
            this.dgg = null;
        }
    }

    public SFExternalCommandManager() {
        try {
            this.ndh = lrq.vub().newDocumentBuilder();
            this.ndi = TransformerFactory.newInstance().newTransformer();
        }
        catch (Exception exception) {
            this.ndh = null;
            this.ndi = null;
        }
        this.ezx();
    }

    private void aaa(SFExternalCommandManager$AccessLevel sFExternalCommandManager$AccessLevel, String string, Class clazz) {
        assert (!this.ndj.containsKey(string));
        this.ndj.put(string, clazz);
        this.ndk.put(string, sFExternalCommandManager$AccessLevel);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.ndl.isEmpty()) {
            for (SFGUID sFGUID : this.ndl) {
                this.MessageDelegator.aoi(sFGUID);
            }
            this.ndl.clear();
        }
        if (this.aih) {
            this.dgg = new bsz();
            this.dgg.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.dgg);
            btw.dgg = this.dgg;
            btq.dgg = this.dgg;
            buq.dgg = this.dgg;
            btf.dgg = this.dgg;
            bun.dgg = this.dgg;
            bti.dgg = this.dgg;
            this.ndn = new bvb();
            this.ndn.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.ndn);
            bve.ndn = this.ndn;
            bvh.ndn = this.ndn;
            this.aih = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6159: 
            case 11075: 
            case 11077: {
                this.dgg.receiveMessage(sFMessageBase);
                break;
            }
            case 11059: {
                this.dgg.receiveMessage(sFMessageBase);
                if (bvi.neq == null) break;
                bvi.neq.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                this.aaa((lzy)sFMiddlewareMessage);
                break;
            }
            case 271: {
                this.aaa((lzz)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    void aaa(lzy lzy2) {
        if (this.ndm.get(lzy2.acon) == null) {
            return;
        }
        LinkedList linkedList = ner.rzo();
        linkedList.addAll((Collection)this.ndm.get(lzy2.acon));
        for (bte bte2 : linkedList) {
            bte2.ezj();
        }
    }

    public void aaa(bte bte2, String string) {
        this.ndl.add(bte2.getGUID());
        this.aaa(bte2.nao, bte2.jqk, bte2.nam, string);
        Set set2 = (Set)this.ndm.get(bte2.nao);
        if (set2 == null || !set2.contains(bte2)) {
            return;
        }
        set2.remove(bte2);
        if (set2.isEmpty()) {
            this.ndm.remove(bte2.nao);
        }
    }

    public void aaa(bte bte2) {
        this.ndl.add(bte2.getGUID());
        Set set2 = (Set)this.ndm.get(bte2.nao);
        if (set2 == null || !set2.contains(bte2)) {
            return;
        }
        set2.remove(bte2);
        if (set2.isEmpty()) {
            this.ndm.remove(bte2.nao);
        }
    }

    private void aaa(SFGUID sFGUID, String string, String string2, String string3) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("Error", string3);
        this.aaa(sFGUID, string, string2, treeMap);
    }

    public void aaa(SFGUID sFGUID, String string, String string2, Map map2) {
        Object object2;
        maa maa2 = (maa)this.MessageDelegator.aaq(272, this.getGUID(), sFGUID);
        Document document = this.ndh.newDocument();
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
            this.ndi.reset();
            this.ndi.setOutputProperty("indent", "yes");
            this.ndi.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            this.ndi.setOutputProperty("encoding", "UTF-8");
            this.ndi.setOutputProperty("omit-xml-declaration", "no");
            this.ndi.transform(dOMSource, (Result)object2);
            byteArrayOutputStream.flush();
        }
        catch (Throwable throwable) {
            return;
        }
        maa2.beri = new String(byteArrayOutputStream.toByteArray(), Charset.forName("UTF-8"));
        this.MessageDelegator.aab(maa2);
    }

    private void aaa(lzz lzz2) {
        Class clazz;
        Object object;
        Object object2;
        InputSource inputSource;
        Document document;
        if (lzz2.beri == null) {
            this.aaa(lzz2.aej(), null, null, "XML is null");
            assert (false);
            return;
        }
        if (this.ndh == null) {
            this.aaa(lzz2.aej(), null, null, "Builder is null");
            assert (false);
        }
        if ((document = this.aaa(inputSource = new InputSource(new ByteArrayInputStream(lzz2.beri.getBytes())))) == null) {
            this.aaa(lzz2.aej(), null, null, "Could not parse XML");
            return;
        }
        NodeList nodeList = document.getElementsByTagName("Command");
        if (nodeList == null || nodeList.getLength() != 1) {
            this.aaa(lzz2.aej(), null, null, "Malformed XML, no or multiple Command elements");
            return;
        }
        Element element = (Element)nodeList.item(0);
        if (!element.hasAttribute("Name")) {
            this.aaa(lzz2.aej(), null, null, "Malformed XML, Command element has no Name attribute");
            return;
        }
        String string = element.getAttribute("Name");
        String string2 = element.getAttribute("ID");
        nodeList = document.getElementsByTagName("Param");
        TreeMap treeMap = ner.rzt();
        if (nodeList != null) {
            for (int i = 0; i < nodeList.getLength(); ++i) {
                element = (Element)nodeList.item(i);
                if (!element.hasAttribute("Name")) {
                    this.aaa(lzz2.aej(), string, string2, "Malformed XML, Param element without Name attribute");
                    return;
                }
                if (!element.hasAttribute("Value")) {
                    this.aaa(lzz2.aej(), string, string2, "Malformed XML, Param element without Value attribute");
                    return;
                }
                object2 = element.getAttribute("Name");
                object = element.getAttribute("Value");
                if (treeMap.containsKey(object2)) {
                    this.aaa(lzz2.aej(), string, string2, "Malformed XML, duplicate Param '" + (String)object2 + "'");
                    return;
                }
                treeMap.put(object2, object);
            }
        }
        if ((clazz = (Class)this.ndj.get(string)) == null) {
            this.aaa(lzz2.aej(), string, string2, "No handler registered for '" + string + "'");
            return;
        }
        object2 = (SFExternalCommandManager$AccessLevel)((Object)this.ndk.get(string));
        if (object2 == null) {
            object2 = SFExternalCommandManager$AccessLevel.Admin;
        }
        if (lzz2.fne < object2.ordinal()) {
            this.aaa(lzz2.aej(), string, string2, "No handler registered for '" + string + "'");
            return;
        }
        object = null;
        try {
            object = (bte)clazz.newInstance();
        }
        catch (Throwable throwable) {
            this.aaa(lzz2.aej(), string, string2, String.valueOf(throwable));
            return;
        }
        if (object == null) {
            assert (false) : "wtf?";
            return;
        }
        ((bte)object).jqk = string;
        ((bte)object).naq = treeMap;
        ((bte)object).nam = string2;
        ((bte)object).nao = lzz2.aej();
        ((bte)object).nan = this;
        SFExternalCommandManager$AccessLevel[] sFExternalCommandManager$AccessLevelArray = SFExternalCommandManager$AccessLevel.values();
        if (lzz2.fne < 0 || lzz2.fne >= sFExternalCommandManager$AccessLevelArray.length) {
            this.aaa(lzz2.aej(), string, string2, "Invalid access level");
            return;
        }
        ((bte)object).nap = sFExternalCommandManager$AccessLevelArray[lzz2.fne];
        ((SFObject)object).setGUID(this.MessageDelegator.kbu());
        Set set2 = (Set)this.ndm.get(((bte)object).nao);
        if (set2 == null) {
            set2 = ner.rzl();
            this.ndm.put(((bte)object).nao, set2);
        }
        set2.add(object);
        this.MessageDelegator.aaa((SFObject)object);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Document aaa(InputSource inputSource) {
        if (this.ndh == null) {
            return null;
        }
        try {
            Document document = null;
            DocumentBuilder documentBuilder = this.ndh;
            synchronized (documentBuilder) {
                document = this.ndh.parse(inputSource);
                this.ndh.reset();
            }
            return document;
        }
        catch (SAXException sAXException) {
            this.ndh.reset();
            return null;
        }
        catch (IOException iOException) {
            this.ndh.reset();
            return null;
        }
    }

    public bsz ash() {
        return this.dgg;
    }
}

