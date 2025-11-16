package tyto.club.tyto.controller;

import tyto.club.tyto.dto.XpUpdateDto;
import tyto.club.tyto.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/webhook")
public class BotWebhookController {
    
    private final MemberService memberService;

    public BotWebhookController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/update-xp")
    public ResponseEntity<String> receberUpdateDoBot(
        @RequestBody XpUpdateDto xpUpdateDto,
        @RequestHeader("X-Bot-Token") String botToken) {

            if (!isValidBotToken(botToken)) {
            return ResponseEntity.status(401).body("Não autorizado");
        }

        memberService.updateMemberXP(xpUpdateDto);
        return ResponseEntity.ok("Membro atualizado com sucesso.");
    }

    private boolean isValidBotToken(String token) {
        String segredoCorreto = "SEGREDO_DEFINIDO_NO_PROPERTIES"; 
        return segredoCorreto.equals(token);
    }
}
