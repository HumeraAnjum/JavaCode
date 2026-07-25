package org.java;

import java.util.List;
import java.util.Arrays;

//A method reference is a shorthand notation for a lambda expression that executes just
//one method. Instead of writing the complete lambda expression with parameters, you can
//simply refer to an existing method by its name using the :: (double colon) operator.
//➢ Method references use the syntax ClassName::methodName or
//objectName::methodName
//➢ They provide a more concise way to write lambda expressions that only call a single
//method
//➢ The :: (double colon) operator is used to separate the class or object from the method
//name
//➢ Method references work only when the lambda expression is simply calling another
//method
//➢ They make your code shorter and often more readable
public class MethodReferenceDemo {
    public static void main(String[] args){
        List<String> names = Arrays.asList("Humera","Anjum","Asher","Azim");
        List<String> upNames = names.stream()
                .map(String::toUpperCase) //Here, we're saying "call the toUpperCase method on the String object you receive"
                .toList();
        upNames.forEach(System.out::println);//Here, we're saying "call the println method of System.out with the object you rece
    }
}
