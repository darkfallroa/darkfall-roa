// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import spenefett.util.SFVector3;

class ikq
extends JPanel {
    private Map iVb = new HashMap();
    boolean fqy = false;
    boolean iVc = false;
    boolean iVd = false;
    Point iVe = new Point(0, 0);
    float iVf = 0.0f;
    final /* synthetic */ jyb ejd;

    public ikq(jyb jyb2) {
        this.ejd = jyb2;
        if (jyb.jUJ == null) {
            try {
                jyb.jUJ = ImageIO.read(new File("./darkfall/data/dev/dfdata/worldbuilder/worldmap1024x1024.bmp"));
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.addMouseListener(new vr(this, jyb2));
        this.addMouseWheelListener(new vt(this, jyb2));
        this.addMouseMotionListener(new vu(this, jyb2));
    }

    void bFP() {
        SFVector3 sFVector3;
        Point point;
        if ((this.fqy || this.iVc) && this.h(point = this.cs(sFVector3 = this.g(this.iVe)))) {
            if (!this.ejd.jUq.contains(point)) {
                if (this.fqy) {
                    this.ejd.jUq.add(point);
                    jyb.a(this.ejd);
                    if (jyb.b(this.ejd) != null) {
                        jyb.b(this.ejd).sw(this.i(point));
                    }
                }
            } else if (this.iVc) {
                this.ejd.jUq.remove(point);
                jyb.a(this.ejd);
                if (jyb.b(this.ejd) != null) {
                    jyb.b(this.ejd).sx(this.i(point));
                }
            }
        }
    }

    Point cr(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        Dimension dimension = this.getSize();
        int n2 = Math.min(dimension.width, dimension.height);
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.subtract(jyb.Position);
        sFVector32.multiply(jyb.Scale);
        int n3 = 32768;
        Point point = new Point();
        float f2 = 0.5f + sFVector32.x / (float)n3;
        float f3 = 0.5f + sFVector32.z / (float)n3;
        point.x = (int)(f2 *= (float)n2);
        point.y = n2 - (int)(f3 *= (float)n2);
        point.x += (dimension.width - n2) / 2;
        point.y += (dimension.height - n2) / 2;
        return point;
    }

    SFVector3 g(Point point) {
        Dimension dimension = this.getSize();
        int n2 = Math.min(dimension.width, dimension.height);
        Point point2 = new Point(point.x, point.y);
        point2.x -= (dimension.width - n2) / 2;
        point2.y -= (dimension.height - n2) / 2;
        float f2 = point2.x;
        float f3 = n2 - point2.y;
        int n3 = 32768;
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (f2 / (float)n2 - 0.5f) * (float)n3;
        sFVector3.z = (f3 / (float)n2 - 0.5f) * (float)n3;
        sFVector3.y = 0.0f;
        sFVector3.multiply(1.0f / jyb.Scale);
        sFVector3.add(jyb.Position);
        return sFVector3;
    }

    private Point cs(SFVector3 sFVector3) {
        Point point = new Point((int)(sFVector3.x / 1024.0f + 16.0f), (int)(sFVector3.z / 1024.0f + 16.0f));
        return point;
    }

    boolean h(Point point) {
        return point.x >= 0 && point.y >= 0 && point.x < 32 && point.y < 32;
    }

    private String i(Point point) {
        if (point.x < 0 || point.y < 0 || point.x > 31 || point.y > 31) {
            return "None";
        }
        return hip.ilr[point.x] + hip.ils[31 - point.y];
    }

    private Rectangle j(Point point) {
        SFVector3 sFVector3 = new SFVector3((point.x - 16) * 1024, 0.0f, (point.y - 15) * 1024);
        SFVector3 sFVector32 = new SFVector3((point.x - 15) * 1024, 0.0f, (point.y - 16) * 1024);
        Point point2 = this.cr(sFVector3);
        Point point3 = this.cr(sFVector32);
        return new Rectangle(point2.x, point2.y, point3.x - point2.x, point3.y - point2.y);
    }

    @Override
    public void paint(Graphics graphics) {
        int n2;
        int n3;
        Cloneable cloneable;
        Object object32;
        Object object2;
        Dimension dimension = this.getSize();
        graphics.setColor(new Color(40, 40, 40));
        graphics.fillRect(0, 0, dimension.width, dimension.height);
        Point point = this.cr(new SFVector3(-16384.0f, 0.0f, 16384.0f));
        Point point2 = this.cr(new SFVector3(16384.0f, 0.0f, -16384.0f));
        int n4 = point2.x - point.x;
        int n5 = point2.y - point.y;
        graphics.drawImage(jyb.jUJ, point.x, point.y, n4, n5, null);
        if (jyb.Scale > 10.0f) {
            object2 = this.g(new Point(0, dimension.height));
            object32 = this.g(new Point(dimension.width, 0));
            cloneable = this.cs((SFVector3)object2);
            Point point3 = this.cs((SFVector3)object32);
            for (int i2 = ((Point)cloneable).y; i2 <= point3.y; ++i2) {
                for (n3 = ((Point)cloneable).x; n3 <= point3.x; ++n3) {
                    this.d(graphics, n3, i2);
                }
            }
        }
        for (Object object32 : this.ejd.jUq) {
            cloneable = this.j((Point)object32);
            graphics.setColor(new Color(255, 0, 0, 75));
            graphics.fillRect(cloneable.x, cloneable.y, cloneable.width, cloneable.height);
        }
        graphics.setColor(new Color(255, 0, 0));
        graphics.drawLine(dimension.width / 2 - 40, dimension.height / 2, dimension.width / 2 + 40, dimension.height / 2);
        graphics.drawLine(dimension.width / 2, dimension.height / 2 - 40, dimension.width / 2, dimension.height / 2 + 40);
        if (this.ejd.jUx.isSelected()) {
            this.c(graphics);
        }
        graphics.setColor(new Color(255, 255, 0, 40));
        object2 = this.g(this.iVe);
        object32 = this.cs((SFVector3)object2);
        if (this.h((Point)object32)) {
            cloneable = this.j((Point)object32);
            graphics.fillRect(cloneable.x, cloneable.y, cloneable.width, cloneable.height);
        }
        this.iVf += 0.1f;
        int n6 = Math.abs((int)(255.0 * Math.sin(this.iVf)));
        this.ejd.jUp = null;
        for (n2 = 1; n2 < 65536; n2 <<= 1) {
            Vector vector;
            if ((this.ejd.jVd & n2) == 0 || (vector = jyb.a(this.ejd, n2)) == null) continue;
            for (n3 = 0; n3 < vector.size(); ++n3) {
                Object object;
                czz object5 = (czz)vector.get(n3);
                Point point3 = this.cr(object5.eiZ);
                if (this.iVe.distance(point3) < 12.0) {
                    this.ejd.jUp = new Point(n2, n3);
                }
                if (object5.Radius > 0.0f) {
                    object = new SFVector3(object5.eiZ.x + object5.Radius, object5.eiZ.y, object5.eiZ.z);
                    Point point4 = this.cr((SFVector3)object);
                    int n7 = point4.x - point3.x;
                    graphics.setColor(new Color(0, 0, 255, 100));
                    graphics.fillOval(point3.x - n7, point3.y - n7, n7 * 2, n7 * 2);
                }
                if (this.ejd.jUA.containsKey(n2)) {
                    object = (Image)this.ejd.jUA.get(n2);
                    if (object != null) {
                        graphics.drawImage((Image)object, point3.x - 4, point3.y - 8, null);
                    }
                } else {
                    graphics.setColor(new Color(255, n6, n6));
                    graphics.fillRect(point3.x - 3, point3.y - 3, 7, 7);
                }
                if (object5.DisplayName == null || !this.ejd.jUy.isSelected()) continue;
                graphics.setColor(new Color(0, 0, 0, 255));
                graphics.drawString(object5.DisplayName, point3.x - 8, point3.y - 3);
                graphics.setColor(new Color(255, 255, 255, 255));
                graphics.drawString(object5.DisplayName, point3.x - 10, point3.y - 5);
            }
        }
        graphics.setColor(new Color(0, 0, 0, 150));
        graphics.fillRect(1, 1, 250, 120);
        graphics.setColor(new Color(0, 0, 0));
        this.c(graphics, 2, 2);
        graphics.setColor(new Color(255, 255, 0));
        this.c(graphics, 0, 0);
        graphics.setColor(new Color(255, 0, 0, 255));
        for (n2 = 0; n2 < 32; ++n2) {
            Point point6 = this.cr(new SFVector3((n2 - 16) * 1024 + 400, 0.0f, 16384.0f));
            if (point6.y < 0) {
                point6.y = 14;
            }
            graphics.drawString(hip.ilr[n2], point6.x, point6.y);
            point6 = this.cr(new SFVector3(-16400.0f, 0.0f, (n2 - 16) * 1024 + 400));
            if (point6.x < 0) {
                point6.x = 4;
            }
            graphics.drawString(hip.ils[31 - n2], point6.x, point6.y);
        }
        if (this.ejd.jUp != null) {
            eal eal2;
            czz czz2 = (czz)((Vector)this.ejd.jVc.get(this.ejd.jUp.x)).get(this.ejd.jUp.y);
            if (czz2.ejb != null && czz2.ejb instanceof eal && (eal2 = (eal)czz2.ejb) != this.ejd.jUF) {
                this.ejd.jUF = eal2;
                this.ejd.jUE.clear();
                for (Map.Entry entry : eal2.ayG().entrySet()) {
                    this.ejd.jUE.add((String)entry.getKey() + ":" + entry.getValue() + "%");
                }
                this.ejd.jUG.updateUI();
                this.ejd.jUG.clearSelection();
                this.ejd.jUG.setSelectedIndex(0);
            }
            if (czz2.eja != null) {
                graphics.setColor(new Color(255, 255, 255, 255));
                Point point7 = this.cr(czz2.eiZ);
                for (int i3 = 0; i3 < czz2.eja.length; ++i3) {
                    graphics.drawString(czz2.eja[i3], point7.x, point7.y + 18 * i3 + 12);
                }
            }
        }
        if (this.ejd.jUp != null) {
            this.setCursor(Cursor.getPredefinedCursor(1));
        } else {
            this.setCursor(Cursor.getDefaultCursor());
        }
    }

    private void c(Graphics graphics, int n2, int n3) {
        Object object;
        SFVector3 sFVector3 = this.g(this.iVe);
        String string = "none";
        if (this.ejd.jUp != null) {
            object = (czz)jyb.a(this.ejd, this.ejd.jUp.x).get(this.ejd.jUp.y);
            string = ((czz)object).eiY;
            if (((czz)object).ejc.length() > 0) {
                string = string + "(" + ((czz)object).ejc + ")";
            }
            sFVector3.x = ((czz)object).eiZ.x;
            sFVector3.y = ((czz)object).eiZ.y;
            sFVector3.z = ((czz)object).eiZ.z;
        }
        graphics.drawString("World Pos:" + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z, 10 + n2, 20 + n3);
        graphics.drawString("Object:" + string, 10 + n2, 40 + n3);
        object = this.cs(this.g(this.iVe));
        String string2 = "none";
        string2 = this.i((Point)object).toLowerCase();
        String string3 = "";
        Map map2 = hsj.bwC();
        if (map2.containsKey(string2)) {
            string3 = (String)map2.get(string2);
        }
        graphics.drawString("Tile:" + string2, 10 + n2, 70 + n3);
        graphics.drawString(string3, 10 + n2, 90 + n3);
    }

    private void d(Graphics graphics, int n2, int n3) {
        if (n2 >= 0 && n2 < 32 && n3 >= 0 && n3 < 32) {
            String string = "./darkfall/data/dev/dfdata/worldbuilder/minimap-bmps2/" + this.i(new Point(n2, n3)) + ".bmp";
            Image image = null;
            if (!this.iVb.containsKey(string)) {
                if (this.iVb.size() > 300) {
                    return;
                }
                try {
                    image = ImageIO.read(new File(string));
                    this.iVb.put(string, image);
                }
                catch (Exception exception) {}
            } else {
                image = (Image)this.iVb.get(string);
            }
            Point point = this.cr(new SFVector3((n2 - 16) * 1024, 0.0f, (n3 - 15) * 1024));
            Point point2 = this.cr(new SFVector3((n2 - 16) * 1024 + 1024, 0.0f, (n3 - 15) * 1024 - 1024));
            int n4 = point2.x - point.x;
            int n5 = point2.y - point.y;
            graphics.drawImage(image, point.x, point.y, n4, n5, null);
        }
    }

    private void c(Graphics graphics) {
        graphics.setColor(new Color(0, 255, 0, 128));
        for (int i2 = 0; i2 <= 32; ++i2) {
            int n2 = (i2 - 16) * 1024;
            SFVector3 sFVector3 = new SFVector3(n2, 0.0f, -16384.0f);
            SFVector3 sFVector32 = new SFVector3(n2, 0.0f, 16384.0f);
            Point point = this.cr(sFVector3);
            Point point2 = this.cr(sFVector32);
            graphics.drawLine(point.x, point.y, point2.x, point2.y);
            sFVector3 = new SFVector3(-16384.0f, 0.0f, n2);
            sFVector32 = new SFVector3(16384.0f, 0.0f, n2);
            point = this.cr(sFVector3);
            point2 = this.cr(sFVector32);
            graphics.drawLine(point.x, point.y, point2.x, point2.y);
        }
    }

    static /* synthetic */ String a(ikq ikq2, Point point) {
        return ikq2.i(point);
    }

    static /* synthetic */ Point a(ikq ikq2, SFVector3 sFVector3) {
        return ikq2.cs(sFVector3);
    }
}

