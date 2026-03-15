package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.UsuarioDAO;

@WebServlet(name = "SvUsuario", urlPatterns = {"/SvUsuario"})
public class SvUsuario extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Recibimos los datos del formulario web
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");

        // 2. LLAMADA AL ALMACENAMIENTO (Paso 2 de la guía)
        UsuarioDAO miDao = new UsuarioDAO();
        miDao.crearUsuario(nombre, correo); // Aquí se guarda en MySQL

        // 3. Enviamos los datos al JSP para confirmar
        request.setAttribute("nom", nombre);
        request.setAttribute("ema", correo);
        request.getRequestDispatcher("respuesta.jsp").forward(request, response);
    }
}