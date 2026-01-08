import java.sql.*;

public class jdbc1 {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/Cars";
        String username="root";
        String password="root";
        String sql="select * from Cars ";
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st= con.createStatement();
        ResultSet rs= st.executeQuery(sql);
        while(rs.next()) {
            int C_num =rs.getInt(1);
            String C_name=rs.getString(2);
            int C_price=rs.getInt(3);
            System.out.println(C_num+" "+C_name+" "+C_price);
        }

        st.close();

    }
}
