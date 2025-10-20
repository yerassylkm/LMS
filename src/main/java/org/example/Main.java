package org.example;

import Builder.CourseBuilder;
import Decorator.Course;
import Facade.StudentPortalFacade;

public class Main {
    public static void main(String[] args) {
        StudentPortalFacade portal = new StudentPortalFacade();

        Course mathCourse = new CourseBuilder("math")
                .addMentorSupport()
                .addCertificate()
                .build();

        Course programmingCourse = new CourseBuilder("programming")
                .addGamification()
                .build();

        // --- Student learning journey ---
        System.out.println("=== Math Course Journey ===");
        portal.enrollInCourse(mathCourse);
        portal.startLearning(mathCourse);
        portal.completeCourse(mathCourse);

        System.out.println("=== Programming Course Journey ===");
        portal.enrollInCourse(programmingCourse);
        portal.startLearning(programmingCourse);
        portal.completeCourse(programmingCourse);
    }
}
