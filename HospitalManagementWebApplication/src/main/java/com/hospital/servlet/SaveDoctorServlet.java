package com.hospital.servlet;

import com.hospital.model.Doctor;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class SaveDoctorServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String name = request.getParameter("name");
	    String speciality = request.getParameter("speciality");
	    String education = request.getParameter("education");
	    String address = request.getParameter("address");
	    String phone = request.getParameter("phone");
	    String email = request.getParameter("email");

	    Doctor doctor = new Doctor();
	    doctor.setName(name);
	    doctor.setSpeciality(speciality);
	    doctor.setEducation(education);
	    doctor.setAddress(address);
	    doctor.setPhone(phone);
	    doctor.setEmail(email);

	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();

	    out.println("<h2>Doctor Details Saved Successfully!</h2>");
	    out.println("<p>Name: " + doctor.getName() + "</p>");
	    out.println("<p>Speciality: " + doctor.getSpeciality() + "</p>");
	    out.println("<p>Education: " + doctor.getEducation() + "</p>");
	    out.println("<p>Address: " + doctor.getAddress() + "</p>");
	    out.println("<p>Phone: " + doctor.getPhone() + "</p>");
	    out.println("<p>Email: " + doctor.getEmail() + "</p");
	}
}
