package co.edu.uniquindio.poo.model;

public class TaskSimple implements TaskComponent {

    private String title,description;
    private int id;

    private TaskSimple(Builder builder){
        this.title = builder.title;
        this.description = builder.description;
        this.id= builder.id;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "\nTAREA id: " + getId()+ "\nTitulo: " +getTitle() + "\nDescripcion: " + getDescription() + "\n";
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    public static class Builder{
        private String title,description;
        private int id;

        public Builder title(String title){
            this.title = title;
            return this;
        }

        public Builder description(String description){
            this.description = description;
            return this;
        }

        public Builder id(int id){
            this.id = id;
            return this;
        }

        public TaskSimple build(){
            return new TaskSimple(this);
        }
    }
}
