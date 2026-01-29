package tyto.club.tyto.service;

import tyto.club.tyto.dto.XpUpdateDto;
import tyto.club.tyto.model.Member;
import tyto.club.tyto.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;


@Service 
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

 
    @Transactional 
    public Member updateMemberXP(XpUpdateDto dto) {
        
        Member member = memberRepository.findByIdDiscord(dto.getIdDiscord())
                .orElseGet(() -> {
                    Member newMember = new Member();
                    newMember.setIdDiscord(dto.getIdDiscord());
                    return newMember;
                });

        member.setXp(dto.getNovoXpTotal());

        String novoCargo = calcularCargo(dto.getNovoXpTotal());
        member.setCargo(novoCargo);

        return memberRepository.save(member);
    }

    public Optional<Member> buscarMembroPorIdDiscord(String idDiscord) {
        return memberRepository.findByIdDiscord(idDiscord);
    }


    private String calcularCargo(long xp) {
        if (xp >= 10000) {
            return "Sênior";
        } else if (xp >= 5000) {
            return "Pleno";
        } else if (xp >= 1000) {
            return "Júnior";
        } else {
            return "Novato";
        }
    }
    
}