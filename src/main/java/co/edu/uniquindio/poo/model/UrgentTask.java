package co.edu.uniquindio.poo.model;

public class UrgentTask extends TaskDecorator {

    public UrgentTask(TaskComponent task) {
        super(task);
    }

    @Override
    public String getDescription() {
        return "Urgente... " + super.getDescription();
    }

    @Override
    public String getTitle(){
        return "[⚠ Urgente] " + super.getTitle();
    }

    @Override
    public int getId(){
        return super.getId();
    }

    @Override
    public String toString() {
        return "\nTAREA id: " + getId()+ "\nTitulo: " +getTitle() + "\nDescripcion: " + getDescription() + "\n";
    }
}
