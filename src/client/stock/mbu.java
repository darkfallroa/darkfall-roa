// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.util.SFGUID;

public class mbu
extends mbb {
    public SFGUID esz = null;
    public mbt[] bjch = null;
    public double bjci = 0.0;
    public double bjcj = 0.0;
    public SFGUID[] bjck = null;
    public double[] bjcl = null;
    public double ahdc = 0.0;

    public void aac(mbs mbs2) {
        int n;
        this.esz = mbs2.esz;
        if (mbs2.lpz == null) {
            this.bjch = null;
            return;
        }
        this.bjch = new mbt[1];
        this.bjch[0] = new mbt();
        this.bjch[0].bjcd = 0;
        this.bjch[0].lms = mbs2.lpz;
        this.bjch[0].loa = mbs2.bjcb;
        this.bjch[0].lod = mbs2.lqg;
        this.bjch[0].loe = mbs2.lqh;
        this.bjch[0].loc = mbs2.lqf;
        this.bjch[0].lsq = mbs2.lsq;
        this.bjch[0].lsp = mbs2.lsp;
        this.bjch[0].lso = mbs2.lso;
        if (this.bjch[0].lso != null) {
            this.bjch[0].ahkg = new String[this.bjch[0].lso.length];
            this.bjch[0].ahkf = new SFGUID[this.bjch[0].lso.length];
            for (n = 0; n < this.bjch[0].lso.length; ++n) {
                this.bjch[0].ahkg[n] = "Unknown";
                this.bjch[0].ahkf[n] = net.boys;
            }
        }
        this.bjch[0].lnv = 0.0;
        this.bjch[0].lnx = 0.0;
        if (mbs2.lpr == 1) {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.ordinal();
            this.bjch[0].lnu = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length() - mbs2.ahez;
            this.bjch[0].lnw = mbs2.ahez;
        } else if (mbs2.lpr == 2) {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.ordinal();
            this.bjch[0].lnu = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length() - SFClanConquestConfig.emc() - mbs2.ahez;
            this.bjch[0].lnw = -1.0;
        } else if (mbs2.lpr == 3) {
            n = SFClanConquestConfig.emd() > 0.0 ? 1 : 0;
            this.bjch[0].bjce = n != 0 ? SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.ordinal() : SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.ordinal();
            this.bjch[0].lnu = n != 0 ? SFClanConquestConfig.emd() : SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.length();
            this.bjch[0].lnw = -1.0;
        } else if (mbs2.lpr == 4) {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.ordinal();
            this.bjch[0].lnu = mbs2.ahez;
            this.bjch[0].lnw = -1.0;
        } else {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE.ordinal();
            this.bjch[0].lnu = 0.0;
            this.bjch[0].lnw = 0.0;
        }
    }

    public void aad(mbs mbs2) {
        this.esz = mbs2.lpe;
        if (mbs2.lpz == null) {
            this.bjch = null;
            return;
        }
        this.bjch = new mbt[1];
        this.bjch[0] = new mbt();
        this.bjch[0].bjcd = 1;
        this.bjch[0].lms = mbs2.lpz;
        this.bjch[0].lsd = mbs2.lpl;
        this.bjch[0].lnw = 0.0;
        this.bjch[0].lnv = 0.0;
        this.bjch[0].lnx = 0.0;
        if (mbs2.lpr == 1) {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.ordinal();
            this.bjch[0].lnu = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length() - mbs2.ahez;
        } else if (mbs2.lpr == 2) {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.ordinal();
            this.bjch[0].lnu = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.length() - SFClanConquestConfig.emc() - mbs2.ahez;
        } else if (mbs2.lpr == 3) {
            boolean bl = SFClanConquestConfig.emd() > 0.0;
            this.bjch[0].bjce = bl ? SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.ordinal() : SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.ordinal();
            this.bjch[0].lnu = bl ? SFClanConquestConfig.emd() : SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.length();
        } else if (mbs2.lpr == 4) {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO.ordinal();
            this.bjch[0].lnu = mbs2.ahez;
        } else {
            this.bjch[0].bjce = SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE.ordinal();
            this.bjch[0].lnu = 0.0;
        }
    }
}

