// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jok {
    public static final nhw aveh = hhq.akxy;
    private final njj avei;
    private final jon avej;
    private final SFManagerForCharacter avek;
    private final nfo avel = new nfo();
    private final ndf avem = new jol(this);
    private final ndf aven = new jom(this);
    private htr aveo;
    private hua avep;
    private htr aveq;
    private SFGUID aver;
    private SFGUID aves;
    private SFGUID avet;
    private SFGUID aiet;
    private SFGUID aies;
    private SFGUID aieu;
    private SFGUID aiev;
    private SFGUID aiew;
    private SFGUID aiex;
    private boolean aveu;
    private SFGUID cjrt;
    private SFGUID cqui;
    private SFGUID cquj;
    private jpt avev;

    public void aaa(ndf ndf2, boolean bl) {
        this.avei.btpz.aab(bl, gpt.class, ndf2);
    }

    public jok(njj njj2, jon jon2, SFManagerForCharacter sFManagerForCharacter) {
        this.avei = njj2;
        this.avej = jon2;
        this.avek = sFManagerForCharacter;
        this.bal(true);
    }

    public void dispose() {
        if (this.aver != null) {
            this.oki();
        }
        this.bal(false);
        assert (this.avel.saz());
        if (this.aveo != null && this.aveo.aomn != null) {
            this.aveo.aomn.bbg(false);
            this.aveo.aomn = null;
            this.aveo = null;
        }
    }

    public final ndi oju() {
        return this.avel;
    }

    public final void ojv() {
        assert (this.ojx());
        this.avei.btqb.aah(ftq.aal(this.avei.btqa, this.aver));
    }

    public final void ojw() {
        if (this.avev == null) {
            return;
        }
        this.avev.omz();
    }

    public final void bkm(SFGUID sFGUID) {
        fuj fuj2 = fuj.aab(this.avei.btqa);
        fuj2.aigf = sFGUID;
        fuj2.bfa(this.aies);
        this.avei.btqb.aah(fuj2);
    }

    public final boolean ojx() {
        return this.aver != null;
    }

    public final SFGUID ylm() {
        return this.aver;
    }

    public final SFGUID ojy() {
        return this.aves;
    }

    public final SFGUID ojz() {
        return this.avet;
    }

    public final SFGUID oka() {
        return this.aieu;
    }

    public SFGUID okb() {
        return this.aiev;
    }

    public SFGUID okc() {
        return this.aiew;
    }

    public SFGUID vuz() {
        return this.cjrt;
    }

    public final SFGUID okd() {
        return this.aiet;
    }

    public final SFGUID oke() {
        return this.aies;
    }

    public final SFGUID yln() {
        return this.cquj;
    }

    public final SFGUID ylo() {
        return this.cqui;
    }

    public final boolean ylp() {
        return this.cqui != null && this.aves == null && this.avet == null && this.aiet == null && this.aies == null && this.aiev == null && this.aiew == null && this.cjrt == null && this.aiex == null;
    }

    public final htr okf() {
        return this.aveq;
    }

    public final htr okg() {
        return this.aveo;
    }

    public final jpt okh() {
        return this.avev;
    }

    public final void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5, SFGUID sFGUID6, SFGUID sFGUID7, SFGUID sFGUID8, SFGUID sFGUID9, boolean bl, SFGUID sFGUID10, SFGUID sFGUID11, SFGUID sFGUID12, SFGUID sFGUID13, SFGUID sFGUID14) {
        hsc hsc2;
        if (sFGUID == null) {
            return;
        }
        if (this.aver != null) {
            this.oki();
        }
        this.vyz();
        this.avej.bkp(sFGUID11);
        this.aver = sFGUID;
        this.aves = sFGUID2;
        this.avet = sFGUID3;
        this.aiet = sFGUID4;
        this.aies = sFGUID5;
        this.aieu = sFGUID6;
        this.aiev = sFGUID7;
        this.aiew = sFGUID8;
        this.aiex = sFGUID9;
        this.aveu = bl;
        this.cjrt = sFGUID12;
        this.cqui = sFGUID13;
        this.cquj = sFGUID14;
        if (sFGUID10 != null) {
            hsc2 = this.avej.avfe.aaa(sFGUID10, SFStore$Expected.Failure);
            this.aveo = new htr(null, this.avei, this.avej, this.avek.aumq, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_EXCHANGE, null, true);
            this.aveo.mmi();
        }
        if (sFGUID11 != null) {
            hsc2 = this.avej.avfe.aaa(sFGUID11, SFStore$Expected.Neither);
            hsc hsc3 = this.avej.avfe.aaa(net.bpcv, SFStore$Expected.Neither);
            this.avep = new hua(null, this.avei, this.avej, hsc2, hsc3, SFInventoryConstants$InventoryType.INVENTORY_VENDOR, null, "Vendor");
            hsc2 = this.avej.avfe.aaa(sFGUID11, SFStore$Expected.Success);
            this.aveq = new htr(null, this.avei, this.avej, this.avep, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_NONE, null, true);
            this.aveq.aad(this.aveq.aoly);
        }
        if (this.aies != null) {
            this.avev = new jpt(this.aies, this.avei, SFGuiManagerDarkfall$OBSERVER_SOURCE.INTERACTION_QUEST_DEFS_UPDATE.ordinal());
        }
        this.avel.say();
    }

    public final void oki() {
        if (this.aver == null) {
            return;
        }
        this.avej.bkp(null);
        this.aver = null;
        this.avel.say();
        if (this.aveq != null) {
            if (this.aveq.mmg()) {
                this.aveq.mmn();
            }
            this.aveq.mlq();
            this.aveq = null;
        }
        if (this.avep != null) {
            this.avep.mlq();
            this.avep = null;
        }
        if (this.aveo != null) {
            this.aveo.mmk();
        }
        if (this.avev != null) {
            this.avev.dispose();
            this.avev = null;
        }
        this.aves = null;
        this.avet = null;
        this.aies = null;
        this.aieu = null;
        this.aiev = null;
        this.aiew = null;
        this.aiex = null;
        this.aveu = false;
        this.cjrt = null;
        this.cqui = null;
        this.cquj = null;
    }

    private void vyz() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.avek.oeq();
        if (sFGuiManagerDarkfall == null) {
            return;
        }
        if (sFGuiManagerDarkfall.aofs != null && sFGuiManagerDarkfall.aofs.ohm()) {
            sFGuiManagerDarkfall.aofs.ohq();
        }
        if (sFGuiManagerDarkfall.aoft != null && sFGuiManagerDarkfall.aoft.omm()) {
            sFGuiManagerDarkfall.aoft.olp();
        }
    }

    private void bal(boolean bl) {
        this.avei.btpz.aab(bl, ftl.class, this.avem);
        this.avei.btpz.aab(bl, ftp.class, this.aven);
    }

    public SFGUID okj() {
        return this.aiex;
    }

    public void bkn(SFGUID sFGUID) {
        this.aiex = sFGUID;
    }

    public boolean okk() {
        return this.aveu;
    }

    public void bej(boolean bl) {
        this.aveu = bl;
    }
}

