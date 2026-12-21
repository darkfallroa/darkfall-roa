// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gui.darkfall.IObserverForMarkers$Type;
import spenefett.gui.darkfall.SFDocumentOptionsMap$MarkerDisplayStyle;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public abstract class bub
extends ggb {
    protected static final List cQV = Collections.unmodifiableList(Arrays.asList(new dqv("MarkersQuest", aur.biQ), new dqv("MarkersBindstone", aur.biR), new dqv("MarkersGreaterstone", aur.biS), new dqv("MarkersChaosstone", aur.biT), new dqv("MarkersAnnotation", aur.biU), new dqv("MarkersConquest", aur.biV), new dqv("MarkersPartyPlayer", aur.biW), new dqv("MarkersPartyWaypoint", aur.biX), new dqv("MarkersVendor", aur.biY), new dqv("MarkersCity", aur.biZ), new dqv("MarkersClanMembers", aur.bja), new dqv("MarkersHousing", aur.bjb), new dqv("MarkersControlPoints", aur.bjc), new dqv("MarkersFortress", aur.bje), new dqv("MarkersTradeRoute", aur.bjd), new dqv("MarkersPlayers", aur.bjf), new dqv("MarkersSiegestone", aur.bjg), new dqv("MarkersPlayerDeployedObjects", aur.bjh), new dqv("MarkersFunFlags", aur.bji)));
    private static final bsp cQW = new bsp(lzk.lEn, SFColorRGBA.COLORSHIFT_NEUTRAL);
    private final Map cQX = new HashMap();
    private final SFVector2 cQY;
    private final SFVector2 cQZ;
    protected final SFVector2 cRa;
    private final juh cRb;
    private final Map cRc = new HashMap();
    private final hcz cRd = new iyl(this);
    private final jzp cRe = new iyk(this);
    private final hcz cRf = new iyp(this);
    private boolean Initialized;
    private boolean cRg = true;
    private iey col;
    private boolean cRh = true;
    private float Scale;
    private static final Map cRi = bub.Ww();

    public bub(bcs bcs2, String string, SFVector2 sFVector2, SFVector2 sFVector22, float f2, iey iey2, boolean bl2, juh juh2) {
        super(bcs2, string, SFPoint.ZERO, SFSize.llm, cQW);
        this.cQY = new SFVector2(sFVector2);
        this.cQZ = new SFVector2(sFVector22);
        this.cRa = new SFVector2(sFVector22.x - sFVector2.x, sFVector22.y - sFVector2.y);
        this.cRg = bl2;
        this.cRb = juh2;
        this.col = iey2;
        this.Scale = f2;
        this.WF();
        this.e(this.WH());
    }

    public final float getScale() {
        return this.Scale;
    }

    public final boolean dk(float f2) {
        if (koz.E(f2, this.Scale)) {
            return false;
        }
        this.Scale = f2;
        this.Lb();
        return true;
    }

    public final boolean a(iey iey2) {
        if (iey2 == this.col) {
            return false;
        }
        this.col = iey2;
        this.e(this.WH());
        return true;
    }

    public final boolean Wt() {
        return this.cRg;
    }

    public final void dD(boolean bl2) {
        if (bl2 == this.cRh) {
            return;
        }
        this.cRh = bl2;
        if (this.cRh) {
            this.Wz();
        }
    }

    public final float dl(float f2) {
        SFSize sFSize = this.getSize();
        assert (sFSize.W == sFSize.H);
        assert (this.cRa.x == this.cRa.y);
        float f3 = (float)sFSize.W / this.cRa.x;
        return f2 / f3;
    }

    public final int dm(float f2) {
        SFSize sFSize = this.getSize();
        assert (sFSize.W == sFSize.H);
        assert (this.cRa.x == this.cRa.y);
        float f3 = (float)sFSize.W / this.cRa.x;
        return (int)(f2 * f3);
    }

    public final SFVector2 g(SFPoint sFPoint) {
        assert (sFPoint.X >= 0) : sFPoint.X;
        assert (sFPoint.X < this.getWidth()) : sFPoint.X;
        assert (sFPoint.Y >= 0) : sFPoint.Y;
        assert (sFPoint.Y < this.getHeight()) : sFPoint.Y;
        float f2 = this.dl(sFPoint.X);
        float f3 = this.dl(sFPoint.Y);
        f3 += this.cQY.y;
        f3 = -f3;
        SFVector2 sFVector2 = new SFVector2(f2 += this.cQY.x, f3);
        assert (bub.e(sFVector2.x, this.cQY.x, this.cQZ.x)) : sFVector2.x;
        assert (bub.e(sFVector2.y, this.cQY.y, this.cQZ.y)) : sFVector2.y;
        return sFVector2;
    }

    public final SFPoint b(SFVector2 sFVector2) {
        assert (bub.e(sFVector2.x, this.cQY.x, this.cQZ.x)) : sFVector2.x;
        assert (bub.e(sFVector2.y, this.cQY.y, this.cQZ.y)) : sFVector2.y;
        float f2 = sFVector2.x;
        float f3 = sFVector2.y;
        f3 = -f3;
        SFPoint sFPoint = new SFPoint(this.dm(f2 -= this.cQY.x), this.dm(f3 -= this.cQY.y));
        assert (sFPoint.X >= 0) : sFPoint.X;
        assert (sFPoint.X <= this.getWidth()) : sFPoint.X;
        assert (sFPoint.Y >= 0) : sFPoint.Y;
        assert (sFPoint.Y <= this.getHeight()) : sFPoint.Y;
        return sFPoint;
    }

    public final void Wu() {
        this.KZ();
    }

    public final void Wv() {
        this.La();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.WA();
        if (this.cRh) {
            this.WI();
        }
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        if (this.cRh) {
            this.WG();
            this.WE();
        }
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        LinkedList linkedList = new LinkedList();
        this.R(linkedList);
        lzk lzk2 = null;
        this.fvt.a(lzk2, linkedList);
    }

    @Override
    protected void ve() {
        assert (this.Initialized);
        super.ve();
        if (this.cRh) {
            this.WI();
        }
    }

    @Override
    protected void yo() {
        assert (this.Initialized);
        super.yo();
        if (this.cRh) {
            this.WI();
        }
    }

    @Override
    protected int b(SFDimension sFDimension, int n2) {
        return 0;
    }

    protected void KZ() {
    }

    protected void La() {
    }

    private static final Map Ww() {
        HashMap<aur, ggd> hashMap = new HashMap<aur, ggd>();
        hashMap.put(aur.biQ, eab.faa);
        hashMap.put(aur.biR, eab.fab);
        hashMap.put(aur.biS, eab.fac);
        hashMap.put(aur.biT, eab.fad);
        hashMap.put(aur.biU, eab.fae);
        hashMap.put(aur.biV, eab.faf);
        hashMap.put(aur.biW, eab.fag);
        hashMap.put(aur.biX, eab.fah);
        hashMap.put(aur.biY, eab.fai);
        hashMap.put(aur.biZ, eab.faj);
        hashMap.put(aur.bja, eab.fak);
        hashMap.put(aur.bjb, eab.fal);
        hashMap.put(aur.bjc, eab.fam);
        hashMap.put(aur.bjd, eab.fan);
        hashMap.put(aur.bje, eab.fao);
        hashMap.put(aur.bjf, eab.fap);
        hashMap.put(aur.bjg, eab.faq);
        hashMap.put(aur.bjh, eab.far);
        hashMap.put(aur.bji, eab.fas);
        return hashMap;
    }

    protected void R(List list) {
        SFPoint sFPoint = this.aFW();
        assert (this.aGp());
        Object object = this.g(sFPoint);
        SFVector3 sFVector3 = new SFVector3(((SFVector2)object).x, 0.0f, ((SFVector2)object).y);
        object = hip.bX(sFVector3);
        Object object2 = hsj.k((o)object);
        lns lns2 = new lns(((ezr)object2).getDisplayName());
        list.add(new az(this.cM().kEC, eab.eZY.a(lns2).h()));
        list.add(new az(this.cM().dED, new cya(sFVector3).h()));
        object2 = this.cN().aHN.getPosition();
        ((SFVector3)object2).y = sFVector3.y;
        float f2 = sFVector3.distanceLength((SFVector3)object2);
        Object object3 = new fkw(f2);
        object3 = eab.eZZ.a(new hbe[]{object3});
        list.add(new az(this.cM().dED, ((hbe)object3).h()));
        if (hip.acL.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            list.add(new az(this.cM().kEF, "World coordinates: " + sFVector3));
            object2 = hip.i((o)object);
            list.add(new az(this.cM().kEF, "Tile ID: " + (String)object2));
        }
        for (iqm iqm2 : this.cQX.keySet()) {
            SFPoint sFPoint2;
            object3 = (kyu)this.cQX.get(iqm2);
            if (!((eqi)object3).contains(sFPoint2 = ((eqi)object3).b(this, sFPoint))) continue;
            list.add(new az(this.cM().dED, "\r\n"));
            Object object4 = iqm2.bIj();
            Object object5 = null;
            for (aur aur2 = iqm2.fqV; object5 == null && aur2 != null; aur2 = aur2.EY()) {
                object5 = (aky)cRi.get(aur2);
            }
            if (object5 != null) {
                object4 = ((aky)object5).a(new hbe[]{object4});
            }
            list.add(new az(this.cM().kEC, ((hbe)object4).h()));
            object4 = iqm2.bIk();
            sFVector3 = new SFVector3(((SFVector2)object4).x, 0.0f, ((SFVector2)object4).y);
            list.add(new az(this.cM().dED, new cya(sFVector3).h()));
            object5 = this.cN().aHN.getPosition();
            ((SFVector3)object5).y = sFVector3.y;
            float f3 = sFVector3.distanceLength((SFVector3)object5);
            hbe hbe2 = new fkw(f3);
            hbe2 = eab.eZZ.a(hbe2);
            list.add(new az(this.cM().dED, hbe2.h()));
        }
    }

    protected void Lb() {
        this.e(this.WH());
    }

    protected void Wx() {
        this.WC();
    }

    protected void Wy() {
        this.WA();
    }

    protected void Wz() {
        this.WG();
        this.WI();
        this.WE();
    }

    protected final void dE(boolean bl2) {
        bl2 = true;
        if (bl2 == this.cRg) {
            return;
        }
        this.cRg = bl2;
        this.Wx();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void WA() {
        Object object;
        HashSet hashSet = new HashSet(this.cN().aHR.apV());
        Iterator<Object> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            iqm object22 = (iqm)iterator.next();
            if (this.a(object22.fqV) != SFDocumentOptionsMap$MarkerDisplayStyle.None) continue;
            iterator.remove();
        }
        iterator = this.cQX.keySet().iterator();
        while (iterator.hasNext()) {
            iqm iqm2 = (iqm)iterator.next();
            if (hashSet.contains(iqm2)) continue;
            object = (kyu)this.cQX.get(iqm2);
            ((eqi)object).remove();
            iterator.remove();
        }
        for (iqm iqm3 : hashSet) {
            object = (kyu)this.cQX.get(iqm3);
            if (object != null) continue;
            object = new kyu(this.cM(), (String)null, iqm3, this.cRg);
            this.c((eqi)object);
            this.cQX.put(iqm3, object);
        }
        for (Map.Entry entry : this.cQX.entrySet()) {
            object = (iqm)entry.getKey();
            SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle = this.a(((iqm)object).fqV);
            kyu kyu2 = (kyu)entry.getValue();
            kyu2.op(sFDocumentOptionsMap$MarkerDisplayStyle == SFDocumentOptionsMap$MarkerDisplayStyle.IconOnly);
        }
    }

    final void a(IObserverForMarkers$Type iObserverForMarkers$Type, iqm iqm2) {
        switch (iObserverForMarkers$Type) {
            case Created: {
                if (this.cQX.get(iqm2) != null) {
                    this.a(IObserverForMarkers$Type.Updated, iqm2);
                    return;
                }
                kyu kyu2 = new kyu(this.cM(), (String)null, iqm2, this.cRg);
                this.c(kyu2);
                this.cQX.put(iqm2, kyu2);
                SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle = this.a(iqm2.fqV);
                kyu2.op(sFDocumentOptionsMap$MarkerDisplayStyle == SFDocumentOptionsMap$MarkerDisplayStyle.IconOnly);
                break;
            }
            case Deleted: {
                kyu kyu3 = (kyu)this.cQX.remove(iqm2);
                if (kyu3 == null) break;
                kyu3.remove();
                break;
            }
            case Updated: {
                SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle = this.a(iqm2.fqV);
                kyu kyu4 = (kyu)this.cQX.get(iqm2);
                if (kyu4 == null) {
                    if (sFDocumentOptionsMap$MarkerDisplayStyle != SFDocumentOptionsMap$MarkerDisplayStyle.None) {
                        this.a(IObserverForMarkers$Type.Created, iqm2);
                    }
                    return;
                }
                kyu4.op(sFDocumentOptionsMap$MarkerDisplayStyle == SFDocumentOptionsMap$MarkerDisplayStyle.IconOnly);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private static boolean e(float f2, float f3, float f4) {
        return f3 <= f2 && f2 <= f4 || f4 <= f2 && f2 <= f3;
    }

    private SFDocumentOptionsMap$MarkerDisplayStyle a(inm inm2) {
        for (dqv dqv2 : cQV) {
            if (!inm2.c(dqv2.eAE)) continue;
            return (SFDocumentOptionsMap$MarkerDisplayStyle)this.cRb.pT(dqv2.cFj).gL();
        }
        assert (false);
        return null;
    }

    private void WB() {
        this.WF();
        this.WD();
    }

    private void WC() {
        for (Map.Entry entry : this.cQX.entrySet()) {
            ((kyu)entry.getValue()).ciy();
        }
    }

    private void WD() {
        for (Map.Entry entry : this.cQX.entrySet()) {
            ((kyu)entry.getValue()).ciz();
        }
    }

    private void WE() {
        for (Map.Entry entry : this.cQX.entrySet()) {
            ((kyu)entry.getValue()).ciA();
        }
    }

    private void WF() {
        this.Wy();
    }

    private void WG() {
        SFSize sFSize = this.WK();
        for (fkb fkb2 : eoq.a(this.yk(), fkb.class)) {
            fkb2.f(fkb2.gfT.X * sFSize.W, fkb2.gfT.Y * sFSize.H, sFSize.W, sFSize.H);
            fkb2.d(this.Scale, this.Scale);
        }
    }

    private SFSize WH() {
        SFSize sFSize = this.WK();
        return new SFSize(sFSize.W * this.col.Od(), sFSize.H * this.col.getRowCount());
    }

    private void WI() {
        SFRectangle sFRectangle = this.aoS();
        this.a(sFRectangle, this.col);
        this.d(sFRectangle);
        this.WJ();
    }

    private void a(SFRectangle sFRectangle, iey iey2) {
        ArrayList<fkb> arrayList = null;
        for (fkb fkb2 : eoq.a(this.yk(), fkb.class)) {
            if (fkb2.col == iey2 && sFRectangle.intersects(fkb2.aGe())) continue;
            if (arrayList == null) {
                arrayList = new ArrayList<fkb>();
            }
            arrayList.add(fkb2);
        }
        if (arrayList != null) {
            for (fkb fkb2 : arrayList) {
                Object v2 = this.cRc.remove(fkb2.gfT);
                assert (v2 == fkb2);
                fkb2.remove();
            }
        }
    }

    private void d(SFRectangle sFRectangle) {
        SFSize sFSize = this.WK();
        int n2 = sFRectangle.X / sFSize.W;
        int n3 = sFRectangle.Y / sFSize.H;
        int n4 = (sFRectangle.X + sFRectangle.W) / sFSize.W;
        int n5 = (sFRectangle.Y + sFRectangle.H) / sFSize.H;
        int n6 = n3 * sFSize.W;
        for (int i2 = n3; i2 <= n5; ++i2) {
            int n7 = n2 * sFSize.W;
            for (int i3 = n2; i3 <= n4; ++i3) {
                SFPoint sFPoint;
                fkb fkb2;
                if (sFRectangle.intersects(n7, n6, sFSize.W, sFSize.H) && (fkb2 = (fkb)this.cRc.get(sFPoint = new SFPoint(i3, i2))) == null) {
                    fkb2 = new fkb(this.fvt, n7, n6, sFSize, this.col, sFPoint, this.Scale);
                    this.c(fkb2);
                    fkb2.aGg();
                    this.cRc.put(sFPoint, fkb2);
                }
                n7 += sFSize.W;
            }
            n6 += sFSize.H;
        }
    }

    protected final void WJ() {
        for (eqi eqi2 : this.yk()) {
            if (!(eqi2 instanceof fkb)) continue;
            fkb fkb2 = (fkb)eqi2;
            SFColorRGBA sFColorRGBA = this.h(fkb2.gfT);
            if (sFColorRGBA == null) {
                sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
            }
            fkb2.b(sFColorRGBA);
        }
    }

    protected SFColorRGBA h(SFPoint sFPoint) {
        return null;
    }

    private SFSize WK() {
        SFSize sFSize = ((lzk)this.col.bz((int)0, (int)0)).ang;
        return new SFSize((int)((float)sFSize.W * this.Scale), (int)((float)sFSize.H * this.Scale));
    }

    protected final boolean WL() {
        return this.cRh;
    }

    private void d(boolean bl2) {
        this.cN().aHR.apU().a(bl2, this.cRe);
        this.cRb.gO().a(bl2, this.cRf);
    }

    static /* synthetic */ boolean a(bub bub2) {
        return bub2.Initialized;
    }

    static /* synthetic */ void b(bub bub2) {
        bub2.WA();
    }

    static /* synthetic */ void c(bub bub2) {
        bub2.WB();
    }
}

