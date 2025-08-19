package dio.aula;

import dio.aula.model.User;
import dio.aula.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class StartApp implements CommandLineRunner {
    @Autowired
    private UserRepository repository;
    @Override
    public void run(String... args) throws Exception {
      User user = new User();
      user.setNome("Caua");
      user.setUsername("Cauag");
      user.setPassword("123456");

      repository.save(user);

      for(User user1: repository.findAll()){
            System.out.println(user1);
        }
    }
}
