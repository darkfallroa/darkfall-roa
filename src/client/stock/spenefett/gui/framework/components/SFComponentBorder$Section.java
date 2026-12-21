// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentBorder$Section
extends kvo {
    public final SFComponentBorder$Section$STYLE ayyh;
    static final /* synthetic */ boolean ayyi;

    public SFComponentBorder$Section(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFComponentBorder$Section$STYLE sFComponentBorder$Section$STYLE) {
        super(kbr2, string, sFPoint, sFSize, sFComponentBorder$Section$STYLE.ayyk, sFComponentBorder$Section$STYLE.ayyl);
        this.ayyh = sFComponentBorder$Section$STYLE;
    }

    @Override
    public void lyq() {
        super.lyq();
        if (this.axfv.paf()) {
            if (this.ayyh.ayym == SFComponentBorder$Section$STYLE$BehaviorEnum.Move) {
                this.pik().pdc();
            }
        } else {
            switch (this.ayyh.ayym.ordinal()) {
                case 2: {
                    if (!ayyi && this.pik().pct()) {
                        throw new AssertionError();
                    }
                    if (!this.pik().aaa(this.ayyh.ayyj.getDirection())) break;
                    if (!ayyi && !this.pik().pct()) {
                        throw new AssertionError();
                    }
                    this.oxc();
                    break;
                }
                case 1: {
                    this.pik().pde();
                    break;
                }
            }
        }
    }

    @Override
    public void lxy() {
        if (this.axfv.pad()) {
            switch (this.ayyh.ayym.ordinal()) {
                case 2: {
                    if (!this.oxe()) break;
                    if (!ayyi && !this.pik().pct()) {
                        throw new AssertionError();
                    }
                    this.pik().aab(this.ayyh.ayyj.getDirection());
                    break;
                }
            }
        }
        super.lxy();
    }

    @Override
    public void lxz() {
        switch (this.ayyh.ayym.ordinal()) {
            case 2: {
                if (!this.oxe()) break;
                if (!ayyi && !this.pik().pct()) {
                    throw new AssertionError();
                }
                this.pik().pdd();
                if (!ayyi && this.pik().pct()) {
                    throw new AssertionError();
                }
                this.oxd();
                break;
            }
        }
        super.lxz();
    }

    @Override
    public SFCursor mpq() {
        switch (this.ayyh.ayym.ordinal()) {
            case 2: {
                return this.aac(this.ayyh.ayyj.getDirection());
            }
            case 1: {
                return this.axfv.axla;
            }
        }
        return this.axfv.axkn;
    }

    @Override
    public void mgl() {
        switch (this.ayyh.ayym.ordinal()) {
            case 2: {
                if (!ayyi && !this.pik().pct()) {
                    throw new AssertionError();
                }
                this.pik().pdd();
                if (!ayyi && this.pik().pct()) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    private SFCursor aac(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        switch (sFComponentBorder$DirectionEnum.ordinal()) {
            case 0: {
                return this.axfv.axks;
            }
            case 1: {
                return this.axfv.axkt;
            }
            case 2: {
                return this.axfv.axku;
            }
            case 3: {
                return this.axfv.axkv;
            }
            case 4: {
                return this.axfv.axkw;
            }
            case 5: {
                return this.axfv.axkx;
            }
            case 6: {
                return this.axfv.axky;
            }
            case 7: {
                return this.axfv.axkz;
            }
        }
        if (!ayyi) {
            throw new AssertionError((Object)sFComponentBorder$DirectionEnum);
        }
        return null;
    }

    private kku pik() {
        SFComponentBorder sFComponentBorder = (SFComponentBorder)this.ovj();
        return sFComponentBorder.ayxr;
    }

    static {
        ayyi = !SFComponentBorder.class.desiredAssertionStatus();
    }
}

