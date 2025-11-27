package com.lab12;

import com.lab12.models.Course;
import com.lab12.models.OnlineCourse;
import com.lab12.models.OnSiteCourse;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        CourseTest.class,
        OnlineCourseTest.class,
        OnSiteCourseTest.class
})
public class AllTestsSuite {
}
