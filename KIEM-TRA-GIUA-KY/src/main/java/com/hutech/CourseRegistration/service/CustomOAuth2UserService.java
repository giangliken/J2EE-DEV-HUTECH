package com.hutech.CourseRegistration.service;

import com.hutech.CourseRegistration.model.Role;
import com.hutech.CourseRegistration.model.Student;
import com.hutech.CourseRegistration.repository.RoleRepository;
import com.hutech.CourseRegistration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oauth2User = super.loadUser(userRequest);

        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");

        // Check if student already exists
        Student student = studentRepository.findByEmail(email).orElse(null);
        if (student == null) {
            // Create new student from Google account
            student = new Student();
            
            String username = (email != null && email.contains("@")) ? email.substring(0, email.indexOf("@")) : email;
            // Ensure unique username if collision happens (just a basic safeguard)
            if(studentRepository.findByUsername(username).isPresent()) {
                 username = username + UUID.randomUUID().toString().substring(0, 4);
            }
            
            student.setUsername(username); // Use part before @ as username
            student.setEmail(email);
            student.setPassword(passwordEncoder.encode(UUID.randomUUID().toString())); // Random password

            Set<Role> roles = new HashSet<>();
            Optional<Role> studentRole = roleRepository.findByName("STUDENT");
            studentRole.ifPresent(roles::add);
            student.setRoles(roles);

            student = studentRepository.save(student);
        }

        Set<org.springframework.security.core.GrantedAuthority> authorities = new HashSet<>(oauth2User.getAuthorities());
        for (Role role : student.getRoles()) {
            String roleName = role.getName().startsWith("ROLE_") ? role.getName().toUpperCase() : "ROLE_" + role.getName().toUpperCase();
            authorities.add(new org.springframework.security.core.authority.SimpleGrantedAuthority(roleName));
        }

        String userNameAttributeName = userRequest.getClientRegistration()
                .getProviderDetails().getUserInfoEndpoint().getUserNameAttributeName();

        return new org.springframework.security.oauth2.core.user.DefaultOAuth2User(
                authorities, oauth2User.getAttributes(), userNameAttributeName);
    }
}
