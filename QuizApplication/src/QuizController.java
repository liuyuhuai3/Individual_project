import javax.swing.*;

public class QuizController implements QuizModelListener {
    private QuizModel model;
    private QuizView view;
    private Timer timer;
    
    public QuizController(QuizModel model, QuizView view) {
        this.model = model;
        this.view = view;
        
        this.view.setController(this);
        this.model.addModelListener(this);
        
        initializeController();
    }
    
    private void initializeController() {
        startTimer();
        updateView();
    }
    
    private void startTimer() {
        timer = new Timer(1000, new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.decrementTime();
            }
        });
        timer.start();
    }
    
    // Event handlers from view

    public void handleOptionSelected(int optionIndex) {
        model.setCurrentSelectedOption(optionIndex);
    }

    public void handleNext(){
        int selectedOption = model.getCurrentSelectedOption();
        if (selectedOption != -1) {
            model.submitAnswer(selectedOption);
        }

        // if last question, complete quiz, else move to next question
        if (model.isLastQuestion()) {
            model.completeQuiz();
        }else{
            model.moveToNextQuestion();
        }
    }
    
    public void handleSubmitQuiz() {
        int selectedOption = model.getCurrentSelectedOption();
        if (selectedOption != -1) {
            model.submitAnswer(selectedOption);
        }
        model.completeQuiz();
    }
    
    // Model listener methods
    @Override
    public void onModelChanged() {
        updateView();
    }
    
    @Override
    public void onQuizCompleted() {
        timer.stop();
        view.showResults(
            model.getScore(), 
            model.getTotalQuestions(),
            model.getQuestions(),
            model.getUserAnswers()
            );
        
        if (view.askRestart()) {
            model.restartQuiz();
            startTimer();
        } else {
            System.exit(0);
        }
    }
    
    private void updateView() {
        if (!model.isQuizCompleted()) {
            Question currentQuestion = model.getCurrentQuestion();
            view.updateQuestion(
                currentQuestion, 
                model.getCurrentQuestionIndex() + 1, 
                model.getTotalQuestions(),
                model.getCurrentSelectedOption()
            );

            view.updateTimer(model.getTimeLeft());
            view.updateScore(model.getScore(),model.getTotalQuestions());

            boolean hasSelection = model.getCurrentSelectedOption() != -1;
            boolean isLastQuestion = model.isLastQuestion();
            view.updateNextButton(hasSelection, isLastQuestion);
        }
    }
}