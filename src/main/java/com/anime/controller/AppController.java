package com.anime.controller;



import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

	@GetMapping({"/", ""})
	public String root() {
		return "redirect:/index.html";
	}

	@GetMapping("/index")
	public String index() {
		return "redirect:/index.html";
	}

	@GetMapping("/animes")
	public String animes() {
		return "redirect:/animes.html";
	}

	@GetMapping("/anime")
	public String anime() {
		return "redirect:/anime.html";
	}

	@GetMapping("/favoritos")
	public String favoritos() {
		return "redirect:/favoritos.html";
	}
}
