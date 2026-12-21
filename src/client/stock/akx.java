// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFOpusVoiceNative;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class akx
extends cgf {
    private static final long epd = 2000L;
    private static final long epe = 250L;
    private static final long epf = 50L;
    private static final int epg = 64;
    private static final long eph = 5000L;
    private long epi;
    private long epj;
    private long epk;
    private final HashMap epl = new HashMap();
    private final HashMap epm = new HashMap();
    private final Object epn = new Object();

    public akx() {
        aku.bgw().aaa(this);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33794: {
                this.aaa((hfe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hfe hfe2) {
        SFGUID sFGUID = hfe2.akmn;
        if (sFGUID == null) {
            return;
        }
        if (hfe2.akmo == null || hfe2.akmo.length == 0) {
            this.aai(sFGUID, hfe2.era);
            return;
        }
        this.aaa(sFGUID, hfe2.era, hfe2.Sequence, hfe2.jeu & 0xFF, hfe2.akmo, hfe2.akmo.length, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aai(SFGUID sFGUID, String string) {
        boolean bl;
        if (string == null || string.length() == 0) {
            return;
        }
        if (this.afs(sFGUID) || this.afr(sFGUID)) {
            return;
        }
        Object object = this.epn;
        synchronized (object) {
            aky aky2 = (aky)this.epl.get(sFGUID);
            if (aky2 == null) {
                aky2 = new aky();
                this.aaa(sFGUID, aky2);
            }
            bl = aky2.DisplayName == null || aky2.DisplayName.length() == 0 || !string.equals(aky2.DisplayName);
            aky2.DisplayName = string;
            aky2.epp = System.currentTimeMillis();
        }
        alb.bib().aak(sFGUID, string);
        if (bl) {
            nhv.aav(3, "SFVoiceClient", "handleSpeakerIdentityPush() registered speaker=" + String.valueOf(sFGUID) + " name=\"" + string + "\"");
        }
    }

    void aaa(SFGUID sFGUID, int n, int n2, byte[] byArray, int n3) {
        boolean bl = aku.bgw().bhk();
        this.aaa(sFGUID, null, n, n2, byArray, n3, bl);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaa(SFGUID sFGUID, String string, int n, int n2, byte[] byArray, int n3, boolean bl) {
        SFVector3 sFVector3;
        String string2;
        if (this.afs(sFGUID)) {
            this.adr("handleVoiceFrame() dropping invalid speaker frame from " + String.valueOf(sFGUID));
            return;
        }
        if (this.afr(sFGUID)) {
            this.adr("handleVoiceFrame() dropping local speaker frame from " + String.valueOf(sFGUID));
            return;
        }
        alb.bib().aab(sFGUID, null, n3);
        if (aku.bgw().bha()) {
            return;
        }
        if (aku.bgw().bsy(sFGUID)) {
            return;
        }
        alb alb2 = alb.bib();
        Object object = this.epn;
        synchronized (object) {
            aky aky2 = this.afu(sFGUID);
            if (aky2 == null) {
                aky2 = this.aft(sFGUID);
                this.aaa(sFGUID, aky2);
            }
            if (string != null && string.length() > 0) {
                aky2.DisplayName = string;
            }
            string2 = aky2.DisplayName;
            sFVector3 = aky2.Position;
        }
        alb2.aab(sFGUID, string2, n3);
        ++this.epi;
        if (byArray != null && n3 > 0) {
            if (sFVector3 != null) {
                SFOpusVoiceNative.setSpeakerPosition(sFGUID.getGUID(), sFVector3.x, sFVector3.y, sFVector3.z);
            }
            if (!bl) {
                SFOpusVoiceNative.enqueueFrame(sFGUID.getGUID(), n, n2, byArray, n3);
            }
        }
    }

    public long bhv() {
        return this.epi;
    }

    private aky aft(SFGUID sFGUID) {
        Object object;
        aky aky2 = new aky();
        if (sFGUID == null || this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            this.adq("resolveSpeakerPosition() missing client context for speaker=" + String.valueOf(sFGUID));
            this.aaa(sFGUID, "missing client context", null, null);
            return aky2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        aky2.DisplayName = this.aaa(sFGUID, stringBuilder);
        SFObjectSpaceManager sFObjectSpaceManager = this.MessageDelegator.kbw().kbs();
        if (sFObjectSpaceManager == null) {
            this.adq("resolveSpeakerPosition() missing objectspace manager for speaker=" + String.valueOf(sFGUID));
            if (aky2.DisplayName == null || aky2.DisplayName.length() == 0) {
                this.aaa(sFGUID, "missing OSM", stringBuilder, null);
            }
            return aky2;
        }
        SFGUID sFGUID2 = new SFGUID(net.boqm, sFGUID.getObjectSpaceGUID(), 0);
        dxg dxg2 = sFObjectSpaceManager.beo(sFGUID2);
        if (dxg2 != null && (object = this.aaa(dxg2, sFGUID)) != null) {
            if (aky2.DisplayName != null && aky2.DisplayName.length() > 0) {
                ((aky)object).DisplayName = aky2.DisplayName;
            }
            if (((aky)object).DisplayName == null || ((aky)object).DisplayName.length() == 0) {
                this.aaa(sFGUID, "matched local OS, name still null", stringBuilder, "PO=" + String.valueOf(((aky)object).epo == null ? "null" : ((aky)object).epo.getGUID()));
            }
            return object;
        }
        for (Object e : sFObjectSpaceManager.aby().entrySet()) {
            aky aky3;
            dxg dxg3;
            Map.Entry entry = (Map.Entry)e;
            if (!(entry.getValue() instanceof dxg) || (dxg3 = (dxg)entry.getValue()) == dxg2 || (aky3 = this.aaa(dxg3, sFGUID)) == null) continue;
            if (aky2.DisplayName != null && aky2.DisplayName.length() > 0) {
                aky3.DisplayName = aky2.DisplayName;
            }
            if (aky3.DisplayName == null || aky3.DisplayName.length() == 0) {
                this.aaa(sFGUID, "matched remote OS, name still null", stringBuilder, "PO=" + String.valueOf(aky3.epo == null ? "null" : aky3.epo.getGUID()));
            }
            return aky3;
        }
        this.adq("resolveSpeakerPosition() no matching positioned mesh in loaded objectspaces for speaker=" + String.valueOf(sFGUID));
        if (aky2.DisplayName == null || aky2.DisplayName.length() == 0) {
            this.aaa(sFGUID, "no matching PO in any OS", stringBuilder, null);
        }
        return aky2;
    }

    private String aaa(SFGUID sFGUID, StringBuilder stringBuilder) {
        if (this.MessageDelegator == null) {
            if (stringBuilder != null) {
                stringBuilder.append("MessageDelegator=null");
            }
            return null;
        }
        try {
            SFObject sFObject = null;
            if (this.MessageDelegator.kbw() != null && this.MessageDelegator.kbw().kbs() != null) {
                sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpbm);
            }
            if (sFObject == null) {
                sFObject = this.MessageDelegator.aad(net.bpbm);
            }
            if (sFObject == null) {
                if (stringBuilder != null) {
                    stringBuilder.append("TCM unresolved (got null) componentGUID=").append(net.bpbm);
                }
                return null;
            }
            if (!(sFObject instanceof cht)) {
                if (stringBuilder != null) {
                    stringBuilder.append("TCM wrong type=").append(sFObject.getClass().getName());
                }
                return null;
            }
            cht cht2 = (cht)sFObject;
            chs chs2 = cht2.avb(sFGUID);
            if (chs2 == null) {
                if (stringBuilder != null) {
                    stringBuilder.append("TC missing for OSID=").append(sFGUID.getObjectSpaceGUID()).append(" tcmSize=").append(cht2.size());
                }
                return null;
            }
            String string = this.aah(chs2.FirstName, chs2.LastName);
            if (string == null && stringBuilder != null) {
                stringBuilder.append("TC found but FirstName=").append(akx.adp(chs2.FirstName)).append(" LastName=").append(akx.adp(chs2.LastName));
            }
            return string;
        }
        catch (Throwable throwable) {
            if (stringBuilder != null) {
                stringBuilder.append("TC lookup threw ").append(throwable.getClass().getSimpleName()).append(": ").append(throwable.getMessage());
            }
            return null;
        }
    }

    private static String adp(String string) {
        if (string == null) {
            return "null";
        }
        return "\"" + string + "\"";
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaa(SFGUID sFGUID, String string, StringBuilder stringBuilder, String string2) {
        if (sFGUID == null) {
            return;
        }
        long l = System.currentTimeMillis();
        Object object = this.epn;
        synchronized (object) {
            Long l2 = (Long)this.epm.get(sFGUID);
            if (l2 != null && l - l2 < 5000L) {
                return;
            }
            this.epm.put(sFGUID, l);
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("resolveSpeakerName() FAILED speaker=").append(sFGUID);
        ((StringBuilder)object).append(" stage=").append(string);
        if (stringBuilder != null && stringBuilder.length() > 0) {
            ((StringBuilder)object).append(" tc=[").append((CharSequence)stringBuilder).append("]");
        }
        if (string2 != null && string2.length() > 0) {
            ((StringBuilder)object).append(" ").append(string2);
        }
        nhv.aav(3, "SFVoiceClient", ((StringBuilder)object).toString());
    }

    private aky aaa(dxg dxg2, SFGUID sFGUID) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        aky aky2 = null;
        for (Object e : dxg2.kbr()) {
            if (!(e instanceof SFPhysicalObject)) continue;
            ++n;
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)e;
            if (sFPhysicalObject.gdz() == null) continue;
            ++n2;
            SFVector3 sFVector3 = sFPhysicalObject.gdz().gaw();
            if (sFVector3 == null) continue;
            ++n3;
            if (!this.aaa(sFPhysicalObject, sFGUID)) continue;
            aky aky3 = new aky();
            aky3.Position = sFVector3;
            aky3.DisplayName = this.aab(sFPhysicalObject);
            aky3.epo = sFPhysicalObject;
            if (sFPhysicalObject instanceof css) {
                return aky3;
            }
            if (aky2 != null) continue;
            aky2 = aky3;
        }
        if (aky2 != null) {
            return aky2;
        }
        this.adq("resolveSpeakerPosition() no matching positioned mesh in " + String.valueOf(dxg2.getGUID()) + " for speaker=" + String.valueOf(sFGUID) + " physical=" + n + " mesh=" + n2 + " position=" + n3);
        return null;
    }

    private boolean aaa(SFPhysicalObject sFPhysicalObject, SFGUID sFGUID) {
        Object object;
        if (sFPhysicalObject == null || sFGUID == null) {
            return false;
        }
        SFGUID sFGUID2 = sFPhysicalObject.getGUID();
        if (sFGUID2 != null && sFGUID2.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID()) {
            return true;
        }
        if (sFPhysicalObject.gdz() != null && (object = sFPhysicalObject.gdz().getGUID()) != null && ((SFGUID)object).getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID()) {
            return true;
        }
        object = sFPhysicalObject.gvx().adk(2512);
        SFGUID sFGUID3 = object == null ? null : ((afw)object).aoo();
        return sFGUID3 != null && sFGUID3.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID();
    }

    private String aab(SFPhysicalObject sFPhysicalObject) {
        String string;
        String string2 = akx.aaa(sFPhysicalObject, 9712);
        String string3 = this.aah(string2, string = akx.aaa(sFPhysicalObject, 9728));
        if (string3 != null) {
            return string3;
        }
        string3 = akx.aaa(sFPhysicalObject, 1328);
        if (string3 != null && string3.trim().length() > 0) {
            return string3.trim();
        }
        string3 = sFPhysicalObject.gwo();
        if (string3 != null && string3.trim().length() > 0) {
            return string3.trim();
        }
        return null;
    }

    private static String aaa(SFPhysicalObject sFPhysicalObject, int n) {
        agi agi2 = sFPhysicalObject.gvx().adl(n);
        if (agi2 == null) {
            return null;
        }
        return agi2.aqc();
    }

    private String aah(String string, String string2) {
        String string3 = string == null ? "" : string.trim();
        String string4 = string2 == null ? "" : string2.trim();
        String string5 = (string3 + " " + string4).trim();
        return string5.length() == 0 ? null : string5;
    }

    private void adq(String string) {
        long l = System.currentTimeMillis();
        if (l - this.epj < 2000L) {
            return;
        }
        this.epj = l;
        nhv.aav(3, "SFVoiceClient", string);
    }

    private boolean afr(SFGUID sFGUID) {
        if (sFGUID == null || net.dgh == null) {
            return false;
        }
        if (sFGUID.equals(net.dgh)) {
            return true;
        }
        return sFGUID.getObjectSpaceGUID() == net.dgh.getObjectSpaceGUID();
    }

    private boolean afs(SFGUID sFGUID) {
        return sFGUID == null || sFGUID.getObjectSpaceGUID() == 0 || sFGUID.getObjectGUID() == 0;
    }

    private void adr(String string) {
        long l = System.currentTimeMillis();
        if (l - this.epk < 2000L) {
            return;
        }
        this.epk = l;
        nhv.aav(3, "SFVoiceClient", string);
    }

    private aky afu(SFGUID sFGUID) {
        long l;
        aky aky2 = (aky)this.epl.get(sFGUID);
        if (aky2 == null) {
            return null;
        }
        long l2 = System.currentTimeMillis();
        long l3 = l = aky2.DisplayName == null || aky2.DisplayName.length() == 0 ? 50L : 250L;
        if (l2 - aky2.epp > l) {
            return null;
        }
        SFPhysicalObject sFPhysicalObject = aky2.epo;
        if (sFPhysicalObject == null || sFPhysicalObject.gdz() == null) {
            return null;
        }
        SFVector3 sFVector3 = sFPhysicalObject.gdz().gaw();
        if (sFVector3 == null) {
            return null;
        }
        aky2.Position = sFVector3;
        return aky2;
    }

    private void aaa(SFGUID sFGUID, aky aky2) {
        if (sFGUID == null || aky2 == null) {
            return;
        }
        if (this.epl.size() >= 64) {
            this.bhw();
        }
        aky2.epp = System.currentTimeMillis();
        this.epl.put(sFGUID, aky2);
    }

    private void bhw() {
        Iterator iterator = this.epl.entrySet().iterator();
        long l = Long.MAX_VALUE;
        Object var4_3 = null;
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            aky aky2 = (aky)entry.getValue();
            if (aky2 == null || aky2.epp >= l) continue;
            l = aky2.epp;
            var4_3 = entry.getKey();
        }
        if (var4_3 != null) {
            this.epl.remove(var4_3);
        }
    }
}

