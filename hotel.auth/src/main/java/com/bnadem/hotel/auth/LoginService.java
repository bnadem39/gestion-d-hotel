package com.bnadem.hotel.auth;

import com.bnadem.hotel.core.model.User;
import com.bnadem.hotel.db.api.DataProvider;
import java.util.Optional;

public class LoginService {
    private final DataProvider data;
    public LoginService(DataProvider data) { this.data = data; }
    public Optional<User> login(String username, String password) {
        return data.findUser(username, password);
    }
}
