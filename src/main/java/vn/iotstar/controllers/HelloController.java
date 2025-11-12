package vn.iotstar.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns= {"/helloform"})
public class HelloController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    // Trong trường hợp này, doGet() chỉ dùng để hiển thị thông báo
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    		 throws ServletException, IOException {  
    		 
             response.setContentType("text/html");
    		 response.setCharacterEncoding("UTF-8");
             
             PrintWriter out = response.getWriter();
             out.println("<h1>Xin chào! Trang này dùng để xử lý dữ liệu POST.</h1>");
    }
    
	/**
	 * Xử lý yêu cầu POST từ form HTML
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
        
        // 1. Cài đặt Encoding và Content Type
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        request.setCharacterEncoding("UTF-8");
       
        // 2. Lấy dữ liệu từ request POST
        String ten = request.getParameter("ten"); 
        String holot = request.getParameter("holot"); 
        
        // 3. Hiển thị kết quả
        PrintWriter out = response.getWriter();
        out.println("<h1>Kết quả đã được xử lý bằng doPost()</h1>");
        out.println("<h3>Tên đầy đủ: " + holot + " " + ten + "</h3>");
        out.println("<p>Dữ liệu được lấy thành công từ trường **name=\"ten\"** và **name=\"holot\"**.</p>");

        // KHÔNG GỌI doGet(request, response) ở đây.
	}
}