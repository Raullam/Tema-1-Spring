package cat.paucasesnovescifp.unitat1.service;

import cat.paucasesnovescifp.unitat1.domain.Ticket;
import org.springframework.stereotype.Service;

@Service
public class TicketService {
    private Ticket ticketService1;
    private Ticket ticketService2;

    public TicketService(Ticket ticketService1, Ticket ticketService2) {
        this.ticketService1 = ticketService1;
        this.ticketService2 = ticketService2;
    }

    public String printTicket() {
        return "ticket1 " + ticketService1.getId() +
                "ticket2 " + ticketService2.getId();
    }


}
