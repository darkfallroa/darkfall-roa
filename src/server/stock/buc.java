// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public final class buc
extends hog {
    private static buc cRj;
    private Map cRk = kvs.cgJ();
    private Map cRl = kvs.cgJ();
    private Map cRm = kvs.cgz();
    private Map cRn = kvs.cgz();

    public static final buc WM() {
        return cRj;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WN();
    }

    @Override
    public void cleanUp() {
        this.WO();
        super.cleanUp();
    }

    private final void WN() {
    }

    private final void WO() {
    }

    public final gta et(String string) {
        String string2 = string.toLowerCase();
        gta gta2 = (gta)this.cRl.get(string2);
        if (gta2 != null) {
            return gta2;
        }
        SFGUID sFGUID = this.MessageDelegator.DT();
        gta2 = new gta(sFGUID, string);
        this.cRl.put(string2, gta2);
        this.cRm.put(sFGUID, gta2);
        jog jog2 = (jog)this.MessageDelegator.ef(265);
        jog2.ada = this.getGUID();
        jog2.jMS = 3;
        jog2.TextureName = string2;
        jog2.bT = sFGUID;
        this.cRn.put(jog2.GUID, jog2);
        this.MessageDelegator.a(jog2);
        return gta2;
    }

    public final ma a(dqq dqq2) {
        ma ma2 = (ma)this.cRk.get(dqq2);
        if (ma2 != null) {
            return ma2;
        }
        SFGUID sFGUID = this.MessageDelegator.DT();
        ma2 = new ma(sFGUID, dqq2);
        this.cRk.put(dqq2, ma2);
        this.cRm.put(sFGUID, ma2);
        ieg ieg2 = (ieg)this.MessageDelegator.ef(261);
        ieg2.ada = this.getGUID();
        ieg2.bT = sFGUID;
        ieg2.iMN = 1;
        ieg2.iMO = dqq2.era;
        ieg2.dJA = 0;
        ieg2.dJz = dqq2.erb;
        ieg2.dJy = dqq2.erc;
        this.cRn.put(ieg2.GUID, ieg2);
        this.MessageDelegator.a(ieg2);
        return ma2;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 256: {
                this.a((ny)sFResponseBase);
                break;
            }
            case 257: {
                this.a((imi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private final void a(ny ny2) {
        cld cld2 = (cld)this.cRn.remove(ny2.pt);
        if (cld2 == null) {
            dkh.c(5, "SFGUIEngineResourceManager", "handle2DResponse(): No pending request with GUID " + ny2.pt + " for response " + ny2);
            assert (false);
            return;
        }
        switch (cld2.getRequestType()) {
            case 261: {
                this.b(ny2);
                break;
            }
            default: {
                dkh.c(5, "SFGUIEngineResourceManager", "handle2DResponse(): Don't know how to handle response to " + cld2);
                assert (false);
                return;
            }
        }
    }

    private final void b(ny ny2) {
        iqk iqk2 = (iqk)this.cRm.get(ny2.ckF);
        if (iqk2 == null) {
            dkh.c(5, "SFGUIEngineResourceManager", "handleFontResponse(): No resources with GUID " + ny2.ckF + " for response " + ny2);
            assert (false);
            return;
        }
        if (!(iqk2 instanceof ma)) {
            dkh.c(5, "SFGUIEngineResourceManager", "handleFontResponse(): Resource with GUID " + ny2.ckF + " is not a font. Response=" + ny2 + " Resource=" + iqk2);
            assert (false);
            return;
        }
        ma ma2 = (ma)iqk2;
        if (ny2.cW != 0) {
            dkh.c(5, "SFGUIEngineResourceManager", "handleFontResponse(): Font " + ma2 + " could not be created");
        }
    }

    private final void a(imi imi2) {
        cld cld2 = (cld)this.cRn.remove(imi2.pt);
        if (cld2 == null) {
            dkh.c(5, "SFGUIEngineResourceManager", "handle2DTextureInfoResponse(): No pending request with GUID " + imi2.pt + " for response " + imi2);
            assert (false);
            return;
        }
        iqk iqk2 = (iqk)this.cRm.get(cld2.bT);
        if (iqk2 == null) {
            dkh.c(5, "SFGUIEngineResourceManager", "handle2DTextureInfoResponse(): No resources with GUID " + imi2.ckF + " for response " + imi2);
            assert (false);
            return;
        }
        if (!(iqk2 instanceof gta)) {
            dkh.c(5, "SFGUIEngineResourceManager", "handle2DTextureInfoResponse(): Resource with GUID " + imi2.ckF + " is not a texture. Response=" + imi2 + " Resource=" + iqk2);
            assert (false);
            return;
        }
        gta gta2 = (gta)iqk2;
        gta2.b(imi2);
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
    }
}

