package vn.iotstar.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement; // Import BẮT BUỘC
import java.sql.ResultSet; // Import BẮT BUỘC
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnectionMySQL {
	private static String DB_URL = "jdbc:mysql://localhost:3306/LapTrinhWeb";
	private static String USER_NAME = "root";
	private static String PASS_WORD = "12345";
	private static Connection con;

	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		con = null;
		try {
			// Đăng ký Driver
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			con = DriverManager.getConnection(DB_URL, USER_NAME, PASS_WORD);
		} catch (SQLException ex) {
			Logger.getLogger(DBConnectionMySQL.class.getName()).log(Level.SEVERE, null, ex);
			throw ex;
		}
		return con;
	}

	public static void main(String[] args) {
		
        // 1. Khai báo các đối tượng JDBC
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			// 2. Thiết lập kết nối
            // Sửa lỗi: Gọi phương thức static getConnection() từ chính lớp này
			conn = getConnection(); 
            
            // Kiểm tra kết nối
			if (conn == null) {
				System.out.println("Kết nối thất bại.");
				return; // Dừng nếu không có kết nối
			} else {
				System.out.println("Kết nối thành công (ok).");
			}

			// --- Thực hiện INSERT ---
			String sqlInsert = "INSERT INTO GiaoVien VALUES(?, ?, ?)";
			
			// Tạo statement để insert GiaoVien
			stmt = conn.prepareStatement(sqlInsert);
			stmt.setInt(1, 2);
			stmt.setString(2, "Hau");
			stmt.setString(3, "HCM");
			// Thực thi INSERT
			stmt.execute();
			System.out.println("Thực hiện INSERT thành công.");

			// --- Thực hiện SELECT ---
			String selectAll = "SELECT * FROM GiaoVien";
            
			// Tạo statement để select tất cả GiaoVien
			stmt = conn.prepareStatement(selectAll);
			
			// Lấy dữ liệu từ bảng GiaoVien
			rs = stmt.executeQuery();
            
			// Hiển thị dữ liệu
            System.out.println("\n--- Dữ liệu từ bảng GiaoVien ---");
			while (rs.next()) {
				// Lưu ý: Đảm bảo kiểu dữ liệu và thứ tự cột là chính xác
				System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3));
			}
            System.out.println("---------------------------------");
            
		} catch (Exception e) {
			// Bắt tất cả các ngoại lệ (SQLException, ClassNotFoundException, v.v.)
			e.printStackTrace();
			System.out.println("\nLỗi khi thực hiện SQL: " + e.getMessage());
		} finally {
            // 3. Đóng kết nối và statement trong khối finally
			try {
				if (rs != null) rs.close();
				if (stmt != null) stmt.close();
				if (conn != null) conn.close();
			} catch (SQLException closeEx) {
				closeEx.printStackTrace();
			}
		}
	}
}