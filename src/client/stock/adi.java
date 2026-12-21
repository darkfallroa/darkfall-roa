// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class adi {
    private int ana = SFAlignmentInteractionType.NONE.ordinal();
    private SFGUID anb;
    private SFGUID anc;
    private boolean and;
    private boolean ane;
    private int anf;
    private SFGUID ang;
    private int anh;
    private int ani;
    private String anj;
    private SFGamelogicInfo$TileRating ank;
    private azk anl;
    private SFGUID anm;
    private SFGUID ann;
    private boolean ano;
    private boolean anp;
    private int anq;
    private SFGUID anr;
    private int ans;
    private int ant;
    private String anu;
    private azk anv;
    private SFClanPoliticsTypes anw = null;
    private SFGamelogicInfo$TileRating anx;
    private boolean any = false;

    public boolean ada() {
        return this.and;
    }

    public void aah(boolean bl) {
        this.and = bl;
    }

    public int adb() {
        return this.anf;
    }

    public void abd(int n) {
        this.anf = n;
    }

    public boolean adc() {
        return this.ano;
    }

    public void aai(boolean bl) {
        this.ano = bl;
    }

    public int add() {
        return this.anq;
    }

    public void abe(int n) {
        this.anq = n;
    }

    public SFClanPoliticsTypes ade() {
        return this.anw;
    }

    public void aab(SFClanPoliticsTypes sFClanPoliticsTypes) {
        this.anw = sFClanPoliticsTypes;
    }

    public SFGamelogicInfo$TileRating adf() {
        return this.anx;
    }

    public void aab(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        this.anx = sFGamelogicInfo$TileRating;
    }

    public SFGUID adg() {
        return this.ang;
    }

    public void aae(SFGUID sFGUID) {
        this.ang = sFGUID;
    }

    public SFGUID adh() {
        return this.anr;
    }

    public void aaf(SFGUID sFGUID) {
        this.anr = sFGUID;
    }

    public SFGUID adi() {
        return this.anb;
    }

    public void aag(SFGUID sFGUID) {
        this.anb = sFGUID;
    }

    public SFGUID adj() {
        return this.anm;
    }

    public void aah(SFGUID sFGUID) {
        this.anm = sFGUID;
    }

    public SFGUID adk() {
        return this.anc;
    }

    public void aai(SFGUID sFGUID) {
        this.anc = sFGUID;
    }

    public SFGUID adl() {
        return this.ann;
    }

    public void aaj(SFGUID sFGUID) {
        this.ann = sFGUID;
    }

    public boolean adm() {
        return this.ang != null && this.ang.equals(this.anr);
    }

    public boolean adn() {
        return this.ang != null && this.anr != null;
    }

    public boolean ado() {
        return this.anc != null && this.anc.equals(this.ann);
    }

    public SFAlignmentInteractionType adp() {
        return SFAlignmentInteractionType.fromOrdinal(this.ana);
    }

    public void aaa(SFAlignmentInteractionType sFAlignmentInteractionType) {
        this.ana = sFAlignmentInteractionType.ordinal();
    }

    public void abf(int n) {
        this.ana = n;
    }

    public boolean adq() {
        return this.any;
    }

    public void aaj(boolean bl) {
        this.any = bl;
    }

    public int adr() {
        return this.anh;
    }

    public void abg(int n) {
        this.anh = n;
    }

    public int ads() {
        return this.ans;
    }

    public void abh(int n) {
        this.ans = n;
    }

    public int adt() {
        return this.ani;
    }

    public void abi(int n) {
        this.ani = n;
    }

    public int adu() {
        return this.ant;
    }

    public void abj(int n) {
        this.ant = n;
    }

    public String adv() {
        return this.anj;
    }

    public void aaw(String string) {
        this.anj = string;
    }

    public String adw() {
        return this.anu;
    }

    public void aax(String string) {
        this.anu = string;
    }

    public boolean adx() {
        return this.anp;
    }

    public void aak(boolean bl) {
        this.anp = bl;
    }

    public SFGamelogicInfo$TileRating ady() {
        return this.ank;
    }

    public void aac(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        this.ank = sFGamelogicInfo$TileRating;
    }

    public boolean adz() {
        return this.ane;
    }

    public void aal(boolean bl) {
        this.ane = bl;
    }

    public azk aea() {
        return this.anl;
    }

    public void aaa(azk azk2) {
        this.anl = azk2;
    }

    public azk aeb() {
        return this.anv;
    }

    public void aab(azk azk2) {
        this.anv = azk2;
    }

    public void aaa(emd emd2) {
        this.aae(emd2.esz);
        this.aah(emd2.fxx);
        this.aal(emd2.izm);
        this.abd(emd2.drp);
        this.aai(emd2.jik);
        this.abg(emd2.dcl);
        this.abi(emd2.dak);
        this.aaw(emd2.iad());
        this.aac(SFGamelogicInfo$TileRating.valueByOrdinal(emd2.afol));
        this.aaa(emd2.afom);
    }

    public void aab(emd emd2) {
        this.aaf(emd2.esz);
        this.aai(emd2.fxx);
        this.abe(emd2.drp);
        this.aaj(emd2.jik);
        this.abh(emd2.dcl);
        this.abj(emd2.dak);
        this.aak(emd2.izm);
        this.aax(emd2.iad());
        this.aab(emd2.afom);
    }

    public boolean aec() {
        if (this.anl == null || this.anl.hft == null) {
            return false;
        }
        if (this.anv == null || this.anv.hft == null) {
            return false;
        }
        return this.anl.hft.equals(this.anv.hft);
    }

    public boolean aed() {
        return this.anl.chd() && this.anv.chd();
    }

    public boolean aee() {
        return this.anl.chd() != this.anv.chd();
    }
}

