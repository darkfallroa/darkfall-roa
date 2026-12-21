// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

class oaw
extends JPanel {
    private Map bwnf = new HashMap();
    boolean bmph = false;
    boolean bwng = false;
    boolean bwnh = false;
    Point bwni = new Point(0, 0);
    float bwnj = 0.0f;
    final /* synthetic */ oac bwnk;

    public oaw(oac oac2) {
        this.bwnk = oac2;
        if (oac.bwlg == null) {
            try {
                oac.bwlg = ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/worldmap1024x1024.bmp"));
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.addMouseListener(new oax(this, oac2));
        this.addMouseWheelListener(new oay(this, oac2));
        this.addMouseMotionListener(new oaz(this, oac2));
    }

    void tha() {
        SFVector3 sFVector3;
        Point point;
        if ((this.bmph || this.bwng) && this.aac(point = this.akz(sFVector3 = this.aab(this.bwni)))) {
            if (!this.bwnk.bwkn.contains(point)) {
                if (this.bmph) {
                    this.bwnk.bwkn.add(point);
                    this.bwnk.tgp();
                    if (this.bwnk.bwln != null) {
                        this.bwnk.bwln.bvj(this.aad(point));
                    }
                }
            } else if (this.bwng) {
                this.bwnk.bwkn.remove(point);
                this.bwnk.tgp();
                if (this.bwnk.bwln != null) {
                    this.bwnk.bwln.bvk(this.aad(point));
                }
            }
        }
    }

    Point aky(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        Dimension dimension = this.getSize();
        int n = Math.min(dimension.width, dimension.height);
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.subtract(oac.Position);
        sFVector32.multiply(oac.Scale);
        int n2 = 32768;
        Point point = new Point();
        float f = 0.5f + sFVector32.x / (float)n2;
        float f2 = 0.5f + sFVector32.z / (float)n2;
        point.x = (int)(f *= (float)n);
        point.y = n - (int)(f2 *= (float)n);
        point.x += (dimension.width - n) / 2;
        point.y += (dimension.height - n) / 2;
        return point;
    }

    SFVector3 aab(Point point) {
        Dimension dimension = this.getSize();
        int n = Math.min(dimension.width, dimension.height);
        Point point2 = new Point(point.x, point.y);
        point2.x -= (dimension.width - n) / 2;
        point2.y -= (dimension.height - n) / 2;
        float f = point2.x;
        float f2 = n - point2.y;
        int n2 = 32768;
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (f / (float)n - 0.5f) * (float)n2;
        sFVector3.z = (f2 / (float)n - 0.5f) * (float)n2;
        sFVector3.y = 0.0f;
        sFVector3.multiply(1.0f / oac.Scale);
        sFVector3.add(oac.Position);
        return sFVector3;
    }

    Point akz(SFVector3 sFVector3) {
        Point point = new Point((int)(sFVector3.x / 1024.0f + 16.0f), (int)(sFVector3.z / 1024.0f + 16.0f));
        return point;
    }

    boolean aac(Point point) {
        return point.x >= 0 && point.y >= 0 && point.x < 32 && point.y < 32;
    }

    String aad(Point point) {
        if (point.x < 0 || point.y < 0 || point.x > 31 || point.y > 31) {
            return "None";
        }
        return SFDarkfallConfig.bqaz[point.x] + SFDarkfallConfig.bqba[31 - point.y];
    }

    private Rectangle aae(Point point) {
        SFVector3 sFVector3 = new SFVector3((point.x - 16) * 1024, 0.0f, (point.y - 15) * 1024);
        SFVector3 sFVector32 = new SFVector3((point.x - 15) * 1024, 0.0f, (point.y - 16) * 1024);
        Point point2 = this.aky(sFVector3);
        Point point3 = this.aky(sFVector32);
        return new Rectangle(point2.x, point2.y, point3.x - point2.x, point3.y - point2.y);
    }

    private void aaa(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6) {
        double d;
        float[] fArray = new float[]{2.0f};
        int n7 = (int)(oac.Scale > 10.0f ? oac.Scale / 20.0f : oac.Scale / 2.0f);
        BasicStroke basicStroke = new BasicStroke(n7, 0, 0, 10.0f);
        n5 = (int)((float)n5 * (oac.Scale / 4.0f));
        n6 = (int)((float)n6 * (oac.Scale / 4.0f));
        int n8 = n3 - n;
        int n9 = n4 - n2;
        double d2 = Math.sqrt(n8 * n8 + n9 * n9);
        double d3 = d = d2 - (double)n5;
        double d4 = n6;
        double d5 = -n6;
        double d6 = (double)n9 / d2;
        double d7 = (double)n8 / d2;
        double d8 = d * d7 - d4 * d6 + (double)n;
        d4 = d * d6 + d4 * d7 + (double)n2;
        d = d8;
        d8 = d3 * d7 - d5 * d6 + (double)n;
        d5 = d3 * d6 + d5 * d7 + (double)n2;
        d3 = d8;
        int[] nArray = new int[]{n3, (int)d, (int)d3};
        int[] nArray2 = new int[]{n4, (int)d4, (int)d5};
        Graphics2D graphics2D = (Graphics2D)graphics;
        float f = oac.Scale / 4.0f;
        graphics2D.setStroke(basicStroke);
        graphics.setColor(new Color(255, 255, 0, 255));
        graphics.setColor(new Color(0, 0, 0, 255));
        graphics.drawLine(n, n2, n3, n4);
        int n10 = (int)(4.0f * oac.Scale);
        graphics.setColor(new Color(0, 0, 0, 255));
        graphics.drawOval(n3 - n10 / 2, n4 - n10 / 2, n10, n10);
        graphics.setColor(new Color(255, 255, 0, 64));
        graphics.fillOval(n3 - n10 / 2, n4 - n10 / 2, n10, n10);
    }

    @Override
    public void paint(Graphics graphics) {
        Object object;
        int n;
        Rectangle rectangle;
        this.bwnk.bwmk = 0;
        Dimension dimension = this.getSize();
        graphics.setColor(new Color(40, 40, 40));
        graphics.fillRect(0, 0, dimension.width, dimension.height);
        Point point = this.aky(new SFVector3(-16384.0f, 0.0f, 16384.0f));
        Point point2 = this.aky(new SFVector3(16384.0f, 0.0f, -16384.0f));
        int n2 = point2.x - point.x;
        int n3 = point2.y - point.y;
        graphics.drawImage(oac.bwlg, point.x, point.y, n2, n3, null);
        SFVector3 sFVector3 = this.aab(new Point(0, dimension.height));
        SFVector3 sFVector32 = this.aab(new Point(dimension.width, 0));
        Point point3 = this.akz(sFVector3);
        Point point4 = this.akz(sFVector32);
        int n4 = point4.y - point3.y;
        if (oac.Scale > 15.0f || n4 < 7) {
            for (int i = point3.y; i <= point4.y; ++i) {
                for (int j = point3.x; j <= point4.x; ++j) {
                    this.aab(graphics, j, i);
                }
            }
        } else {
            Iterator iterator = this.bwnf.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                ((Image)entry.getValue()).flush();
                iterator.remove();
            }
        }
        for (Point point5 : this.bwnk.bwkn) {
            rectangle = this.aae(point5);
            graphics.setColor(new Color(255, 0, 0, 75));
            graphics.fillRect(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        }
        graphics.setColor(new Color(255, 0, 0));
        graphics.drawLine(dimension.width / 2 - 40, dimension.height / 2, dimension.width / 2 + 40, dimension.height / 2);
        graphics.drawLine(dimension.width / 2, dimension.height / 2 - 40, dimension.width / 2, dimension.height / 2 + 40);
        if (this.bwnk.bwku.isSelected()) {
            this.aab(graphics);
        }
        graphics.setColor(new Color(255, 255, 0, 40));
        SFVector3 sFVector33 = this.aab(this.bwni);
        Point point6 = this.akz(sFVector33);
        if (this.aac(point6)) {
            rectangle = this.aae(point6);
            graphics.fillRect(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        }
        this.bwnj = 1.0f;
        int n5 = Math.abs((int)(255.0 * Math.sin(this.bwnj)));
        Point point7 = this.aky(SFDarkfallConfig.sao());
        if (point7 != null) {
            graphics.setColor(new Color(255, 255, 255));
            graphics.fillOval(point7.x - 3, point7.y - 3, 10, 10);
        }
        this.bwnk.bwkm = null;
        for (n = 1; n < 65536; n <<= 1) {
            if ((this.bwnk.bwmh & n) == 0 || (object = this.bwnk.ebx(n)) == null) continue;
            for (int i = 0; i < ((Vector)object).size(); ++i) {
                oba object3 = (oba)((Vector)object).get(i);
                Point point5 = this.aky(object3.bwns);
                if (this.bwni.distance(point5) < 12.0) {
                    this.bwnk.bwkm = new Point(n, i);
                }
                if (object3.Radius > 0.0f) {
                    SFVector3 sFVector34 = new SFVector3(object3.bwns.x + object3.Radius, object3.bwns.y, object3.bwns.z);
                    Point point8 = this.aky(sFVector34);
                    int n6 = point8.x - point5.x;
                    graphics.setColor(new Color(0, 0, 255, 100));
                    graphics.fillOval(point5.x - n6, point5.y - n6, n6 * 2, n6 * 2);
                }
                if (this.bwnk.bwkx.containsKey(n)) {
                    Image image = (Image)this.bwnk.bwkx.get(n);
                    if (image != null) {
                        graphics.drawImage(image, point5.x - 4, point5.y - 8, null);
                    }
                } else if (object3.bwnr.contains("r_bindstone chaos")) {
                    graphics.setColor(new Color(255, 0, 0));
                    graphics.fillRect(point5.x - 3, point5.y - 3, 7, 7);
                } else if (object3.bwnr.contains("r_bindstone")) {
                    graphics.setColor(new Color(0, 0, 255));
                    graphics.fillRect(point5.x - 3, point5.y - 3, 7, 7);
                } else if (object3.oun != null && object3.oun.length > 0) {
                    graphics.setColor(new Color(0, 255, 0));
                    graphics.fillRect(point5.x - 3, point5.y - 3, 7, 7);
                } else {
                    graphics.setColor(new Color(214, 58, 255));
                    graphics.fillRect(point5.x - 3, point5.y - 3, 7, 7);
                }
                if (object3.DisplayName != null && this.bwnk.bwkv.isSelected()) {
                    graphics.setColor(new Color(0, 0, 0, 255));
                    graphics.drawString(object3.DisplayName, point5.x - 8, point5.y - 3);
                    graphics.setColor(new Color(255, 255, 255, 255));
                    graphics.drawString(object3.DisplayName, point5.x - 10, point5.y - 5);
                }
                if (object3.oun == null) continue;
                ++this.bwnk.bwmk;
                for (SFVector3 sFVector35 : object3.oun) {
                    Point point9 = this.aky(sFVector35);
                    this.aaa(graphics, point5.x, point5.y, point9.x, point9.y, 7, 7);
                }
            }
        }
        graphics.setColor(new Color(0, 0, 0, 150));
        graphics.fillRect(1, 1, 250, 120);
        graphics.setColor(new Color(0, 0, 0));
        this.aaa(graphics, 2, 2);
        graphics.setColor(new Color(255, 255, 0));
        this.aaa(graphics, 0, 0);
        graphics.setColor(new Color(255, 0, 0, 255));
        for (n = 0; n < 32; ++n) {
            object = this.aky(new SFVector3((n - 16) * 1024 + 400, 0.0f, 16384.0f));
            if (((Point)object).y < 0) {
                ((Point)object).y = 14;
            }
            graphics.drawString(SFDarkfallConfig.bqaz[n], ((Point)object).x, ((Point)object).y);
            object = this.aky(new SFVector3(-16400.0f, 0.0f, (n - 16) * 1024 + 400));
            if (((Point)object).x < 0) {
                ((Point)object).x = 4;
            }
            graphics.drawString(SFDarkfallConfig.bqba[31 - n], ((Point)object).x, ((Point)object).y);
        }
        if (this.bwnk.bwkm != null) {
            oba oba2 = (oba)((Vector)this.bwnk.bwmg.get(this.bwnk.bwkm.x)).get(this.bwnk.bwkm.y);
            if (oba2.bwnu != null && oba2.bwnu instanceof SFAISpawnpoint && (object = (SFAISpawnpoint)oba2.bwnu) != this.bwnk.bwlc) {
                this.bwnk.bwlc = object;
                this.bwnk.bwlb.clear();
                for (Map.Entry entry : ((SFAISpawnpoint)object).dia().entrySet()) {
                    this.bwnk.bwlb.add((String)entry.getKey() + ":" + String.valueOf(entry.getValue()) + "%");
                }
                this.bwnk.bwld.updateUI();
                this.bwnk.bwld.clearSelection();
                this.bwnk.bwld.setSelectedIndex(0);
            }
            if (oba2.bwnt != null) {
                graphics.setColor(new Color(255, 255, 255, 255));
                object = this.aky(oba2.bwns);
                for (int i = 0; i < oba2.bwnt.length; ++i) {
                    graphics.drawString(oba2.bwnt[i], ((Point)object).x, ((Point)object).y + 18 * i + 12);
                }
            }
        }
        if (this.bwnk.bwkm != null) {
            this.setCursor(Cursor.getPredefinedCursor(1));
        } else {
            this.setCursor(Cursor.getDefaultCursor());
        }
    }

    private void aaa(Graphics graphics, int n, int n2) {
        Object object;
        SFVector3 sFVector3 = this.aab(this.bwni);
        Object object2 = "none";
        if (this.bwnk.bwkm != null) {
            object = (oba)this.bwnk.ebx(this.bwnk.bwkm.x).get(this.bwnk.bwkm.y);
            object2 = ((oba)object).bwnr;
            if (((oba)object).bwnv.length() > 0) {
                object2 = (String)object2 + "(" + ((oba)object).bwnv + ")";
            }
            sFVector3.x = ((oba)object).bwns.x;
            sFVector3.y = ((oba)object).bwns.y;
            sFVector3.z = ((oba)object).bwns.z;
        }
        graphics.drawString("World Pos:" + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z, 10 + n, 20 + n2);
        graphics.drawString("Game Pos:" + SFDarkfallConfig.ajo(sFVector3).toString(), 10 + n, 40 + n2);
        graphics.drawString("Object:" + (String)object2, 10 + n, 60 + n2);
        object = this.akz(this.aab(this.bwni));
        String string = "none";
        string = this.aad((Point)object).toLowerCase();
        String string2 = "";
        Map map2 = SFGamelogicInfo.sdw();
        if (map2.containsKey(string)) {
            string2 = (String)map2.get(string);
        }
        graphics.drawString("Tile:" + string, 10 + n, 80 + n2);
        graphics.drawString(string2, 10 + n, 100 + n2);
        graphics.drawString("Portal Count: " + this.bwnk.bwmk, 10 + n, 120 + n2);
    }

    private void aab(Graphics graphics, int n, int n2) {
        if (n >= 0 && n < 32 && n2 >= 0 && n2 < 32) {
            String string = "./darkfall/data/dev/dfdata/worldbuilder/minimap-bmps2/" + this.aad(new Point(n, n2)) + ".png";
            Image image = null;
            if (!this.bwnf.containsKey(string)) {
                if (this.bwnf.size() > 100) {
                    Iterator iterator = this.bwnf.entrySet().iterator();
                    while (iterator.hasNext()) {
                        Map.Entry entry = iterator.next();
                        ((Image)entry.getValue()).flush();
                        iterator.remove();
                    }
                    return;
                }
                try {
                    image = ImageIO.read(new File(string));
                    this.bwnf.put(string, image);
                }
                catch (Exception exception) {}
            } else {
                image = (Image)this.bwnf.get(string);
            }
            Point point = this.aky(new SFVector3((n - 16) * 1024, 0.0f, (n2 - 15) * 1024));
            Point point2 = this.aky(new SFVector3((n - 16) * 1024 + 1024, 0.0f, (n2 - 15) * 1024 - 1024));
            int n3 = point2.x - point.x;
            int n4 = point2.y - point.y;
            graphics.drawImage(image, point.x, point.y, n3, n4, null);
        }
    }

    private void aab(Graphics graphics) {
        graphics.setColor(new Color(0, 255, 0, 128));
        for (int i = 0; i <= 32; ++i) {
            int n = (i - 16) * 1024;
            SFVector3 sFVector3 = new SFVector3(n, 0.0f, -16384.0f);
            SFVector3 sFVector32 = new SFVector3(n, 0.0f, 16384.0f);
            Point point = this.aky(sFVector3);
            Point point2 = this.aky(sFVector32);
            graphics.drawLine(point.x, point.y, point2.x, point2.y);
            sFVector3 = new SFVector3(-16384.0f, 0.0f, n);
            sFVector32 = new SFVector3(16384.0f, 0.0f, n);
            point = this.aky(sFVector3);
            point2 = this.aky(sFVector32);
            graphics.drawLine(point.x, point.y, point2.x, point2.y);
        }
    }
}

