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

public class lfw
extends JPanel {
    private BufferedImage dba = null;
    private BufferedImage fIA = null;
    private int[][] lhN = new int[32][32];
    private Point dbc = null;
    private Rectangle dbe = new Rectangle(0, 0, 512, 512);
    private Color dK = new Color(1, 0, 0);
    private Color dbf = new Color(1.0f, 0.0f, 0.0f, 0.3f);
    private boolean dbh = true;
    private boolean dbb = false;
    private String lhO;
    private static final int dbi = 16;
    private boolean lhP;
    private Point lhQ = null;
    private List lhR = kvs.cgy();
    private boolean lhS = true;
    private boolean lhT = false;
    private ajs lhU;

    public lfw() {
        this.hf();
        this.it();
    }

    private void hf() {
        GroupLayout groupLayout = new GroupLayout((Container)this);
        this.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 600, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(0, 556, Short.MAX_VALUE));
    }

    private void it() {
        try {
            this.dba = ImageIO.read(new jtz(hip.igT + "worldbuilder/" + "worldmap512x512.jpg"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        kmr kmr2 = new kmr(this, null);
        htl htl2 = new htl(this, null);
        this.addMouseListener(kmr2);
        this.addMouseMotionListener(htl2);
        this.setBackground(Color.red);
        this.setBounds(this.dbe);
        cpw cpw2 = new cpw(this, null);
        new Thread(cpw2).start();
        this.repaint();
    }

    @Override
    public void paintComponent(Graphics graphics) {
        Graphics graphics2 = graphics.create();
        super.paintComponent(graphics2);
        if (this.lhP) {
            this.d(graphics2);
        } else {
            this.e(graphics2);
        }
        graphics2.dispose();
    }

    private void d(Graphics graphics) {
        Serializable serializable;
        if (this.fIA == null) {
            serializable = new jtz(this.ey(this.lhO));
            if (!serializable.exists()) {
                serializable = new jtz(hip.igT + "worldbuilder/" + "minimap_default.jpg");
            }
            try {
                this.fIA = ImageIO.read(serializable);
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                return;
            }
        }
        graphics.drawImage(this.fIA, 0, 0, this.getWidth(), this.getHeight(), this);
        serializable = graphics.getColor();
        graphics.setColor(Color.white);
        graphics.drawString(this.lhO, 60, 10);
        if (this.lhR != null && !this.lhR.isEmpty()) {
            for (cq cq2 : this.lhR) {
                graphics.setColor(cq2.bf());
                Point point = cq2.bh();
                int n2 = (int)((double)cq2.getSize().width / 2.0);
                int n3 = (int)((double)cq2.getSize().height / 2.0);
                graphics.fillOval(point.x - n2, point.y - n3, cq2.getSize().width, cq2.getSize().height);
            }
        }
        graphics.setColor((Color)serializable);
    }

    private void e(Graphics graphics) {
        int n2;
        int n3;
        graphics.drawImage(this.dba, 0, 0, this);
        if (this.dbh) {
            for (n3 = 0; n3 < this.lhN.length; ++n3) {
                for (n2 = 0; n2 < this.lhN.length; ++n2) {
                    if (this.lhN[n3][n2] == 0) continue;
                    int n4 = n3 * 16;
                    int n5 = n2 * 16;
                    graphics.setColor(this.dbf);
                    graphics.fillRect(n4 + 0, n5 + 0, 16, 16);
                }
            }
        }
        if (this.dbb && this.dbc != null) {
            n3 = this.dbc.x * 16;
            n2 = this.dbc.y * 16;
            graphics.setColor(this.dK);
            graphics.drawRoundRect(n3 + 0, n2 + 0, 16, 16, 2, 2);
        }
    }

    private String ey(String string) {
        String string2 = hip.igT + "worldbuilder/" + "minimap-bmps" + "/" + "gui_minimap_tile_";
        return string2 + string + ".jpg";
    }

    private void a(Point point, boolean bl2) {
        if (!this.lhS) {
            return;
        }
        int n2 = point.x / 16;
        int n3 = point.y / 16;
        if (n2 > 31 || n3 > 31 || n2 < 0 || n3 < 0) {
            return;
        }
        if (this.lhU != null && !this.lhU.t(n2, n3)) {
            return;
        }
        this.lhN[n2][n3] = bl2 ? 1 : 0;
    }

    private void d(Point point) {
        int n2 = point.x / 16;
        int n3 = point.y / 16;
        if (n2 > 31 || n3 > 31 || n2 < 0 || n3 < 0) {
            return;
        }
        if (!this.lhP) {
            this.lhO = hip.i(new o(n2, n3)).toLowerCase();
        }
        this.dbc = new Point(n2, n3);
    }

    public String clm() {
        return this.lhO;
    }

    public String cln() {
        String string = "";
        for (int i2 = 0; i2 < this.lhN.length; ++i2) {
            for (int i3 = 0; i3 < this.lhN[i2].length; ++i3) {
                if (this.lhN[i2][i3] == 0) continue;
                string = string + hip.i(new o(i2, i3)).toLowerCase() + ", ";
            }
        }
        return string;
    }

    public void selectAll() {
        for (int i2 = 0; i2 < this.lhN.length; ++i2) {
            for (int i3 = 0; i3 < this.lhN[i2].length; ++i3) {
                this.lhN[i2][i3] = 1;
            }
        }
    }

    public synchronized void clo() {
        for (int i2 = 0; i2 < this.lhN.length; ++i2) {
            for (int i3 = 0; i3 < this.lhN[i2].length; ++i3) {
                this.lhN[i2][i3] = 0;
            }
        }
        this.lhR.clear();
    }

    public synchronized int[][] clp() {
        return this.lhN;
    }

    public Point clq() {
        return this.lhQ;
    }

    public List clr() {
        return this.lhR;
    }

    public void bo(List list) {
        this.lhR = list;
    }

    public void k(Point point) {
        this.lhQ = point;
    }

    public boolean cls() {
        return this.lhS;
    }

    public void oH(boolean bl2) {
        this.lhS = bl2;
    }

    public boolean clt() {
        return this.lhP;
    }

    public void oI(boolean bl2) {
        this.lhP = bl2;
    }

    public boolean clu() {
        return this.lhT;
    }

    public void oJ(boolean bl2) {
        this.lhT = bl2;
    }

    public void clv() {
        this.removeMouseMotionListener(this.getMouseMotionListeners()[0]);
    }

    public void clw() {
        this.removeMouseListener(this.getMouseListeners()[0]);
    }

    public void clx() {
        this.addMouseListener(new dam(this, null));
    }

    private void t(MouseEvent mouseEvent) {
        this.d(mouseEvent.getPoint());
    }

    public String bSe() {
        return this.lhO;
    }

    public void a(ajs ajs2) {
        this.lhU = ajs2;
    }

    static /* synthetic */ void a(lfw lfw2, Point point) {
        lfw2.d(point);
    }

    static /* synthetic */ boolean a(lfw lfw2) {
        return lfw2.lhP;
    }

    static /* synthetic */ void a(lfw lfw2, Point point, boolean bl2) {
        lfw2.a(point, bl2);
    }

    static /* synthetic */ boolean a(lfw lfw2, boolean bl2) {
        lfw2.dbb = bl2;
        return lfw2.dbb;
    }

    static /* synthetic */ String a(lfw lfw2, String string) {
        lfw2.lhO = string;
        return lfw2.lhO;
    }

    static /* synthetic */ Point b(lfw lfw2, Point point) {
        lfw2.lhQ = point;
        return lfw2.lhQ;
    }

    static /* synthetic */ boolean b(lfw lfw2) {
        return lfw2.lhT;
    }

    static /* synthetic */ boolean b(lfw lfw2, boolean bl2) {
        lfw2.lhP = bl2;
        return lfw2.lhP;
    }

    static /* synthetic */ List c(lfw lfw2) {
        return lfw2.lhR;
    }

    static /* synthetic */ BufferedImage a(lfw lfw2, BufferedImage bufferedImage) {
        lfw2.fIA = bufferedImage;
        return lfw2.fIA;
    }

    static /* synthetic */ Color a(lfw lfw2, Color color) {
        lfw2.dK = color;
        return lfw2.dK;
    }

    static /* synthetic */ void a(lfw lfw2, MouseEvent mouseEvent) {
        lfw2.t(mouseEvent);
    }
}

