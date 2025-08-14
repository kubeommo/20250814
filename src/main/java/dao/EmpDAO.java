package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.EmpDTO;

public class EmpDAO {

    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    public EmpDAO() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<EmpDTO> selectDeptList() {
        List<EmpDTO> list = new ArrayList<>();
        String sql = "SELECT deptno,dname,loc FROM emp";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new EmpDTO(
                    rs.getInt("empno"),
                    rs.getString("ename"),
                    rs.getString("job")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

	public EmpDTO selectOne(String deptno) {
		// TODO Auto-generated method stub
		return null;
	}

	public void updateOne(EmpDTO deptDTO) {
		// TODO Auto-generated method stub
		
	}

	public List<EmpDTO> selectList(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	public void insertOne(EmpDTO deptDTO) {
		// TODO Auto-generated method stub
		
	}

	public void deleteOne(String deptno) {
		// TODO Auto-generated method stub
		
	}
}
