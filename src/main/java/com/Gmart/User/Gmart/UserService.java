package com.Gmart.User.Gmart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class UserService {
    @Autowired UserMapper mapper;
    @Autowired UserRepository repository;
    @Autowired RestTemplate restTemplate;

    public Gmart_user createNewuser(RequestDto dto)
    {
if(repository.checkduplicateuser(dto.getUsername()).isEmpty())
{
 return repository.save(mapper.touser(dto));
}
throw new UserAlreadyExists("User Already Exists. Please try with a different username");
    }

    public ResponseDto finduser(RequestUserDto dto)
    {
if(repository.checkuser(dto.getUsername(), dto.getPassword())!=null)
{
    return mapper.toresponsedto(repository.checkuser(dto.getUsername(), dto.getPassword()));
}
throw new UserNotFoundException("User does not exists. Click on Register to create a new user");
    }
}
