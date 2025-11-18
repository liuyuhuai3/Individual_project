/*
 * Student Name: Liu xiaoni
 * Student ID: 1155238694
 * 
 * Declaration for Academic Honesty
 * 
 * I declare that: (i) the assignment here submitted is original except for source material 
 * explicitly acknowledged; (ii) the piece of work, or a part of the piece of work has not been 
 * submitted for more than one purpose (e.g. to satisfy the requirements in two different courses) 
 * without declaration; and (iii) the submitted soft copy with details listed in the lab report is 
 * identical to the hard copy(ies), if any, which has(have) been / is(are) going to be submitted.  
 * 
 * I also acknowledge that I am aware of the University’s policy and regulations on honesty in 
 * academic work, and of the disciplinary guidelines and procedures applicable to breaches of such 
 * policy and regulations, as contained in the University website 
 * http://www.cuhk.edu.hk/policy/academichonesty/.
 * 
 * I declare that I have not distributed/ shared/ copied any teaching materials without the consent 
 * of the course teacher(s) to gain unfair academic advantage in the assignment / course.
 * 
 * I declare that I have read and understood the University’s policy on the use of AI for academic 
 * work.  I confirm that I have complied with the instructions given by my course teacher(s) 
 * regarding the use of AI tools for this assignment and consent to the use of AI content detection 
 * software to review my submission. 
 * 
 * I also understand that assignments without a properly signed declaration by the student 
 * concerned will not be graded by the teacher(s).
 * 
 * I used the following external references:
 * 1) 
 * 2) 
 * 
 * 
 * I consulted generative AI tools with the following issues:
 * 1) 
 * 2) 
 * 
 */

import javax.swing.*;

public class QuizApplication {
    public static void main(String[] args) {
        // Create MVC components
        QuizModel model = new QuizModel();
        QuizView view = new QuizView();
        QuizController controller = new QuizController(model, view);
            
        // Show the application
        view.show();
    }
}