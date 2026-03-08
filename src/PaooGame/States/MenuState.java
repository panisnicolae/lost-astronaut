package PaooGame.States;

import PaooGame.DB.GameState;
import PaooGame.DB.HighScore;
import PaooGame.Input.KeyManager;
import PaooGame.Input.MouseManager;
import PaooGame.DB.LastSaveManager;
import PaooGame.RefLinks;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;


public class MenuState extends State
{
    private String[] buttons = {"Continue", "New Game", "Levels", "Score", "Quit"};
    private String[] buttons_level = {"Easy", "Medium", "Hard"};
    private Font buttonFont;
    private ImageIcon gifBackground;
    private int buttonWidth = 340;
    private int buttonHeight = 80;
    private int spacing = 100;
    private int currentSelection = 0;
    private boolean showLevelButtons = false;
    private String levelChosen = null;
    private int x = 100;
    private int startY = 280;

    private HighScore highScore;
    private LastSaveManager saveManager;

    private String lastPlayedLevel = null;
    private boolean lastGameWon = false;

    public MenuState(RefLinks refLink)
    {
        super(refLink);
        buttonFont = new Font("Arial", Font.BOLD, 32);
        gifBackground = new ImageIcon(getClass().getResource("/textures/bg-MENIU-PRINCIPAL.gif"));
        saveManager = new LastSaveManager(refLink);
        highScore = new HighScore();
    }

    /// Nou!!! POrnirea jocului -continue function
    private void loadSavedGame() {
        if (lastPlayedLevel != null && lastGameWon) {
            String nextLevel = getNextLevel(lastPlayedLevel);
            if (nextLevel != null) {
                startNewGameAtLevel(nextLevel);
                return;
            }
        }
        GameState savedState = saveManager.loadGame();
        if (savedState != null) {
            PlayState playState = refLink.GetGame().playState;
            playState.loadFromSave(savedState);
            State.SetState(playState);
        } else {
            System.out.println("Nu există salvare disponibilă!");
        }
    }

    private String getNextLevel(String currentLevel) {
        switch(currentLevel) {
            case "Easy": return "Medium";
            case "Medium": return "Hard";
            case "Hard": return null;
            default: return "Easy";
        }
    }

    private void startNewGameAtLevel(String level) {
        refLink.GetGame().playState.ResetLevel();
        if (level.equals("Easy")) {
            refLink.GetGame().playState.SetMap("/maps/padure.txt");
        } else if (level.equals("Medium")) {
            refLink.GetGame().playState.SetMap("/maps/plaja.txt");
        } else if (level.equals("Hard")) {
            refLink.GetGame().playState.SetMap("/maps/pestera.txt");
        }
        State.SetState(refLink.GetGame().playState);
    }


