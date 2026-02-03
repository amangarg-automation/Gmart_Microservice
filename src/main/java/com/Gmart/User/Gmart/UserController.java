package com.Gmart.User.Gmart;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RequestMapping("/gmart/user")
@Validated
@RestController
public class UserController {
    Logger logger= LoggerFactory.getLogger(UserController.class);
    @Autowired UserMapper mapper;
    @Autowired UserService service;
    @PostMapping("admin/createuser")
    public ResponseEntity<ApiResponse<ResponseDto>> createnewuser(@RequestBody @Valid RequestDto dto, Authentication auth)
    {
        logger.info("Admin accessed by user:{}",auth.getName());
        ApiResponse<ResponseDto> response=new ApiResponse<>("Success","User Details",mapper.toresponsedto((service.createNewuser(dto))));

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @PostMapping("userRole/getuser")
    public ResponseEntity<ApiResponse<ResponseDto>> getuser(@RequestBody RequestUserDto dto)
    {
        ApiResponse<ResponseDto> response=new ApiResponse<>("Success","User Details",service.finduser(dto));
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @Autowired
    UserRepository repository;
    @GetMapping("public/Alluser")
            public ResponseEntity<ApiResponse<Map<String,ResponseDto>>>getalluser()
    {
        List<ResponseDto> responseDtoList= mapper.toresponsedtolist(repository.findAll());
        Map<String,ResponseDto> responsemap=new HashMap<>();
responseDtoList.forEach(responseDto -> {
    String key=responseDto.getUsername();
    responsemap.put(key,responseDto);
});


        ApiResponse<Map<String,ResponseDto>> response=new ApiResponse<>("Success", "All Users:", responsemap);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    {

    }

}
