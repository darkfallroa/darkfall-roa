// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGamelogicInfo;

public class bjf
extends bja {
    private static final int jvf = 0;
    private static final int jvg = 1;
    private static final int jvh = 2;
    private static final int jvi = 3;
    private static final int jvj = 4;
    private static final int jvk = 5;
    private static final int jvl = 6;
    private static final int jvm = 7;
    private static final SFChatCommandParameter[] jvn = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] jvo = new SFChatCommandParameter[]{new SFChatCommandParameter("MeshSubString", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("SetName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("DeltaAdvancePrUnit", SFChatCommandParameter$TYPE.DOUBLE, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jvp = new SFChatCommandParameter[]{new SFChatCommandParameter("Time", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jvq = new SFChatCommandParameter[]{new SFChatCommandParameter("Show Debug", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jvr = new SFChatCommandParameter[]{new SFChatCommandParameter("Disable Distancetimers", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jvs = new SFChatCommandParameter[]{new SFChatCommandParameter("SFX NAME", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final int jvt = 0;
    private static final int jvu = 0;
    private static final dao[] jvv = new dao[0];
    private boolean Initialized;
    public static final bbf jvw = new bbf(bjf.class, bja.jtu, "ChatProxyAnimations", jvv, null);

    public bjf() {
        super(jvw);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "anim_print_distancetimers", nfb.bqdp, jvn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "anim_modify_distancetimer", nfb.bqdp, jvo);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "anim_modify_blending_primary", nfb.bqdp, jvp);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "anim_modify_blending_other", nfb.bqdp, jvp);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "anim_debug_show", nfb.bqdp, jvq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "anim_disable_distancetimers", nfb.bqdp, jvr);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "specialeffect_client_start_main", nfb.bqdp, jvs);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                nmw.snj().snk();
                return;
            }
            case 1: {
                assert (objectArray.length == 3) : objectArray.length;
                String string2 = (String)objectArray[0];
                String string3 = (String)objectArray[1];
                double d = ((nfi)objectArray[2]).sas();
                boolean bl = nmw.snj().aab(string2, string3, d);
                nmc nmc2 = new nmc("DistanceTimerSuccess: " + bl);
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nmc2);
                return;
            }
            case 2: {
                if (objectArray.length != 1) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                if (f > 100.0f || f < 0.0f) {
                    return;
                }
                SFAnimatedMeshObjectClient.pmy = f /= 100.0f;
                return;
            }
            case 3: {
                if (objectArray.length != 1) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                if (f > 100.0f || f < 0.0f) {
                    return;
                }
                SFAnimatedMeshObjectClient.pmz = f /= 100.0f;
                return;
            }
            case 4: {
                if (objectArray.length != 1) {
                    return;
                }
                boolean bl = ((nek)objectArray[0]).rzh();
                SFAnimatedMeshObjectClient.amc(bl);
                return;
            }
            case 5: {
                if (objectArray.length != 1) {
                    return;
                }
                boolean bl = ((nek)objectArray[0]).rzh();
                SFAnimatedMeshObjectClient.amd(!bl);
                return;
            }
            case 6: {
                String string4 = (String)objectArray[0];
                int n2 = SFSpecialEffectConstants.ago(string4);
                if (n2 <= 0) {
                    this.aac(new nmc("Not a valid SpecialEffectName : " + string4));
                    return;
                }
                if (SFGamelogicInfo.btdh.ktd == null) {
                    return;
                }
                if (SFGamelogicInfo.btdh.ktd.gdz() == null) {
                    return;
                }
                gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
                gsk2.setSpecialEffectType(n2);
                gsk2.setStartTime(0.0);
                gsk2.abu(0.0f);
                gsk2.adm(SFGamelogicInfo.btdh.ktd.gdz().gav());
                gsk2.ays(true);
                this.MessageDelegator.abd(gsk2);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            default: 
        }
        super.aab(n, object);
    }
}

