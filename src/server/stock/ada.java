// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ada
extends esw
implements lct,
lug {
    private final jnz aio;
    private frf aip;
    private fwj aiq;
    private frf air;
    private frf ais;
    private static final int ait = 1;
    private static final int aiu = 2;
    private static final int aiv = 3;
    private static final int aiw = 4;
    private static final int aix = 5;
    private double aiy = 0.0;
    private SFGUID aiz = null;
    private fsm aiA = null;
    private static final float aiB = 1.0f;
    private static final double aiD = 864000.0;
    private static final double aiF = 300.0;
    private double abY = 10.0;
    private double aiG = 0.0;
    private SFVector3 aiH;
    private jei aiI;

    public ada(jnz jnz2) {
        this.aio = jnz2;
        this.abY = 60.0;
    }

    private boolean tk() {
        return this.abY > 0.0;
    }

    public final void b(frf frf2) {
        this.aip = frf2;
        this.tl();
    }

    private void tl() {
        Map map2 = ezk.iG(this.aip.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Fortress Main");
        if (dqc2 == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = new SFVector3();
        jei jei2 = new jei();
        dqc2.a(this.aip.bu().Js(), this.aip.bu().Jt(), sFVector3, jei2);
        this.aiH = sFVector3;
        this.aiI = jei2;
    }

    public void tm() {
        assert (this.aiH != null);
        assert (this.aiI != null);
        if (this.tk()) {
            this.tn();
        } else {
            this.tq();
        }
    }

    private void tn() {
        assert (this.aip != null);
        String string = this.aip.getResourceName();
        string = string.replace(" Base", " Invulnerable");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        assert (this.aiH != null);
        assert (this.aiI != null);
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.j(3);
        lkj2.S(n2);
        lkj2.setPosition(this.aiH);
        lkj2.setRotation(this.aiI);
        lkj2.ep(true);
        lkj2.eu(this.getGUID());
        this.MessageDelegator.w(lkj2);
    }

    private void to() {
        assert (this.aip != null);
        String string = this.aip.getResourceName();
        string = string.replace(" Base", " Invulnerable");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        assert (this.aiH != null);
        assert (this.aiI != null);
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.j(2);
        lkj2.S(n2);
        lkj2.setPosition(this.aiH);
        lkj2.setRotation(this.aiI);
        lkj2.ep(true);
        lkj2.eu(this.getGUID());
        this.MessageDelegator.w(lkj2);
    }

    private void tp() {
        assert (this.aip != null);
        String string = this.aip.getResourceName();
        string = string.replace(" Base", " Main Rubble");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        assert (this.aiH != null);
        assert (this.aiI != null);
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.j(1);
        lkj2.S(n2);
        lkj2.setPosition(this.aiH);
        lkj2.setRotation(this.aiI);
        lkj2.ep(true);
        lkj2.eu(this.getGUID());
        this.MessageDelegator.w(lkj2);
        this.aiG = this.MessageDelegator.yx().TotalTime;
    }

    private void tq() {
        assert (this.aip != null);
        String string = this.aip.getResourceName();
        string = string.replace(" Base", " Main");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        assert (this.aiH != null);
        assert (this.aiI != null);
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
        hyl2.j(5);
        hyl2.S(n2);
        hyl2.setPosition(this.aiH);
        hyl2.setRotation(this.aiI);
        hyl2.ep(true);
        hyl2.eu(this.getGUID());
        this.MessageDelegator.w(hyl2);
    }

    private void tr() {
        assert (this.aip != null);
        String string = this.aip.getResourceName();
        string = string.replace(" Base", " Main");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        assert (this.aiH != null);
        assert (this.aiI != null);
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
        hyl2.j(4);
        hyl2.S(n2);
        hyl2.setPosition(this.aiH);
        hyl2.setRotation(this.aiI);
        hyl2.ep(true);
        hyl2.eu(this.getGUID());
        this.MessageDelegator.w(hyl2);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.abY -= sFGameTime.FrameTime;
        this.tA();
        this.tB();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19458: {
                this.c((hgk)sFMessageBase);
                break;
            }
            case 25346: {
                this.b((dh)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void c(hgk hgk2) {
        assert (hgk2.bpJ() != null);
        this.aiq = hgk2.bpJ();
        this.MessageDelegator.a(this.aiq);
        this.aiq.c(this);
        if (hgk2.ac() == 4) {
            assert (lut.lys > 0);
            this.aiq.d(lut.lys, this.aio.bSX());
        } else {
            assert (hgk2.ac() == 5);
            this.abY = 0.0;
            this.tw();
        }
    }

    private void b(dh dh2) {
        assert (dh2.bT() != null);
        if (dh2.ac() == 1) {
            this.air = dh2.bT();
            this.MessageDelegator.a(this.air);
            assert (lut.lyq > 0);
            this.air.d(lut.lyq, this.aio.bSX());
        } else if (dh2.ac() == 2) {
            this.ais = dh2.bT();
            this.MessageDelegator.a(this.ais);
            assert (lut.lyr > 0);
            this.ais.d(lut.lyr, this.aio.bSX());
            this.tv();
        } else if (dh2.ac() == 3) {
            this.ais = dh2.bT();
            this.MessageDelegator.a(this.ais);
            this.tw();
        } else assert (false);
    }

    private void ts() {
        if (this.aiq == null) {
            return;
        }
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), bvd.cWB);
        cjx2.Xd = this.aiq.getGUID();
        cjx2.dGZ = true;
        this.MessageDelegator.w(cjx2);
        this.MessageDelegator.bv(this.aiq.getGUID());
        this.aiq = null;
    }

    private void tt() {
        if (this.air == null) {
            return;
        }
        kdc kdc2 = (kdc)this.MessageDelegator.a(25347, this.getGUID(), bvd.cWP);
        kdc2.fo = this.air.getGUID();
        kdc2.apc = true;
        this.MessageDelegator.w(kdc2);
        this.MessageDelegator.bv(this.air.getGUID());
        this.air = null;
    }

    private void tu() {
        if (this.ais == null) {
            return;
        }
        kdc kdc2 = (kdc)this.MessageDelegator.a(25347, this.getGUID(), bvd.cWP);
        kdc2.fo = this.ais.getGUID();
        kdc2.apc = true;
        this.MessageDelegator.w(kdc2);
        this.MessageDelegator.bv(this.ais.getGUID());
        this.ais = null;
    }

    @Override
    public void b(gcu gcu2) {
        assert (gcu2 == this.aiq);
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        if (gcu2 != this.aiq) {
            return true;
        }
        if (efr2.getType() != 352) {
            return true;
        }
        fsm fsm2 = (fsm)this.aiq.iC().bjm();
        if (fsm2 == null) {
            dkh.c(5, "SFFortressSystemMainElementManager", "handleFloatAttributeBelowMin() LastEventOccured is null.");
            dkh.c(5, "SFFortressSystemMainElementManager", "handleFloatAttributeBelowMin() Either a bug or someone changed the health through a chatcommand.");
            return false;
        }
        assert (fsm2.IW != null);
        if (this.aiz != null) {
            return false;
        }
        if (fsm2.IW == null) {
            this.tz();
            efr2.cL(1.0f);
            return false;
        }
        this.aiA = fsm2;
        if (hsj.bvJ().isDescendant(fsm2.NG, lft.kYd)) {
            this.tz();
            efr2.cL(1.0f);
            return false;
        }
        this.aiz = bvd.dO(fsm2.IW);
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.aiz);
        this.MessageDelegator.w(gmi2);
        return false;
    }

    private void a(aem aem2) {
        eur eur2;
        if (aem2.nu() == null || SFGUID.RESERVED_GUID.equals(aem2.nu())) {
            this.a(this.aiz, SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAN_NOT_CONQUER_BECAUSE_OF_CLAN);
            this.aiz = null;
            this.aiA = null;
            efr efr2 = (efr)this.aiq.aup().js(352);
            this.tz();
            efr2.cL(1.0f);
            return;
        }
        if (aem2.IM()) {
            this.a(this.aiz, SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_FORTRESS_CONQUEST_NOT_PERMITTED);
            this.aiz = null;
            this.aiA = null;
            efr efr3 = (efr)this.aiq.aup().js(352);
            this.tz();
            efr3.cL(1.0f);
            return;
        }
        if (this.aiA != null) {
            this.aiq.iC().a(5, this.aiA);
        }
        this.ty();
        this.aG(true);
        if (this.aio.aRN() != null && !this.aio.aRN().equals(aem2.nu())) {
            eur2 = (akc)this.MessageDelegator.a(24838, this.getGUID(), this.aio.aRN());
            ((akc)eur2).aDY = aem2.oP();
            ((akc)eur2).aDX = 2;
            ((akc)eur2).adm = this.aio.getGUID();
            this.MessageDelegator.w(eur2);
        }
        eur2 = (cki)this.MessageDelegator.a(24837, this.getGUID(), aem2.nu());
        eur2.dHC = this.aiz;
        eur2.adm = this.aio.getGUID();
        eur2.dHB = this.aio.bAw();
        eur2.dHD = this.aiq.bu().getPosition();
        eur2.LZ = this.aio.aRN() != null && this.aio.aRN().equals(aem2.nu()) ? 1 : 2;
        this.MessageDelegator.w(eur2);
        this.aiz = null;
        this.aiy = this.MessageDelegator.yx().TotalTime;
        this.a(aem2.nu(), aem2.oP(), aem2.us(), aem2.ut());
    }

    private void tv() {
        this.abY = 864000.0;
        this.tw();
    }

    private void tw() {
        btz btz2 = (btz)this.MessageDelegator.a(11099, this.getGUID(), bvd.cZv);
        btz2.Position = this.aio.bSS();
        btz2.Duration = this.abY;
        btz2.amg = this.MessageDelegator.yx().TotalTime;
        btz2.bxp = 0;
        btz2.cQS = this.aio.getGUID();
        btz2.DisplayName = this.aio.bAw();
        btz2.ResourceType = lft.lbV;
        this.MessageDelegator.w(btz2);
    }

    private void tx() {
        this.abY = 0.0;
    }

    private void a(SFGUID sFGUID, String string, String string2, String string3) {
        this.aio.i(string, sFGUID);
        this.ts();
        this.tp();
    }

    private void a(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void a(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = null;
        this.MessageDelegator.w(heu2);
    }

    private void aG(boolean bl2) {
        bka bka2 = (bka)this.aiq.aup().js(352);
        assert (bka2 != null);
        if (bl2) {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void ty() {
        this.tz();
        ((bka)this.aiq.baZ().jt(352)).abq();
    }

    protected void tz() {
        dsy dsy2 = this.aiq.aup().js(352);
        if (dsy2 == null) {
            dkh.c(5, "SFFortressSystemMainElementManager", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(dsy2 instanceof cbw)) {
            dkh.c(5, "SFFortressSystemMainElementManager", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        cbw cbw2 = (cbw)dsy2;
        cbw2.ef(true);
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        if (efr2.getType() != 352) {
            return;
        }
        if (gcu2.baZ() != null) {
            float f2 = efr2.OX() / gcu2.baZ().ps(352);
        }
    }

    private void tA() {
        if (this.air == null) {
            return;
        }
        if (this.aiG + 300.0 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        this.tt();
        this.to();
    }

    private void tB() {
        if (this.ais == null) {
            return;
        }
        if (this.abY > 0.0) {
            return;
        }
        this.tx();
        assert (this.ais != null);
        this.tu();
        this.aio.bSR();
        this.tr();
        if (this.aio.aRN() != null) {
            abl abl2 = (abl)this.MessageDelegator.a(24839, this.getGUID(), this.aio.aRN());
            abl2.RV = 1;
            abl2.adm = this.getGUID();
            this.MessageDelegator.w(abl2);
        }
    }

    public final double tC() {
        return this.abY;
    }

    public final void x(double d2) {
        this.abY = d2;
    }
}

