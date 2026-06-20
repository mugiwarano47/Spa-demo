package za.ac.tut.spaqueue;

import java.util.Scanner;
public class SpaDemo extends SpaQueue
{

    public SpaDemo(int size) {
        super(size);
    }

    public static void main(String[] args)
    {
        int size = 0;
        int number = 0;
        String name = "";
        Scanner scan =  new Scanner(System.in);

        System.out.print("Enter the number of clients that may join the queue today(1-5): ");
        size = scan.nextInt();
        System.out.println("");

        SpaQueue queue1 = new SpaQueue(size);

        for(int i = 1; i<=7; i++)
        {
            System.out.print("Enter the name of number "+i+" to join the queue: ");
            name = scan.next() ;
            try
            {
                queue1.joinQueue(name);
                System.out.print(name + " has joined the queue!!\n");
            }
            catch(QueueFullException e)
            {
                System.out.println("");
                System.out.println(e.toString());
                System.out.println("");
                break;
            }
        }

        System.out.print("Enter the number of clients to remove from the queue: ");
        number = scan.nextInt();

        for(int i = 0; i<number; i++)
        {
            try
            {
                name = queue1.getNameFromQueue();
                System.out.println(name + " has been removed from the queue");
            }
            catch(QueueEmptyException e)
            {
                System.out.println("");
                System.out.println(e.getMessage());
                break;
            }
        }
    }

}