import org.junit.Test;
import static org.junit.Assert.*;

import java.beans.Transient;

public class QuestionTest {
    
     @Test
    public void testIsCorrectAnswer(){
      // Arrange
      String questionText = "What is the capital of France?";
      String[] options = {"Berlin", "London", "Paris", "Madrid"};
      int correctAnswerIndex = 2;
      Question question = new Question(questionText, options, correctAnswerIndex, "Paris is the capital of France.");

      // Act
      boolean resultWrong1 = question.isCorrectAnswer(0);
      boolean resultWrong2 = question.isCorrectAnswer(1);
      boolean resultCorrect = question.isCorrectAnswer(2);
      boolean resultWrong3 = question.isCorrectAnswer(3);

      // Assert
      assertFalse(resultWrong1);
      assertFalse(resultWrong2);
      assertTrue(resultCorrect);
      assertFalse(resultWrong3);
    }

    @Test
    public void testGetQuestionText() {
      // Arrange - 准备测试数据
      String expectedQuestionText = "What is the capital of France?";
      String[] options = {"Berlin", "London", "Paris", "Madrid"};
      int correctAnswerIndex = 2;
      String explanation = "Paris is the capital of France.";
      Question question = new Question(expectedQuestionText, options, correctAnswerIndex, explanation);

      // Act - 执行被测方法
      String actualQuestionText = question.getQuestionText();

      // Assert - 验证结果
      assertEquals(expectedQuestionText, actualQuestionText);
 
    }

}

