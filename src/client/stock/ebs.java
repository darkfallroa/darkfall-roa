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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ebs
extends cgf
implements cgj {
    private static final int abkj = 0;
    private final eby abkk = new eby();
    private egy abkl = null;
    private ecc abkm = null;
    private ehk abkn = null;
    public static final Map abko = ner.rzk();
    private double abkp = 0.0;
    private double abkq = 0.0;
    private static final boolean abkr = true;
    private double dbh = 0.0;
    private double abks = 0.1;
    private static final Map abkt = ner.rzk();

    public ebs() {
        SFDarkfallConfig.sad();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 261: {
                this.aaa((mat)sFMiddlewareMessage);
                break;
            }
            case 260: {
                this.abo((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(mat mat2) {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            nhv.aav(5, "SFWebGateModule", "handleXMLDataMessage(): Ignoring xml message - module state is not == running");
            return;
        }
        String string = mat2.qrd();
        if (string == null) {
            assert (false);
            return;
        }
        SFGUID sFGUID = mat2.aej();
        if (sFGUID == null) {
            assert (false);
            return;
        }
        Map map2 = ner.rzk();
        Document document = lrq.bfy(string);
        if (document == null) {
            assert (false);
            return;
        }
        Node node = lrq.aaa("HTTPRequest", (Node)document);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = lrq.aaa("RemoteHost", node);
        if (node2 == null) {
            assert (false);
            return;
        }
        this.aaa(map2, node2);
        if (abkt.containsKey(map2.get(ebs.atr("RemoteHost")))) {
            nhv.aav(5, "SFWebGateModule", "handleXMLDataMessage() You can not make a request before  " + this.abks + " ms from your last request");
            return;
        }
        abkt.put((String)map2.get(ebs.atr("RemoteHost")), this.MessageDelegator.fcs());
        Node node3 = lrq.aaa("RequestID", node);
        if (node3 == null) {
            assert (false);
            return;
        }
        this.aaa(map2, node3);
        Node node4 = lrq.aaa("RequestURI", node);
        if (node4 == null) {
            assert (false);
            return;
        }
        this.aaa(map2, node4);
        Node node5 = lrq.aaa("Parameters", node);
        if (node5 == null) {
            assert (false);
            return;
        }
        List list = lrq.aac("Parameter", node5);
        for (int i = 0; i < list.size(); ++i) {
            Node node6 = (Node)list.get(i);
            this.aaa(map2, node6);
        }
        this.aaa(map2, sFGUID);
    }

    private void aaa(Map map2, Node node) {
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

    private void aaa(Map map2, SFGUID sFGUID) {
        String string;
        Object object;
        Iterator iterator = map2.entrySet().iterator();
        while (iterator.hasNext()) {
            object = iterator.next();
            string = (String)object.getValue();
            if (string != null) continue;
            nhv.aav(5, this.getClass().getSimpleName(), "XMLMap value for " + (String)object.getKey() + " is null!Removed from Map.");
            iterator.remove();
        }
        object = SFWebGateRequestOwner.getValueByName((String)map2.get("RequestOwner"));
        if (object == null) {
            ebx ebx2;
            string = (String)map2.get("SessionKey");
            if (string != null && !string.trim().equals("") && (ebx2 = this.abkk.atx(string)) != null) {
                this.abkk.atz(string);
                Collection collection = this.abkk.bfw(ebx2.kle());
                if (collection == null || collection.isEmpty()) {
                    String string2 = String.valueOf(ebx2.kle().getObjectSpaceGUID());
                    StringBuffer stringBuffer = new StringBuffer(string2.length());
                    stringBuffer.append(string2);
                }
            }
            this.abkl.aaa(map2, sFGUID, true);
            return;
        }
        switch (ebt.abkv[((Enum)object).ordinal()]) {
            case 1: {
                this.abkl.aac(map2, sFGUID);
                return;
            }
            case 2: {
                if (!this.abkn.aag(map2, sFGUID)) break;
                return;
            }
            case 3: {
                if (!this.abkm.aab(map2, sFGUID)) break;
                return;
            }
        }
        this.abkl.aaa(map2, sFGUID, false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8713: {
                this.aaa((fhy)sFMessageBase);
                break;
            }
            case 11053: {
                this.aaa((gvq)sFMessageBase);
                break;
            }
            case 11054: {
                this.aaa((gvr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gvq gvq2) {
        String string = gvq2.dfh;
        SFGUID sFGUID = gvq2.dbz;
        this.abkk.aaw(sFGUID, string);
    }

    private void aaa(gvr gvr2) {
        SFGUID sFGUID = gvr2.dbz;
        this.abkk.bfv(sFGUID);
    }

    private void aaa(fhy fhy2) {
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bel(this.abkm.getGUID());
        this.MessageDelegator.bel(this.abkn.getGUID());
        this.MessageDelegator.bel(this.abkl.getGUID());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.acn(sFGameTime);
        this.acm(sFGameTime);
        this.acl(sFGameTime);
    }

    private void acl(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.abkq < 15.0) {
            return;
        }
        this.abkk.kli();
        this.abkk.klh();
        this.abkq = sFGameTime.TotalTime;
    }

    private void acm(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.abkp < 30.0) {
            return;
        }
        this.abkp = sFGameTime.TotalTime;
        List list = this.abkk.klm();
        if (list == null || list.isEmpty()) {
            return;
        }
        SFGUID sFGUID = null;
        Collection collection = null;
        ArrayList arrayList = ner.dwb(list.size());
        for (int i = 0; i < list.size(); ++i) {
            sFGUID = net.dwn((Integer)list.get(i));
            collection = this.abkk.bfw(sFGUID);
            if (collection == null || collection.isEmpty()) continue;
            arrayList.add((Integer)list.get(i));
        }
        if (!arrayList.isEmpty()) {
            list.removeAll(arrayList);
        }
        if (!list.isEmpty()) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < list.size(); ++i) {
                if (stringBuffer.length() == 0) {
                    stringBuffer.append(list.get(i));
                    continue;
                }
                stringBuffer.append("," + String.valueOf(list.get(i)));
            }
            stringBuffer = null;
        }
        list = null;
        arrayList = null;
        collection = null;
        sFGUID = null;
    }

    private void acn(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.dbh < this.abks) {
            return;
        }
        this.dbh = sFGameTime.TotalTime;
        ArrayList arrayList = ner.rzj();
        if (!abkt.isEmpty()) {
            for (String string : abkt.keySet()) {
                SFGameTime sFGameTime2 = (SFGameTime)abkt.get(string);
                if (!(sFGameTime.TotalTime - sFGameTime2.TotalTime >= this.abks)) continue;
                arrayList.add(string);
            }
            for (int i = 0; i < arrayList.size(); ++i) {
                abkt.remove(arrayList.get(i));
            }
        }
    }

    public static void atq(String string) {
        if (string == null) {
            return;
        }
        abkt.remove(string);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.abkl = new egy(this.abkk);
            this.abkl.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.abkl);
            this.abkm = new ecc(this.abkk);
            this.abkm.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.abkm);
            this.abkn = new ehk(this.abkk);
            this.abkn.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.abkn);
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + SFDarkfallConfig.bpyu);
            this.aaa(lqo2, SFDarkfallConfig.bpyu);
            lqo lqo3 = new lqo(SFDarkfallConfig.bprh + SFDarkfallConfig.bpyv);
            this.aaa(lqo3, SFDarkfallConfig.bpyv);
        }
    }

    private void abo(man man2) {
        int n = man2.qqw();
        int n2 = man2.qrc().lrj();
        String string = "Unknown";
        switch (n) {
            case 0: {
                string = "Update Player Game State query";
            }
        }
        if (n2 != 0) {
            nhv.aav(5, "SFWebGateModule", "handleMiddlewareSqlResultMessage() Query " + string + " failed!!!");
            assert (false);
        }
    }

    public static String atr(String string) {
        return string;
    }

    private void aaa(lqo lqo2, String string) {
        lqo[] lqoArray = lqo2.qlt();
        if (lqoArray == null) {
            nhv.aav(5, "SFWebGateModule", "initialize() GamebrowserObjectsFiles == null");
            return;
        }
        if (lqoArray.length < 1) {
            nhv.aav(5, "SFWebGateModule", "initialize() GamebrowserObjectsFiles length < 1");
            return;
        }
        for (int i = 0; i < lqoArray.length; ++i) {
            try {
                Node node;
                Node node2;
                String string2;
                Document document;
                if (!lqoArray[i].isFile() || (document = lrq.bfw(string + lqoArray[i].getName())) == null || (string2 = lrq.aay(node2 = lrq.aaa("ObjectName", node = lrq.aaa("RootNode", (Node)document)))) == null || string2.trim().equals("")) continue;
                abko.put(string2, document);
                continue;
            }
            catch (acn acn2) {
                nhv.aav(5, "SFWebGateModule", "initialize() Parse Document Exception  " + acn2.getMessage() + " In File [" + String.valueOf(lqoArray[i]) + "]");
            }
        }
    }
}

