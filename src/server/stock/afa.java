// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class afa
extends esw
implements lct {
    double aou = 0.3f;
    double aov = 0.0;
    boolean aow = true;
    SFColor aox = new SFColor(0.0f, 0.0f, 0.0f);
    SFColor aoy = new SFColor(0.7f, 0.6f, 0.0f);
    double aoz = 0.0;
    double aoA = 0.3;
    double aoB = 300.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty() && this.Active) {
            int n2 = this.ObserverObjects.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a(sFGameTime, (SFGUID)this.ObserverObjects.get(i2));
            }
        }
    }

    private void a(SFGameTime sFGameTime, SFGUID sFGUID) {
        SFColor sFColor = this.y(sFGameTime.FrameTime);
        fcw fcw2 = (fcw)this.MessageDelegator.a(1537, this.GUID, sFGUID);
        fcw2.sD(268);
        fcw2.a(sFColor);
        this.aoz += sFGameTime.FrameTime;
        if (this.aoz > this.aoA) {
            this.aoz = 0.0;
            this.aoB = 200.0 + (double)((float)(50.0 * Math.random()));
        }
        fcw2.setRange((float)this.aoB);
        this.MessageDelegator.w(fcw2);
    }

    SFColor y(double d2) {
        if (this.aov == 0.0) {
            this.aow = true;
        } else if (this.aov == 1.0) {
            this.aow = false;
        }
        this.aov = this.aow ? (this.aov += d2 * this.aou) : (this.aov -= d2 * this.aou);
        if (this.aov >= 1.0) {
            this.aov = 1.0;
        } else if (this.aov <= 0.0) {
            this.aov = 0.0;
        }
        return this.a(this.aox, this.aoy, (float)this.aov);
    }

    SFColor a(SFColor sFColor, SFColor sFColor2, float f2) {
        SFColor sFColor3 = new SFColor();
        sFColor3.R = sFColor.R + f2 * (sFColor2.R - sFColor.R);
        sFColor3.G = sFColor.G + f2 * (sFColor2.G - sFColor.G);
        sFColor3.B = sFColor.B + f2 * (sFColor2.B - sFColor.B);
        return sFColor3;
    }
}

