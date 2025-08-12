package cl.tuxpan.pruebaingreso.controllers;

import cl.tuxpan.pruebaingreso.dtos.ReqAddApuestaDto;
import cl.tuxpan.pruebaingreso.dtos.ResApuestaDto;
import cl.tuxpan.pruebaingreso.dtos.ResWinnerDto;
import cl.tuxpan.pruebaingreso.services.interfaces.FrontService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/front")
public class FrontViewController {

    private final FrontService frontService;

    public FrontViewController(FrontService frontService) {
        this.frontService = frontService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("reqAddApuestaDto", new ReqAddApuestaDto(null, "", null));
        return "index";
    }

    @PostMapping("/apuesta")
    public String submitApuesta(@ModelAttribute @Valid ReqAddApuestaDto dto, Model model) {
        ResApuestaDto res = frontService.addApuesta(dto);
        model.addAttribute("mensaje", "Apuesta registrada con ID: " + res.id());
        model.addAttribute("reqAddApuestaDto", new ReqAddApuestaDto(null, "", null));
        return "index";
    }

    @GetMapping("/apuestas")
    public String verApuestas(Model model) {
        List<ResApuestaDto> apuestas = frontService.getAllApuestas(); // Necesitas agregar este método
        model.addAttribute("apuestas", apuestas);
        return "apuestas";
    }

    @GetMapping("/ganador/{itemId}")
    public String verGanador(@PathVariable Integer itemId, Model model) {
        ResWinnerDto ganador = frontService.getWinnerOptimized(itemId);
        model.addAttribute("ganador", ganador);
        return "ganador";
    }
}
