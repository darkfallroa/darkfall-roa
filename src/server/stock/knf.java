// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class knf
extends hwv {
    private static final int kBo = 0;
    private static final int kBp = 1;
    private static final int kBq = 2;
    private static final int kBr = 3;
    private static final int kBs = 4;
    private static final int kBt = 5;
    private static final int kBu = 6;
    private static final int Iw = 7;
    private static final aan[] kBv = new aan[]{new aan("X", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("X"))};
    private static final aan[] kBw = new aan[]{new aan("Y", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("Y"))};
    private static final aan[] kBx = new aan[]{new aan("Z", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("Z"))};
    private static final aan[] kBy = new aan[]{new aan("X", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("X"))};
    private static final aan[] kBz = new aan[]{new aan("Y", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("Y"))};
    private static final aan[] kBA = new aan[]{new aan("Z", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("Z"))};
    private static final aan[] kBB = new aan[0];
    private static final int dGh = 0;
    private static final int dwr = 0;
    private static final ezp[] eH = new ezp[0];
    private boolean Initialized;
    public static final ahr kBC = new ahr(fwx.class, hwv.iDE, "ChatProxyExternalObjects", eH, null);

    public knf() {
        super(kBC);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "external_object_cam_pos_x", (hbe)new fsj("Modify External CamPos X"), kBv);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "external_object_cam_pos_y", (hbe)new fsj("Modify External CamPos Y"), kBw);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "external_object_cam_pos_z", (hbe)new fsj("Modify External CamPos Z"), kBx);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "external_object_cam_rot_x", (hbe)new fsj("Modify External CamRot X"), kBy);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "external_object_cam_rot_y", (hbe)new fsj("Modify External CamRot Y"), kBz);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "external_object_cam_rot_z", (hbe)new fsj("Modify External CamRot Z"), kBA);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "external_object_print_campos_camrot", (hbe)new fsj("Copy to clipboard external campos & camrot"), kBB);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 0: {
                mp mp2 = this.QG();
                if (mp2 == null) {
                    return;
                }
                float f2 = ((koz)objectArray[0]).floatValue();
                SFVector3 sFVector3 = new SFVector3(mp2.jl());
                sFVector3.x = f2;
                mp2.q(sFVector3);
                return;
            }
            case 1: {
                mp mp3 = this.QG();
                if (mp3 == null) {
                    return;
                }
                float f3 = ((koz)objectArray[0]).floatValue();
                SFVector3 sFVector3 = new SFVector3(mp3.jl());
                sFVector3.y = f3;
                mp3.q(sFVector3);
                return;
            }
            case 2: {
                mp mp4 = this.QG();
                if (mp4 == null) {
                    return;
                }
                float f4 = ((koz)objectArray[0]).floatValue();
                SFVector3 sFVector3 = new SFVector3(mp4.jl());
                sFVector3.z = f4;
                mp4.q(sFVector3);
                return;
            }
            case 3: {
                mp mp5 = this.QG();
                if (mp5 == null) {
                    return;
                }
                float f5 = ((koz)objectArray[0]).floatValue();
                SFVector3 sFVector3 = mp5.jn().bPb();
                sFVector3.x = f5;
                mp5.c(new jei(sFVector3));
                return;
            }
            case 4: {
                mp mp6 = this.QG();
                if (mp6 == null) {
                    return;
                }
                float f6 = ((koz)objectArray[0]).floatValue();
                SFVector3 sFVector3 = mp6.jn().bPb();
                sFVector3.y = f6;
                mp6.c(new jei(sFVector3));
                return;
            }
            case 5: {
                mp mp7 = this.QG();
                if (mp7 == null) {
                    return;
                }
                float f7 = ((koz)objectArray[0]).floatValue();
                SFVector3 sFVector3 = mp7.jn().bPb();
                sFVector3.z = f7;
                mp7.c(new jei(sFVector3));
                return;
            }
            case 6: {
                mp mp8 = this.QG();
                if (mp8 == null) {
                    return;
                }
                SFVector3 sFVector3 = mp8.jn().bPb();
                SFVector3 sFVector32 = new SFVector3(mp8.jl());
                fsj fsj2 = new fsj("CamPos: " + sFVector32.toString() + " CamRot: " + sFVector3.toStringAsDegrees());
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, fsj2);
                Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                StringSelection stringSelection = new StringSelection(fsj2.toString());
                clipboard.setContents(stringSelection, null);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    private mp QG() {
        ltp ltp2 = ltp.cqN();
        SFGUID sFGUID = ltp2.QC();
        if (sFGUID == null) {
            return null;
        }
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(sFGUID);
        if (kof2 == null) {
            return null;
        }
        if (!(kof2 instanceof mp)) {
            return null;
        }
        return (mp)kof2;
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            default: 
        }
        super.b(n2, object);
    }
}

