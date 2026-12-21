// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fbo
extends kjn {
    public static final int dDl = 1;
    public static final aej aP = new aej("GuiTest");
    private final cnk dDt = new cnk();
    private boolean fUq;
    private int dDs;

    public fbo(isd isd2) {
        super(isd2);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bmf = new lgb();
        this.bmf.M = 1;
        this.bmf.my = null;
        bzx bzx2 = new bzx();
        bzx2.setGUID(this.DT());
        this.a(bzx2);
        this.bmf.lie = null;
        this.bmf.epW = null;
        this.bmf.lif = bzx2.getGUID();
        this.bmf.lig = bzx2.getGUID();
        this.bmf.faW = bzx2.aal().getGUID();
        this.bmf.faX = bzx2.aal().blL().getGUID();
        this.bmf.my = null;
        this.bmf.eqa = 0;
        this.bmf.lid = 1;
        this.hBz.de(new SFVector3(0.0f, 0.0f, 0.0f));
        this.hBz.Fm(lft.kYP);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.fUq) {
            this.ah(new SFVector3(0.0f, 0.0f, 0.0f));
            this.fUq = true;
        }
        switch (this.kxp) {
            case STATE_LOGGED_IN: {
                break;
            }
            case STATE_SYNCHRONIZING: {
                break;
            }
            case STATE_IDLE: {
                break;
            }
            case STATE_PLAYING: {
                break;
            }
            case STATE_LOGGED_OUT: {
                if (this.dDs <= 0) break;
                --this.dDs;
                if (this.dDs != 0) break;
                this.kxr.aLX();
            }
        }
    }

    @Override
    protected void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 16384: {
                this.a((jax)sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.caC()) {
                    case 11011: {
                        this.a((jdo)sFMessageBase);
                        break block0;
                    }
                    case 2566: {
                        aP.debug("GUI FINISHED INITIALIZING");
                        break block0;
                    }
                    case 11023: {
                        aP.debug("LOGOUT REQUEST!");
                        this.aMg();
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(cwg cwg2) {
        block0 : switch (cwg2.caC()) {
            case 12289: {
                baj baj2 = (baj)cwg2;
                switch (baj2.bsq) {
                    case 1: {
                        if (baj2.iW <= 0) {
                            aP.error("handleObserverMessage() Unable to add observer. EventID is invalid.");
                            return;
                        }
                        if (baj2.bsq <= 0) {
                            aP.error("handleObserverMessage() Unable to add observer. AspectID is invalid.");
                            return;
                        }
                        if (this.dDt.eG(baj2.cC())) {
                            aP.error("handleObserverMessage() The observer already exists.");
                            return;
                        }
                        dsi dsi2 = new dsi();
                        dsi2.NP = baj2.cC();
                        dsi2.iW = baj2.iW;
                        this.dDt.a(dsi2);
                        break block0;
                    }
                }
                aP.error("handleObserverMessage() Unknown AspectID provided: " + baj2.bsq);
                return;
            }
            case 12290: {
                csd csd2 = (csd)cwg2;
                switch (csd2.bsq) {
                    case 1: {
                        if (csd2.bsq <= 0) {
                            aP.error("handleObserverMessage() Unable to remove observer. AspectID is invalid.");
                            return;
                        }
                        if (!this.dDt.eG(csd2.cC())) {
                            aP.error("handleObserverMessage() The observer " + csd2.cC() + " was not found.");
                            return;
                        }
                        this.dDt.eH(csd2.cC());
                        break block0;
                    }
                }
                aP.error("handleObserverMessage() Unknown AspectID provided: " + csd2.bsq);
                return;
            }
            default: {
                super.a(cwg2);
            }
        }
    }

    @Override
    protected void a(gry gry2) {
        assert (gry2 != null);
        this.bmf.lid = 1;
        this.ls(1);
    }

    private void ah(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        gqz gqz2 = this.alm();
        gqz2.setGUID(bvd.cyr);
        gqz2.setPosition(new SFVector3(sFVector3));
        gqz2.setRotation(new jei());
        this.a(gqz2);
        ezy ezy2 = this.cbW();
        ezy2.setGUID(bvd.cWZ);
        ezy2.setPosition(new SFVector3(sFVector3));
        ezy2.setRotation(gqz2.getRotation());
        this.a(ezy2);
    }

    private void gF(SFGUID sFGUID) {
        bqw bqw2 = (bqw)this.a(11012, this.GUID, sFGUID);
        bqw2.bmf = this.bmf;
        this.d(bqw2);
    }

    private void e(SFGUID sFGUID, int n2) {
        ghz ghz2 = (ghz)this.a(12291, this.GUID, sFGUID);
        ghz2.iW = n2;
        this.w(ghz2);
    }

    private void a(jdo jdo2) {
        this.gF(jdo2.cC());
    }

    private void ls(int n2) {
        if (n2 == 1) {
            List list = this.dDt.ahU();
            dsi dsi2 = null;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                dsi2 = (dsi)list.get(i2);
                this.gF(dsi2.NP);
                dsi2.eCG = this.yx().TickCount;
            }
        }
    }

    private void a(jax jax2) {
        block0 : switch (jax2.caC()) {
            case 16385: {
                ive ive2 = (ive)jax2;
                switch (ive2.bsq) {
                    case 1: {
                        if (ive2.bsq <= 0) {
                            aP.error("handleListenerMessage() Unable to add listener. AspectID is invalid.");
                            return;
                        }
                        if (this.dDt.eG(ive2.cC())) {
                            aP.error("handleListenerMessage() The listener already exists.");
                            return;
                        }
                        dsi dsi2 = new dsi();
                        dsi2.NP = ive2.cC();
                        this.dDt.a(dsi2);
                        break block0;
                    }
                }
                aP.error("handleListenerMessage() Unknown AspectID provided: " + ive2.bsq);
                return;
            }
            case 16386: {
                cyp cyp2 = (cyp)jax2;
                switch (cyp2.bsq) {
                    case 1: {
                        if (cyp2.bsq <= 0) {
                            aP.error("handleListenerMessage() Unable to remove listener. AspectID is invalid.");
                            return;
                        }
                        if (!this.dDt.eG(cyp2.cC())) {
                            aP.error("handleListenerMessage() The listener " + cyp2.cC() + " was not found.");
                            return;
                        }
                        this.dDt.eH(cyp2.cC());
                        break block0;
                    }
                }
                aP.error("handleListenerMessage() Unknown AspectID provided: " + cyp2.bsq);
                return;
            }
            default: {
                aP.error("Unknown observermessage received: " + jax2.getClass().getName());
                return;
            }
        }
    }

    private void aMg() {
        this.bmf.lid = 4;
        this.ls(1);
        this.kxp = SFSystemObjectSpace$States.STATE_LOGGED_OUT;
        this.dDs = 5;
    }
}

