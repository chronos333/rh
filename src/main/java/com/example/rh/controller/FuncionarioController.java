package com.example.rh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.example.rh.model.Funcionario;
import com.example.rh.repository.FuncionarioRepository;


@Controller
public class FuncionarioController {
    //atributo
    @Autowired
    private FuncionarioRepository fr;

    //quando o endereço /funcionario for digitado na bara de endereço
    // o site será direcionado para a página de cadastro de funcinário
    @RequestMapping(value="/funcionario", method=RequestMethod.GET)
    public String abrirFuncionario() {
        return "funcionario/funcionario";
    }

    // requisição para cadastrar funcionário no banco
    @RequestMapping(value = "/funcionario", method = RequestMethod.POST)
    public String gravarFuncionario (Funcionario funcionario){
        fr.save(funcionario);
        return "redirect:/funcionario";
    }
    
    // listar funcionarios existentes
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public ModelAndView listarFuncionarios() {
        ModelAndView mv = new ModelAndView("Funcionario/listarfuncionario");
        mv.addObject("funcionarios", fr.findAll());
        return mv;
    }

}
