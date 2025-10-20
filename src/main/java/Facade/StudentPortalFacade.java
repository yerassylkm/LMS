package Facade;

import Decorator.Course;

public class StudentPortalFacade {

    public void enrollInCourse(Course course) {
        System.out.println("Enrolled in course successfully.");
    }

    public void startLearning(Course course) {
        System.out.println("Starting the course...");
        course.deliverContent();
    }

    public void completeCourse(Course course) {
        System.out.println("Course completed! Notification sent to student.\n");
    }
}
