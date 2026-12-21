// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cie
extends cgf
implements cgj {
    private boolean pfe;
    private boolean lqi;
    private double lpj;
    private int lpr = 0;
    private double pff;
    private boolean pfg = false;
    private String pfh = null;
    private SFVector3 pfi = null;
    private int pfj = -1;
    private int pfv;
    private int pfw;
    private int pfx;
    private int lsd = -1;
    private Map pfm = ner.rzk();
    private List pfy = ner.rzj();
    private double StartTime;
    private double Duration;
    private static final String pfz = "%CITYNAME%";
    private static final String pga = "%POWERPOINTSGATHERED%";
    private static final String pgb = "%POWERPOINTSTOTAL%";
    private static final String pgc = "%WALLSLEFT%";
    private static final String pgd = "%SIEGESTONESLEFT%";
    private cig pfs = null;
    private Map pft = ner.rzk();
    private Set pge = ner.rzl();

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
    public void doTick(SFGameTime sFGameTime) {
        if (!SFDarkfallConfig.bpii) {
            this.fyi();
            this.fyj();
            return;
        }
        if (this.pfg) {
            if ((!this.pfm.isEmpty() || this.pfh != null) && this.pft.isEmpty()) {
                this.fyh();
            }
            if (!this.pfy.isEmpty() && this.pge.isEmpty()) {
                this.fyk();
            }
        }
    }

    private void aab(fgc fgc2) {
        this.aac(fgc2);
    }

    private void aac(fgc fgc2) {
        int n;
        if (!fgc2.pfg) {
            this.fye();
            return;
        }
        this.pfg = true;
        this.pfe = fgc2.pfe;
        this.lqi = fgc2.ahgx;
        this.lpr = fgc2.lpr;
        this.lpj = fgc2.lpj;
        this.pff = fgc2.pff;
        this.pfh = fgc2.pfh;
        this.pfi = fgc2.pfi;
        this.pfj = fgc2.pfj;
        this.lsd = fgc2.lsd;
        this.pfw = fgc2.pfw;
        this.pfv = fgc2.pfv;
        this.pfx = fgc2.ahgy;
        this.fyg();
        this.StartTime = fgc2.lpj;
        this.Duration = fgc2.pff;
        this.pfm.clear();
        if (fgc2.ahgu != null && fgc2.ahgv != null && fgc2.ahgw != null) {
            if (fgc2.ahgu.length == fgc2.ahgv.length && fgc2.ahgw.length == fgc2.ahgu.length) {
                for (n = 0; n < fgc2.ahgu.length; ++n) {
                    this.pfm.put(fgc2.ahgu[n], new nhz(fgc2.ahgv[n], fgc2.ahgw[n]));
                }
            } else assert (false);
        }
        this.pfy.clear();
        if (fgc2.lsp != null && fgc2.lso != null) {
            if (fgc2.lsp.length == fgc2.lso.length) {
                for (n = 0; n < fgc2.lso.length; ++n) {
                    this.pfy.add(new nhz(fgc2.lso[n], fgc2.lsp[n]));
                }
            } else assert (false);
        }
        this.fyd();
        this.fyh();
        this.fyk();
    }

    private String amn(String string) {
        int n;
        if (this.pfh != null) {
            string = string.replace(pfz, this.pfh);
        }
        if (this.pfj >= 0) {
            string = string.replace(pgb, Integer.toString(this.pfj));
        }
        if (this.lsd >= 0) {
            string = string.replace(pga, Integer.toString(this.lsd));
        }
        if ((n = this.pfv - this.pfx) < 0) {
            n = 0;
        }
        string = string.replace(pgc, Integer.toString(n));
        string = string.replace(pgd, Integer.toString(this.pfy.size()));
        return string;
    }

    private String fyb() {
        String string;
        if (this.lpr == 1) {
            string = this.pfe ? nfb.brgl.fjh() : nfb.brgn.fjh();
        } else if (this.lpr == 2) {
            string = this.pfe ? (this.pfw <= 0 ? nfb.brgp.fjh() : nfb.brgr.fjh()) : (this.pfw <= 0 ? nfb.brgt.fjh() : nfb.brgv.fjh());
        } else if (this.lpr == 3) {
            string = this.pfe ? (!this.lqi ? (this.pfw <= 0 ? nfb.brgx.fjh() : nfb.brgz.fjh()) : (this.pfw <= 0 ? nfb.brhf.fjh() : nfb.brhh.fjh())) : (!this.lqi ? (this.pfw <= 0 ? nfb.brhb.fjh() : nfb.brhd.fjh()) : (this.pfw <= 0 ? nfb.brhj.fjh() : nfb.brij.fjh()));
        } else {
            assert (this.lpr == 4);
            string = this.pfe ? nfb.brip.fjh() : nfb.brix.fjh();
        }
        string = this.amn(string);
        return string;
    }

    private String fyc() {
        String string;
        if (this.lpr == 1) {
            string = this.pfe ? nfb.brgm.fjh() : nfb.brgo.fjh();
        } else if (this.lpr == 2) {
            string = this.pfe ? (this.pfw <= 0 ? nfb.brgq.fjh() : nfb.brgs.fjh()) : (this.pfw <= 0 ? nfb.brgu.fjh() : nfb.brgw.fjh());
        } else if (this.lpr == 3) {
            string = this.pfe ? (!this.lqi ? (this.pfw <= 0 ? nfb.brgy.fjh() : nfb.brha.fjh()) : (this.pfw <= 0 ? nfb.brhg.fjh() : nfb.brhi.fjh())) : (!this.lqi ? (this.pfw <= 0 ? nfb.brhc.fjh() : nfb.brhe.fjh()) : (this.pfw <= 0 ? nfb.brhk.fjh() : nfb.brik.fjh()));
        } else {
            assert (this.lpr == 4);
            string = this.pfe ? nfb.briq.fjh() : nfb.briy.fjh();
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
        this.pfm.clear();
        this.pfy.clear();
        this.pfh = null;
        this.pfi = null;
        this.pfj = 0;
        this.pfg = false;
        this.lpr = 0;
    }

    private void fyi() {
        for (SFGUID sFGUID : this.pft.values()) {
            this.auf(sFGUID);
            this.MessageDelegator.bel(sFGUID);
        }
        this.pft.clear();
    }

    private void fyj() {
        for (SFGUID sFGUID : this.pge) {
            this.auf(sFGUID);
            this.MessageDelegator.bel(sFGUID);
        }
        this.pge.clear();
    }

    private void fyg() {
        if (this.pfs != null) {
            this.MessageDelegator.aoi(this.pfs.getGUID());
            this.pfs = null;
        }
        this.fyi();
        this.fyj();
    }

    private void fyh() {
        if (this.pfh != null && this.pfi != null) {
            this.aab(this.MessageDelegator.kbu(), this.pfi, this.pfh, this.pfj, SFResourceConstants.uou);
        }
        for (Map.Entry entry : this.pfm.entrySet()) {
            this.aab(this.MessageDelegator.kbu(), (SFVector3)((nhz)entry.getValue()).bszv, (String)entry.getKey(), (Integer)((nhz)entry.getValue()).bszw, SFResourceConstants.uot);
        }
    }

    private void fyk() {
        for (nhz nhz2 : this.pfy) {
            this.aab(this.MessageDelegator.kbu(), (SFVector3)nhz2.bszw, SFResourceConstants.brt((Integer)nhz2.bszv), SFResourceConstants.upd);
        }
    }

    private void aab(SFGUID sFGUID, SFVector3 sFVector3, String string, int n) {
        if (this.pge.contains(sFGUID)) {
            assert (false);
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly(string);
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = n;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pge.add(sFGUID);
    }

    private void aab(SFGUID sFGUID, SFVector3 sFVector3, String string, int n, int n2) {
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

