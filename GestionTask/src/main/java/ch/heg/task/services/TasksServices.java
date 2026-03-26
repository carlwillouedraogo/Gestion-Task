package ch.heg.task.services;

import ch.heg.task.entities.Person;
import ch.heg.task.entities.Statut;
import ch.heg.task.entities.Task;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Component
public class TasksServices {

    private static final Logger LOG = LoggerFactory.getLogger(TasksServices.class);

    @PersistenceContext
    EntityManager entityManager;

    /**
     * Ajouter une nouvelle Task
     * @param task
     * @return Task
     */
    @Transactional
    public Task addTask(final Task task) {
        entityManager.persist(task);
        return task;
    }

    /**
     * Trouver une task par id
     * @param id
     * @return Task
     */
    public Task findById(final Long id) {
        return entityManager.find(Task.class, id);
    }

    /**
     * Trouver toutes les tasks
     * @return liste de Task
     */
    public List<Task> findAllTasks() {
        TypedQuery<Task> query = entityManager.createQuery("SELECT t FROM Task t order by t.dateCreation desc", Task.class);
        return query.getResultList();
    }

    /**
     * Trouver les tasks par statut
     * @param statut
     * @return liste des tasks avec le statut donné
     */
    public List<Task> findByStatus(final Statut statut) {
        TypedQuery<Task> namedQuery = entityManager.createQuery("SELECT t FROM Task t where t.statut = :statut", Task.class);
        namedQuery.setParameter("statut", statut);
        return namedQuery.getResultList();
    }

    /**
     * Mettre à jour une task
     * @param task
     * @return task
     */
    @Transactional
    public Task updateTask(final Task task) {
        entityManager.merge(task);
        return task;
    }

    /**
     * Ajouter plusieurs tasks
     * @param tasks
     */
    @Transactional
    public void addTasks(final List<Task> tasks) {
        try {
            for (Task task: tasks) {
                entityManager.persist(task);
            }
        } catch (Exception e) {
            LOG.error(e.getMessage());
            throw e;
        }
    }

    /**
    * Supprimer une task
    * @param id
    */
    @Transactional
    public void deleteTask(final Long id) {
        Task task = entityManager.find(Task.class, id);
        entityManager.remove(task);
    }

    /**
     * Ajouter plusieurs tasks en mode best effort : les tasks valides sont ajoutées, les tasks invalides sont ignorées et retournées dans une liste d'erreur
     * @param lists
     * @return liste des lignes invalides
     */
    @Transactional
    public List<String> addTasksBestEffort(final List<List<String>> lists) {
        List<String> errorList = new ArrayList<>();
        List<Task> tasks = new ArrayList<>();

        for (List<String> line : lists) {
            if (line.size() == 5) {
                try {
                    tasks.add(buildTaskFromLine(line));
                } catch (Exception e) {
                    LOG.error("Unable to create task from line " + line);
                    errorList.add(line.toString());
                }
            } else {
                LOG.error("Unable to create task from line " + line);
                errorList.add(line.toString());
            }
        }

        for (Task task: tasks) {
            try {
                entityManager.persist(task);
            } catch (Exception e) {
                LOG.error(e.getMessage());
                errorList.add(task.toString());
            }
        }
        return errorList;
    }


    /**
     * Méthode pour construire une task à partir d'une liste de données
     * @param line
     * @return Task
     * @throws Exception
     */
    private Task buildTaskFromLine(final List<String> line) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

        Task newTask = new Task();
        newTask.setDescription(line.get(0));
        String creationDate = line.get(1);
        if (creationDate != null && !creationDate.isEmpty()) {
            newTask.setDateCreation(sdf.parse(creationDate));
        }
        String executionDate = line.get(2);
        if (executionDate != null && !executionDate.isEmpty()) {
            newTask.setDateExecution(sdf.parse(executionDate));
        }
        newTask.setStatut(Statut.valueOf(line.get(3)));
        newTask.setEmailResponsable(line.get(4));
        return newTask;
    }

    /**
     * Ajouter une personne
     * @param person
     * @return person
     */
    @Transactional
    public Person addPerson(final Person person) {
        entityManager.persist(person);
        return person;
    }

    /**
     * Trouver une personne par id
     * @param personId
     * @return person
     */
    public Person findPersonById(final Long personId) {
        return entityManager.find(Person.class, personId);
    }
}
