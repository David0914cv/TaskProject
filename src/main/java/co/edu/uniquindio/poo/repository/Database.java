package co.edu.uniquindio.poo.repository;

import co.edu.uniquindio.poo.model.TaskComponent;

import java.util.ArrayList;
import java.util.List;

public class Database {

    private static  Database db;
     private List<TaskComponent> listTasks;


    private Database() {
        this.listTasks = new ArrayList<>();

    }

    public static Database getInstance(){
        if(db == null){
            db = new Database();
        }
        return db;
    }

    public void addTask(TaskComponent task){
        this.listTasks.add(task);
    }

    public TaskComponent getTask(int id){
        for (TaskComponent task : this.listTasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public void updateTask(TaskComponent task){
        for (int i = 0; i < this.listTasks.size(); i++) {
            if (this.listTasks.get(i).getId() == task.getId()) {
                this.listTasks.set(i, task);
            }
        }
    }

    public void removeTask(TaskComponent task){
        for (TaskComponent t : this.listTasks){
            if (t.getId() == task.getId()){
                this.listTasks.remove(t);
                return;
            }
        }
    }

    public List<TaskComponent> getListTasks() {
        return listTasks;
    }

    public void setListTasks(List<TaskComponent> listTasks) {
        this.listTasks = listTasks;
    }
}
