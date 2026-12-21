// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input;

public class SFInputDeviceObject {
    public static final int DEVOBJ_UNKNOWN = 0;
    public static final int DEVOBJ_XAXIS = 1;
    public static final int DEVOBJ_YAXIS = 2;
    public static final int DEVOBJ_ZAXIS = 3;
    public static final int DEVOBJ_RXAXIS = 4;
    public static final int DEVOBJ_RYAXIS = 5;
    public static final int DEVOBJ_RZAXIS = 6;
    public static final int DEVOBJ_SLIDER = 7;
    public static final int DEVOBJ_BUTTON = 8;
    public static final int DEVOBJ_KEY = 9;
    public static final int DEVOBJ_POV = 10;
    private int DeviceObjectType;
    private int Flags;
    private int Granularity;
    private int MaxForce;
    private int ForceResolution;
    private short CollectionNumber;
    private short DesignatorIndex;
    private short UsagePage;
    private int Dimension;
    private short Exponent;
    private String Name;
    private int ScanCode;
    private int Ascii;
    private int Type;
    private int Offset;
    private short Usage;

    public short getCollectionNumber() {
        return this.CollectionNumber;
    }

    public void setCollectionNumber(short s2) {
        this.CollectionNumber = s2;
    }

    public short getDesignatorIndex() {
        return this.DesignatorIndex;
    }

    public void setDesignatorIndex(short s2) {
        this.DesignatorIndex = s2;
    }

    public int getDeviceObjectType() {
        return this.DeviceObjectType;
    }

    public void setDeviceObjectType(int n2) {
        this.DeviceObjectType = n2;
    }

    public int getDimension() {
        return this.Dimension;
    }

    public void setDimension(int n2) {
        this.Dimension = n2;
    }

    public short getExponent() {
        return this.Exponent;
    }

    public void setExponent(short s2) {
        this.Exponent = s2;
    }

    public int getFlags() {
        return this.Flags;
    }

    public void setFlags(int n2) {
        this.Flags = n2;
    }

    public int getForceResolution() {
        return this.ForceResolution;
    }

    public void setForceResolution(int n2) {
        this.ForceResolution = n2;
    }

    public int getMaxForce() {
        return this.MaxForce;
    }

    public void setMaxForce(int n2) {
        this.MaxForce = n2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public short getUsagePage() {
        return this.UsagePage;
    }

    public void setUsagePage(short s2) {
        this.UsagePage = s2;
    }

    public int getAscii() {
        return this.Ascii;
    }

    public void setAscii(int n2) {
        this.Ascii = n2;
    }

    public int getScanCode() {
        return this.ScanCode;
    }

    public void setScanCode(int n2) {
        this.ScanCode = n2;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public int getOffset() {
        return this.Offset;
    }

    public void setOffset(int n2) {
        this.Offset = n2;
    }

    public short getUsage() {
        return this.Usage;
    }

    public void setUsage(short s2) {
        this.Usage = s2;
    }

    public int getGranularity() {
        return this.Granularity;
    }

    public void setGranularity(int n2) {
        this.Granularity = n2;
    }

    public String toString() {
        return "DeviceObjectType " + this.DeviceObjectType + " Flags " + this.Flags + " Granularity " + this.Granularity + " MaxForce " + this.MaxForce + " ForceResolution " + this.ForceResolution + " CollectionNumber " + this.CollectionNumber + " DesignatorIndex " + this.DesignatorIndex + " UsagePage " + this.UsagePage + " Dimension " + this.Dimension + " Exponent " + this.Exponent + " Name " + this.Name + " ScanCode " + this.ScanCode + " Ascii " + this.Ascii + " Type " + this.Type + " Offset " + this.Offset + " Usage " + this.Usage;
    }
}

