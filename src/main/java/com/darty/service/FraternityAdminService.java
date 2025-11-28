package com.darty.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.darty.dao.FraternityAdminDao;
import com.darty.dao.UniversityDomainDao;
import com.darty.model.dbModel.FraternityAdmin;
import com.darty.model.requestModel.LoginRequest;
import com.darty.model.requestModel.SignUpRequest;
import com.darty.utils.JwtUtil;
import com.darty.utils.PasswordUtil;

@Service
public class FraternityAdminService implements UserDetailsService {

    private final FraternityAdminDao fraternityAdminDao;

    private final UniversityDomainDao universityDomainDao;

    private final JwtUtil jwtUtil;

    private final PasswordUtil passwordUtil;

    public FraternityAdminService(
            FraternityAdminDao fraternityAdminDao,
            UniversityDomainDao universityDomainDao,
            JwtUtil jwtUtil,
            PasswordUtil passwordUtil) {
        this.fraternityAdminDao = fraternityAdminDao;
        this.universityDomainDao = universityDomainDao;
        this.jwtUtil = jwtUtil;
        this.passwordUtil = passwordUtil;
    }

    /**
     * Signs up a new fraternity admin by validating the university domain and
     * saving the fraternity admin details.
     *
     * @param signUpRequest the sign-up request containing the university,
     *                      fraternity name, password, and university email.
     * @throws Exception if the email domain does not match the university domain,
     *                   or if the university is not found in the system.
     */
    public void signUp(SignUpRequest signUpRequest) throws Exception {
        String university = signUpRequest.getUniversity();
        String email = signUpRequest.getUniversityEmail();

        if (fraternityAdminExists(signUpRequest.getFraternityName())) {
            throw new Exception(
                    "Fraternity registered already. Sign in using existing credentials");
        }

        if (!isValidUniversityDomain(university, email)) {
            throw new Exception(
                    "The email domain does not match the university domain or the university is not in the system.");
        }

        FraternityAdmin fraternityAdmin = new FraternityAdmin();
        fraternityAdmin.setUniversity(university);
        fraternityAdmin.setFraternityName(signUpRequest.getFraternityName());
        fraternityAdmin.setPassword(passwordUtil.encodePassword(signUpRequest.getPassword()));
        fraternityAdmin.setUniversityEmail(email);

        fraternityAdminDao.save(fraternityAdmin);
    }

    /**
     * Logs in an user admin based on the credentials provided by the user logging
     * in
     * 
     * @param loginRequest the login request containing the email address and the
     *                     password
     * 
     * @throws Exception if the credentials are incorrect
     */
    public String login(LoginRequest loginRequest) throws Exception {
        String fraternityName = loginRequest.getFraternityName();
        FraternityAdmin fraternityAdmin = findFraternityAdminByFraternityName(fraternityName);

        validatePassword(fraternityAdmin, loginRequest.getPassword());

        // Step 3: Generate and return the JWT token
        String token = jwtUtil.generateToken(fraternityAdmin);
        return token;
    }

    /**
     * Fetches credentials for a fraternity admin login based on the fraternity name
     * 
     * @param String fraternityName
     * 
     * @return FraternityAdmin object which matches with the fraternity name
     * 
     * @throws Exception if the fraternity name is not found in the database i.e.
     *                   the fraternity admin has not signed up yet
     */
    private FraternityAdmin findFraternityAdminByFraternityName(String fraternityName)
            throws UsernameNotFoundException {
        // FraternityAdmin fraternityAdmin =
        // fraternityAdminDao.findByFraternityName(fraternityName);
        // if (fraternityAdmin == null) {
        // throw new RuntimeException("User not found");
        // }
        // return fraternityAdmin;
        return fraternityAdminDao.findByFraternityName(fraternityName)
                .orElseThrow(() -> new UsernameNotFoundException("Fraternity login not found for fraternity"
                        + fraternityName + ". Sign up to create an account."));
    }

    /**
     * Validates the password entered by the user against the password stored in the
     * database for the fraternity admin login
     * 
     * @param FraternityAdmin fraternityAdmin
     * @param String          password
     * 
     * @throws Exception if the admin password does not match the inputed password
     */
    private void validatePassword(FraternityAdmin fraternityAdmin, String password) throws Exception {
        if (!passwordUtil.matches(password, fraternityAdmin.getPassword())) {
            throw new Exception("Invalid credentials");
        }
    }

    /**
     * Validates if the provided email's domain matches the domain associated with
     * the specified university.
     *
     * @param String name of the university to be validated.
     * @param String email address to extract the domain from.
     * 
     * @return true if the email domain matches the university domain, false
     *         otherwise.
     */
    private boolean isValidUniversityDomain(String university, String email) {
        String emailDomain = email.split("@")[1];
        System.out.println("emailDomain: " + emailDomain);
        return universityDomainDao.existsByUniversityAndEmailDomain(university, emailDomain);
    }

    /**
     * Checks if the fraternity has already signed up before
     * 
     * @param String fraternityName
     * @return true if fraternity has already signed up else returns false
     */
    private boolean fraternityAdminExists(String fraternityName) {
        return fraternityAdminDao.existsByFraternityName(fraternityName);
    }

    /**
     * Overrides method provided by UserDetailsService interface to retrieve
     * UserDetails object based on the credentials
     * 
     * @param String fraternityName
     * 
     * @return UserDetails oject
     * 
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String fraternityName) throws UsernameNotFoundException {

        FraternityAdmin fraternityAdmin = findFraternityAdminByFraternityName(fraternityName);

        return org.springframework.security.core.userdetails.User.builder()
                .username(fraternityAdmin.getFraternityName()) // Username (fraternity name)
                .password(fraternityAdmin.getPassword()) // Encrypted password
                .roles("ADMIN") // You can assign roles dynamically if stored in DB
                .build();
    }
}
