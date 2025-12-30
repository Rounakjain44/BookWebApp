import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


@WebServlet("/deleteurl")
public class DeleteServlet extends HttpServlet {
    private static final String QUERY =
            "Delete FROM BookData WHERE book_id = ?";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        int id = Integer.parseInt(req.getParameter("id"));


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Book",
                    "root",
                    "root"
            );

            PreparedStatement ps = con.prepareStatement(QUERY);
            ps.setInt(1 , id);
            int count = ps.executeUpdate();



            if (count == 1) {
                out.print("<h3 style='color:green'>Book deleted successfully</h3>");
                out.print("<p>Redirecting to Book List...</p>");
                resp.setHeader("Refresh", "5;URL=bookList");
            } else {
                out.print("<h3 style='color:red'>Delete failed</h3>");
            }


            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2>" + e.getMessage() + "</h2>");
        }

        out.println("<br><a href='index.html'>Home Page</a>");
        out.println("<br>");
        out.println("<a href='bookList'>Book List</a>");
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
