package co.edu.uniquindio.poo;

import co.edu.uniquindio.poo.model.ReminderTask;
import co.edu.uniquindio.poo.model.TaskComponent;
import co.edu.uniquindio.poo.model.TaskSimple;
import co.edu.uniquindio.poo.model.UrgentTask;
import co.edu.uniquindio.poo.repository.Database;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        Database db = Database.getInstance();
        int option;
        do{
            option= Integer.parseInt(JOptionPane.showInputDialog("Menú de opciones:\n" +
                    "1. Crear Tarea\n" +
                    "2. Listar Tareas\n" +
                    "3. Actualizar tarea\n" +
                    "4. Eliminar tarea\n" +
                    "5. Salir"));

            switch(option){
                case 1:

                    int typeTask =Integer.parseInt(JOptionPane.showInputDialog("OPCIONES:\n"
                    + "1. Tarea simple\n"
                    + "2. Tarea Urgente\n"
                    + "3. Tarea con Recordatorio\n"));

                    String title= JOptionPane.showInputDialog("Ingrese el titulo");
                    String description= JOptionPane.showInputDialog("Ingrese el descripcion");

                    if(typeTask == 1){
                        TaskComponent task = new TaskSimple.Builder()
                                .id(db.getListTasks().size()+1)
                                .title(title)
                                .description(description)
                                .build();
                        db.addTask(task);
                    }

                    if(typeTask == 2){
                        TaskComponent task = new TaskSimple.Builder()
                                .id(db.getListTasks().size()+1)
                                .title(title)
                                .description(description)
                                .build();
                        TaskComponent taskUrgent= new UrgentTask(task);
                        db.addTask(taskUrgent);
                    }

                    if(typeTask == 3){
                        TaskComponent task = new TaskSimple.Builder()
                                .id(db.getListTasks().size()+1)
                                .title(title)
                                .description(description)
                                .build();
                        TaskComponent taskReminder= new ReminderTask(task);
                        db.addTask(taskReminder);
                    }

                    break;

                case 2:
                    JOptionPane.showMessageDialog(null, db.getListTasks());
                    break;

                case 3:
                    int idTask= Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de id de la tarea"));
                    TaskComponent task=db.getTask(idTask);

                    if (task != null){
                        String titleUpdate= JOptionPane.showInputDialog("Ingrese el titulo");
                        String descriptionUpdate= JOptionPane.showInputDialog("Ingrese el descripcion");

                        task.setTitle(titleUpdate);
                        task.setDescription(descriptionUpdate);

                        db.updateTask(task);

                    }else{
                        JOptionPane.showMessageDialog(null, "La tarea no existe");
                    }
                    break;

                case 4:
                    int idTaskDelete= Integer.parseInt(JOptionPane.showInputDialog("Ingrese el id de la tarea"));

                    TaskComponent taskDelete=db.getTask(idTaskDelete);

                    if (taskDelete != null){
                        db.removeTask(taskDelete);
                        JOptionPane.showMessageDialog(null, "Tarea eliminada");
                    }else{
                        JOptionPane.showMessageDialog(null, "La tarea no existe");
                    }

                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, "Vuelva pronto!! 🤠");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
                    break;
            }
        }while(option != 5);
    }
}