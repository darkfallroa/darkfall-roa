// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFColorRGBA;

public class bkg
extends bja {
    private static final int khq = 0;
    private static final int khr = 1;
    private static final int khs = 2;
    private static final int kht = 3;
    private static final SFChatCommandParameter[] khu = new SFChatCommandParameter[]{new SFChatCommandParameter("r", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("g", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("b", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("a", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] khv = new SFChatCommandParameter[]{new SFChatCommandParameter("r", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("g", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("b", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("a", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] khw = new SFChatCommandParameter[]{new SFChatCommandParameter("r", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("g", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("b", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("a", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final int khx = 0;
    private static final int khy = 1;
    private static final int khz = 2;
    private static final int kia = 3;
    private static final int kib = 4;
    private static final int kic = 5;
    private static final int kid = 6;
    private static final int kie = 7;
    private static final int kif = 8;
    private static final int kig = 9;
    private static final int kih = 10;
    private static final int kii = 11;
    private static final int kij = 12;
    private static final int kik = 13;
    private static final int kil = 14;
    private static final int kim = 15;
    private static final int kin = 16;
    private static final int kio = 17;
    private static final int kip = 18;
    private static final int kiq = 19;
    private static final int kir = 20;
    private static final int kis = 21;
    private static final int kit = 22;
    private static final int kiu = 23;
    private static final int kiv = 24;
    protected static final int kiw = 25;
    private static final dao[] kix = new dao[]{new dap(SFPlayerAccessLevelType.ADMIN, 0, "shape_mesh_objects", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 1, "shape_mesh_objects_visual_sg_sphere", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 2, "shape_mesh_objects_visual_sg_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 3, "shape_mesh_objects_visual_sg_sub_spheres", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 4, "shape_mesh_objects_collision_sg_sphere", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 5, "shape_mesh_objects_collision_dynamic_spheres", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 6, "shape_mesh_objects_collision_static_spheres", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 7, "shape_mesh_objects_collision_animated_influence_spheres", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 8, "shape_mesh_objects_collision_dynamic_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 9, "shape_mesh_objects_collision_static_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 10, "shape_mesh_objects_collision_animated_influence_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 11, "shape_animated_mesh_objects", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 12, "shape_animated_mesh_objects_visual_sg_sphere", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 13, "shape_animated_mesh_objects_visual_sg_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 14, "shape_animated_mesh_objects_collision_sg_sphere", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 15, "shape_animated_mesh_objects_collision_dynamic_spheres", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 16, "shape_animated_mesh_objects_collision_static_spheres", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 17, "shape_animated_mesh_objects_collision_animated_influence_spheres", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 18, "shape_animated_mesh_objects_collision_dynamic_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 19, "shape_animated_mesh_objects_collision_static_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 20, "shape_animated_mesh_objects_collision_animated_influence_box", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 21, "shape_linemesh_objects_visual_sg_sphere", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 22, "shape_particle_objects_visual_sg_sphere", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 23, "shape_renderbox_objects_visual_sg_sphere", false, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 24, "shape_3d_audio_objects", false, new nek(false), nfb.bqdp)};
    private boolean Initialized;
    public static final bbf kiy = new bbf(bkg.class, bja.jtu, "ChatProxyShapeObjects", kix, null);

    public bkg() {
        super(kiy);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "shape_modify_sphere_shape_color", nfb.bqdp, khu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "shape_modify_box_shape_color", nfb.bqdp, khv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "shape_modify_3d_audio_shape_color", nfb.bqdp, khw);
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
                float f = ((nfu)objectArray[0]).sbe();
                float f2 = ((nfu)objectArray[1]).sbe();
                float f3 = ((nfu)objectArray[2]).sbe();
                float f4 = ((nfu)objectArray[3]).sbe();
                SFColorRGBA sFColorRGBA = new SFColorRGBA(f, f2, f3, f4);
                mff mff2 = this.dvh();
                mff2.bjqy = sFColorRGBA;
                mff2.dnl(0x1000000);
                this.MessageDelegator.aab(mff2);
                return;
            }
            case 1: {
                float f = ((nfu)objectArray[0]).sbe();
                float f5 = ((nfu)objectArray[1]).sbe();
                float f6 = ((nfu)objectArray[2]).sbe();
                float f7 = ((nfu)objectArray[3]).sbe();
                SFColorRGBA sFColorRGBA = new SFColorRGBA(f, f5, f6, f7);
                mff mff3 = this.dvh();
                mff3.bjqz = sFColorRGBA;
                mff3.dnl(0x2000000);
                this.MessageDelegator.aab(mff3);
                return;
            }
            case 2: {
                float f = ((nfu)objectArray[0]).sbe();
                float f8 = ((nfu)objectArray[1]).sbe();
                float f9 = ((nfu)objectArray[2]).sbe();
                float f10 = ((nfu)objectArray[3]).sbe();
                SFColorRGBA sFColorRGBA = new SFColorRGBA(f, f8, f9, f10);
                mep mep2 = this.dvi();
                mep2.bjhr = sFColorRGBA;
                mep2.dmo(2);
                this.MessageDelegator.aab(mep2);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            case 0: {
                boolean bl = ((nek)this.aqk(0)).rzh();
                mff mff2 = this.dvh();
                mff2.bjqa = bl;
                mff2.dnl(1);
                this.MessageDelegator.aab(mff2);
                break;
            }
            case 1: {
                boolean bl = ((nek)this.aqk(1)).rzh();
                mff mff3 = this.dvh();
                mff3.bjqb = bl;
                mff3.dnl(2);
                this.MessageDelegator.aab(mff3);
                break;
            }
            case 2: {
                boolean bl = ((nek)this.aqk(2)).rzh();
                mff mff4 = this.dvh();
                mff4.bjqc = bl;
                mff4.dnl(4);
                this.MessageDelegator.aab(mff4);
                break;
            }
            case 3: {
                boolean bl = ((nek)this.aqk(3)).rzh();
                mff mff5 = this.dvh();
                mff5.bjqd = bl;
                mff5.dnl(8);
                this.MessageDelegator.aab(mff5);
                break;
            }
            case 4: {
                boolean bl = ((nek)this.aqk(4)).rzh();
                mff mff6 = this.dvh();
                mff6.bjqe = bl;
                mff6.dnl(16);
                this.MessageDelegator.aab(mff6);
                break;
            }
            case 5: {
                boolean bl = ((nek)this.aqk(5)).rzh();
                mff mff7 = this.dvh();
                mff7.bjqf = bl;
                mff7.dnl(32);
                this.MessageDelegator.aab(mff7);
                break;
            }
            case 6: {
                boolean bl = ((nek)this.aqk(6)).rzh();
                mff mff8 = this.dvh();
                mff8.bjqg = bl;
                mff8.dnl(64);
                this.MessageDelegator.aab(mff8);
                break;
            }
            case 7: {
                boolean bl = ((nek)this.aqk(7)).rzh();
                mff mff9 = this.dvh();
                mff9.bjqh = bl;
                mff9.dnl(128);
                this.MessageDelegator.aab(mff9);
                break;
            }
            case 8: {
                boolean bl = ((nek)this.aqk(8)).rzh();
                mff mff10 = this.dvh();
                mff10.bjqi = bl;
                mff10.dnl(256);
                this.MessageDelegator.aab(mff10);
                break;
            }
            case 9: {
                boolean bl = ((nek)this.aqk(9)).rzh();
                mff mff11 = this.dvh();
                mff11.bjqj = bl;
                mff11.dnl(512);
                this.MessageDelegator.aab(mff11);
                break;
            }
            case 10: {
                boolean bl = ((nek)this.aqk(10)).rzh();
                mff mff12 = this.dvh();
                mff12.bjqk = bl;
                mff12.dnl(1024);
                this.MessageDelegator.aab(mff12);
                break;
            }
            case 11: {
                boolean bl = ((nek)this.aqk(11)).rzh();
                mff mff13 = this.dvh();
                mff13.bjql = bl;
                mff13.dnl(2048);
                this.MessageDelegator.aab(mff13);
                break;
            }
            case 12: {
                boolean bl = ((nek)this.aqk(12)).rzh();
                mff mff14 = this.dvh();
                mff14.bjqm = bl;
                mff14.dnl(4096);
                this.MessageDelegator.aab(mff14);
                break;
            }
            case 13: {
                boolean bl = ((nek)this.aqk(13)).rzh();
                mff mff15 = this.dvh();
                mff15.bjqn = bl;
                mff15.dnl(8192);
                this.MessageDelegator.aab(mff15);
                break;
            }
            case 14: {
                boolean bl = ((nek)this.aqk(14)).rzh();
                mff mff16 = this.dvh();
                mff16.bjqo = bl;
                mff16.dnl(16384);
                this.MessageDelegator.aab(mff16);
                break;
            }
            case 15: {
                boolean bl = ((nek)this.aqk(15)).rzh();
                mff mff17 = this.dvh();
                mff17.bjqp = bl;
                mff17.dnl(32768);
                this.MessageDelegator.aab(mff17);
                break;
            }
            case 16: {
                boolean bl = ((nek)this.aqk(16)).rzh();
                mff mff18 = this.dvh();
                mff18.bjqq = bl;
                mff18.dnl(65536);
                this.MessageDelegator.aab(mff18);
                break;
            }
            case 17: {
                boolean bl = ((nek)this.aqk(17)).rzh();
                mff mff19 = this.dvh();
                mff19.bjqr = bl;
                mff19.dnl(131072);
                this.MessageDelegator.aab(mff19);
                break;
            }
            case 18: {
                boolean bl = ((nek)this.aqk(18)).rzh();
                mff mff20 = this.dvh();
                mff20.bjqs = bl;
                mff20.dnl(262144);
                this.MessageDelegator.aab(mff20);
                break;
            }
            case 19: {
                boolean bl = ((nek)this.aqk(19)).rzh();
                mff mff21 = this.dvh();
                mff21.bjqt = bl;
                mff21.dnl(524288);
                this.MessageDelegator.aab(mff21);
                break;
            }
            case 20: {
                boolean bl = ((nek)this.aqk(20)).rzh();
                mff mff22 = this.dvh();
                mff22.bjqu = bl;
                mff22.dnl(0x100000);
                this.MessageDelegator.aab(mff22);
                break;
            }
            case 21: {
                boolean bl = ((nek)this.aqk(21)).rzh();
                mff mff23 = this.dvh();
                mff23.bjqv = bl;
                mff23.dnl(0x200000);
                this.MessageDelegator.aab(mff23);
                break;
            }
            case 22: {
                boolean bl = ((nek)this.aqk(22)).rzh();
                mff mff24 = this.dvh();
                mff24.bjqw = bl;
                mff24.dnl(0x400000);
                this.MessageDelegator.aab(mff24);
                break;
            }
            case 23: {
                boolean bl = ((nek)this.aqk(23)).rzh();
                mff mff25 = this.dvh();
                mff25.bjqx = bl;
                mff25.dnl(0x800000);
                this.MessageDelegator.aab(mff25);
                break;
            }
            case 24: {
                boolean bl = ((nek)this.aqk(23)).rzh();
                mep mep2 = this.dvi();
                mep2.bjhq = bl;
                mep2.dmo(1);
                this.MessageDelegator.aab(mep2);
                break;
            }
            default: {
                super.aab(n, object);
            }
        }
    }

    private mff dvh() {
        mff mff2 = new mff();
        mff2.blt(this.getGUID());
        mff2.blu(this.getGUID());
        return mff2;
    }

    private mep dvi() {
        mep mep2 = new mep();
        mep2.blt(this.getGUID());
        mep2.blu(this.getGUID());
        return mep2;
    }
}

