package POJO;

public class GetCourseResponsePojoclass {
    private String instructor;
    private String url;
    private String services;
    private String expertise;
    private Coursespojoclass courses;     //here return type should be class because it array of json we have specified separately in the another class file
    private String linkedIn;


    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getServices() {
        return services;
    }

    public void setServices(String services) {
        this.services = services;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public Coursespojoclass getCourses() {
        return courses;
    }

    public void setCourses(Coursespojoclass courses) {
        this.courses = courses;
    }

    public String getLinkedIn() {
        return linkedIn;
    }

    public void setLinkedIn(String linkedIn) {
        this.linkedIn = linkedIn;
    }






}
