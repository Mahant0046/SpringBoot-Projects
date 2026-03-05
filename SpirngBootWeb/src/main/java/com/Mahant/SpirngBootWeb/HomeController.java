package com.Mahant.SpirngBootWeb;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home(){
        return "index";
    }


     //Using Servlet method
//    @PostMapping("add")
//    public String Addition(HttpServletRequest request){
//        int n1= Integer.parseInt(request.getParameter("num1"));
//        int n2= Integer.parseInt(request.getParameter("num2"));
//        String operation=request.getParameter("operator");
//        int result;
//        switch (operation){
//            case "+"-> result=n1+n2;
//            case "-"-> result=n1-n2;
//            case "*"-> result=n1*n2;
//            case "/"-> result=n1/n2;
//            default -> result=0;
//        }
//        HttpSession session=request.getSession();
//        session.setAttribute("Result",result);
//        return  "result.jsp";
//    }

    @PostMapping("add")
    public String Addition(@ModelAttribute Calculator calculator){
//        int result;
//        switch (calculator.getOperator()){
//            case "+"-> result=calculator.getNum1()+calculator.getNum2();
//            case "-"-> result=calculator.getNum1()-calculator.getNum2();
//            case "*"-> result=calculator.getNum1()*calculator.getNum2();
//            case "/"-> result=calculator.getNum1()/calculator.getNum2();
//            default -> result=0;
//        }
//        mv.addObject("Result",result);
//        mv.setViewName("result");
        return  "result";
    }

}
