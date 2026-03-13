
package com.example.aulabd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.aulabd.model.Aluno;
import com.example.aulabd.model.AlunoService;

@Controller
public class PaginaController {

    @Autowired
    private ApplicationContext context;

    @GetMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/aluno")
	public String formAluno(Model model) {
		model.addAttribute("aluno",new Aluno());
		return "formaluno";
	}
	
	@PostMapping("/aluno")
	public String postCliente(@ModelAttribute Aluno aluno,
			                  Model model) {
        //AlunoService eh feito via autowired
		AlunoService cs = context.getBean(AlunoService.class);
		cs.inserirAluno(aluno);
		return "sucesso";
	}

}
