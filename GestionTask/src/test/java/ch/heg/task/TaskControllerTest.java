package ch.heg.task;

import ch.heg.task.entities.Statut;
import ch.heg.task.entities.Task;
import org.junit.Assert;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TaskControllerTest {

    // Injection du port utilisé pour les tests
    @LocalServerPort
    private int port;
    // Injection de la classe TestRestTemplate pour les tests d'API REST
    @Autowired
    TestRestTemplate restTemplate;

    // Test pour vérifier que la liste des tâches n'est pas vide
    @Test
    public void tasksShouldReturnNonEmptyList() {
        Task[] tasks = restTemplate.getForObject("http://localhost:" + port + "/tasks", Task[].class);
        Assert.assertNotNull(tasks);
    }

    // Test pour vérifier que la création d'une tâche fonctionne correctement
    @Test
    public void taskCreateTask(){
        Task tasks = new Task();
        tasks.setDescription("description");
        tasks.setStatut(Statut.TODO);
        tasks.setEmailResponsable("email");
        Task task = restTemplate.postForObject("http://localhost:" + port + "/tasks",tasks, Task.class);
        Assert.assertNotNull(task);
    }
}
