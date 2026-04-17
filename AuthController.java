@Controller
public class AuthController {

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, 
                              @RequestParam String password, 
                              HttpSession session, 
                              Model model) {
        
        if (("admin".equals(username) && "admin123".equals(password)) || 
            ("staff".equals(username) && "staff123".equals(password))) {
            
            session.setAttribute("loggedUser", username);
            session.setAttribute("role", username.equals("admin") ? "Quản lý" : "Thu ngân");
            
            return "redirect:/orders";
        } else {
            model.addAttribute("error", "Sai tài khoản hoặc mật khẩu!");
            return "login"; 
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); 
        return "redirect:/login";
    }
}