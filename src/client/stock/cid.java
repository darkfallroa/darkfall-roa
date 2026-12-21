// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cid
extends cgf
implements cgj {
    private cia pfc = null;
    private cib pfd = null;
    private boolean pfe;
    private double lpj;
    private int lpr = 0;
    private double pff;
    private boolean pfg = false;
    private String pfh = null;
    private SFVector3 pfi = null;
    private int pfj = -1;
    private int lsd = -1;
    private boolean lpg = false;
    private String pfk = null;
    private String pfl = null;
    private Map pfm = ner.rzk();
    private double StartTime;
    private double Duration;
    private static final String pfn = "%CITYNAME%";
    private static final String pfo = "%RABBITFIRSTNAME%";
    private static final String pfp = "%RABBITLASTNAME%";
    private static final String pfq = "%POWERPOINTSGATHERED%";
    private static final String pfr = "%POWERPOINTSTOTAL%";
    private cig pfs = null;
    private Map pft = ner.rzk();

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19979: {
                this.aab((fgc)sFMessageBase);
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

    private void aab(fgc fgc2) {
        if (fgc2.ahgs == 1) {
            this.aac(fgc2);
        } else if (fgc2.ahgs == 2) {
            if (!this.pfg) {
                return;
            }
            if (fgc2.ahgu == null || fgc2.ahgv == null || fgc2.ahgw == null) {
                return;
            }
            if (fgc2.ahgu.length != fgc2.ahgv.length || fgc2.ahgw.length != fgc2.ahgu.length) {
                return;
            }
            this.fyf();
            this.pfm.clear();
            for (int i = 0; i < fgc2.ahgu.length; ++i) {
                this.pfm.put(fgc2.ahgu[i], new nhz(fgc2.ahgv[i], fgc2.ahgw[i]));
            }
            this.fyh();
        } else if (fgc2.ahgs == 3) {
            this.lsd = fgc2.lsd;
            if (this.pfs != null) {
                String string = this.fyb();
                String string2 = this.fyc();
                this.pfs.amp(string);
                this.pfs.amo(string2);
            }
        }
    }

    private void aac(fgc fgc2) {
        if (!fgc2.pfg) {
            this.fye();
            return;
        }
        this.pfg = true;
        this.pfe = fgc2.pfe;
        this.lpr = fgc2.lpr;
        this.lpj = fgc2.lpj;
        this.pff = fgc2.pff;
        this.pfh = fgc2.pfh;
        this.pfi = fgc2.pfi;
        this.pfj = fgc2.pfj;
        this.lpg = fgc2.ahgt;
        this.pfk = fgc2.pfk;
        this.pfl = fgc2.pfl;
        this.lsd = fgc2.lsd;
        this.fyg();
        this.StartTime = fgc2.lpj;
        this.Duration = fgc2.pff;
        if (fgc2.ahgu != null && fgc2.ahgv != null && fgc2.ahgw != null && fgc2.ahgu.length == fgc2.ahgv.length && fgc2.ahgw.length == fgc2.ahgu.length) {
            for (int i = 0; i < fgc2.ahgu.length; ++i) {
                this.pfm.put(fgc2.ahgu[i], new nhz(fgc2.ahgv[i], fgc2.ahgw[i]));
            }
        }
        this.fyd();
        this.fyh();
    }

    private String amn(String string) {
        if (this.pfh != null) {
            string = string.replace(pfn, this.pfh);
        }
        if (this.pfk != null) {
            string = string.replace(pfo, this.pfk);
        }
        if (this.pfl != null) {
            string = string.replace(pfp, this.pfl);
        }
        if (this.pfj >= 0) {
            string = string.replace(pfr, Integer.toString(this.pfj));
        }
        if (this.lsd >= 0) {
            string = string.replace(pfq, Integer.toString(this.lsd));
        }
        return string;
    }

    private String fyb() {
        String string;
        if (this.lpr == 5) {
            string = this.pfe ? (this.lpg ? nfb.brin.fjh() : nfb.bril.fjh()) : (this.lpg ? nfb.briv.fjh() : nfb.brit.fjh());
        } else {
            assert (this.lpr == 6);
            string = this.pfe ? (this.lpg ? nfb.brir.fjh() : nfb.brip.fjh()) : (this.lpg ? nfb.briz.fjh() : nfb.brix.fjh());
        }
        string = this.amn(string);
        return string;
    }

    private String fyc() {
        String string;
        if (this.lpr == 5) {
            string = this.pfe ? (this.lpg ? nfb.brio.fjh() : nfb.brim.fjh()) : (this.lpg ? nfb.briw.fjh() : nfb.briu.fjh());
        } else {
            assert (this.lpr == 6);
            string = this.pfe ? (this.lpg ? nfb.bris.fjh() : nfb.briq.fjh()) : (this.lpg ? nfb.brja.fjh() : nfb.briy.fjh());
        }
        string = this.amn(string);
        return string;
    }

    private void fyd() {
        if (this.lpr == 0) {
            return;
        }
        if (!bpa.awq(this.lpr)) {
            return;
        }
        String string = this.fyb();
        String string2 = this.fyc();
        this.pfs = new cig();
        this.pfs.setGUID(this.MessageDelegator.kbu());
        this.pfs.adz(this.lpj + this.Duration);
        this.pfs.amo(string2);
        this.pfs.amp(string);
        this.MessageDelegator.aaa(this.pfs);
    }

    private void fye() {
        if (!this.pfg) {
            return;
        }
        this.fyg();
        this.pfg = false;
        this.lpr = 0;
        this.fyf();
    }

    private void fyf() {
        for (SFGUID sFGUID : this.pft.values()) {
            this.auf(sFGUID);
        }
        this.pft.clear();
    }

    private void fyg() {
        if (this.pfs != null) {
            this.MessageDelegator.aoi(this.pfs.getGUID());
            this.pfs = null;
        }
        this.fyf();
    }

    private void fyh() {
        if (this.pfh != null && this.pfi != null) {
            this.aaa(this.MessageDelegator.kbu(), this.pfi, this.pfh, this.pfj, SFResourceConstants.uou);
        }
        for (Map.Entry entry : this.pfm.entrySet()) {
            this.aaa(this.MessageDelegator.kbu(), (SFVector3)((nhz)entry.getValue()).bszv, (String)entry.getKey(), (Integer)((nhz)entry.getValue()).bszw, SFResourceConstants.uot);
        }
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, String string, int n, int n2) {
        if (this.pft.containsKey(string)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly(string + " (" + n + ")");
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = n2;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pft.put(string, sFGUID);
    }

    private void auf(SFGUID sFGUID) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.MessageDelegator.bel(sFGUID);
    }
}

