// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAICitizenStrollTactic$StrollState;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.util.SFVector3;

public class SFAICitizenStrollTactic
extends SFAITactic {
    private static final double cchz = 10.0;
    private static final double ccia = 30.0;
    private static final double ccib = 15.0;
    private static final double ccic = 1.0;
    private static final int ccid = 2;
    private static final double ccie = 6.0;
    private static final float ccif = 2.0f;
    private static final float ccig = 15.0f;
    private static final float ccih = 0.7f;
    private static final float ccii = 20.0f;
    private static final float ccij = 12.0f;
    private static final float ccik = 5.0f;
    private static final double ccil = 35.0;
    private static final double ccim = 2.5;
    private static final double ccin = 40.0;
    private static final double ccio = 90.0;
    private static final double ccip = 9.0;
    private static final float cciq = 30.0f;
    private static final float ccir = 18.0f;
    private static final float ccis = 12.0f;
    private static final double ccit = 25.0;
    private static final double cciu = 55.0;
    private static final double cciv = 0.7;
    private static final double cciw = 1.4;
    private static final float ccix = 0.12f;
    private static final float cciy = 20.0f;
    private static final float cciz = 55.0f;
    private SFAICitizenStrollTactic$StrollState ccja;
    private double ccjb;
    private double ccjc;
    private double ccjd;
    private SFAIMonsterTarget ccje;
    private double ccjf;
    private double ccjg;
    private boolean ccjh;
    private SFVector3 ccji;
    private boolean ccjj;
    private double ccjk = -1.0;
    private SFVector3 sjq;
    private double ccjl;
    private double ccjm;
    private int ccjn;
    private boolean ccjo;
    private SFVector3 ccjp;
    private SFVector3 ccjq;
    private double ccjr;
    private double ccjs;

    public SFAICitizenStrollTactic(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 15.0;
    }

    @Override
    public boolean ddu() {
        SFAIMonsterTarget sFAIMonsterTarget;
        this.ikg.cvf();
        this.ikg.cvl();
        double d = this.ikg.ctu().TotalTime;
        if (this.ccja == null) {
            this.ajt(d);
        }
        if ((sFAIMonsterTarget = this.ikg.ukt()) != null && sFAIMonsterTarget.dph() && this.ikg.uku() > this.ccjf) {
            this.ccjf = this.ikg.uku();
            this.ccje = sFAIMonsterTarget;
            this.ccjd = d + 9.0;
            if (this.ccja != SFAICitizenStrollTactic$StrollState.FLEEING) {
                this.ccja = SFAICitizenStrollTactic$StrollState.FLEEING;
                this.aju(d);
                return this.dfo();
            }
        }
        switch (this.ccja.ordinal()) {
            case 0: {
                if (d >= this.ccjd) {
                    this.ajt(d);
                    return this.dfo();
                }
                if (this.ikg.ctl().cyo()) {
                    return this.dfo();
                }
                if (this.dfs() || !this.ikg.ctl().cqx()) {
                    this.aju(d);
                    return this.dfo();
                }
                if (this.dfq()) {
                    return true;
                }
                if (this.ukw()) {
                    return true;
                }
                return this.dfo();
            }
            case 1: {
                cgf cgf2;
                if (!this.ccjj && this.ikg.cth() != null && !this.ikg.cth().aaa(this.ikg.ctu().getDayPeriod())) {
                    if (this.ikg.bcl(55.0f) == null) {
                        this.ccjj = true;
                        this.ikg.ahf("citizen turning in for the night");
                    }
                    return this.dfo();
                }
                if (this.ccjr > 0.0) {
                    if (d < this.ccjr && (cgf2 = this.ikg.bck(5.0f)) != null) {
                        if (d + 2.5 > this.ccjb) {
                            this.ccjb = d + 2.5;
                        }
                        if (this.ikg.ifr != null) {
                            this.ikg.ifr.acc(((SFAIMonster)cgf2).ctq().getPosition());
                        }
                        return this.dfo();
                    }
                    this.ccjr = 0.0;
                } else if (d >= this.ccjs && (cgf2 = this.ikg.bck(5.0f)) != null) {
                    this.ccjr = d + 35.0;
                    this.ccjs = d + SFAIConstants.aaf(40.0, 90.0);
                    if (this.ikg.ifr != null) {
                        this.ikg.ifr.acc(((SFAIMonster)cgf2).ctq().getPosition());
                    }
                    return this.dfo();
                }
                if (this.ikg.ifr != null) {
                    cgf2 = this.ikg.bcl(12.0f);
                    if (cgf2 != null) {
                        this.ikg.ifr.acc(((SFAIMonsterTarget)cgf2).getPosition());
                        if (this.ccjk < 0.0) {
                            this.ccjk = d + SFAIConstants.aaf(0.0, 55.0);
                        } else if (d >= this.ccjk) {
                            this.ikg.bcm(12.0f);
                            this.ccjk = d + SFAIConstants.aaf(25.0, 55.0);
                        }
                    } else if (this.ccjq != null) {
                        this.ikg.ifr.acc(this.ccjq);
                    }
                }
                if (d >= this.ccjb) {
                    this.ccja = SFAICitizenStrollTactic$StrollState.REQUESTING_PATH;
                }
                return this.dfo();
            }
            case 2: {
                SFVector3 sFVector3 = this.ikg.ctq().getPosition();
                SFVector3 sFVector32 = null;
                this.ccjq = null;
                for (int i = 0; sFVector32 == null && i < 4; ++i) {
                    SFVector3 sFVector33;
                    SFVector3 sFVector34;
                    SFVector3 sFVector35 = null;
                    SFVector3 sFVector36 = null;
                    if (SFAIConstants.dkw() < 0.7f && (sFVector34 = this.ikg.uks()) != null && (sFVector33 = this.ikg.aar(sFVector34, 20.0f)) != null && SFAICitizenStrollTactic.aaw(sFVector33, sFVector3) >= 12.0) {
                        sFVector35 = sFVector33;
                        sFVector36 = sFVector34;
                    }
                    if (sFVector35 == null) {
                        sFVector35 = this.ikg.ukr();
                    }
                    if (sFVector35 == null || i < 2 && this.ccjp != null && SFAICitizenStrollTactic.aaw(sFVector35, this.ccjp) < 15.0 || i < 2 && this.ccji != null && SFAICitizenStrollTactic.aaw(sFVector35, this.ccji) < 20.0) continue;
                    sFVector32 = sFVector35;
                    this.ccjq = sFVector36;
                }
                this.ccjp = null;
                if (sFVector32 == null) {
                    this.ajt(d);
                    return this.dfo();
                }
                this.ikg.aab(sFVector32, false);
                this.sjq = sFVector32;
                this.ccji = sFVector32;
                this.ccjh = SFAIConstants.dkw() < 0.12f;
                this.ccjl = SFAICitizenStrollTactic.aaw(sFVector32, sFVector3);
                this.ccjm = d;
                this.ccjn = 0;
                this.ccjo = false;
                this.ccjc = d + 15.0 + this.ccjl * 1.0;
                this.ccja = SFAICitizenStrollTactic$StrollState.WALKING;
                return this.dfo();
            }
            case 3: {
                if (d >= this.ccjc) {
                    this.ajt(d);
                    return this.dfo();
                }
                if (this.dfs()) {
                    this.ajt(d);
                    return this.dfo();
                }
                if (this.ikg.ctl().cyo()) {
                    return this.dfo();
                }
                if (!this.ikg.ctl().cqx()) {
                    this.ajt(d);
                    return this.dfo();
                }
                SFVector3 sFVector3 = this.ikg.ctq().getPosition();
                double d2 = SFAICitizenStrollTactic.aaw(this.sjq, sFVector3);
                if (d2 < this.ccjl - 2.0) {
                    this.ccjl = d2;
                    this.ccjm = d;
                } else if (d - this.ccjm >= 6.0) {
                    this.ccjp = sFVector3;
                    this.dfu();
                    this.ajt(d);
                    return this.dfo();
                }
                if (this.ukx()) {
                    this.uky();
                    if (!this.ccjo) {
                        ++this.ccjn;
                        this.ccjo = true;
                    }
                    if (this.ccjn >= 2) {
                        this.ccjp = sFVector3;
                        this.dfu();
                        this.ajt(d);
                        return this.dfo();
                    }
                } else {
                    this.ccjo = false;
                }
                if (this.dfq()) {
                    return true;
                }
                if (this.ccjh ? this.ukw() : this.dfm()) {
                    return true;
                }
                return this.dfo();
            }
        }
        return this.dfo();
    }

    private void ajt(double d) {
        if (this.ccjg <= 0.0) {
            this.ccjg = SFAIConstants.aaf(0.7, 1.4);
        }
        this.ccjb = d + SFAIConstants.aaf(10.0, 30.0) * this.ccjg;
        this.ccja = SFAICitizenStrollTactic$StrollState.PAUSING;
        this.ccjn = 0;
        this.ccjo = false;
        this.ccjr = 0.0;
    }

    private void aju(double d) {
        double d2;
        double d3;
        double d4;
        SFVector3 sFVector3;
        SFVector3 sFVector32 = this.ikg.ctq().getPosition();
        SFVector3 sFVector33 = null;
        if (this.ccje != null && sFVector32 != null && (sFVector3 = this.ccje.getPosition()) != null && (d4 = Math.sqrt((d3 = (double)(sFVector32.x - sFVector3.x)) * d3 + (d2 = (double)(sFVector32.z - sFVector3.z)) * d2)) > 0.01) {
            SFVector3 sFVector34 = new SFVector3((double)sFVector32.x + (d3 /= d4) * 30.0, (double)sFVector32.y, (double)sFVector32.z + (d2 /= d4) * 30.0);
            sFVector33 = this.ikg.aar(sFVector34, 18.0f);
        }
        if (sFVector33 == null) {
            sFVector33 = this.ikg.ukr();
        }
        if (sFVector33 == null) {
            this.ajt(d);
            return;
        }
        this.ikg.aab(sFVector33, false);
    }

    private static double aaw(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null || sFVector32 == null) {
            return 0.0;
        }
        double d = sFVector3.x - sFVector32.x;
        double d2 = sFVector3.z - sFVector32.z;
        return Math.sqrt(d * d + d2 * d2);
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "CITIZEN STROLL";
    }

    @Override
    public boolean ddy() {
        return false;
    }
}

