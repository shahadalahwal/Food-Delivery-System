
package assignment2;
import java.util.ArrayList;
import java.util.Arrays;
public class FoodDeliverySystem {
  
    private ArrayList <Person> persons = new ArrayList<>();
    private ArrayList <Deliverable> deliverers = new ArrayList<>();
    private ArrayList <Restaurant> restaurants = new ArrayList<>();
    private ArrayList <Order> orders = new ArrayList<>();
    public static int orderNum = 1; // to keep track of the number of orders in the method createOrder

    public FoodDeliverySystem() {
    }
    
    public String addRegularCustomer(int id , String name , String phoneNumber){
        persons.add(new RegularCustomer(id, name, phoneNumber));
        // added the info about the regular customer to the array list persons
        return "Regular Customer " + name  + " added successfully.";
    }
    
    
    public String addGoldenCustomer(int id ,String name , String phoneNumber , double monthlyFee , double disCountRate){
        persons.add(new GoldenMember(id , name ,phoneNumber , monthlyFee , disCountRate));
        // added the info about the golden member to the array list persons
        return "Golden Customer " + name + " added successfully.";  
    }
    
    
    public String addDriver(int id ,String name , String phoneNumber , int driverId , String vehicleType){
        persons.add(new Driver(id ,name ,phoneNumber , driverId , vehicleType));
        deliverers.add(new Driver(id ,name ,phoneNumber , driverId , vehicleType));
        // added the info object about the driver in the array list persons and deliverers
        return "Driver " + name +" added successfully.";   
    }
    
    
    public String addDrone(int droneId , double maxPayload , int batteryLevel){
        deliverers.add(new Drone(droneId , maxPayload ,batteryLevel));
        // added the info about the drone to the array list deliverers
        return "Drone " + droneId + " added successfully.";
    }
    
    public String addRestaurant(int restaurantId, String name, String address){
        restaurants.add(new Restaurant(restaurantId, name, address));
        // add the restaurant info to the array list restaurants
        return "Restaurant " + name + " added successfully.";
    }
    
    public String addMenuItem(int restaurantId, String menuItem){
        //first we need to find the same restaurantId in the restaurant array list
        int index = -1;
        boolean checkId = false; 
        for(int i=0 ; i < restaurants.size() ; i++){
            if(restaurants.get(i).getRestaurantId() == restaurantId){
               restaurants.get(i).addMenuItem(menuItem); // if there is a compatible id then we add it to the addMenuIte method that is found in the Restaurant class
               index = i;
               checkId = true; // made a boolean check to see if the check is true then it means we found a compatible id 
               break;
            }
            else
               checkId = false; // if the check is false that means we didn't find a compatible id 
        }
        
        if(checkId){
            return "Menu item '" + menuItem +"' added to restaurant " + restaurants.get(index).getName();
        }else
            return"The restaurant ID was not found";
    }
    
    public Customer getCustomerById(int customerId){

        // we need to find the Customer object and return it to the main class while using the customer id to find it through persons array list
        int index = -1;
        for(int i=0 ; i< persons.size(); i++){
            if(persons.get(i).getId() == customerId){ // finding the same customerId in persons array list
                index = i; 
                break;}
        }
        Customer customer = (Customer) persons.get(index); // must cast the object into Customer to return the customer object needed in the main class
        return customer;
    }
    
    
    public String createOrder(Customer customer , int restaurantId , String[] items, double deliveryCost ){

        int index = -1;
        for(int i=0; i < restaurants.size() ; i++){
          if(restaurants.get(i).getRestaurantId() == restaurantId){
              index = i;
              break;
          }  
        } // matching to see which restaurantId matches in the array list to have it's object and assign it to restaurant
        
        Restaurant restaurant = restaurants.get(index);
        
       Order order= new Order(orderNum ,customer, restaurant); // using the static ordernum in the beginning of the food system class
       
       ArrayList <String> fooditems = new ArrayList<>(Arrays.asList(items)); // converted items to array list because the method setFoodItems accepts an arry list 
       order.setFoodItems(fooditems);
        
       
       if(customer instanceof GoldenMember){ // if the customer object was a golden member we must apply a discount
           order.setDeliveryCost( deliveryCost - (deliveryCost * ((GoldenMember)customer).getDiscountRate()) ); // the orginal cost subtract from it the discount cost
       }else if(customer instanceof RegularCustomer)
           order.setDeliveryCost(deliveryCost); // without discount because they are regular customers
           
       
       orders.add(order);
      
       return "Order " + orderNum++ + " created successfully for " + customer.getName(); // incrementing the orderNum for the next order
       
       
    }
    
