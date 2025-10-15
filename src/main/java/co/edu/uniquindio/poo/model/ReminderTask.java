package co.edu.uniquindio.poo.model;

public class ReminderTask extends TaskDecorator {
    public ReminderTask(TaskComponent task) {
        super(task);
    }

    @Override
    public String getDescription() {
        return "Recordatorio... " + super.getDescription();
    }

    @Override
    public String getTitle(){
        return "[⏰ Recordatorio] " + super.getTitle();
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
