package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Tse {
	int a;
	int b;
	
    public void geta(int a)
    {
    	this.a =a;
    }
    public void getb(int b)
    {
    	this.b =b;
    }
    
    @GetMapping("/hello")
    public String sayHello() {
    	
        return "</head>\r\n"
        		+ "<body>\r\n"
        		+ "<div class=\"container\">\r\n"
        		+ "	<div class=\"row\">\r\n"
        		+ "	     <div>\r\n"
        		+ "		<h1>Add Two Numbers</h1>\r\n"
        		+ "	     </div>		\r\n"
        		+ "         <form th:action=\"@{addtion}\" th:object=\"${addtion}\" method=\"post\">\r\n"
        		+ "	      <div>\r\n"
        		+ "		<label>Num1</label>\r\n"
        		+ "		<input type=\"text\" id=\"num1\" class=\"form-control\" name=\"num1\" >	\r\n"
        		+ "	      </div>\r\n"
        		+ "	      <div>\r\n"
        		+ "		<label>Num2</label>\r\n"
        		+ "		<input type=\"text\" id=\"num2\" class=\"form-control\" name=\"num2\" >\r\n"
        		+ "	      </div>\r\n"
        		+ "		</br>\r\n"
        		+ "	       <div>\r\n"
        		+ "		<input type=\"submit\" value=\"submit\" />\r\n"
        		+ "	       </div>\r\n"
        		+ "	   </form>\r\n"
        		+ "	</div>\r\n"
        		+ "</div>\r\n"
        		+ "</body>\r\n"
        		+ "</html>";
    }

    
}