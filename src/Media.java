import java.util.Scanner;

public class Media {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int totalm=0, totalf=0, idadenumero=0, total18=0, under20=0;
        String idade="", sexo="", continuar="S", muie ="", homi ="";

        while (continuar.equalsIgnoreCase("S")){
            System.out.println("-".repeat(22));
            System.out.println("CADASTRE UMA PESSOA");
            System.out.println("-".repeat(22));

            System.out.printf("Idade: ");
            idadenumero = sc.nextInt();
            sc.nextLine();
            if (idadenumero>=18){
                total18++;
            }
            System.out.print("Sexo: [F/M]");
            sexo = sc.nextLine();
            if (sexo.equalsIgnoreCase("f")){
                totalf++;
                if(idadenumero<20){
                    under20++;
                }
            }else{
                totalm++;
            }


            System.out.println("-".repeat(22));

            System.out.print("Quer continuar? [S/N]");
            continuar = sc.nextLine();
        }
            System.out.printf("Total de pessoas com mais de 18 anos: %d%n", total18);
            System.out.printf("Total de homens cadastrados: %d%n", totalm);
            System.out.printf("total de mulheres cadastradas com menos de 20 anos: %d", under20);
        sc. close();
    }
}
