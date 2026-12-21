// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.util.List;
import java.util.Set;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class SFMinimapMarker {
    private SFMinimapMarker$MarkerTypes byhq;
    private Color byhr;
    private Color byhs = new Color(50, 255, 50);
    private Color byht;
    private Point byhu;
    private String oum;
    private final Dimension byhv = new Dimension(8, 8);
    private final Dimension byhw = new Dimension(12, 12);
    private Dimension byhx = this.byhv;
    private float Radius = 10.0f;
    private SFVector3 byhy;
    private String ahx;
    private List byhz = ner.rzj();

    public Color tps() {
        return this.byhr;
    }

    public void aad(Color color) {
        this.byhr = color;
    }

    public SFMinimapMarker$MarkerTypes tpt() {
        return this.byhq;
    }

    public void aaa(SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes) {
        this.byhq = sFMinimapMarker$MarkerTypes;
    }

    public Point tpu() {
        return this.byhu;
    }

    public void aai(Point point) {
        this.byhu = point;
    }

    public String fum() {
        return this.oum;
    }

    public void amd(String string) {
        this.oum = string;
    }

    public Dimension tpv() {
        return this.byhw;
    }

    public Dimension tpw() {
        return this.byhv;
    }

    public Dimension tpx() {
        return this.byhx;
    }

    public void aab(Dimension dimension) {
        this.byhx = dimension;
    }

    public Color tpy() {
        return this.byhs;
    }

    public void aae(Color color) {
        this.byhs = color;
    }

    public Color tpz() {
        return this.byht;
    }

    public void aaf(Color color) {
        this.byht = color;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public SFVector3 tqa() {
        return this.byhy;
    }

    public void ala(SFVector3 sFVector3) {
        this.byhy = sFVector3;
    }

    public String abn() {
        return this.ahx;
    }

    public void aaj(String string) {
        this.ahx = string;
    }

    public List tqb() {
        return this.byhz;
    }

    public void abg(Set set2) {
        this.byhz.clear();
        for (String string : set2) {
            this.byhz.add(string.replace("r_", ""));
        }
    }
}

