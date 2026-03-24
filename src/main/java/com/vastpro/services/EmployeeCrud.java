package com.vastpro.services;

import java.util.Map;

import org.apache.ofbiz.entity.Delegator;
import org.apache.ofbiz.entity.GenericValue;
import org.apache.ofbiz.service.DispatchContext;
import org.apache.ofbiz.service.ServiceUtil;

public class EmployeeCrud {
	public static Map<String,Object> createEmp(DispatchContext dctx,Map<String,Object>context){
//		String name=(String)context.get("name");
//		String phoneNo=(String)context.get("phoneNo");
//		String deptName=(String)context.get("deptName");
		
		Delegator deligator=dctx.getDelegator();
		
		try {
			GenericValue emp = deligator.makeValue("Employee");

//			emp.set("empId", deligator.getNextSeqId("Employee"));
//			emp.set("name", name);
//			emp.set("phoneNo", phoneNo);
//			emp.set("deptName", deptName);
//			deligator.create(emp);
//			  Map<String, Object> result=ServiceUtil.returnSuccess();
//			  result.put("message","employee created ");
//			  return result;
			
			emp.set("empId", deligator.getNextSeqId("Employee"));

		
			emp.setNonPKFields(context);

			deligator.create(emp);
			Map<String,Object> result=ServiceUtil.returnSuccess();
			result.put("message","employee created sucessfully");
			return result;
					
		
		}catch (Exception e) {
			e.printStackTrace();
			return ServiceUtil.returnError("employee not created "+e.getMessage());
		}
	}

}