    public Deliverable getDelivererById( int delivererId){
        
        Deliverable deliverer; 
        int index = -1;
        for(int i=0 ; i< deliverers.size() ; i++){
            if(deliverers.get(i) instanceof Driver){ // checking if this driverId is from the object Driver
                if(((Driver)deliverers.get(i)).getDriverId() == delivererId ){
                index= i;
                break;}
            }else if(deliverers.get(i) instanceof Drone){// checking if this driverId is from the object Drone
                if(((Drone)deliverers.get(i)).getDroneId() == delivererId){
                    index = i;
                    break;
                }  
            }
        }
    
            
            if(index != -1) // if true that means we have found the deliverer id and now we can return the object deliverer 
                deliverer = (Deliverable) deliverers.get(index); 
            else
                deliverer = null; // if false it means that this deliverer id is not found and have no deliverer object
            
            
            return deliverer;
    }

    
    public String assignDeliverer(int orderId , Deliverable deliverer){

        String driver = "";
        String drone = "";
        
        int index=-1;
        for(int i=0; i<orders.size() ; i++){
            if(orders.get(i).getOrderId() == orderId){
                index = i; // looking for the index that matches the orderId in orders list
                break;
            }
        }

        for(int i=0; i<deliverers.size() ; i++){ // once we have found the index we will look for it in the deliverers list and assign the deliverer in the setDeliverer method
            if(deliverers.get(i).equals(deliverer)){
                orders.get(index).setDeliverer(deliverer);
                break;
            }
        }
        
        if(deliverer instanceof Driver){ // if it was an object Driver then return the driver name and orderId 
          if(deliverers.contains(getDelivererById(((Driver) deliverer).getDriverId()))){
              driver = "Driver " + ((Driver) deliverer).getName() + " assigned to Order " + orderId;
             }
            }
        else if(deliverer instanceof Drone){ // and if it is a Drone object then return the drone id and it's orderId
               if(deliverers.contains(getDelivererById(((Drone) deliverer).getDroneId())))
                drone = "Drone " + ((Drone) deliverer).getDroneId() + " assigned to Order " + orderId;    
            }
        
        if(deliverer instanceof Driver){
             // if true we return the info of the driver if false then return the info of the drone
            return driver;
        }
        else
            return drone;
        
    }

    
    public String printOrdersByDeliverer(Deliverable deliverer){
        
        StringBuilder printInfo = new StringBuilder(); // used a StringBuilder to keep adding the info together and then return them
                
        printInfo.append("-----Orders delivered by Driver "+ ((Driver) deliverer).getName() + " (ID: " + ((Driver) deliverer).getDriverId() + ")--------\n");
        
            for(int i=0 ; i < orders.size() ; i++){ // this is the big for loop to find the index that matches the deliverer in the orders list
        
             if(deliverer instanceof Driver){ // if the object is Driver then we will print all the information related to Driver
                 if(orders.get(i).getDeliverer() instanceof Driver){
                  if(((Driver) orders.get(i).getDeliverer()).getDriverId() == ((Driver) deliverer).getDriverId()){ // comparing id's to find the index in orders list
                      int indexx = i;
                 
            printInfo.append("===============================================================\n");
            String printing1 = String.format("%-10s %-15s %-20s %-15s", "Order ID" , "Customer" , "Restaurant" , "Delivery Cost \n"); // printing the info in an organzide way
            printInfo.append(printing1);
            String printing2 = String.format("%-10d %-15s %-20s %-15.2f\n" , orders.get(indexx).getOrderId() , orders.get(indexx).getCustomer().getName() , orders.get(indexx).getRestaurant().getName() , orders.get(indexx).getDeliveryCost());
            printInfo.append(printing2);
            printInfo.append("-----------------------------Items---------------------------\n"); 
            
            for(int x=0; x < orders.get(indexx).getFoodItems().size() ; x++){ // to find the food items for every order that was made 
                printInfo.append(x+1 +"-"+ orders.get(indexx).getFoodItems().get(x).toString() +"\n"); // to get the object that has the food items and print them
            }
            
            printInfo.append("==============================End==============================\n");
                  }
                }
                 
                 
             } else if(deliverer instanceof Drone){ // if it was a drone we will do the same thing but for the drone with few changes 
                 if(orders.get(i).getDeliverer() instanceof Drone){
                   if(((Drone) orders.get(i).getDeliverer()).getDroneId() == ((Drone) deliverer).getDroneId()){                  
                     int indexx = i;
                     
            printInfo.append("===============================================================\n");
            String printing1 = String.format("%-10s %-15s %-20s %-15s", "Order ID" , "Customer" , "Restaurant" , "Delivery Cost/n");
            printInfo.append(printing1 );
            String printing2 = String.format("%-10d %-15s %-20s %-15.2f" , orders.get(indexx).getOrderId() , orders.get(indexx).getCustomer().getName() , orders.get(indexx).getRestaurant().getName() , orders.get(indexx).getDeliveryCost() + "\n");
            printInfo.append(printing2);
            printInfo.append("-----------------------------Items---------------------------\n");
            
            for(int x=0; x < orders.get(indexx).getFoodItems().size() ; x++){
                printInfo.append(x+1 +"-"+ orders.get(indexx).getFoodItems().get(x).toString() +"\n");
            }
            
            printInfo.append("==============================End==============================\n");            
                     
                   }   
                 }
             }else
                 printInfo.append("No orders found");
            }
       
             
        
        return printInfo.toString();
    }
    
