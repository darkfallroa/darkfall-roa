// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorBindstoneLocation;
import spenefett.gamelogic.darkfall.charactercreator.SFStartingTownConfig;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ggu
extends gra
implements fal {
    private SFStartingTownConfig hku;
    private Integer hkv;
    private SFCharacterCreatorBindstoneLocation hkw;
    public static final int hkx = 9;
    private jyi esb;
    private kca giL = null;
    private att hky;
    private SFSize hkz = new SFSize(128, 128);
    private boolean Initialized;
    private final hcz hkA = new akn(this);
    private dck hkB;
    private static final ljj byf = new ljj(eab.eRk);
    private static final ljj fZu = new ljj(eab.eRp);

    public ggu(fna fna2, SFPoint sFPoint, SFStartingTownConfig sFStartingTownConfig, Integer n2) {
        super(fna2, "", sFPoint, new SFSize(cvh.ebo.ang.W, cvh.ebo.ang.H), ggu.b(sFStartingTownConfig));
        this.hku = sFStartingTownConfig;
        this.hkv = n2;
        if (this.hku == null) {
            assert (false) : "No config";
            this.hku = new SFStartingTownConfig(null, null);
        }
    }

    private static lty b(SFStartingTownConfig sFStartingTownConfig) {
        lzk lzk2 = new lzk(512, 512, sFStartingTownConfig.MapTexture);
        return new lty(lzk2, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    protected void A() {
        this.Initialized = true;
        super.A();
        SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation = (SFCharacterCreatorBindstoneLocation)this.hku.Bindstones.get(this.hkv);
        if (sFCharacterCreatorBindstoneLocation == null) {
            sFCharacterCreatorBindstoneLocation = (SFCharacterCreatorBindstoneLocation)this.hku.Bindstones.get(0);
        }
        this.hkw = sFCharacterCreatorBindstoneLocation;
        int n2 = this.fvt.iqK.getSize().W;
        int n3 = this.fvt.iqK.getSize().H;
        String string = "gui/character_creator/chr_cr_start_background_tiled.dds";
        Object object = new SFPoint(0, 0);
        Object object2 = new SFSize(n2, n3);
        Object object3 = new lzk(n2, n3, string);
        att att2 = new att(this.fvt, (String)null, (SFPoint)object, (SFSize)object2, (lzk)object3);
        this.OV().giY.c(att2);
        int n4 = 512;
        object = "gui/character_creator/chr_cr_start_heading_background.dds";
        object2 = new SFPoint((n2 - n4) / 2, 0);
        object3 = new lzk(n4, 128, (String)object);
        att2 = new att(this.fvt, (String)null, (SFPoint)object2, new SFSize(n4, 128), (lzk)object3);
        this.OV().giY.c(att2);
        object = new SFSize(n4, 50);
        object2 = new SFPoint((n2 - n4) / 2, 10);
        object3 = new dck(this.fvt, "", (SFPoint)object2, (SFSize)object, ((fna)this.fvt).giJ, "Choose starting town");
        this.OV().giY.c((eqi)object3);
        object = new SFSize(n4, 50);
        object2 = new SFPoint((n2 - n4) / 2, 47);
        this.hkB = new dck(this.fvt, "", (SFPoint)object2, (SFSize)object, ((fna)this.fvt).giK, "");
        this.OV().giY.c(this.hkB);
        if (this.hkw != null) {
            this.ks(this.hkw.getLocationName());
        } else {
            this.ks("none selected");
        }
        String string2 = sFCharacterCreatorBindstoneLocation.getTexture();
        object = new lzk(128, 128, string2);
        object2 = this.hku.Bindstones;
        this.hky = new att(this.fvt, (String)null, ((SFCharacterCreatorBindstoneLocation)object2.get(this.hkv)).getLocation(), new SFSize(128, 128), (lzk)object);
        this.hkw = (SFCharacterCreatorBindstoneLocation)object2.get(this.hkv);
        this.c(this.hky);
        this.hky.b(ggu.b((SFStartingTownConfig)this.hku).cOE);
    }

    public void bdV() {
        this.esb = ((fna)this.fvt).w(9, true);
        this.esb.a(this);
        this.OV().giY.c(this.esb);
    }

    private void ks(String string) {
        this.hkB.D(string);
    }

    private fna OT() {
        return (fna)this.fvt;
    }

    @Override
    protected void cI() {
        super.cI();
        this.bdX();
    }

    @Override
    protected void cJ() {
        this.bdW();
        super.cJ();
    }

    private void bdW() {
        List list = this.hku.Bindstones;
        SFPoint sFPoint = this.aFW();
        for (SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation : list) {
            SFPoint sFPoint2 = sFCharacterCreatorBindstoneLocation.getLocation();
            SFRectangle sFRectangle = new SFRectangle(sFPoint2, this.hkz);
            if (!sFRectangle.contains(sFPoint)) continue;
            lzk lzk2 = new lzk(128, 128, sFCharacterCreatorBindstoneLocation.getTexture());
            this.hky.b(lzk2);
            this.hky.x(sFPoint2);
            this.ks(sFCharacterCreatorBindstoneLocation.getLocationName());
            this.hkw = sFCharacterCreatorBindstoneLocation;
            break;
        }
    }

    private void bdX() {
        List list = this.hku.Bindstones;
        SFPoint sFPoint = this.aFW();
        for (SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation : list) {
            SFPoint sFPoint2 = sFCharacterCreatorBindstoneLocation.getLocation();
            SFRectangle sFRectangle = new SFRectangle(sFPoint2, this.hkz);
            if (!sFRectangle.contains(sFPoint)) continue;
            LinkedList<az> linkedList = new LinkedList<az>();
            linkedList.add(new az(this.bdY().kEC, sFCharacterCreatorBindstoneLocation.getLocationName()));
            this.fvt.a(null, linkedList);
            break;
        }
    }

    private kns bdY() {
        return (kns)this.fvt;
    }

    @Override
    public void ii(int n2) {
        if ((n2 & 0xFF) == 4) {
            this.giL = this.fvt.a(imk.iWL.h(), null, new ljj[]{byf, fZu}, null, byf, byf, this.hkA);
            return;
        }
        bdg bdg2 = (bdg)this.OT().fbb.fq.kyT.bR(14341);
        bdg2.he(n2);
        bdg2.hD(bvd.cZq);
        hcb hcb2 = new hcb();
        hcb2.h(dyd.eKG);
        hcb2.ai(this.hkw.getBindstoneName());
        bdg2.a(new hcb[]{hcb2});
        this.OT().fbb.fq.kyU.l(bdg2);
    }

    public void a(SFStartingTownConfig sFStartingTownConfig) {
        this.hku = sFStartingTownConfig;
    }

    protected final fna OV() {
        return (fna)this.fvt;
    }

    static /* synthetic */ boolean a(ggu ggu2) {
        return ggu2.Initialized;
    }

    static /* synthetic */ kca b(ggu ggu2) {
        return ggu2.giL;
    }

    static /* synthetic */ ljj bdZ() {
        return byf;
    }

    static /* synthetic */ fna c(ggu ggu2) {
        return ggu2.OT();
    }

    static /* synthetic */ SFCharacterCreatorBindstoneLocation d(ggu ggu2) {
        return ggu2.hkw;
    }

    static /* synthetic */ kca a(ggu ggu2, kca kca2) {
        ggu2.giL = kca2;
        return ggu2.giL;
    }
}

