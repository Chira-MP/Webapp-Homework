package ro.emanuel;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class GeneralController {
	
	@GetMapping("/bla.html")
	public ModelAndView abc() {
		String brand = "adidas";
		String price = "12";
		ModelMap x = new ModelMap();
		x.put("bv", brand);
		x.put("pv", price);
		return new ModelAndView("bla", x);
	}
	
	@GetMapping("/concat.html")
	public ModelAndView d(String f, String s) {
		ModelMap map = new ModelMap();
		map.put("first", f);
		map.put("second", s);
		return new ModelAndView("concat", map);
	}
	
	@GetMapping("/salut")
	public ModelAndView salut(String name) {
	    ModelMap map = new ModelMap();
	    String mesaj = "Salut, " + name + "! Bine ai venit!";
	    map.put("mesaj", mesaj);
	    return new ModelAndView("salut", map);
	}

	@GetMapping("/parimpar")
	public ModelAndView parImpar(int numar) {
	    ModelMap map = new ModelMap();
	    String rezultat = "Numarul " + numar + " este " + (numar % 2 == 0 ? "par." : "impar.");
	    map.put("rezultat", rezultat);
	    return new ModelAndView("parimpar", map);
	}

	@GetMapping("/invers")
	public ModelAndView invers(String text) {
	    ModelMap map = new ModelMap();
	    String inversat = new StringBuilder(text).reverse().toString();
	    map.put("rezultat", inversat);
	    return new ModelAndView("invers", map);
	}

	@GetMapping("/mate")
	public ModelAndView mate(double a, double b, String operatie) {
	    ModelMap map = new ModelMap();
	    double rezultat = 0;
	    String mesaj = "";

	    if (operatie.equals("adunare")) {
	        rezultat = a+b;
	        mesaj = "Suma este " + rezultat;
	    } else if (operatie.equals("scadere")) {
	        rezultat = a-b;
	        mesaj = "Diferenta este " + rezultat;
	    } else if (operatie.equals("inmultire")) {
	        rezultat = a*b;
	        mesaj = "Produsul este " + rezultat;
	    } else if (operatie.equals("impartire")) {
	        if (b != 0) {
	            rezultat = a/b;
	            mesaj = "Catul este " + rezultat;
	        } else {
	            mesaj = "Nu se poate imparti la zero.";
	        }
	    } else {
	        mesaj = "Operatie necunoscuta.";
	    }
	    map.put("mesaj", mesaj);
	    return new ModelAndView("mate", map);
	}


}
