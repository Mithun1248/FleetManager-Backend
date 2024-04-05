package com.asit.fleet_management.filter;

import com.asit.fleet_management.model.User;
import com.asit.fleet_management.security.JwtAuthFilter;
import com.asit.fleet_management.security.JwtService;
import com.asit.fleet_management.security.Role;
import com.asit.fleet_management.security.UserService;
import com.asit.fleet_management.util.AuthUtil;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

class JwtAuthFilterTest {

    @InjectMocks
    private JwtAuthFilter jwtAuthFilter;

    @Mock
    private JwtService jwtService;

    @Mock
    private UserService userService;

    @Mock
    private MockedStatic<AuthUtil> authUtil;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpServletRequest request;

    @Mock
    private FilterChain filterChain;

    @Mock
    private PrintWriter writer;

    private Method doFilterInternal;

    @BeforeEach
    public void setup() throws NoSuchMethodException {
        MockitoAnnotations.openMocks(this);
        doFilterInternal = JwtAuthFilter.class.getDeclaredMethod(
                "doFilterInternal", HttpServletRequest.class, HttpServletResponse.class, FilterChain.class);
        doFilterInternal.setAccessible(true);
    }

    @AfterEach
    public void destroy(){
        authUtil.close();
    }

    @Test
    void doFilterInternalNoAuth() throws InvocationTargetException, IllegalAccessException, ServletException, IOException {
        Mockito.when(request.getHeader(anyString())).thenReturn(null);
        doFilterInternal.invoke(jwtAuthFilter,request,response,filterChain);
        Mockito.verify(filterChain,Mockito.times(1))
                .doFilter(request,response);
    }

    @Test
    void doFilterInternalValidJwt() throws InvocationTargetException, IllegalAccessException, ServletException, IOException {
        String jwt = "Valid_Token";
        String email = "test@gmail.com";
        User user = new User();
        user.setEmail(email);
        user.setRoles(Set.of(Role.USER));
        Mockito.when(request.getHeader(anyString())).thenReturn("Bearer "+jwt);
        Mockito.when(jwtService.extractUsername(jwt)).thenReturn(email);
        authUtil.when(()->AuthUtil.checkUser(email)).thenReturn(true);
        Mockito.when(userService.loadUserByUsername(email)).thenReturn(user);
        Mockito.when(jwtService.validateToken(anyString(),any(UserDetails.class))).thenReturn(true);
        doFilterInternal.invoke(jwtAuthFilter,request,response,filterChain);
        Mockito.verify(filterChain,Mockito.times(1))
                .doFilter(request,response);
    }

    @Test
    void doFilterInternalInValidJwt() throws InvocationTargetException, IllegalAccessException, ServletException, IOException {
        String jwt = "InValid_Token";
        String email = "test@gmail.com";
        User user = new User();
        user.setEmail(email);
        user.setRoles(Set.of(Role.USER));
        Mockito.when(request.getHeader(anyString())).thenReturn("Bearer "+jwt);
        Mockito.when(jwtService.extractUsername(jwt))
                .thenThrow(ExpiredJwtException.class);
        Mockito.when(response.getWriter()).thenReturn(writer);
        doFilterInternal.invoke(jwtAuthFilter,request,response,filterChain);
        Mockito.verify(filterChain,Mockito.times(0))
                .doFilter(request,response);
    }
}
