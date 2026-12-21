// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class euk
extends dun {
    private SFGUID L = null;
    private String K = null;
    private SFClanAccessLevelType fBr = SFClanAccessLevelType.NoMember;
    private long eoG = 0L;
    private List fBs;
    private boolean fBt = false;
    private hhb fBu;

    public euk(jis jis2) {
        super(jis2);
    }

    public SFGUID nu() {
        if (this.fBt) {
            return bvd.cVR;
        }
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
        this.aIw();
    }

    public String oP() {
        return this.K;
    }

    public void bM(String string) {
        this.K = string;
    }

    public SFClanAccessLevelType aIp() {
        return this.fBr;
    }

    public void b(SFClanAccessLevelType sFClanAccessLevelType) {
        this.fBr = sFClanAccessLevelType;
    }

    public long aoL() {
        return this.eoG;
    }

    public void m(long l2) {
        this.eoG = l2;
    }

    public boolean aIq() {
        return this.fBt;
    }

    public void hF(boolean bl2) {
        this.fBt = bl2;
    }

    public SFGUID aIr() {
        return this.L;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aIu();
        this.fBu = new hhb(this);
        this.fBu.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.fBu);
        if (this.fBs != null) {
            for (SFMessageBase sFMessageBase : this.fBs) {
                this.receiveMessage(sFMessageBase);
            }
            this.fBs = null;
        }
    }

    public void aIs() {
        this.aIv();
    }

    public void aIt() {
        if (this.nu() == null) {
            return;
        }
        if (this.nu().equals(SFGUID.RESERVED_GUID)) {
            return;
        }
        afb afb2 = (afb)this.MessageDelegator.a(13836, this.getGUID(), this.nu());
        afb2.as(this.gT.getGUID());
        afb2.q(this.gT.getGUID());
        afb2.dD(this.aIp().ordinal());
        afb2.dE(SFClanMemberOperations.MemberDeletedCharacter.ordinal());
        this.MessageDelegator.w(afb2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.MessageDelegator == null) {
            if (this.fBs == null) {
                this.fBs = kvs.cgD();
            }
            this.fBs.add(sFMessageBase);
            return;
        }
        switch (sFMessageBase.caC()) {
            case 13829: {
                this.a((ksf)sFMessageBase);
                break;
            }
            case 13827: {
                this.a((epn)sFMessageBase);
                break;
            }
            case 13833: {
                this.a((auf)sFMessageBase);
                break;
            }
            case 13895: {
                this.a((lzn)sFMessageBase);
                break;
            }
            case 13837: {
                break;
            }
            case 13917: {
                this.a((hvh)sFMessageBase);
                break;
            }
            case 13876: {
                this.a((dqb)sFMessageBase);
                break;
            }
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lzn lzn2) {
        long l2;
        if (this.L == null || this.K == null) {
            assert (this.L != null);
            assert (this.K != null);
            return;
        }
        this.eoG = l2 = this.MessageDelegator.aKo().getTimeInMillis();
        gwv gwv2 = (gwv)this.MessageDelegator.a(13896, this.GUID, lzn2.cC());
        gwv2.L = lzn2.L;
        this.MessageDelegator.w(gwv2);
    }

    private void a(epn epn2) {
        assert (this.gT != null);
        assert (this.gT.getGUID() != null);
        assert (epn2.cC() != null);
        ddb ddb2 = (ddb)this.MessageDelegator.a(13828, this.gT.getGUID(), epn2.cC());
        this.MessageDelegator.a(epn2, ddb2);
        ddb2.ai(this.nu());
        ddb2.bM(this.K);
        ddb2.m(this.eoG);
        ddb2.pX(this.gT.IM());
        this.MessageDelegator.w(ddb2);
        if (epn2.aFL() && this.L == null) {
            this.fBt = true;
        }
    }

    private void a(lpv lpv2) {
        if (lpv2.lqO == 13875) {
            this.gT.bRq().q(this.L, null);
            this.gT.bRd().Y(this.L, null);
            this.L = null;
            this.K = null;
            this.fBr = SFClanAccessLevelType.NoMember;
            this.aIw();
            if (this.Initialized) {
                assert (this.gT.bRj() != null);
                eet eet2 = (eet)this.MessageDelegator.a(12049, this.gT.bRj(), bvd.cVY);
                eet2.RV = 12;
                eet2.K = this.K;
                eet2.aFl = this.fBr.name();
                this.MessageDelegator.w(eet2);
            }
            return;
        }
        super.receiveMessage(lpv2);
    }

    private void a(auf auf2) {
        this.gT.bRq().q(this.L, auf2.nu());
        this.gT.bRd().Y(this.L, auf2.nu());
        this.L = auf2.nu();
        this.K = auf2.oP();
        this.fBr = SFClanAccessLevelType.values()[auf2.uT()];
        if (auf2.Ev()) {
            this.fBt = false;
        }
        this.aIw();
        if (this.Initialized) {
            assert (this.gT.bRj() != null);
            eet eet2 = (eet)this.MessageDelegator.a(12049, this.gT.bRj(), bvd.cVY);
            eet2.RV = 12;
            eet2.K = this.K;
            eet2.aFl = this.fBr.name();
            this.MessageDelegator.w(eet2);
        }
        this.aIv();
    }

    private void a(ksf ksf2) {
        fqv fqv2 = (fqv)this.MessageDelegator.a(13830, this.gT.getGUID(), ksf2.cC());
        this.MessageDelegator.a(ksf2, fqv2);
        fqv2.ug(this.fBr.ordinal());
        this.MessageDelegator.w(fqv2);
    }

    private void aIu() {
        this.aIw();
        if (this.L == null) {
            return;
        }
        gl gl2 = (gl)this.MessageDelegator.a(13875, this.getGUID(), this.L);
        gl2.jse = true;
        gl2.kT = this.gT.getGUID();
        gl2.kU = this.fBr.ordinal();
        gl2.kS = this.gT.getAlignment();
        gl2.kX = this.gT.uw();
        gl2.kY = this.gT.uy();
        gl2.kZ = this.gT.bQJ();
        gl2.kV = this.gT.us();
        gl2.kW = this.gT.ut();
        gl2.aKJ = this.gT.IM();
        this.MessageDelegator.w(gl2);
        eet eet2 = (eet)this.MessageDelegator.a(12049, this.gT.bRj(), bvd.cVY);
        eet2.RV = 12;
        eet2.K = this.K;
        eet2.aFl = this.fBr.name();
        this.MessageDelegator.w(eet2);
    }

    private void aIv() {
        if (this.L == null) {
            return;
        }
        assert (this.gT != null);
        assert (this.MessageDelegator != null);
        hyt hyt2 = (hyt)this.MessageDelegator.a(13858, this.gT.getGUID(), this.L);
        hyt2.ann = this.gT.bQJ();
        hyt2.ano = this.gT.uD();
        hyt2.la = this.gT.bPS();
        this.MessageDelegator.w(hyt2);
    }

    public void aIw() {
        if (this.gT.bQR() == null) {
            return;
        }
        jeh jeh2 = (jeh)this.gT.bQR().aup().js(9840);
        if (jeh2 == null) {
            return;
        }
        if (this.L != null && !this.fBt) {
            jeh2.kF(this.L);
        } else {
            jeh2.kF(null);
        }
    }

    private void a(hvh hvh2) {
        this.fBu.receiveMessage(hvh2);
    }

    private void a(dqb dqb2) {
        if (this.L != null && !this.fBt && this.L.equals(dqb2.cC())) {
            this.K = dqb2.K;
            if (this.Initialized) {
                assert (this.gT.bRj() != null);
                eet eet2 = (eet)this.MessageDelegator.a(12049, this.gT.bRj(), bvd.cVY);
                eet2.RV = 4;
                eet2.K = this.K;
                this.MessageDelegator.w(eet2);
            }
        }
    }
}

