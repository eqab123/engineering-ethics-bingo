import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class BingoCard{
    private static final int grid = 5;
    private static final String center = "center";

    public static void main(String[] args){
        ArrayList<String> bingoPrompts = new ArrayList<>();

        String phrases = "SEEBingo.txt";
        String stamp = "seeLogo.png";
        String free = "FreeSpace.png";
        try(Scanner scanner = new Scanner(new File(phrases))){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine().trim();
                if(!line.isEmpty()){
                    bingoPrompts.add(line);
                }
            }
        } 
        catch (FileNotFoundException e){
            System.out.println("File not found!");
            return;
        }
        Collections.shuffle(bingoPrompts);

        System.out.println("Number of prompts: " + bingoPrompts.size());

        SwingUtilities.invokeLater(() -> {
            JFrame board = new JFrame("Bingo Card");
            board.setSize(750, 750);
            board.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            board.setLayout(new GridLayout(grid, grid));
            board.getContentPane().setBackground(new Color(240, 240, 240));

            String[][] card = new String[grid][grid];

            int promptIndex = 0;

            ImageIcon originalLogo = new ImageIcon("seeLogo.png");
            final Image logo = originalLogo.getImage();

            for(int i = 0; i < grid; i++){
                for(int j = 0; j < grid; j++){
                    if(i == 2 && j == 2){
                        card[i][j] = center;
                    }
                    else{
                        card[i][j] = bingoPrompts.get(promptIndex);
                        promptIndex++;
                    }
                }
            }

            for(int i = 0; i < grid; i++){
                for (int j = 0; j < grid; j++){
                    StampButton button;

                    if(card[i][j].equals(center)) {
                        ImageIcon icon = new ImageIcon(free);
                        Image image = icon.getImage().getScaledInstance(
                            150, 150, Image.SCALE_SMOOTH
                        );

                        button = new StampButton("", logo);
                        button.setIcon(new ImageIcon(image));
                        button.setBackground(new Color(239, 170, 99));
                    }
                    else {
                        button = new StampButton(
                            "<html><div style='width: 90px; text-align: center;'>"
                            + card[i][j] +
                            "</div></html>",
                            logo
                        );

                        button.setFont(new Font("Times New Roman", Font.BOLD, 14));

                        if((i + j) % 2 == 0) {
                            button.setBackground(new Color(239, 170, 99));
                        }
                        else {
                            button.setBackground(new Color(216, 213, 149));
                        }
                    }

                    button.setOpaque(true);
                    button.setFocusPainted(false);
                    button.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                    button.addActionListener(e -> {
                        button.toggleStamp();
                    });

                    board.add(button);
                }
            }
            board.setVisible(true);
        });
    }
}


class StampButton extends JButton {
    private Image stamp;
    private boolean stamped = false;
    private double rotation = 0;

    StampButton(String text, Image stamp) {
        super(text);
        this.stamp = stamp;
    }

    public void toggleStamp() {
        stamped = !stamped;

        if(stamped) {
            // Random rotation between -15 and +15 degrees
            rotation = Math.toRadians(
                -15 + Math.random() * 30
            );
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if(stamped) {
            Graphics2D g2 = (Graphics2D) g.create();

            // Rotate around the center of the button
            g2.rotate(
                rotation,
                getWidth() / 2.0,
                getHeight() / 2.0
            );

            // Draw the stamp over the entire square
            g2.drawImage(
                stamp,
                0,
                0,
                getWidth(),
                getHeight(),
                this
            );

            g2.dispose();
        }
    }
}
