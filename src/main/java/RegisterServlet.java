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
import java.sql.SQLException;

import static java.lang.Class.forName;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final String query = "INSERT INTO BookData(book_name , book_edition , book_price) values (?,?,?)";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //get printwriter
        PrintWriter out = resp.getWriter();
        //set content type
        resp.setContentType("text/html");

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


        //LOAD jdbc driver
        try{
            forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException cnf){
            cnf.printStackTrace();
        }
        //generate the connection
        try{
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Book", "root" , "root");
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1 , bookName);
            ps.setString(2 , bookEdition);
            ps.setInt(3 , bookPrice);
            int count = ps.executeUpdate();
            if(count == 1){
                out.print("<h2 style='color:green'>Record Registered Successfully</h2>");

            }
            else{
                out.print("<h2 style='color:red'>Registration Failed</h2>");

            }
        }catch(SQLException se){
            se.printStackTrace();
            out.println("<h2>" + se.getMessage() + "</h2>");
        }
        out.println("<a href='index.html'>Home Page</a>");
        out.println("<br>");
        out.println("<a href='bookList'>Book List</a>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
