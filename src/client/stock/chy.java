// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class chy {
    private boolean peo = false;
    private int lnp = -1;
    private SFClanConquestConfig$SFClanConquestChallengePhase lnt = SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE;
    private double lsc = 0.0;
    private double lsb = 0.0;
    private double pep = 0.0;
    private boolean lsa = false;
    private String lqa = null;
    private int peq = 0;
    private int per = 0;
    private cic pes = null;
    private Set pet = null;
    private boolean lsn = false;
    private Set luu = null;
    private boolean lss = false;
    private Set peu = null;
    private Set pev = null;
    private Set pew = null;
    private boolean pex = false;
    private SFGUID pey = null;
    private String pez = null;

    public double elh() {
        return this.lsc;
    }

    public double elg() {
        return this.lsb;
    }

    public double fxu() {
        return this.pep;
    }

    public boolean fxv() {
        return this.lnt.isActivePhase();
    }

    public Set fxw() {
        return this.peu;
    }

    public Set fxx() {
        return this.pev;
    }

    public String fxy() {
        String string = " " + this.lqa + ": ";
        if (this.peo) {
            string = "Attacking" + string;
            if (this.lsa) {
                string = string + "You have %TIMER% left to place siege-stones";
                if (this.peq > 0) {
                    string = string + " - " + this.peq + (this.peq == 1 ? " wall is" : " walls are") + " protecting the city";
                }
            } else {
                switch (this.lnt) {
                    case PHASE_ONE: {
                        string = string + "The city will become vulnerable in %TIMER%";
                        break;
                    }
                    case PHASE_TWO: {
                        string = string + "The city will remain vulnerable for %TIMER%";
                    }
                }
                if (this.peq > 0) {
                    string = string + " - " + this.peq + (this.peq == 1 ? " wall" : " walls") + " must be destroyed before the bind-stone can be attacked!";
                }
            }
        } else {
            string = "Defending" + string;
            switch (this.lnt) {
                case PHASE_ONE: {
                    string = string + "The city will become vulnerable in %TIMER%";
                    break;
                }
                case PHASE_TWO: {
                    string = string + "The city will remain vulnerable for %TIMER%";
                }
            }
            if (this.peq > 0) {
                string = string + " - " + this.peq + (this.peq == 1 ? " wall is" : " walls are") + " protecting the city";
            }
        }
        return string;
    }

    public String fxz() {
        return "Attacking " + this.lqa + ": The challenge will end in %TIMER% if you don't return to a clan size of " + Integer.toString(this.per) + " members!";
    }

    public chy(bon bon2) {
        int n;
        this.peo = bon2.getType() == 0;
        this.lnp = bon2.eld();
        this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseFromOrdinal(bon2.ele());
        this.lsc = bon2.elh();
        this.lsb = bon2.elg();
        this.pep = bon2.ema();
        this.lsa = bon2.elf();
        this.lqa = bon2.dxa();
        this.peq = bon2.eit() - bon2.ell();
        this.per = bon2.emb();
        this.lsn = bon2.els();
        this.lss = bon2.eiv();
        this.pet = ner.rzl();
        this.luu = ner.rzl();
        this.peu = ner.rzl();
        this.pev = ner.rzl();
        this.pew = ner.rzl();
        this.pes = new cic(this.peo ? SFResourceConstants.uou : SFResourceConstants.uot, bon2.dxc());
        this.pes.setName(bon2.dxa());
        if (this.peo || this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO) {
            this.peu.add(this.pes);
        }
        int n2 = bon2.elp().length;
        for (n = 0; n < n2; ++n) {
            cic cic2 = new cic(this.peo ? SFResourceConstants.uot : SFResourceConstants.uou, bon2.elq()[n]);
            cic2.setName(bon2.elp()[n] + (String)(this.peo ? "" : " (" + bon2.elr()[n] + ")"));
            this.pet.add(cic2);
            if (!this.lsn) continue;
            this.peu.add(cic2);
        }
        n = bon2.elu().length;
        for (int i = 0; i < n; ++i) {
            cic cic3 = new cic(SFResourceConstants.upd, bon2.elu()[i]);
            cic3.setName(bon2.elv()[i].replace("::st::", ": "));
            this.luu.add(cic3);
            if (!this.peo && !this.lss) continue;
            this.peu.add(cic3);
        }
    }

    public boolean aaa(bon bon2) {
        if (this.peo && bon2.getType() != 0 || !this.peo && bon2.getType() != 1) {
            return false;
        }
        return this.lnp == bon2.eld();
    }

    public void aab(bon bon2) {
        this.lnt = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseFromOrdinal(bon2.ele());
        this.lsc = bon2.elh();
        this.lsb = bon2.elg();
        this.pep = bon2.ema();
        this.lsa = bon2.elf();
        this.peq = bon2.eit() - bon2.ell();
        this.per = bon2.emb();
        this.lsn = bon2.els();
        this.lss = bon2.eiv();
        this.peu.clear();
        this.pev.clear();
        Iterator iterator = null;
        if (this.lnt.isActivePhase()) {
            Object object;
            int n;
            int n2;
            if (!this.peo && this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO && !this.pes.fya()) {
                this.peu.add(this.pes);
            }
            int n3 = bon2.elq().length;
            for (n2 = 0; n2 < n3; ++n2) {
                cic cic2;
                n = 0;
                iterator = this.pet.iterator();
                while (iterator.hasNext()) {
                    cic2 = (cic)iterator.next();
                    if (!bon2.elq()[n2].equals(cic2.getPosition())) continue;
                    if (!this.peo) {
                        object = bon2.elp()[n2] + " (" + bon2.elr()[n2] + ")";
                        if (cic2.getName().compareTo((String)object) != 0) {
                            cic2.setName((String)object);
                            if (cic2.fya()) {
                                this.pev.add(cic2);
                                this.peu.add(cic2);
                            }
                        }
                    }
                    if (this.lsn && !cic2.fya()) {
                        this.peu.add(cic2);
                    }
                    n = 1;
                    iterator.remove();
                    this.pew.add(cic2);
                    break;
                }
                if (n != 0) continue;
                cic2 = new cic(this.peo ? SFResourceConstants.uot : SFResourceConstants.uou, bon2.elq()[n2]);
                cic2.setName(bon2.elp()[n2] + (String)(this.peo ? "" : " (" + bon2.elr()[n2] + ")"));
                this.pew.add(cic2);
                if (!this.lsn) continue;
                this.peu.add(cic2);
            }
            iterator = this.pet.iterator();
            while (iterator.hasNext()) {
                this.pev.add((cic)iterator.next());
                iterator.remove();
            }
            iterator = this.pew.iterator();
            while (iterator.hasNext()) {
                this.pet.add((cic)iterator.next());
                iterator.remove();
            }
            n2 = bon2.elu().length;
            for (n = 0; n < n2; ++n) {
                boolean bl = false;
                iterator = this.luu.iterator();
                while (iterator.hasNext()) {
                    object = (cic)iterator.next();
                    if (!bon2.elu()[n].equals(((cic)object).getPosition())) continue;
                    if (this.peo) {
                        if (!((cic)object).fya()) {
                            this.peu.add(object);
                        }
                    } else if (this.lss && !((cic)object).fya()) {
                        this.peu.add(object);
                    }
                    bl = true;
                    iterator.remove();
                    this.pew.add(object);
                }
                if (bl) continue;
                object = new cic(SFResourceConstants.upd, bon2.elu()[n]);
                ((cic)object).setName(bon2.elv()[n].replace("::st::", ": "));
                this.pew.add(object);
                if (!this.peo && !this.lss) continue;
                this.peu.add(object);
            }
            iterator = this.luu.iterator();
            while (iterator.hasNext()) {
                this.pev.add((cic)iterator.next());
                iterator.remove();
            }
            iterator = this.pew.iterator();
            while (iterator.hasNext()) {
                this.luu.add((cic)iterator.next());
                iterator.remove();
            }
            if (!this.pes.fya() && (this.peo || this.lnt == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_TWO)) {
                this.peu.add(this.pes);
            }
        } else {
            cic cic3;
            if (this.pes.fya()) {
                this.pev.add(this.pes);
            }
            iterator = this.pet.iterator();
            while (iterator.hasNext()) {
                cic3 = (cic)iterator.next();
                if (cic3.fya()) {
                    this.pev.add(cic3);
                }
                iterator.remove();
            }
            iterator = this.luu.iterator();
            while (iterator.hasNext()) {
                cic3 = (cic)iterator.next();
                if (cic3.fya()) {
                    this.pev.add(cic3);
                }
                iterator.remove();
            }
        }
    }

    public void aaq(SFGUID sFGUID, String string) {
        if (sFGUID != null && string != null) {
            this.pex = true;
            this.pey = sFGUID;
            this.pez = string;
        }
    }

    public boolean avd(SFGUID sFGUID) {
        return this.pex ? (sFGUID == null ? false : this.pey.equals(sFGUID)) : sFGUID == null;
    }
}

