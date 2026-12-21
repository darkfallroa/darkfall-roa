// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGamelogicInfo;

public class bke
extends bja {
    private static final int kgl = 0;
    private static final int kgm = 1;
    private static final int kgn = 2;
    private static final int kgo = 3;
    private static final int kgp = 4;
    private static final int kgq = 5;
    private static final int kgr = 6;
    private static final int kgs = 7;
    private static final SFChatCommandParameter[] kgt = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kgu = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kgv = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kgw = new SFChatCommandParameter[]{new SFChatCommandParameter("VendorName", SFChatCommandParameter$TYPE.STRING, true, nfb.bqdp)};
    private static final SFChatCommandParameter[] kgx = new SFChatCommandParameter[]{new SFChatCommandParameter("QuestName", SFChatCommandParameter$TYPE.STRING, true, nfb.bqdp)};
    private static final SFChatCommandParameter[] kgy = new SFChatCommandParameter[]{new SFChatCommandParameter("CheckRequirements", SFChatCommandParameter$TYPE.STRING, true, nfb.bqdp)};
    private static final SFChatCommandParameter[] kgz = new SFChatCommandParameter[]{new SFChatCommandParameter("ResourceType", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final dao[] kha = new dao[0];
    private boolean Initialized;
    public static final bbf khb = new bbf(bke.class, bja.jtu, "ChatProxyForQuest", kha, null);
    private String gct = null;
    private String khc = null;
    private String khd = null;
    private String khe;

    public bke() {
        super(khb);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "quest_list_active", nfb.bqho, kgt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "quest_list_solved", nfb.bqhq, kgu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "quest_list_vendors", nfb.bqhq, kgv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "quest_list_quest_on_vendor", nfb.bqhq, kgw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "quest_list_quest_details", nfb.bqhq, kgx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "quest_set_quest_reqs_check", nfb.bqhq, kgy);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "achievement_add", nfb.bqhq, kgz);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void aab(int n, Object[] objectArray, String string) {
        assert (this.Initialized);
        switch (n) {
            case 0: {
                this.ats(0);
                return;
            }
            case 1: {
                this.ats(1);
                return;
            }
            case 2: {
                this.ats(2);
                return;
            }
            case 3: {
                if (objectArray.length >= 1) {
                    this.gct = (String)objectArray[0];
                }
                this.ats(3);
                return;
            }
            case 5: {
                if (objectArray.length >= 1) {
                    this.khc = (String)objectArray[0];
                }
                this.ats(5);
                return;
            }
            case 4: {
                if (objectArray.length >= 1) {
                    this.khd = objectArray[0].toString();
                }
                this.ats(4);
                return;
            }
            case 6: {
                if (objectArray.length != 1) {
                    return;
                }
                this.khe = objectArray[0].toString();
                this.ats(6);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    private void ats(int n) {
        gwg gwg2 = (gwg)this.aag(11011, net.bowd);
        gwg2.blt(n);
        this.aaj(gwg2);
    }

    private void aaa(dxb dxb2) {
        assert (dxb2.dgh != null);
        gmc gmc2 = (gmc)this.MessageDelegator.aap(10264, this.getGUID(), dxb2.dgh);
        gmc2.blt(0);
        gmc2.csj(2);
        this.MessageDelegator.abd(gmc2);
    }

    private void aab(dxb dxb2) {
        assert (dxb2.dgh != null);
        gmc gmc2 = (gmc)this.MessageDelegator.aap(10264, this.getGUID(), dxb2.dgh);
        gmc2.blt(1);
        gmc2.csj(1);
        this.MessageDelegator.abd(gmc2);
    }

    private void aac(dxb dxb2) {
        assert (dxb2.dgh != null);
        gmc gmc2 = (gmc)this.MessageDelegator.aap(10264, this.getGUID(), dxb2.dgh);
        gmc2.blt(2);
        gmc2.csj(3);
        this.MessageDelegator.abd(gmc2);
    }

    private void aad(dxb dxb2) {
        assert (dxb2.dgh != null);
        gmc gmc2 = (gmc)this.MessageDelegator.aap(10264, this.getGUID(), dxb2.dgh);
        gmc2.blt(3);
        if (this.gct != null) {
            gmc2.awa(this.gct);
        }
        gmc2.csj(4);
        this.MessageDelegator.abd(gmc2);
    }

    private void aae(dxb dxb2) {
        assert (dxb2.dgh != null);
        gmc gmc2 = (gmc)this.MessageDelegator.aap(10264, this.getGUID(), dxb2.dgh);
        gmc2.blt(5);
        if (this.khc != null) {
            gmc2.awa(this.khc);
        }
        gmc2.csj(5);
        this.MessageDelegator.abd(gmc2);
    }

    private void aaf(dxb dxb2) {
        assert (dxb2.dgh != null);
        gmc gmc2 = (gmc)this.MessageDelegator.aap(10264, this.getGUID(), dxb2.dgh);
        gmc2.blt(4);
        gmc2.awa(String.valueOf(this.khd));
        gmc2.csj(6);
        this.MessageDelegator.abd(gmc2);
    }

    private void aag(dxb dxb2) {
        njb njb2 = (njb)SFGamelogicInfo.sby().brf(this.khe);
        if (njb2 == null) {
            this.aac(new nmc("Invalid resource name"));
            return;
        }
        if (!SFGamelogicInfo.sby().adz(njb2.getType(), SFResourceConstants.uca)) {
            this.aac(new nmc("Resource is not a title"));
            return;
        }
        glq glq2 = (glq)this.MessageDelegator.aap(10267, this.getGUID(), dxb2.dgh);
        glq2.crs(njb2.getType());
        glq2.clt(0);
        this.aad(dxb2.dgh, glq2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kor()) {
            case 11012: {
                gwh gwh2 = (gwh)sFMessageBase;
                switch (gwh2.hqo()) {
                    case 0: {
                        this.aaa(gwh2.jto);
                        break block0;
                    }
                    case 1: {
                        this.aab(gwh2.jto);
                        break block0;
                    }
                    case 2: {
                        this.aac(gwh2.jto);
                        break block0;
                    }
                    case 3: {
                        this.aad(gwh2.jto);
                        break block0;
                    }
                    case 5: {
                        this.aae(gwh2.jto);
                        break block0;
                    }
                    case 4: {
                        this.aaf(gwh2.jto);
                        break block0;
                    }
                    case 6: {
                        this.aag(gwh2.jto);
                        break block0;
                    }
                }
                assert (false) : "Unknown Tag";
                break;
            }
            case 10265: {
                gmd gmd2 = (gmd)sFMessageBase;
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                euj2.jth = 0;
                switch (gmd2.hqo()) {
                    case 0: {
                        euj2.agbe = new nlg[]{new nly("Active Quests:")};
                        this.MessageDelegator.abd(euj2);
                        if (gmd2.lky() == null) break block0;
                        for (int i = 0; i < gmd2.lky().length; ++i) {
                            euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            euj2.jth = 0;
                            euj2.agbe = new nlg[]{new nly(gmd2.lky()[i])};
                            this.MessageDelegator.abd(euj2);
                        }
                        break block0;
                    }
                    case 1: {
                        euj2.agbe = new nlg[]{new nly("Solved Quests:")};
                        this.MessageDelegator.abd(euj2);
                        if (gmd2.lky() == null) break block0;
                        for (int i = 0; i < gmd2.lky().length; ++i) {
                            euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            euj2.jth = 0;
                            euj2.agbe = new nlg[]{new nly(gmd2.lky()[i])};
                            this.MessageDelegator.abd(euj2);
                        }
                        break block0;
                    }
                    case 2: {
                        euj2.agbe = new nlg[]{new nly("Active Vendors:")};
                        this.MessageDelegator.abd(euj2);
                        if (gmd2.lky() == null) break block0;
                        for (int i = 0; i < gmd2.lky().length; ++i) {
                            euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            euj2.jth = 0;
                            euj2.agbe = new nlg[]{new nly(gmd2.lky()[i])};
                            this.MessageDelegator.abd(euj2);
                        }
                        break block0;
                    }
                    case 3: {
                        euj2.agbe = new nlg[]{new nly("Quests on Vendor :" + this.gct)};
                        this.MessageDelegator.abd(euj2);
                        if (gmd2.lky() == null) break block0;
                        for (int i = 0; i < gmd2.lky().length; ++i) {
                            euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            euj2.jth = 0;
                            euj2.agbe = new nlg[]{new nly(gmd2.lky()[i])};
                            this.MessageDelegator.abd(euj2);
                        }
                        break block0;
                    }
                    case 5: {
                        euj2.agbe = new nlg[]{new nly("Quest Details for :" + this.khc)};
                        this.MessageDelegator.abd(euj2);
                        euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                        euj2.jth = 0;
                        euj2.agbe = new nlg[]{new nly("VendorName: " + gmd2.fge()), new nly("QuestLevel: " + gmd2.kec())};
                        this.MessageDelegator.abd(euj2);
                        break;
                    }
                    case 4: {
                        euj2.agbe = new nlg[]{new nly("Check Requirements :")};
                        this.MessageDelegator.abd(euj2);
                        euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                        euj2.jth = 0;
                        euj2.agbe = new nlg[]{new nly(gmd2.lky()[0])};
                        this.MessageDelegator.abd(euj2);
                        break;
                    }
                    default: {
                        assert (false) : "Unknown";
                        break block0;
                    }
                }
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

