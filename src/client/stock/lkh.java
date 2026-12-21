// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public final class lkh
extends ljg {
    private static lkh bclb;
    private Map bclc = ner.rzt();
    private Map bcld = ner.rzt();
    private Map edr = ner.rzk();
    private Map bcjp = ner.rzk();

    public static final lkh qeb() {
        return bclb;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qec();
    }

    @Override
    public void cleanUp() {
        this.qed();
        super.cleanUp();
    }

    private final void qec() {
    }

    private final void qed() {
    }

    public final lki ben(String string) {
        String string2 = string.toLowerCase();
        lki lki2 = (lki)this.bcld.get(string2);
        if (lki2 != null) {
            return lki2;
        }
        SFGUID sFGUID = this.MessageDelegator.kbu();
        lki2 = new lki(sFGUID, string);
        this.bcld.put(string2, lki2);
        this.edr.put(sFGUID, lki2);
        mlx mlx2 = (mlx)this.MessageDelegator.aae(265);
        mlx2.afs = this.getGUID();
        mlx2.bmfv = 3;
        mlx2.TextureName = string2;
        mlx2.eer = sFGUID;
        this.bcjp.put(mlx2.GUID, mlx2);
        this.MessageDelegator.aaa(mlx2);
        return lki2;
    }

    public final lkg aaa(lkn lkn2) {
        lkg lkg2 = (lkg)this.bclc.get(lkn2);
        if (lkg2 != null) {
            return lkg2;
        }
        SFGUID sFGUID = this.MessageDelegator.kbu();
        lkg2 = new lkg(sFGUID, lkn2);
        this.bclc.put(lkn2, lkg2);
        this.edr.put(sFGUID, lkg2);
        mlo mlo2 = (mlo)this.MessageDelegator.aae(261);
        mlo2.afs = this.getGUID();
        mlo2.eer = sFGUID;
        mlo2.bmby = 1;
        mlo2.bmbz = lkn2.bclw;
        mlo2.pgt = 0;
        mlo2.pgs = lkn2.bclx;
        mlo2.pgr = lkn2.bcly;
        this.bcjp.put(mlo2.GUID, mlo2);
        this.MessageDelegator.aaa(mlo2);
        return lkg2;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 256: {
                this.aae((mqs)sFResponseBase);
                break;
            }
            case 257: {
                this.aaa((mqt)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private final void aae(mqs mqs2) {
        mlr mlr2 = (mlr)this.bcjp.remove(mqs2.agm);
        if (mlr2 == null) {
            nhv.aav(5, "SFGUIEngineResourceManager", "handle2DResponse(): No pending request with GUID " + String.valueOf(mqs2.agm) + " for response " + String.valueOf(mqs2));
            assert (false);
            return;
        }
        switch (mlr2.getRequestType()) {
            case 261: {
                this.aaf(mqs2);
                break;
            }
            default: {
                nhv.aav(5, "SFGUIEngineResourceManager", "handle2DResponse(): Don't know how to handle response to " + String.valueOf(mlr2));
                assert (false);
                return;
            }
        }
    }

    private final void aaf(mqs mqs2) {
        lkf lkf2 = (lkf)this.edr.get(mqs2.ple);
        if (lkf2 == null) {
            nhv.aav(5, "SFGUIEngineResourceManager", "handleFontResponse(): No resources with GUID " + String.valueOf(mqs2.ple) + " for response " + String.valueOf(mqs2));
            assert (false);
            return;
        }
        if (!(lkf2 instanceof lkg)) {
            nhv.aav(5, "SFGUIEngineResourceManager", "handleFontResponse(): Resource with GUID " + String.valueOf(mqs2.ple) + " is not a font. Response=" + String.valueOf(mqs2) + " Resource=" + String.valueOf(lkf2));
            assert (false);
            return;
        }
        lkg lkg2 = (lkg)lkf2;
        if (mqs2.agn != 0) {
            nhv.aav(5, "SFGUIEngineResourceManager", "handleFontResponse(): Font " + String.valueOf(lkg2) + " could not be created");
        }
    }

    private final void aaa(mqt mqt2) {
        mlr mlr2 = (mlr)this.bcjp.remove(mqt2.agm);
        if (mlr2 == null) {
            nhv.aav(5, "SFGUIEngineResourceManager", "handle2DTextureInfoResponse(): No pending request with GUID " + String.valueOf(mqt2.agm) + " for response " + String.valueOf(mqt2));
            assert (false);
            return;
        }
        lkf lkf2 = (lkf)this.edr.get(mlr2.eer);
        if (lkf2 == null) {
            nhv.aav(5, "SFGUIEngineResourceManager", "handle2DTextureInfoResponse(): No resources with GUID " + String.valueOf(mqt2.ple) + " for response " + String.valueOf(mqt2));
            assert (false);
            return;
        }
        if (!(lkf2 instanceof lki)) {
            nhv.aav(5, "SFGUIEngineResourceManager", "handle2DTextureInfoResponse(): Resource with GUID " + String.valueOf(mqt2.ple) + " is not a texture. Response=" + String.valueOf(mqt2) + " Resource=" + String.valueOf(lkf2));
            assert (false);
            return;
        }
        lki lki2 = (lki)lkf2;
        lki2.aab(mqt2);
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
    }
}

