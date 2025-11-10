package exercicioGS.gg.exercicioGS;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ExercicioGsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExercicioGsApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner() {
        return args -> {
            // Código que será executado no final da inicialização
            System.out.println("----------------------------------------------");
            System.out.println("✅ API REST TechPoint INICIALIZADA com sucesso!");
            System.out.println("🌐 Endpoints disponíveis em http://localhost:8080");
            System.out.println("----------------------------------------------");
        };
    }
}
