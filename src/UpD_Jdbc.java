import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.*;

public class UpD_Jdbc {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/hos";
        String username="root";
        String password="root";
        String sql="Update Doctor set D_name=?,D_Dep=? where D_id=?";
        Connection con = DriverManager.getConnection(url,username,password);
        PreparedStatement st= con.prepareStatement(sql);

            st.setString(1,"Pavan");
            st.setString(2,"Deen");
            st.setInt(3,4);
            int n =st.executeUpdate();


        System.out.println("Inserted Successfully");
        st.close();

    }
}
