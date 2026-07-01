import java.util.Scanner;
import java.util.StringJoiner;

public class QuestionService {
Question[] questions = new Question[5];
String selection[] = new String[5];

public QuestionService() {
    questions[0] =  new Question(1,"size of int","2","4","6" , "8" , "4");
    questions[1] =  new Question(2,"size of double","2","4","6" , "8" , "8");
    questions[2] =  new Question(3,"size of char","2","4","6" , "8" , "2");
    questions[3] =  new Question(4,"size of long","2","4","6" , "8" , "8");
    questions[4] =  new Question(5,"size of boolean","2","4","6" , "8" , "1");

}

public void playQuiz(){

    int i =0 ;
    for(Question q : questions){
        System.out.println("Question no.: "+ q.getId());
        System.out.println( q.getQuestion());
        System.out.println(q.getOption1());
        System.out.println(q.getOption2());
        System.out.println(q.getOption3());
        System.out.println(q.getOption4());
          Scanner sc = new Scanner(System.in);
           selection[i++] = sc.nextLine();

    }

    for(String str : selection){
        System.out.println(str);
    }

}

public void printScore(){
    int score = 0 ;
    for(int i=0;i<questions.length;i++){
        Question q = questions[i];
        String answer = q.getAnswer();
        String userAnswer = selection[i];

        if(answer.equals(userAnswer)){
            score++;
        }
    }
    System.out.println("Your Score is : " + score);
}

}
