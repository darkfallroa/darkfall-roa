// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bjs
extends bja {
    private static final int kcg = 0;
    private static final int kch = 1;
    private static final int kci = 2;
    private static final int kcj = 3;
    private static final int kck = 4;
    private static final int kcl = 5;
    private static final int kcm = 6;
    private static final int kcn = 7;
    private static final SFChatCommandParameter[] kco = new SFChatCommandParameter[]{new SFChatCommandParameter("X", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("X"))};
    private static final SFChatCommandParameter[] kcp = new SFChatCommandParameter[]{new SFChatCommandParameter("Y", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("Y"))};
    private static final SFChatCommandParameter[] kcq = new SFChatCommandParameter[]{new SFChatCommandParameter("Z", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("Z"))};
    private static final SFChatCommandParameter[] kcr = new SFChatCommandParameter[]{new SFChatCommandParameter("X", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("X"))};
    private static final SFChatCommandParameter[] kcs = new SFChatCommandParameter[]{new SFChatCommandParameter("Y", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("Y"))};
    private static final SFChatCommandParameter[] kct = new SFChatCommandParameter[]{new SFChatCommandParameter("Z", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("Z"))};
    private static final SFChatCommandParameter[] kcu = new SFChatCommandParameter[0];
    private static final int kcv = 0;
    private static final int kcw = 0;
    private static final dao[] kcx = new dao[0];
    private boolean Initialized;
    public static final bbf kcy = new bbf(bkc.class, bja.jtu, "ChatProxyExternalObjects", kcx, null);

    public bjs() {
        super(kcy);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "external_object_cam_pos_x", new nmc("Modify External CamPos X"), kco);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "external_object_cam_pos_y", new nmc("Modify External CamPos Y"), kcp);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "external_object_cam_pos_z", new nmc("Modify External CamPos Z"), kcq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "external_object_cam_rot_x", new nmc("Modify External CamRot X"), kcr);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "external_object_cam_rot_y", new nmc("Modify External CamRot Y"), kcs);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "external_object_cam_rot_z", new nmc("Modify External CamRot Z"), kct);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "external_object_print_campos_camrot", new nmc("Copy to clipboard external campos & camrot"), kcu);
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
                cys cys2 = this.dtp();
                if (cys2 == null) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                SFVector3 sFVector3 = new SFVector3(cys2.hue());
                sFVector3.x = f;
                cys2.afc(sFVector3);
                return;
            }
            case 1: {
                cys cys3 = this.dtp();
                if (cys3 == null) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                SFVector3 sFVector3 = new SFVector3(cys3.hue());
                sFVector3.y = f;
                cys3.afc(sFVector3);
                return;
            }
            case 2: {
                cys cys4 = this.dtp();
                if (cys4 == null) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                SFVector3 sFVector3 = new SFVector3(cys4.hue());
                sFVector3.z = f;
                cys4.afc(sFVector3);
                return;
            }
            case 3: {
                cys cys5 = this.dtp();
                if (cys5 == null) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                SFVector3 sFVector3 = cys5.hug().shq();
                sFVector3.x = f;
                cys5.abd(new nir(sFVector3));
                return;
            }
            case 4: {
                cys cys6 = this.dtp();
                if (cys6 == null) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                SFVector3 sFVector3 = cys6.hug().shq();
                sFVector3.y = f;
                cys6.abd(new nir(sFVector3));
                return;
            }
            case 5: {
                cys cys7 = this.dtp();
                if (cys7 == null) {
                    return;
                }
                float f = ((nfu)objectArray[0]).sbe();
                SFVector3 sFVector3 = cys7.hug().shq();
                sFVector3.z = f;
                cys7.abd(new nir(sFVector3));
                return;
            }
            case 6: {
                cys cys8 = this.dtp();
                if (cys8 == null) {
                    return;
                }
                SFVector3 sFVector3 = cys8.hug().shq();
                SFVector3 sFVector32 = new SFVector3(cys8.hue());
                nmc nmc2 = new nmc("CamPos: " + sFVector32.toString() + " CamRot: " + sFVector3.toStringAsDegrees());
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nmc2);
                Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                StringSelection stringSelection = new StringSelection(nmc2.toString());
                clipboard.setContents(stringSelection, null);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    private cys dtp() {
        SFClientStateInfo sFClientStateInfo = SFClientStateInfo.kaj();
        SFGUID sFGUID = sFClientStateInfo.hdp();
        if (sFGUID == null) {
            return null;
        }
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(sFGUID);
        if (sFObject == null) {
            return null;
        }
        if (!(sFObject instanceof cys)) {
            return null;
        }
        return (cys)sFObject;
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            default: 
        }
        super.aab(n, object);
    }
}

