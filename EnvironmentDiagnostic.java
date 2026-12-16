
package edu.haramaya.cosc3053.day01;

public class EnvironmentDiagnostic {

    public static void main(String[] args) {


        System.out.println("=== HARAMAYA CS: DAY 01 ===");


        String javaVer = System.getProperty("java.version");
        System.out.println("Java Version : " + javaVer);

        // TODO 1.3: Retrieve and print OS name and architecture
        String osName = System.getProperty("os.name");
        String osArch = System.getProperty("os.arch");

        System.out.println("OS Name      : " + osName);
        System.out.println("OS Arch      : " + osArch);

        // TODO 1.4: Retrieve and print username
        String userName = System.getProperty("user.name");
        System.out.println("User Name    : " + userName);
        String userPassword=System.getProperty("user.password");
        System.out.println(userPassword);
    }
}
