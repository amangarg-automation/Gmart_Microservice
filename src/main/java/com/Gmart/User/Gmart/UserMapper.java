package com.Gmart.User.Gmart;

import org.mapstruct.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring")
public interface UserMapper {
    Gmart_user touser(RequestDto dto);
    RequestDto torequestdto(Gmart_user user);
    ResponseDto toresponsedto(Gmart_user user);
    List<Gmart_user> touserlist(List<RequestDto> dto);
    List<ResponseDto> toresponsedtolist(List<Gmart_user> dto);
    List<ResponseDto> requestdtotoresponsedtolist(List<RequestDto> dto);
    //  Optional<ResponseDto> tooptionalrequestdto(Optional<Gmart_user> user);

    ResponseDto toresponsedtofromrequest(RequestDto dto);
}
