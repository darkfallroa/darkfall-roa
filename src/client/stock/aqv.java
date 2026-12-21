// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanConstants;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class aqv
extends aqs {
    private SFGUID esz = null;
    private String fjk = null;
    private SFClanAccessLevelType fyi = SFClanAccessLevelType.NoMember;
    private EnumSet fyj = EnumSet.noneOf(SFClanRole.class);
    private long fyk = 0L;
    private List fyl;
    private boolean fym = false;
    private aqt fyn;

    public aqv(aiq aiq2) {
        super(aiq2);
    }

    public SFGUID auz() {
        if (this.fym) {
            return net.boys;
        }
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
        this.btk();
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public SFClanAccessLevelType ayj() {
        return this.fyi;
    }

    public EnumSet ayk() {
        return this.fyj;
    }

    public int avb() {
        return SFClanRole.encode(this.fyj);
    }

    public void aaa(SFClanAccessLevelType sFClanAccessLevelType) {
        this.fyi = sFClanAccessLevelType;
        if (this.fxz.axp() != null) {
            this.fxz.axp().aam(9841, this.fyi.ordinal());
        }
    }

    public void aaa(EnumSet enumSet) {
        this.fyj = enumSet;
        if (this.fxz.axp() != null) {
            this.fxz.axp().aam(9842, SFClanRole.encode(this.fyj));
        }
    }

    public long btf() {
        return this.fyk;
    }

    public void aao(long l) {
        this.fyk = l;
    }

    public boolean btg() {
        return this.fym;
    }

    public void aen(boolean bl) {
        this.fym = bl;
    }

    public SFGUID bth() {
        return this.esz;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bti();
        this.fyn = new aqt(this);
        this.fyn.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.fyn);
        if (this.fyl != null) {
            for (SFMessageBase sFMessageBase : this.fyl) {
                this.receiveMessage(sFMessageBase);
            }
            this.fyl = null;
        }
    }

    public void bce() {
        this.btj();
    }

    public void bju() {
        if (this.auz() == null) {
            return;
        }
        if (this.auz().equals(SFGUID.RESERVED_GUID)) {
            return;
        }
        fax fax2 = (fax)this.MessageDelegator.aap(13836, this.getGUID(), this.auz());
        fax2.aru(this.fxz.getGUID());
        fax2.bgq(this.fxz.getGUID());
        fax2.cld(this.ayj().ordinal());
        fax2.cle(SFClanMemberOperations.MemberDeletedCharacter.ordinal());
        this.MessageDelegator.abd(fax2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.MessageDelegator == null) {
            if (this.fyl == null) {
                this.fyl = ner.rzo();
            }
            this.fyl.add(sFMessageBase);
            return;
        }
        switch (sFMessageBase.kor()) {
            case 13829: {
                this.aaa((fdo)sFMessageBase);
                break;
            }
            case 13827: {
                this.aaa((ezu)sFMessageBase);
                break;
            }
            case 13833: {
                this.aaa((fbx)sFMessageBase);
                break;
            }
            case 13895: {
                this.aaa((ezq)sFMessageBase);
                break;
            }
            case 13837: {
                break;
            }
            case 13917: {
                this.aaa((fcv)sFMessageBase);
                break;
            }
            case 13876: {
                this.aaa((fbg)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ezq ezq2) {
        long l;
        if (this.esz == null || this.fjk == null) {
            assert (this.esz != null);
            assert (this.fjk != null);
            return;
        }
        this.fyk = l = this.MessageDelegator.kbz().getTimeInMillis();
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aag(this.fyk);
        }
        ezr ezr2 = (ezr)this.MessageDelegator.aap(13896, this.GUID, ezq2.aej());
        ezr2.esz = ezq2.esz;
        this.MessageDelegator.abd(ezr2);
    }

    private void aaa(ezu ezu2) {
        assert (this.fxz != null);
        assert (this.fxz.getGUID() != null);
        assert (ezu2.aej() != null);
        ezv ezv2 = (ezv)this.MessageDelegator.aap(13828, this.fxz.getGUID(), ezu2.aej());
        this.MessageDelegator.aab(ezu2, ezv2);
        boolean bl = ezu2.kuj() && this.esz == null && !this.fym && this.fxz.uyx();
        ezv2.ahp(bl ? SFClanConstants.cmwt : this.auz());
        ezv2.acy(bl ? this.fxz.awb() : this.fjk);
        ezv2.aao(this.fyk);
        ezv2.awh(this.fxz.bas());
        this.MessageDelegator.abd(ezv2);
        if (ezu2.kuj() && this.esz == null && !bl) {
            this.fym = true;
        }
    }

    private void aac(gxy gxy2) {
        if (gxy2.akci == 13875) {
            this.fxz.azi().aal(this.esz, null);
            this.fxz.ayl().aap(this.esz, null);
            this.esz = null;
            this.fjk = null;
            this.aaa(SFClanAccessLevelType.NoMember);
            this.btk();
            if (this.Initialized) {
                assert (this.fxz.ayt() != null);
                heo heo2 = (heo)this.MessageDelegator.aap(12049, this.fxz.ayt(), net.boyy);
                heo2.afnn = 12;
                heo2.fjk = this.fjk;
                heo2.han = this.fyi.name();
                this.MessageDelegator.abd(heo2);
            }
            return;
        }
        super.receiveMessage(gxy2);
    }

    private void aaa(fbx fbx2) {
        this.fxz.azi().aal(this.esz, fbx2.auz());
        this.fxz.ayl().aap(this.esz, fbx2.auz());
        this.esz = fbx2.auz();
        this.fjk = fbx2.awc();
        this.aaa(SFClanAccessLevelType.values()[fbx2.kuy()]);
        this.aaa(SFClanRole.decode(fbx2.krt(), SFClanRole.class));
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.ahp(fbx2.auz());
        }
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.acy(fbx2.awc());
        }
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.dml(fbx2.kuy());
            this.fxz.dqj.avd(this.avb());
        }
        if (fbx2.kvf()) {
            this.fym = false;
        }
        this.btk();
        if (this.Initialized) {
            assert (this.fxz.ayt() != null);
            heo heo2 = (heo)this.MessageDelegator.aap(12049, this.fxz.ayt(), net.boyy);
            heo2.afnn = 12;
            heo2.fjk = this.fjk;
            heo2.han = this.fyi.name();
            this.MessageDelegator.abd(heo2);
        }
        this.btj();
        this.fxz.uld();
    }

    private void aaa(fdo fdo2) {
        fdp fdp2 = (fdp)this.MessageDelegator.aap(13830, this.fxz.getGUID(), fdo2.aej());
        this.MessageDelegator.aab(fdo2, fdp2);
        fdp2.clw(this.fyi.ordinal());
        this.MessageDelegator.abd(fdp2);
    }

    private void bti() {
        this.btk();
        if (this.esz == null) {
            return;
        }
        fbf fbf2 = (fbf)this.MessageDelegator.aap(13875, this.getGUID(), this.esz);
        fbf2.acom = true;
        fbf2.dbz = this.fxz.getGUID();
        fbf2.agpv = this.fyi.ordinal();
        fbf2.afxj = SFClanRole.encode(this.fyj);
        fbf2.dak = this.fxz.aqf();
        fbf2.drn = this.fxz.axu();
        fbf2.dro = this.fxz.axw();
        fbf2.ljt = this.fxz.awu();
        fbf2.dqz = this.fxz.avw();
        fbf2.dra = this.fxz.avy();
        fbf2.ljv = this.fxz.bas();
        fbf2.lju = this.fxz.bad();
        this.MessageDelegator.abd(fbf2);
        heo heo2 = (heo)this.MessageDelegator.aap(12049, this.fxz.ayt(), net.boyy);
        heo2.afnn = 12;
        heo2.fjk = this.fjk;
        heo2.han = this.fyi.name();
        this.MessageDelegator.abd(heo2);
    }

    private void btj() {
        if (this.esz == null) {
            return;
        }
        assert (this.fxz != null);
        assert (this.MessageDelegator != null);
        faz faz2 = (faz)this.MessageDelegator.aap(13858, this.fxz.getGUID(), this.esz);
        faz2.afxl = this.fxz.awu();
        faz2.dcl = this.fxz.axt();
        faz2.lju = this.fxz.bad();
        this.MessageDelegator.abd(faz2);
    }

    public void btk() {
        if (this.fxz.axi() == null) {
            return;
        }
        afw afw2 = (afw)this.fxz.axi().gvx().acx(9840);
        if (afw2 == null) {
            return;
        }
        if (this.esz != null && !this.fym) {
            afw2.abk(this.esz);
        } else {
            afw2.abk(null);
        }
        afx afx2 = (afx)this.fxz.axi().gvx().acx(9841);
        if (afx2 == null) {
            return;
        }
        afx2.aet(this.fyi.ordinal());
    }

    private void aaa(fcv fcv2) {
        this.fyn.receiveMessage(fcv2);
    }

    private void aaa(fbg fbg2) {
        if (this.esz != null && !this.fym && this.esz.equals(fbg2.aej())) {
            this.fjk = fbg2.fjk;
            if (this.Initialized) {
                assert (this.fxz.ayt() != null);
                heo heo2 = (heo)this.MessageDelegator.aap(12049, this.fxz.ayt(), net.boyy);
                heo2.afnn = 4;
                heo2.fjk = this.fjk;
                this.MessageDelegator.abd(heo2);
            }
        }
    }
}

