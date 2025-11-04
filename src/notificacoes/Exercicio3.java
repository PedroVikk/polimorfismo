package notificacoes;

import java.util.ArrayList;

interface Notificacao {
    void enviar(String mensagem);
}

class EmailNotificacao implements Notificacao {
    private String enderecoEmail;

    public EmailNotificacao(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail para " + enderecoEmail + ": " + mensagem);
    }
}

class SMSNotificacao implements Notificacao {
    private String numeroTelefone;

    public SMSNotificacao(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS para " + numeroTelefone + ": " + mensagem);
    }
}

class PushNotificacao implements Notificacao {
    private String tokenDispositivo;

    public PushNotificacao(String tokenDispositivo) {
        this.tokenDispositivo = tokenDispositivo;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando notificação push para o dispositivo " + tokenDispositivo + ": " + mensagem);
    }
}

public class Exercicio3 {
    public static void executar() {
        System.out.println("\n=== Exercício 3: Sistema de Notificações ===");
        ArrayList<Notificacao> notificacoes = new ArrayList<>();

        notificacoes.add(new EmailNotificacao("usuario@email.com"));
        notificacoes.add(new SMSNotificacao("(62) 99999-9999"));
        notificacoes.add(new PushNotificacao("TOKEN123456"));

        for (Notificacao n : notificacoes) {
            n.enviar("Olá! Esta é uma mensagem de teste.");
        }
    }
}
