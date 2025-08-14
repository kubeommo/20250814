package control;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DeptDAO;
import dto.DeptDTO;

/**
 * Servlet implementation class Controller
 */
@WebServlet("/")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conPath = request.getContextPath();
		String com = uri.substring(conPath.length());
		
		if (com.equals("/list") || com.equals("/")) {
			DeptDAO dao = new DeptDAO();
			List<DeptDTO> list = dao.selectDeptList();
			request.setAttribute("list", list);
			view = "list.jsp";
		} else if (com.equals("/insertForm")) {
			view = "redirect:insertForm.jsp";
		} else if (com.equals("/insert")) {
			String deptno = request.getParameter("deptno");
			DeptDAO dao = new DeptDAO();
			dao.insertOne(new DeptDTO(0, deptno, deptno));
			view = "redirect:list";
		} else if (com.equals("/delete")) {
			String dname = request.getParameter("dname");
			DeptDAO dao = new DeptDAO();
			dao.deleteOne(dname);
			view = "redirect:list";
		} else if (com.equals("/updateForm")) {
			String dname = request.getParameter("dname");
			DeptDAO dao = new DeptDAO();
			DeptDTO dto = dao.selectOne(dname);
			request.setAttribute("dto", dto);
			view = "updateForm.jsp";
		} else if (com.equals("/update")) {
			int deptno = Integer.parseInt(request.getParameter("deptno"));
			String dname = request.getParameter("dname");
			String loc = request.getParameter("loc");
			
			DeptDAO dao = new DeptDAO();
			DeptDTO dto = new DeptDTO(deptno, dname, loc);
			dao.updateOne(dto);
			view = "redirect:list";
		}
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}