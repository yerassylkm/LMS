package Builder;

import Decorator.*;

public class CourseBuilder {
    private Course course;

    public CourseBuilder(String type) {
        if (type.equalsIgnoreCase("math")) {
            this.course = new MathCourse();
        } else if (type.equalsIgnoreCase("programming")) {
            this.course = new ProgrammingCourse();
        }
    }

    public CourseBuilder addCertificate() {
        course = new CertificateDecorator(course);
        return this;
    }

    public CourseBuilder addMentorSupport() {
        course = new MentorSupportDecorator(course);
        return this;
    }

    public CourseBuilder addGamification() {
        course = new GamificationDecorator(course);
        return this;
    }

    public Course build() {
        return course;
    }
}

