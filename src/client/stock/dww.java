// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dww
extends duw {
    private int EffectType;
    private SFVector3 SourcePosition;
    private double Duration = -2.0;
    private SFGUID aace;
    private SFGUID hjp;
    private final boolean aacf;
    private int aacg = 0;

    public dww() {
        this.ObjectType = 46;
        this.aacf = SFDarkfallConfig.bpli;
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            nhv.aav(5, this.getClass().getName(), "initialize() : Already Initialized." + this.toString());
            assert (false);
            return;
        }
        this.jzm();
        if (SFDarkfallConfig.bpli) {
            this.ObjectDescriptionFilename = "gizmos\\gizmo_ambienteffect_01.xml";
            this.Rotation = new nir();
            super.initialize();
            this.ObjectDescriptionFilename = SFSpecialEffectConstants.cch(this.EffectType);
            if (SFDarkfallConfig.bpli) {
                // empty if block
            }
        }
        if (!this.aacf) {
            this.MessageDelegator.aoi(this.GUID);
        }
        this.Initialized = true;
    }

    private void jzm() {
        if (this.EffectType <= 0) {
            return;
        }
        assert (this.EffectType > 0);
        SFGUID sFGUID = null;
        sFGUID = net.bpfw != null ? net.bpfw : net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.setDuration(this.Duration);
        gsk2.adm(this.Position);
        gsk2.setTargetObjectGUID(this.aace);
        int n = 8;
        if (this.SourcePosition != null) {
            gsk2.adl(this.SourcePosition);
            n |= 2;
        }
        gsk2.ctm(n);
        gsk2.setSpecialEffectType(this.EffectType);
        gsk2.ayt(this.aacf);
        this.MessageDelegator.abd(gsk2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 13059) {
            this.hjp = ((gse)sFMessageBase).hjp;
            if (this.aacg > 0 && this.aacf) {
                this.jzn();
                --this.aacg;
            }
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    protected void aaa(gda gda2) {
        if (gda2.lho() == 32 || gda2.lho() == 33) {
            nhv.aav(5, this.getClass().getName(), "handleObjectMoveMessage() : Axis alignment not supported.");
            return;
        }
        if (gda2.getPosition().isZero() && gda2.getRotation().shq().isZero()) {
            nhv.aav(0, this.getClass().getName(), "handleObjectMoveMessage() : POS && ROT IS ZERO FOR OBJECT [" + this.ObjectDescriptionFilename + "] \n\n");
            return;
        }
        if (this.ServerObject) {
            miz miz2 = (miz)this.MessageDelegator.aae(1025);
            miz2.blu(this.GUID);
            miz2.ahm(this.ple);
            miz2.blac = gda2.lho();
            miz2.blad = gda2.getPosition().x;
            miz2.blae = gda2.getPosition().y;
            miz2.blaf = gda2.getPosition().z;
            miz2.bbm = gda2.getRotation().x;
            miz2.bbn = gda2.getRotation().y;
            miz2.bbo = gda2.getRotation().z;
            miz2.blag = gda2.getRotation().btms;
            nhv.aav(0, this.getClass().getName(), "handleObjectMoveMessage() : (Server) Obj[" + this.ObjectDescriptionFilename + "].  Sending Req. TickNr[" + this.CurrentTime.TickCount + "], Type=" + gda2.lho() + ", GUID=" + String.valueOf(this.GUID) + ", Got from Message: Position=" + String.valueOf(gda2.getPosition()) + " and Rotation=" + String.valueOf(gda2.getRotation()));
            this.MessageDelegator.aaa(miz2);
            this.jzn();
            return;
        }
    }

    @Override
    protected void aaa(mrx mrx2) {
        this.jzn();
        super.aaa(mrx2);
        this.jzm();
    }

    @Override
    protected void aaa(mtk mtk2) {
        this.jzn();
        super.aaa(mtk2);
        this.jzm();
    }

    @Override
    public void cleanUp() {
        assert (!this.CleanedUp) : "Already cleaned up!";
        nhv.aav(0, this.getClass().getSimpleName(), "cleanUp() : Removing GUID = " + String.valueOf(this.GUID));
        this.jzn();
        if (SFDarkfallConfig.bpli) {
            mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
            mjc2.blu(this.GUID);
            mjc2.cqn(mjc.aiuy);
            mjc2.ahm(this.GUID);
            this.MessageDelegator.aaa(mjc2);
        }
        this.CleanedUp = true;
    }

    private void jzn() {
        if (this.aacf) {
            if (this.hjp != null) {
                gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
                gsm2.ajtn = 1;
                gsm2.hjp = this.hjp;
                this.MessageDelegator.abd(gsm2);
                this.hjp = null;
            } else {
                ++this.aacg;
                nhv.aav(5, this.getClass().getName(), "removeSpecialEffect() : special effect not successfully removed because special effect guid was not available");
            }
        }
    }

    @Override
    public void aab(duz duz2) {
        super.aab(duz2);
        dww dww2 = (dww)duz2;
        dww2.cfo(this.EffectType);
        dww2.agd(this.Duration);
        dww2.agq(this.SourcePosition);
        dww2.bea(this.aace);
    }

    @Override
    public String toString() {
        return "SFSpecialEffectStarterLogic. GUID  " + String.valueOf(this.GUID) + ", EffectType = " + this.EffectType;
    }

    public final double jzo() {
        return this.Duration;
    }

    public final void agd(double d) {
        this.Duration = d;
    }

    public final int jzp() {
        return this.EffectType;
    }

    public final void cfo(int n) {
        this.EffectType = n;
    }

    public final SFVector3 jzq() {
        return this.SourcePosition;
    }

    public final void agq(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public SFGUID jzr() {
        return this.aace;
    }

    public void bea(SFGUID sFGUID) {
        this.aace = sFGUID;
    }
}

