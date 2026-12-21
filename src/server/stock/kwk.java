// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.gui.darkfall.managers.SFManagerForCharacter$WayToTrack;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kwk {
    public static final avl kNh = new avl("Name", dej.epF, eab.eYy, SFManagerForCharacter$WayToTrack.None, -1);
    public static final avl kNi = new avl("Health", lel.kVU, eab.eYz, SFManagerForCharacter$WayToTrack.ByWiretap, 352);
    public static final avl kNj = new avl("HealthMax", lel.kVU, eab.eYA, SFManagerForCharacter$WayToTrack.ByWiretap, 354);
    public static final avl kNk = new avl("Stamina", lel.kVU, eab.eYB, SFManagerForCharacter$WayToTrack.ByWiretap, 400);
    public static final avl kNl = new avl("StaminaMax", lel.kVU, eab.eYC, SFManagerForCharacter$WayToTrack.ByWiretap, 402);
    public static final avl kNm = new avl("Mana", lel.kVU, eab.eYD, SFManagerForCharacter$WayToTrack.ByWiretap, 384);
    public static final avl kNn = new avl("ManaMax", lel.kVU, eab.eYE, SFManagerForCharacter$WayToTrack.ByWiretap, 386);
    public static final avl kNo = new avl("Alignment", ksx.kJO, eab.eYF, SFManagerForCharacter$WayToTrack.ByWiretap, 1296);
    public static final avl kNp = new avl("Suspect", cvd.eaF, eab.eYG, SFManagerForCharacter$WayToTrack.ByWiretap, 1312);
    public static final avl kNq = new avl(null, null, null, SFManagerForCharacter$WayToTrack.ByWiretap, 1488);
    public static final avl kNr = new avl("Strength", lel.kVU, eab.eYH, SFManagerForCharacter$WayToTrack.ByWiretap, 208);
    public static final avl kNs = new avl("Vitality", lel.kVU, eab.eYI, SFManagerForCharacter$WayToTrack.ByWiretap, 224);
    public static final avl kNt = new avl("Dexterity", lel.kVU, eab.eYJ, SFManagerForCharacter$WayToTrack.ByWiretap, 160);
    public static final avl kNu = new avl("Quickness", lel.kVU, eab.eYK, SFManagerForCharacter$WayToTrack.ByWiretap, 192);
    public static final avl kNv = new avl("Intelligence", lel.kVU, eab.eYL, SFManagerForCharacter$WayToTrack.ByWiretap, 176);
    public static final avl kNw = new avl("Wisdom", lel.kVU, eab.eYM, SFManagerForCharacter$WayToTrack.ByWiretap, 240);
    public static final avl kNx = new avl("Encumbrance", lel.kVU, eab.eYN, SFManagerForCharacter$WayToTrack.Specially, 768);
    public static final avl kNy = new avl("Arrow", lel.kVU, eab.eYO, SFManagerForCharacter$WayToTrack.Specially, 6416);
    public static final avl kNz = new avl("Bludgeoning", lel.kVU, eab.eYP, SFManagerForCharacter$WayToTrack.Specially, 1936);
    public static final avl kNA = new avl("Piercing", lel.kVU, eab.eYQ, SFManagerForCharacter$WayToTrack.Specially, 4496);
    public static final avl kNB = new avl("Slashing", lel.kVU, eab.eYR, SFManagerForCharacter$WayToTrack.Specially, 4912);
    public static final avl kNC = new avl("Acid", lel.kVU, eab.eYS, SFManagerForCharacter$WayToTrack.Specially, 1680);
    public static final avl kND = new avl("Arcane", lel.kVU, eab.eYT, SFManagerForCharacter$WayToTrack.Specially, 1744);
    public static final avl kNE = new avl("Cold", lel.kVU, eab.eYU, SFManagerForCharacter$WayToTrack.Specially, 2096);
    public static final avl kNF = new avl("Fire", lel.kVU, eab.eYV, SFManagerForCharacter$WayToTrack.Specially, 2704);
    public static final avl kNG = new avl("Holy", lel.kVU, eab.eYW, SFManagerForCharacter$WayToTrack.Specially, 3248);
    public static final avl kNH = new avl("Impact", lel.kVU, eab.eYX, SFManagerForCharacter$WayToTrack.Specially, 3280);
    public static final avl kNI = new avl("Lightning", lel.kVU, eab.eYY, SFManagerForCharacter$WayToTrack.Specially, 3536);
    public static final avl kNJ = new avl("Unholy", lel.kVU, eab.eYZ, SFManagerForCharacter$WayToTrack.Specially, 5536);
    public static final avl kNK = new avl("Malediction", lel.kVU, eab.eZa, SFManagerForCharacter$WayToTrack.Specially, 3568);
    public static final avl kNL = new avl("Mental", lel.kVU, eab.eZb, SFManagerForCharacter$WayToTrack.Specially, 4016);
    public static final avl kNM = new avl("Infliction", lel.kVU, eab.eZc, SFManagerForCharacter$WayToTrack.Specially, 4464);
    public static final avl kNN = new avl("Archery", lel.kVU, eab.eZd, SFManagerForCharacter$WayToTrack.Specially, 720);
    public static final avl kNO = new avl("Magic", lel.kVU, eab.eZe, SFManagerForCharacter$WayToTrack.Specially, 736);
    public static final avl kNP = new avl("Melee", lel.kVU, eab.eZf, SFManagerForCharacter$WayToTrack.Specially, 752);
    public static final aej aP = xr.Xf;
    private static final Collection kNQ = eoq.a(kwk.class, avl.class, null, true, true, false);
    private static final Map kNR;
    private static final int[] kNS;
    private static final int[] kNT;
    private final gwx nk;
    private final aup hLP;
    public final SFGUID gQ;
    public final int M;
    public final krt kNU;
    public final eis kNV;
    public final eis kNW;
    public final eis kNX;
    public final eis kNY;
    private final eys kNZ = new eys();
    private final eys kOa = new eys();
    private final eys kOb = new eys();
    private final eys kOc = new eys();
    private final eys kOd = new eys();
    private final eys kOe = new eys();
    private final kki fq;
    private Map kOf;
    private static final hhv kOg;
    public final fse kOh = new fse(kOg);
    public final fse kOi = new fse(kOg);
    private final aps kOj = new hau(this);
    private final aps kOk = new hbl(this);
    private final aps kOl = new hbk(this);
    private final aps kOm = new hbj(this);
    private final aps kOn = new hbi(this);
    private final aps kOo = new hbh(this);
    private final hcz ox = new hbf(this);
    private boolean bO;
    private SFGUID kOp;
    private SFVector3 Position = new SFVector3();
    private jei Rotation = new jei();
    private gft kOq;
    private lof[] kOr = new lof[0];
    private clk kOs;
    private boolean kOt;

    private static List chv() {
        ArrayList<byl> arrayList = new ArrayList<byl>(kNQ.size());
        for (avl avl2 : kNQ) {
            if (avl2.bkK == null) continue;
            arrayList.add(new byl(avl2.bkK, avl2.Name));
        }
        return arrayList;
    }

    public kwk(kki kki2, gwx gwx2, aup aup2, SFGUID sFGUID, int n2, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5) {
        this.fq = kki2;
        this.nk = gwx2;
        this.hLP = aup2;
        this.gQ = sFGUID;
        this.M = n2;
        this.kNU = this.nk.hLM;
        String string = ltp.cqN().kQ();
        ((fcz)this.kOi.hx(kwk.kNh.Name)).iN(string);
        clk clk2 = this.nk.hLI.a(sFGUID2, SFStore$Expected.Success);
        this.kNV = new eis(null, this.fq, this.nk, this.kNU, clk2, clk2, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK, eab.eXu, true);
        clk2 = this.nk.hLI.a(sFGUID3, SFStore$Expected.Failure);
        this.kNW = new eis(null, this.fq, this.nk, this.kNU, clk2, clk2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL, eab.eXA, true);
        clk2 = this.nk.hLI.a(sFGUID5, SFStore$Expected.Success);
        this.kNY = new eis(null, this.fq, this.nk, this.nk.hLN, clk2, clk2, SFInventoryConstants$InventoryType.INVENTORY_BANK, eab.eXv, true);
        clk2 = this.nk.hLI.a(sFGUID4, SFStore$Expected.Failure);
        this.kNX = new eis(null, this.fq, this.nk, this.kNU, clk2, clk2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT, null, true);
        this.kNX.aDv();
        this.bO = true;
        this.k(true);
        this.chK();
        this.chL();
        this.chI();
        this.chJ();
        this.chM();
    }

    public void dispose() {
        assert (this.bO);
        if (this.kNY.isActive()) {
            this.kNY.aDw();
        }
        this.kNY.dispose();
        if (this.kNW.isActive()) {
            this.kNW.aDw();
        }
        this.kNW.dispose();
        if (this.kNV.isActive()) {
            this.kNV.aDw();
        }
        this.kNV.dispose();
        if (this.kNX.isActive()) {
            this.kNX.aDw();
        }
        this.kNX.dispose();
        this.k(false);
        this.kOi.dispose();
        assert (this.kNZ.isEmpty());
        assert (this.kOa.isEmpty());
        assert (this.kOb.isEmpty());
        assert (this.kOe.isEmpty());
        assert (this.kOc.isEmpty());
        assert (this.kOd.isEmpty());
        this.bO = false;
    }

    public final gve chw() {
        return this.kNZ;
    }

    public final gve chx() {
        return this.kOi.gO();
    }

    public final gve chy() {
        return this.kOa;
    }

    public final gve chz() {
        return this.kOb;
    }

    public final void k(SFGUID sFGUID, int n2, int n3) {
        ggz ggz2 = ggz.a(this.fq.kyT, sFGUID, this.gQ, this.kNU.KN.abu, sFGUID);
        ggz2.hnB = 1;
        ggz2.GU = n2;
        ggz2.cxE = n3;
        this.fq.kyU.l(ggz2);
    }

    public final void c(SFGUID sFGUID, int n2, int n3, int n4) {
        ggz ggz2 = ggz.a(this.fq.kyT, sFGUID, this.gQ, this.kNU.KN.abu, sFGUID);
        ggz2.hnB = 2;
        ggz2.GU = n2;
        ggz2.hnF = n3;
        ggz2.cxE = n4;
        this.fq.kyU.l(ggz2);
    }

    public final void i(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        ggz ggz2 = ggz.a(this.fq.kyT, sFGUID, this.gQ, this.kNU.KN.abu, sFGUID2);
        ggz2.hnD = n2;
        this.fq.kyU.l(ggz2);
    }

    public final void mu(SFGUID sFGUID) {
        this.fq.kyU.l(ggz.a(this.fq.kyT, sFGUID, this.gQ, this.kNU.KN.abu, null));
    }

    public final void a(SFMessageBase sFMessageBase) {
        this.fq.kyU.l(sFMessageBase);
    }

    public final boolean f(bie bie2) {
        gft gft2 = this.d(bie2);
        if (gft2 == null) {
            return false;
        }
        return gft2.getLevel() > 0.0f;
    }

    public final gft d(bie bie2) {
        Collection collection = this.kNU.arS();
        Collection collection2 = eoq.a(collection, gft.class);
        for (gft gft2 : collection2) {
            if (!gft2.hWb.d(bie2)) continue;
            return gft2;
        }
        return null;
    }

    public final gft bFC() {
        return this.kOq;
    }

    public final SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    public final SFVector3 getRotation() {
        return this.Rotation.bPb();
    }

    public final String rx() {
        return ((fcz)this.kOi.hx(kwk.kNh.Name)).getValue();
    }

    public final float chA() {
        return ((iqv)this.kOi.hx(kwk.kNi.Name)).getValue();
    }

    public final float Fj() {
        return ((iqv)this.kOi.hx(kwk.kNj.Name)).getValue();
    }

    public final float chB() {
        return ((iqv)this.kOi.hx(kwk.kNk.Name)).getValue();
    }

    public final float chC() {
        return ((iqv)this.kOi.hx(kwk.kNl.Name)).getValue();
    }

    public final float chD() {
        return ((iqv)this.kOi.hx(kwk.kNm.Name)).getValue();
    }

    public final float chE() {
        return ((iqv)this.kOi.hx(kwk.kNn.Name)).getValue();
    }

    public final int chF() {
        return ((bk)this.kOi.hx(kwk.kNo.Name)).getValue();
    }

    public final boolean chG() {
        return ((lqt)this.kOi.hx(kwk.kNp.Name)).getValue();
    }

    public final lof[] chH() {
        return this.kOr;
    }

    public final void m(lqj lqj2) {
        assert (this.bO);
        assert (lqj2 != null);
        if (lqj2 instanceof gft) {
            this.fq.kyU.l(hng.b(this.fq.kyT, this.gQ, 3, lqj2.hWb.Type));
        } else if (lqj2 instanceof clk) {
            this.fq.kyU.l(fdz.b(this.fq.kyT, ((clk)lqj2).age(), lqj2.abu));
        } else assert (false) : lqj2;
    }

    public final void chI() {
        this.fq.kyU.l(iih.m(this.fq.kyT, this.gQ));
    }

    public final void chJ() {
        this.fq.kyU.l(ase.a(this.fq.kyT, this.gQ, kNT));
    }

    public final void chK() {
        this.fq.kyU.l(lqp.g(this.fq.kyT, this.gQ, 1));
    }

    public final void chL() {
        this.fq.kyU.l(lqp.g(this.fq.kyT, this.gQ, 2));
    }

    public final void chM() {
        this.fq.kyU.l(gqo.l(this.fq.kyT, this.gQ));
    }

    public final void chN() {
        this.fq.kyU.l(cbl.a(this.fq.kyT, this.gQ, 5));
    }

    public final eys chO() {
        return this.kOc;
    }

    public final eys chP() {
        assert (this.bO);
        return this.kOd;
    }

    public final eys chQ() {
        return this.kOe;
    }

    public final clk chR() {
        return this.kOs;
    }

    public final boolean chS() {
        return this.kOt;
    }

    private SFGUID a(SFGUID sFGUID, fdm fdm2) {
        SFGUID sFGUID2 = this.hLP.EQ();
        fdm2.setGUID(sFGUID2);
        fdm2.gI(bvd.cXH);
        ebv ebv2 = ebv.g(this.fq.kyT);
        ebv2.fdJ = fdm2;
        ebv2.hD(sFGUID);
        this.fq.kyU.l(ebv2);
        return sFGUID2;
    }

    private void Z(SFGUID sFGUID, SFGUID sFGUID2) {
        cik cik2 = cik.e(this.fq.kyT);
        cik2.bcr = sFGUID;
        cik2.hD(sFGUID2);
        this.fq.kyU.l(cik2);
        this.hLP.bZ(sFGUID);
    }

    private void a(SFGUID sFGUID, dsy dsy2) {
        if (sFGUID.equals(this.kOp)) {
            int n2 = dsy2.getType();
            switch (n2) {
                case 1488: {
                    dph dph2 = (dph)dsy2.getValue();
                    SFVector3 sFVector3 = dph2.Position;
                    jei jei2 = dph2.Rotation;
                    this.Position = new SFVector3(sFVector3);
                    this.Rotation = new jei(jei2);
                    this.kOa.aKM();
                    break;
                }
                default: {
                    kwk.a(dsy2, this.kOi, this.kOh, kNR);
                    break;
                }
            }
        } else assert (false);
    }

    private void ol(boolean bl2) {
        if (bl2) {
            fdm fdm2 = new fdm();
            fdm2.x(kNS);
            this.kOp = this.a(this.gQ, fdm2);
        } else {
            this.Z(this.kOp, this.gQ);
        }
    }

    private static int[] a(SFManagerForCharacter$WayToTrack wayToTrack) {
        int[] nArray = new int[kNQ.size()];
        int n2 = 0;
        for (avl avl2 : kNQ) {
            if (avl2.bkM != wayToTrack) continue;
            nArray[n2++] = avl2.AttributeType;
        }
        return Arrays.copyOf(nArray, n2);
    }

    private static void a(dsy dsy2, dvn dvn2, dvn dvn3, Map map2) {
        avl avl2 = (avl)map2.get(new Integer(dsy2.getType()));
        if (avl2 == null) {
            return;
        }
        iya iya2 = dvn2.hx(avl2.Name);
        assert (iya2 != null) : dsy2.getType();
        if (iya2 instanceof iqv) {
            float f2;
            float f3 = ((efr)dsy2).OX();
            int n2 = ((efr)dsy2).aBR();
            switch (n2) {
                case 2: {
                    f2 = f3 + 1.0f;
                    break;
                }
                case 3: {
                    f2 = f3 - 1.0f;
                    break;
                }
                case 1: {
                    f2 = f3;
                    break;
                }
                default: {
                    assert (false);
                    f2 = f3;
                }
            }
            iqv iqv2 = (iqv)dvn3.hx(avl2.Name);
            iqv2.ih(f2);
            iqv iqv3 = (iqv)iya2;
            iqv3.ih(f3);
        } else if (iya2 instanceof bk) {
            int n3 = ((biu)dsy2).NS();
            bk bk2 = (bk)iya2;
            bk2.l(n3);
            bk bk3 = (bk)dvn3.hx(avl2.Name);
            bk3.l(n3);
        } else if (iya2 instanceof lqt) {
            ((lqt)iya2).pi(((exf)dsy2).getBooleanValue());
        } else assert (false) : dsy2.getDataType();
    }

    private void chT() {
        clk clk2 = null;
        for (clk clk3 : eoq.a(this.kNU.arS(), clk.class)) {
            if (!clk3.Xa() || !clk3.agc().c(aur.biP)) continue;
            clk2 = clk3;
            break;
        }
        if (clk2 == null) {
            this.om(false);
        }
        this.p(clk2);
        if (clk2 != null) {
            this.om(clk2.Xc());
        }
    }

    private void p(clk clk2) {
        if (eoq.f(clk2, this.kOs)) {
            return;
        }
        this.kOs = clk2;
        this.kOc.aKM();
    }

    private void om(boolean bl2) {
        if (bl2 == this.kOt) {
            return;
        }
        this.kOt = bl2;
        this.kOe.aKM();
    }

    public Map chU() {
        return this.kOf;
    }

    private void k(boolean bl2) {
        this.fq.dIH.a(bl2, ksz.class, this.kOj);
        this.fq.dIH.a(bl2, jia.class, this.kOk);
        this.fq.dIH.a(bl2, kur.class, this.kOl);
        this.fq.dIH.a(bl2, cqa.class, this.kOm);
        this.fq.dIH.a(bl2, bii.class, this.kOn);
        this.fq.dIH.a(bl2, ur.class, this.kOo);
        eoq.a(bl2, this.fq, this.gQ, SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_SKILL_EXTENSIONS_UPDATE.ordinal());
        eoq.a(bl2, this.fq, this.gQ, SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_SKILLS_UPDATE.ordinal());
        eoq.a(bl2, this.fq, this.gQ, SFPhysicalObject$Aspects.ASPECT_SELECTED_SKILL.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.CURRENT_ITEM_UPDATE.ordinal());
        this.ol(bl2);
        eoq.a(bl2, this.fq, this.gQ, SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_MODIFIERS_UPDATE.ordinal());
        eoq.a(bl2, this.fq, this.gQ, SFPhysicalObject$Aspects.ASPECT_CREATURE_STATS.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_STATS_UPDATE.ordinal());
        this.fq.kyU.l(lrv.c(this.fq.kyT, this.gQ, bl2));
        this.kNU.aDr().a(bl2, this.ox);
    }

    static /* synthetic */ Map a(kwk kwk2) {
        return kwk2.kOf;
    }

    static /* synthetic */ Map a(kwk kwk2, Map map2) {
        kwk2.kOf = map2;
        return kwk2.kOf;
    }

    static /* synthetic */ eys b(kwk kwk2) {
        return kwk2.kOd;
    }

    static /* synthetic */ gwx c(kwk kwk2) {
        return kwk2.nk;
    }

    static /* synthetic */ gft d(kwk kwk2) {
        return kwk2.kOq;
    }

    static /* synthetic */ gft a(kwk kwk2, gft gft2) {
        kwk2.kOq = gft2;
        return kwk2.kOq;
    }

    static /* synthetic */ eys e(kwk kwk2) {
        return kwk2.kNZ;
    }

    static /* synthetic */ lof[] a(kwk kwk2, lof[] lofArray) {
        kwk2.kOr = lofArray;
        return lofArray;
    }

    static /* synthetic */ eys f(kwk kwk2) {
        return kwk2.kOb;
    }

    static /* synthetic */ void a(kwk kwk2, SFGUID sFGUID, dsy dsy2) {
        kwk2.a(sFGUID, dsy2);
    }

    static /* synthetic */ Map chV() {
        return kNR;
    }

    static /* synthetic */ void b(dsy dsy2, dvn dvn2, dvn dvn3, Map map2) {
        kwk.a(dsy2, dvn2, dvn3, map2);
    }

    static /* synthetic */ void g(kwk kwk2) {
        kwk2.chT();
    }

    static {
        HashMap<Integer, avl> hashMap = new HashMap<Integer, avl>();
        for (avl avl2 : kNQ) {
            Integer n2 = new Integer(avl2.AttributeType);
            assert (!hashMap.containsKey(n2));
            hashMap.put(n2, avl2);
        }
        kNR = hashMap;
        kNS = kwk.a(SFManagerForCharacter$WayToTrack.ByWiretap);
        kNT = kwk.a(SFManagerForCharacter$WayToTrack.Specially);
        kOg = new hhv(null, kwk.chv());
    }
}

