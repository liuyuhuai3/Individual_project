# Java Quiz Application

A desktop quiz application built with Java Swing, implementing the Model-View-Controller (MVC) architectural pattern. This application provides an interactive quiz experience with timed questions, immediate feedback, and detailed result analysis.

## Features

- **MVC Architecture**: Clean separation of concerns with Model, View, and Controller components
- **Timed Questions**: Each question has a 15-second countdown timer
- **Dynamic Question Loading**: Questions loaded from CSV file with random selection
- **Interactive UI**: Custom background, color-coded timer, and intuitive navigation
- **Real-time Feedback**: Shows correct/incorrect answers with detailed explanations
- **Progress Tracking**: Visual progress bar and score display
- **Result Analysis**: Comprehensive results screen showing wrong answers with explanations
- **Quiz Restart**: Option to restart the quiz with new random questions

## Project Structure

```
QuizApplication/
├── src/
│   ├── QuizApplication.java      # Main entry point
│   ├── Question.java              # Question model class
│   ├── QuizModel.java             # Business logic and data management
│   ├── QuizView.java              # User interface components
│   ├── QuizController.java        # Controller managing Model-View interaction
│   ├── QuizModelListener.java     # Observer interface for model changes
│   ├── questions.csv              # Question database
│   └── images/
│       └── backgroundImage1.jpeg  # UI background image
├── test/
│   └── QuestionTest.java          # Unit tests
└── bin/                           # Compiled class files
```

## Technical Details

### Architecture Components

#### Model (`QuizModel.java`)
- Manages quiz state (questions, score, timer, current question)
- Loads questions from CSV file
- Implements Observer pattern for state change notifications
- Handles quiz logic (answer validation, progression, completion)

#### View (`QuizView.java`)
- Builds GUI using Java Swing components
- Displays questions, options, timer, score, and progress
- Custom background panel with image support
- Result dialog with detailed feedback

#### Controller (`QuizController.java`)
- Mediates between Model and View
- Handles user interactions (option selection, navigation)
- Manages timer using `javax.swing.Timer`
- Updates view when model changes

#### Question Model (`Question.java`)
- Encapsulates question data
- Stores question text, options, correct answer, and explanation
- Provides validation methods

### Key Features Implementation

#### CSV Question Loading
- Questions loaded from `questions.csv`
- Custom CSV parser handles quoted fields with commas
- Random selection of 5 questions from the pool
- One hardcoded True/False question added

#### Timer System
- 15-second countdown per question
- Visual feedback: Blue (>10s), Yellow (6-10s), Red (≤5s)
- Auto-submit on timeout

#### Result Display
- Shows final score and percentage
- Lists all wrong answers with:
  - Original question
  - User's answer (or "Timeout")
  - Correct answer
  - Detailed explanation
- Performance message based on percentage

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- JUnit 4 (for running tests)

## How to Run

### Using Command Line

1. Navigate to the project directory:
```bash
cd QuizApplication
```

2. Compile the source files:
```bash
javac -d bin src/*.java
```

3. Run the application:
```bash
java -cp bin QuizApplication
```

### Using IDE (Eclipse/IntelliJ)

1. Import the project as a Java project
2. Ensure `src` is marked as the source folder
3. Run `QuizApplication.java` as Java Application

## Running Tests

Compile and run the test file:

```bash
javac -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar -d bin test/QuestionTest.java src/Question.java
java -cp bin:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore QuestionTest
```

## Question Format

Questions are stored in `questions.csv` with the following format:

```csv
id,questionText,optionA,optionB,optionC,optionD,correctOptionIndex,explanation
1,"Question text here?","Option A","Option B","Option C","Option D",1,"Explanation here"
```

- `correctOptionIndex`: 0-based index (0=A, 1=B, 2=C, 3=D)
- Supports quotes for fields containing commas

## Usage

1. **Start Quiz**: Launch the application to start immediately
2. **Answer Questions**:
   - Select an option using radio buttons
   - Click "Next" to proceed (enabled only when an option is selected)
   - Timer auto-advances on timeout
3. **Submit Quiz**: Last question shows "Submit" button
4. **View Results**:
   - See total score and percentage
   - Review wrong answers with explanations
5. **Restart**: Choose to restart with new random questions or exit

## UI Components

- **Top Panel**: Timer (color-coded), Score display, Progress bar
- **Center Panel**: Question text and multiple-choice options
- **Bottom Panel**: Next/Submit button
- **Background**: Custom image background for enhanced visual appeal

## Color Scheme

- Timer: Blue (normal) → Yellow (warning) → Red (critical)
- Question background: Light yellow (#FFFFF8)
- Options background: Light green (#F0FFF0)
- Option text: Dark green (#006400)

## Author

**Liu Xiaoni**
Student ID: 1155238694
Course: IEMS5731 (2025-26)
Institution: The Chinese University of Hong Kong

## Academic Honesty Declaration

This project is submitted as an individual project with adherence to academic integrity policies. All external references and AI tool usage have been documented as required by course guidelines.

## License

This project is submitted as coursework for IEMS5731. All rights reserved by the author and the course institution.

## Future Enhancements

Potential improvements for future versions:

- Database integration for question management
- Multiple difficulty levels
- Question categories/topics
- User authentication and score history
- Multiplayer mode
- Customizable timer duration
- Question editor interface
- Export results to PDF
- Sound effects and animations
