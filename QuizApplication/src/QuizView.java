import javax.swing.*;
import javax.swing.border.Border;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;

public class QuizView {
    private JFrame frame;
    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup buttonGroup;
    private JButton nextButton;
    private JLabel timerLabel;
    private JLabel scoreLabel;
    private JProgressBar progressBar;
    
    private QuizController controller;
    private boolean updatingUI = false; // Prevent recursive updates
    
    public QuizView() {
        initializeGUI();
    }
    
    private void initializeGUI() {
        frame = new JFrame("Java Multiple Choice Quiz 1155238694 Liu Xiaoni");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setSize(1050, 750);
        frame.setLocationRelativeTo(null);
        
        BackgroundPanel mainPanel = new BackgroundPanel(new ImageIcon("src/images/backgroundImage1.jpeg").getImage());
        
        mainPanel.add(createTopPanel(), BorderLayout.NORTH);
        mainPanel.add(createCenterPanel(), BorderLayout.CENTER);
        mainPanel.add(createBottomPanel(), BorderLayout.SOUTH);

        frame.setContentPane(mainPanel);

        // frame.add(createTopPanel(), BorderLayout.NORTH);
        // frame.add(createCenterPanel(), BorderLayout.CENTER);
        // frame.add(createBottomPanel(), BorderLayout.SOUTH);
    }
    
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        timerLabel = new JLabel("Time: 15s", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.BLUE);
        
