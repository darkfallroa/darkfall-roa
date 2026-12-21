// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.util.List;
import java.util.Set;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class cq {
    private SFMinimapMarker$MarkerTypes dJ;
    private Color dK;
    private Color dL = new Color(50, 255, 50);
    private Color dM;
    private Point dN;
    private String dO;
    private final Dimension dP = new Dimension(8, 8);
    private final Dimension dQ = new Dimension(12, 12);
    private Dimension dR = this.dP;
    private float Radius = 10.0f;
    private SFVector3 dS;
    private String dT;
    private List dU = kvs.cgy();

    public Color bf() {
        return this.dK;
    }

    public void a(Color color) {
        this.dK = color;
    }

    public SFMinimapMarker$MarkerTypes bg() {
        return this.dJ;
    }

    public void a(SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes) {
        this.dJ = sFMinimapMarker$MarkerTypes;
    }

    public Point bh() {
        return this.dN;
    }

    public void a(Point point) {
        this.dN = point;
    }

    public String bi() {
        return this.dO;
    }

    public void m(String string) {
        this.dO = string;
    }

    public Dimension bj() {
        return this.dQ;
    }

    public Dimension getDefaultSize() {
        return this.dP;
    }

    public Dimension getSize() {
        return this.dR;
    }

    public void setSize(Dimension dimension) {
        this.dR = dimension;
    }

    public Color bk() {
        return this.dL;
    }

    public void b(Color color) {
        this.dL = color;
    }

    public Color bl() {
        return this.dM;
    }

    public void c(Color color) {
        this.dM = color;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public SFVector3 bm() {
        return this.dS;
    }

    public void b(SFVector3 sFVector3) {
        this.dS = sFVector3;
    }

    public String getObjectName() {
        return this.dT;
    }

    public void n(String string) {
        this.dT = string;
    }

    public List bn() {
        return this.dU;
    }

    public void a(Set set) {
        this.dU.clear();
        for (String string : set) {
            this.dU.add(string.replace("r_", ""));
        }
    }
}

