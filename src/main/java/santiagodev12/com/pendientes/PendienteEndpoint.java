package santiagodev12.com.pendientes;


import com.santiagodev12.pendientes.*;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class PendienteEndpoint {
    private static  final String NAMESPACE_URI = "http://santiagodev12.com/pendientes";
    private final PendienteRepository repository;

    public PendienteEndpoint(PendienteRepository pendienteRepository) {
        this.repository = pendienteRepository;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getPendienteRequest")
    @ResponsePayload
    public GetPendienteResponse getPendiente(@RequestPayload GetPendienteRequest request) {
        GetPendienteResponse response = new GetPendienteResponse();
        Pendiente p = repository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Pendiente no encontrado"));

        response.setPendiente(mapToSOAP(p));
        return response;
    }


    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getTodosLosPendientesRequest")
    @ResponsePayload
    public GetTodosLosPendientesResponse getAllPendientes() {
        GetTodosLosPendientesResponse response = new GetTodosLosPendientesResponse();
        repository.findAll().forEach(p -> response.getPendientes().add(mapToSOAP(p)));
        return response;
    }


    private PendienteSOAP mapToSOAP(Pendiente p) {
        PendienteSOAP soap = new PendienteSOAP();
        soap.setId(p.getId());
        soap.setNombre(p.getNombre());
        soap.setDescripcion(p.getDescripcion());
        soap.setEstado(p.getEstado());
        try {
            soap.setFecha(javax.xml.datatype.DatatypeFactory.newInstance()
                    .newXMLGregorianCalendar(p.getFecha().toString()));
        } catch (Exception e) { e.printStackTrace(); }
        return soap;
    }



    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "savePendienteRequest")
    @ResponsePayload
    public ServiceStatusResponse saveandUpdatePendiente(@RequestPayload SavePendienteRequest request) {
        Pendiente p = new Pendiente();
        if (request.getId() != null) p.setId(request.getId());
        p.setNombre(request.getNombre());
        p.setDescripcion(request.getDescripcion());
        p.setFecha(request.getFecha().toGregorianCalendar().toZonedDateTime().toLocalDate());
        p.setEstado(request.getEstado());

        repository.save(p);

        ServiceStatusResponse response = new ServiceStatusResponse();
        response.setStatus("SUCCESS");
        response.setMessage("Pendiente guardado correctamente");
        return response;
    }


    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deletePendienteRequest")
    @ResponsePayload
    public ServiceStatusResponse deletePendiente(@RequestPayload DeletePendienteRequest request) {
        repository.deleteById(request.getId());
        ServiceStatusResponse response = new ServiceStatusResponse();
        response.setStatus("SUCCESS");
        response.setMessage("Eliminado con éxito");
        return response;
    }
}

