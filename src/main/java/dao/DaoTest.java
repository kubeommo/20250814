package dao;

import java.util.List;

import dto.DeptDTO;

public class DaoTest {

	public static void main(String[] args) {
		DeptDAO dao = new DeptDAO();
		
		List<DeptDTO> list = dao.selectDeptList();
		for (DeptDTO dto : list) {
			System.out.println(dto);
		}

	}

}