    public String getTotalCostByDeliverer(int delivererId){
        
        String driver = "";
        String drone = "";
        boolean check= true ; // i made this check just so i could be able to return the driver or drone string because i can't make a return statment inside the for loop
        double totalCost = 0; // we will add to this cost weither it is driver cost or drone cost
       
        
        for(int i=0; i < orders.size() ; i++){
            if(orders.get(i).getDeliverer() instanceof Driver){ // if the object is driver then we will find it's total cost
                if(((Driver) orders.get(i).getDeliverer()).getDriverId() == delivererId){ // comparting id to find the index in the orders list
                    totalCost += orders.get(i).getDeliveryCost();
                    driver = String.format("The Driver with ID %d has earned $%.2f for deliveries." , ((Driver) orders.get(i).getDeliverer()).getDriverId(), totalCost);
                    check = true;} // if true this means that the object is driver
            }
            else
                if(orders.get(i).getDeliverer() instanceof Drone){ // if the object is drone then we will find it's total cost
                    if(((Drone) orders.get(i).getDeliverer()).getDroneId() == delivererId){
                     totalCost += orders.get(i).getDeliveryCost();
                    drone = String.format("The Drone with ID %d has earned $%.2f for deliveries." , ((Drone) orders.get(i).getDeliverer()).getDroneId(), totalCost);
                    check = false; // and if false this means that the object is Drone 
                    }
                }
                
        }
        
        if(check)
        return driver;
          else
        return drone;

    }
    
