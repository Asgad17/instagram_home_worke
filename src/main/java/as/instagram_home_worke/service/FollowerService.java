package as.instagram_home_worke.service;

import as.instagram_home_worke.dto.followerDto.response.FollowerUserResponse;
import as.instagram_home_worke.dto.followerDto.response.ProfileSubscribeResponse;

import java.util.List;

public interface FollowerService {
    List<FollowerUserResponse> search(String name);
    ProfileSubscribeResponse subscribe(Long targetId); //target user - целевые пользователь(не только наши подписчики, но и группа людей которые следят за нашими постами, (т.е. будущие подписчики и клиенты))
    List<FollowerUserResponse> getAllSubscribedByUserId(Long userId);
    List<FollowerUserResponse> getAllSubscriptionsByUserId(Long userId);
}
