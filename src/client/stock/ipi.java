// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFIObserverForItemsMarket;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ipi
extends iot
implements hjg,
Comparable,
jzv {
    kdw aqet;
    final kyo arke;
    private iuk arkf;
    private static final int ckbs = 14;
    private kvo[] arkg;
    private kvo ckbt;
    private static boolean arkh = true;
    private jpa arki;
    private final ndk arkj = new ipj(this);
    private final ndk arkk = new ipu(this);
    private final ndk arkl = new ipx(this);
    private final ndk arkm = new ipy(this);
    private final ndk arkn = new ipz(this);
    private final ndk arko = new iqa(this);
    static final kuw arkp = new kuw(nfb.bqla);
    private static final kuw arkq = new kuw(nfb.bqlb);
    private boolean Initialized;
    private boolean arkr;
    int gjm;
    kdw arks;
    private igy arkt;

    public int compareTo(Object object) {
        if (!(object instanceof ipi)) {
            return 1;
        }
        hsc hsc2 = ((ipi)object).ngb();
        hsc hsc3 = this.ngb();
        Integer n = hsc2.mjw().Type;
        Integer n2 = this.nga().Type;
        Integer n3 = SFGamelogicInfo.sby().dxi(n);
        Integer n4 = SFGamelogicInfo.sby().dxi(n2);
        int n5 = n4.compareTo(n3);
        if (n5 == 0 && (n5 = n2.compareTo(n)) == 0) {
            return hsc2.mjz() - hsc3.mjz();
        }
        return n5;
    }

    public ipi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hsc hsc2, hry hry2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hsc2, hry2, bl, bl2, bl3);
        assert (hsc2 == null || hsc2.aobs.aac(hry2));
        this.arke = this.bcm(bl4);
        this.arkf = new iuk(sFGuiDarkfall, null, new SFPoint(0, this.ovu() - 3), new SFSize(this.ovt(), 3), this.nfs().anod, 0.0f, 0.0f, 0.0f, new nly("Durability"));
        this.arkf.bew(true);
        this.aal(this.arkf);
        if (hry2 != null && hry2.mjd()) {
            int n = this.ovt();
            int n2 = this.ovu();
            int n3 = 2;
            this.arkg = new kvo[4];
            this.arkg[0] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(n, n3), sFGuiDarkfall.annr.awhl);
            this.arkg[1] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, n2 - n3), new SFSize(n, n3), sFGuiDarkfall.annr.awhl);
            this.arkg[2] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(n3, n2), sFGuiDarkfall.annr.awhl);
            this.arkg[3] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n - n3, 0), new SFSize(n3, n2), sFGuiDarkfall.annr.awhl);
            int n4 = Math.min(14, Math.min(n, n2));
            this.ckbt = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n - n4, 0), new SFSize(n4, n4), sFGuiDarkfall.annr.ckgw);
            this.ckbt.bew(true);
            this.aal(this.ckbt);
            for (kvo kvo2 : this.arkg) {
                kvo2.bew(true);
                this.aal(kvo2);
            }
            jos jos2 = this.nft().aohg;
            if (jos2 != null) {
                this.arki = new iqb(this);
                jos2.aaa(this.arki);
            }
        }
    }

    public final hry nga() {
        return (hry)this.arip;
    }

    public final hsc ngb() {
        return (hsc)this.aric;
    }

    public final boolean aaf(ipi ipi2, boolean bl) {
        kay kay2 = this.ovj();
        if (!(kay2 instanceof SFComponentInventory)) {
            return false;
        }
        if (this.arip.aac(ipi2.arip) && this.nga().mjc()) {
            if (!bl) {
                boolean bl2 = SFResourceConstants.acu(this.arip.Type, ipi2.ngb().acz(12592) != null);
                boolean bl3 = SFResourceConstants.acu(this.arip.Type, this.ngb().acz(12592) != null);
                boolean bl4 = this.ngy();
                if (bl4) {
                    boolean bl5 = bl4 = bl2 == bl3;
                }
                if (bl4) {
                    this.nft().aac(ipi2.ngb(), this.ngb());
                } else {
                    this.nft().aaa(ipi2.ngb(), (SFComponentInventory)this.ovj(), this.ovk(), -1, true);
                }
                SFComponentInventory sFComponentInventory = (SFComponentInventory)this.ovj();
                ipi2.aad(sFComponentInventory);
            }
            return true;
        }
        if (this.nga().mjd() && !SFGamelogicInfo.sby().adz(this.nga().Type, SFResourceConstants.urt)) {
            if (!bl) {
                boolean bl6 = this.nft().aab(ipi2.ngb(), this.ngb());
                if (!bl6) {
                    return false;
                }
                SFComponentInventory sFComponentInventory = (SFComponentInventory)this.ovj();
                ipi2.aad(sFComponentInventory);
                ipi2.ous();
            }
            return true;
        }
        return false;
    }

    public boolean ngc() {
        boolean bl = false;
        if (!this.nga().mjd()) {
            return false;
        }
        block0: for (hrv hrv2 : this.nft().aofz.aumq.mmo()) {
            SFGUID sFGUID;
            SFGUID sFGUID2;
            if (!(hrv2 instanceof hsc) || !(sFGUID2 = this.ngb().aobr).equals(sFGUID = ((hsc)hrv2).mjx())) continue;
            for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes : SFPaperdollConstants$LayerTypes.ApparelLayerTypes) {
                if (!((hsc)hrv2).mkb().equals((Object)sFPaperdollConstants$LayerTypes)) continue;
                bl = true;
                continue block0;
            }
        }
        return bl;
    }

    public final SFRectangle ngd() {
        SFRectangle sFRectangle = this.ovv();
        SFRectangle sFRectangle2 = this.arip.ftw();
        sFRectangle.X -= sFRectangle2.X;
        sFRectangle.Y -= sFRectangle2.Y;
        sFRectangle2 = this.arip.miu();
        sFRectangle.X += sFRectangle2.X;
        sFRectangle.Y += sFRectangle2.Y;
        sFRectangle.W = sFRectangle2.W;
        sFRectangle.H = sFRectangle2.H;
        return sFRectangle;
    }

    public void aae(htr htr2) {
        boolean bl = SFGamelogicInfo.sby().adz(this.aric.aobs.Type, SFResourceConstants.uja);
        boolean bl2 = htr2 != null && htr2.mlw();
        boolean bl3 = htr2 != null && htr2.mlu();
        ljb ljb2 = new ljb(this.axfv);
        if (bl3 && this.ngc()) {
            ljb2.aaa("Equip Armor", new iqc(this));
        } else if (bl) {
            if (SFResourceConstants.bvh(this.aric.aobs.Type)) {
                ljb2.aaa("Open Dye Window", new iqd(this));
                ljb2.aaa("Dye", new ipk(this));
            }
        } else if (this.ngb().aobs.Type == SFResourceConstants.vaj) {
            ljb2.aaa("Mark a new location", new ipl(this));
        }
        if (bl2 && this.nga().mje()) {
            ljb2.aaa("Rename", new ipm(this));
        }
        if (htr2 != null && htr2.mlv() && this.ngb().aobs.Type == SFResourceConstants.ukv) {
            ljb2.aaa("Add to global wallet", new ipn(this));
        }
        if (htr2 != null && this.ngb().aobs.Type == SFResourceConstants.uec && this.yee()) {
            ljb2.aaa(nfb.cyik.fjh(), new ipo(this));
        }
        if (SFResourceConstants.bun(this.arip.Type) && this.nfs().antn.mfm()) {
            ljb2.aaa(nfb.brmn.fjh(), new ipp(this));
            ljb2.aaa(nfb.brmm.fjh(), new ipq(this));
            ljb2.aaa(nfb.brml.fjh(), new ipr(this));
        }
        this.aaa(ljb2, htr2);
        this.aad(ljb2, htr2);
        this.aac(ljb2, htr2);
        this.aab(ljb2, htr2);
        ljb2.pzv();
    }

    private void aac(ljb ljb2, htr htr2) {
        boolean bl;
        if (htr2 == null || !this.nga().mjd() || this.ngb() == null || this.ngb().aobr == null) {
            return;
        }
        if (SFGamelogicInfo.sby().adz(this.nga().Type, SFResourceConstants.urt)) {
            return;
        }
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = htr2.aolx != null ? htr2.aolx.aoma : htr2.aoma;
        boolean bl2 = bl = sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT2 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT3 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT4 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT5;
        if (sFInventoryConstants$InventoryType != SFInventoryConstants$InventoryType.INVENTORY_BACKPACK && !bl) {
            return;
        }
        String string = " " + nfb.cycb.fjh();
        ips ips2 = new ips(this);
        ljb2.aab(nfb.bsnf.fjh() + string, ips2);
        ljb2.aab(nfb.bsng.fjh() + string, ips2);
        ljb2.aab(nfb.bsni.fjh() + string, ips2);
        ljb2.aab(nfb.cybz.fjh() + string, ips2);
        ljb2.aab(nfb.cyca.fjh() + string, ips2);
    }

    private void aad(ljb ljb2, htr htr2) {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType;
        if (htr2 == null || !this.nga().mjd() || this.ngb() == null || this.ngb().aobr == null) {
            return;
        }
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2 = sFInventoryConstants$InventoryType = htr2.aolx != null ? htr2.aolx.aoma : htr2.aoma;
        if (sFInventoryConstants$InventoryType != SFInventoryConstants$InventoryType.INVENTORY_BANK && sFInventoryConstants$InventoryType != SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION) {
            return;
        }
        if (SFGamelogicInfo.sby().adz(this.nga().Type, SFResourceConstants.urt)) {
            return;
        }
        ipi ipi2 = this;
        ljb2.aaa(nfb.cybz.fjh(), new ipt(this, ipi2));
        ljb2.aaa(nfb.cyca.fjh(), new ipv(this, ipi2));
    }

    private void aab(ljb ljb2, htr htr2) {
        if (htr2 == null || !ipi.aaf(htr2.aoma)) {
            return;
        }
        hsc hsc2 = this.ngb();
        if (!qxu.cjyg.abw(hsc2)) {
            return;
        }
        boolean bl = qxu.cjyg.abv(hsc2);
        nlg nlg2 = bl ? nfb.ckjk : nfb.ckjj;
        ljb2.aaa(nlg2.fjh(), new ipw(this, hsc2, bl));
    }

    private boolean yee() {
        hsc hsc2 = this.ngb();
        htr htr2 = this.nft().aofz.aumr;
        if (hsc2 == null || htr2 == null || htr2.aolx == null || htr2.aolx.aoly == null) {
            return false;
        }
        return htr2.aolx.aoly.aobr.equals(hsc2.mjy());
    }

    private static boolean aaf(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        return sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BACKPACK || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BANK || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT2 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT3 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT4 || sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT5;
    }

    private void aaa(ljb ljb2, htr htr2) {
        if (htr2 == null) {
            return;
        }
        if (htr2.aoma != SFInventoryConstants$InventoryType.INVENTORY_BANK && htr2.aoma != SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION) {
            return;
        }
        if (!this.nga().mjd()) {
            return;
        }
        hsc hsc2 = this.ngb();
        if (hsc2 == null || hsc2.aobr == null) {
            return;
        }
        long l = hsc2.aobr.getGUID();
        if (l == 0L) {
            return;
        }
        jos jos2 = this.nft().aohg;
        if (jos2 == null) {
            return;
        }
        int n = jos2.abq(l);
        if (n != 1) {
            ljb2.aaa(nfb.bsnf.fjh(), new qyj(this, jos2, l));
        }
        if (n != 2) {
            ljb2.aaa(nfb.bsng.fjh(), new rzv(this, jos2, l));
        }
        if (n != 0) {
            ljb2.aaa(nfb.bsnh.fjh(), new rzw(this, jos2, l));
        }
        ljb2.aaa(nfb.bsni.fjh(), new rzx(this, jos2, l));
    }

    void aaa(jos jos2, long l, int n) {
        try {
            jos2.aac(l, n);
            this.czk(n);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFComponentItemResource", "invokeBagTagSet failed: " + throwable.getClass().getName() + ": " + throwable.getMessage());
        }
    }

    void nge() {
        this.nft().aoft.dcu(this.nga().Type);
    }

    void aaa(SFIObserverForItemsMarket.Type type) {
        this.nfs().antn.aaa(this, type);
    }

    public void ngf() {
        hsc hsc2 = this.ngb();
        if (hsc2 == null) {
            return;
        }
        if (hsc2.aobs.Type != SFResourceConstants.ukv) {
            return;
        }
        this.nft().aofz.abk(hsc2);
    }

    public void ngg() {
        hsc hsc2 = this.ngb();
        if (hsc2 == null) {
            return;
        }
        if (hsc2.aobs.Type != SFResourceConstants.vaj) {
            return;
        }
        if (hsc2.mjw().mjp()) {
            this.aqet = this.axfv.aaa("Mark a new location?", "This is not reversable, If you accept, this teleport runes location will be overwritten", new kuw[]{arkp, arkq}, null, arkp, arkq, new rzy(this));
        }
    }

    public void ngh() {
        hsc hsc2 = this.ngb();
        if (hsc2 == null) {
            return;
        }
        if (!hsc2.mjw().mje()) {
            return;
        }
        nlg nlg2 = hsc2.mii();
        if (nlg2 == null) {
            nlg2 = new nly("");
        }
        SFRectangle sFRectangle = this.nfq();
        sFRectangle = this.axfv.ozp().aaa((SFComponent)this, sFRectangle);
        this.arkt = new igy(this.nfs(), null, sFRectangle.getLocation(), sFRectangle.getSize(), nlg2, this.arkn, this.nfs().awzo);
        this.axfv.aaa("label edit modality", (SFComponent)this.arkt);
        this.arkt.owt();
        this.bcl(true);
    }

    public void ngi() {
        if (!this.nfs().antn.mfm()) {
            this.nfs().ansb.aab(this);
        }
    }

    public void ngj() {
        ArrayList arrayList = ner.rzj();
        for (hrv hrv2 : this.nft().aofz.aumq.mmo()) {
            SFGUID sFGUID;
            SFGUID sFGUID2;
            if (!(hrv2 instanceof hsc) || !(sFGUID2 = this.ngb().aobr).equals(sFGUID = ((hsc)hrv2).mjx())) continue;
            for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes : SFPaperdollConstants$LayerTypes.ApparelLayerTypes) {
                if (!((hsc)hrv2).mkb().equals((Object)sFPaperdollConstants$LayerTypes)) continue;
                boolean bl = true;
                if (arrayList.contains((Object)sFPaperdollConstants$LayerTypes) && !sFPaperdollConstants$LayerTypes.equals((Object)SFPaperdollConstants$LayerTypes.LAYER_RINGS)) {
                    bl = false;
                }
                if (!bl) continue;
                this.nft().aofz.aav(hrv2);
                arrayList.add(sFPaperdollConstants$LayerTypes);
            }
        }
        arrayList.clear();
    }

    @Override
    public final void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint) {
        assert (nfe.ahn(sFPoint));
        this.nft().aaa(hsc2, n, this.ngb(), n2);
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        if (!(sFComponent instanceof ipi)) {
            return false;
        }
        ipi ipi2 = (ipi)sFComponent;
        if (this.nga().mjd()) {
            return true;
        }
        return this.nga().aac(ipi2.nga()) && ipi2.nga().mjc();
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.imx();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.arks != null) {
            this.ngs();
        }
        this.bal(false);
        if (this.arki != null) {
            jos jos2 = this.nft().aohg;
            if (jos2 != null) {
                jos2.aab(this.arki);
            }
            this.arki = null;
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void nfm() {
        super.nfm();
    }

    public boolean ngk() {
        return (this.axfv.ozc() || this.axfv.ozf()) && !this.nga().mjc() && this.ngb().mjz() == 1;
    }

    public boolean ngl() {
        return this.ngk() && !this.axfv.ozf();
    }

    @Override
    protected boolean aab(kay kay2, boolean bl) {
        if (!super.aab(kay2, bl)) {
            return false;
        }
        kay kay3 = this.nfs().anuw.otp();
        boolean bl2 = this.aaa(kay2) && this.nga().mjc() && this.ngb().mjz() > 1;
        boolean bl3 = this.ngk();
        assert (!bl2 || !bl3);
        if (kay2 instanceof ipi) {
            Object object;
            if (kay3 instanceof SFComponentInventory && kay2.ovj() instanceof SFComponentInventory) {
                object = ((SFComponentInventory)this.nfs().anuw.otp()).aqzq;
                htr htr2 = ((SFComponentInventory)kay2.ovj()).aqzq;
                agi agi2 = this.ngb().adl(4100);
                SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
                if (agi2 != null) {
                    sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
                }
                if (!this.ngb().mjw().aaa((htr)object, htr2, bl2, sFAttributeTypes$DropTypes)) {
                    return false;
                }
            }
            if (bl2 && !bl) {
                if (((ipi)kay2).nga().mjd()) {
                    return false;
                }
                this.aaa(kay2, this.nfs().pah(), nfb.bqfv, true);
                return false;
            }
            object = (ipi)kay2;
            return ((ipi)object).aaf(this, bl);
        }
        if (kay2 instanceof SFComponentInventory) {
            Object object;
            if (kay3 instanceof SFComponentInventory && (kay3 != kay2 || bl2 || bl3)) {
                object = ((SFComponentInventory)kay3).aqzq;
                htr htr3 = ((SFComponentInventory)kay2).aqzq;
                agi agi3 = this.ngb().adl(4100);
                SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
                if (agi3 != null) {
                    sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi3.aqc().toUpperCase());
                }
                if (!this.ngb().mjw().aaa((htr)object, htr3, bl2, sFAttributeTypes$DropTypes)) {
                    return false;
                }
            }
            object = (SFComponentInventory)kay2;
            return ((SFComponentInventory)object).aaa(this, bl, bl2, bl3);
        }
        if (kay2 instanceof hxa) {
            if (bl2 && !bl) {
                this.aaa(kay2, this.nfs().pah(), nfb.bqfx, true);
                return false;
            }
            return ((hxa)kay2).aaa(this, bl);
        }
        if (kay2 instanceof jhb) {
            htr htr4 = ((SFComponentInventory)kay3).aqzq;
            if (htr4.aoma != SFInventoryConstants$InventoryType.INVENTORY_BACKPACK) {
                return false;
            }
            if (bl2 && !bl) {
                this.aaa(kay2, this.nfs().pah(), nfb.bqfx, true);
                return false;
            }
            return ((jhb)kay2).aaa(this, bl);
        }
        if (kay2 instanceof jeu) {
            return ((jeu)kay2).aaa(this, bl);
        }
        if (kay2 instanceof jfc) {
            return ((jfc)kay2).aaa(this, bl);
        }
        if (kay2 instanceof iav) {
            iav iav2 = (iav)kay2;
            return iav2.aab(this, bl);
        }
        if (kay2 instanceof ihr) {
            ihr ihr2 = (ihr)kay2;
            return ihr2.aab(this, bl);
        }
        if (kay2 instanceof jbe) {
            jbe jbe2 = (jbe)kay2;
            return jbe2.aab(this, bl);
        }
        if (kay2 instanceof sek) {
            return ((sek)kay2).aab(this, bl);
        }
        if (kay2 instanceof ipb) {
            ipb ipb2 = (ipb)kay2;
            return ipb2.aae(this, bl);
        }
        if (kay2 instanceof itg) {
            itg itg2 = (itg)kay2;
            return itg2.aag(this, bl);
        }
        if (kay2 instanceof qqq) {
            qqq qqq2 = (qqq)kay2;
            return qqq2.aai(this, bl);
        }
        if (kay2 instanceof ifm) {
            htr htr5 = ((SFComponentInventory)kay3).aqzq;
            if (htr5.aolx.aoma != SFInventoryConstants$InventoryType.INVENTORY_BACKPACK) {
                return false;
            }
            if (htr5.aoma.equals(SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL)) {
                return false;
            }
            if (bl2 && !bl) {
                this.aaa(kay2, this.nfs().pah(), nfb.bqfx, true);
                return false;
            }
            ifm ifm2 = (ifm)kay2;
            return ifm2.aac(this, bl);
        }
        if (kay2 instanceof qkf) {
            return ((qkf)kay2).aaa(this, bl);
        }
        assert (false);
        return false;
    }

    @Override
    protected void nfk() {
        super.nfk();
        this.imx();
    }

    @Override
    protected boolean nfo() {
        return this.aric != null && this.aric.mht() && this.aric.mic();
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        return this.axfv.axkp;
    }

    @Override
    protected nlg nfp() {
        if (this.aric == null || !this.aric.mht()) {
            return null;
        }
        if (this.aric instanceof hsc && ((hsc)this.aric).mke() && this.nga().mje()) {
            return null;
        }
        return this.aric.mii();
    }

    @Override
    public void mug() {
        assert (this.Initialized);
        super.mug();
        if (this.ngb() != null) {
            this.nfs().aab(this.ngb());
        }
    }

    @Override
    public void mgl() {
        super.mgl();
        this.arkr = false;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.arkr = true;
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.nga().mjd() || !this.arkr) {
            return;
        }
        if (this.ngn()) {
            this.ngo();
        }
    }

    @Override
    public void lzj() {
        super.lzj();
        if (this.ngn()) {
            this.ngo();
        }
        if (this.aric != null && SFGamelogicInfo.sby().adz(this.aric.aobs.Type, SFResourceConstants.uja)) {
            this.aae((htr)null);
        }
    }

    @Override
    public void lyr() {
        super.lyr();
    }

    protected void ngm() {
        if (this.arke == null) {
            return;
        }
        String string = Integer.toString(this.gjm);
        this.arke.bdy(string);
        SFSize sFSize = this.axfv.aaa(this.arke.prc().bapz, string);
        this.arke.aak(sFSize);
        SFPoint sFPoint = this.arke.ovm();
        int n = Math.max(this.ovt(), sFPoint.X + sFSize.W);
        int n2 = Math.max(this.ovu(), sFPoint.Y + sFSize.H);
        SFSize sFSize2 = new SFSize(n, n2);
        this.aak(sFSize2);
    }

    public final void aaa(kay kay2, SFPoint sFPoint, nlg nlg2, boolean bl) {
        assert (this.arks == null);
        assert (kay2 instanceof hjg);
        iqe iqe2 = new iqe(this.ngb(), kay2, this.nfs().anuw.otr());
        hob hob2 = new hob(this.nfs(), null, SFPoint.ZERO, nfb.bqyu.fjh(), this.ngb().mjz(), iqe2, this.arkl, bl);
        hvf hvf2 = this.nfs().anoz;
        SFSize sFSize = hob2.ovl().aau(hvf2.aorp.axdw.axud.piq());
        this.arks = new hus(this.nfs(), null, new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2), new SFSize(sFSize.W + 80, sFSize.H + 4), hvf2, new hvc(nlg2), new kec(this.arkl));
        this.arks.aaz(hob2);
        this.axfv.aaa("Split Prompt", (SFComponent)this.arks);
        this.arks.owt();
        this.arks.ovj().aaa((SFComponent)this.arks, (float)this.axfv.ozj());
        this.bck(true);
    }

    private boolean ngn() {
        if (this.ovj().axfv.ozq() != null) {
            return false;
        }
        kay kay2 = this.ovj();
        if (kay2 != null && kay2 instanceof SFComponentInventory) {
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = ((SFComponentInventory)kay2).aqzq.aolx.aoma;
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType2 = SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER;
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType3 = SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER;
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType4 = SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM;
            return sFInventoryConstants$InventoryType == sFInventoryConstants$InventoryType2 || sFInventoryConstants$InventoryType == sFInventoryConstants$InventoryType3 || sFInventoryConstants$InventoryType == sFInventoryConstants$InventoryType4;
        }
        return false;
    }

    public boolean vxy() {
        if (!this.ngn()) {
            return false;
        }
        this.ngo();
        return true;
    }

    private void ngo() {
        SFComponentInventory sFComponentInventory = this.nfs().anru.ory();
        hsc hsc2 = this.nfs().mfz().aofz.whb();
        if (hsc2 != null) {
            this.nft().aaa(this.ngb(), hsc2.mif().getGUID(), sFComponentInventory.aqzq.aoly.aobr);
            return;
        }
        this.nft().aaa(this.ngb(), sFComponentInventory, null, -1, true);
    }

    void bck(boolean bl) {
        this.arks.oux().aaa(bl, this.arkm);
    }

    private boolean aaa(kay kay2) {
        return this.axfv.ozc() && kay2 instanceof hjg;
    }

    void imx() {
        int n;
        if (this.nga().mjc() && this.ngb() != null && (n = this.ngb().mjz()) != this.gjm) {
            this.gjm = n;
            this.ngm();
        }
        this.ngp();
        this.vxz();
        if (this.nfs().anvb.mea().sse()) {
            hsc hsc2 = this.ngb();
            if (hsc2 == null) {
                return;
            }
            if (SFResourceConstants.buf(hsc2.mjw().Type)) {
                return;
            }
            afu afu2 = hsc2.adb(1234);
            afu afu3 = this.ngb().adb(1232);
            if (afu2 == null || afu3 == null) {
                return;
            }
            float f = afu3.aom() / afu2.aom();
            float f2 = f * 0.3f;
            this.arkf.abh(0.0f, afu2.aom());
            this.arkf.ahn(afu3.aom());
            this.arkf.nmx().abw(new SFColorRGBA(Color.getHSBColor(f2, 1.0f, 1.0f)));
            this.arkf.bew(f == 1.0f);
        } else {
            this.arkf.bew(true);
        }
    }

    public void ngp() {
        if (this.arkg == null) {
            return;
        }
        if (!arkh) {
            this.ngr();
            return;
        }
        hsc hsc2 = this.ngb();
        if (hsc2 == null || hsc2.aobr == null) {
            this.ngr();
            return;
        }
        jos jos2 = this.nft().aohg;
        if (jos2 == null) {
            this.ngr();
            return;
        }
        this.czk(jos2.abq(hsc2.aobr.getGUID()));
    }

    public void vxz() {
        if (this.ckbt == null) {
            return;
        }
        this.ckbt.bew(!qxu.cjyg.abv(this.ngb()));
    }

    public static boolean ngq() {
        return arkh;
    }

    public static void aab(SFGuiDarkfall sFGuiDarkfall, boolean bl) {
        if (arkh == bl) {
            return;
        }
        arkh = bl;
        if (sFGuiDarkfall != null && sFGuiDarkfall.mfz() != null && sFGuiDarkfall.mfz().aohg != null) {
            sFGuiDarkfall.mfz().aohg.olj();
        }
    }

    private void ngr() {
        if (this.arkg == null) {
            return;
        }
        for (kvo kvo2 : this.arkg) {
            if (kvo2 == null) continue;
            kvo2.bew(true);
        }
    }

    private void czk(int n) {
        SFColorRGBA sFColorRGBA;
        if (this.arkg == null) {
            return;
        }
        switch (n) {
            case 1: {
                sFColorRGBA = new SFColorRGBA(new Color(40, 200, 60));
                break;
            }
            case 2: {
                sFColorRGBA = new SFColorRGBA(new Color(220, 50, 50));
                break;
            }
            default: {
                this.ngr();
                return;
            }
        }
        for (kvo kvo2 : this.arkg) {
            if (kvo2 == null) continue;
            kvo2.abw(sFColorRGBA);
            kvo2.bew(false);
        }
    }

    private void ngs() {
        assert (this.arks != null);
        this.axfv.aav(this.arks);
        assert (this.arks == null);
    }

    void ngt() {
        hob hob2 = (hob)this.arks.pcu();
        iqe iqe2 = (iqe)hob2.mbp();
        int n = hob2.mbo();
        int n2 = iqe2.arlz.mjz();
        this.ngs();
        if (n != 0) {
            n2 -= n;
            SFComponent sFComponent = iqe2.arma;
            assert (sFComponent instanceof hjg);
            ((hjg)((Object)sFComponent)).aaa(iqe2.arlz, n2, n, iqe2.armb);
        }
    }

    void ngu() {
        assert (this.arkt != null);
        this.ngx();
        this.ngw();
    }

    void ngv() {
        assert (this.arkt != null);
        this.ngx();
        this.bcl(false);
        this.arkt = null;
    }

    private void ngw() {
        assert (this.arkt != null);
        this.axfv.aav(this.arkt);
        assert (this.arkt == null);
    }

    private void bcl(boolean bl) {
        this.arkt.oux().aaa(bl, this.arko);
        this.arin.bew(bl);
    }

    private void ngx() {
        String string;
        String string2 = this.arkt.mzq();
        nlg nlg2 = this.aric.mii();
        String string3 = string = nlg2 == null ? "" : nlg2.fjh();
        if (!string2.equals(string) && this.ovj() != null) {
            ((SFComponentInventory)this.ovj()).aqzq.aaa(this.ngb(), string2);
        }
    }

    void czl(int n) {
        if (this.ovj() != null) {
            ((SFComponentInventory)this.ovj()).aqzq.aaa(this.ngb(), n);
        }
    }

    void bbf(String string) {
        nlg nlg2 = this.aric.mii();
        if (string.equals(nlg2 == null ? "" : nlg2.fjh())) {
            return;
        }
        if (this.ovj() == null) {
            return;
        }
        ((SFComponentInventory)this.ovj()).aqzq.aaa(this.ngb(), string);
    }

    protected kyo bcm(boolean bl) {
        if (!this.nga().mjc() || this.ngb() == null || bl) {
            return null;
        }
        SFPoint sFPoint = new SFPoint(this.ovt() * 2 / 3, this.ovu() * 2 / 3);
        kyo kyo2 = new kyo(this.axfv, null, sFPoint, new SFSize(16, 16), this.nfs().awvf, "");
        this.aal(kyo2);
        return kyo2;
    }

    private boolean ngy() {
        htr htr2 = ((SFComponentInventory)this.ovj()).aqzq;
        return htr2.aomd;
    }

    private void bal(boolean bl) {
        this.nfs().anvb.mea().sqw().aaa(bl, this.arkj);
    }
}

