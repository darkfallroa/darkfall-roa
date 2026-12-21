// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFFirstPersonViewManager;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class coi
extends cog {
    private static final boolean qld = false;
    private ctq[] qle = null;
    private boolean qlf = false;
    private cod qer = null;
    private cod qes = null;
    private float qft = 0.0f;
    private float qlg = 0.5f;
    private int qlh = 0;

    public coi(cuv cuv2) {
        super(cuv2);
        this.qjn = new cnv(this);
    }

    public final ctq[] gpt() {
        return this.qle;
    }

    public final void aaa(ctq[] ctqArray) {
        this.qle = ctqArray;
    }

    @Override
    public final cod gmk() {
        return this.qer;
    }

    public final void aad(cod cod2) {
        this.qer = cod2;
        this.qes = cod2;
    }

    public final void aal(int n, boolean bl) {
        if (this.qle == null || this.qle.length == 0) {
            return;
        }
        switch (n) {
            case 1: {
                if (this.qle[0] == null) break;
                this.qle[0].aoq(bl);
                break;
            }
            case 2: {
                if (this.qle[1] == null) break;
                this.qle[1].aoq(bl);
                break;
            }
            case 3: {
                if (this.qle.length <= 2 || this.qle[2] == null) break;
                this.qle[2].aoq(bl);
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public void gmy() {
        assert (!this.ano());
        float f = this.gow();
        if (this.qft == f) {
            return;
        }
        this.qft = f;
        boolean bl = this.qjj.goy().gof();
        this.qkz.haq().aac(this.qft, bl);
        if (this.qlf && this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].ajl(this.qft);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qle != null && this.qlf) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                this.MessageDelegator.aoi(this.qle[i].getGUID());
            }
        }
    }

    @Override
    public void aab(cnx cnx2) {
        super.aab(cnx2);
        if (this.qle != null) {
            ctq[] ctqArray = new ctq[this.qle.length];
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                ctqArray[i] = this.qle[i].hci();
            }
            ((coi)cnx2).aaa(ctqArray);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qjn.gmz()) {
            assert (this.qkz.gdz() != null);
            assert (this.qjn != null);
            this.qjn.gnf();
        }
        if (this.qle != null) {
            if (this.qlf) {
                int n = this.qle.length;
                for (int i = 0; i < n; ++i) {
                    if (!this.qle[i].hcm()) continue;
                    this.qle[i].doTick(sFGameTime);
                }
            } else if (this.qkz.hag() != null && this.qkz.hag().fgb() != null && this.qkz.gdz() != null) {
                this.qlf = true;
                int n = this.qle.length;
                for (int i = 0; i < n; ++i) {
                    this.qle[i].setGUID(this.MessageDelegator.kbu());
                    this.qle[i].aaa(this);
                    this.MessageDelegator.aaa(this.qle[i]);
                }
            }
        }
        this.gpx();
    }

    public SFFirstPersonViewManager gpu() {
        if (this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!(this.qle[i] instanceof SFFirstPersonViewManager)) continue;
                return (SFFirstPersonViewManager)this.qle[i];
            }
        }
        return null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qer = new cod();
    }

    public final void aab(afs afs2) {
        if (this.qlf && this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].aab(afs2);
            }
        }
    }

    public final void aac(afu afu2, float f) {
        if (this.qlf && this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].aac(afu2, f);
            }
        }
    }

    public final void aab(afx afx2, int n) {
        if (this.qlf && this.qle != null) {
            int n2 = this.qle.length;
            for (int i = 0; i < n2; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].aab(afx2, n);
            }
        }
    }

    public final void gpv() {
        if (this.qlf && this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].gpv();
            }
        }
    }

    public final void abs(SFGUID sFGUID, int n) {
        if (this.qlf && this.qle != null) {
            int n2 = this.qle.length;
            for (int i = 0; i < n2; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].abs(sFGUID, n);
            }
        }
    }

    @Override
    public final void etv() {
        super.etv();
        if (this.goy().goe() && !this.ano()) {
            cyp cyp2 = (cyp)this.qkz.hfm().dtp();
            cyp2.hsr().etv();
        }
    }

    public void gpw() {
        assert (!this.ano());
        assert (this.qjn != null);
        if (this.qjn.gmz()) {
            this.qjn.gng();
        }
    }

    public void ajb(float f) {
        assert (!this.ano());
        assert (this.qjn != null);
        this.qjn.ajb(f);
    }

    @Override
    public void aaa(cnw cnw2, boolean bl) {
        super.aaa(cnw2, bl);
        this.qkz.had().aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        if (this.goy().goe() && this.qer.gpm()) {
            this.bgj(0);
        }
    }

    @Override
    public final void aab(cod cod2) {
        assert (cod2 != null);
        if (this.goy().dpb()) {
            if (this.qer.qkj != this.qes.qkj && !this.qes.qkj) {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
            }
            return;
        }
        if (this.qer.equals(cod2)) {
            return;
        }
        this.qes = this.qer;
        this.qer = cod2;
        if (this.qes.qkl != this.qer.qkl) {
            switch (this.qer.qkl) {
                case 0: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                    break;
                }
                case 1: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_WADING);
                    break;
                }
                case 2: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_SWIMMING);
                    break;
                }
                case 3: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIVED);
                    break;
                }
                default: {
                    nhv.aav(5, "SFPlayerStateManagerClient", "notifyPhysicsStateChanged() Invalid watercontactstate provided: " + this.qer.qkl);
                    assert (false);
                    return;
                }
            }
        }
        boolean bl = this.qer.gpm();
        boolean bl2 = this.qes.gpm();
        if (bl2 != bl) {
            this.bgj(this.qer.qkm);
        }
        if (this.qer.qkh != this.qes.qkh) {
            if (this.qer.qkh) {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        if (this.qer.qki != this.qes.qki) {
            if (this.qer.qki) {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_CLIMBING);
            } else {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_CLIMBING);
            }
        }
        if (this.qer.qkj != this.qes.qkj && !this.qes.qkj) {
            this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
        }
    }

    public final void anw(boolean bl) {
        assert (this.qkz != null);
        if (this.qlf && this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].anw(bl);
            }
        }
    }

    @Override
    public void gmn() {
        super.gmn();
        this.qer = new cod();
    }

    public final void ajc(float f) {
        SFGUID sFGUID = this.qkz.hbf().itt();
        if (sFGUID == null) {
            return;
        }
        etb etb2 = (etb)this.MessageDelegator.aap(12822, this.GUID, sFGUID);
        etb2.gte = f;
        this.MessageDelegator.abd(etb2);
    }

    @Override
    public final void aad(boolean[] blArray) {
        assert (this.qjl != null);
        assert (blArray != null);
        super.aad(blArray);
        if (this.goy().goe() && !this.ano()) {
            cyp cyp2 = (cyp)this.qkz.hfm().dtp();
            cyp2.hsr().aad(blArray);
        }
    }

    @Override
    public final void aaa(dmd dmd2, float f) {
        assert (this.qkz != null);
        if (this.qlf && this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].aaa(dmd2, f);
            }
        }
    }

    @Override
    public final void aaa(dmd dmd2) {
        assert (this.qkz != null);
        if (this.qlf && this.qle != null) {
            int n = this.qle.length;
            for (int i = 0; i < n; ++i) {
                if (!this.qle[i].hcm()) continue;
                this.qle[i].aaa(dmd2);
            }
        }
    }

    private void gpx() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.qkz.gdz();
        if (sFAnimatedMeshObjectClient == null) {
            return;
        }
        if (!sFAnimatedMeshObjectClient.gcv()) {
            return;
        }
        if (this.qlh == this.MessageDelegator.fcs().getCurrentPhysicsStep()) {
            return;
        }
        this.qlh = this.MessageDelegator.fcs().getCurrentPhysicsStep();
        if (sFAnimatedMeshObjectClient.gcu() == this.qlg) {
            return;
        }
        this.qlg = sFAnimatedMeshObjectClient.gcu();
        if (((cuv)this.qkz).hal()) {
            this.ajc(this.qlg);
        }
    }

    @Override
    protected void aaa(coa coa2) {
        assert (this.qjn != null);
        if (!this.goy().fnf()) {
            return;
        }
        this.qjn.adc(coa2.qjs, coa2.qjt);
        this.aah(coa2.hdp, coa2.qjs, coa2.qjt);
    }

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_LIFEMODE_CHANGED: {
                chk chk2;
                super.aaa(sFObjectStateConstants$OperationTypes, coa2);
                if (coa2.qjs == 1 && (chk2 = ((cuv)this.qkz).har()).fwu() != null) {
                    chk2.fwx();
                }
                if (!this.qlf || this.qle == null) break;
                int n = this.qle.length;
                for (int i = 0; i < n; ++i) {
                    if (!this.qle[i].hcm()) continue;
                    this.qle[i].bij(coa2.qjt);
                }
                break;
            }
            case HANDLE_WATERCONTACTMODE_CHANGED: {
                this.aah(coa2.hdp, coa2.qjs, coa2.qjt);
                break;
            }
            case NOTIFY_BOBBERMANAGER: {
                if (!this.qlf || this.qle == null) break;
                this.aah(coa2);
                break;
            }
            default: {
                super.aaa(sFObjectStateConstants$OperationTypes, coa2);
            }
        }
    }

    @Override
    protected void aah(int n, String string, String string2) {
    }

    private void aah(coa coa2) {
        switch (coa2.hdp) {
            case 4: {
                int n = this.qle.length;
                for (int i = 0; i < n; ++i) {
                    if (!this.qle[i].hcm()) continue;
                    this.qle[i].bje(coa2.qjt);
                }
                break;
            }
            case 5: {
                int n = this.qle.length;
                for (int i = 0; i < n; ++i) {
                    if (!this.qle[i].hcm()) continue;
                    this.qle[i].bik(coa2.qjt);
                }
                break;
            }
            default: {
                return;
            }
        }
    }
}

