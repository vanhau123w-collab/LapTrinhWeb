package vn.iotstar.service;

import vn.iotstar.dao.UserDao;
import vn.iotstar.dao.UserDaoImpl;
import vn.iotstar.models.User;

public class UserServiceImpl implements UserService {
	UserDao userDao = new UserDaoImpl();

	public User login(String username, String password) {
		User user = this.get(username);
		if (user != null && password.equals(user.getPassword())) {
			return user;
		}
		return null;
	}

	@Override
	public User get(String username) {
		return userDao.get(username);
	}

	@Override
	public boolean register(String username, String password, String email, String fullname, String phone) {
		if (userDao.checkExistUsername(username)) {
			return false;
		}
		
		long millis = System.currentTimeMillis();
		java.sql.Date date = new java.sql.Date(millis);

		User newUser = new User();
		newUser.setEmail(email);
		newUser.setUsername(username);
		newUser.setFullName(fullname); // Dùng tên hàm setFullname (viết thường f)
		newUser.setPassword(password); 
		newUser.setPhone(phone);
		newUser.setCreatedDate(date);
		newUser.setAvatar(null); 
		newUser.setRoleid(5);    // Dùng tên hàm setRoleId (viết hoa R)

		// --- SỬA TỪ ĐÂY ---
		try {
			// Thử insert
			userDao.insert(newUser);
			// Nếu không có lỗi, return true
			return true;
		} catch (Exception e) {
			// Nếu "bắt" được lỗi mà DAO ném ra, return false
			e.printStackTrace();
			return false;
		}
		// --- SỬA ĐẾN ĐÂY ---
	}

	public boolean checkExistEmail(String email) {
		return userDao.checkExistEmail(email);
	}

	public boolean checkExistUsername(String username) {
		return userDao.checkExistUsername(username);
	}

	@Override
	public boolean checkExistPhone(String phone) {
		return userDao.checkExistPhone(phone);
	}

	@Override
	public void insert(User user) {
		userDao.insert(user);
	}
}