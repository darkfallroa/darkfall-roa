// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwh
extends cwg {
    private SFVector3 sah = null;
    private nir sai = null;
    private SFGUID saj = null;
    private SFGUID sak = null;
    private SFGUID sal = null;
    private boolean sam = false;
    private SFGUID RelationGUID = null;
    private SFGUID san = null;
    private SFGUID sao = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.sam && this.gdz() != null && this.gdz().isReadyToRun()) {
            this.hkz();
            this.hlb();
            this.sam = true;
        }
    }

    private void hkz() {
        if (!this.gdz().isReadyToRun()) {
            assert (false);
            return;
        }
        if (this.hli() == null) {
            assert (false);
            return;
        }
        if (this.gdz().gau() == null) {
            assert (false);
            return;
        }
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.DeltaPos = this.hle();
        mlg2.DeltaRot = this.hlf();
        mlg2.qqb = this.hli();
        mlg2.qqc = this.gdz().gau();
        mlg2.afs = this.getGUID();
        mlg2.njs = true;
        mlg2.ajnu = true;
        mlg2.RelationGUID = this.hli();
        mlg2.blzl = 64;
        this.san = mlg2.getGUID();
        this.MessageDelegator.aaa(mlg2);
    }

    public void aai(nip nip2) {
        nir nir2 = nip2.shj();
        SFVector3 sFVector3 = nir2.akc(this.hle());
        sFVector3.add(nip2.shh());
        nir nir3 = new nir(this.hlf());
        nir3.aco(nir2);
        this.gdz().adp(sFVector3);
        this.gdz().aah(nir3);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 768: {
                if (sFResponseBase.qvs().equals(this.san)) {
                    mrb mrb2 = (mrb)sFResponseBase;
                    if (mrb2.kph() != 0) {
                        assert (false);
                        return;
                    }
                    this.RelationGUID = mrb2.gau();
                    this.hla();
                    break;
                }
                super.receiveResponse(sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void hla() {
        assert (this.sao == null);
        this.axu(this.MessageDelegator.kbu());
        gni gni2 = (gni)this.MessageDelegator.aap(775, this.getGUID(), net.boyy);
        gni2.bim(this.hlh());
        gni2.bin(this.gdz().getGUID());
        gni2.ayg(false);
        gni2.aex(true);
        gni2.amo(65);
        gni2.afd(true);
        gni2.RelationType = 1282;
        gni2.abu(this.hle());
        gni2.aac(this.hlf());
        gni2.axs(this.hll());
        this.MessageDelegator.abd(gni2);
    }

    private void hlb() {
        this.axo(this.gdz().getGUID());
    }

    private void axo(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, this.getClass().getName(), "stopPositionalUpdates(): MeshObjectGUID is null");
            return;
        }
        SFGUID sFGUID2 = net.acu(net.boyy, sFGUID.getNodeID());
        int[] nArray = new int[]{2, 3, 5};
        gsp gsp2 = (gsp)this.MessageDelegator.aap(21249, this.getGUID(), sFGUID2);
        gsp2.afnn = 2;
        gsp2.eer = sFGUID;
        gsp2.ajtr = nArray;
        this.MessageDelegator.abd(gsp2);
    }

    public void hlc() {
        if (this.gdz() == null) {
            nhv.aav(5, this.getClass().getName(), "removeServerPositionalRelation() MeshObject == NULL.");
            return;
        }
        if (!this.gdz().isReadyToRun()) {
            nhv.aav(5, this.getClass().getName(), "removeServerPositionalRelation() MeshObject is not ready to run.");
            return;
        }
        if (this.hlj() == null) {
            nhv.aav(5, this.getClass().getName(), "removeServerPositionalRelation() Relation GUID == NULL.");
            return;
        }
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.DeltaPos = this.hle();
        mlh2.DeltaRot = this.hlf();
        mlh2.qqb = this.hli();
        mlh2.qqc = this.gdz().gau();
        mlh2.afs = this.getGUID();
        mlh2.njs = false;
        mlh2.ajnu = false;
        mlh2.acom = false;
        mlh2.RelationGUID = this.hlj();
        mlh2.blzl = 1;
        this.MessageDelegator.aaa(mlh2);
        this.hld();
    }

    private void hld() {
        gnp gnp2 = (gnp)this.MessageDelegator.aap(770, this.getGUID(), net.boyy);
        gnp2.RelationType = 1282;
        gnp2.RelationGUID = this.hll();
        this.MessageDelegator.abd(gnp2);
        this.axu(null);
    }

    public SFVector3 hle() {
        return this.sah;
    }

    public void aer(SFVector3 sFVector3) {
        this.sah = sFVector3;
    }

    public nir hlf() {
        return this.sai;
    }

    public void aat(nir nir2) {
        this.sai = nir2;
    }

    public SFGUID hlg() {
        return this.saj;
    }

    public void axp(SFGUID sFGUID) {
        this.saj = sFGUID;
    }

    public SFGUID hlh() {
        return this.sak;
    }

    public void axq(SFGUID sFGUID) {
        this.sak = sFGUID;
    }

    public SFGUID hli() {
        return this.sal;
    }

    public void axr(SFGUID sFGUID) {
        this.sal = sFGUID;
    }

    public SFGUID hlj() {
        return this.RelationGUID;
    }

    public void axs(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public SFGUID hlk() {
        return this.san;
    }

    public void axt(SFGUID sFGUID) {
        this.san = sFGUID;
    }

    public SFGUID hll() {
        return this.sao;
    }

    public void axu(SFGUID sFGUID) {
        this.sao = sFGUID;
    }

    @Override
    protected void aaa(fzy fzy2) {
        assert (fzy2.mvx != null);
        if (fzy2.mvx == null) {
            nhv.aav(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + String.valueOf(fzy2.mvx));
            return;
        }
        if (SFResourceConstants.btu(this.getResourceType())) {
            assert (this.hks() != null);
            if (this.hks() == null) {
                nhv.aav(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest()  OwnerPlayerPSOGUID==" + String.valueOf(this.hks()));
                return;
            }
        }
        if (this.hkj() == null) {
            fzz fzz2 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz2);
            fzz2.agly = false;
            fzz2.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz2);
            return;
        }
        if (SFResourceConstants.btw(this.getResourceType()) || SFResourceConstants.btv(this.getResourceType())) {
            fzz fzz3 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz3);
            fzz3.agly = true;
            fzz3.odh = this.hkj().getGUID();
            fzz3.aiqe = this.getResourceType();
            fzz3.vqa = this.gwd();
            this.MessageDelegator.abd(fzz3);
            return;
        }
        if (fzy2.mvx.equals(this.hks())) {
            fzz fzz4 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz4);
            fzz4.agly = true;
            fzz4.odh = this.hkj().getGUID();
            fzz4.aiqe = this.getResourceType();
            fzz4.vqa = this.gwd();
            this.MessageDelegator.abd(fzz4);
            return;
        }
        int n = this.getResourceType();
        if (n == SFResourceConstants.ums) {
            if (!fzy2.mvx.equals(this.hks())) {
                fzz fzz5 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
                this.MessageDelegator.aab(fzy2, fzz5);
                fzz5.agly = false;
                fzz5.aiqe = this.getResourceType();
                this.MessageDelegator.abd(fzz5);
            }
            return;
        }
        if (this.saf.contains(fzy2.mvx)) {
            nhv.aav(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + String.valueOf(fzy2.mvx) + " has already a pending request");
            fzz fzz6 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz6);
            fzz6.agly = false;
            fzz6.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz6);
            return;
        }
        if (n == SFResourceConstants.umt) {
            gvy gvy2 = (gvy)this.MessageDelegator.aap(11109, this.getGUID(), this.hks());
            gvy2.ajzd = fzy2.mvx;
            gvy2.stv = this.hks();
            gvy2.ajze = 0;
            gvy2.nhn = this.dpu;
            this.MessageDelegator.abd(gvy2);
            this.saf.add(fzy2.mvx);
            this.sae.put(this.dpu, fzy2);
            ++this.dpu;
            return;
        }
    }

    @Override
    protected void aaa(gvz gvz2) {
        if (!this.sae.containsKey(gvz2.hqo())) {
            nhv.aav(5, "SFMovableLocalStorageObjectServer", "handlePartyCheckPlayerResponseMessage() There is no entry for message tag " + gvz2.hqo());
            assert (false);
            return;
        }
        boolean bl = gvz2.ajzf;
        fzy fzy2 = (fzy)this.sae.remove(gvz2.hqo());
        assert (fzy2 != null);
        boolean bl2 = this.saf.remove(fzy2.mvx);
        assert (bl2);
        if (this.hkj() == null) {
            nhv.aav(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() Bank has not been created.");
            fzz fzz2 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz2);
            fzz2.agly = false;
            fzz2.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz2);
            assert (false);
            return;
        }
        if (bl) {
            fzz fzz3 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz3);
            fzz3.agly = true;
            fzz3.odh = this.hkj().getGUID();
            fzz3.aiqe = this.getResourceType();
            fzz3.vqa = this.gwd();
            this.MessageDelegator.abd(fzz3);
        } else {
            fzz fzz4 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz4);
            fzz4.agly = false;
            fzz4.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz4);
        }
    }
}

