import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Del_Jdbc {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/hos";
        String username="root";
        String password="root";
        String sql="delete from Doctor  where D_id=?";
        Connection con = DriverManager.getConnection(url,username,password);
        PreparedStatement st= con.prepareStatement(sql);

        st.setInt(1,7);
        int n =st.executeUpdate();


        System.out.println("Deleted Successfully");
        st.close();

    }
}
