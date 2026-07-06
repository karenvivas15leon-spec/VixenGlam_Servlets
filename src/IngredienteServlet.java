import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Esta etiqueta le dice a la web que escuche el formulario
@WebServlet("/IngredienteServlet")
public class IngredienteServlet extends HttpServlet {
    
    // El método POST atrapa los parámetros enviados de forma segura desde el formulario HTML
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // 1. Atrapamos los datos usando request.getParameter
        String nombre = request.getParameter("nombre_quimico");
        String funcion = request.getParameter("funcion");
        String phStr = request.getParameter("ph_teorico");
        String stockStr = request.getParameter("stock_grams");
        String proveedor = request.getParameter("proveedor");
        
        try {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Resultado Registro</title></head>");
            out.println("<body style='font-family:sans-serif; background-color:#f4f4f9; padding:40px;'>");
            out.println("<div style='max-width:400px; background:white; padding:20px; border-radius:8px; margin:0 auto; box-shadow:0 0 10px rgba(0,0,0,0.1); text-align:center;'>");
            
            out.println("<h2 style='color:#28a745;'>¡Datos Recibidos con Éxito!</h2>");
            out.println("<p style='color:#555;'>El Servlet procesó los siguientes parámetros:</p>");
            out.println("<hr>");
            
            // Mostramos en pantalla lo que llegó
            out.println("<p style='text-align:left;'><strong>Químico:</strong> " + nombre + "</p>");
            out.println("<p style='text-align:left;'><strong>Función:</strong> " + funcion + "</p>");
            out.println("<p style='text-align:left;'><strong>pH:</strong> " + phStr + "</p>");
            out.println("<p style='text-align:left;'><strong>Proveedor:</strong> " + proveedor + "</p>");
            
            out.println("<br><a href='index.jsp' style='background:#007bff; color:white; padding:10px 15px; text-decoration:none; border-radius:4px;'>Volver a Registrar</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
            
        } finally {
            out.close();
        }
    }
}