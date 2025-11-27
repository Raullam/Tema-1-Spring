package cat.paucasesnovescifp.unitat1.controller;

import cat.paucasesnovescifp.unitat1.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Unitat1Controller {
  // Aqui ponemos los services(Dependencias) que queremos usar
  private final Cotxo cotxo;
  private final ContadorServiceA contadorServiceA;
  private final ContadorServiceB contadorServiceB;
  private final TicketService ticketService;
  private final RequestService requestService;
  private final SessionService sessionService;
  private final HeavyService heavyService;
  private final ReportService reportService;

  @Autowired
  public Unitat1Controller(
    Cotxo cotxo,
    ContadorServiceA contadorServiceA,
    ContadorServiceB contadorServiceB,
    TicketService ticketService,
    RequestService requestService,
    SessionService sessionService,
    HeavyService heavyService,
    ReportService reportService
  ) {
    this.cotxo = cotxo;
    this.contadorServiceA = contadorServiceA;
    this.contadorServiceB = contadorServiceB;
    this.ticketService = ticketService;
    this.requestService = requestService;
    this.sessionService = sessionService;
    this.heavyService = heavyService;
    this.reportService = reportService;
  }

  @GetMapping("/")
  public String hello() {
    return "Hello World";
  }

  @GetMapping("/cotxo")
  public String conduirCotxe() {
    return cotxo.conduir();
  }

  @GetMapping("/singleton")
  public String singleton() {
    String a = contadorServiceA.print();
    String b = contadorServiceB.print();
    return a + b;
  }

  @GetMapping("/prototype")
  public String prototype() {
    return ticketService.printTicket();
  }

  @GetMapping("/request")
  public String request() {
    return requestService.getRequestBeanId();
  }

  @GetMapping("/session")
  public String session() {
    return sessionService.getSessionBeanId();
  }

  @GetMapping("/heavy")
  public String heavyBean() {
    return heavyService.doWork();
  }

  @GetMapping("/report")
  public String report() {
    return reportService.createReport();
  }
}
