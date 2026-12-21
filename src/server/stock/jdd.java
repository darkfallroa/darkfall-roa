// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class jdd
extends hwv {
    private static final int jwd = 0;
    private static final int jwe = 1;
    private static final int jwf = 2;
    private static final int jwg = 3;
    private static final int jwh = 4;
    private static final int jwi = 5;
    private static final int jwj = 6;
    private static final int Iw = 7;
    private static final aan[] jwk = new aan[0];
    private static final aan[] jwl = new aan[0];
    private static final aan[] jwm = new aan[0];
    private static final aan[] jwn = new aan[]{new aan("VendorName", SFChatCommandParameter$TYPE.STRING, true, eab.eNT)};
    private static final aan[] jwo = new aan[]{new aan("QuestName", SFChatCommandParameter$TYPE.STRING, true, eab.eNT)};
    private static final aan[] jwp = new aan[]{new aan("CheckRequirements", SFChatCommandParameter$TYPE.STRING, true, eab.eNT)};
    private static final aan[] jwq = new aan[]{new aan("ResourceType", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    private boolean Initialized;
    public static final ahr jwr = new ahr(jdd.class, hwv.iDE, "ChatProxyForQuest", eH, null);
    private String ph = null;
    private String aAN = null;
    private String jws = null;
    private String jwt;

    public jdd() {
        super(jwr);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "quest_list_active", eab.ePD, jwk);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "quest_list_solved", eab.ePF, jwl);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "quest_list_vendors", eab.ePF, jwm);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "quest_list_quest_on_vendor", eab.ePF, jwn);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "quest_list_quest_details", eab.ePF, jwo);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "quest_set_quest_reqs_check", eab.ePF, jwp);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "achievement_add", eab.ePF, jwq);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void a(int n2, Object[] objectArray, String string) {
        assert (this.Initialized);
        switch (n2) {
            case 0: {
                this.ER(0);
                return;
            }
            case 1: {
                this.ER(1);
                return;
            }
            case 2: {
                this.ER(2);
                return;
            }
            case 3: {
                if (objectArray.length >= 1) {
                    this.ph = (String)objectArray[0];
                }
                this.ER(3);
                return;
            }
            case 5: {
                if (objectArray.length >= 1) {
                    this.aAN = (String)objectArray[0];
                }
                this.ER(5);
                return;
            }
            case 4: {
                if (objectArray.length >= 1) {
                    this.jws = objectArray[0].toString();
                }
                this.ER(4);
                return;
            }
            case 6: {
                if (objectArray.length != 1) {
                    return;
                }
                this.jwt = objectArray[0].toString();
                this.ER(6);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    private void ER(int n2) {
        jdo jdo2 = (jdo)this.n(11011, bvd.cUM);
        jdo2.j(n2);
        this.a(jdo2);
    }

    private void b(lgb lgb2) {
        assert (lgb2.my != null);
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), lgb2.my);
        dlt2.j(0);
        dlt2.ok(2);
        this.MessageDelegator.w(dlt2);
    }

    private void c(lgb lgb2) {
        assert (lgb2.my != null);
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), lgb2.my);
        dlt2.j(1);
        dlt2.ok(1);
        this.MessageDelegator.w(dlt2);
    }

    private void d(lgb lgb2) {
        assert (lgb2.my != null);
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), lgb2.my);
        dlt2.j(2);
        dlt2.ok(3);
        this.MessageDelegator.w(dlt2);
    }

    private void e(lgb lgb2) {
        assert (lgb2.my != null);
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), lgb2.my);
        dlt2.j(3);
        if (this.ph != null) {
            dlt2.gB(this.ph);
        }
        dlt2.ok(4);
        this.MessageDelegator.w(dlt2);
    }

    private void f(lgb lgb2) {
        assert (lgb2.my != null);
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), lgb2.my);
        dlt2.j(5);
        if (this.aAN != null) {
            dlt2.gB(this.aAN);
        }
        dlt2.ok(5);
        this.MessageDelegator.w(dlt2);
    }

    private void g(lgb lgb2) {
        assert (lgb2.my != null);
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), lgb2.my);
        dlt2.j(4);
        dlt2.gB(String.valueOf(this.jws));
        dlt2.ok(6);
        this.MessageDelegator.w(dlt2);
    }

    private void h(lgb lgb2) {
        cex cex2 = (cex)hsj.bvJ().hv(this.jwt);
        if (cex2 == null) {
            this.m(new fsj("Invalid resource name"));
            return;
        }
        if (!hsj.bvJ().isDescendant(cex2.getType(), lft.kXQ)) {
            this.m(new fsj("Resource is not a title"));
            return;
        }
        jvf jvf2 = (jvf)this.MessageDelegator.a(10267, this.getGUID(), lgb2.my);
        jvf2.FT(cex2.getType());
        jvf2.cd(0);
        this.a(lgb2.my, jvf2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caC()) {
            case 11012: {
                bqw bqw2 = (bqw)sFMessageBase;
                switch (bqw2.ac()) {
                    case 0: {
                        this.b(bqw2.bmf);
                        break block0;
                    }
                    case 1: {
                        this.c(bqw2.bmf);
                        break block0;
                    }
                    case 2: {
                        this.d(bqw2.bmf);
                        break block0;
                    }
                    case 3: {
                        this.e(bqw2.bmf);
                        break block0;
                    }
                    case 5: {
                        this.f(bqw2.bmf);
                        break block0;
                    }
                    case 4: {
                        this.g(bqw2.bmf);
                        break block0;
                    }
                    case 6: {
                        this.h(bqw2.bmf);
                        break block0;
                    }
                }
                assert (false) : "Unknown Tag";
                break;
            }
            case 10265: {
                lhi lhi2 = (lhi)sFMessageBase;
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                heu2.aKN = 0;
                switch (lhi2.ac()) {
                    case 0: {
                        heu2.aKO = new hbe[]{new lns("Active Quests:")};
                        this.MessageDelegator.w(heu2);
                        if (lhi2.clF() == null) break block0;
                        for (int i2 = 0; i2 < lhi2.clF().length; ++i2) {
                            heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            heu2.aKN = 0;
                            heu2.aKO = new hbe[]{new lns(lhi2.clF()[i2])};
                            this.MessageDelegator.w(heu2);
                        }
                        break block0;
                    }
                    case 1: {
                        heu2.aKO = new hbe[]{new lns("Solved Quests:")};
                        this.MessageDelegator.w(heu2);
                        if (lhi2.clF() == null) break block0;
                        for (int i3 = 0; i3 < lhi2.clF().length; ++i3) {
                            heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            heu2.aKN = 0;
                            heu2.aKO = new hbe[]{new lns(lhi2.clF()[i3])};
                            this.MessageDelegator.w(heu2);
                        }
                        break block0;
                    }
                    case 2: {
                        heu2.aKO = new hbe[]{new lns("Active Vendors:")};
                        this.MessageDelegator.w(heu2);
                        if (lhi2.clF() == null) break block0;
                        for (int i4 = 0; i4 < lhi2.clF().length; ++i4) {
                            heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            heu2.aKN = 0;
                            heu2.aKO = new hbe[]{new lns(lhi2.clF()[i4])};
                            this.MessageDelegator.w(heu2);
                        }
                        break block0;
                    }
                    case 3: {
                        heu2.aKO = new hbe[]{new lns("Quests on Vendor :" + this.ph)};
                        this.MessageDelegator.w(heu2);
                        if (lhi2.clF() == null) break block0;
                        for (int i5 = 0; i5 < lhi2.clF().length; ++i5) {
                            heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                            heu2.aKN = 0;
                            heu2.aKO = new hbe[]{new lns(lhi2.clF()[i5])};
                            this.MessageDelegator.w(heu2);
                        }
                        break block0;
                    }
                    case 5: {
                        heu2.aKO = new hbe[]{new lns("Quest Details for :" + this.aAN)};
                        this.MessageDelegator.w(heu2);
                        heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                        heu2.aKN = 0;
                        heu2.aKO = new hbe[]{new lns("VendorName: " + lhi2.getVendorName()), new lns("QuestLevel: " + lhi2.getLevel())};
                        this.MessageDelegator.w(heu2);
                        break;
                    }
                    case 4: {
                        heu2.aKO = new hbe[]{new lns("Check Requirements :")};
                        this.MessageDelegator.w(heu2);
                        heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_INFO);
                        heu2.aKN = 0;
                        heu2.aKO = new hbe[]{new lns(lhi2.clF()[0])};
                        this.MessageDelegator.w(heu2);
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

