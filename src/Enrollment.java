import java.io.*;
import java.util.*;

public class Enrollment {
      private static final String File = "tasks.ser";
      private static List<Task> tasks = new ArrayList<>();

      public static void init()
      {
          loadTasks();
      }

      public static void run()
      {
          Scanner sc=new Scanner(System.in);
          while (true)
          {
              System.out.println("\n1.Add  2.View  3.Done  4.Delete  5.Exit");
              int ch = sc.nextInt();
              sc.nextLine();
              switch (ch)
              {
                  case 1 -> addTask(sc);
                  case 2 -> viewTasks();
                  case 3 -> markTaskDone(sc);
                  case 4 -> deleteTask(sc);
                  case 5 -> {
                      saveTasks();
                      return;
                  }
              }
          }
      }
      private  static void addTask(Scanner sc)
      {
          System.out.println("Enter The New Task:");
          tasks.add(new Task(sc.nextLine()));
      }

      private static void viewTasks()
      {
          for(int i=0; i<tasks.size();i++)
          {
              System.out.println((i+1) +" "+tasks.get(i));
          }
      }

      private static void markTaskDone(Scanner sc)
      {
          System.out.println("Task no to mark done:");
          tasks.get(sc.nextInt()-1).markDone();
      }
      private static void deleteTask(Scanner sc)
      {
          System.out.println("Enter the tasks to remove");
          tasks.remove(sc.nextInt()-1);
      }

      private static void saveTasks()
      {
          try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(File)))
          {
              oos.writeObject(tasks);
              System.out.println("Tasks saved at: " + new File(File).getAbsolutePath());
          } catch (IOException e) {
              e.printStackTrace();
          }
      }

      private static void loadTasks()
      {
          try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(File)))
          {
              tasks = (List<Task>) ois.readObject();
              System.out.println("Loaded:" +tasks.size() + "taksk.");

          }catch (Exception ignored){}
      }








}
