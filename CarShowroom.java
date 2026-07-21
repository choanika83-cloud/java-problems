public class CarShowroom()
{
    String carName;
    String carModel;
    static int count = 0;
      Car(String Name, String model)
    {
        carName = Name;
        carModel = model;
        System.out.println("You have created a car of model: " + model);
        count++;
        System.out.println(count);
        return;
    }
    

    








public static void main(String[] args)
{
    
    new Car("0.1", "toyota");
    System.out.println("total cars in showroom " + Car.count);
   

    
    

    
    return; 
    }
    
}