    private void showHighScoresWindow() {
        JFrame scoresFrame = new JFrame("High Scores");
        scoresFrame.setResizable(false);
        scoresFrame.setSize(600, 400);
        scoresFrame.setUndecorated(true);
        scoresFrame.setLayout(null);
        scoresFrame.setLocationRelativeTo(null);
        scoresFrame.setBackground(new Color(0, 30, 37, 235));

        JLabel titleLabel = new JLabel("High Scores", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(218, 218, 218));
        titleLabel.setBounds(0, 20, 600, 40);
        scoresFrame.add(titleLabel);

        String[] columnNames = {"Level", "Score", "Time"};
        Object[][] data = new Object[3][3];
        data[0][0] = "Easy";
        data[1][0] = "Medium";
        data[2][0] = "Hard";

        List<HighScore.ScoreEntry> easyScores = highScore.getTopScores("Easy", 1);
        List<HighScore.ScoreEntry> mediumScores = highScore.getTopScores("Medium", 1);
        List<HighScore.ScoreEntry> hardScores = highScore.getTopScores("Hard", 1);

        if (!easyScores.isEmpty()) {
            data[0][1] = easyScores.get(0).score;
            data[0][2] = easyScores.get(0).getFormattedTime();
        }

        if (!mediumScores.isEmpty()) {
            data[1][1] = mediumScores.get(0).score;
            data[1][2] = mediumScores.get(0).getFormattedTime();
        }

        if (!hardScores.isEmpty()) {
            data[2][1] = hardScores.get(0).score;
            data[2][2] = hardScores.get(0).getFormattedTime();
        }

        JTable table = new JTable(data, columnNames);
        table.setFont(new Font("Arial", Font.PLAIN, 18));
        table.setRowHeight(40);
        table.setEnabled(false);
        table.setOpaque(false);
        table.setForeground(new Color(218, 218, 218));
        table.setGridColor(new Color(100, 150, 255));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setBackground(new Color(20, 35, 45));
        header.setForeground(new Color(218, 218, 218));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(100, 80, 400, 150);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(100, 150, 255)));
        scoresFrame.add(scrollPane);

        JButton backButton = new JButton("Back to Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(new Color(179, 67, 44));
        backButton.setForeground(Color.BLACK);
        backButton.setBounds(210, 300, 180, 40);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(true);
        backButton.setOpaque(true);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> scoresFrame.dispose());
        scoresFrame.add(backButton);

        scoresFrame.setVisible(true);
    }

    private void openRulesWindow() {
        JFrame rulesFrame = new JFrame("Game Rules");
        rulesFrame.setResizable(false);
        rulesFrame.setSize(800, 500);
        rulesFrame.setUndecorated(true); //Scotem bara de sus din meniu
        rulesFrame.setLayout(null);
        rulesFrame.setLocationRelativeTo(null);
        rulesFrame.setBackground(new Color(0, 30, 37, 235));

        JLabel titleLabel = new JLabel("Game Rules", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(218, 218, 218));
        titleLabel.setBounds(0, 20, 800, 40);
        rulesFrame.add(titleLabel);

        JTextArea rules = new JTextArea(
                "1. You must choose your level\n" +
                        "2. Pass a level to access the next one\n" +
                        "3. Defeat all enemies to find a piece of the spaceship\n" +
                        "4. Use the arrow keys or W, A, S, D to move the astronaut and SPACE to shoot\n" +
                        "5. Use G to open the Pause Menu\n" +
                        "6. The faster you finish, the higher your score\n\n" +
                        "Good luck, astronaut!"
        );
        rules.setFont(new Font("Arial", Font.PLAIN, 18));
        rules.setForeground(new Color(218, 218, 218));
        rules.setOpaque(false); //Fundal transparent
        rules.setEditable(false);
        rules.setHighlighter(null); //Dezactiveaza sublinierea selectiei textului
        rules.setBounds(100, 80, 600, 250);
        rules.setLineWrap(true); //Linie noua automat
        rules.setWrapStyleWord(true);
        rulesFrame.add(rules);

        JButton backButton = new JButton("Back to Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(new Color(179, 67, 44));
        backButton.setForeground(Color.BLACK);
        backButton.setBounds(310, 400, 180, 40);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(true);
        backButton.setOpaque(true);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> rulesFrame.dispose());
        rulesFrame.add(backButton);

        rulesFrame.setVisible(true);

    }

    @Override
    public void Update(KeyManager keyManager)
    {
        MouseManager mouseManager = refLink.GetGame().GetMouseManager();

        if(mouseManager.isClickDetected())
        {
            int mouseX = mouseManager.getMouseX();
            int mouseY = mouseManager.getMouseY();


            for (int i = 0; i < buttons.length; i++) {
                int y = startY + i * spacing;

                if(mouseX >= x && mouseX <= x + buttonWidth && mouseY >= y && mouseY <= y + buttonHeight) {

                    if(buttons[i].equals("Continue")) {
                        loadSavedGame();
                    }
                    if(buttons[i].equals("Score")) {
                        showHighScoresWindow();
                    }
                    if(buttons[i].equals("Quit")) {
                        System.exit(0);
                    }
                    if(buttons[i].equals("New Game")) {
                        refLink.GetGame().playState.ResetLevel();
                        State.SetState(refLink.GetGame().playState);
                    }
                    if(buttons[i].equals("Levels")) {
                        if (showLevelButtons) {
                            showLevelButtons = false;
                        } else {
                            showLevelButtons = true;
                        }
                    }
                }
            }
            if (showLevelButtons) {
                int buttonY = 490;
                int buttonW = 220;
                int buttonH = 70;
                int spacing = 20;
                String[] levels = {"Easy", "Medium", "Hard"};

                for (int i = 0; i < levels.length; i++) {
                    int bx = 450 + i * (buttonW + spacing);
                    int by = buttonY;

                    if (mouseX >= bx && mouseX <= bx + buttonW &&
                            mouseY >= by && mouseY <= by + buttonH) {

                        levelChosen = levels[i];
                        showLevelButtons = false;

                        System.out.println("Level selected: " + levelChosen);
                    }
                }
                refLink.GetGame().playState.ResetLevel();
                if (levelChosen != null) {
                    if (levelChosen.equals("Easy")) {
                        refLink.GetGame().playState.SetMap("/maps/padure.txt");
                    } else if (levelChosen.equals("Medium")) {
                        refLink.GetGame().playState.SetMap("/maps/plaja.txt");
                    } else if (levelChosen.equals("Hard")) {
                        refLink.GetGame().playState.SetMap("/maps/pestera.txt");
                    }
                }
            }

            /// Pentru Rules
            int rulesX = 1100;
            int rulesY = 50;
            int rulesWidth = buttonWidth - 30;
            int rulesHeight = buttonHeight - 10;
            if(mouseX >= rulesX && mouseX <= rulesX + rulesWidth &&
                    mouseY >= rulesY && mouseY <= rulesY + rulesHeight) {
                openRulesWindow();
            }
        }
        mouseManager.resetClick();

    }

    @Override
    public void Draw(Graphics g)
    {
        g.drawImage(gifBackground.getImage(), 0, 0, refLink.GetWidth(), refLink.GetHeight(), null);
        g.setFont(buttonFont);
        FontMetrics fmetrics = g.getFontMetrics();

        Color borderColor = new Color(60, 90, 100);
        Color buttonColor = new Color(20, 35, 45);
        Color textColor = new Color(239, 242, 195);

        for (int i = 0; i < buttons.length; i++) {
            int y = startY + i * spacing;
            String buttonText = buttons[i];
            g.setColor(buttonColor);
            g.fillRect(x, y, buttonWidth, buttonHeight);
            g.setColor(borderColor);
            int textWidth = fmetrics.stringWidth(buttonText);
            int textX = x + (buttonWidth - textWidth) / 2;
            int textY = y + (buttonHeight + fmetrics.getAscent()) / 2;
            g.drawRect(x, y, buttonWidth, buttonHeight);
            g.setColor(textColor);
            g.drawString(buttonText, textX, textY);
        }

        if (showLevelButtons) {
            String[] levels = {"Easy", "Medium", "Hard"};
            int buttonY = 490;
            int buttonW = 220;
            int buttonH = 70;
            int spacing = 20;
            Font font = new Font("Arial", Font.BOLD, 32);

            g.setFont(font);
            FontMetrics fm = g.getFontMetrics();

            Color bg = new Color(20, 35, 45);
            Color fg = new Color(239, 242, 195);
            Color border = new Color(60, 90, 100);

            for (int i = 0; i < levels.length; i++) {
                int bx = 450 + i * (buttonW + spacing);
                int by = buttonY;
                String text = levels[i];

                g.setColor(bg);
                g.fillRect(bx, by, buttonW, buttonH);

                g.setColor(border);
                g.drawRect(bx, by, buttonW, buttonH);

                int textWidth = fm.stringWidth(text);
                int textX = bx + (buttonW - textWidth) / 2;
                int textY = by + (buttonH + fm.getAscent()) / 2 - 4;

                g.setColor(fg);
                g.drawString(text, textX, textY);
            }
        }


        String buttonText = "Rules";
        g.setColor(buttonColor);
        g.fillRect(1100, 50, buttonWidth-30, buttonHeight-10);
        g.setColor(borderColor);
        int textWidth = fmetrics.stringWidth(buttonText);
        int textX = 1100 + (buttonWidth-30 - textWidth) / 2;
        int textY = 50 + (buttonHeight-10 + fmetrics.getAscent()) / 2;
        g.drawRect(1100, 50, buttonWidth-30, buttonHeight-10);
        g.setColor(textColor);
        g.drawString(buttonText, textX, textY);
    }

    public void setLastPlayedLevel(String something){
        this.lastPlayedLevel = something ;
    }
    public void setLastGameWon(boolean something){
        this.lastGameWon = something;
    }
}