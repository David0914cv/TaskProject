package co.edu.uniquindio.poo.model;

public abstract class TaskDecorator implements TaskComponent {

    protected TaskComponent task;

    public TaskDecorator(TaskComponent task) {
        this.task = task;
    }

    @Override
    public String getDescription() {
        return task.getDescription();
    }

    @Override
    public String getTitle() {
        return task.getTitle();
    }

    @Override
    public int getId() {
        return task.getId();
    }

    @Override
    public void setTitle(String title) {
        task.setTitle(title);
    }

    @Override
    public void setDescription(String description) {
        task.setDescription(description);
    }

}
