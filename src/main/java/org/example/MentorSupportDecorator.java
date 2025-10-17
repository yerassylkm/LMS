package org.example;

public class MentorSupportDecorator extends CourseDecorator {

    public MentorSupportDecorator(Course course) {
        super(course);
    }

    @Override
    public void deliverContent() {
        super.deliverContent();
        System.out.println("Personal mentor support added.");
    }
}
