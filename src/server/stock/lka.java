// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class lka
extends hwv {
    private static final int llV = 0;
    private static final int llW = 1;
    private static final int llX = 2;
    private static final int llY = 3;
    private static final int llZ = 4;
    private static final int lma = 5;
    private static final int lmb = 6;
    private static final int lmc = 7;
    private static final int lmd = 8;
    private static final int lme = 9;
    private static final int Iw = 10;
    private static final int lmf = 0;
    private static final aan[] lmg = new aan[]{new aan("CreateCity", SFChatCommandParameter$TYPE.STRING, false, eab.eWb)};
    private static final aan[] lmh = new aan[]{new aan("ElementID", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT), new aan("Target", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] lmi = new aan[]{new aan("ElementID", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] lmj = new aan[0];
    private static final aan[] lmk = new aan[]{new aan("boolean", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final aan[] lml = new aan[0];
    private static final aan[] lmm = new aan[]{new aan("double", SFChatCommandParameter$TYPE.DOUBLE, false, eab.eNT)};
    private static final aan[] lmn = new aan[]{new aan("double", SFChatCommandParameter$TYPE.DOUBLE, false, eab.eNT)};
    private static final aan[] lmo = new aan[]{new aan("double", SFChatCommandParameter$TYPE.DOUBLE, false, eab.eNT)};
    private static final aan[] lmp = new aan[]{new aan("double", SFChatCommandParameter$TYPE.DOUBLE, false, eab.eNT)};
    private static final ezp[] eH = new ezp[]{new hdi(SFPlayerAccessLevelType.ADMIN, 0, "CityName", false, "BACON OF HOPE", eab.eNT)};
    public static final ahr lmq = new ahr(lka.class, hwv.iDE, "ChatProxyCity", eH, null);
    private boolean Initialized;

    public lka() {
        super(lmq);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "city_create", eab.eWa, lmg);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "city_upgrade", eab.eNT, lmh);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "city_view", eab.eNT, lmi);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "city_end_manage", eab.eNT, lmj);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "city_building_checks", eab.eNT, lmk);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "city_reset_destruction_timers", eab.eNT, lml);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "city_conquest_invulnerability_wait_time", eab.eNT, lmm);
        this.a(SFPlayerAccessLevelType.ADMIN, 7, "city_conquest_total_time", eab.eNT, lmn);
        this.a(SFPlayerAccessLevelType.ADMIN, 8, "city_conquest_all_times", eab.eNT, lmo);
        this.a(SFPlayerAccessLevelType.ADMIN, 9, "city_conquest_recheck_time", eab.eNT, lmp);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 0: {
                assert (objectArray.length == 1) : objectArray.length;
                aie aie2 = new aie();
                String string2 = (String)objectArray[0];
                alr alr2 = aie2.cd(string2);
                if (alr2 == null) {
                    return;
                }
                List list = alr2.zk();
                for (gfh gfh2 : list) {
                    gfh2.bcH();
                }
                fhs fhs2 = (fhs)this.MessageDelegator.a(18689, this.GUID, bvd.cXs);
                fhs2.c(alr2);
                this.MessageDelegator.w(fhs2);
                return;
            }
            case 1: {
                assert (objectArray.length == 2) : objectArray.length;
                int n3 = ((lth)objectArray[0]).intValue();
                int n4 = ((lth)objectArray[1]).intValue();
                if (gri.hBQ == null) {
                    return;
                }
                ecj ecj2 = (ecj)this.MessageDelegator.a(18690, this.getGUID(), gri.hBQ);
                ecj2.pR(n3);
                ecj2.pS(n4);
                this.MessageDelegator.w(ecj2);
                return;
            }
            case 2: {
                assert (objectArray.length == 1) : objectArray.length;
                int n5 = ((lth)objectArray[0]).intValue();
                if (gri.hBQ == null) {
                    return;
                }
                gri.hBR.xd(n5);
                return;
            }
            case 3: {
                gri.hBR.biM();
                return;
            }
            case 4: {
                boolean bl2;
                kv kv2 = (kv)this.MessageDelegator.a(18717, this.getGUID(), bvd.my);
                kv2.qS = 1;
                assert (objectArray.length == 1) : objectArray.length;
                kv2.qT = bl2 = ((hnz)objectArray[0]).booleanValue();
                this.MessageDelegator.w(kv2);
                return;
            }
            case 5: {
                kv kv3 = (kv)this.MessageDelegator.a(18717, this.getGUID(), bvd.my);
                kv3.qS = 2;
                this.MessageDelegator.w(kv3);
                return;
            }
            case 6: {
                double d2;
                assert (objectArray.length == 1) : objectArray.length;
                kv kv4 = (kv)this.MessageDelegator.a(18717, this.getGUID(), bvd.my);
                kv4.qS = 3;
                kv4.qU = d2 = ((hkv)objectArray[0]).doubleValue();
                this.MessageDelegator.w(kv4);
                return;
            }
            case 7: {
                double d3;
                assert (objectArray.length == 1) : objectArray.length;
                kv kv5 = (kv)this.MessageDelegator.a(18717, this.getGUID(), bvd.my);
                kv5.qS = 4;
                kv5.qV = d3 = ((hkv)objectArray[0]).doubleValue();
                this.MessageDelegator.w(kv5);
                return;
            }
            case 8: {
                double d4;
                assert (objectArray.length == 1) : objectArray.length;
                kv kv6 = (kv)this.MessageDelegator.a(18717, this.getGUID(), bvd.my);
                kv6.qS = 5;
                kv6.qW = d4 = ((hkv)objectArray[0]).doubleValue();
                this.MessageDelegator.w(kv6);
                return;
            }
            case 9: {
                double d5;
                assert (objectArray.length == 1) : objectArray.length;
                kv kv7 = (kv)this.MessageDelegator.a(18717, this.getGUID(), bvd.my);
                kv7.qS = 6;
                kv7.qX = d5 = ((hkv)objectArray[0]).doubleValue();
                this.MessageDelegator.w(kv7);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            case 0: {
                String string = (String)this.C(0);
                return;
            }
        }
        super.b(n2, object);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18695: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

