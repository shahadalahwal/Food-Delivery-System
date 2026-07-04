
// shahad Alahwal 
// ID 2412105   GCS 
package assignment2;
import java.util.Scanner;
import java.io.*;

public class Assignment2 {
    
    public static void main(String[] args) throws Exception {
    
        File inputFile = new File("input.txt"); 
        Scanner in = new Scanner(inputFile);
        
        File outputFile = new File("output.txt");
        PrintWriter out = new PrintWriter(outputFile); // creating a new output file 
        
        if(!(inputFile.exists())){
            out.println("The file does not exist. ");
            System.exit(0);
        }

        if(!(outputFile.exists())){
            out.println("The file does not exist. ");
            System.exit(0);
        }
        
        FoodDeliverySystem foodSystem = new FoodDeliverySystem(); // creating an object of the big class to use all of it's methods 
        
        while(in.hasNext()){ // to check if there is more words in the imput file
            
            String read = in.nextLine();
            String[] readLine = read.split("[,]"); // splitting when we find a comma to have every word by itself 
            
            
            if(readLine[0].matches("addRegularCustomer")){
                int id = Integer.parseInt(readLine[1]);
                String name = readLine[2];
                String phoneNumber = readLine[3];
                
                String regular = foodSystem.addRegularCustomer(id, name , phoneNumber);
                out.println(regular);
                out.println();
            }
            
            else if(readLine[0].matches("addGoldenCustomer")){
                int id = Integer.parseInt(readLine[1]);
                String name = readLine[2];
                String phoneNumber = readLine[3];
                double monthlyFee = Double.parseDouble(readLine[4]);
                double discountRate = Double.parseDouble(readLine[5]);
                
                String golden = foodSystem.addGoldenCustomer(id, name , phoneNumber , monthlyFee , discountRate);
                out.println(golden);
                out.println();
            }
            
            else if(readLine[0].matches("addDriver")){
                int id = Integer.parseInt(readLine[1]);
                String name = readLine[2];
                String phoneNumber = readLine[3];
                int driverId = Integer.parseInt(readLine[4]);
                String vehicleType = readLine[5];
                
                String driver = foodSystem.addDriver(id, name, phoneNumber, driverId, vehicleType);
                out.println(driver);
                out.println();
                
            }
            
            else if(readLine[0].matches("addDrone")){
                int droneId = Integer.parseInt(readLine[1]);
                double maxPayload = Double.parseDouble(readLine[2]);
                int batteryLevel = Integer.parseInt(readLine[3]);
             
                String drone = foodSystem.addDrone(droneId, maxPayload, batteryLevel);
                out.println(drone);
                out.println();
                
            }
            
            else if(readLine[0].matches("addRestaurant")){
                int restaurantId = Integer.parseInt(readLine[1]);
                String name = readLine[2];
                String address = readLine[3];
                
                String restaurant = foodSystem.addRestaurant(restaurantId, name, address);
                out.println(restaurant);
                out.println();
                
            }
            
            else if(readLine[0].matches("addMenuItem")){
                int restaurantId = Integer.parseInt(readLine[1]);
                String[] restaurantName = readLine[2].split("[#]");
               
                for(int i= 0; i< restaurantName.length ; i++){
                    String name = restaurantName[i];
                    String menu = foodSystem.addMenuItem(restaurantId, name);
                    out.println(menu);
                    out.println();   
                }
                    
            }
            
            else if(readLine[0].matches("createOrder")){
                
                int customerId = Integer.valueOf(readLine[1]);
                int restaurantId = Integer.valueOf(readLine[2]);
                String[] items = readLine[3].split("[#]");
                double deliveryCost = Double.valueOf(readLine[4]);
                
                Customer customer = foodSystem.getCustomerById(customerId); // got the customer object first from this method using it's customer id to be able to use the method creatOrder
                String create_order = foodSystem.createOrder(customer, restaurantId, items, deliveryCost);
                out.println(create_order);
                out.println();
                
            }
            
            else if(readLine[0].matches("assignDeliverer")){
                int orderId = Integer.valueOf(readLine[1]);
                int delivererId = Integer.valueOf(readLine[2]);
                
                Deliverable deliverer = foodSystem.getDelivererById(delivererId); // also getting the deliverer object to be able to use the method assignDeliverer
                
                String assignDeliverer = foodSystem.assignDeliverer(orderId, deliverer);
                out.println(assignDeliverer);
                out.println();
         
            }
            
            else if(readLine[0].matches("printOrdersByDeliverer")){
                
               int delivererId = Integer.valueOf(readLine[1]); 
               Deliverable deliverer = foodSystem.getDelivererById(delivererId);
               String printOrders = foodSystem.printOrdersByDeliverer(deliverer);
                out.println(printOrders);
                out.println();
            }
            
            else if(readLine[0].matches("getTotalCostByDelivererId")){
                int delivererId = Integer.valueOf(readLine[1]); 
                String deliverer_ID = foodSystem.getTotalCostByDeliverer(delivererId);
                out.println(deliverer_ID);
                out.println();
            }
            
            else if(readLine[0].matches("printOrdersByCustomer")){
                int customerId = Integer.valueOf(readLine[1]);
                String printCustomers = foodSystem.printOrdersByCustomer(customerId);
                out.println(printCustomers);
                out.println();
            }
               
        }
        
        out.flush();
        out.close();
       


        
    }
    
}
