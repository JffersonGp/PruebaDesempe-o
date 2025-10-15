package service;

import dao.UserDao;
import model.UserModel;

import java.util.List;

public class UserService {

    private UserDao userDao = new UserDao();

    public void creteUser(UserModel userModel) throws Exception {
        this.userDao.creteUser(userModel);
    }

    public List<UserModel> listUsers(){
        return this.userDao.getAll();
    }

    public UserModel findByName(int id){
        return this.userDao.findByName(id);
    }
}
