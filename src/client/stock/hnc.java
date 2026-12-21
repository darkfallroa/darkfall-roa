// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.gui.darkfall.SFDocumentOptionsMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hnc
extends kpb {
    protected final SFDocumentOptionsMap alzd;
    protected final int alze = 26;
    protected final int alzf = 10;
    protected final int alzg = 140;
    protected final int ckjr = 160;
    protected final int ckjs = 620;
    protected final int ckjt = 220;
    protected final int ckju = 34;
    protected final int ckjv = 12;
    public static final List alzh = Arrays.asList("MarkersSpawnVeryEasy", "MarkersSpawnEasy", "MarkersSpawnMedium", "MarkersSpawnHard", "MarkersSpawnVeryHard", "MarkersSpawnBoss", "MarkersSpawnDungeon", "MarkersSpawnChampion", "MarkersDungeons", "MarkersQuest", "MarkersBindstone", "MarkersGreaterstone", "MarkersChaosstone", "MarkersAnnotation", "MarkersConquest", "MarkersPartyPlayer", "MarkersPartyWaypoint", "MarkersVendor", "MarkersCity", "MarkersNpcCity", "MarkersPlayerCity", "MarkersFactionPlayerCity", "MarkersHousing", "MarkersControlPoints", "MarkersTradeRoute", "MarkersFortress", "MarkersPlayers", "MarkersSiegestone", "MarkersPlayerDeployedObjects", "MarkersFunFlags", "MarkersEnchantmentStation", "MarkersLaboratory", "MarkersAnvil", "MarkersOven", "MarkersSmelter", "MarkersWorkbench", "MarkersBank", "MarkersKeyChests", "MarkersWildernessBanks");
    private boolean Initialized;
    protected lev crea;

    public hnc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, SFDocumentOptionsMap sFDocumentOptionsMap) {
        this(sFGuiDarkfall, string, sFPoint, n, sFGuiDarkfall.axau, sFDocumentOptionsMap);
    }

    private hnc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, kpe kpe2, SFDocumentOptionsMap sFDocumentOptionsMap) {
        super((kbr)sFGuiDarkfall, string, sFPoint, new SFSize(n, 1000), kpe2);
        this.alzd = sFDocumentOptionsMap;
        int n2 = kpe2.aznh.X;
        int n3 = kpe2.aznh.Y;
        int n4 = alzh.size() * 36 - 10 + 12;
        int n5 = SFDarkfallConfig.sac() - n3 * 2 - 160;
        if (n5 > 620) {
            n5 = 620;
        }
        if (n5 < 220) {
            n5 = 220;
        }
        int n6 = Math.min(n4, n5);
        lev lev2 = this.crea = new lev(this.axfv, null, new SFPoint(n2, n3), new SFSize(this.ovt() - n2 * 2, n6), sFGuiDarkfall.axaf);
        this.aal(lev2);
        int n7 = this.ovt() - n2 * 2 - 34;
        laz laz2 = new laz(this.axfv, null, SFPoint.ZERO, new SFSize(n7, n4), laz.bbdj);
        lev2.pvk().ouf().aaa(laz2);
        int n8 = n7 - (140 + kpe2.azni.X);
        int n9 = 0;
        int n10 = 0;
        for (String string2 : alzh) {
            nqk nqk2 = sFDocumentOptionsMap.ayz(string2);
            ldh ldh2 = new ldh(this.axfv, null, new SFPoint(n9, n10), new SFSize(140, 26), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, 200, nqk2);
            laz2.aal(ldh2);
            SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n9 += ldh2.ovt() + kpe2.azni.X, n10), new SFSize(n8, 26), sFGuiDarkfall.awvu, sFDocumentOptionsMap.aza(string2));
            laz2.aal(sFComponentText);
            n9 = 0;
            n10 += 36;
        }
        this.ahm(n, n6 + n3 * 2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.map();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        super.lzv();
        this.map();
    }

    private void map() {
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

