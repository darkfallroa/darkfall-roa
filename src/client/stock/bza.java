// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bza
extends SFSystemObjectSpace {
    public static final int ntx = 1;
    public static final nhw nty = new nhw("GuiTest");
    private final nhg ntz = new nhg();
    private boolean nua;
    private int nub;

    public bza(abh abh2) {
        super(abh2);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jto = new dxb();
        this.jto.dfe = 1;
        this.jto.dgh = null;
        byx byx2 = new byx();
        byx2.setGUID(this.kbu());
        this.aaa(byx2);
        this.jto.aadw = null;
        this.jto.gft = null;
        this.jto.aadx = byx2.getGUID();
        this.jto.aady = byx2.getGUID();
        this.jto.aaea = byx2.ffl().getGUID();
        this.jto.aaef = byx2.ffl().ffn().getGUID();
        this.jto.dgh = null;
        this.jto.aadh = 0;
        this.jto.aadv = 1;
        this.yqf.agu(new SFVector3(0.0f, 0.0f, 0.0f));
        this.yqf.agj(SFResourceConstants.uev);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.nua) {
            this.adf(new SFVector3(0.0f, 0.0f, 0.0f));
            this.nua = true;
        }
        switch (this.aaku) {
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
                if (this.nub <= 0) break;
                --this.nub;
                if (this.nub != 0) break;
                this.aakw.abb();
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 16384: {
                this.aaa((fzb)sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.kor()) {
                    case 11011: {
                        this.aaa((gwg)sFMessageBase);
                        break block0;
                    }
                    case 2566: {
                        nty.brn("GUI FINISHED INITIALIZING");
                        break block0;
                    }
                    case 11023: {
                        nty.brn("LOGOUT REQUEST!");
                        this.ffp();
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aaa(geq geq2) {
        block0 : switch (geq2.kor()) {
            case 12289: {
                geo geo2 = (geo)geq2;
                switch (geo2.aiph) {
                    case 1: {
                        if (geo2.pnz <= 0) {
                            nty.bro("handleObserverMessage() Unable to add observer. EventID is invalid.");
                            return;
                        }
                        if (geo2.aiph <= 0) {
                            nty.bro("handleObserverMessage() Unable to add observer. AspectID is invalid.");
                            return;
                        }
                        if (this.ntz.bnh(geo2.aej())) {
                            nty.bro("handleObserverMessage() The observer already exists.");
                            return;
                        }
                        nhe nhe2 = new nhe();
                        nhe2.ahsc = geo2.aej();
                        nhe2.pnz = geo2.pnz;
                        this.ntz.aaa(nhe2);
                        break block0;
                    }
                }
                nty.bro("handleObserverMessage() Unknown AspectID provided: " + geo2.aiph);
                return;
            }
            case 12290: {
                geu geu2 = (geu)geq2;
                switch (geu2.aiph) {
                    case 1: {
                        if (geu2.aiph <= 0) {
                            nty.bro("handleObserverMessage() Unable to remove observer. AspectID is invalid.");
                            return;
                        }
                        if (!this.ntz.bnh(geu2.aej())) {
                            nty.bro("handleObserverMessage() The observer " + String.valueOf(geu2.aej()) + " was not found.");
                            return;
                        }
                        this.ntz.bni(geu2.aej());
                        break block0;
                    }
                }
                nty.bro("handleObserverMessage() Unknown AspectID provided: " + geu2.aiph);
                return;
            }
            default: {
                super.aaa(geq2);
            }
        }
    }

    @Override
    public void aaa(dxa dxa2) {
        assert (dxa2 != null);
        this.jto.aadv = 1;
        this.azm(1);
    }

    private void adf(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        dpv dpv2 = this.kdh();
        dpv2.setGUID(net.bbr);
        dpv2.setPosition(new SFVector3(sFVector3));
        dpv2.setRotation(new nir());
        this.aaa(dpv2);
        dpw dpw2 = this.kdi();
        dpw2.setGUID(net.bpbj);
        dpw2.setPosition(new SFVector3(sFVector3));
        dpw2.setRotation(dpv2.getRotation());
        this.aaa(dpw2);
    }

    private void aqg(SFGUID sFGUID) {
        gwh gwh2 = (gwh)this.aap(11012, this.GUID, sFGUID);
        gwh2.jto = this.jto;
        this.abc(gwh2);
    }

    private void abh(SFGUID sFGUID, int n) {
        ges ges2 = (ges)this.aap(12291, this.GUID, sFGUID);
        ges2.pnz = n;
        this.abd(ges2);
    }

    private void aaa(gwg gwg2) {
        this.aqg(gwg2.aej());
    }

    private void azm(int n) {
        if (n == 1) {
            List list = this.ntz.sgs();
            nhe nhe2 = null;
            for (int i = 0; i < list.size(); ++i) {
                nhe2 = (nhe)list.get(i);
                this.aqg(nhe2.ahsc);
                nhe2.bthu = this.fcs().TickCount;
            }
        }
    }

    private void aaa(fzb fzb2) {
        block0 : switch (fzb2.kor()) {
            case 16385: {
                fza fza2 = (fza)fzb2;
                switch (fza2.aiph) {
                    case 1: {
                        if (fza2.aiph <= 0) {
                            nty.bro("handleListenerMessage() Unable to add listener. AspectID is invalid.");
                            return;
                        }
                        if (this.ntz.bnh(fza2.aej())) {
                            nty.bro("handleListenerMessage() The listener already exists.");
                            return;
                        }
                        nhe nhe2 = new nhe();
                        nhe2.ahsc = fza2.aej();
                        this.ntz.aaa(nhe2);
                        break block0;
                    }
                }
                nty.bro("handleListenerMessage() Unknown AspectID provided: " + fza2.aiph);
                return;
            }
            case 16386: {
                fzd fzd2 = (fzd)fzb2;
                switch (fzd2.aiph) {
                    case 1: {
                        if (fzd2.aiph <= 0) {
                            nty.bro("handleListenerMessage() Unable to remove listener. AspectID is invalid.");
                            return;
                        }
                        if (!this.ntz.bnh(fzd2.aej())) {
                            nty.bro("handleListenerMessage() The listener " + String.valueOf(fzd2.aej()) + " was not found.");
                            return;
                        }
                        this.ntz.bni(fzd2.aej());
                        break block0;
                    }
                }
                nty.bro("handleListenerMessage() Unknown AspectID provided: " + fzd2.aiph);
                return;
            }
            default: {
                nty.bro("Unknown observermessage received: " + fzb2.getClass().getName());
                return;
            }
        }
    }

    private void ffp() {
        this.jto.aadv = 4;
        this.azm(1);
        this.aaku = SFSystemObjectSpace$States.STATE_LOGGED_OUT;
        this.nub = 5;
    }
}

