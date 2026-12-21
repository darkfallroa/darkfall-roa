// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIPetTacticBase;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIPetTacticBase$FallState;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class qbm
extends SFAIPetTacticBase {
    private static final String cdew = "SFAIPetFollowTactic";
    private static final int cffc = 0;
    private static final int cffd = 1;
    private static final int cffe = 2;
    private static final int cfff = 3;
    private bdm cffh = null;
    private final SFVector2 cffi = new SFVector2();
    private String cffk = null;
    private String cffl = null;
    private int cffm = 0;
    private double cffn = 0.0;
    private static final int cjna = 64;
    private static final float cjnb = 0.5f;
    private static final float cjnc = 12.0f;
    private final SFVector3[] cjnd = new SFVector3[64];
    private int cjne = 0;
    private int cjnf = 0;
    private float cjng = 0.0f;
    private float ccfl = 0.0f;
    private float ccfm = 0.0f;
    private float ccfn = 0.0f;
    private boolean cjnh = false;
    private float cjni = 0.0f;
    private boolean cjnj = false;
    private double cjnk = 0.0;
    private boolean cjnl = false;
    private float cjnm = 0.0f;
    private double cjnn = 0.0;
    private double cjno = 0.0;
    private float cjnp = 0.0f;
    private int cffp = 0;
    private double cffr = 0.0;
    private int cjnq = 0;
    private double cjnr = 0.0;
    private boolean cjns = false;
    private int cfft = 0;
    private final rlq cmir = new rlq();
    private double cmis = -1.0;
    private boolean cjnt = false;

    public qbm(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvl();
        if (this.ikg.ifr == null) {
            return false;
        }
        double d = this.ikg.ctu().TotalTime;
        if (!this.ikg.cte().cye() || this.ikg.cte().cbw() == null) {
            if (this.cffh != null) {
                this.aaa(null, false, d);
                this.aag(1, d);
                return true;
            }
            this.aaa(null, this.ikg.getPosition(), cdew);
            return false;
        }
        this.dfw();
        SFVector3 sFVector3 = this.ikg.cte().cbw();
        if (this.ikg.amp(sFVector3)) {
            if (this.cffh != null) {
                this.aaa(null, false, d);
            } else {
                this.ikg.stop();
            }
            return true;
        }
        if (this.ikg.wny()) {
            this.cffp = 0;
        }
        if (this.cffh != null) {
            this.aac("terrain-glide disabled: engine custody everywhere", d);
        }
        return this.aaf(sFVector3, d);
    }

    private boolean aaf(SFVector3 sFVector3, double d) {
        SFAIPetTacticBase$FallState sFAIPetTacticBase$FallState;
        float f = this.ikg.cte().cxv();
        SFVector3 sFVector32 = this.ikg.getPosition();
        String string = qbm.alq(sFVector32);
        if (string != null && !string.equals(this.cffl)) {
            this.cffl = string;
            this.cffm = 0;
            this.cffn = d;
        }
        this.aad(f, d);
        if (this.aaa(sFVector3, sFVector32, cdew)) {
            ++this.cffm;
            if (string != null && this.cffm >= 2) {
                quh.cet(string);
            }
            return true;
        }
        if (string != null && this.cffm == 0 && sFVector32 != null && d - this.cffn > 3.0 && quf.aah(sFVector32, d) != -3.4028235E38f && sFVector3.y - sFVector32.y < 10.0f) {
            quh.ceu(string);
        }
        if ((sFAIPetTacticBase$FallState = this.aaa(sFVector3, sFVector32, d, cdew)) == SFAIPetTacticBase$FallState.GIVE_UP) {
            return false;
        }
        boolean bl = sFAIPetTacticBase$FallState == SFAIPetTacticBase$FallState.RESCUE;
        boolean bl2 = this.bcp(f);
        if (bl2 || this.aae(f, d) || bl) {
            if (this.aad(d, bl)) {
                this.aaa(sFVector3, sFVector32, f, d);
                return true;
            }
            this.aaa(cdew, bl, bl2, f, sFVector3, d);
            this.ikg.aaa("pet catch-up", this.alj(sFVector3), -1, false);
            this.ajw(d);
            return true;
        }
        this.aaa(sFVector3, sFVector32, f, d);
        return true;
    }

    private void aaa(SFVector3 sFVector3, SFVector3 sFVector32, float f, double d) {
        if (sFVector32 == null || !qbt.ezp(this.ikg.getResourceType())) {
            this.bco(f);
            return;
        }
        double d2 = this.cmis < 0.0 ? 0.0 : d - this.cmis;
        this.cmis = d;
        this.cmir.aaa(sFVector3.x, sFVector3.z, d2, sFVector32.x, sFVector32.z);
        int n = this.cmir.acq(sFVector32.x, sFVector32.z);
        if (n == 0) {
            if (this.cmir.wyx()) {
                this.ikg.ifr.acc(new SFVector3(this.cmir.wzb(), sFVector32.y, this.cmir.wzc()));
            } else {
                this.ikg.ifr.dct();
            }
            this.ikg.stop();
            return;
        }
        this.ikg.ifr.acc(new SFVector3(this.cmir.wzb(), sFVector32.y, this.cmir.wzc()));
        if (n == 3) {
            this.ikg.ifr.agq(true);
        } else if (n == 2) {
            this.ikg.ifr.agq(false);
        } else {
            this.ikg.ifr.ddj();
        }
    }

    private void bco(float f) {
        if (this.cdfu) {
            if (f <= 4.0f) {
                this.ikg.ifr.dct();
                this.ikg.stop();
                return;
            }
            this.cdfu = false;
        } else if (f <= 2.5f) {
            this.cdfu = true;
            this.ikg.ifr.dct();
            this.ikg.stop();
            return;
        }
        this.ikg.ifr.dct();
        if (f > 10.5f) {
            this.ikg.ifr.agq(true);
        } else if (f > 7.0f) {
            this.ikg.ifr.agq(false);
        } else {
            this.ikg.ifr.ddj();
        }
    }

    private boolean aag(SFVector3 sFVector3, double d) {
        boolean bl;
        float f;
        SFVector3 sFVector32 = this.cffh.getPosition();
        SFVector3 sFVector33 = this.ikg.getPosition();
        if (sFVector33 != null && sFVector32.y - sFVector33.y > 10.0f) {
            nhv.aav(3, cdew, "execute() pet " + String.valueOf(this.ikg.ctc()) + " engine body is " + (sFVector32.y - sFVector33.y) + "m below the glide (glide=" + String.valueOf(sFVector32) + " engine=" + String.valueOf(sFVector33) + "); the positional stream is not holding it.");
            this.aac("engine body diverged below the glide", d);
            return true;
        }
        float f2 = quf.aah(sFVector3, d);
        if (f2 != -3.4028235E38f && sFVector3.y < f2 - 3.0f) {
            this.aac("owner went below the terrain surface", d);
            return true;
        }
        String string = qbm.alq(sFVector32);
        if (string == null || !string.equals(this.cffk) && !quh.ces(string)) {
            this.aac("crossed onto tile " + string, d);
            return true;
        }
        if (!string.equals(this.cffk)) {
            bfw bfw2 = quf.aai(sFVector32, d);
            if (bfw2 == null) {
                this.aaa(null, false, d);
                this.aag(1, d);
                return true;
            }
            this.cffh = this.aaa(bfw2, sFVector32.createCopy(), this.cffh.dci());
            this.cffk = string;
        }
        if ((f = SFVector3.distance(sFVector32, sFVector3)) > 40.0f) {
            SFVector3 sFVector34 = this.alj(sFVector3);
            String string2 = qbm.alq(sFVector34);
            if (string2 == null || !quh.ces(string2)) {
                this.aac("outran across the seam to tile " + string2, d);
                return true;
            }
            bfw bfw3 = quf.aai(sFVector34, d);
            if (bfw3 == null) {
                this.aaa(null, false, d);
                this.aag(1, d);
                return true;
            }
            float f3 = bfw3.acl(sFVector34);
            sFVector34.y = f3 != -3.4028235E38f && f3 < sFVector3.y + 3.0f ? f3 : sFVector3.y;
            this.aaa(cdew, false, true, f, sFVector3, d);
            this.cffh = this.aaa(bfw3, sFVector34, this.cffh.dci());
            this.cffk = string2;
            this.cjnj = false;
            this.cjnh = false;
            this.cjng = 0.0f;
            this.ajw(d);
            this.cdfu = true;
            f = SFVector3.distance(this.cffh.getPosition(), sFVector3);
        }
        if (this.cdfu) {
            if (f <= 4.0f) {
                bl = false;
            } else {
                this.cdfu = false;
                bl = true;
            }
        } else if (f <= 2.5f) {
            this.cdfu = true;
            bl = false;
        } else {
            bl = true;
        }
        int n = 1;
        boolean bl2 = false;
        if (bl) {
            if (f > 10.5f) {
                this.cffh.abo(14.0);
                bl2 = true;
            } else {
                float f4 = this.cjns ? -1.0f : 1.0f;
                if (f > 7.0f + f4) {
                    this.cffh.abo(4.5);
                    bl2 = true;
                }
            }
            this.cjns = bl2;
            int n2 = n = bl2 ? 3 : 2;
            if (this.cjnl) {
                this.cffi.x = sFVector3.x;
                this.cffi.y = sFVector3.z;
            } else {
                this.aaa(sFVector32.x, sFVector32.z, this.cffi, sFVector3);
            }
            this.aaa(this.cffi, bl2, d, sFVector3);
        } else {
            this.aaa(null, false, d, sFVector3);
        }
        this.aag(n, d);
        return true;
    }

    private void amb(SFVector3 sFVector3) {
        float f;
        float f2;
        if (sFVector3 == null) {
            return;
        }
        if (this.cjnf > 0) {
            SFVector3 sFVector32 = this.cjnd[(this.cjne + 64 - 1) % 64];
            float f3 = sFVector3.x - sFVector32.x;
            float f4 = sFVector3.z - sFVector32.z;
            f2 = f3 * f3 + f4 * f4;
            if (f2 < 0.25f) {
                return;
            }
            f = sFVector3.y - sFVector32.y;
            float f5 = (float)Math.sqrt(f2);
            if (Math.abs(f) > 1.2f * f5 + 0.2f) {
                return;
            }
        }
        for (int i = 0; this.cjnf > 0 && i < 5; ++i) {
            int n = (this.cjne + 64 - 1) % 64;
            SFVector3 sFVector33 = this.cjnd[n];
            f2 = sFVector3.x - sFVector33.x;
            f = sFVector3.z - sFVector33.z;
            if (sFVector33.y <= sFVector3.y + 0.5f || f2 * f2 + f * f > 36.0f) break;
            this.cjne = n;
            --this.cjnf;
        }
        if (this.cjnd[this.cjne] == null) {
            this.cjnd[this.cjne] = new SFVector3();
        }
        this.cjnd[this.cjne].copyFrom(sFVector3);
        this.cjne = (this.cjne + 1) % 64;
        if (this.cjnf < 64) {
            ++this.cjnf;
        }
    }

    private float abk(float f, float f2, float f3) {
        float f4 = Float.MAX_VALUE;
        float f5 = Float.NaN;
        float f6 = Float.MAX_VALUE;
        float f7 = Float.NaN;
        int n = (this.cjne + 64 - 1) % 64;
        for (int i = 0; i < this.cjnf; ++i) {
            float f8;
            float f9;
            float f10;
            int n2 = (n - i + 64) % 64;
            SFVector3 sFVector3 = this.cjnd[n2];
            if (i + 1 < this.cjnf) {
                float f11;
                SFVector3 sFVector32 = this.cjnd[(n2 + 64 - 1) % 64];
                float f12 = sFVector3.x - sFVector32.x;
                float f13 = sFVector3.z - sFVector32.z;
                float f14 = f12 * f12 + f13 * f13;
                if (f14 > 16.0f || (f11 = sFVector3.y - sFVector32.y) * f11 > f14) continue;
                float f15 = 0.0f;
                if (f14 > 1.0E-4f) {
                    f15 = ((f - sFVector32.x) * f12 + (f2 - sFVector32.z) * f13) / f14;
                    if (f15 < 0.0f) {
                        f15 = 0.0f;
                    }
                    if (f15 > 1.0f) {
                        f15 = 1.0f;
                    }
                }
                float f16 = sFVector32.x + f12 * f15;
                float f17 = sFVector32.z + f13 * f15;
                f10 = sFVector32.y + (sFVector3.y - sFVector32.y) * f15;
                f9 = (f - f16) * (f - f16) + (f2 - f17) * (f2 - f17);
            } else {
                f10 = sFVector3.y;
                f9 = (f - sFVector3.x) * (f - sFVector3.x) + (f2 - sFVector3.z) * (f2 - sFVector3.z);
            }
            if (f9 > 144.0f) continue;
            if (f9 < f6) {
                f6 = f9;
                f7 = f10;
            }
            if (!((f8 = f10 + (float)Math.sqrt(f9)) < f4)) continue;
            f4 = f8;
            f5 = f10;
        }
        this.cjnt = f6 < 4.0f && Math.abs(f7 - f3) < 3.0f;
        return this.cjnt ? f7 : f5;
    }

    private boolean aaa(float f, float f2, SFVector2 sFVector2, SFVector3 sFVector3) {
        int n = -1;
        float f3 = 144.0f;
        int n2 = (this.cjne + 64 - 1) % 64;
        for (int i = 0; i < this.cjnf; ++i) {
            SFVector3 sFVector32 = this.cjnd[(n2 - i + 64) % 64];
            float f4 = f - sFVector32.x;
            float f5 = f2 - sFVector32.z;
            float f6 = f4 * f4 + f5 * f5;
            if (!(f6 < f3)) continue;
            f3 = f6;
            n = i;
        }
        if (n <= 0) {
            sFVector2.x = sFVector3.x;
            sFVector2.y = sFVector3.z;
            return n == 0;
        }
        SFVector3 sFVector33 = this.cjnd[(n2 - (n - 1) + 64) % 64];
        sFVector2.x = sFVector33.x;
        sFVector2.y = sFVector33.z;
        return true;
    }

    private void aaa(SFVector2 sFVector2, boolean bl, double d) {
        this.aaa(sFVector2, bl, d, null);
    }

    private void aaa(SFVector2 sFVector2, boolean bl, double d, SFVector3 sFVector3) {
        while (this.cffh.abr(d)) {
            if (sFVector2 == null) continue;
            this.cffh.aaa(sFVector2, bl);
        }
        SFVector3 sFVector32 = this.cffh.getPosition();
        if (sFVector3 != null) {
            float f;
            float f2;
            String string;
            float f3;
            float f4;
            this.amb(sFVector3);
            float f5 = quf.aaj(sFVector3, d);
            if (f5 == -3.4028235E38f) {
                this.cjnl = false;
            } else {
                f4 = sFVector3.y - f5;
                if (Math.abs(f4) < 2.5f) {
                    this.cjnl = true;
                    this.cjnm = f4;
                    this.cjnn = 0.0;
                } else if (this.cjnl) {
                    if (this.cjnn == 0.0) {
                        this.cjnn = d;
                    } else if (d - this.cjnn > 1.5) {
                        this.cjnl = false;
                    }
                }
            }
            float f6 = f4 = this.cjnl && quf.aai(sFVector32, d) == quf.aai(sFVector3, d) ? quf.aaj(sFVector32, d) : -3.4028235E38f;
            if (f4 != -3.4028235E38f) {
                this.cjnj = false;
                this.cjnh = false;
                this.cjng = 0.0f;
                this.cffh.dck();
                if (this.ikg.ctq() != null) {
                    this.ikg.ctq().afg(this.cffh.dci());
                    this.ikg.ctq().acd(this.cffh.getPosition().createCopy());
                }
                if (d - this.cjno > 2.0) {
                    nhv.aav(3, cdew, "glideY-diag pet " + String.valueOf(this.ikg.ctc()) + " src=PURE y=" + sFVector32.y + " ownerY=" + sFVector3.y + " bias=" + this.cjnm);
                    this.cjno = d;
                    this.cjnp = 0.0f;
                }
                return;
            }
            float f7 = this.abk(sFVector32.x, sFVector32.z, sFVector32.y);
            float f8 = sFVector32.x - sFVector3.x;
            float f9 = sFVector32.z - sFVector3.z;
            float f10 = Math.min(6.0f, Math.max(0.5f, (float)Math.sqrt(f8 * f8 + f9 * f9)));
            if (f4 != -3.4028235E38f) {
                f3 = f4 + Math.max(-1.2f, this.cjnm);
                string = "MAP";
            } else if (!Float.isNaN(f7)) {
                f3 = this.cjnt ? f7 : Math.min(Math.max(f7, sFVector3.y - f10), sFVector3.y + 3.0f);
                string = this.cjnt ? "TRAIL" : "CRUMB";
            } else if (f5 != -3.4028235E38f) {
                f3 = sFVector32.y + (sFVector3.y - f5);
                string = "BIAS";
            } else if (sFVector32.y > sFVector3.y + 3.0f) {
                f3 = sFVector3.y;
                string = "CAP";
            } else if (sFVector32.y < sFVector3.y - f10) {
                f3 = sFVector3.y - f10;
                string = "LIFT";
            } else {
                f3 = sFVector32.y;
                string = "HOLD";
            }
            if (!this.cjnj) {
                this.cjni = f3;
                this.cjnj = true;
            } else {
                double d2 = this.cjnk > 0.0 && d > this.cjnk ? d - this.cjnk : 0.0;
                f2 = (float)(5.0 * d2);
                f = (float)(12.0 * d2);
                float f11 = f3 - this.cjni;
                if (!(f11 > -0.15f) || !(f11 < 0.15f)) {
                    this.cjni = f11 > f2 ? (this.cjni += f2) : (f11 < -f ? (this.cjni -= f) : f3);
                }
            }
            this.cjnk = d;
            sFVector32.y = this.cjni;
            float f12 = sFVector32.x - this.ccfl;
            float f13 = sFVector32.z - this.ccfn;
            f2 = (float)Math.sqrt(f12 * f12 + f13 * f13);
            if (this.cjnh && f2 > 0.05f) {
                f = (float)Math.atan2(sFVector32.y - this.ccfm, f2);
                if (f > 0.7f) {
                    f = 0.7f;
                } else if (f < -0.7f) {
                    f = -0.7f;
                }
                this.cjng += 0.25f * (f - this.cjng);
            } else if (this.cjnh) {
                this.cjng *= 0.85f;
            }
            this.ccfl = sFVector32.x;
            this.ccfm = sFVector32.y;
            this.ccfn = sFVector32.z;
            this.cjnh = true;
            f = Math.abs(f3 - this.cjni);
            if (f > this.cjnp) {
                this.cjnp = f;
            }
            if (d - this.cjno > 2.0) {
                SFVector3 sFVector33 = this.ikg.getPosition();
                nhv.aav(3, cdew, "glideY-diag pet " + String.valueOf(this.ikg.ctc()) + " target=" + f3 + " applied=" + this.cjni + " src=" + string + (String)(this.cjnl ? " honest bias=" + this.cjnm : "") + " maxChurn2s=" + this.cjnp + " engineY=" + (sFVector33 != null ? sFVector33.y : Float.NaN) + " ownerY=" + sFVector3.y);
                this.cjno = d;
                this.cjnp = 0.0f;
            }
        }
        gdb gdb2 = (gdb)this.ikg.getMessageDelegator().aap(1039, this.ikg.getGUID(), this.ikg.ctc());
        gdb2.afva = 3;
        gdb2.Position = sFVector32.createCopy();
        gdb2.Rotation = new nir(this.cjng, this.cffh.dci(), 0.0f);
        gdb2.ipk = this.cffh.rgi();
        this.ikg.getMessageDelegator().abg(gdb2);
        if (this.ikg.ctq() != null) {
            this.ikg.ctq().afg(this.cffh.dci());
            this.ikg.ctq().acd(this.cffh.getPosition().createCopy());
        }
    }

    private bdm aaa(bfw bfw2, SFVector3 sFVector3, float f) {
        bdm bdm2 = new bdm(sFVector3, f, bfw2);
        bdm2.aaa(this.ikg.getMessageDelegator(), this.ikg.getGUID(), this.ikg.ctc());
        bdm2.abn(1.8f);
        bdm2.abo(4.5);
        bdm2.ago(true);
        bdm2.bug(false);
        return bdm2;
    }

    private boolean aaa(SFVector3 sFVector3, double d, String string) {
        if (sFVector3 == null) {
            return false;
        }
        bfw bfw2 = quf.aai(sFVector3, d);
        if (bfw2 == null) {
            return false;
        }
        this.ikg.stop();
        float f = bfw2.acl(sFVector3);
        SFVector3 sFVector32 = sFVector3.createCopy();
        if (f != -3.4028235E38f && f < sFVector3.y + 3.0f) {
            sFVector32.y = f;
        }
        this.cffh = this.aaa(bfw2, sFVector32, this.ikg.cte().cyk());
        this.cffk = string;
        this.cffp = 0;
        this.cjnq = 0;
        this.cjnj = false;
        this.cjnh = false;
        this.cjng = 0.0f;
        this.cen("taking terrain-glide custody on tile " + string);
        return true;
    }

    private void aac(String string, double d) {
        this.ikg.ifr.acd(this.cffh.getPosition().createCopy());
        this.cffh = null;
        this.una();
        this.cdfu = false;
        this.cffl = null;
        this.cffm = 0;
        this.cffn = d;
        this.cen("handing back to engine walking (" + string + ")");
    }

    private void aag(int n, double d) {
        if (n == this.cffp && d - this.cffr < 5.0) {
            return;
        }
        if (n != this.cffp && this.cffp != 0) {
            if (n != this.cjnq) {
                this.cjnq = n;
                this.cjnr = d;
                return;
            }
            if (d - this.cjnr < 0.3) {
                return;
            }
        }
        this.cjnq = n;
        this.cffp = n;
        this.cffr = d;
        switch (n) {
            case 2: {
                this.ikg.arj(983046);
                break;
            }
            case 3: {
                this.ikg.arj(0x10000E);
                break;
            }
            default: {
                this.ikg.arj(65539);
            }
        }
    }

    private static String alq(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        String string = SFDarkfallConfig.ajh(sFVector3);
        return string == null ? null : string.toLowerCase();
    }

    private void cen(String string) {
        if (this.cfft >= 8) {
            return;
        }
        ++this.cfft;
        nhv.aav(3, cdew, "execute() pet " + String.valueOf(this.ikg.ctc()) + " " + string + (this.cfft == 8 ? " (further glide transitions for this pet will not be logged)" : ""));
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.una();
        this.dfv();
    }

    @Override
    public String ddw() {
        return "PET_FOLLOW";
    }
}

