import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/hos";
        String username="root";
        String password="root";
        String sql="select * from Doctor";
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st= con.createStatement();
        ResultSet rs =st.executeQuery(sql);
        while (rs.next()) {
            int id = rs.getInt(1);
            String name = rs.getString(2);
            String Dep = rs.getString(3);
            System.out.println(id+" "+name+" "+Dep);
        }
        st.close();

    }
}
