// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class cow
extends cgf
implements cpc {
    private static final boolean qmk = false;
    private static final int qml = 16394;
    private static final int qmm = 16404;
    private static final int qmn = 16414;
    private SFAnimatedMeshObjectClient qmo = null;
    private cpt qmp = null;
    private int qmq = 0;
    private boolean qmr = false;
    private Map qms = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    private Map qmt = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    private cqd qmu = null;
    private boolean qmv = false;
    private SFGUID qmw = null;
    private SFGUID qmx = null;
    private boolean qmy = false;
    private SFGUID qmz = null;
    private SFGUID qna = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public cow() {
        this.setObjectType(109);
    }

    public final SFAnimatedMeshObjectClient gqj() {
        return this.qmo;
    }

    public final void aab(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        this.qmo = sFAnimatedMeshObjectClient;
    }

    @Override
    public final int getResourceType() {
        return this.qmq;
    }

    @Override
    public final void cleanUp() {
        this.MessageDelegator.aoi(this.qmp.getGUID());
        this.gql();
    }

    public final float bgo(int n) {
        switch (n) {
            case 352: {
                return 10.0f;
            }
            case 354: {
                return 10.0f;
            }
        }
        return 0.0f;
    }

    @Override
    public final void initialize() {
        assert (this.qmo != null);
        assert (this.qmq == 0);
        super.initialize();
        this.qmq = SFResourceConstants.aqe(this.qmo.gar());
        if (this.qmq <= 0) {
            return;
        }
        this.qmr = ResourceTree.adz(this.qmq, SFResourceConstants.ufd);
        if (this.qmr) {
            this.qmp = new cpy();
            this.qmp.setGUID(this.MessageDelegator.kbu());
        } else {
            this.qmp = new cpw();
            this.qmp.setGUID(this.MessageDelegator.kbu());
            asn asn2 = new asn();
            asn2.dhv = 1;
            asn2.Value = this.qmq;
            this.qmp.aad(asn2);
        }
        this.qmp.aaa(this);
        this.MessageDelegator.aaa(this.qmp);
        this.gqk();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20737: {
                this.aaa((gew)sFMessageBase);
                break;
            }
            case 20738: {
                this.aaa((gez)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 1: {
                this.aaa((mqd)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public final void any(boolean bl) {
    }

    private boolean bgp(int n) {
        assert (this.qmp != null);
        assert (!this.qmr);
        cpp cpp2 = new cpp(n);
        return this.qmp.gsp().containsKey(cpp2);
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            return null;
        }
        return njb2.fnn();
    }

    private void aaa(gew gew2) {
        if (gew2.afnn <= 0) {
            return;
        }
        if (gew2.ResourceType <= 0) {
            return;
        }
        if (this.qmr) {
            return;
        }
        switch (gew2.afnn) {
            case 1: {
                this.aaa(gew2.ResourceType, this.getLayerType(gew2.ResourceType));
                break;
            }
            case 2: {
                this.aab(gew2.ResourceType, this.getLayerType(gew2.ResourceType));
                break;
            }
            case 3: {
                this.aac(gew2.ResourceType, this.getLayerType(gew2.ResourceType));
                break;
            }
            case 4: {
                this.aad(gew2.ResourceType, this.getLayerType(gew2.ResourceType));
                break;
            }
            case 5: {
                this.bgq(gew2.ResourceType);
                break;
            }
            case 6: {
                this.bgr(gew2.ResourceType);
                break;
            }
            case 7: {
                this.bgs(gew2.ResourceType);
                break;
            }
            case 8: {
                this.bgt(gew2.ResourceType);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(gez gez2) {
        if (gez2.afnn <= 0) {
            return;
        }
        if (gez2.Color == null) {
            return;
        }
        if (this.qmr) {
            return;
        }
        switch (gez2.afnn) {
            case 1: {
                asi asi2 = new asi();
                asi2.dhv = 2;
                asi2.glo = gez2.Color;
                this.qmp.aad(asi2);
                break;
            }
            case 2: {
                asi asi3 = new asi();
                asi3.dhv = 3;
                asi3.glo = gez2.Color;
                this.qmp.aad(asi3);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(int n, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.adz(n, SFResourceConstants.uja)) {
            return;
        }
        cov cov2 = (cov)this.qms.get((Object)sFPaperdollConstants$LayerTypes);
        if (cov2 != null) {
            this.aab(cov2.ResourceType, sFPaperdollConstants$LayerTypes);
        }
        cov2 = new cov();
        cov2.GUID = this.MessageDelegator.kbu();
        cov2.ResourceType = n;
        cov2.qmf = this.bgp(n);
        this.qms.put(sFPaperdollConstants$LayerTypes, cov2);
        asy asy2 = new asy();
        asy2.dhv = 16394;
        asy2.goz = 1;
        asy2.gns = cov2.gqi();
        this.qmp.aad(asy2);
    }

    private void aab(int n, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.adz(n, SFResourceConstants.uja)) {
            return;
        }
        cov cov2 = (cov)this.qms.remove((Object)sFPaperdollConstants$LayerTypes);
        if (cov2 == null) {
            return;
        }
        asy asy2 = new asy();
        asy2.dhv = 16394;
        asy2.goz = 4;
        asy2.gns = cov2.gqi();
        this.qmp.aad(asy2);
    }

    private void aac(int n, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.adz(n, SFResourceConstants.ulw)) {
            return;
        }
        cpf cpf2 = (cpf)this.qmt.get((Object)sFPaperdollConstants$LayerTypes);
        if (cpf2 != null) {
            this.aad(cpf2.ResourceType, sFPaperdollConstants$LayerTypes);
        }
        cpf2 = new cpf();
        cpf2.ResourceType = n;
        cpf2.hdo = sFPaperdollConstants$LayerTypes;
        this.qmt.put(sFPaperdollConstants$LayerTypes, cpf2);
        atk atk2 = new atk();
        atk2.dhv = 16404;
        atk2.goz = 1;
        atk2.ResourceType = cpf2.ResourceType;
        this.qmp.aad(atk2);
    }

    private void aad(int n, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.adz(n, SFResourceConstants.ulw)) {
            return;
        }
        cpf cpf2 = (cpf)this.qmt.remove((Object)sFPaperdollConstants$LayerTypes);
        if (cpf2 == null) {
            return;
        }
        atk atk2 = new atk();
        atk2.dhv = 16404;
        atk2.goz = 4;
        atk2.ResourceType = cpf2.ResourceType;
        this.qmp.aad(atk2);
    }

    private void bgq(int n) {
        assert (n > 0);
        if (!ResourceTree.adz(n, SFResourceConstants.ugx)) {
            return;
        }
        if (this.qmu != null) {
            this.bgr(this.qmu.ResourceType);
        }
        this.qmu = new cqd();
        this.qmu.GUID = this.MessageDelegator.kbu();
        this.qmu.ResourceType = n;
        this.qmu.gph = true;
        atz atz2 = new atz();
        atz2.dhv = 16414;
        atz2.goz = 1;
        atz2.gpn = this.qmu.gun();
        this.qmp.aad(atz2);
    }

    private void bgr(int n) {
        assert (n > 0);
        if (!ResourceTree.adz(n, SFResourceConstants.ugx)) {
            return;
        }
        if (this.qmu == null) {
            return;
        }
        if (!this.qmu.gph) {
            this.bgs(this.qmu.ResourceType);
        }
        atz atz2 = new atz();
        atz2.dhv = 16414;
        atz2.goz = 4;
        atz2.gpn = this.qmu.gun();
        this.qmp.aad(atz2);
        this.qmu = null;
    }

    private void bgs(int n) {
        if (!ResourceTree.adz(n, SFResourceConstants.ugx)) {
            return;
        }
        if (this.qmu == null) {
            return;
        }
        if (this.qmu.ResourceType != n) {
            return;
        }
        if (this.qmu.gph) {
            return;
        }
        this.qmu.gph = true;
        atz atz2 = new atz();
        atz2.dhv = 16414;
        atz2.goz = 2056;
        atz2.gpn = this.qmu.gun();
        this.qmp.aad(atz2);
    }

    private void bgt(int n) {
        if (!ResourceTree.adz(n, SFResourceConstants.ugx)) {
            return;
        }
        if (this.qmu == null) {
            return;
        }
        if (this.qmu.ResourceType != n) {
            return;
        }
        if (!this.qmu.gph) {
            return;
        }
        this.qmu.gph = false;
        atz atz2 = new atz();
        atz2.dhv = 16414;
        atz2.goz = 4104;
        atz2.gpn = this.qmu.gun();
        this.qmp.aad(atz2);
    }

    private void gqk() {
        assert (this.Initialized);
        String string = SFDarkfallConstants.aba(this.qmq);
        String string2 = SFDarkfallConstants.abb(this.qmq);
        if (string == null || string2 == null) {
            return;
        }
        this.qmw = this.MessageDelegator.kbu();
        this.qmz = this.MessageDelegator.kbu();
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        mpd2.dua(64);
        mpd2.bnr(true);
        mpd2.bmk(string);
        mpd2.ahm(this.qmw);
        mpd2.amu(0);
        mpd2.blu(this.getGUID());
        mpd2.bmm("");
        mpd2.bml("");
        this.MessageDelegator.aaa(mpd2);
        mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        mpd2.dua(64);
        mpd2.bnr(true);
        mpd2.bmk(string2);
        mpd2.ahm(this.qmz);
        mpd2.amu(0);
        mpd2.blu(this.getGUID());
        mpd2.bmm("");
        mpd2.bml("");
        this.MessageDelegator.aaa(mpd2);
    }

    private void aaa(mqd mqd2) {
        if (mqd2.bsf().equals(this.qmw)) {
            if (mqd2.kph() != 0) {
                return;
            }
            Map map2 = afl.acb(this.qmo.getFileName());
            if (map2 == null) {
                return;
            }
            afk afk2 = (afk)map2.get("AttachPoint_Left Eye");
            if (afk2 == null) {
                return;
            }
            this.qmv = true;
            this.qmx = this.MessageDelegator.kbu();
            mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
            mlc2.csq(1);
            mlc2.blu(this.GUID);
            mlc2.avf(true);
            mlc2.bjk(false);
            mlc2.ayg(false);
            mlc2.axs(this.qmx);
            mlc2.bim(this.qmo.getGUID());
            mlc2.bin(this.qmw);
            mlc2.aev(false);
            mlc2.aby(afk2.amx());
            mlc2.abr(afk2.getRotation());
            mlc2.abq(afk2.amy());
            mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
            this.MessageDelegator.aaa(mlc2);
        } else if (mqd2.bsf().equals(this.qmz)) {
            if (mqd2.kph() != 0) {
                return;
            }
            Map map3 = afl.acb(this.qmo.getFileName());
            if (map3 == null) {
                return;
            }
            afk afk3 = (afk)map3.get("AttachPoint_Right Eye");
            if (afk3 == null) {
                return;
            }
            this.qmy = true;
            this.qna = this.MessageDelegator.kbu();
            mlc mlc3 = (mlc)this.MessageDelegator.aae(775);
            mlc3.csq(1);
            mlc3.blu(this.GUID);
            mlc3.avf(true);
            mlc3.bjk(false);
            mlc3.ayg(false);
            mlc3.axs(this.qna);
            mlc3.bim(this.qmo.getGUID());
            mlc3.bin(this.qmz);
            mlc3.aev(false);
            mlc3.aby(afk3.amx());
            mlc3.abr(afk3.getRotation());
            mlc3.abq(afk3.amy());
            mlc3.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
            this.MessageDelegator.aaa(mlc3);
        }
    }

    private void gql() {
        mfr mfr2;
        assert (this.Initialized);
        if (this.qmv) {
            mfr2 = (mjc)this.MessageDelegator.aae(1026);
            mfr2.blu(this.GUID);
            ((mjc)mfr2).cqn(mjc.aiuy);
            ((mjc)mfr2).eer = this.qmw;
            this.MessageDelegator.aaa(mfr2);
        }
        if (this.qmy) {
            mfr2 = (mjc)this.MessageDelegator.aae(1026);
            mfr2.blu(this.GUID);
            ((mjc)mfr2).cqn(mjc.aiuy);
            ((mjc)mfr2).eer = this.qmz;
            this.MessageDelegator.aaa(mfr2);
        }
        if (this.qmx != null) {
            mfr2 = (mlc)this.MessageDelegator.aae(775);
            mfr2.blu(this.GUID);
            ((mlc)mfr2).csq(2);
            ((mlk)mfr2).axs(this.qmx);
            mfr2.avf(true);
            this.MessageDelegator.aaa(mfr2);
        }
        if (this.qna != null) {
            mfr2 = (mlc)this.MessageDelegator.aae(775);
            mfr2.blu(this.GUID);
            ((mlc)mfr2).csq(2);
            ((mlk)mfr2).axs(this.qna);
            mfr2.avf(true);
            this.MessageDelegator.aaa(mfr2);
        }
        this.qmv = false;
        this.qmw = null;
        this.qmx = null;
        this.qmy = false;
        this.qmz = null;
        this.qna = null;
    }

    @Override
    public /* synthetic */ cjc gdz() {
        return this.gqj();
    }
}

