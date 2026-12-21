// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Container;
import java.awt.Graphics;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;

public class oxc
extends JPanel {
    private BufferedImage byxu = null;
    BufferedImage bygo = null;
    private int[][] byxv = new int[32][32];
    private Point byxw = null;
    private Rectangle byxx = new Rectangle(0, 0, 512, 512);
    Color byhr = new Color(1, 0, 0);
    private Color byxy = new Color(1.0f, 0.0f, 0.0f, 0.3f);
    private boolean byxz = true;
    boolean byya = false;
    String byyb;
    private static final int byyc = 16;
    boolean byyd;
    Point byye = null;
    List byyf = ner.rzj();
    private boolean byyg = true;
    boolean byyh = false;
    private oxb byyi;

    public oxc() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        GroupLayout groupLayout = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 600, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 556, Short.MAX_VALUE));
    }

    private void tes() {
        try {
            this.byxu = ImageIO.read(new lqo(SFDarkfallConfig.bprh + "worldbuilder/worldmap512x512.jpg"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        oxe oxe2 = new oxe(this);
        oxf oxf2 = new oxf(this);
        this.addMouseListener(oxe2);
        this.addMouseMotionListener(oxf2);
        this.setBackground(Color.red);
        this.setBounds(this.byxx);
        oxd oxd2 = new oxd(this);
        new Thread(oxd2).start();
        this.repaint();
    }

    @Override
    public void paintComponent(Graphics graphics) {
        Graphics graphics2 = graphics.create();
        super.paintComponent(graphics2);
        if (this.byyd) {
            this.aad(graphics2);
        } else {
            this.aae(graphics2);
        }
        graphics2.dispose();
    }

    private void aad(Graphics graphics) {
        Serializable serializable;
        if (this.bygo == null) {
            serializable = new lqo(this.bwr(this.byyb));
            if (!serializable.exists()) {
                serializable = new lqo(SFDarkfallConfig.bprh + "worldbuilder/minimap_default.jpg");
            }
            try {
                this.bygo = ImageIO.read(serializable);
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                return;
            }
        }
        graphics.drawImage(this.bygo, 0, 0, this.getWidth(), this.getHeight(), this);
        serializable = graphics.getColor();
        graphics.setColor(Color.white);
        graphics.drawString(this.byyb, 60, 10);
        if (this.byyf != null && !this.byyf.isEmpty()) {
            for (SFMinimapMarker sFMinimapMarker : this.byyf) {
                graphics.setColor(sFMinimapMarker.tps());
                Point point = sFMinimapMarker.tpu();
                int n = (int)((double)sFMinimapMarker.tpx().width / 2.0);
                int n2 = (int)((double)sFMinimapMarker.tpx().height / 2.0);
                graphics.fillOval(point.x - n, point.y - n2, sFMinimapMarker.tpx().width, sFMinimapMarker.tpx().height);
            }
        }
        graphics.setColor((Color)serializable);
    }

    private void aae(Graphics graphics) {
        int n;
        int n2;
        graphics.drawImage(this.byxu, 0, 0, this);
        if (this.byxz) {
            for (n2 = 0; n2 < this.byxv.length; ++n2) {
                for (n = 0; n < this.byxv.length; ++n) {
                    if (this.byxv[n2][n] == 0) continue;
                    int n3 = n2 * 16;
                    int n4 = n * 16;
                    graphics.setColor(this.byxy);
                    graphics.fillRect(n3 + 0, n4 + 0, 16, 16);
                }
            }
        }
        if (this.byya && this.byxw != null) {
            n2 = this.byxw.x * 16;
            n = this.byxw.y * 16;
            graphics.setColor(this.byhr);
            graphics.drawRoundRect(n2 + 0, n + 0, 16, 16, 2, 2);
        }
    }

    private String bwr(String string) {
        String string2 = SFDarkfallConfig.bprh + "worldbuilder/minimap-bmps/gui_minimap_tile_";
        return string2 + string + ".jpg";
    }

    void aaa(Point point, boolean bl) {
        if (!this.byyg) {
            return;
        }
        int n = point.x / 16;
        int n2 = point.y / 16;
        if (n > 31 || n2 > 31 || n < 0 || n2 < 0) {
            return;
        }
        if (this.byyi != null && !this.byyi.akk(n, n2)) {
            return;
        }
        this.byxv[n][n2] = bl ? 1 : 0;
    }

    void aaj(Point point) {
        int n = point.x / 16;
        int n2 = point.y / 16;
        if (n > 31 || n2 > 31 || n < 0 || n2 < 0) {
            return;
        }
        if (!this.byyd) {
            this.byyb = SFDarkfallConfig.aag(new ngk(n, n2)).toLowerCase();
        }
        this.byxw = new Point(n, n2);
    }

    public String ttd() {
        return this.byyb;
    }

    public String gxm() {
        Object object = "";
        for (int i = 0; i < this.byxv.length; ++i) {
            for (int j = 0; j < this.byxv[i].length; ++j) {
                if (this.byxv[i][j] == 0) continue;
                object = (String)object + SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase() + ", ";
            }
        }
        return object;
    }

    public void mvn() {
        for (int i = 0; i < this.byxv.length; ++i) {
            for (int j = 0; j < this.byxv[i].length; ++j) {
                this.byxv[i][j] = 1;
            }
        }
    }

    public synchronized void tte() {
        for (int i = 0; i < this.byxv.length; ++i) {
            for (int j = 0; j < this.byxv[i].length; ++j) {
                this.byxv[i][j] = 0;
            }
        }
        this.byyf.clear();
    }

    public synchronized int[][] ttf() {
        return this.byxv;
    }

    public Point ttg() {
        return this.byye;
    }

    public List tth() {
        return this.byyf;
    }

    public void agk(List list) {
        this.byyf = list;
    }

    public void aak(Point point) {
        this.byye = point;
    }

    public boolean tti() {
        return this.byyg;
    }

    public void brm(boolean bl) {
        this.byyg = bl;
    }

    public boolean ttj() {
        return this.byyd;
    }

    public void brn(boolean bl) {
        this.byyd = bl;
    }

    public boolean ttk() {
        return this.byyh;
    }

    public void bro(boolean bl) {
        this.byyh = bl;
    }

    public void ttl() {
        this.removeMouseMotionListener(this.getMouseMotionListeners()[0]);
    }

    public void ttm() {
        this.removeMouseListener(this.getMouseListeners()[0]);
    }

    public void ttn() {
        this.addMouseListener(new oxg(this));
    }

    void aar(MouseEvent mouseEvent) {
        this.aaj(mouseEvent.getPoint());
    }

    public String ttc() {
        return this.byyb;
    }

    public void aaa(oxb oxb2) {
        this.byyi = oxb2;
    }
}

