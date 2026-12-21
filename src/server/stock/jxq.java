// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class jxq
extends acz {
    private lug aCz = null;
    private aoy aCw = new aoy(this);
    protected cuf gWa = null;
    protected String qo = null;
    protected int[] mp = null;
    private static final float aiB = 10.0f;
    private SFGUID aiz = null;
    private fsm aiA = null;

    public jxq(boolean bl2) {
        super(bl2);
    }

    public lug aXa() {
        return this.aCz;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aCw != null) {
            this.aCw.doTick(sFGameTime);
        }
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    public boolean FY(int n2) {
        if (this.mp == null) {
            return true;
        }
        if (this.mp.length == 0) {
            return true;
        }
        for (int n3 : this.mp) {
            if (n3 != n2) continue;
            return true;
        }
        return false;
    }

    public Set bIU() {
        return this.Rs.keySet();
    }

    public Map cvV() {
        return this.Rs;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            switch (sFMessageBase.caC()) {
                case 12812: {
                    this.a((aem)sFMessageBase);
                    break;
                }
                case 17415: {
                    this.a((fjy)sFMessageBase);
                    break;
                }
                case 17417: {
                    this.a((cfz)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    public cuf aXc() {
        return this.gWa;
    }

    public void c(cuf cuf2) {
        this.gWa = cuf2;
    }

    private void a(fjy fjy2) {
        assert (false) : "SHOULD NOT HAPPEN HERE!";
        aru aru2 = (aru)this.MessageDelegator.a(17416, this.getGUID(), fjy2.cC());
        this.MessageDelegator.a(fjy2, aru2);
        aru2.bu(false);
        this.MessageDelegator.w(aru2);
    }

    private void a(cfz cfz2) {
        if (this instanceof iax) assert (false) : "SHOULD NOT HAPPEN HERE!";
        if (!this.aQ(cfz2.kT)) {
            return;
        }
        this.aR(cfz2.kT);
    }

    public String wC() {
        return this.qo;
    }

    public void ca(String string) {
        this.qo = string;
    }

    public int[] bVI() {
        return this.mp;
    }

    public void aa(int[] nArray) {
        this.mp = nArray;
    }

    public void a(lbp lbp2, int n2, SFGUID sFGUID) {
        czb czb2 = (czb)this.MessageDelegator.a(17410, sFGUID, lbp2.cC());
        this.MessageDelegator.a(lbp2, czb2);
        czb2.azf = n2;
        czb2.aik = this.tj();
        czb2.ain = this.th();
        czb2.qo = this.qo;
        czb2.azg = this.ta();
        this.MessageDelegator.w(czb2);
    }

    public void a(knp knp2, int n2, SFGUID sFGUID) {
        ahy ahy2 = (ahy)this.MessageDelegator.a(17425, sFGUID, knp2.cC());
        this.MessageDelegator.a(knp2, ahy2);
        ahy2.azf = n2;
        ahy2.aik = this.tj();
        ahy2.ain = this.th();
        ahy2.qo = this.qo;
        ahy2.azg = this.ta();
        this.MessageDelegator.w(ahy2);
    }

    public void jo() {
        this.q();
    }

    public void tW(int n2) {
        assert (false);
    }

    public int w(SFGUID sFGUID, int n2) {
        assert (false);
        return -1;
    }

    @Override
    public void a(efr efr2) {
        if (efr2.getType() == 352) {
            fsm fsm2 = (fsm)this.aCw.bjm();
            if (fsm2 == null) {
                dkh.c(5, "SFBindStoneServer", "handleFloatAttributeBelowMin() LastEventOccured is null.");
                dkh.c(5, "SFBindStoneServer", "handleFloatAttributeBelowMin() Either a bug or someone changed the health through a chatcommand.");
                return;
            }
            assert (fsm2.IW != null);
            if (this.aiz != null) {
                return;
            }
            if (fsm2.IW == null) {
                this.tz();
                efr2.cL(10.0f);
                return;
            }
            this.aiA = fsm2;
            if (hsj.bvJ().isDescendant(fsm2.NG, lft.kYd)) {
                this.tz();
                efr2.cL(10.0f);
                return;
            }
            this.aiz = bvd.dO(fsm2.IW);
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.aiz);
            this.MessageDelegator.w(gmi2);
            return;
        }
        super.a(efr2);
    }

    private void a(aem aem2) {
        if (aem2.IM()) {
            this.a(this.aiz, SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CITY_CONQUEST_NOT_PERMITTED, new hbe[0]);
            this.aiz = null;
            this.aiA = null;
            efr efr2 = (efr)this.aup().js(352);
            this.tz();
            efr2.cL(10.0f);
            return;
        }
        if (this.aCz != null) {
            this.aCz.b(this);
        }
    }

    private void a(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void tz() {
        dsy dsy2 = this.aup().js(352);
        if (dsy2 == null) {
            dkh.c(5, "SFBindStoneServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(dsy2 instanceof cbw)) {
            dkh.c(5, "SFBindStoneServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        cbw cbw2 = (cbw)dsy2;
        cbw2.ef(true);
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
    }
}

