package com.hr.auth.security.service;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("securityService")
public class SecurityService {
  public boolean isSelf(Authentication auth, Integer employeeId) {
    if (auth == null || auth.getPrincipal() == null) return false;

    Object principal = auth.getPrincipal();
    try {
      
      try {
        var m = principal.getClass().getMethod("getEmployeeId");
        Object eid = m.invoke(principal);
        if (eid instanceof Number) return ((Number) eid).intValue() == employeeId;
        if (eid != null) return eid.toString().equals(String.valueOf(employeeId));
      } catch (NoSuchMethodException ignored) {}

      var m2 = principal.getClass().getMethod("getId");
      Object id = m2.invoke(principal);
      if (id instanceof Number) return ((Number) id).intValue() == employeeId;
      return id != null && id.toString().equals(String.valueOf(employeeId));

    } catch (Exception e) {
      String username = auth.getName();
      return username != null && username.equals(String.valueOf(employeeId));
    }
  }
}
