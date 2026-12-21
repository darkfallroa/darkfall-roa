// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class byk
extends kxg {
    private dpt dpf;
    private fmx dpg;
    private lwp dph;
    private ajh dpi;
    private String dpj;
    private SFGUID dpk;
    private static cfc dpl = null;
    private jdr dpm = null;
    private boolean dpn = false;
    private boolean dpo = false;
    private int cmP = 1;
    private Map Us = kvs.cgz();

    public byk() {
        if (dpl == null) {
            adb adb2 = new adb();
            dpl = adb2.bB("houseupgradedefinitions.xml");
            assert (dpl != null);
        }
    }

    public void a(dpt dpt2) {
        this.dpf = dpt2;
        assert (this.dph != null);
        assert (this.dpi != null);
        this.dpj = this.dpf.Zv();
        this.dph.c(dpt2.asz());
        this.dpi.u(dpt2.asA());
    }

    public void a(jdr jdr2) {
        assert (this.Zw() != null);
        jdr2.jR = this.Zw();
        jdr2.FileName = this.dpf.asB();
        this.dph.a(jdr2);
        this.dpi.a(jdr2);
    }

    public void b(jdr jdr2) {
        this.dpm = jdr2;
    }

    public int xv() {
        return this.dpi.xv();
    }

    public int xx() {
        return this.dpi.xx();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dph = new lwp(this);
        this.dpi = new ajh(this);
        this.dph.setGUID(this.MessageDelegator.DT());
        this.dpi.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.dph);
        this.MessageDelegator.a(this.dpi);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.dph != null) {
            this.MessageDelegator.bv(this.dph.getGUID());
            this.dph = null;
        }
        if (this.dpi != null) {
            this.MessageDelegator.bv(this.dpi.getGUID());
            this.dpi = null;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.dpm != null) {
            if (!this.dpn && this.dph.bSv()) {
                this.dpn = true;
                this.dph.b(this.dpm);
            }
            if (!this.dpo && this.dpi.xt()) {
                this.dpo = true;
                this.dpi.b(this.dpm);
            }
            if (this.dpo && this.dpn) {
                this.dpm = null;
            }
        }
    }

    public final fmx Zu() {
        return this.dpg;
    }

    public final void a(fmx fmx2) {
        this.dpg = fmx2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7193: {
                this.b((gpq)sFMessageBase);
                break;
            }
            case 7192: {
                this.b((inv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final String Zv() {
        return this.dpj;
    }

    public final void eN(String string) {
        this.dpj = string;
    }

    public final SFGUID Zw() {
        return this.dpk;
    }

    public final void dV(SFGUID sFGUID) {
        this.dpk = sFGUID;
    }

    protected static final cfc Zx() {
        return dpl;
    }

    protected static final void a(cfc cfc2) {
        dpl = cfc2;
    }

    private final void b(gpq gpq2) {
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.a(SFPersistenceStorableCategory.PLAYER_VILLAGE);
        ab2.aG = this.Zw().getObjectSpaceGUID();
        ab2.Sequence = 0;
        lfa lfa2 = new lfa();
        lfa2.jR = this.Zw();
        lfa2.kWA = new jdr();
        this.a(lfa2.kWA);
        ab2.aH = lfa2;
        ab2.bu = this.cmP;
        this.Us.put(this.cmP, gpq2);
        this.MessageDelegator.d(ab2);
    }

    private final void b(inv inv2) {
        gpq gpq2 = (gpq)this.Us.remove(inv2.bu);
        if (gpq2 == null) {
            dkh.c(5, "SFPlayerVillageServer", "handlePersistenceManagerStoreObjectResponse: Couldn't find save request for tag " + inv2.bu);
            assert (false);
            return;
        }
        kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.getGUID(), gpq2.cC());
        kzv2.bu = gpq2.bu;
        kzv2.fm = inv2.fm;
        this.MessageDelegator.d(kzv2);
    }
}

