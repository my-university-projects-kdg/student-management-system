//package be.kdg.programming5.controllers.mvc.viewmodels;
//
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.Size;
//
//public class NewUserViewModel {
//    @NotBlank(message = "last name is mandatory")
//    @Size(min = 3, max = 25, message = "length must be between  between {min} and {max}")
//    private String username;
//    @NotBlank(message = "password is mandatory")
//    @Size(min = 4, max = 25, message = "length must be between  between {min} and {max}")
//    private String password;
//
//    public NewUserViewModel(String username, String password) {
//        this.username = username;
//        this.password = password;
//    }
//
//    public String getUsername() {
//        return username;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//}
