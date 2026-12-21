// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bkj
extends bja {
    private static final int kqd = 0;
    private static final int kqe = 1;
    private static final int kqf = 2;
    private static final int kqg = 3;
    private static final int kqh = 4;
    private static final int kqi = 5;
    private static final int kqj = 6;
    private static final int kqk = 7;
    private static final int kql = 8;
    private static final int kqm = 9;
    private static final int kqn = 10;
    private static final int kqo = 11;
    private static final int kqp = 12;
    private static final int kqq = 13;
    private static final int kqr = 14;
    private static final int kqs = 15;
    private static final int kqt = 16;
    private static final int kqu = 17;
    private static final int kqv = 18;
    private static final int kqw = 19;
    private static final int kqx = 20;
    private static final int kqy = 21;
    private static final int kqz = 22;
    private static final int kra = 23;
    private static final int krb = 24;
    private static final int krc = 25;
    private static final int krd = 26;
    private static final int kre = 26;
    private boolean Initialized = false;
    private SFGUID jva = null;
    private boolean krf = false;
    private SFGUID krg = null;
    private int krh = 0;
    private String kri = "";
    private int krj = 0;
    private boolean krk = false;
    private boolean krl = false;
    private int krm = 0;
    private static final SFChatCommandParameter[] krn = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamInteger", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kro = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamInteger", SFChatCommandParameter$TYPE.INTEGER, true, nfb.bqdp)};
    private static final SFChatCommandParameter[] krp = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamBool", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] krq = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamBool", SFChatCommandParameter$TYPE.BOOLEAN, true, nfb.bqdp)};
    private static final SFChatCommandParameter[] krr = new SFChatCommandParameter[]{new SFChatCommandParameter("ParamString", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] krs = new SFChatCommandParameter[]{new SFChatCommandParameter("NodeID", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp), new SFChatCommandParameter("PosX", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("PosY", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("PosZ", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] krt = new SFChatCommandParameter[]{new SFChatCommandParameter("NodeID", SFChatCommandParameter$TYPE.INTEGER, true, nfb.bqdp), new SFChatCommandParameter("PhysicsTypeFilter", SFChatCommandParameter$TYPE.INTEGER, true, nfb.bqdp)};
    private static final SFChatCommandParameter[] kru = new SFChatCommandParameter[]{new SFChatCommandParameter("NodeID", SFChatCommandParameter$TYPE.INTEGER, true, nfb.bqdp), new SFChatCommandParameter("PrintSensedObjects", SFChatCommandParameter$TYPE.BOOLEAN, true, nfb.bqdp)};
    private static final dao[] krv = new dao[0];
    public static final bbf krw = new bbf(bkj.class, bja.jtu, "ChatProxySystem", krv, null);

    public bkj() {
        super(krw);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "sys_print_all_objects", nfb.bqdp, krt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "sys_print_all_audio_objects", nfb.bqdp, jtv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "sys_print_all_relations", nfb.bqdp, kro);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "sys_print_all_sensors", nfb.bqdp, kro);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "sys_print_all_aoi_sensors", nfb.bqdp, kru);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "sys_print_num_total_objects", nfb.bqdp, kro);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "sys_print_statistics", nfb.bqdp, kro);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 7, "sys_print_engine_distributor", nfb.bqdp, kro);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 8, "sys_print_distributor_containments", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 9, "sys_print_distributor_relations", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 10, "sys_print_distributor_sensors", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 11, "sys_print_distributor_timers", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 12, "sys_print_engine_server", nfb.bqdp, krs);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 13, "iprof_local", nfb.bqdp, jtv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 14, "iprof_client_char_name", nfb.bqdp, krr);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 15, "iprof_client_id", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 16, "iprof_engine_server", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 17, "iprof_ai_client", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 18, "iprof_enable", nfb.bqdp, krq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 19, "iprof_pause", nfb.bqdp, krq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 20, "iprof_report_mode", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 21, "iprof_move_frame_cursor", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 22, "iprof_move_zone_cursor", nfb.bqdp, krn);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 23, "iprof_select_current_zone", nfb.bqdp, jtv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 24, "iprof_select_parent_zone", nfb.bqdp, jtv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 25, "iprof_save", nfb.bqdp, krr);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 26, "iprof_load", nfb.bqdp, krr);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                ett ett2 = (ett)sFMessageBase;
                if (ett2.jva == null) break;
                this.jva = ett2.jva;
                break;
            }
            case 16656: {
                this.aaa((fed)sFMessageBase);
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
            case 6402: {
                mts mts2 = (mts)sFResponseBase;
                fee fee2 = (fee)this.MessageDelegator.aap(16657, this.GUID, this.krg);
                fee2.agwy = mts2.agwy;
                fee2.agwz = mts2.agwz;
                fee2.agxa = mts2.agxa;
                this.MessageDelegator.abd(fee2);
                return;
            }
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                int n2 = 0;
                if (objectArray.length > 0) {
                    n2 = ((ngj)objectArray[0]).sfm();
                }
                int n3 = 1048575;
                if (objectArray.length == 2) {
                    n3 = ((ngj)objectArray[1]).sfm();
                }
                if (n2 != 0) {
                    if (this.jva == null) {
                        return;
                    }
                    fec fec2 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                    fec2.Type = 1;
                    fec2.NodeID = n2;
                    fec2.agwb = n3;
                    this.MessageDelegator.abd(fec2);
                } else {
                    mns mns2 = (mns)this.MessageDelegator.aae(3844);
                    mns2.bmnj = 1;
                    mns2.agwu = 1;
                    mns2.agwb = n3;
                    mns2.blu(this.getGUID());
                    mns2.avf(false);
                    mns2.bjk(false);
                    this.aab(mns2);
                }
                return;
            }
            case 1: {
                mns mns3 = (mns)this.MessageDelegator.aae(3844);
                mns3.bmnj = 8;
                mns3.agwu = 1;
                mns3.blu(this.getGUID());
                mns3.avf(false);
                mns3.bjk(false);
                this.aab(mns3);
                return;
            }
            case 3: {
                int n4 = 0;
                boolean bl = false;
                if (objectArray.length > 0) {
                    n4 = ((ngj)objectArray[0]).sfm();
                }
                if (n4 != 0) {
                    if (this.jva == null) {
                        return;
                    }
                    fec fec3 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                    fec3.Type = 3;
                    fec3.NodeID = n4;
                    this.MessageDelegator.abd(fec3);
                } else {
                    mns mns4 = (mns)this.MessageDelegator.aae(3844);
                    mns4.bmnj = 3;
                    mns4.agwu = 1;
                    mns4.blu(this.getGUID());
                    mns4.avf(false);
                    mns4.bjk(false);
                    this.aab(mns4);
                }
                return;
            }
            case 4: {
                int n5 = 0;
                if (objectArray.length > 0) {
                    n5 = ((ngj)objectArray[0]).sfm();
                }
                boolean bl = false;
                if (objectArray.length == 2) {
                    bl = ((nek)objectArray[1]).rzh();
                }
                if (n5 != 0) {
                    if (this.jva == null) {
                        return;
                    }
                    fec fec4 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                    fec4.Type = 7;
                    fec4.NodeID = n5;
                    fec4.agwc = bl;
                    this.MessageDelegator.abd(fec4);
                } else {
                    mns mns5 = (mns)this.MessageDelegator.aae(3844);
                    mns5.bmnj = 7;
                    mns5.agwu = 1;
                    mns5.agwc = bl;
                    mns5.blu(this.getGUID());
                    mns5.avf(false);
                    mns5.bjk(false);
                    this.aab(mns5);
                }
                return;
            }
            case 2: {
                int n6 = 0;
                if (objectArray.length > 0) {
                    n6 = ((ngj)objectArray[0]).sfm();
                }
                if (n6 != 0) {
                    if (this.jva == null) {
                        return;
                    }
                    fec fec5 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                    fec5.Type = 2;
                    fec5.NodeID = n6;
                    this.MessageDelegator.abd(fec5);
                } else {
                    mns mns6 = (mns)this.MessageDelegator.aae(3844);
                    mns6.bmnj = 2;
                    mns6.agwu = 1;
                    mns6.blu(this.getGUID());
                    mns6.avf(false);
                    mns6.bjk(false);
                    this.aab(mns6);
                }
                return;
            }
            case 5: {
                int n7 = 0;
                if (objectArray.length > 0) {
                    n7 = ((ngj)objectArray[0]).sfm();
                }
                if (n7 != 0) {
                    if (this.jva == null) {
                        return;
                    }
                    fec fec6 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                    fec6.Type = 4;
                    fec6.NodeID = n7;
                    this.MessageDelegator.abd(fec6);
                } else {
                    mns mns7 = (mns)this.MessageDelegator.aae(3844);
                    mns7.bmnj = 4;
                    mns7.agwu = 1;
                    mns7.blu(this.getGUID());
                    mns7.avf(false);
                    mns7.bjk(false);
                    this.aab(mns7);
                }
                return;
            }
            case 6: {
                int n8 = 0;
                if (objectArray.length > 0) {
                    n8 = ((ngj)objectArray[0]).sfm();
                }
                if (n8 != 0) {
                    if (this.jva == null) {
                        return;
                    }
                    fec fec7 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                    fec7.Type = 6;
                    fec7.NodeID = n8;
                    this.MessageDelegator.abd(fec7);
                } else {
                    mns mns8 = (mns)this.MessageDelegator.aae(3844);
                    mns8.bmnj = 6;
                    mns8.agwu = 1;
                    mns8.blu(this.getGUID());
                    mns8.avf(false);
                    mns8.bjk(false);
                    this.aab(mns8);
                }
                return;
            }
            case 7: {
                int n9 = 0;
                if (objectArray.length > 0) {
                    n9 = ((ngj)objectArray[0]).sfm();
                }
                if (n9 != 0) {
                    if (this.jva == null) {
                        return;
                    }
                    fec fec8 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                    fec8.Type = 5;
                    fec8.NodeID = n9;
                    this.MessageDelegator.abd(fec8);
                } else {
                    mns mns9 = (mns)this.MessageDelegator.aae(3844);
                    mns9.bmnj = 5;
                    mns9.agwu = 1;
                    mns9.blu(this.getGUID());
                    mns9.avf(false);
                    mns9.bjk(false);
                    this.aab(mns9);
                }
                return;
            }
            case 8: {
                if (this.jva == null) {
                    return;
                }
                fec fec9 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                fec9.Type = 8;
                fec9.NodeID = ((ngj)objectArray[0]).sfm();
                this.MessageDelegator.abd(fec9);
                return;
            }
            case 9: {
                if (this.jva == null) {
                    return;
                }
                fec fec10 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                fec10.Type = 9;
                fec10.NodeID = ((ngj)objectArray[0]).sfm();
                this.MessageDelegator.abd(fec10);
                return;
            }
            case 10: {
                if (this.jva == null) {
                    return;
                }
                fec fec11 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                fec11.Type = 10;
                fec11.NodeID = ((ngj)objectArray[0]).sfm();
                this.MessageDelegator.abd(fec11);
                return;
            }
            case 11: {
                if (this.jva == null) {
                    return;
                }
                fec fec12 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                fec12.Type = 11;
                fec12.NodeID = ((ngj)objectArray[0]).sfm();
                this.MessageDelegator.abd(fec12);
                return;
            }
            case 12: {
                if (this.jva == null) {
                    return;
                }
                fec fec13 = (fec)this.MessageDelegator.aap(16655, this.GUID, this.jva);
                fec13.Type = 12;
                fec13.NodeID = ((ngj)objectArray[0]).sfm();
                fec13.Position = new SFVector3();
                fec13.Position.x = ((nfu)objectArray[1]).sbe();
                fec13.Position.y = ((nfu)objectArray[2]).sbe();
                fec13.Position.z = ((nfu)objectArray[3]).sbe();
                this.MessageDelegator.abd(fec13);
                return;
            }
            case 13: {
                int n10 = this.krh;
                String string2 = this.kri;
                int n11 = this.krj;
                this.krh = 0;
                this.kri = "";
                this.krj = 0;
                this.aaa(n10, string2, n11);
                return;
            }
            case 14: {
                int n12 = this.krh;
                String string3 = this.kri;
                int n13 = this.krj;
                this.krh = -1;
                this.kri = (String)objectArray[0];
                this.krj = 1;
                if (this.kri.equals(SFClientStateInfo.kaj().awb())) {
                    this.krh = 0;
                    this.kri = "";
                    this.krj = 0;
                }
                this.aaa(n12, string3, n13);
                return;
            }
            case 15: {
                int n14 = this.krh;
                String string4 = this.kri;
                int n15 = this.krj;
                this.krh = ((ngj)objectArray[0]).sfm();
                this.kri = "";
                this.krj = this.krh == 0 ? 0 : 1;
                this.aaa(n14, string4, n15);
                return;
            }
            case 16: {
                int n16 = this.krh;
                String string5 = this.kri;
                int n17 = this.krj;
                this.krh = ((ngj)objectArray[0]).sfm();
                this.kri = "";
                this.krj = 3;
                this.aaa(n16, string5, n17);
                return;
            }
            case 17: {
                int n18 = this.krh;
                String string6 = this.kri;
                int n19 = this.krj;
                this.krh = ((ngj)objectArray[0]).sfm();
                this.kri = "";
                this.krj = 2;
                this.aaa(n18, string6, n19);
                return;
            }
            case 18: {
                if (this.krf) {
                    return;
                }
                if (objectArray.length > 0) {
                    this.krk = ((nek)objectArray[0]).rzh();
                } else {
                    boolean bl = this.krk = !this.krk;
                }
                if (this.krh == 0) {
                    this.aag(0, this.krk);
                } else {
                    this.aaa(this.krh, this.kri, this.krj, this.krk);
                }
                return;
            }
            case 19: {
                if (objectArray.length > 0) {
                    this.krl = ((nek)objectArray[0]).rzh();
                } else {
                    boolean bl = this.krl = !this.krl;
                }
                if (this.krk) {
                    if (this.krh == 0) {
                        mnw mnw2 = (mnw)this.MessageDelegator.aae(3841);
                        mnw2.agwr = 2;
                        mnw2.agwt = this.krl;
                        mnw2.blu(this.getGUID());
                        mnw2.avf(false);
                        mnw2.bjk(false);
                        this.aab(mnw2);
                    } else {
                        fed fed2 = (fed)this.MessageDelegator.aap(16656, this.GUID, this.jva);
                        fed2.agwr = 2;
                        fed2.agwt = this.krl;
                        fed2.NodeID = this.krh;
                        fed2.agwx = this.kri;
                        fed2.aja = this.krj;
                        this.MessageDelegator.abd(fed2);
                    }
                }
                return;
            }
            case 20: {
                this.krm = ((ngj)objectArray[0]).sfm();
                if (this.krk) {
                    if (this.krh == 0) {
                        mnw mnw3 = (mnw)this.MessageDelegator.aae(3841);
                        mnw3.agwr = 4;
                        mnw3.agwu = this.krm;
                        mnw3.blu(this.getGUID());
                        mnw3.avf(false);
                        mnw3.bjk(false);
                        this.aab(mnw3);
                    } else {
                        fed fed3 = (fed)this.MessageDelegator.aap(16656, this.GUID, this.jva);
                        fed3.agwr = 4;
                        fed3.agwu = this.krm;
                        fed3.NodeID = this.krh;
                        fed3.agwx = this.kri;
                        fed3.aja = this.krj;
                        this.MessageDelegator.abd(fed3);
                    }
                }
                return;
            }
            case 21: {
                if (this.krk) {
                    if (this.krh == 0) {
                        mnw mnw4 = (mnw)this.MessageDelegator.aae(3841);
                        mnw4.agwr = 8;
                        mnw4.agwv = ((ngj)objectArray[0]).sfm();
                        mnw4.blu(this.getGUID());
                        mnw4.avf(false);
                        mnw4.bjk(false);
                        this.aab(mnw4);
                    } else {
                        fed fed4 = (fed)this.MessageDelegator.aap(16656, this.GUID, this.jva);
                        fed4.agwr = 8;
                        fed4.agwv = ((ngj)objectArray[0]).sfm();
                        fed4.NodeID = this.krh;
                        fed4.agwx = this.kri;
                        fed4.aja = this.krj;
                        this.MessageDelegator.abd(fed4);
                    }
                }
                return;
            }
            case 22: {
                if (this.krk) {
                    if (this.krh == 0) {
                        mnw mnw5 = (mnw)this.MessageDelegator.aae(3841);
                        mnw5.agwr = 16;
                        mnw5.agww = ((ngj)objectArray[0]).sfm();
                        mnw5.blu(this.getGUID());
                        mnw5.avf(false);
                        mnw5.bjk(false);
                        this.aab(mnw5);
                    } else {
                        fed fed5 = (fed)this.MessageDelegator.aap(16656, this.GUID, this.jva);
                        fed5.agwr = 16;
                        fed5.agww = ((ngj)objectArray[0]).sfm();
                        fed5.NodeID = this.krh;
                        fed5.agwx = this.kri;
                        fed5.aja = this.krj;
                        this.MessageDelegator.abd(fed5);
                    }
                }
                return;
            }
            case 23: {
                if (this.krk) {
                    if (this.krh == 0) {
                        mnw mnw6 = (mnw)this.MessageDelegator.aae(3841);
                        mnw6.agwr = 32;
                        mnw6.blu(this.getGUID());
                        mnw6.avf(false);
                        mnw6.bjk(false);
                        this.aab(mnw6);
                    } else {
                        fed fed6 = (fed)this.MessageDelegator.aap(16656, this.GUID, this.jva);
                        fed6.agwr = 32;
                        fed6.NodeID = this.krh;
                        fed6.agwx = this.kri;
                        fed6.aja = this.krj;
                        this.MessageDelegator.abd(fed6);
                    }
                }
                return;
            }
            case 24: {
                if (this.krk) {
                    if (this.krh == 0) {
                        mnw mnw7 = (mnw)this.MessageDelegator.aae(3841);
                        mnw7.agwr = 64;
                        mnw7.blu(this.getGUID());
                        mnw7.avf(false);
                        mnw7.bjk(false);
                        this.aab(mnw7);
                    } else {
                        fed fed7 = (fed)this.MessageDelegator.aap(16656, this.GUID, this.jva);
                        fed7.agwr = 64;
                        fed7.NodeID = this.krh;
                        fed7.agwx = this.kri;
                        fed7.aja = this.krj;
                        this.MessageDelegator.abd(fed7);
                    }
                }
                return;
            }
            case 25: 
            case 26: {
                if (this.krk && objectArray.length == 1) {
                    mnw mnw8 = (mnw)this.MessageDelegator.aae(3841);
                    mnw8.agwr = n == 25 ? 512 : 1024;
                    mnw8.Filename = (String)objectArray[0];
                    mnw8.blu(this.getGUID());
                    mnw8.avf(false);
                    mnw8.bjk(false);
                    this.aab(mnw8);
                }
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    private void aaa(int n, String string, int n2) {
        if (n == this.krh && string.equals(this.kri)) {
            return;
        }
        if (this.krk) {
            if (n == 0) {
                this.aag(0, false);
                this.aaa(this.krh, this.kri, this.krj, true);
            } else if (this.krh == 0) {
                this.aaa(n, string, n2, false);
                this.aag(0, true);
            } else {
                this.aaa(n, string, n2, false);
                this.aaa(this.krh, this.kri, this.krj, true);
            }
        } else if (n == 0) {
            this.aag(0, false);
        } else if (this.krh == 0) {
            this.aaa(n, string, n2, false);
        } else {
            this.aaa(n, string, n2, false);
        }
    }

    private void aag(int n, boolean bl) {
        mnw mnw2 = (mnw)this.MessageDelegator.aae(3841);
        mnw2.agwr = 1 | 0x80 | 0x100;
        mnw2.agws = bl;
        mnw2.bmof = false;
        mnw2.bmog = bl;
        mnw2.blu(this.getGUID());
        mnw2.avf(false);
        mnw2.bjk(false);
        this.aab(mnw2);
    }

    private void aaa(int n, String string, int n2, boolean bl) {
        fed fed2 = (fed)this.MessageDelegator.aap(16656, this.GUID, this.jva);
        fed2.agwr = 1 | 2;
        fed2.agws = bl;
        fed2.agwt = !this.krl;
        fed2.NodeID = n;
        fed2.agwx = string;
        fed2.aja = n2;
        this.MessageDelegator.abd(fed2);
        this.ahs(bl);
    }

    private void aaa(fed fed2) {
        if ((fed2.agwr & 1) != 0) {
            if (fed2.agws) {
                if (!this.krf) {
                    if (this.krk) {
                        if (this.krh == 0) {
                            this.aag(0, false);
                        } else {
                            this.aaa(this.krh, this.kri, this.krj, false);
                        }
                        this.krk = false;
                    }
                    this.krf = true;
                    this.krg = fed2.aej();
                }
            } else {
                if (!this.krf) {
                    return;
                }
                this.krf = false;
            }
        } else if (!this.krf) {
            return;
        }
        mnw mnw2 = (mnw)this.MessageDelegator.aae(3841);
        mnw2.blu(this.getGUID());
        mnw2.avf(false);
        mnw2.bjk(false);
        mnw2.agwr = fed2.agwr;
        mnw2.agws = fed2.agws;
        mnw2.agwt = fed2.agwt;
        mnw2.agwu = fed2.agwu;
        mnw2.agwv = fed2.agwv;
        mnw2.agww = fed2.agww;
        if ((fed2.agwr & 1) == 1) {
            mnw2.agwr |= 0x80 | 0x100;
            mnw2.bmof = fed2.agws;
            mnw2.bmog = false;
        }
        this.aab(mnw2);
    }

    private void ahs(boolean bl) {
        mnv mnv2 = (mnv)this.MessageDelegator.aae(3848);
        mnv2.agwr = 1;
        mnv2.ahhx = bl;
        mnv2.blu(this.getGUID());
        mnv2.avf(false);
        mnv2.bjk(false);
        this.aab(mnv2);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            default: 
        }
        super.aab(n, object);
    }
}

