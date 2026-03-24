package com.vastpro.services;

import java.util.Map;

import org.apache.ofbiz.entity.Delegator;
import org.apache.ofbiz.entity.GenericValue;
import org.apache.ofbiz.service.DispatchContext;
import org.apache.ofbiz.service.ServiceUtil;

public class StudentService {
	public static Map<String, Object> createStudent(DispatchContext dctx, Map<String, Object> context) {

		Delegator delegator = dctx.getDelegator();
		try {
			GenericValue student = delegator.makeValue("Student");
			student.set("studentId", context.get("studentId"));
			student.set("name", context.get("name"));
			student.set("age", context.get("age"));
			student.set("department", context.get("department"));

			delegator.create(student);
			Map<String, Object> result = ServiceUtil.returnSuccess();
			result.put("message", "Record inserted sucessfully");
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			return ServiceUtil.returnError("Something went wrong" +e.getMessage());
		}
	}

	public static Map<String, Object> getStudent(DispatchContext dctx, Map<String, Object> context) {
		Delegator delegator = dctx.getDelegator();
		try {
			Map<String, Object> result = ServiceUtil.returnSuccess();
			GenericValue student = delegator.findOne("Student", false, Map.of("studentId", context.get("studentId")));
			if (student != null) {
				result.put("message", student);
				return result;
			} else {
				return ServiceUtil.returnError("Student not found");
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ServiceUtil.returnError("Student not found"+e.getMessage());
		}

	}

	public static Map<String, Object> updateStudent(DispatchContext dctx, Map<String, Object> context) {
		Delegator delegator = dctx.getDelegator();
		try {
			GenericValue student = delegator.findOne("Student", false, Map.of("studentId", context.get("studentId")));
			if (student != null) {
				student.set("name", context.get("name"));
				student.set("age", context.get("age"));
				student.set("department", context.get("department"));
				delegator.store(student);
				Map<String, Object> result = ServiceUtil.returnSuccess();
				result.put("message", "Record inserted sucessfully");
				return result;
			} else {
				return ServiceUtil.returnError("Something went wrong record not inserted");
			}
		} catch (Exception e) {
			return ServiceUtil.returnError("Something went wrong record not inserted"+e.getMessage());
		}

	}

	public static Map<String, Object> deleteStudent(DispatchContext dctx, Map<String, Object> context) {
		Delegator delegator = dctx.getDelegator();
		try {
			GenericValue student = delegator.findOne("Student", false, Map.of("studentId", context.get("studentId")));
			if (student == null) {
				return ServiceUtil.returnError("Something went wrong");
			} else {
				delegator.removeValue(student);
				Map<String, Object> result = ServiceUtil.returnSuccess();
				result.put("message", "record deleted sucessfully");
				return result;

			}

		} catch (Exception e) {
			e.printStackTrace();
			return ServiceUtil.returnError("Something went wrong"+e.getMessage());
			// TODO: handle exception
		}
	}

}
