package vn.iotstar.controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.service.UserService;
import vn.iotstar.service.UserServiceImpl;
import vn.iotstar.utils.Constant;

@SuppressWarnings("serial")
@WebServlet(urlPatterns = "/register")
public class RegisterController extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		
		// 1. Kiểm tra session
		if (session != null && session.getAttribute("username") != null) {
			resp.sendRedirect(req.getContextPath() + "/admin");
			return;
		}

		// 2. Kiểm tra cookie
		Cookie[] cookies = req.getCookies();
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if (cookie.getName().equals("username")) {
					session = req.getSession(true);
					session.setAttribute("username", cookie.getValue());
					resp.sendRedirect(req.getContextPath() + "/admin");
					return;
				}
			}
		}

		// 3. Nếu không đăng nhập (không session, không cookie), thì phải forward đến trang register.jsp
		req.getRequestDispatcher(Constant.Path.REGISTER).forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setCharacterEncoding("UTF-8");
		req.setCharacterEncoding("UTF-8");
		
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		String email = req.getParameter("email");
		String fullname = req.getParameter("fullname");
		String phone = req.getParameter("phone");
		
		UserService service = new UserServiceImpl();
		
		if (service.checkExistEmail(email)) {
			// Sửa tên attribute cho khớp với JSP
			req.setAttribute("alertError", "Email đã tồn tại!"); 
			req.getRequestDispatcher(Constant.Path.REGISTER).forward(req, resp);
			return;
		}
		
		if (service.checkExistUsername(username)) {
			// Sửa tên attribute cho khớp với JSP
			req.setAttribute("alertError", "Tài khoản đã tồn tại!"); 
			req.getRequestDispatcher(Constant.Path.REGISTER).forward(req, resp);
			return;
		}
		
		boolean isSuccess = service.register(username, password, email, fullname, phone);
		
		if (isSuccess) {
			// Đăng ký thành công -> Dùng SESSION để gửi thông báo sang trang /login
			HttpSession session = req.getSession();
			session.setAttribute("alertSuccess", "Đăng ký thành công! Vui lòng đăng nhập.");
			resp.sendRedirect(req.getContextPath() + "/login");
		} else {
			// Sửa tên attribute cho khớp với JSP
			req.setAttribute("alertError", "Đã xảy ra lỗi hệ thống!"); 
			req.getRequestDispatcher(Constant.Path.REGISTER).forward(req, resp);
		}
	}
}