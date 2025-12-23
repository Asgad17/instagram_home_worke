package as.instagram_home_worke.service.impl;

import as.instagram_home_worke.config.jwt.JwtService;
import as.instagram_home_worke.dto.followerDto.response.FollowerUserResponse;
import as.instagram_home_worke.dto.followerDto.response.ProfileSubscribeResponse;
import as.instagram_home_worke.entity.Follower;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.exception.AccessIsDeniedException;
import as.instagram_home_worke.exception.NotFoundException;
import as.instagram_home_worke.repository.FollowerRepo;
import as.instagram_home_worke.repository.UserRepo;
import as.instagram_home_worke.service.FollowerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class FollowerServiceImpl implements FollowerService {
    private final FollowerRepo followerRepo;
    private final UserRepo userRepo;
    private final JwtService jwtService;

    @Override
    public List<FollowerUserResponse> search(String name) {
        List<User> users = userRepo.searchUserByUsernameOrByFullName(name);
        return users.stream().map(u -> FollowerUserResponse.builder().nickname(u.getUsername())
                .image(u.getUserInfo() == null || u.getUserInfo().getImage() == null ? null : u.getUserInfo().getImage()).build()).toList();
    }

    @Override
    public ProfileSubscribeResponse subscribe(Long targetId) {
        User currentUser = jwtService.checkToken();
        Long userId = currentUser.getId();

        if (userId.equals(targetId)) {
            throw new AccessIsDeniedException("You can't subscribe to yourself!");
        }

        Follower follower = followerRepo.findByUser_Id(userId)
                .orElseGet(() -> {
                    Follower f = new Follower();
                    f.setUser(currentUser);
                    f.setSubscribers(new ArrayList<>());
                    f.setSubscriptions(new ArrayList<>());
                    return followerRepo.save(f);
                });

        User targetUser = userRepo.findById(targetId)
                .orElseThrow(() -> new NotFoundException("Target user not found"));

        List<Long> subscriptions = follower.getSubscriptions();

        if (!subscriptions.contains(targetId)) {
            subscriptions.add(targetId);

            if (targetUser.getFollower() == null) {
                Follower targetFollower = new Follower();
                targetFollower.setUser(targetUser);
                targetFollower.setSubscribers(new ArrayList<>());
                targetFollower.setSubscriptions(new ArrayList<>());
                targetUser.setFollower(targetFollower);
            }

            targetUser.getFollower().getSubscribers().add(userId);

            currentUser.setFollowing(follower.getSubscriptions().size());
            targetUser.setFollowers(targetUser.getFollower().getSubscribers().size());

            followerRepo.save(follower);
            userRepo.save(currentUser);
            userRepo.save(targetUser);

            return ProfileSubscribeResponse.builder()
                    .targetUserId(targetId)
                    .sub(true)
                    .btnText("Отменить подписку")
                    .build();
        } else {
            subscriptions.remove(targetId);

            if (targetUser.getFollower() != null) {
                targetUser.getFollower().getSubscribers().remove(userId);
            }

            currentUser.setFollowing(follower.getSubscriptions().size());
            targetUser.setFollowers(targetUser.getFollower() != null ? targetUser.getFollower().getSubscribers().size() : 0);

            followerRepo.save(follower);
            userRepo.save(currentUser);
            userRepo.save(targetUser);

            return ProfileSubscribeResponse.builder()
                    .targetUserId(targetId)
                    .sub(false)
                    .btnText("Подписаться")
                    .build();
        }
    }

    @Override
    public List<FollowerUserResponse> getAllSubscribedByUserId(Long userId) {
        User currentUser = jwtService.checkToken();

        // Получаем ID подписчиков
        List<Long> subscriberIds = followerRepo.findSubscriberIds(userId);

        if (subscriberIds.isEmpty()) {
            return List.of();
        }

        // Достаём пользователей по ID
        List<User> subscribers = userRepo.findAllById(subscriberIds);

        // Маппим на DTO
        return subscribers.stream()
                .map(u -> new FollowerUserResponse(
                        u.getNickname(),
                        u.getUserInfo() != null ? u.getUserInfo().getImage() : null
                ))
                .toList();
    }

    @Override
    public List<FollowerUserResponse> getAllSubscriptionsByUserId(Long userId) {
        User currentUser = jwtService.checkToken();

        // Получаем ID подписок
        List<Long> subscriptionIds = followerRepo.findSubscriptionIds(userId);

        if (subscriptionIds.isEmpty()) {
            return List.of();
        }

        // Достаём пользователей по ID
        List<User> subscriptions = userRepo.findAllById(subscriptionIds);

        // Маппим на DTO
        return subscriptions.stream()
                .map(u -> new FollowerUserResponse(
                        u.getNickname(),
                        u.getUserInfo() != null ? u.getUserInfo().getImage() : null
                ))
                .toList();
    }
}
