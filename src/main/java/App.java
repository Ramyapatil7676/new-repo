
public class App {

    public static void main(String[] args) {

        String version = System.getenv("APP_VERSION");

        if (version == null) {
            version = "v1.0";
        }

        System.out.println(
            "Hello Students! Running Container Build: " + version
        );
    }
}
