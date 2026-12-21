// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.chat.SFChatUIConfig;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class biw
extends cgf
implements cgj {
    public static final int jrz = 1;
    public static final int jsa = 2;
    private SFGUID dbp = null;
    private long cmpy = 0L;
    private static final long cmpz = 2000L;
    private static final long cmqa = 10000L;
    private static bko jsb = new bko();
    protected static final bkr jsc = bkr.ksq;
    protected static final nlg[] jsd = new nlg[0];
    private static final String[] jse = new String[0];
    private final List jsf = new LinkedList();
    private bix[] jsg;
    private boolean Initialized;
    private boolean jsh;
    private ArrayList jsi = new ArrayList();
    private int[] jsj = new int[10];
    int jsk = 0;
    private quc ciqx = null;
    private String cmqb = null;

    public biw() {
        for (int i = 0; i < this.jsj.length; ++i) {
            this.jsj[i] = 0;
        }
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        this.jsg = new bix[2];
        for (int i = 0; i < 2; ++i) {
            this.jsg[i] = new bix();
        }
        super.initialize();
        this.Initialized = true;
        if (SFDarkfallConfig.sag()) {
            this.wql();
        }
    }

    private void wql() {
        lzw lzw2 = (lzw)this.MessageDelegator.aaq(266, this.getGUID(), new SFGUID(this.getGUID().getNodeID(), 1800, 2));
        lzw2.ajyf = 0;
        lzw2.NodeID = 0;
        lzw2.agm = this.MessageDelegator.kbu();
        lzw2.dhk = SFGUID.RESERVED_GUID;
        lzw2.biug = 5000;
        this.MessageDelegator.aab(lzw2);
        this.cmpy = System.currentTimeMillis() + 10000L;
    }

    private void aaa(lzx lzx2) {
        if (!this.Initialized || this.dbp != null) {
            return;
        }
        if (lzx2.agf && lzx2.dhk != null) {
            this.dbp = lzx2.dhk;
            this.cmpy = 0L;
        } else {
            this.cmpy = System.currentTimeMillis() + 2000L;
        }
    }

    @Override
    public final void cleanUp() {
        assert (this.Initialized);
        this.jsf.clear();
        this.jsg = null;
        this.cmpy = 0L;
        if (this.dbp != null) {
            lzw lzw2 = (lzw)this.MessageDelegator.aaq(266, this.getGUID(), new SFGUID(this.getGUID().getNodeID(), 1800, 2));
            lzw2.ajyf = 2;
            lzw2.NodeID = 0;
            lzw2.agm = this.MessageDelegator.kbu();
            lzw2.dhk = this.dbp;
            lzw2.biug = 500;
            this.MessageDelegator.aab(lzw2);
        }
        super.cleanUp();
        this.Initialized = false;
    }

    private void aaa(nlg nlg2, String string, String string2, boolean bl) {
        double d = this.MessageDelegator.fcs().TotalTime + 30.0;
        String[] stringArray = new String[]{"OK", "CANCEL"};
        if (!bl) {
            stringArray = new String[]{"OK"};
        }
        String string3 = nlg2.fjh();
        SFGUID sFGUID = net.acu(net.nlu, this.getGUID().getNodeID());
        SFGUID sFGUID2 = this.MessageDelegator.kbu();
        bpy bpy2 = new bpy(sFGUID2, d, string3, stringArray);
        bpy2.mfa = 1;
        bpy2.mfb = string2;
        bpy2.Title = string == null ? "" : string;
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.getGUID(), sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
    }

    private void ahu(String string) {
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return;
        }
        this.atg(n);
    }

    private void atg(int n) {
        assert (n > 0);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setTargetObjectGUID(null);
        gsk2.adm(new SFVector3());
        this.MessageDelegator.abc(gsk2);
    }

    private void aaa(euj euj2) {
        biw.aah(euj2);
        SFChatEntryConfig sFChatEntryConfig = jsb.aaa(euj2.ehp(), euj2.jth);
        nlg nlg2 = null;
        if (sFChatEntryConfig == null || sFChatEntryConfig.Strings == null) {
            nlg2 = jsb.aaa(euj2.ehp(), euj2.jth, euj2.agbe);
        } else {
            if (sFChatEntryConfig.Strings.length != 1 || sFChatEntryConfig.Strings[0].Value.equals("")) {
                // empty if block
            }
            nlg2 = jsb.aaa(sFChatEntryConfig, euj2.agbe);
            if (sFChatEntryConfig.Effect != null && !sFChatEntryConfig.Effect.equals("") && !this.aai(euj2)) {
                this.ahu(sFChatEntryConfig.Effect);
            }
        }
        if (euj2.ehp().equals((Object)SFChatConstants$ChatNotificationType.NOTIFICATION_ALERT_CANCELABLE)) {
            this.aaa(euj2.agbe[0], null, null, true);
            return;
        }
        if (this.aai(euj2)) {
            this.cmqb = euj2.agbe != null && euj2.agbe.length > 0 ? euj2.agbe[0].fjh() : null;
            return;
        }
        this.aaa(euj2.ehp(), euj2.jth, nlg2, euj2.agbe, euj2.jtj, null);
    }

    private static void aah(euj euj2) {
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = euj2.ehp();
        if (sFChatConstants$ChatNotificationType != SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD && sFChatConstants$ChatNotificationType != SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD_BONUS) {
            return;
        }
        nlg[] nlgArray = euj2.agbe;
        if (nlgArray == null || nlgArray.length < 2 || !(nlgArray[0] instanceof nmc) || !(nlgArray[1] instanceof nlr) || ((nlr)nlgArray[1]).ysa() == 1) {
            return;
        }
        String string = SFResourceConstants.cly(((nmc)nlgArray[0]).ysb());
        if (string != null) {
            nlgArray[0] = new nmc(string);
        }
    }

    private boolean aai(euj euj2) {
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = euj2.ehp();
        return sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SUB_QUEST_ENDS;
    }

    private void aaa(eui eui2) {
        SFChatEntryConfig sFChatEntryConfig = jsb.aaa(eui2.ehp(), eui2.jth);
        String string = this.cmqb;
        this.cmqb = null;
        if (eui2.agbn == null) {
            return;
        }
        if (sFChatEntryConfig != null && sFChatEntryConfig.Effect != null && !sFChatEntryConfig.Effect.equals("")) {
            this.ahu(sFChatEntryConfig.Effect);
        }
        nmc nmc2 = new nmc(cba.aaa(eui2.agbn));
        this.aaa(eui2.ehp(), eui2.jth, nmc2, new nlg[0], eui2.jtj, string);
    }

    private void aaa(euf euf2) {
        List list = this.abv(euf2.edw, euf2.kym);
        biz[] bizArray = new biz[list.size()];
        list.toArray(bizArray);
        eug eug2 = (eug)this.MessageDelegator.aap(2312, this.getGUID(), euf2.aej());
        eug2.edw = euf2.edw;
        eug2.agbl = bizArray;
        eug2.agbm = this.dsx();
        this.MessageDelegator.abd(eug2);
    }

    private void aaa(euu euu2) {
        for (biz biz2 : this.jsf) {
            etr etr2 = (etr)this.MessageDelegator.aap(2328, this.getGUID(), euu2.aej());
            etr2.ktw = biz2;
            etr2.agaz = true;
            this.MessageDelegator.abd(etr2);
        }
    }

    private void aaa(eue eue2) {
        this.dsw();
    }

    private void aaa(geo geo2) {
        int n = geo2.aiph;
        int n2 = geo2.pnz;
        SFGUID sFGUID = geo2.aej();
        if (n != 1) {
            return;
        }
        this.jsg[n].jsm.put(sFGUID, n2);
        this.jsi.add(sFGUID);
    }

    private void aaa(geu geu2) {
        int n = geu2.aiph;
        SFGUID sFGUID = geu2.aej();
        if (n != 1) {
            return;
        }
        this.jsg[n].jsm.remove(sFGUID);
        this.jsi.remove(sFGUID);
    }

    private void aab(euk euk2) {
        SFChatTextModifier sFChatTextModifier = SFChatTextModifier.ceo(euk2.agbr);
        this.aaa(euk2, sFChatTextModifier);
        this.aaa(this.aaa(sFChatTextModifier), euk2.agbp, euk2.agbq, SFChatConstants$ChatMessageTarget.getValue(euk2.agbo), euk2.agbt, euk2.agbu, euk2.agbs);
    }

    private String aaa(SFChatTextModifier sFChatTextModifier) {
        if (sFChatTextModifier.vmb()) {
            return sFChatTextModifier.cirf;
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (sFChatTextModifier.cird) {
            this.aaa(stringBuilder, 'W', "700");
        }
        if (sFChatTextModifier.cmrl) {
            this.aaa(stringBuilder, 'I', "1");
        }
        if (sFChatTextModifier.circ) {
            this.aab(stringBuilder, sFChatTextModifier.cirf);
        } else {
            if (sFChatTextModifier.vlz()) {
                this.aaa(stringBuilder, 'C', sFChatTextModifier.cirb);
            }
            stringBuilder.append(sFChatTextModifier.cirf);
        }
        return stringBuilder.toString();
    }

    private void aaa(StringBuilder stringBuilder, char c, String string) {
        stringBuilder.append('^');
        stringBuilder.append(c);
        stringBuilder.append(string);
        stringBuilder.append('^');
    }

    private void aab(StringBuilder stringBuilder, String string) {
        String[] stringArray = SFChatTextModifier.vmc();
        int n = Math.min(string.length(), 64);
        int n2 = 0;
        for (int i = 0; i < n; ++i) {
            char c = string.charAt(i);
            if (c == ' ') {
                stringBuilder.append(c);
                continue;
            }
            this.aaa(stringBuilder, 'C', stringArray[n2 % stringArray.length]);
            stringBuilder.append(c);
            ++n2;
        }
        if (n < string.length()) {
            stringBuilder.append(string.substring(n));
        }
    }

    private static SFChatUIConfig urb() {
        try {
            if (SFGuiManagerDarkfall.aoff == null) {
                return null;
            }
            return SFGuiManagerDarkfall.aoff.mkz().anur.anyj.apdf;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private void aaa(euk euk2, SFChatTextModifier sFChatTextModifier) {
        try {
            if (euk2.citi == null) {
                return;
            }
            SFChatUIConfig sFChatUIConfig = biw.urb();
            if (sFChatUIConfig != null && !sFChatUIConfig.vmr()) {
                return;
            }
            SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget = SFChatConstants$ChatMessageTarget.getValue(euk2.agbo);
            if (sFChatConstants$ChatMessageTarget != SFChatConstants$ChatMessageTarget.CHATTARGET_AREA && sFChatConstants$ChatMessageTarget != SFChatConstants$ChatMessageTarget.CHATTARGET_AREA_EVIL) {
                return;
            }
            if (this.ciqx == null) {
                this.ciqx = new quc(this.MessageDelegator);
            }
            SFGUID sFGUID = net.aal(euk2.citi, this.getGUID().getNodeID(), euk2.citi.getObjectSpaceGUID());
            this.ciqx.aaa(sFGUID, sFChatTextModifier.cirf, hyl.aaa(sFChatTextModifier.cirb, null), sFChatTextModifier, this.MessageDelegator.fcs().TotalTime, sFChatUIConfig != null ? (double)sFChatUIConfig.vms() : 0.0, sFChatUIConfig != null ? sFChatUIConfig.wek() : -1);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFChatLog", "showOverheadChat() failed: " + String.valueOf(throwable));
        }
    }

    void aaa(lzv lzv2) {
        this.jsj[this.jsk] = lzv2.biuc;
        ++this.jsk;
        if (this.jsk >= this.jsj.length) {
            this.jsk = 0;
        }
        int n = 0;
        for (int i = 0; i < this.jsj.length; ++i) {
            n += this.jsj[i];
        }
        SFDarkfallConfig.bpjk = n / this.jsj.length;
        SFDarkfallConfig.bpjl = lzv2.biua;
        SFDarkfallConfig.bpjm = lzv2.biub;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 267: {
                this.aaa((lzx)sFMiddlewareMessage);
                break;
            }
            case 268: {
                this.aaa((lzv)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.ess().equals(this.GUID));
        switch (sFMessageBase.kor()) {
            case 18180: {
                this.aab((ffd)sFMessageBase);
                break;
            }
            case 2305: {
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 2313: {
                this.aaa((eui)sFMessageBase);
                break;
            }
            case 2310: {
                this.aaa((eue)sFMessageBase);
                break;
            }
            case 2311: {
                this.aaa((euf)sFMessageBase);
                break;
            }
            case 12289: {
                this.aaa((geo)sFMessageBase);
                break;
            }
            case 12290: {
                this.aaa((geu)sFMessageBase);
                break;
            }
            case 2315: {
                this.aab((euk)sFMessageBase);
                break;
            }
            case 2327: {
                this.aaa((euu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs instanceof bqa && ((bqa)ffd2.ahcs).mfe == 1) {
            SFGuiManagerDarkfall.aoff.aofz.odv();
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        assert (nfe.ahn(sFGameTime));
        if (this.cmpy != 0L && this.dbp == null && System.currentTimeMillis() >= this.cmpy) {
            this.wql();
        }
        if (this.ciqx != null) {
            this.ciqx.aej(this.MessageDelegator.fcs().TotalTime);
        }
        if (this.jsh) {
            this.ath(1);
            this.jsh = false;
        }
    }

    private void ath(int n) {
        for (SFGUID sFGUID : this.jsg[n].jsm.keySet()) {
            Integer n2 = (Integer)this.jsg[n].jsm.get(sFGUID);
            ges ges2 = (ges)this.MessageDelegator.aap(12291, this.getGUID(), sFGUID);
            ges2.pnz = n2;
            this.MessageDelegator.abd(ges2);
        }
    }

    private void dsw() {
        this.jsf.clear();
        this.jsh = true;
    }

    private void aaa(biz biz2) {
        if (biz.jto == null) {
            SFSystemObjectSpace sFSystemObjectSpace = (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
            biz.jto = sFSystemObjectSpace.kdm();
        }
        if (this.jsf.size() >= 1000) {
            this.jsf.remove(0);
        }
        this.jsf.add(biz2);
        this.jsh = true;
        for (SFGUID sFGUID : this.jsi) {
            etr etr2 = (etr)this.MessageDelegator.aap(2328, this.getGUID(), sFGUID);
            etr2.ktw = biz2;
            etr2.agaz = false;
            this.MessageDelegator.abd(etr2);
        }
    }

    private void aaa(String string, String string2, String string3, SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, String string4, int n, SFVector3 sFVector3) {
        String[] stringArray = string.split("\n");
        for (int i = 0; i < stringArray.length; ++i) {
            biz biz2 = new biz(System.currentTimeMillis(), stringArray[i], string2, string3, sFChatConstants$ChatMessageTarget, string4, n, sFVector3);
            this.aaa(biz2);
        }
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n, nlg nlg2, nlg[] nlgArray, String string) {
        this.aaa(sFChatConstants$ChatNotificationType, n, nlg2, nlgArray, string, null);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n, nlg nlg2, nlg[] nlgArray, String string, String string2) {
        String[] stringArray = null;
        if (nlgArray != null) {
            stringArray = new String[nlgArray.length];
            for (int i = 0; i < nlgArray.length; ++i) {
                stringArray[i] = nlgArray[i].fjh();
            }
        } else {
            stringArray = jse;
        }
        String string3 = nlg2.fjh();
        if (sFChatConstants$ChatNotificationType.isQuestNotificationType()) {
            string3 = cba.ali(string3);
        }
        String[] stringArray2 = string3.split("\n");
        for (int i = 0; i < stringArray2.length; ++i) {
            biz biz2 = new biz(System.currentTimeMillis(), stringArray2[i], sFChatConstants$ChatNotificationType, n, stringArray, string);
            biz2.jtk = string2;
            this.aaa(biz2);
        }
    }

    private List abv(int n, int n2) {
        int n3;
        if (n > this.jsf.size()) {
            n = this.jsf.size();
        }
        if ((n3 = n + n2) > this.jsf.size()) {
            n3 = this.jsf.size();
        }
        return this.jsf.subList(n, n3);
    }

    private int dsx() {
        return this.jsf.size();
    }

    private String dsy() {
        return "xml-files/client/chat/chat_log.xml";
    }
}

