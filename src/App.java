import java.util.ArrayList;
import java.util.List;

import controllers.TicketController;
import models.TicketSoporte;

public class App {
    public static void main(String[] args) throws Exception {
        List<TicketSoporte> tickets= new ArrayList<>();
        tickets.add(new TicketSoporte("TK_104", "Ana Torres",5));
        tickets.add(new TicketSoporte("TK_101", "Luis Mora",2));
        tickets.add(new TicketSoporte("TK_108", "Carlos Vega",4));
        tickets.add(new TicketSoporte("tK_104", "Ana Torres",5));
        tickets.add(new TicketSoporte("TK_103", "Luis Andrade",3));
        tickets.add(new TicketSoporte("TK_107", "Mateo Rojas",1));
        tickets.add(new TicketSoporte("TK_102", "Sofia Cordero",4));
        tickets.add(new TicketSoporte("TK_106", "Carlos Mendez",5));
        tickets.add(new TicketSoporte("TK_105", "Ana Molina",2));

        runMetodoUno(tickets);
        runMetodoDos(tickets);
        
    }

    private static void runMetodoDos(List<TicketSoporte> tickets) {
        TicketController metodo2= new TicketController();
        System.out.println("AQUIIIIIIIIIIIIIIIIIII");
        System.out.println(metodo2.agruparCodigosPorPrioridad(tickets));
       
    }

    private static void runMetodoUno(List<TicketSoporte> tickets) {
       TicketController metodo1= new TicketController();
       System.out.println(metodo1.filtrarYOrdenarTickets(tickets, 1));
    }

}
