//https://codenuclear.com/serialization-deserialization-java/
//package com.codenuclear.serialization;

import java.io.IOException;

public class SerializationTest {

	public static void main(String[] args) {
		UserVO user = new UserVO();
		user.setName("CodeNuclear");
		user.setUsername("codenuclear");
		user.setPassword("codenuclear");
		user.setLocation("Berlin");

		try {
			/**
			 * Serializing the object
			 */
			Serializer.serialize(user, "serialization.txt");

			/**
			 * Deserializing the object
			 */
			UserVO newUser = (UserVO) Serializer.deserialize("serialization.txt");
			System.out.println(newUser.toString());

		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

	}

}
