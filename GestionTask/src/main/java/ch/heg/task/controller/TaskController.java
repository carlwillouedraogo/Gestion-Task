package ch.heg.task.controller;

import ch.heg.task.entities.Statut;
import ch.heg.task.entities.Task;
import ch.heg.task.services.TasksServices;
import jakarta.annotation.security.RolesAllowed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Slf4j
@RestController
//@RolesAllowed("admin")
public class TaskController {

    private final TasksServices tasksServices;

    /**
     * Ajouter une nouvelle Task
     * @param tasksServices
     */
    public TaskController(TasksServices tasksServices) {
        this.tasksServices = tasksServices;
    }
    /**
     * Trouver toutes les tasks
     * @return liste de Task
     */
    @RequestMapping(method = RequestMethod.GET, path = "/tasks")
    public List<Task> Tasks() {
        return tasksServices.findAllTasks();
    }

    /**
     * Trouver une task par id
     * @param id
     * @return Task
     */
    @RequestMapping(method = RequestMethod.GET, path = "/tasks/{id}")
    public Task allTasks(@RequestHeader(value="User-Agent") String userAgent, @PathVariable Long id) {
        log.info("Receive query with user-agent : %s".formatted(userAgent));
        return tasksServices.findById(id);
    }

    /**
     * Créer une nouvelle task
     * @param task
     * @return liste de Task
     */
    @RequestMapping(method = RequestMethod.POST, path = "/tasks")
    public Task createTask(@RequestBody Task task) {
        task.setDateCreation(new Date());
        return tasksServices.addTask(task);
    }

    /**
     * Mettre à jour une task
     * @param task
     * @return Task
     */
    @RequestMapping(method = RequestMethod.PUT, path = "/tasks")
    public Task updateTask(@RequestBody Task task) {
        return tasksServices.updateTask(task);
    }
    /**
     * Supprimer une task par id
     * @param id
     */
    @RequestMapping(method = RequestMethod.DELETE, path = "/tasks/{id}")
    public void deleteTask(@PathVariable Long id) {
        tasksServices.deleteTask(id);
    }
    /**
     * Trouver les tasks par statut
     * @param status
     * @return liste de Task
     */
    @GetMapping("/tasks/searchbystatus")
    public List<Task> getTasks(@RequestHeader(value = "x-version", required = false) String version, @RequestParam String status) {
        log.info("Receive query with x-version : %s".formatted(version));
        return tasksServices.findByStatus(Statut.valueOf(status));
    }
}
