package org.ecotiq.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ecotiq.service.TicketVentanillaService;
import org.ecotiq.service.dto.TicketVentaResultDto;
import org.ecotiq.util.QrCodeGenerator;

import java.io.IOException;
import java.io.Serial;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/ventanilla")
public class VentaVentanillaServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(VentaVentanillaServlet.class.getName());

    @Serial
    private static final long serialVersionUID = 1L;

    private final TicketVentanillaService ticketVentanillaService = ServiceFactory.getTicketVentanilla();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/ecotiq/venta-ventanilla.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        try {
            TicketVentaResultDto resultado = ticketVentanillaService.venderTicket(
                    request.getParameter("nombrePasajero"),
                    request.getParameter("operador"),
                    request.getParameter("ruta"),
                    request.getParameter("precio")
            );

            if (resultado.isExitoso()) {
                request.setAttribute("success", resultado.getMensaje());
                request.setAttribute("ticket", resultado.getTicket());
                request.setAttribute("qrCodeDataUri",
                        QrCodeGenerator.generarDataUri(resultado.getTicket().getCodigoQr()));
            } else {
                request.setAttribute("error", resultado.getMensaje());
                conservarFormulario(request);
            }
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Error al vender ticket en ventanilla", ex);
            request.setAttribute("error", "No se pudo registrar la venta del ticket.");
            conservarFormulario(request);
        }

        request.getRequestDispatcher("/WEB-INF/views/ecotiq/venta-ventanilla.jsp").forward(request, response);
    }

    private void conservarFormulario(HttpServletRequest request) {
        request.setAttribute("nombrePasajero", request.getParameter("nombrePasajero"));
        request.setAttribute("operador", request.getParameter("operador"));
        request.setAttribute("ruta", request.getParameter("ruta"));
        request.setAttribute("precio", request.getParameter("precio"));
    }
}

