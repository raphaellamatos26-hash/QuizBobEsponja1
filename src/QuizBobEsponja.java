import java.util.Scanner;

public class QuizBobEsponja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pontuacao = 0;

        System.out.println("=== QUIZ BOB ESPONJA ===");
        System.out.println();

        // PERGUNTAS
        String[] perguntas = new String[15];
        String[][] opcoes = new String[15][4];
        char[] respostas = new char[15];

        // Pergunta 1
        perguntas[0] = "1. Qual é o nome completo do Bob Esponja?";
        opcoes[0][0] = "A) Bob Esponja Quadrada";
        opcoes[0][1] = "B) Bob Esponja Calça Quadrada";
        opcoes[0][2] = "C) Bob Esponja Morango";
        opcoes[0][3] = "D) Bob Esponja do Mar";
        respostas[0] = 'B';

        // Pergunta 2
        perguntas[1] = "2. Onde o Bob Esponja trabalha?";
        opcoes[1][0] = "A) No Siri Cascudo";
        opcoes[1][1] = "B) No Balde de Lixo";
        opcoes[1][2] = "C) No restaurante do Plankton";
        opcoes[1][3] = "D) Na loja de conveniência";
        respostas[1] = 'A';

        // Pergunta 3
        perguntas[2] = "3. Qual é o animal de estimação do Bob?";
        opcoes[2][0] = "A) Uma lesma";
        opcoes[2][1] = "B) Um caracol (Gary)";
        opcoes[2][2] = "C) Um cachorro";
        opcoes[2][3] = "D) Um peixe";
        respostas[2] = 'B';

        // Pergunta 4
        perguntas[3] = "4. Qual é o nome do vizinho rabugento?";
        opcoes[3][0] = "A) Patrick";
        opcoes[3][1] = "B) Lula Molusco";
        opcoes[3][2] = "C) Sandy";
        opcoes[3][3] = "D) Plankton";
        respostas[3] = 'B';

        // Pergunta 5
        perguntas[4] = "5. Qual personagem mora debaixo de uma pedra?";
        opcoes[4][0] = "A) Lula Molusco";
        opcoes[4][1] = "B) Patrick";
        opcoes[4][2] = "C) Plankton";
        opcoes[4][3] = "D) Gary";
        respostas[4] = 'B';

        // Pergunta 6
        perguntas[5] = "6. Qual é o prato principal do Siri Cascudo?";
        opcoes[5][0] = "A) Pizza";
        opcoes[5][1] = "B) Hambúrguer de Siri";
        opcoes[5][2] = "C) Salada de algas";
        opcoes[5][3] = "D) Sopa de conchas";
        respostas[5] = 'B';

        // Pergunta 7
        perguntas[6] = "7. Qual o nome da esposa do computador do Plankton?";
        opcoes[6][0] = "A) Sandy";
        opcoes[6][1] = "B) Pérola";
        opcoes[6][2] = "C) Karen";
        opcoes[6][3] = "D) Senhora Puff";
        respostas[6] = 'C';

        // Pergunta 8
        perguntas[7] = "8. Qual é o sonho do Plankton?";
        opcoes[7][0] = "A) Ser amigo do Bob";
        opcoes[7][1] = "B) Roubar a fórmula do hambúrguer";
        opcoes[7][2] = "C) Comprar o Siri Cascudo";
        opcoes[7][3] = "D) Virar estrela do rock";
        respostas[7] = 'B';

        // Pergunta 9
        perguntas[8] = "9. O que Sandy é?";
        opcoes[8][0] = "A) Um polvo";
        opcoes[8][1] = "B) Um esquilo";
        opcoes[8][2] = "C) Uma lagosta";
        opcoes[8][3] = "D) Uma baleia";
        respostas[8] = 'B';

        // Pergunta 10
        perguntas[9] = "10. Qual frase famosa do Bob?";
        opcoes[9][0] = "'Eu não sei!'";
        opcoes[9][1] = "'Estou pronto!'";
        opcoes[9][2] = "'Isso é demais!'";
        opcoes[9][3] = "'Vamos fugir!'";
        respostas[9] = 'B';

        // Pergunta 11
        perguntas[10] = "11. Qual instrumento a Pérola toca?";
        opcoes[10][0] = "A) Guitarra";
        opcoes[10][1] = "B) Clarinete";
        opcoes[10][2] = "C) Bateria";
        opcoes[10][3] = "D) Violino";
        respostas[10] = 'B';

        // Pergunta 12
        perguntas[11] = "12. Qual nome do navio-fantasma?";
        opcoes[11][0] = "A) O Holandês Voador";
        opcoes[11][1] = "B) Titanic";
        opcoes[11][2] = "C) Barco do Plankton";
        opcoes[11][3] = "D) Navio do Patrick";
        respostas[11] = 'A';

        // Pergunta 13
        perguntas[12] = "13. O que Bob tem na mão direita?";
        opcoes[12][0] = "A) Rede de pesca";
        opcoes[12][1] = "B) Flauta";
        opcoes[12][2] = "C) Saxofone";
        opcoes[12][3] = "D) Chave inglesa";
        respostas[12] = 'B';

        // Pergunta 14
        perguntas[13] = "14. Qual profissão do Patrick?";
        opcoes[13][0] = "A) Cientista";
        opcoes[13][1] = "B) Desempregado";
        opcoes[13][2] = "C) Cozinheiro";
        opcoes[13][3] = "D) Caixa";
        respostas[13] = 'B';

        // Pergunta 15
        perguntas[14] = "15. Qual destes NÃO é personagem principal?";
        opcoes[14][0] = "A) Sandy";
        opcoes[14][1] = "B) Karen";
        opcoes[14][2] = "C) Puff";
        opcoes[14][3] = "D) Plankton";
        respostas[14] = 'C';

        // LOOP DO QUIZ
        for (int i = 0; i < 15; i++) {
            System.out.println(perguntas[i]);
            System.out.println();

            for (int j = 0; j < 4; j++) {
                System.out.println(opcoes[i][j]);
            }

            System.out.println();
            System.out.print("Sua resposta (A/B/C/D): ");
            String resposta = scanner.nextLine().toUpperCase();

            while (!resposta.equals("A") && !resposta.equals("B") &&
                    !resposta.equals("C") && !resposta.equals("D")) {
                System.out.print("Resposta inválida! Digite A, B, C ou D: ");
                resposta = scanner.nextLine().toUpperCase();
            }

            char respostaChar = resposta.charAt(0);

            if (respostaChar == respostas[i]) {
                System.out.println("✔️ Correto!");
                pontuacao++;
            } else {
                System.out.println("❌ Errado! Resposta correta: " + respostas[i]);
            }

            System.out.println();
            System.out.println("---");
            System.out.println("Pergunta " + (i+1) + " de 15 | Pontos: " + pontuacao);
            System.out.println("---\n");
        }

        // RESULTADO FINAL
        System.out.println("=================================");
        System.out.println("        RESULTADO FINAL");
        System.out.println("=================================");
        System.out.println("🎯 Pontuação: " + pontuacao + "/15");

        double percentual = (pontuacao * 100.0) / 15;
        System.out.printf("Percentual: %.1f%%\n", percentual);
        System.out.println();

        if (pontuacao >= 14) {
            System.out.println("🏆 PERFEITO! Você é um super fã!");
        } else if (pontuacao >= 11) {
            System.out.println("🌟 EXCELENTE! Muito bom conhecimento!");
        } else if (pontuacao >= 8) {
            System.out.println("👍 BOM! Você conhece o desenho!");
        } else if (pontuacao >= 5) {
            System.out.println("😊 RAZOÁVEL! Precisa assistir mais!");
        } else {
            System.out.println("🤔 Hmm... Assista Bob Esponja hoje!");
        }

        System.out.println("\nFim do quiz! Obrigado por jogar! 🧽");
        scanner.close();
    }
}
