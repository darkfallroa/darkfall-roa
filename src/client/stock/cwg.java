// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwg
extends cwd
implements cgj {
    private SFGUID rzy;
    private bsm qxq = null;
    private cqp qxp = null;
    private static final float rzz = 3.0f;
    private ckg qvx = null;
    private SFVector3 saa = null;
    private boolean sab = false;
    private String sac = "";
    private double sad = 0.0;
    private double ryi = 0.0;
    protected Map sae = ner.rzk();
    protected Set saf = ner.rzl();
    protected int dpu = 0;

    public cwg() {
        this.qxq = new bsm(this);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.qvx != null) {
            this.qvx.doTick(this.MessageDelegator.fcs());
        }
    }

    protected void aaa(fzy fzy2) {
        assert (fzy2.mvx != null);
        if (fzy2.mvx == null) {
            nhv.aav(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + String.valueOf(fzy2.mvx));
            return;
        }
        if (SFResourceConstants.bto(this.getResourceType())) {
            assert (this.rzy != null);
            if (this.rzy == null) {
                nhv.aav(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest()  OwnerPlayerPSOGUID==" + String.valueOf(this.rzy));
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
        if (SFResourceConstants.btp(this.getResourceType())) {
            fzz fzz3 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz3);
            fzz3.agly = true;
            fzz3.odh = this.hkj().getGUID();
            fzz3.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz3);
            return;
        }
        if (this.saf.contains(fzy2.mvx)) {
            nhv.aav(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + String.valueOf(fzy2.mvx) + " has already a pending request");
            fzz fzz4 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz4);
            fzz4.agly = false;
            fzz4.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz4);
            return;
        }
        int n = this.getResourceType();
        if (fzy2.mvx.equals(this.rzy)) {
            fzz fzz5 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz5);
            fzz5.agly = true;
            fzz5.odh = this.hkj().getGUID();
            fzz5.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz5);
            return;
        }
        if (n == SFResourceConstants.umo) {
            gvy gvy2 = (gvy)this.MessageDelegator.aap(11109, this.getGUID(), this.rzy);
            gvy2.ajzd = fzy2.mvx;
            gvy2.stv = this.rzy;
            gvy2.ajze = 1;
            gvy2.nhn = this.dpu;
            this.MessageDelegator.abd(gvy2);
            this.saf.add(fzy2.mvx);
            this.sae.put(this.dpu, fzy2);
            ++this.dpu;
            return;
        }
        if (n == SFResourceConstants.ump) {
            gvy gvy3 = (gvy)this.MessageDelegator.aap(11109, this.getGUID(), this.rzy);
            gvy3.ajzd = fzy2.mvx;
            gvy3.stv = this.rzy;
            gvy3.ajze = 0;
            gvy3.nhn = this.dpu;
            this.MessageDelegator.abd(gvy3);
            this.saf.add(fzy2.mvx);
            this.sae.put(this.dpu, fzy2);
            ++this.dpu;
            return;
        }
        if (n == SFResourceConstants.umn) {
            if (!fzy2.mvx.equals(this.rzy)) {
                fzz fzz6 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
                this.MessageDelegator.aab(fzy2, fzz6);
                fzz6.agly = false;
                fzz6.aiqe = this.getResourceType();
                this.MessageDelegator.abd(fzz6);
            }
            return;
        }
    }

    protected void aaa(gvz gvz2) {
        if (!this.sae.containsKey(gvz2.hqo())) {
            nhv.aav(5, "SFLocalStorageStrongBox", "handlePartyCheckPlayerResponseMessage() There is no entry for message tag " + gvz2.hqo());
            assert (false);
            return;
        }
        boolean bl = gvz2.ajzf;
        fzy fzy2 = (fzy)this.sae.remove(gvz2.hqo());
        assert (fzy2 != null);
        boolean bl2 = this.saf.remove(fzy2.mvx);
        assert (bl2);
        if (this.hkj() == null) {
            nhv.aav(5, "SFLocalStorageStrongBox", "handleLocalStorageObjectAccessRequest() Bank has not been created.");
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
            this.MessageDelegator.abd(fzz3);
        } else {
            fzz fzz4 = (fzz)this.MessageDelegator.aap(25861, this.GUID, fzy2.aej());
            this.MessageDelegator.aab(fzy2, fzz4);
            fzz4.agly = false;
            fzz4.aiqe = this.getResourceType();
            this.MessageDelegator.abd(fzz4);
        }
    }

    public void hkp() {
        this.hkq();
        SFVector3 sFVector3 = this.gdz().gav();
        sFVector3.subtract(this.saa);
        this.gdz().ado(sFVector3);
        this.gdz().aag(this.gdz().gax());
        this.hkr();
        this.sab = true;
    }

    protected void hkq() {
        cjc cjc2 = this.gdz();
        if (cjc2 == null) {
            nhv.aav(5, "SFLocalStorageStrongBoxServer", "setupSpawnDelta() MO == NULL");
            this.saa = new SFVector3();
            return;
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            assert (false) : "no attach points for : " + this.gwa();
            nhv.aav(5, "SFLocalStorageStrongBoxServer", "setupSpawnDelta() AttMap == null");
            this.saa = new SFVector3();
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Spawn Delta");
        if (afk2 == null) {
            assert (false);
            nhv.aav(5, "SFLocalStorageStrongBoxServer", "setupSpawnDelta() SpawnPoint == null");
            this.saa = new SFVector3();
            return;
        }
        this.saa = new SFVector3(afk2.amy());
        this.saa.z = 0.0f;
        this.saa.x = 0.0f;
    }

    private void aaj(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (this.gdz().gbc() == null) {
            assert (false);
            return;
        }
        cjc cjc2 = this.gdz();
        this.qvx = new ckg();
        this.qvx.ams(true);
        this.qvx.amt(false);
        this.qvx.aad(cjc2);
        this.qvx.setMessageDelegator(this.MessageDelegator);
        this.qvx.aeh(3.0);
        this.qvx.adw(sFVector3);
        this.qvx.aan(this.gdz().gax());
        this.qvx.ady(sFVector32);
        this.qvx.aao(this.gdz().gax());
        this.qvx.setStartTime(this.MessageDelegator.fcs().TotalTime);
        this.qvx.initialize();
    }

    private void aak(SFVector3 sFVector3, SFVector3 sFVector32) {
        gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, this.gdz().gbc().getGUID(), this.gdz().gbc().getGUID());
        gdl2.StartPosition = sFVector3;
        gdl2.EndPosition = sFVector32;
        gdl2.aivs = this.gdz().gax();
        gdl2.aivt = this.gdz().gax();
        gdl2.Duration = 3.0;
        gdl2.StartTime = this.MessageDelegator.fcs().TotalTime;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.getGUID(), net.boyz);
        gxo2.akbu = (float)this.MessageDelegator.fcs().TotalTime + 3.0f;
        gxo2.aiwv = gdl2;
        this.MessageDelegator.abd(gxo2);
    }

    protected void hkr() {
        if (this.gdz().gbc() == null) {
            assert (false);
            return;
        }
        if (this.saa == null) {
            nhv.aav(5, "SFLocalStorageStrongBoxServer", "startAnimatingUp(): SpawnDelta == null");
            assert (false);
            return;
        }
        SFVector3 sFVector3 = this.gdz().gav();
        SFVector3 sFVector32 = this.gdz().gav();
        sFVector32.add(this.saa);
        this.aaj(sFVector3, sFVector32);
        this.aak(sFVector3, sFVector32);
    }

    public boolean gdx() {
        if (this.qvx == null) {
            return true;
        }
        return this.qvx.gdx();
    }

    protected void gdv() {
    }

    protected void aaa(SFPhysicalObject sFPhysicalObject, float f, SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        azw azw2 = new azw();
        azw2.aiu(this.MessageDelegator.kbu());
        azw2.abc(f);
        azw2.aou(1);
        azw2.aot(352);
        azw2.aow(0);
        azw2.aiv(this.getGUID());
        azw2.aox(sFPhysicalObject.getResourceType());
        azw2.aoy(SFSkillConstants.vym);
        azw2.aoz(bsb.mqq);
        azw2.apa(1);
        azw2.aaa(sFAttributeTypes$AttributeBlockingTypes);
        sFPhysicalObject.gvz().aaa((azx)azw2);
    }

    protected void aad(SFPhysicalObject sFPhysicalObject, boolean bl) {
        aga aga2 = (aga)sFPhysicalObject.gvx().acx(352);
        if (aga2 == null) {
            nhv.aav(5, "SFLocalStorageStrongBoxServer", "setInfiniteHealthBlocker(): No Health attribute");
            assert (false);
            return;
        }
        if (bl) {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    protected void fbp() {
        afm afm2 = this.gvx().acx(352);
        if (afm2 == null) {
            nhv.aav(5, "SFLocalStorageStrongBoxServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(afm2 instanceof afy)) {
            nhv.aav(5, "SFLocalStorageStrongBoxServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        afy afy2 = (afy)afm2;
        afy2.acd(true);
    }

    @Override
    public void aaf(afu afu2) {
        if (this.qxp != null && !this.qxp.aab(this, afu2)) {
            return;
        }
        if (afu2.getType() == 352) {
            bsc bsc2 = (bsc)this.qxq.exz();
            if (bsc2 != null) {
                this.qxq.aaa(5, bsc2);
            }
            if (this.qxp != null) {
                this.qxp.aad(this);
            }
        }
        super.aaf(afu2);
    }

    @Override
    public void aad(afu afu2, float f) {
        super.aad(afu2, f);
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        this.sac = this.gwo();
        if (this.sac == null) {
            this.sac = "";
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25860: {
                this.aaa((fzy)sFMessageBase);
                break;
            }
            case 11110: {
                this.aaa((gvz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void gxe() {
        this.gwm();
    }

    public SFGUID hks() {
        return this.rzy;
    }

    public void axn(SFGUID sFGUID) {
        this.rzy = sFGUID;
    }

    public void hkt() {
        this.qxp = null;
    }

    public void aad(cqp cqp2) {
        this.qxp = cqp2;
    }

    public bsm hku() {
        return this.qxq;
    }

    public final String hkv() {
        return this.sac;
    }

    public final void aoz(String string) {
        this.sac = string;
    }

    public final double hkw() {
        return this.sad;
    }

    public final void aet(double d) {
        this.sad = d;
    }

    public final double hkx() {
        return this.ryi;
    }

    public final void aeu(double d) {
        this.ryi = d;
    }

    public Set hky() {
        return this.saf;
    }

    public boolean dym() {
        return this.sab;
    }

    @Override
    public /* synthetic */ bsh gwl() {
        return this.hku();
    }
}

