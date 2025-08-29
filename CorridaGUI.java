import javax.swing.*;
import java.awt.*;

public class CorridaGUI extends JPanel {

    private int[] posicoes = {0, 0, 0}; // posição X dos corredores
    private final int NUM_CORREDORES = 3;
    private Image[] bonecos; // imagens dos bonequinhos
    private boolean corridaAcabou = false;
    private String vencedor = "";

    public CorridaGUI() {
        
        bonecos = new Image[NUM_CORREDORES];
        bonecos[0] = new ImageIcon("boneco1.png").getImage();
        bonecos[1] = new ImageIcon("boneco2.png").getImage();
        bonecos[2] = new ImageIcon("boneco3.png").getImage();

        JFrame frame = new JFrame("Corrida de Bonequinhos");
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.setVisible(true);

       
        for (int i = 0; i < NUM_CORREDORES; i++) {
            int index = i;
            new Thread(() -> correr(index)).start();
        }
    }

    private synchronized void anunciarVencedor(int index) {
        if (!corridaAcabou) {
            corridaAcabou = true;
            vencedor = "🏆 O vencedor foi o Corredor " + (index + 1) + "!";
            System.out.println(vencedor);
            JOptionPane.showMessageDialog(this, vencedor);
        }
    }

    private void correr(int index) {
        while (posicoes[index] < getWidth() - 100 && !corridaAcabou) {
            posicoes[index] += (int)(Math.random() * 15); // avanço aleatório
            repaint();
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        anunciarVencedor(index);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // fundo da corrida
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(0, 0, getWidth(), getHeight());

        // linhas da pista
        g.setColor(Color.WHITE);
        for (int i = 0; i < NUM_CORREDORES; i++) {
            g.drawLine(0, 100 + i * 80, getWidth(), 100 + i * 80);
        }

        // desenhar bonequinhos
        for (int i = 0; i < NUM_CORREDORES; i++) {
            g.drawImage(bonecos[i], posicoes[i], 50 + i * 80, 60, 60, this);
        }

        // mostrar vencedor na tela
        if (corridaAcabou) {
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.setColor(Color.BLACK);
            g.drawString(vencedor, 200, 50);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CorridaGUI::new);
    }
}
