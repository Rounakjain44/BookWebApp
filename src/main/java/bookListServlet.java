import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import static java.lang.Class.forName;

@WebServlet("/bookList")
public class bookListServlet extends HttpServlet {
    private static final String query = "SELECT * FROM BookData";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //get printwriter
        PrintWriter out = resp.getWriter();
        //set content type
        resp.setContentType("text/html");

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
            ResultSet rs = ps.executeQuery();
            out.println("<table border = '2' align = 'center'> <tr>");
            out.println("<th>Book ID</th>");
            out.println("<th>Book Name</th>");
            out.println("<th>Book Edition</th>");
            out.println("<th>Book Price</th>");
            out.println("<th>Edit</th>");
            out.println("<th>Delete</th>");
            out.println("</tr>");




            while(rs.next()){

                out.println("<tr>");
                out.println("<td>" + rs.getInt(1)+"</td>");
                out.println("<td>" + rs.getString(2)+"</td>");
                out.println("<td>" + rs.getString(3)+"</td>");
                out.println("<td>" + rs.getString(4)+"</td>");
                out.println("<td><a href = 'editScreen?id="+ rs.getInt(1)+"'>EDIT</a></td>");
                out.println("<td><a href = 'deleteurl?id="+ rs.getInt(1)+"'>DELETE</a></td>");
                out.println("</tr>");

            }
            out.println("</tr>");
        }catch(SQLException se){
            se.printStackTrace();
            out.println("<h2>" + se.getMessage() + "</h2>");
        }

        out.println("<a href='index.html'>Home page</a>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
