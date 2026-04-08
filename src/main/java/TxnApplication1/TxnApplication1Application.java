package TxnApplication1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class TxnApplication1Application {

	public static void main(String[] args) {

		SpringApplication.run(TxnApplication1Application.class, args);

	}

}
