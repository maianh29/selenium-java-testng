package javaSDET.javaBasic;

public class AndOrNot {
    static void main(String[] args) {
        boolean actorA;
        boolean actorB;
        boolean status;

        /*======================AND======================*/
        actorA = true;
        actorB = false;
        status = actorA && actorB;
        System.out.println("A đúng and B sai = " + status);

        actorA = false;
        actorB = true;
        status = actorA && actorB;
        System.out.println("A sai and B đúng = " + status);

        actorA = true;
        actorB = true;
        status = actorA && actorB;
        System.out.println("A đúng and B đúng = " + status);

        actorA = false;
        actorB = false;
        status = actorA && actorB;
        System.out.println("A sai and B sai = " + status);
        System.out.println("=============================");

        /*======================OR======================*/
        actorA = true;
        actorB = false;
        status = actorA || actorB;
        System.out.println("A đúng or B sai = " + status);

        actorA = false;
        actorB = true;
        status = actorA || actorB;
        System.out.println("A sai or B đúng = " + status);

        actorA = true;
        actorB = true;
        status = actorA || actorB;
        System.out.println("A đúng or B đúng = " + status);

        actorA = false;
        actorB = false;
        status = actorA || actorB;
        System.out.println("A sai or B sai = " + status);
        System.out.println("=============================");

        /*======================OR======================*/
        actorA = true;
        actorB = false;
        status = actorA || actorB;
        System.out.println("A đúng or B sai = " + status);

        actorA = false;
        actorB = true;
        status = actorA || actorB;
        System.out.println("A sai or B đúng = " + status);

        actorA = true;
        actorB = true;
        status = actorA || actorB;
        System.out.println("A đúng or B đúng = " + status);

        actorA = false;
        actorB = false;
        status = actorA || actorB;
        System.out.println("A sai or B sai = " + status);
        System.out.println("=============================");

        /*======================NOT======================*/
        actorA = false;
        actorB = false;
        status = actorA || actorB;
        System.out.println("A sai not B sai = " + !status);

        String browserName = "Firefox";
        if(!browserName.equals("Chrome")){
            System.out.println("Browser is FIREFOX");
        }

    }
}
