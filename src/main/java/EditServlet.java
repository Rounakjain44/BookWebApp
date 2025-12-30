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
import java.sql.ResultSet;


@WebServlet("/editurl")
public class EditServlet extends HttpServlet {
    private static final String QUERY =
            "Update BookData set  book_name = ? , book_edition = ? , book_price = ? WHERE book_id = ?" ;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();


        int id = Integer.parseInt(req.getParameter("id"));


        String bookName = req.getParameter("bookName");
        String bookEdition = req.getParameter("bookEdition");
        String priceStr = req.getParameter("bookPrice");

// validation
        if (bookName == null || bookName.trim().isEmpty()
                || bookEdition == null || bookEdition.trim().isEmpty()
                || priceStr == null || priceStr.trim().isEmpty()) {

            out.print("<h3 style='color:red'>Please... enter valid details!!!</h3>");
            return;
        }


        int bookPrice;
        try {
            bookPrice = Integer.parseInt(priceStr);
        } catch (NumberFormatException e) {
            out.print("<h3 style='color:red'>Please put the correct information</h3>");
            return;
        }


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Book",
                    "root",
                    "root"
            );

            PreparedStatement ps = con.prepareStatement(QUERY);
//in place of question mark we have to place data
            ps.setString(1 , bookName);
            ps.setString(2 , bookEdition);
            ps.setInt(3 , bookPrice);
            ps.setInt(4, id);
            int count = ps.executeUpdate();



            if (count == 1) {
                out.print("<h3 style='color:green'>Book updated successfully</h3>");
                out.print("<p>Redirecting to Book List...</p>");
                resp.setHeader("Refresh", "5;URL=bookList"); //5 sec wait kro or refresh krke book list prr le jao
            } else {
                out.print("<h3 style='color:red'>Update failed</h3>");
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