        scoreLabel = new JLabel("Score: 0/0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        progressBar = new JProgressBar(0, 1);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        
        panel.add(timerLabel, BorderLayout.NORTH);
        panel.add(scoreLabel, BorderLayout.CENTER);
        panel.add(progressBar, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setOpaque(false);

        //add image background
        try{
            ImageIcon backgroundImage = new ImageIcon("src/images/backgroundImage1.jpeg");
            JLabel backgroundLabel = new JLabel(backgroundImage);
            backgroundLabel.setLayout(new BorderLayout());
        }catch(Exception e){
            System.out.println("Image not found.");
        }

        questionLabel = new JLabel("", SwingConstants.LEFT);
        questionLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));
        questionLabel.setForeground(Color.BLUE);
        questionLabel.setOpaque(true);
        questionLabel.setBackground(new Color(255,255,200));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 5, 15));
        optionsPanel.setOpaque(false);
        optionButtons = new JRadioButton[4];
        buttonGroup = new ButtonGroup();
        
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Verdana", Font.PLAIN, 12));
            optionButtons[i].setForeground(new Color(0,100,0));
            optionButtons[i].setOpaque(true);
            optionButtons[i].setBackground(new Color(240, 255, 240));
            
            final int optionIndex = i;
            optionButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (!updatingUI) {
                        controller.handleOptionSelected(optionIndex);
                    }
                }
            });
            
            buttonGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        
        // panel.add(questionLabel, BorderLayout.NORTH);
        // panel.add(optionsPanel, BorderLayout.CENTER);
        
        try{
            ImageIcon backgrounddImageIcon = new ImageIcon("src/images/backgroundImage1.jpeg");
            JLabel backgroundLabel = new JLabel(backgrounddImageIcon);
            backgroundLabel.setLayout(new BorderLayout());

            backgroundLabel.add(questionLabel, BorderLayout.NORTH);
            backgroundLabel.add(optionsPanel, BorderLayout.CENTER);

            panel.add(backgroundLabel, BorderLayout.CENTER);
        }catch(Exception e){
            System.out.println("Image not found."+e.getMessage());
            panel.add(questionLabel, BorderLayout.NORTH);
            panel.add(optionsPanel, BorderLayout.CENTER);
        }
        return panel;
    }
    
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setOpaque(false);

        // Next Button
        nextButton = new JButton("Next");
        nextButton.setEnabled(false);

        nextButton.addActionListener(new ActionListener() {
            
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.handleNext();
            }
        });

        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.setPreferredSize(new Dimension(120, 35));

        panel.add(nextButton);
        return panel;
    }
    
    // Public methods to update the view
    public void updateQuestion(Question question, int questionNumber, int totalQuestions, int selectedOption) {
        updatingUI = true;
        
        questionLabel.setText("<html><b>Question " + questionNumber + ":</b><br>" + 
                             question.getQuestionText() + "</html>");
        
        String[] options = question.getOptions();
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(options[i]);
        }
        
        // Restore selection if exists
        if (selectedOption >= 0 && selectedOption < 4) {
            optionButtons[selectedOption].setSelected(true);
        } else {
            buttonGroup.clearSelection();
        }
        
        updateProgress(questionNumber - 1, totalQuestions);
        updatingUI = false;
    }
    
    public void updateTimer(int timeLeft) {
        timerLabel.setText("Time: " + timeLeft + "s");
        if (timeLeft <= 5) {
            timerLabel.setForeground(Color.RED);
        } else if(timeLeft <= 10){
            timerLabel.setForeground(Color.YELLOW);
        } else{
            timerLabel.setForeground(Color.BLUE);
        }
    }
    
    public void updateScore(int score, int totalQuestions) {
        scoreLabel.setText("Score: " + score + "/" + totalQuestions);
    }
    
    public void updateProgress(int current, int total) {
        progressBar.setMaximum(total);
        progressBar.setValue(current);
        progressBar.setString(current + "/" + total + " questions");
    }
    
    public void clearSelection() {
        updatingUI = true;
        buttonGroup.clearSelection();
        updatingUI = false;
    }
    
    public int getSelectedOption() {
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                return i;
            }
        }
        return -1;
    }
    
    public void showResults(int score, int totalQuestions, List<Question> allQuestions, int[] userAnswers) {
        double percentage = (double) score / totalQuestions * 100;

        // create a customized message
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10,10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        mainPanel.setBackground(new Color(245,245,250));

        // top : total score and percentage
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        String message = String.format(
          "<html><div style='text-align: center; color: white;'>" +
          "<h2>Quiz Completed!</h2>" +
          "<h3>Final Score: %d/%d</h3>" +
          "<h3>Percentage: %.1f%%</h3>" +
          "<p>%s</p>" +
          "</div></html>",
            score, totalQuestions, percentage,getPerformanceMessage(percentage)
        );

        JLabel messageLabel = new JLabel(message);
        headerPanel.add(messageLabel);
        
        //you can customize the dialog box further if needed
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(Color.WHITE);
        
        int wrongCount = 0;
        for (int i = 0; i < totalQuestions; i++) {
                Question q = allQuestions.get(i);
                int userAnswer = userAnswers[i];
                int correctAnswer = q.getCorrectAnswerIndex();

                if (userAnswer != correctAnswer){
                    wrongCount++;
                    JPanel questionPanel = new JPanel();
                    questionPanel.setLayout(new BorderLayout(10,10));
                    questionPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220,220,220),1),  
                    BorderFactory.createEmptyBorder(10,10,10,10)
                    ));

                questionPanel.setBackground(new Color(255,250,240));
                questionPanel.setMaximumSize(new Dimension(500,500));

                String questionHtml = String.format(
                     "<html><div style='width: 450px;'>" +
                  "<b style='color: #CC0000;'>❌ Question %d (Wrong)</b><br><br>" +
                  "<b>Q:</b> %s<br><br>" +
                  "<b style='color: red;'>Your Answer:</b> %s<br>" +
                  "<b style='color: green;'>Correct Answer:</b> %s<br><br>" +
                  "<b>� Explanation:</b><br>" +
                  "<i>%s</i>" +
                  "</div></html>",
                  i + 1,
                  q.getQuestionText(),
                  userAnswer == -1 ? "No Answer (Timeout)" : q.getOptions()[userAnswer],
                  q.getCorrectAnswerText(),
                  q.getExplanation()
                );

                JLabel questionLabel = new JLabel(questionHtml);
                questionLabel.setFont(new Font("Arial",Font.PLAIN,12));
                questionPanel.add(questionLabel,BorderLayout.CENTER);

                detailsPanel.add(questionPanel);
                detailsPanel.add(Box.createRigidArea(new Dimension(0,10))); // spacing
                }
            }
                if (wrongCount == 0){
                    JLabel allCorrectLabel = new JLabel(
                        "<html><div style='text-align: center; color: green;'>" +
                        "<h3>All answers are correct! Excellent!</h3>" +
                        "</div></html>",
                        SwingConstants.CENTER
                    );
                    allCorrectLabel.setFont(new Font("Arial",Font.PLAIN,20));
                    detailsPanel.add(allCorrectLabel);
                }
                mainPanel.add(headerPanel,BorderLayout.NORTH);
                mainPanel.add(detailsPanel,BorderLayout.CENTER);

                JOptionPane.showMessageDialog(
                    frame,
                    mainPanel,
                    "Quiz Results",
                    JOptionPane.INFORMATION_MESSAGE
                );
        }      
    
    public boolean askRestart() {
        // Customizing the dialog box appearance
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 240, 200));
        JLabel label = new JLabel("Would you like to restart the quiz?");
        panel.add(label);

        int choice = JOptionPane.showConfirmDialog(
            frame, 
            "Would you like to restart the quiz?"  
        );
        return choice == JOptionPane.YES_OPTION;
    }
    
    private String getPerformanceMessage(double percentage) {
        if (percentage >= 90) return "Excellent! Perfect score!";
        if (percentage >= 80) return "Very good! Well done!";
        if (percentage >= 70) return "Good job!";
        if (percentage >= 60) return "Not bad!";
        return "Keep practicing!";
    }
    
    public void setController(QuizController controller) {
        this.controller = controller;
    }
    
    public void show() {
        frame.setVisible(true);
    }


    public void updateNextButton(boolean hasSelection, boolean isLastQuestion) {
        nextButton.setEnabled(hasSelection);
        if(isLastQuestion) {
            nextButton.setText("Submit");
        } else {
            nextButton.setText("Next");
        }
    }

    //customize background image
    class BackgroundPanel extends JPanel{
        private Image backgroundImage;
        
        public BackgroundPanel(Image image) {
            this.backgroundImage = image;
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }
}
