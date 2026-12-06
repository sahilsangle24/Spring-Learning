package Spring.Demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        // Step 1
        System.out.println("Main method : Hello spring ");

        // Step 2: Create IoC container
        ApplicationContext context =
                new ClassPathXmlApplicationContext("application-context.xml");

        // Step 3: Retrieve Spring Bean
        FirstProgram bean =
                context.getBean("program01", FirstProgram.class);

        // Step 4: Call method
        bean.m1();
    }
}