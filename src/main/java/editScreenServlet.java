import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/editScreen")
public class editScreenServlet extends HttpServlet {

    private static final String QUERY =
            "SELECT * FROM BookData WHERE book_id = ?";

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
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            rs.next();

                out.println("<form action='editurl?id=" + id + "' method='post'>");
                out.println("<table align='center'>");

                out.println("<tr>");
                out.println("<td>Book Name</td>");
                out.println("<td><input type='text' name='bookName' value='" + rs.getString(2) + "'></td>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>Book Edition</td>");
                out.println("<td><input type='text' name='bookEdition' value='" + rs.getString(3) + "'></td>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>Book Price</td>");
                out.println("<td><input type='text' name='bookPrice' value='" + rs.getString(4) + "'></td>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td><input type='submit' value='Edit'></td>");
                out.println("<td><input type='reset' value='Cancel'></td>");
                out.println("</tr>");

                out.println("</table>");
                out.println("</form>");



            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2>" + e.getMessage() + "</h2>");
        }

        out.println("<br><a href='index.html'>Home Page</a>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
