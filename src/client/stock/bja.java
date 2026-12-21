// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bja
extends bbe {
    private static final int jtp = 10000;
    private static final nlg jtq = new nly("null");
    protected static final bkr jtr = bkr.ksq;
    private static final dao[] jts = new dao[0];
    private Set jtt = ner.rzu();
    public static final bbf jtu = new bbf(bja.class, bbe.hqs, "ChatProxy", jts, null);
    protected static final SFChatCommandParameter[] jtv = new SFChatCommandParameter[0];
    private final ndf jtw = new bjb(this);
    private final ndf jtx = new bjc(this);
    private final ndj jty = new bjd(this);
    private final nfg jtz = new nfg();
    protected final njj jua;
    boolean Initialized;

    public bja(bbf bbf2) {
        super(bbf2);
        this.jua = new njj(this.jtz.bsyj, this.jty, this.jtx);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.ess().equals(this.getGUID()));
        if (this.jtz.abs(sFMessageBase)) {
            return;
        }
        assert (false) : sFMessageBase;
    }

    @Override
    public void cnd() {
        this.Initialized = true;
        super.cnd();
        this.ahp(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    public void aab(int n, Object[] objectArray, String string) {
        assert (this.Initialized);
        assert (nfe.ahn(objectArray));
        assert (false) : n;
    }

    void aaa(int n, Object[] objectArray) {
        switch (objectArray.length) {
            case 0: {
                this.ati(n);
                break;
            }
            case 1: {
                this.aad(n, objectArray[0]);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void ati(int n) {
        Object object = this.aqk(n);
        dao dao2 = this.cna().aql(n);
        nlg nlg2 = object == null ? jtq : dao2.aar(object);
        this.aab(nfb.bqzc.aad(new nly(dao2.hzl()), nlg2));
    }

    private void aad(int n, Object object) {
        dao dao2 = this.cna().aql(n);
        Object object2 = object;
        Class clazz = dao2.hzo();
        if (clazz == SFVector3.class) {
            object2 = SFVector3.fromString((String)object);
        } else if (clazz == nir.class) {
            object2 = nir.brx((String)object);
        }
        int n2 = dao2.aao(object2);
        if (n2 != 0) {
            nlg nlg2 = nfb.bqkw;
            if (dao2 instanceof dav) {
                dav dav2 = (dav)dao2;
                nlg nlg3 = dav2.aar(object);
                switch (n2) {
                    case 3: {
                        nlg nlg4 = dav2.aar(dav2.iaa());
                        nlg2 = nfb.bqzt.aad(nlg3, nlg4);
                        break;
                    }
                    case 4: {
                        nlg nlg5 = dav2.aar(dav2.iaa());
                        nlg2 = nfb.bqzu.aad(nlg3, nlg5);
                        break;
                    }
                }
            }
            this.aac(nlg2);
            return;
        }
        this.aaa(n, object2);
    }

    protected final void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        if (SFDarkfallConfig.dep.ordinal() >= sFPlayerAccessLevelType.ordinal()) {
            this.aaa(true, n, string, nlg2, sFChatCommandParameterArray);
            this.jtt.add(n);
        }
    }

    protected final void dta() {
        for (Integer n : this.jtt) {
            this.aaa(false, (int)n, null, null, null);
        }
        this.jtt.clear();
    }

    private final void aaa(boolean bl, int n, String string, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        if (bl) {
            assert (string != null);
            assert (nlg2 != null);
            assert (sFChatCommandParameterArray != null);
            etq etq2 = (etq)this.aag(2306, net.bpda);
            etq2.agat = n;
            etq2.agaw = string;
            etq2.agax = nlg2;
            etq2.agay = sFChatCommandParameterArray;
            this.aaj(etq2);
        } else {
            etp etp2 = (etp)this.aag(2307, net.bpda);
            etp2.agat = n;
            this.aaj(etp2);
        }
    }

    protected final void aab(nlg nlg2) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nlg2};
        this.MessageDelegator.abd(euj2);
    }

    protected final void aac(nlg nlg2) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        euj2.agbe = new nlg[]{nlg2};
        this.MessageDelegator.abd(euj2);
    }

    protected final SFMessageBase aag(int n, SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.MessageDelegator.aap(n, this.GUID, sFGUID);
        assert (sFMessageBase != null);
        assert (sFMessageBase.kor() == 0 || sFMessageBase.kor() == n);
        return sFMessageBase;
    }

    protected final void aaj(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFMessageBase.aej() == this.GUID);
        assert (sFMessageBase.ess() != null);
        this.MessageDelegator.abc(sFMessageBase);
    }

    protected final void aad(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (sFMessageBase != null);
        gxx gxx2 = (gxx)this.MessageDelegator.aap(11078, this.GUID, sFGUID);
        gxx2.akcd = sFMessageBase;
        this.MessageDelegator.abc(gxx2);
    }

    protected final mfr atj(int n) {
        mfr mfr2 = this.MessageDelegator.aae(n);
        assert (mfr2 != null);
        assert (mfr2.getRequestType() == n) : mfr2.getRequestType();
        mfr2.blu(this.GUID);
        return mfr2;
    }

    protected final void aab(mfr mfr2) {
        assert (this.Initialized);
        assert (mfr2.qvt() == this.GUID) : mfr2.qvt();
        this.MessageDelegator.aaa(mfr2);
    }

    protected final void aaa(mez mez2) {
        assert (this.Initialized);
        this.MessageDelegator.aab(mez2);
    }

    private SFChatCommandParameter$TYPE aaa(Class clazz) {
        if (clazz == nek.class) {
            return SFChatCommandParameter$TYPE.BOOLEAN;
        }
        if (clazz == ngj.class) {
            return SFChatCommandParameter$TYPE.INTEGER;
        }
        if (clazz == nfu.class) {
            return SFChatCommandParameter$TYPE.FLOAT;
        }
        if (clazz == nfi.class) {
            return SFChatCommandParameter$TYPE.DOUBLE;
        }
        if (clazz == String.class) {
            return SFChatCommandParameter$TYPE.STRING;
        }
        return SFChatCommandParameter$TYPE.STRING;
    }

    protected final void aaf(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aho(boolean bl) {
        if (!bl) {
            return;
        }
        bbf bbf2 = this.cna();
        int n = bbf2.cnj();
        for (int i = 0; i < n; ++i) {
            dao dao2 = bbf2.aql(i);
            if (SFDarkfallConfig.dep.ordinal() < dao2.tct.ordinal()) continue;
            int n2 = 10000 + i;
            String string = null;
            nlg nlg2 = null;
            SFChatCommandParameter[] sFChatCommandParameterArray = null;
            if (bl) {
                string = dao2.hzl();
                nlg2 = dao2.hzm();
                assert (nlg2 != null);
                SFChatCommandParameter$TYPE sFChatCommandParameter$TYPE = this.aaa(dao2.hzo());
                nlg nlg3 = null;
                if (dao2 instanceof dav) {
                    dav dav2 = (dav)dao2;
                    nlg3 = nfb.bqzr.aad(dao2.aar(dao2.hzp()), dao2.aar(dav2.iaa()), dao2.aar(dav2.iab()));
                } else {
                    nlg3 = nfb.bqzs.aad(dao2.aar(dao2.hzp()));
                }
                sFChatCommandParameterArray = new SFChatCommandParameter[]{new SFChatCommandParameter("value", sFChatCommandParameter$TYPE, true, nlg3)};
            }
            this.aaa(bl, n2, string, nlg2, sFChatCommandParameterArray);
        }
    }

    private void ahp(boolean bl) {
        this.aho(bl);
        this.jua.btpz.aab(bl, eub.class, this.jtw);
    }

    static /* synthetic */ SFGUID aaa(bja bja2) {
        return bja2.GUID;
    }

    static /* synthetic */ SFGUID aab(bja bja2) {
        return bja2.GUID;
    }

    static /* synthetic */ SFGUID aac(bja bja2) {
        return bja2.GUID;
    }
}

