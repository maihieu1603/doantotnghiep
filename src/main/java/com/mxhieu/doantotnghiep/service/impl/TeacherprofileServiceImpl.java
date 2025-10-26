package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.converter.TeacherprofileConverter;
import com.mxhieu.doantotnghiep.dto.request.DataMailDTO;
import com.mxhieu.doantotnghiep.dto.request.TeacherprofileRequest;
import com.mxhieu.doantotnghiep.dto.response.TeacherprofileResponse;
import com.mxhieu.doantotnghiep.entity.RoleEntity;
import com.mxhieu.doantotnghiep.entity.TeacherprofileEntity;
import com.mxhieu.doantotnghiep.entity.UserEntity;
import com.mxhieu.doantotnghiep.entity.UserRoleEntity;
import com.mxhieu.doantotnghiep.exception.AppException;
import com.mxhieu.doantotnghiep.exception.ErrorCode;
import com.mxhieu.doantotnghiep.repository.RoleRepository;
import com.mxhieu.doantotnghiep.repository.TeacheprofileRepository;
import com.mxhieu.doantotnghiep.repository.UserRepository;
import com.mxhieu.doantotnghiep.repository.UserRoleRepository;
import com.mxhieu.doantotnghiep.service.TeacherprofileService;
import com.mxhieu.doantotnghiep.service.UserService;
import com.mxhieu.doantotnghiep.utils.PasswordUtil;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TeacherprofileServiceImpl implements TeacherprofileService {
    private final TeacheprofileRepository teacherprofileRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final MailServiceImpl mailService;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final TeacherprofileConverter teacherprofileConverter;


    @Override
    public void checkEmailExists(String email) {
        if(userRepository.existsByEmail(email))
            throw new AppException(ErrorCode.EMAIL_ALREADY_EXISTS);
    }

    @Override
    public void createTeacherProfile(TeacherprofileRequest request) {
        UserEntity user = modelMapper.map(request, UserEntity.class);
        String generatedPassword = PasswordUtil.generateRandomPassword(8);
        user.setPassword(passwordEncoder.encode(generatedPassword));
        user.setSatus("ACTIVE");
        user.setCreateAt(LocalDateTime.now());
        userRepository.save(user);

        RoleEntity role = roleRepository.findByValue("TEACHER").get();
        UserRoleEntity userRole = new UserRoleEntity();
        userRole.setUser(user);
        userRole.setRole(role);
        userRoleRepository.save(userRole);

        TeacherprofileEntity teacherprofile = modelMapper.map(request, TeacherprofileEntity.class);
        teacherprofile.setUser(user);
        teacherprofileRepository.save(teacherprofile);

        // 3️⃣ Gửi email thông báo mật khẩu
        try {
            DataMailDTO dataMail = new DataMailDTO();
            dataMail.setTo(request.getEmail());
            dataMail.setSubject("Tài khoản của bạn đã được tạo thành công");

            Map<String, Object> props = new HashMap<>();
            props.put("email", user.getEmail());
            props.put("password", generatedPassword); // gửi mật khẩu thật
            props.put("loginUrl", "https://your-frontend-app.com/login");
            dataMail.setProps(props);

            mailService.sendMail(dataMail, "user_created_template"); // HTML template bạn sẽ tạo
        } catch (MessagingException e) {
            e.printStackTrace();
        }

    }

    @Override
    public List<TeacherprofileResponse> getAllTeacherProfiles() {
        List<TeacherprofileEntity> teacherprofiles = teacherprofileRepository.findAll();
        List<TeacherprofileResponse> result = new ArrayList<>();
        for (TeacherprofileEntity teacherprofile : teacherprofiles) {
            result.add(teacherprofileConverter.convertToTeacherprofileResponse(teacherprofile));
        }
        return result;
    }

    @Override
    public TeacherprofileResponse getTeacherProfileByID(Long id) {
        return teacherprofileConverter.convertToTeacherprofileResponse(teacherprofileRepository.findById(id).get());
    }
}
