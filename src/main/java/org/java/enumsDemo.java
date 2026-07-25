package org.java;


enum Status {
    RUNNING, FAILED, SUCCESS, PARTIAL, STOPPED;
}
public class enumsDemo {
    public static void main(String[] a){
        Status status = Status.RUNNING;

        switch(status){
            case RUNNING:
                System.out.println("All Good");
                break;
            case FAILED:
                System.out.println("Fix it");
                break;
            case PARTIAL:
                System.out.println("Lets try again");
                break;
            case STOPPED:
                System.out.println("Debug the issue");
                break;
            case SUCCESS:
                System.out.println("Thats great");
                break;
            default:
                System.out.println("Done");
                break;
        }
    }
}
