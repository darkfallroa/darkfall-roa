// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class oa
extends hwv {
    private static final int HX = 0;
    private static final int HY = 1;
    private static final int HZ = 2;
    private static final int Ia = 3;
    private static final int Ib = 4;
    private static final int Ic = 5;
    private static final int Id = 6;
    private static final int Ie = 7;
    private static final int If = 8;
    private static final int Ig = 9;
    private static final int Ih = 10;
    private static final int Ii = 11;
    private static final int Ij = 12;
    private static final int Ik = 13;
    private static final int Il = 14;
    private static final int Im = 15;
    private static final int In = 16;
    private static final int Io = 17;
    private static final int Ip = 18;
    private static final int Iq = 19;
    private static final int Ir = 20;
    private static final int Is = 21;
    private static final int It = 22;
    private static final int Iu = 23;
    private static final int Iv = 24;
    private static final int Iw = 25;
    private boolean Initialized = false;
    private SFGUID Ix = null;
    private boolean Iy = false;
    private SFGUID Iz = null;
    private int IA = 0;
    private String IB = "";
    private int IC = 0;
    private boolean IE = false;
    private boolean IF = false;
    private int IG = 0;
    private static final aan[] IH = new aan[]{new aan("ParamInteger", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] II = new aan[]{new aan("ParamInteger", SFChatCommandParameter$TYPE.INTEGER, true, eab.eNT)};
    private static final aan[] IJ = new aan[]{new aan("ParamBool", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final aan[] IK = new aan[]{new aan("ParamBool", SFChatCommandParameter$TYPE.BOOLEAN, true, eab.eNT)};
    private static final aan[] IL = new aan[]{new aan("ParamString", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final aan[] IM = new aan[]{new aan("NodeID", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT), new aan("PosX", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("PosY", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("PosZ", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] IN = new aan[]{new aan("NodeID", SFChatCommandParameter$TYPE.INTEGER, true, eab.eNT), new aan("PhysicsTypeFilter", SFChatCommandParameter$TYPE.INTEGER, true, eab.eNT)};
    private static final aan[] IO = new aan[]{new aan("NodeID", SFChatCommandParameter$TYPE.INTEGER, true, eab.eNT), new aan("PrintSensedObjects", SFChatCommandParameter$TYPE.BOOLEAN, true, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    public static final ahr IP = new ahr(oa.class, hwv.iDE, "ChatProxySystem", eH, null);

    public oa() {
        super(IP);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "sys_print_all_objects", eab.eNT, IN);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "sys_print_all_audio_objects", eab.eNT, iDF);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "sys_print_all_relations", eab.eNT, II);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "sys_print_all_sensors", eab.eNT, II);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "sys_print_all_aoi_sensors", eab.eNT, IO);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "sys_print_num_total_objects", eab.eNT, II);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "sys_print_statistics", eab.eNT, II);
        this.a(SFPlayerAccessLevelType.ADMIN, 7, "sys_print_engine_distributor", eab.eNT, II);
        this.a(SFPlayerAccessLevelType.ADMIN, 8, "sys_print_distributor_containments", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 9, "sys_print_distributor_relations", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 10, "sys_print_distributor_sensors", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 11, "sys_print_distributor_timers", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 12, "sys_print_engine_server", eab.eNT, IM);
        this.a(SFPlayerAccessLevelType.ADMIN, 13, "iprof_local", eab.eNT, iDF);
        this.a(SFPlayerAccessLevelType.ADMIN, 14, "iprof_client_char_name", eab.eNT, IL);
        this.a(SFPlayerAccessLevelType.ADMIN, 15, "iprof_client_id", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 16, "iprof_engine_server", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 17, "iprof_ai_client", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 18, "iprof_enable", eab.eNT, IK);
        this.a(SFPlayerAccessLevelType.ADMIN, 19, "iprof_pause", eab.eNT, IK);
        this.a(SFPlayerAccessLevelType.ADMIN, 20, "iprof_report_mode", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 21, "iprof_move_frame_cursor", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 22, "iprof_move_zone_cursor", eab.eNT, IH);
        this.a(SFPlayerAccessLevelType.ADMIN, 23, "iprof_select_current_zone", eab.eNT, iDF);
        this.a(SFPlayerAccessLevelType.ADMIN, 24, "iprof_select_parent_zone", eab.eNT, iDF);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                lzl lzl2 = (lzl)sFMessageBase;
                if (lzl2.Ix == null) break;
                this.Ix = lzl2.Ix;
                break;
            }
            case 16656: {
                this.a((nn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 6402: {
                avk avk2 = (avk)sFResponseBase;
                kav kav2 = (kav)this.MessageDelegator.a(16657, this.GUID, this.Iz);
                kav2.bkH = avk2.bkH;
                kav2.bkI = avk2.bkI;
                kav2.bkJ = avk2.bkJ;
                this.MessageDelegator.w(kav2);
                return;
            }
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 0: {
                int n3 = 0;
                if (objectArray.length > 0) {
                    n3 = ((lth)objectArray[0]).intValue();
                }
                int n4 = 1048575;
                if (objectArray.length == 2) {
                    n4 = ((lth)objectArray[1]).intValue();
                }
                if (n3 != 0) {
                    if (this.Ix == null) {
                        return;
                    }
                    gxl gxl2 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                    gxl2.Type = 1;
                    gxl2.NodeID = n3;
                    gxl2.hfp = n4;
                    this.MessageDelegator.w(gxl2);
                } else {
                    gda gda2 = (gda)this.MessageDelegator.ef(3844);
                    gda2.hfo = 1;
                    gda2.HD = 1;
                    gda2.hfp = n4;
                    gda2.i(this.getGUID());
                    gda2.mP(false);
                    gda2.ey(false);
                    this.a(gda2);
                }
                return;
            }
            case 1: {
                gda gda3 = (gda)this.MessageDelegator.ef(3844);
                gda3.hfo = 8;
                gda3.HD = 1;
                gda3.i(this.getGUID());
                gda3.mP(false);
                gda3.ey(false);
                this.a(gda3);
                return;
            }
            case 3: {
                int n5 = 0;
                boolean bl2 = false;
                if (objectArray.length > 0) {
                    n5 = ((lth)objectArray[0]).intValue();
                }
                if (n5 != 0) {
                    if (this.Ix == null) {
                        return;
                    }
                    gxl gxl3 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                    gxl3.Type = 3;
                    gxl3.NodeID = n5;
                    this.MessageDelegator.w(gxl3);
                } else {
                    gda gda4 = (gda)this.MessageDelegator.ef(3844);
                    gda4.hfo = 3;
                    gda4.HD = 1;
                    gda4.i(this.getGUID());
                    gda4.mP(false);
                    gda4.ey(false);
                    this.a(gda4);
                }
                return;
            }
            case 4: {
                int n6 = 0;
                if (objectArray.length > 0) {
                    n6 = ((lth)objectArray[0]).intValue();
                }
                boolean bl3 = false;
                if (objectArray.length == 2) {
                    bl3 = ((hnz)objectArray[1]).booleanValue();
                }
                if (n6 != 0) {
                    if (this.Ix == null) {
                        return;
                    }
                    gxl gxl4 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                    gxl4.Type = 7;
                    gxl4.NodeID = n6;
                    gxl4.hfq = bl3;
                    this.MessageDelegator.w(gxl4);
                } else {
                    gda gda5 = (gda)this.MessageDelegator.ef(3844);
                    gda5.hfo = 7;
                    gda5.HD = 1;
                    gda5.hfq = bl3;
                    gda5.i(this.getGUID());
                    gda5.mP(false);
                    gda5.ey(false);
                    this.a(gda5);
                }
                return;
            }
            case 2: {
                int n7 = 0;
                if (objectArray.length > 0) {
                    n7 = ((lth)objectArray[0]).intValue();
                }
                if (n7 != 0) {
                    if (this.Ix == null) {
                        return;
                    }
                    gxl gxl5 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                    gxl5.Type = 2;
                    gxl5.NodeID = n7;
                    this.MessageDelegator.w(gxl5);
                } else {
                    gda gda6 = (gda)this.MessageDelegator.ef(3844);
                    gda6.hfo = 2;
                    gda6.HD = 1;
                    gda6.i(this.getGUID());
                    gda6.mP(false);
                    gda6.ey(false);
                    this.a(gda6);
                }
                return;
            }
            case 5: {
                int n8 = 0;
                if (objectArray.length > 0) {
                    n8 = ((lth)objectArray[0]).intValue();
                }
                if (n8 != 0) {
                    if (this.Ix == null) {
                        return;
                    }
                    gxl gxl6 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                    gxl6.Type = 4;
                    gxl6.NodeID = n8;
                    this.MessageDelegator.w(gxl6);
                } else {
                    gda gda7 = (gda)this.MessageDelegator.ef(3844);
                    gda7.hfo = 4;
                    gda7.HD = 1;
                    gda7.i(this.getGUID());
                    gda7.mP(false);
                    gda7.ey(false);
                    this.a(gda7);
                }
                return;
            }
            case 6: {
                int n9 = 0;
                if (objectArray.length > 0) {
                    n9 = ((lth)objectArray[0]).intValue();
                }
                if (n9 != 0) {
                    if (this.Ix == null) {
                        return;
                    }
                    gxl gxl7 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                    gxl7.Type = 6;
                    gxl7.NodeID = n9;
                    this.MessageDelegator.w(gxl7);
                } else {
                    gda gda8 = (gda)this.MessageDelegator.ef(3844);
                    gda8.hfo = 6;
                    gda8.HD = 1;
                    gda8.i(this.getGUID());
                    gda8.mP(false);
                    gda8.ey(false);
                    this.a(gda8);
                }
                return;
            }
            case 7: {
                int n10 = 0;
                if (objectArray.length > 0) {
                    n10 = ((lth)objectArray[0]).intValue();
                }
                if (n10 != 0) {
                    if (this.Ix == null) {
                        return;
                    }
                    gxl gxl8 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                    gxl8.Type = 5;
                    gxl8.NodeID = n10;
                    this.MessageDelegator.w(gxl8);
                } else {
                    gda gda9 = (gda)this.MessageDelegator.ef(3844);
                    gda9.hfo = 5;
                    gda9.HD = 1;
                    gda9.i(this.getGUID());
                    gda9.mP(false);
                    gda9.ey(false);
                    this.a(gda9);
                }
                return;
            }
            case 8: {
                if (this.Ix == null) {
                    return;
                }
                gxl gxl9 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                gxl9.Type = 8;
                gxl9.NodeID = ((lth)objectArray[0]).intValue();
                this.MessageDelegator.w(gxl9);
                return;
            }
            case 9: {
                if (this.Ix == null) {
                    return;
                }
                gxl gxl10 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                gxl10.Type = 9;
                gxl10.NodeID = ((lth)objectArray[0]).intValue();
                this.MessageDelegator.w(gxl10);
                return;
            }
            case 10: {
                if (this.Ix == null) {
                    return;
                }
                gxl gxl11 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                gxl11.Type = 10;
                gxl11.NodeID = ((lth)objectArray[0]).intValue();
                this.MessageDelegator.w(gxl11);
                return;
            }
            case 11: {
                if (this.Ix == null) {
                    return;
                }
                gxl gxl12 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                gxl12.Type = 11;
                gxl12.NodeID = ((lth)objectArray[0]).intValue();
                this.MessageDelegator.w(gxl12);
                return;
            }
            case 12: {
                if (this.Ix == null) {
                    return;
                }
                gxl gxl13 = (gxl)this.MessageDelegator.a(16655, this.GUID, this.Ix);
                gxl13.Type = 12;
                gxl13.NodeID = ((lth)objectArray[0]).intValue();
                gxl13.Position = new SFVector3();
                gxl13.Position.x = ((koz)objectArray[1]).floatValue();
                gxl13.Position.y = ((koz)objectArray[2]).floatValue();
                gxl13.Position.z = ((koz)objectArray[3]).floatValue();
                this.MessageDelegator.w(gxl13);
                return;
            }
            case 13: {
                int n11 = this.IA;
                String string2 = this.IB;
                int n12 = this.IC;
                this.IA = 0;
                this.IB = "";
                this.IC = 0;
                this.a(n11, string2, n12);
                return;
            }
            case 14: {
                int n13 = this.IA;
                String string3 = this.IB;
                int n14 = this.IC;
                this.IA = -1;
                this.IB = (String)objectArray[0];
                this.IC = 1;
                if (this.IB.equals(ltp.cqN().kQ())) {
                    this.IA = 0;
                    this.IB = "";
                    this.IC = 0;
                }
                this.a(n13, string3, n14);
                return;
            }
            case 15: {
                int n15 = this.IA;
                String string4 = this.IB;
                int n16 = this.IC;
                this.IA = ((lth)objectArray[0]).intValue();
                this.IB = "";
                this.IC = this.IA == 0 ? 0 : 1;
                this.a(n15, string4, n16);
                return;
            }
            case 16: {
                int n17 = this.IA;
                String string5 = this.IB;
                int n18 = this.IC;
                this.IA = ((lth)objectArray[0]).intValue();
                this.IB = "";
                this.IC = 3;
                this.a(n17, string5, n18);
                return;
            }
            case 17: {
                int n19 = this.IA;
                String string6 = this.IB;
                int n20 = this.IC;
                this.IA = ((lth)objectArray[0]).intValue();
                this.IB = "";
                this.IC = 2;
                this.a(n19, string6, n20);
                return;
            }
            case 18: {
                if (this.Iy) {
                    return;
                }
                if (objectArray.length > 0) {
                    this.IE = ((hnz)objectArray[0]).booleanValue();
                } else {
                    boolean bl4 = this.IE = !this.IE;
                }
                if (this.IA == 0) {
                    this.b(0, this.IE);
                } else {
                    this.a(this.IA, this.IB, this.IC, this.IE);
                }
                return;
            }
            case 19: {
                if (objectArray.length > 0) {
                    this.IF = ((hnz)objectArray[0]).booleanValue();
                } else {
                    boolean bl5 = this.IF = !this.IF;
                }
                if (this.IE) {
                    if (this.IA == 0) {
                        hzi hzi2 = (hzi)this.MessageDelegator.ef(3841);
                        hzi2.HA = 2;
                        hzi2.HC = this.IF;
                        hzi2.i(this.getGUID());
                        hzi2.mP(false);
                        hzi2.ey(false);
                        this.a(hzi2);
                    } else {
                        nn nn2 = (nn)this.MessageDelegator.a(16656, this.GUID, this.Ix);
                        nn2.HA = 2;
                        nn2.HC = this.IF;
                        nn2.NodeID = this.IA;
                        nn2.HG = this.IB;
                        nn2.HH = this.IC;
                        this.MessageDelegator.w(nn2);
                    }
                }
                return;
            }
            case 20: {
                this.IG = ((lth)objectArray[0]).intValue();
                if (this.IE) {
                    if (this.IA == 0) {
                        hzi hzi3 = (hzi)this.MessageDelegator.ef(3841);
                        hzi3.HA = 4;
                        hzi3.HD = this.IG;
                        hzi3.i(this.getGUID());
                        hzi3.mP(false);
                        hzi3.ey(false);
                        this.a(hzi3);
                    } else {
                        nn nn3 = (nn)this.MessageDelegator.a(16656, this.GUID, this.Ix);
                        nn3.HA = 4;
                        nn3.HD = this.IG;
                        nn3.NodeID = this.IA;
                        nn3.HG = this.IB;
                        nn3.HH = this.IC;
                        this.MessageDelegator.w(nn3);
                    }
                }
                return;
            }
            case 21: {
                if (this.IE) {
                    if (this.IA == 0) {
                        hzi hzi4 = (hzi)this.MessageDelegator.ef(3841);
                        hzi4.HA = 8;
                        hzi4.HE = ((lth)objectArray[0]).intValue();
                        hzi4.i(this.getGUID());
                        hzi4.mP(false);
                        hzi4.ey(false);
                        this.a(hzi4);
                    } else {
                        nn nn4 = (nn)this.MessageDelegator.a(16656, this.GUID, this.Ix);
                        nn4.HA = 8;
                        nn4.HE = ((lth)objectArray[0]).intValue();
                        nn4.NodeID = this.IA;
                        nn4.HG = this.IB;
                        nn4.HH = this.IC;
                        this.MessageDelegator.w(nn4);
                    }
                }
                return;
            }
            case 22: {
                if (this.IE) {
                    if (this.IA == 0) {
                        hzi hzi5 = (hzi)this.MessageDelegator.ef(3841);
                        hzi5.HA = 16;
                        hzi5.HF = ((lth)objectArray[0]).intValue();
                        hzi5.i(this.getGUID());
                        hzi5.mP(false);
                        hzi5.ey(false);
                        this.a(hzi5);
                    } else {
                        nn nn5 = (nn)this.MessageDelegator.a(16656, this.GUID, this.Ix);
                        nn5.HA = 16;
                        nn5.HF = ((lth)objectArray[0]).intValue();
                        nn5.NodeID = this.IA;
                        nn5.HG = this.IB;
                        nn5.HH = this.IC;
                        this.MessageDelegator.w(nn5);
                    }
                }
                return;
            }
            case 23: {
                if (this.IE) {
                    if (this.IA == 0) {
                        hzi hzi6 = (hzi)this.MessageDelegator.ef(3841);
                        hzi6.HA = 32;
                        hzi6.i(this.getGUID());
                        hzi6.mP(false);
                        hzi6.ey(false);
                        this.a(hzi6);
                    } else {
                        nn nn6 = (nn)this.MessageDelegator.a(16656, this.GUID, this.Ix);
                        nn6.HA = 32;
                        nn6.NodeID = this.IA;
                        nn6.HG = this.IB;
                        nn6.HH = this.IC;
                        this.MessageDelegator.w(nn6);
                    }
                }
                return;
            }
            case 24: {
                if (this.IE) {
                    if (this.IA == 0) {
                        hzi hzi7 = (hzi)this.MessageDelegator.ef(3841);
                        hzi7.HA = 64;
                        hzi7.i(this.getGUID());
                        hzi7.mP(false);
                        hzi7.ey(false);
                        this.a(hzi7);
                    } else {
                        nn nn7 = (nn)this.MessageDelegator.a(16656, this.GUID, this.Ix);
                        nn7.HA = 64;
                        nn7.NodeID = this.IA;
                        nn7.HG = this.IB;
                        nn7.HH = this.IC;
                        this.MessageDelegator.w(nn7);
                    }
                }
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    private void a(int n2, String string, int n3) {
        if (n2 == this.IA && string.equals(this.IB)) {
            return;
        }
        if (this.IE) {
            if (n2 == 0) {
                this.b(0, false);
                this.a(this.IA, this.IB, this.IC, true);
            } else if (this.IA == 0) {
                this.a(n2, string, n3, false);
                this.b(0, true);
            } else {
                this.a(n2, string, n3, false);
                this.a(this.IA, this.IB, this.IC, true);
            }
        } else if (n2 == 0) {
            this.b(0, false);
        } else if (this.IA == 0) {
            this.a(n2, string, n3, false);
        } else {
            this.a(n2, string, n3, false);
        }
    }

    private void b(int n2, boolean bl2) {
        hzi hzi2 = (hzi)this.MessageDelegator.ef(3841);
        hzi2.HA = 1 | 0x80 | 0x100;
        hzi2.HB = bl2;
        hzi2.iGP = false;
        hzi2.iGQ = bl2;
        hzi2.i(this.getGUID());
        hzi2.mP(false);
        hzi2.ey(false);
        this.a(hzi2);
    }

    private void a(int n2, String string, int n3, boolean bl2) {
        nn nn2 = (nn)this.MessageDelegator.a(16656, this.GUID, this.Ix);
        nn2.HA = 1 | 2;
        nn2.HB = bl2;
        nn2.HC = !this.IF;
        nn2.NodeID = n2;
        nn2.HG = string;
        nn2.HH = n3;
        this.MessageDelegator.w(nn2);
        this.P(bl2);
    }

    private void a(nn nn2) {
        if ((nn2.HA & 1) != 0) {
            if (nn2.HB) {
                if (!this.Iy) {
                    if (this.IE) {
                        if (this.IA == 0) {
                            this.b(0, false);
                        } else {
                            this.a(this.IA, this.IB, this.IC, false);
                        }
                        this.IE = false;
                    }
                    this.Iy = true;
                    this.Iz = nn2.cC();
                }
            } else {
                if (!this.Iy) {
                    return;
                }
                this.Iy = false;
            }
        } else if (!this.Iy) {
            return;
        }
        hzi hzi2 = (hzi)this.MessageDelegator.ef(3841);
        hzi2.i(this.getGUID());
        hzi2.mP(false);
        hzi2.ey(false);
        hzi2.HA = nn2.HA;
        hzi2.HB = nn2.HB;
        hzi2.HC = nn2.HC;
        hzi2.HD = nn2.HD;
        hzi2.HE = nn2.HE;
        hzi2.HF = nn2.HF;
        if ((nn2.HA & 1) == 1) {
            hzi2.HA |= 0x80 | 0x100;
            hzi2.iGP = nn2.HB;
            hzi2.iGQ = false;
        }
        this.a(hzi2);
    }

    private void P(boolean bl2) {
        hsf hsf2 = (hsf)this.MessageDelegator.ef(3848);
        hsf2.HA = 1;
        hsf2.ioR = bl2;
        hsf2.i(this.getGUID());
        hsf2.mP(false);
        hsf2.ey(false);
        this.a(hsf2);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            default: 
        }
        super.b(n2, object);
    }
}

