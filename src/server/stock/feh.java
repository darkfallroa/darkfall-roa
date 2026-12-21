// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFColorRGBA;

public class feh
extends hwv {
    private static final int fYJ = 0;
    private static final int fYK = 1;
    private static final int fYL = 2;
    private static final int Iw = 3;
    private static final aan[] fYM = new aan[]{new aan("r", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("g", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("b", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("a", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] fYN = new aan[]{new aan("r", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("g", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("b", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("a", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] fYO = new aan[]{new aan("r", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("g", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("b", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("a", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final int fYP = 0;
    private static final int fYQ = 1;
    private static final int fYR = 2;
    private static final int fYS = 3;
    private static final int fYT = 4;
    private static final int fYU = 5;
    private static final int fYV = 6;
    private static final int fYW = 7;
    private static final int fYX = 8;
    private static final int fYY = 9;
    private static final int fYZ = 10;
    private static final int fZa = 11;
    private static final int fZb = 12;
    private static final int fZc = 13;
    private static final int fZd = 14;
    private static final int fZe = 15;
    private static final int fZf = 16;
    private static final int fZg = 17;
    private static final int fZh = 18;
    private static final int fZi = 19;
    private static final int fZj = 20;
    private static final int fZk = 21;
    private static final int fZl = 22;
    private static final int fZm = 23;
    private static final int fZn = 24;
    protected static final int dwr = 25;
    private static final ezp[] eH = new ezp[]{new hyv(SFPlayerAccessLevelType.ADMIN, 0, "shape_mesh_objects", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 1, "shape_mesh_objects_visual_sg_sphere", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 2, "shape_mesh_objects_visual_sg_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 3, "shape_mesh_objects_visual_sg_sub_spheres", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 4, "shape_mesh_objects_collision_sg_sphere", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 5, "shape_mesh_objects_collision_dynamic_spheres", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 6, "shape_mesh_objects_collision_static_spheres", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 7, "shape_mesh_objects_collision_animated_influence_spheres", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 8, "shape_mesh_objects_collision_dynamic_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 9, "shape_mesh_objects_collision_static_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 10, "shape_mesh_objects_collision_animated_influence_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 11, "shape_animated_mesh_objects", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 12, "shape_animated_mesh_objects_visual_sg_sphere", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 13, "shape_animated_mesh_objects_visual_sg_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 14, "shape_animated_mesh_objects_collision_sg_sphere", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 15, "shape_animated_mesh_objects_collision_dynamic_spheres", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 16, "shape_animated_mesh_objects_collision_static_spheres", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 17, "shape_animated_mesh_objects_collision_animated_influence_spheres", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 18, "shape_animated_mesh_objects_collision_dynamic_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 19, "shape_animated_mesh_objects_collision_static_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 20, "shape_animated_mesh_objects_collision_animated_influence_box", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 21, "shape_linemesh_objects_visual_sg_sphere", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 22, "shape_particle_objects_visual_sg_sphere", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 23, "shape_renderbox_objects_visual_sg_sphere", false, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 24, "shape_3d_audio_objects", false, new hnz(false), eab.eNT)};
    private boolean Initialized;
    public static final ahr fZo = new ahr(feh.class, hwv.iDE, "ChatProxyShapeObjects", eH, null);

    public feh() {
        super(fZo);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "shape_modify_sphere_shape_color", eab.eNT, fYM);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "shape_modify_box_shape_color", eab.eNT, fYN);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "shape_modify_3d_audio_shape_color", eab.eNT, fYO);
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
                float f2 = ((koz)objectArray[0]).floatValue();
                float f3 = ((koz)objectArray[1]).floatValue();
                float f4 = ((koz)objectArray[2]).floatValue();
                float f5 = ((koz)objectArray[3]).floatValue();
                SFColorRGBA sFColorRGBA = new SFColorRGBA(f2, f3, f4, f5);
                fyz fyz2 = this.aNY();
                fyz2.haF = sFColorRGBA;
                fyz2.uV(0x1000000);
                this.MessageDelegator.a(fyz2);
                return;
            }
            case 1: {
                float f6 = ((koz)objectArray[0]).floatValue();
                float f7 = ((koz)objectArray[1]).floatValue();
                float f8 = ((koz)objectArray[2]).floatValue();
                float f9 = ((koz)objectArray[3]).floatValue();
                SFColorRGBA sFColorRGBA = new SFColorRGBA(f6, f7, f8, f9);
                fyz fyz3 = this.aNY();
                fyz3.haG = sFColorRGBA;
                fyz3.uV(0x2000000);
                this.MessageDelegator.a(fyz3);
                return;
            }
            case 2: {
                float f10 = ((koz)objectArray[0]).floatValue();
                float f11 = ((koz)objectArray[1]).floatValue();
                float f12 = ((koz)objectArray[2]).floatValue();
                float f13 = ((koz)objectArray[3]).floatValue();
                SFColorRGBA sFColorRGBA = new SFColorRGBA(f10, f11, f12, f13);
                maf maf2 = this.aNZ();
                maf2.lEO = sFColorRGBA;
                maf2.Mq(2);
                this.MessageDelegator.a(maf2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            case 0: {
                boolean bl2 = ((hnz)this.C(0)).booleanValue();
                fyz fyz2 = this.aNY();
                fyz2.hah = bl2;
                fyz2.uV(1);
                this.MessageDelegator.a(fyz2);
                break;
            }
            case 1: {
                boolean bl3 = ((hnz)this.C(1)).booleanValue();
                fyz fyz3 = this.aNY();
                fyz3.hai = bl3;
                fyz3.uV(2);
                this.MessageDelegator.a(fyz3);
                break;
            }
            case 2: {
                boolean bl4 = ((hnz)this.C(2)).booleanValue();
                fyz fyz4 = this.aNY();
                fyz4.haj = bl4;
                fyz4.uV(4);
                this.MessageDelegator.a(fyz4);
                break;
            }
            case 3: {
                boolean bl5 = ((hnz)this.C(3)).booleanValue();
                fyz fyz5 = this.aNY();
                fyz5.hak = bl5;
                fyz5.uV(8);
                this.MessageDelegator.a(fyz5);
                break;
            }
            case 4: {
                boolean bl6 = ((hnz)this.C(4)).booleanValue();
                fyz fyz6 = this.aNY();
                fyz6.hal = bl6;
                fyz6.uV(16);
                this.MessageDelegator.a(fyz6);
                break;
            }
            case 5: {
                boolean bl7 = ((hnz)this.C(5)).booleanValue();
                fyz fyz7 = this.aNY();
                fyz7.ham = bl7;
                fyz7.uV(32);
                this.MessageDelegator.a(fyz7);
                break;
            }
            case 6: {
                boolean bl8 = ((hnz)this.C(6)).booleanValue();
                fyz fyz8 = this.aNY();
                fyz8.han = bl8;
                fyz8.uV(64);
                this.MessageDelegator.a(fyz8);
                break;
            }
            case 7: {
                boolean bl9 = ((hnz)this.C(7)).booleanValue();
                fyz fyz9 = this.aNY();
                fyz9.hao = bl9;
                fyz9.uV(128);
                this.MessageDelegator.a(fyz9);
                break;
            }
            case 8: {
                boolean bl10 = ((hnz)this.C(8)).booleanValue();
                fyz fyz10 = this.aNY();
                fyz10.hap = bl10;
                fyz10.uV(256);
                this.MessageDelegator.a(fyz10);
                break;
            }
            case 9: {
                boolean bl11 = ((hnz)this.C(9)).booleanValue();
                fyz fyz11 = this.aNY();
                fyz11.haq = bl11;
                fyz11.uV(512);
                this.MessageDelegator.a(fyz11);
                break;
            }
            case 10: {
                boolean bl12 = ((hnz)this.C(10)).booleanValue();
                fyz fyz12 = this.aNY();
                fyz12.har = bl12;
                fyz12.uV(1024);
                this.MessageDelegator.a(fyz12);
                break;
            }
            case 11: {
                boolean bl13 = ((hnz)this.C(11)).booleanValue();
                fyz fyz13 = this.aNY();
                fyz13.has = bl13;
                fyz13.uV(2048);
                this.MessageDelegator.a(fyz13);
                break;
            }
            case 12: {
                boolean bl14 = ((hnz)this.C(12)).booleanValue();
                fyz fyz14 = this.aNY();
                fyz14.hat = bl14;
                fyz14.uV(4096);
                this.MessageDelegator.a(fyz14);
                break;
            }
            case 13: {
                boolean bl15 = ((hnz)this.C(13)).booleanValue();
                fyz fyz15 = this.aNY();
                fyz15.hau = bl15;
                fyz15.uV(8192);
                this.MessageDelegator.a(fyz15);
                break;
            }
            case 14: {
                boolean bl16 = ((hnz)this.C(14)).booleanValue();
                fyz fyz16 = this.aNY();
                fyz16.hav = bl16;
                fyz16.uV(16384);
                this.MessageDelegator.a(fyz16);
                break;
            }
            case 15: {
                boolean bl17 = ((hnz)this.C(15)).booleanValue();
                fyz fyz17 = this.aNY();
                fyz17.haw = bl17;
                fyz17.uV(32768);
                this.MessageDelegator.a(fyz17);
                break;
            }
            case 16: {
                boolean bl18 = ((hnz)this.C(16)).booleanValue();
                fyz fyz18 = this.aNY();
                fyz18.hax = bl18;
                fyz18.uV(65536);
                this.MessageDelegator.a(fyz18);
                break;
            }
            case 17: {
                boolean bl19 = ((hnz)this.C(17)).booleanValue();
                fyz fyz19 = this.aNY();
                fyz19.hay = bl19;
                fyz19.uV(131072);
                this.MessageDelegator.a(fyz19);
                break;
            }
            case 18: {
                boolean bl20 = ((hnz)this.C(18)).booleanValue();
                fyz fyz20 = this.aNY();
                fyz20.haz = bl20;
                fyz20.uV(262144);
                this.MessageDelegator.a(fyz20);
                break;
            }
            case 19: {
                boolean bl21 = ((hnz)this.C(19)).booleanValue();
                fyz fyz21 = this.aNY();
                fyz21.haA = bl21;
                fyz21.uV(524288);
                this.MessageDelegator.a(fyz21);
                break;
            }
            case 20: {
                boolean bl22 = ((hnz)this.C(20)).booleanValue();
                fyz fyz22 = this.aNY();
                fyz22.haB = bl22;
                fyz22.uV(0x100000);
                this.MessageDelegator.a(fyz22);
                break;
            }
            case 21: {
                boolean bl23 = ((hnz)this.C(21)).booleanValue();
                fyz fyz23 = this.aNY();
                fyz23.haC = bl23;
                fyz23.uV(0x200000);
                this.MessageDelegator.a(fyz23);
                break;
            }
            case 22: {
                boolean bl24 = ((hnz)this.C(22)).booleanValue();
                fyz fyz24 = this.aNY();
                fyz24.haD = bl24;
                fyz24.uV(0x400000);
                this.MessageDelegator.a(fyz24);
                break;
            }
            case 23: {
                boolean bl25 = ((hnz)this.C(23)).booleanValue();
                fyz fyz25 = this.aNY();
                fyz25.haE = bl25;
                fyz25.uV(0x800000);
                this.MessageDelegator.a(fyz25);
                break;
            }
            case 24: {
                boolean bl26 = ((hnz)this.C(23)).booleanValue();
                maf maf2 = this.aNZ();
                maf2.lEN = bl26;
                maf2.Mq(1);
                this.MessageDelegator.a(maf2);
                break;
            }
            default: {
                super.b(n2, object);
            }
        }
    }

    private fyz aNY() {
        fyz fyz2 = new fyz();
        fyz2.y(this.getGUID());
        fyz2.i(this.getGUID());
        return fyz2;
    }

    private maf aNZ() {
        maf maf2 = new maf();
        maf2.y(this.getGUID());
        maf2.i(this.getGUID());
        return maf2;
    }
}

