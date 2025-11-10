package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Optional;

@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {
    //Inicializamos las variables estaticas para el login
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //creamos la cokkie
        Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];
        //busco dentro de la cookie si existe informacion
        Optional <String> cookieOptional = Arrays.stream(cookies)
                        .filter(c -> "username".equals(c.getName()))
                //Conevertimos La cookie a tipo String
                        .map(Cookie::getValue)
                        .findAny();
        //Nueva variable
        if (cookieOptional.isPresent()) {
            resp.setContentType("text/html;charset=UTF-8");
            try(PrintWriter out = resp.getWriter()) {
                //Creamos la plantilla Html
                resp.setContentType("text/html;charset=UTF-8");
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">");
                out.println("<title>Login" + cookieOptional.get() + "</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("Bienvenido a mi sistema " + cookieOptional.get() + " " +" has iniciado sesión ");
                out.println("<h1>Login</h1>");
                out.println("</body>");
                out.println("</html>");
            }

        }
        else
        {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }


    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("user");
        String password = req.getParameter("password");
        if (username.equals(USERNAME) && password.equals(PASSWORD)) {
            resp.setContentType("text/html;charset=UTF-8");
            Cookie cookie = new Cookie("username", username);
            resp.addCookie(cookie);
            try(PrintWriter out = resp.getWriter()) {
                //Creamos la plantilla Html
                resp.setContentType("text/html;charset=UTF-8");
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">");
                out.println("<title>Login Correcto</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Bienvenido a mi aplicacion " + username + " Sesion con Exito!</h1>");
                out.println("<a href= '" + req.getContextPath() + "/index.html'>Volver al inicio</a>");
                out.println("</body>");
                out.println("</html>");
            }
            resp.sendRedirect(req.getContextPath() + "/index.html");
        }else{
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED,"Lo sentimos no tiene acceso o revise las credenciales");
        }
    }
}
