import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;
import java.io.*;
import java.util.*;
import java.util.Arrays;

public class QuizModel {
    private List<Question> questions;
    private int currentQuestionIndex;
    private int score;
    private int timeLeft;
    private boolean quizCompleted;
    private int currentSelectedOption = -1;
    private int[] userAnswers;
    
    private List<QuizModelListener> listeners = new ArrayList<>();
    
    public QuizModel() {
        this.questions = new ArrayList<>();
        this.currentQuestionIndex = 0;
        this.score = 0;
        this.timeLeft = 15;
        this.quizCompleted = false;
        initializeSampleQuestions();
        this.userAnswers = new int[questions.size()];
        Arrays.fill(userAnswers, -1);
    }
    
    private void selectRandomQuestions(List<Question> allQuestions, int count){ 

        Collections.shuffle(allQuestions, new Random());
        for (int i = 0; i< count && i < allQuestions.size(); i++){
            questions.add(allQuestions.get(i));
        }
    }

    private void loadQuestionsFromCSV(String filePath, List<Question> targetList) {
        try(BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            boolean isFirstLine = true;

            while((line = br.readLine()) != null){
                if (isFirstLine){
                    isFirstLine = false;
                    continue;
                }

                String[] parts = parseCSVLine(line);
                if (parts.length >= 8){
                    String questionText=parts[1];
                    String[] options = new String[4];
                    options[0] = parts[2];
                    options[1] = parts[3];
                    options[2] = parts[4];
                    options[3] = parts[5];
                    int correctAnswer = Integer.parseInt(parts[6]);
                    String explanation = parts[7];

                    targetList.add(new Question(questionText, options, correctAnswer,explanation));
                }
            }
            System.out.println("Successfully leaded"+ targetList.size()+"questions from "+ filePath);
        } catch (IOException e){
            System.err.println("Failed to lead questions from CSV" + e.getMessage());
            e.printStackTrace();
        }
    }

    private String[] parseCSVLine(String line){
        List<String> tokens = new ArrayList<>();
        StringBuilder currentToken = new StringBuilder();
        boolean inQuotes = false;

        for (int i=0;i<line.length();i++){
            char c = line.charAt(i);
            if (c == '"'){
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes){
                tokens.add(currentToken.toString());
                currentToken = new StringBuilder();
            } else{
                currentToken.append(c);
            }
            
        }
        tokens.add(currentToken.toString());
        return tokens.toArray(new String[0]);
    }

    
    private void initializeSampleQuestions() {
        List<Question> allQuestions = new ArrayList<>();
        loadQuestionsFromCSV("src/questions.csv", allQuestions);
        if (allQuestions.size()>=5){
            selectRandomQuestions(allQuestions, 5);
            System.out.println("Quiz initialized with"+ questions.size()+"random questions.");
        
            // 硬编码添加第6题（True/False题）
            questions.add(new Question(
            "Creational design patterns deal with object creation mechanisms, trying to create objects in a manner suitable to the situation. The Factory Method pattern is an example of a creational pattern that defines an interface for creating objects but allows subclasses to alter the type of objects that will be created.",
            new String[]{"T", "F", "", ""},  
            0,  
            "Creational design patterns focus on the process of object creation. The Factory Method pattern is a common creational pattern where a method is used to create objects, but the exact class of the object is determined by subclasses. This allows for flexibility and customization in object creation. Thus, the statement is correct."
          ));
        }else{
            System.err.println("Not enough questions in CSV to initialize quiz. Found only"+ allQuestions.size()+"questions.");
        }
        //add questions from questions.csv


        // questions.add(new Question(
        //     "What happens if an abstract class does not have any abstract methods?",
        //     new String[]{"It will not compile.", "The class can still be abstract.", "Java will automatically provide an abstract method.", "\r\n"
        //     		+ "It becomes a concrete class."},
        //     1
        // ));
        
        // questions.add(new Question(
        //     "Which of the following is used to determine the length of an array in Java?",
        //     new String[]{"arr.length();", "arr.size;", "arr.length;", "arr.count();"},
        //     2
        // ));
        
        // questions.add(new Question(
        //     "What does HTML stand for?",
        //     new String[]{
        //         "Hyper Text Markup Language",
        //         "High Tech Modern Language",
        //         "Hyper Transfer Markup Language",
        //         "Home Tool Markup Language"
        //     },
        //     0
        // ));
        
        // questions.add(new Question(
        //     "Which of these is not a Java keyword?",
        //     new String[]{"class", "interface", "implement", "extends"},
        //     2
        // ));
        
        // questions.add(new Question(
        //     "What is the default value of a boolean in Java?",
        //     new String[]{"true", "false", "null", "0"},
        //     1
        // ));
    }
    
    public void moveToNextQuestion() {
        if (currentQuestionIndex < questions.size() - 1) {
            currentQuestionIndex++;
            timeLeft = 15;
            currentSelectedOption = -1; // Reset selection for new question
            notifyModelChanged();
        } else {
            completeQuiz();
        }
    }
    
    public void submitAnswer(int selectedOption) {
        if (selectedOption >= 0 && selectedOption < 4) {
            currentSelectedOption = selectedOption;
            userAnswers[currentQuestionIndex] = selectedOption;
            Question currentQuestion = getCurrentQuestion();
            if (currentQuestion.isCorrectAnswer(selectedOption)) {
                score++;
            }
            notifyModelChanged();
        }
    }
    
    public void setCurrentSelectedOption(int selectedOption) {
        this.currentSelectedOption = selectedOption;
        notifyModelChanged();
    }
    
    public void decrementTime() {
        if (timeLeft > 0 && !quizCompleted) {
            timeLeft--;
            notifyModelChanged();
            
            if (timeLeft == 0) {
                if (currentSelectedOption != -1) {
                    submitAnswer(currentSelectedOption);
                }else{
                    userAnswers[currentQuestionIndex] = -1;
                }
                moveToNextQuestion();
            }
        }
    }
    
    public void completeQuiz() {
        quizCompleted = true;
        notifyQuizCompleted();
    }
    
    public void restartQuiz() {
        currentQuestionIndex = 0;
        score = 0;
        timeLeft = 15;
        quizCompleted = false;
        currentSelectedOption = -1;

        questions.clear();
        initializeSampleQuestions();
        userAnswers = new int[questions.size()];
        Arrays.fill(userAnswers, -1);
        notifyModelChanged();
    }
    
    public Question getCurrentQuestion() {
        return questions.get(currentQuestionIndex);
    }
    
    public int getCurrentQuestionIndex() { return currentQuestionIndex; }
    public int getTotalQuestions() { return questions.size(); }
    public int getScore() { return score; }
    public int getTimeLeft() { return timeLeft; }
    public boolean isQuizCompleted() { return quizCompleted; }
    public boolean isLastQuestion() { return currentQuestionIndex == questions.size() - 1; }
    public int getCurrentSelectedOption() { return currentSelectedOption; }
    
    // Listener management
    public void addModelListener(QuizModelListener listener) {
        listeners.add(listener);
    }
    
    private void notifyModelChanged() {
        for (QuizModelListener listener : listeners) {
            listener.onModelChanged();
        }
    }
    
    private void notifyQuizCompleted() {
        for (QuizModelListener listener : listeners) {
            listener.onQuizCompleted();
        }
    }

    public List<Question> getQuestions(){
        return questions;
    }

    public int[] getUserAnswers(){
        return userAnswers;
    }
}