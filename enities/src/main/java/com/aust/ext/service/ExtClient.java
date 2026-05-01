package com.aust.ext.service;

import com.aust.ext.dto.ExtUserRequest;
import com.aust.ext.dto.ExtUserResponse;

public interface ExtClient
{
	ExtUserResponse getUserDate(int id);
	String insertUser(ExtUserRequest requestBody);
}
