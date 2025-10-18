package fastfood.mail;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class SendMail {

    public static void main(String[] args) {

    }
    public void sendMail(){
        // Configuración del servidor SMTP
        String host = "smtp.gmail.com"; // Cambia esto si usas otro servidor
        final String username = "raulsmendieta@gmail.com"; // Tu dirección de correo
        final String password = "Rsm06851+-"; // Tu contraseña

        // Configuración de las propiedades
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", "587");

        // Crear una sesión con autenticación
        Session session = Session.getInstance(props,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            // Crear el mensaje
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("raulsmendieta@gmail.com"));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse("raulsmendieta@gmail.com"));
            message.setSubject("Asunto del correo");
            message.setText("Hola, este es un correo enviado desde Java!");

            // Enviar el mensaje
            Transport.send(message);

            System.out.println("Correo enviado exitosamente!");

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

}
