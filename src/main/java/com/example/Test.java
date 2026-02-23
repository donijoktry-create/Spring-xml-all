package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args){
        Employee e = new Employee();
        e.setEmpno(10);
        e.setEname("Joktry");
        e.setProject(new Project(100,"REACT"));

        System.out.println(e.toString());

        System.out.println("------------Using Spring--------------");


        ApplicationContext ctx = new ClassPathXmlApplicationContext("biebari.xml");
        System.out.println("---core container is ready...."+ctx);
        Employee e1 = (Employee)ctx.getBean("r1");
        System.out.println(e1.getEname()+" Works in the project "+e1.getProject().getProjTech());

        System.out.println("------------Using Spring With Collection--------------");

        Manager mm = (Manager)ctx.getBean("m1");
        mm.getSkills().forEach(skills->System.out.println(skills.toUpperCase()));
        mm.getEmails().forEach(emails->System.out.println(emails.toUpperCase()));
        mm.getSalaryDetails().entrySet().forEach(stringStringEntry -> System.out.println(stringStringEntry.getKey() + " "+stringStringEntry.getValue()));







    }
}
