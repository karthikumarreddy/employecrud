package com.vastpro.events;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.ofbiz.base.util.UtilHttp;
import org.apache.ofbiz.service.LocalDispatcher;

public class Empevent {
	public static String createEmpevent(HttpServletRequest request,HttpServletResponse response) {
		
		LocalDispatcher dispatcher=(LocalDispatcher)request.getAttribute("dispatcher");
		Map<String,Object> params=UtilHttp.getParameterMap(request);
		try {
		
			String name=request.getParameter("name");
			String phoneNo=request.getParameter("phoneNo");
			String deptName=request.getParameter("deptName");
			
			
			if(phoneNo.length()==10 && name!=null && phoneNo!=null && deptName!=null){
				Map<String, Object> result = dispatcher.runSync("createEmpservice", params);
//				return result.get("message").toString();
				request.setAttribute("_EVENT_MESSAGE_", "LOGIN SUCESSFULL");
				return "success";
			}	
		}catch (Exception e) {
			request.setAttribute("_ERROR_MESSAGE_", "SOETHING WENT WRONG TRY LATER");
			return "error";
			
		}
		request.setAttribute("_ERROR_MESSAGE_", "LOGIN FAILED ");
		return "error";
		
	}

}
