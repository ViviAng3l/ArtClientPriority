import java.util.ArrayList;
import java.util.Collections;

public class ProjectOneTester {

    // You are an artist who recieves many clients for commissions.
    // With this many clients you can not keep track of all of them neatly.
    // To solve this problem you decide to create a commission tracker,
    // which should list the ones with deadlines approaching sooner first.
    // Since you work with both digital art and traditional materials, it is
    // more convenient to specify which one the client wants. Perhaps you
    // work faster doing digital art, so if two clients have deadlines approaching
    // at the same time, it is easier to get an idea of which to prioritize.

    public static void main(String[] args){

        // Base Prices -------------
        // Sketch: $10.00
        // Outlined: $25.00
        // Fully rendered: $50.00

        ArrayList<Client> client_list = new ArrayList<>(); // this holds all the clients added initially, not in proper order.

        // -------------- Example 1: Client may have reserved a commission slot but have not provided further details.
        //                           'Client' parent class can be useful for situations like these.
        Client client1 = new Client("john.doe@email.com", 20, 10.00);
        System.out.println(client1.toString());

        client_list.add(client1);
        System.out.println("\n");

        // -------------- Example 2: Client wants to change software, price will now change.
        DigitalClient client2 = new DigitalClient(
            "alen1234@email.com",
            13,
            50.00, // fully rendered art
            "Procreate",
            "12x11"  
        );

        System.out.println(client2.toString()); // initially
        client2.setSoftware("CSP"); // CSP has a %5 percent fee, price should increase.
        System.out.println(client2.toString());

        client_list.add(client2);
        System.out.println("\n");

        // -------------- Example 3: Client wants to change material.
        TraditionalClient client3 = new TraditionalClient(
            "toji.fushiguro@email.com",
            3,
            25.00,
            "oil",
            "4x4",
            5
        );

        System.out.println(client3.toString()); // initially
        client3.setMaterial("watercolour"); // material is now changed to watercolour.
        System.out.println(client3.toString());

        client_list.add(client3);
        System.out.println("\n");

        // -------------- Example 4: Client wants to change software, price will now change + dimensions are decreased.
        DigitalClient client4 = new DigitalClient(
            "hello.kitty@email.com",
            3,
            50.00, // fully rendered art
            "Procreate",
            "12x11"  
        );

        System.out.println(client4.toString()); // initially
        client4.setSoftware("CSP"); // CSP has a %5 percent fee, price should increase.
        client4.setCanvasSize("6x7");
        System.out.println(client4.toString()); // compare this with example 1, because canvas dimensions have decreased, so has the price.

        client_list.add(client4);
        System.out.println("\n");

        Collections.sort(client_list); // Now, use sort method using our compareTo method.
        System.out.println(client_list);
    }

}
