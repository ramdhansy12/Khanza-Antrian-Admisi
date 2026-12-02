package khanzacetakantrianloket;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JButton;

/** Tombol besar pilihan jenis pembayaran (layar sentuh / kiosk). */
final class KartuPilihan extends JButton {

    private final String judul;
    private final String kode;
    private final Color aksen;
    private final double s;
    private boolean hover;

    KartuPilihan(String judul, String kode, Color aksen, double skala) {
        this.judul = judul;
        this.kode = kode;
        this.aksen = aksen;
        this.s = skala;
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension((int) (420 * s), (int) (360 * s)));
        getAccessibleContext().setAccessibleName("Ambil antrian " + judul);
        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        Tema.halus(g);
        boolean tekan = getModel().isPressed();
        int m = (int) (14 * s);
        double x = m, y = m * 0.5 + (tekan ? 4 * s : 0), w = getWidth() - 2 * m, h = getHeight() - 2 * m - (tekan ? 4 * s : 0);
        double r = 34 * s;

        if (!tekan) {
            for (int i = 9; i >= 1; i--) {
                g.setColor(new Color(15, 42, 71, hover ? 7 : 5));
                g.fill(new RoundRectangle2D.Double(x - i * s, y + i * s * 0.9 - i * s * 0.2,
                        w + 2 * i * s, h + 2 * i * s * 0.3, r + i * s, r + i * s));
            }
        }
        Color a1 = hover ? aksen : aksen;
        Color a2 = hover ? aksen.darker() : aksen.darker();
        g.setPaint(new GradientPaint((float) x, (float) y, a1, (float) x, (float) (y + h), a2));
        g.fill(new RoundRectangle2D.Double(x, y, w, h, r, r));

        // hiasan lingkaran halus
        g.setColor(new Color(255, 255, 255, 24));
        g.fill(new Ellipse2D.Double(x + w * 0.52, y - h * 0.18, w * 0.7, w * 0.7));

        // lencana huruf
        double d = h * 0.34;
        double bx = x + (w - d) / 2, by = y + h * 0.10;
        g.setColor(Color.WHITE);
        g.fill(new Ellipse2D.Double(bx, by, d, d));
        g.setColor(aksen.darker());
        g.setFont(Tema.font(Font.BOLD, d * 0.60));
        FontMetrics fm = g.getFontMetrics();
        g.drawString(kode, (float) (bx + (d - fm.stringWidth(kode)) / 2),
                (float) (by + d / 2 + fm.getAscent() / 2 - fm.getDescent() / 2));

        // judul
        double ukuran = 54 * s;
        g.setFont(Tema.font(Font.BOLD, ukuran));
        while (g.getFontMetrics().stringWidth(judul) > w * 0.88 && ukuran > 16) {
            ukuran -= 2;
            g.setFont(Tema.font(Font.BOLD, ukuran));
        }
        fm = g.getFontMetrics();
        g.setColor(Color.WHITE);
        g.drawString(judul, (float) (x + (w - fm.stringWidth(judul)) / 2), (float) (y + h * 0.66));

        // keterangan
        String ket = "Sentuh untuk mengambil nomor";
        double uk2 = 26 * s;
        g.setFont(Tema.font(Font.PLAIN, uk2));
        while (g.getFontMetrics().stringWidth(ket) > w * 0.9 && uk2 > 12) {
            uk2 -= 1;
            g.setFont(Tema.font(Font.PLAIN, uk2));
        }
        fm = g.getFontMetrics();
        g.setColor(new Color(255, 255, 255, 215));
        g.drawString(ket, (float) (x + (w - fm.stringWidth(ket)) / 2), (float) (y + h * 0.78));

        // tombol "AMBIL"
        double pw = w * 0.5, ph = h * 0.11, px = x + (w - pw) / 2, py = y + h * 0.84;
        g.setColor(new Color(255, 255, 255, hover ? 255 : 235));
        g.fill(new RoundRectangle2D.Double(px, py, pw, ph, ph, ph));
        g.setColor(aksen.darker());
        g.setFont(Tema.font(Font.BOLD, 26 * s));
        fm = g.getFontMetrics();
        String t = "AMBIL ANTRIAN";
        g.drawString(t, (float) (px + (pw - fm.stringWidth(t)) / 2),
                (float) (py + ph / 2 + fm.getAscent() / 2 - fm.getDescent() / 2));
        g.dispose();
    }
}
