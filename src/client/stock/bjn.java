// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class bjn
extends bja {
    private static final int jxq = 0;
    private static final int jxr = 1;
    private static final int jxs = 2;
    private static final int jxt = 3;
    private static final int jxu = 4;
    private static final int jxv = 5;
    private static final int jxw = 6;
    private static final int jxx = 7;
    private static final int jxy = 8;
    private static final int jxz = 9;
    private static final int clun = 10;
    private static final int cluo = 11;
    private static final int clup = 12;
    private static final int cmqq = 13;
    private static final int cmqr = 14;
    private static final int cmqs = 15;
    private static final int cmqt = 16;
    private static final int jya = 17;
    private static final int jyb = 0;
    private static final SFChatCommandParameter[] jyc = new SFChatCommandParameter[]{new SFChatCommandParameter("CreateCity", SFChatCommandParameter$TYPE.STRING, false, nfb.bqza)};
    private static final SFChatCommandParameter[] jyd = new SFChatCommandParameter[]{new SFChatCommandParameter("ElementID", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp), new SFChatCommandParameter("Target", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jye = new SFChatCommandParameter[]{new SFChatCommandParameter("ElementID", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jyf = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] cluq = new SFChatCommandParameter[]{new SFChatCommandParameter("CityName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] clur = new SFChatCommandParameter[]{new SFChatCommandParameter("CityName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("ElementID", SFChatCommandParameter$TYPE.INTEGER, true, nfb.bqdp)};
    private static final SFChatCommandParameter[] cmqu = new SFChatCommandParameter[]{new SFChatCommandParameter("CityName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("Faction", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] cmqv = new SFChatCommandParameter[]{new SFChatCommandParameter("Faction", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jyg = new SFChatCommandParameter[]{new SFChatCommandParameter("boolean", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jyh = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] jyi = new SFChatCommandParameter[]{new SFChatCommandParameter("double", SFChatCommandParameter$TYPE.DOUBLE, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jyj = new SFChatCommandParameter[]{new SFChatCommandParameter("double", SFChatCommandParameter$TYPE.DOUBLE, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jyk = new SFChatCommandParameter[]{new SFChatCommandParameter("double", SFChatCommandParameter$TYPE.DOUBLE, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jyl = new SFChatCommandParameter[]{new SFChatCommandParameter("double", SFChatCommandParameter$TYPE.DOUBLE, false, nfb.bqdp)};
    private static final dao[] jym = new dao[]{new day(SFPlayerAccessLevelType.ADMIN, 0, "CityName", false, "BACON OF HOPE", nfb.bqdp)};
    public static final bbf jyn = new bbf(bjn.class, bja.jtu, "ChatProxyCity", jym, null);
    private boolean Initialized;

    public bjn() {
        super(jyn);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 13, "city_build_all", nfb.bqdp, cluq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "city_upgrade", nfb.bqdp, jyd);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "city_view", nfb.bqdp, jye);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "city_end_manage", nfb.bqdp, jyf);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 10, "city_faction_vulnerable", nfb.bqdp, cluq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 11, "city_faction_invulnerable", nfb.bqdp, cluq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 12, "city_faction_break_tower", nfb.bqdp, clur);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 14, "city_faction_siege_declare", new nmc("Test: declare a faction siege on <holding> by <faction> (alfar, wolf, human or 1-3) now, skipping the window, protection and cooldown"), cmqu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 15, "city_faction_siege_advance", new nmc("Test: end the current faction siege phase of <holding> now"), cluq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 16, "city_faction_siege_clear_cooldown", new nmc("Clear the siege cooldown of a defending <faction> (alfar, wolf, human or 1-3; 24 h, 10 min on debug). Heartbeats of the cleared declaration, or anything older, are ignored from then on; a stats-node restart forgets the clear. Refused for the warm-up after a stats-node restart (~90 s on debug, ~120 s live). Wait at least a minute after a declaration before clearing it: a clear made before the holding's first report may be undone, so re-run it if so"), cmqv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "city_building_checks", nfb.bqdp, jyg);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "city_reset_destruction_timers", nfb.bqdp, jyh);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "city_conquest_invulnerability_wait_time", nfb.bqdp, jyi);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 7, "city_conquest_total_time", nfb.bqdp, jyj);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 8, "city_conquest_all_times", nfb.bqdp, jyk);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 9, "city_conquest_recheck_time", nfb.bqdp, jyl);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                assert (objectArray.length == 1) : objectArray.length;
                ltt ltt2 = new ltt();
                String string2 = (String)objectArray[0];
                bml bml2 = ltt2.bhr(string2);
                if (bml2 == null) {
                    return;
                }
                List list = bml2.dzu();
                for (bmk bmk2 : list) {
                    bmk2.dyt();
                }
                ewh ewh2 = (ewh)this.MessageDelegator.aap(18689, this.GUID, net.bpcc);
                ewh2.aae(bml2);
                this.MessageDelegator.abd(ewh2);
                return;
            }
            case 1: {
                assert (objectArray.length == 2) : objectArray.length;
                int n2 = ((ngj)objectArray[0]).sfm();
                int n3 = ((ngj)objectArray[1]).sfm();
                if (chf.pbt == null) {
                    return;
                }
                exp exp2 = (exp)this.MessageDelegator.aap(18690, this.getGUID(), chf.pbt);
                exp2.ckl(n2);
                exp2.ckm(n3);
                this.MessageDelegator.abd(exp2);
                return;
            }
            case 2: {
                assert (objectArray.length == 1) : objectArray.length;
                int n4 = ((ngj)objectArray[0]).sfm();
                if (chf.pbt == null) {
                    return;
                }
                chf.pbv.bds(n4);
                return;
            }
            case 3: {
                chf.pbv.fwp();
                return;
            }
            case 4: {
                boolean bl;
                evq evq2 = (evq)this.MessageDelegator.aap(18717, this.getGUID(), net.dgh);
                evq2.agfm = 1;
                assert (objectArray.length == 1) : objectArray.length;
                evq2.agfn = bl = ((nek)objectArray[0]).rzh();
                this.MessageDelegator.abd(evq2);
                return;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                evi evi2 = (evi)this.MessageDelegator.aap(18725, this.getGUID(), net.bpcc);
                Object object = (String)objectArray[0];
                if (n == 12 && objectArray.length > 1 && objectArray[1] != null) {
                    object = (String)object + ":" + ((ngj)objectArray[1]).sfm();
                }
                evi2.gql = object;
                evi2.rjq = n == 10 ? 4 : (n == 11 ? 5 : (n == 13 ? 7 : 6));
                this.aad(net.dgh, evi2);
                return;
            }
            case 14: 
            case 15: 
            case 16: {
                Object object;
                String string3;
                if (n == 15) {
                    string3 = ((String)objectArray[0]).trim();
                } else {
                    object = (String)objectArray[n == 14 ? 1 : 0];
                    int n5 = rhb.cjm((String)object);
                    if (n5 < 0) {
                        this.aac(new nmc("'" + (String)object + "' is not a faction: use alfar, wolf, human or 1-3."));
                        return;
                    }
                    string3 = n == 14 ? rhb.acq((String)objectArray[0], n5) : String.valueOf(n5);
                }
                object = (evi)this.MessageDelegator.aap(18725, this.getGUID(), net.bpcc);
                ((evi)object).gql = string3;
                ((evi)object).rjq = n == 14 ? 8 : (n == 15 ? 9 : 10);
                this.aad(net.dgh, (SFMessageBase)object);
                return;
            }
            case 5: {
                evq evq3 = (evq)this.MessageDelegator.aap(18717, this.getGUID(), net.dgh);
                evq3.agfm = 2;
                this.MessageDelegator.abd(evq3);
                return;
            }
            case 6: {
                double d;
                assert (objectArray.length == 1) : objectArray.length;
                evq evq4 = (evq)this.MessageDelegator.aap(18717, this.getGUID(), net.dgh);
                evq4.agfm = 3;
                evq4.agfo = d = ((nfi)objectArray[0]).sas();
                this.MessageDelegator.abd(evq4);
                return;
            }
            case 7: {
                double d;
                assert (objectArray.length == 1) : objectArray.length;
                evq evq5 = (evq)this.MessageDelegator.aap(18717, this.getGUID(), net.dgh);
                evq5.agfm = 4;
                evq5.agfp = d = ((nfi)objectArray[0]).sas();
                this.MessageDelegator.abd(evq5);
                return;
            }
            case 8: {
                double d;
                assert (objectArray.length == 1) : objectArray.length;
                evq evq6 = (evq)this.MessageDelegator.aap(18717, this.getGUID(), net.dgh);
                evq6.agfm = 5;
                evq6.agfq = d = ((nfi)objectArray[0]).sas();
                this.MessageDelegator.abd(evq6);
                return;
            }
            case 9: {
                double d;
                assert (objectArray.length == 1) : objectArray.length;
                evq evq7 = (evq)this.MessageDelegator.aap(18717, this.getGUID(), net.dgh);
                evq7.agfm = 6;
                evq7.agfr = d = ((nfi)objectArray[0]).sas();
                this.MessageDelegator.abd(evq7);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            case 0: {
                String string = (String)this.aqk(0);
                return;
            }
        }
        super.aab(n, object);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18695: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

