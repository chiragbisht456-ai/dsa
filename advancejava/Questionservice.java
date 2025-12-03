package advancejava;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Questionservice
{
Question [] questions  = new Question[5];
String[] selection =  new String[5];
public Questionservice(){
    questions[0] = new Question(1,"what is size", "java", "cpp","python","csharp","java");
    questions[1] = new Question(2,"what is weight", "java", "cpp","python","csharp","java");
    questions[2] = new Question(3,"what is height", "java", "cpp","python","csharp","java");
    questions[3] = new Question(4,"what is stamina", "java", "cpp","python","csharp","java");
    questions[4] = new Question(5,"what is everything", "java", "cpp","python","csharp","java");
}



public void printscore(){
    int score = 0 ;
    for (int i = 0; i < questions.length ; i++) {
Question que = questions[i];
String answer = que.getAnswer();
String userAnswer = selection[i];
if(answer.equals(userAnswer)){
    score++;
}
        System.out.println("your score is "+score);
    }
}





public void displayquestions(){
int i = 0 ;
    for( Question q : questions) {

        System.out.println("question no"+q.getId());
        System.out.println(q.getQuestions());
        System.out.println(q.getOpt1());
        System.out.println(q.getOpt2());
        System.out.println(q.getOpt3());
        System.out.println(q.getOpt4());
        Scanner sc = new Scanner(System.in);
       selection = new String[]{sc.nextLine()};
   selection [i] = sc.nextLine();
   i++ ;
    }
    for(String s : selection){
        System.out.println( s);
    }






}



}
