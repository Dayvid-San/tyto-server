package tyto.club.tyto.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tyto.club.tyto.model.Member;
import tyto.club.tyto.service.MemberService;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/{idDiscord}")
    public ResponseEntity<Member> getMemberByDiscordId(@PathVariable String idDiscord) {
        Optional<Member> member = memberService.buscarMembroPorIdDiscord(idDiscord);
        return member.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
