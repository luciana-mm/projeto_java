package service;

import exceptions.InsertErrorException;

public class VincularService {

    public void validarVinculo(String rankNinja, String rankMissao) throws InsertErrorException{

        switch (rankNinja){
            case "Genin":
                if(!rankMissao.equals("D") && !rankMissao.equals("C")){
                    throw  new InsertErrorException("Regra violada: Genin só pode participar de missoes D ou C");
                }
                break;

            case "Chunin":
                if (!rankMissao.equals("D") && !rankMissao.equals("C") && !rankMissao.equals("B")) {
                    throw new InsertErrorException("Regra violada: Chunin só pode participar de missões D, C ou B!");
                }
                break;

            case "Jounin":
                break;

            case "Kage":
                if (!rankMissao.equals("A") && !rankMissao.equals("S")) {
                    throw new InsertErrorException("Regra violada: Kage só pode participar de missões A ou S!");
                }
                break;

            default:
                throw new InsertErrorException("Rank de ninja desconhecido ou inválido.");
        }
    }
}
