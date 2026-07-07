package controllers;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.TicketSoporte;

public class TicketController { 
  public Set<TicketSoporte> filtrarYOrdenarTickets(List<TicketSoporte> tickets, int prioridadMinima){
     Set<TicketSoporte> ticket1= new TreeSet<>((t1,t2)-> {
      int comparador= Integer.compare(t2.getPrioridad(),t1.getPrioridad());
      if(comparador !=0){
        return comparador;
      }
      return t2.getCodigo().compareToIgnoreCase(t1.getCodigo());
      
     });
     for (TicketSoporte ticketSoporte : tickets) {
      if(ticketSoporte.getPrioridad()>=prioridadMinima){
        ticket1.add(ticketSoporte);
      }
      
     }
     return ticket1;
  }
  public Map<String,Set<String>> agruparCodigosPorPrioridad(List<TicketSoporte> tickets){
    Map<String,Set<String>> mapa = new TreeMap<>();
    mapa.put("ALTA", new TreeSet<>());
    mapa.put("MEDIA", new TreeSet<>());
    mapa.put("BAJA", new TreeSet<>());
    for (TicketSoporte ticketSoporte : tickets) {
      String codigo= ticketSoporte.getCodigo();
      if( ticketSoporte.getPrioridad()>=4){
        mapa.get("ALTA").add(codigo);
      }else if(ticketSoporte.getPrioridad()==2){
        mapa.get("MEDIA").add(codigo);
      }else if(ticketSoporte.getPrioridad()==3){
        mapa.get("MEDIA").add(codigo);
      }else if(ticketSoporte.getPrioridad()==1){
        mapa.get("BAJA").add(codigo);
      }
    }
    return mapa;
    



  }
  
}
