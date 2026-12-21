// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class aee
extends cgf
implements cgj {
    double avn = 0.3f;
    double avo = 0.0;
    boolean avp = true;
    SFColor avq = new SFColor(0.0f, 0.0f, 0.0f);
    SFColor avr = new SFColor(0.7f, 0.6f, 0.0f);
    double avs = 0.0;
    double avt = 0.3;
    double avu = 300.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.Active) {
            int n = this.ObserverObjects.size();
            for (int i = 0; i < n; ++i) {
                this.aaa(sFGameTime, (SFGUID)this.ObserverObjects.get(i));
            }
        }
    }

    private void aaa(SFGameTime sFGameTime, SFGUID sFGUID) {
        SFColor sFColor = this.aaa(sFGameTime.FrameTime);
        fyy fyy2 = (fyy)this.MessageDelegator.aap(1537, this.GUID, sFGUID);
        fyy2.cpt(268);
        fyy2.aaa(sFColor);
        this.avs += sFGameTime.FrameTime;
        if (this.avs > this.avt) {
            this.avs = 0.0;
            this.avu = 200.0 + (double)((float)(50.0 * Math.random()));
        }
        fyy2.setRange((float)this.avu);
        this.MessageDelegator.abd(fyy2);
    }

    SFColor aaa(double d) {
        if (this.avo == 0.0) {
            this.avp = true;
        } else if (this.avo == 1.0) {
            this.avp = false;
        }
        this.avo = this.avp ? (this.avo += d * this.avn) : (this.avo -= d * this.avn);
        if (this.avo >= 1.0) {
            this.avo = 1.0;
        } else if (this.avo <= 0.0) {
            this.avo = 0.0;
        }
        return this.aaa(this.avq, this.avr, (float)this.avo);
    }

    SFColor aaa(SFColor sFColor, SFColor sFColor2, float f) {
        SFColor sFColor3 = new SFColor();
        sFColor3.R = sFColor.R + f * (sFColor2.R - sFColor.R);
        sFColor3.G = sFColor.G + f * (sFColor2.G - sFColor.G);
        sFColor3.B = sFColor.B + f * (sFColor2.B - sFColor.B);
        return sFColor3;
    }
}

