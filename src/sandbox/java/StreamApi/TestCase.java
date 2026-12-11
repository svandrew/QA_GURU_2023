package StreamApi;

public class TestCase {

    private String name;
    private String status;
    private int duration;
    private String author;

    @Override
    public String toString() {
        return "TestCase{" +
                "name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", duration=" + duration +
                ", author='" + author + '\'' +
                '}';
    }

    TestCase(String name, String status, int duration, String author){
        this.name = name;
        this.status = status;
        this.duration = duration;
        this.author = author;
    }
    String name(){
        return name;
    }

    String status(){
        return status;
    }

    int duration(){
        return duration;
    }

    String author(){
        return author;
    }


}
