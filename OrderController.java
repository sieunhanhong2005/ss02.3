@Controller
public class OrderController {

    @Autowired
    private ServletContext application;

    @GetMapping("/orders")
    public String listOrders(HttpSession session, Model model) {
        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }
        List<Order> orders = Arrays.asList(
            new Order("ORD001", "Laptop Dell", 15000000.0, new Date()),
            new Order("ORD002", "Chuột Logitech", 500000.0, new Date()),
            new Order("ORD003", "Bàn phím cơ", 2500000.0, new Date())
        );
        model.addAttribute("orderList", orders);

        synchronized (application) {
            Integer count = (Integer) application.getAttribute("totalViewCount");
            if (count == null) count = 0;
            application.setAttribute("totalViewCount", count + 1);
        }

        return "orders";
    }
}