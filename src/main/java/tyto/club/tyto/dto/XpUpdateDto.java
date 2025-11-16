package tyto.club.tyto.dto;

public class XpUpdateDto {
    private String idDiscord;
    private Long novoXpTotal;

    // Getters e Setters
    public String getIdDiscord() {
        return idDiscord;
    }
    public void setIdDiscord(String idDiscord) {
        this.idDiscord = idDiscord;
    }
    public Long getNovoXpTotal() {
        return novoXpTotal;
    }
    public void setNovoXpTotal(Long novoXpTotal) {
        this.novoXpTotal = novoXpTotal;
    }
}
