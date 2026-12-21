// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class asc
extends aqs
implements cgj {
    private static final float gkr = 2.0f;
    public static final int gks = 1;
    public static final int gkt = 2;
    protected boolean gku = false;
    private SFVector3 esl = null;
    private SFGUID gkv = null;
    private int gkw = -1;
    private SFVector3 gkx = null;
    private nir gky = null;
    private String gkz = null;
    private int gla = -1;
    private boolean glb = false;
    private boolean glc = false;
    private List gld = ner.rzj();
    private Map gle = ner.rzk();

    public asc(aiq aiq2) {
        super(aiq2);
    }

    public boolean bzg() {
        return this.gkv != null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 29186: {
                this.aaa((gkt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            case 4867: {
                this.aaa((mrr)sFResponseBase);
                break;
            }
            case 4865: {
                this.aaa((mrk)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.gle.isEmpty()) {
            Iterator iterator = this.gle.values().iterator();
            while (iterator.hasNext()) {
                ckg ckg2 = (ckg)iterator.next();
                ckg2.doTick(sFGameTime);
                if (!ckg2.gdx()) continue;
                iterator.remove();
            }
        }
    }

    public void aaa(SFVector3 sFVector3, nir nir2, int n) {
        if (this.fxz.bas()) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_OWN_HOUSE, new nlg[]{null});
            return;
        }
        if (this.bzg()) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_ALREADY_OWN);
            return;
        }
        if (this.gku) {
            return;
        }
        String string = SFGamelogicInfo.sby().dww(n).replace(" item", "");
        this.gla = SFResourceConstants.vdb;
        this.gkw = n;
        this.gku = true;
        this.aad(sFVector3, nir2);
    }

    private void aad(SFVector3 sFVector3, nir nir2) {
        this.esl = sFVector3;
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector33 = nir.aaa(nir2, sFVector32);
        sFVector33.normalize();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector33);
        mhp2.setLength(20.0f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (this.esl == null) {
            this.gku = false;
            return;
        }
        if (mrn2.ResourceTypes == null) {
            this.gku = false;
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_VENDOR_NOT_TERRAIN);
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            this.gku = false;
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_VENDOR_NOT_TERRAIN);
            return;
        }
        float f = Float.MAX_VALUE;
        int n = -1;
        if (this.fxz.axi() == null) {
            return;
        }
        if (this.fxz.axi().gdz() == null) {
            return;
        }
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.ajev[i].equals(this.fxz.axi().gdz().gau()) || !(mrn2.bldl[i] < f)) continue;
            f = mrn2.bldl[i];
            n = i;
        }
        if (n < 0 || mrn2.ResourceTypes[n] != SFResourceConstants.ulk) {
            this.gku = false;
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_VENDOR_NOT_TERRAIN);
            return;
        }
        this.abp(mrn2.aghs[n]);
    }

    private void abp(SFVector3 sFVector3) {
        if (this.fxz.axi() == null) {
            return;
        }
        if (this.fxz.axi().gdz() == null) {
            return;
        }
        nir nir2 = new nir(this.fxz.axi().gdz().gax());
        SFVector3 sFVector32 = nir2.akc(new SFVector3(0.0f, 1.0f, 0.0f));
        SFVector3 sFVector33 = nir2.akc(new SFVector3(0.0f, 0.0f, 1.0f));
        this.gkx = sFVector3;
        this.gky = nir2;
        SFGUID[] sFGUIDArray = new SFGUID[]{this.fxz.axi().gdz().gau()};
        for (int i = 0; i < 3; ++i) {
            mhl mhl2 = (mhl)this.MessageDelegator.aae(2821);
            mhl2.afs = this.GUID;
            mhl2.bkrc = new SFVector3(sFVector3.x, sFVector3.y + 0.5f * (float)i, sFVector3.z);
            mhl2.xnc = sFVector32;
            mhl2.bkrd = sFVector33;
            mhl2.xll = 10.0f;
            mhl2.bkre = 20;
            mhl2.xlk = nhd.axz(360.0f);
            mhl2.bkrg = sFGUIDArray;
            this.gld.add(mhl2);
        }
        this.glb = true;
        if (this.gld != null && !this.gld.isEmpty()) {
            this.MessageDelegator.aaa((mfr)this.gld.remove(0));
        }
    }

    private void aaa(mrk mrk2) {
        SFGUID[] sFGUIDArray = mrk2.ajev;
        SFGUID[] sFGUIDArray2 = mrk2.bncs;
        int[] nArray = mrk2.ResourceTypes;
        SFVector3[] sFVector3Array = mrk2.aghs;
        int[] nArray2 = mrk2.bnct;
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            assert (sFGUIDArray2 != null);
            assert (nArray != null);
            assert (sFGUIDArray.length == sFGUIDArray2.length);
            assert (sFGUIDArray.length == nArray.length);
            assert (sFGUIDArray.length == sFVector3Array.length);
            assert (sFGUIDArray.length == nArray2.length);
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                if (nArray[i] == SFResourceConstants.ulk) continue;
                this.gku = false;
                this.gld.clear();
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_VENDOR_TOO_CLOSE);
                return;
            }
        }
        if (this.gkx == null || this.gky == null) {
            this.gku = false;
            return;
        }
        if (this.gld != null && !this.gld.isEmpty()) {
            this.MessageDelegator.aaa((mfr)this.gld.remove(0));
            return;
        }
        this.glb = false;
        this.bzh();
    }

    private void aaa(mrr mrr2) {
        SFGUID[] sFGUIDArray = mrr2.ajev;
        SFGUID[] sFGUIDArray2 = mrr2.bncs;
        int[] nArray = mrr2.ResourceTypes;
        SFVector3[] sFVector3Array = mrr2.aghs;
        int[] nArray2 = mrr2.bnct;
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            assert (sFGUIDArray2 != null);
            assert (nArray != null);
            assert (sFGUIDArray.length == sFGUIDArray2.length);
            assert (sFGUIDArray.length == nArray.length);
            assert (sFGUIDArray.length == sFVector3Array.length);
            assert (sFGUIDArray.length == nArray2.length);
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                if (nArray[i] == SFResourceConstants.ulk) continue;
                this.gku = false;
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_VENDOR_TOO_CLOSE);
                return;
            }
        }
        if (this.gkx == null || this.gky == null) {
            this.gku = false;
            return;
        }
        this.glc = false;
        this.bzh();
    }

    private void bzh() {
        if (this.glb) {
            return;
        }
        if (!this.gku) {
            return;
        }
        this.gku = false;
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.GUID, this.fxz.getGUID());
        fwz2.acom = true;
        fwz2.nhn = this.gkw;
        fwz2.ResourceType = this.gkw;
        fwz2.gjm = 1;
        this.fxz.receiveMessage(fwz2);
    }

    private void aaa(fxa fxa2) {
        assert (this.gky != null);
        assert (this.gkx != null);
        assert (this.gla > 0);
        this.gku = false;
        if (!fxa2.aikt) {
            return;
        }
        gks gks2 = (gks)this.MessageDelegator.aap(29185, this.GUID, net.bpac);
        gks2.Position = this.gkx;
        gks2.Rotation = this.gky;
        gks2.ResourceType = this.gla;
        gks2.gct = this.fxz.awb() + "'s Vendor Cart";
        gks2.afsg = true;
        gks2.nhn = 1;
        this.MessageDelegator.abd(gks2);
    }

    private void aaa(gkt gkt2) {
        if (gkt2.ajgj == null) {
            return;
        }
        cwk cwk2 = gkt2.ajgj;
        SFVector3 sFVector3 = new SFVector3(0.0f, 2.5f, 0.0f);
        SFVector3 sFVector32 = cwk2.gdz().gav();
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector32.subtract(sFVector3);
        gkt2.ajgj.gdz().ado(sFVector32);
        SFVector3 sFVector34 = sFVector32;
        SFVector3 sFVector35 = sFVector33;
        nir nir2 = cwk2.gdz().gax();
        ckg ckg2 = new ckg();
        ckg2.ams(true);
        ckg2.amt(false);
        ckg2.aad(cwk2.gdz());
        ckg2.setMessageDelegator(this.MessageDelegator);
        ckg2.aeh(2.0);
        ckg2.adw(sFVector34);
        ckg2.aan(nir2);
        ckg2.ady(sFVector35);
        ckg2.aao(nir2);
        ckg2.setStartTime(this.MessageDelegator.fcs().TotalTime);
        ckg2.initialize();
        this.gle.put(cwk2, ckg2);
        gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, cwk2.getGUID(), cwk2.getGUID());
        gdl2.StartPosition = sFVector34;
        gdl2.EndPosition = sFVector35;
        gdl2.aivs = nir2;
        gdl2.aivt = nir2;
        gdl2.Duration = 2.0;
        gdl2.StartTime = this.MessageDelegator.fcs().TotalTime;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.GUID, net.boyz);
        gxo2.akbu = (float)this.MessageDelegator.fcs().TotalTime + 3.0f;
        gxo2.aiwv = gdl2;
        this.MessageDelegator.abd(gxo2);
    }

    private SFVector3 aaa(cwk cwk2) {
        cjc cjc2 = cwk2.gdz();
        if (cjc2 == null) {
            return new SFVector3();
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            return new SFVector3();
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Spawn Delta");
        if (afk2 == null) {
            return new SFVector3();
        }
        SFVector3 sFVector3 = new SFVector3(afk2.amy());
        sFVector3.z = 0.0f;
        sFVector3.x = 0.0f;
        return sFVector3;
    }
}

