package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.DeptDTO;

public class DeptDAO {

    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    public DeptDAO() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // DEPT 조회
    public List<DeptDTO> selectDeptList() {
        List<DeptDTO> list = new ArrayList<>();
        String sql = "SELECT deptno,dname,loc FROM dept";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new DeptDTO(
                    rs.getInt("deptno"),
                    rs.getString("dname"),
                    rs.getString("loc")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

	public DeptDTO selectOne(String deptno) {
		// TODO Auto-generated method stub
		return null;
	}

	public void updateOne(DeptDTO deptDTO) {
		// TODO Auto-generated method stub
		
	}

	public List<DeptDTO> selectList(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	public void insertOne(DeptDTO deptDTO) {
		// TODO Auto-generated method stub
		
	}

	public void deleteOne(String deptno) {
		// TODO Auto-generated method stub
		
	}
}