    public String printOrdersByCustomer(int customerId){
        
        StringBuilder printCustomer = new StringBuilder();
        
        int index = -1;
        for(int i=0; i < orders.size() ; i++){
            if(orders.get(i).getCustomer().getId() == customerId)
                index = i; //  matching the cutomerId to get the customer object in orders list
        }
        printCustomer.append("------------- Orders for Customer: "+ orders.get(index).getCustomer().getName() +" (ID: "+ orders.get(index).getCustomer().getId() + ")------------\n");
        
        
        for(int i=0 ; i < orders.size() ; i++){
            if(orders.get(i).getCustomer() instanceof GoldenMember){ // could be a golden member or a regular customer
                if(orders.get(i).getCustomer().getId() == customerId){ // matching id to get the customer object 
                    int index_golden = i;
                    
                    int orderId = orders.get(i).getOrderId();
                    String customerType = "Golden";
                    String restaurantName = orders.get(i).getRestaurant().getName();
                    double discountRate = ((GoldenMember)orders.get(i).getCustomer()).getDiscountRate();
                    double deliveryCost = orders.get(i).getDeliveryCost();
                   
                    printCustomer.append("-------------------------------------------------------------\n");
                    printCustomer.append("Order ID      : " + orderId+"\n");
                    printCustomer.append("Customer Type : " + customerType+"\n");
                    printCustomer.append("Restaurant    : " + restaurantName+"\n");
                    printCustomer.append("Discount Rate : " + discountRate+"\n");
                    printCustomer.append(String.format( "Delivery Cost : %.2f\n" , deliveryCost));
                    printCustomer.append("Items:\n");
                    
                    for(int x=0; x < orders.get(index_golden).getFoodItems().size() ; x++){
                        int j= x + 1; // added 1 to the x so that when list the food items it begins with 1 like shown in the output
                        printCustomer.append("   "+j+". "+ orders.get(index_golden).getFoodItems().get(x).toString() +"\n");
                    }
                    
                    if(orders.get(i).getDeliverer() instanceof Driver){ // here to see it was delivered by who a driver or a drone
                        String DriverName = ((Driver)orders.get(i).getDeliverer()).getName();
                        int DriverId = ((Driver)orders.get(i).getDeliverer()).getDriverId();
                        printCustomer.append("Delivered by  : Driver "+DriverName+" (ID: "+DriverId+")\n");
                    }
                    else if(orders.get(i).getDeliverer() instanceof Drone){
                        int DroneId = ((Drone)orders.get(i).getDeliverer()).getDroneId();
                        printCustomer.append("Delivered by  : Drone (ID: "+ DroneId +")\n");
                    }
                    
                    printCustomer.append("-------------------------------------------------------------\n");                    
                    
                }
            }
            else if(orders.get(i).getCustomer() instanceof RegularCustomer){ // here if it was a regular customer we will do the same things with a few changes 
                if(orders.get(i).getCustomer().getId() == customerId){
                  int index_regular = i;
                  
                    int orderId = orders.get(i).getOrderId();
                    String customerType = "Regular";
                    String restaurantName = orders.get(i).getRestaurant().getName();
                    double discountRate = 0.0; // because regular customers don't have discount
                    double deliveryCost = orders.get(i).getDeliveryCost();
                    
                    printCustomer.append("-------------------------------------------------------------\n");
                    printCustomer.append("Order ID      : " + orderId+"\n");
                    printCustomer.append("Customer Type : " + customerType+"\n");
                    printCustomer.append("Restaurant    : " + restaurantName+"\n");
                    printCustomer.append("Discount Rate : " + discountRate+"\n");
                    printCustomer.append(String.format( "Delivery Cost : %.2f\n" , deliveryCost));
                    printCustomer.append("Items:\n");

                    for(int x=0; x < orders.get(index_regular).getFoodItems().size() ; x++){
                        int j= x + 1;
                        printCustomer.append("   "+j+". "+ orders.get(index_regular).getFoodItems().get(x).toString() +"\n");
                    }                   
                  
                    if(orders.get(i).getDeliverer() instanceof Driver){
                        String DriverName = ((Driver)orders.get(i).getDeliverer()).getName();
                        int DriverId = ((Driver)orders.get(i).getDeliverer()).getDriverId();
                        printCustomer.append("Delivered by  : Driver "+DriverName+" (ID: "+DriverId+")\n");
                    }
                    else if(orders.get(i).getDeliverer() instanceof Drone){
                        int DroneId = ((Drone)orders.get(i).getDeliverer()).getDroneId();
                        printCustomer.append("Delivered by  : Drone (ID: "+ DroneId +")\n");
                    } 
                    
                    printCustomer.append("-------------------------------------------------------------\n");                    
                }
            }
            else
                printCustomer.append("No orders found");
            
            
        }
        
        return printCustomer.toString();
    }
    
    
}
