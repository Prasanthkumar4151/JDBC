import java.sql.*;

public class InsJdbc {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/hos";
        String username="root";
        String password="root";
        String sql="insert into Doctor (D_id,D_name,D_Dep) values(?,?,?)";
        Connection con = DriverManager.getConnection(url,username,password);
        PreparedStatement st= con.prepareStatement(sql);
        int[] id={5,6,7};
        String[] name={"Kishore","Siva","Pradeep","Sandeep"};
        String[] Dep={"physician","Neuro","Skin","D"};
        for(int i=0;i< id.length;i++) {
            st.setInt(1,id[i]);
            st.setString(2,name[i]);
            st.setString(3,Dep[i]);
            int n =st.executeUpdate();
        }

        System.out.println("inserted Successfully");
        st.close();

    }
}
