// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.awt.Color;
import java.io.Serializable;

public class SFColor
implements Serializable {
    public float R;
    public float G;
    public float B;

    public SFColor() {
        this.B = 1.0f;
        this.G = 1.0f;
        this.R = 1.0f;
    }

    public SFColor(SFColor sFColor) {
        this.R = sFColor.R;
        this.G = sFColor.G;
        this.B = sFColor.B;
    }

    public SFColor(Color color) {
        this.R = (float)color.getRed() / 255.0f;
        this.G = (float)color.getGreen() / 255.0f;
        this.B = (float)color.getBlue() / 255.0f;
    }

    public SFColor(float f2, float f3, float f4) {
        assert (f2 >= 0.0f && f2 <= 1.0f) : "Red color must be between 0 and 1!";
        assert (f3 >= 0.0f && f3 <= 1.0f) : "Green color must be between 0 and 1!";
        assert (f4 >= 0.0f && f4 <= 1.0f) : "Blue color must be between 0 and 1!";
        this.R = f2;
        this.G = f3;
        this.B = f4;
    }

    public Color getColorObject() {
        return new Color(this.R, this.G, this.B);
    }

    public lkp getSFVector4Object() {
        return new lkp(1.0f, this.R, this.G, this.B);
    }

    public void setR(float f2) {
        assert (f2 >= 0.0f && f2 <= 1.0f) : "Red color must be between 0 and 1!";
        this.R = f2;
    }

    public void setG(float f2) {
        assert (f2 >= 0.0f && f2 <= 1.0f) : "Green color must be between 0 and 1!";
        this.G = f2;
    }

    public void setB(float f2) {
        assert (f2 >= 0.0f && f2 <= 1.0f) : "Blue color must be between 0 and 1!";
        this.B = f2;
    }

    public float getR() {
        return this.R;
    }

    public float getG() {
        return this.G;
    }

    public float getB() {
        return this.B;
    }

    public String toString() {
        return "Color: Red[" + this.R + "], Green[" + this.G + "], Blue[" + this.B + "]";
    }

    public boolean equals(Object object) {
        if (object instanceof SFColor) {
            SFColor sFColor = (SFColor)object;
            if (this.R == sFColor.R && this.G == sFColor.G && this.B == sFColor.B) {
                return true;
            }
        } else if (object instanceof Color) {
            throw new NullPointerException("Unhandled check for equals in SFColor!!");
        }
        return false;
    }
}

