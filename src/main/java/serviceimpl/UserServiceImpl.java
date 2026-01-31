package serviceimpl;
import model.Profile;
import model.User;
import repository.ProfileRepository;
import repository.UserRepository;
import service.UserService;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository = new UserRepository();
    private final ProfileRepository profileRepository = new ProfileRepository();

    @Override
    public boolean register(User user, Profile profile) {

        int userId = userRepository.saveUser(user);

        if (userId == 0) {
            return false;
        }

        profile.setUserId(userId);

        return profileRepository.createProfile(profile);
    }

    @Override
    public User login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }

	@Override
	public boolean updatePrivacy(int userId, boolean isPrivate) {
		// TODO Auto-generated method stub
		return false;
	}
}
