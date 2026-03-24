package com.vastpro.events;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.ofbiz.service.LocalDispatcher;

public class StudentEvents {
	public static String callService(HttpServletRequest request, String servicename) {
		try {
			LocalDispatcher dispacher = (LocalDispatcher) request.getAttribute("dispatcher");

			Map<String, Object> context = new HashMap<>();
			context.put("studentId", request.getParameter("studentId"));
			context.put("name", request.getParameter("name"));
			context.put("age", Long.valueOf(request.getParameter("age")));
			context.put("department", request.getParameter("department"));
			Map<String,Object>result=dispacher.runSync(servicename, context);
			request.setAttribute("responseMessage", result.get("responseMessage"));
			request.setAttribute("successMessage", result.get("message"));
			request.setAttribute("data", result);
			return "success";
		} catch (Exception e) {
			request.setAttribute("responseMessage", "error");
	        request.setAttribute("_ERROR_MESSAGE_", e.getMessage());
	        return "error";
		}
	}

	public static String createStudent(HttpServletRequest request, HttpServletResponse response) {
		return callService(request, "createStudent");
	}

	public static String getStudent(HttpServletRequest request, HttpServletResponse response) {
		return callService(request, "getStudent");
	}

	public static String updateStudent(HttpServletRequest request, HttpServletResponse response) {
		return callService(request, "updateStudent");
	}

	public static String deleteStudent(HttpServletRequest request, HttpServletResponse response) {
		return callService(request, "deleteStudent");
	}
}
