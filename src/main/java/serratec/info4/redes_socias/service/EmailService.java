package serratec.info4.redes_socias.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import serratec.info4.redes_socias.dto.EmailDTO;
import serratec.info4.redes_socias.entity.Users;
import serratec.info4.redes_socias.exception.UserNotFoundException;
import serratec.info4.redes_socias.repository.UsersRepository;
import serratec.info4.redes_socias.security.JwtUtil;

import java.util.Optional;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private UsersRepository usersRepository;

    @Value("${spring.mail.username}")
    private String remetente;

    @Autowired
    private JwtUtil jwtUtil;


    public String enviarEmail(EmailDTO emailDto) {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom(remetente);
            helper.setTo(emailDto.getPara());
            helper.setSubject(emailDto.getAssunto());


            StringBuilder htmlBuilder = new StringBuilder();
            htmlBuilder.append("<html>");
            htmlBuilder.append("<body>");
            htmlBuilder.append("<div style='border: 2px solid #007bff; padding: 20px; border-radius: 10px;'>");
            htmlBuilder.append("<h1 style='color: #007bff;'>Match Brand </h1>");
            htmlBuilder.append("<p>Olá, <strong>"+ emailDto.getPara() + "</strong>!</p>");
            htmlBuilder.append("<p>" + emailDto.getMensagem() + "</p>"); // Injeta a mensagem do DTO
            htmlBuilder.append("<br/>");
            htmlBuilder.append("<button style='background-color: #28a745; color: white; padding: 10px; border: none; border-radius: 5px;'>Acessar Sistema</button>");
            htmlBuilder.append("</div>");
            htmlBuilder.append("<p style='font-size: 12px; color: gray;'>Este é um e-mail automático.</p>");
            htmlBuilder.append("</body>");
            htmlBuilder.append("</html>");

            helper.setText(htmlBuilder.toString(), true);

            javaMailSender.send(message);
            return "E-mail com HTML enviado com sucesso!";

        } catch (MessagingException e) {
            return "Erro ao enviar e-mail: " + e.getMessage();
        }
    }

    public void enviarEmailRecuperacaoSenha(String para, String token) {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            Optional<Users> optionalUsers = usersRepository.findByEmail(para);

            if (!optionalUsers.isPresent()) {
                throw new UserNotFoundException("Usuário não encontrado!");
            }

            helper.setFrom(remetente);
            helper.setTo(para);
            helper.setSubject("Primeiro acesso! - Match Brand");

            String urlLink = "http://34.30.147.208:3005/recuperar-senha/" + token ;

            StringBuilder html = new StringBuilder();
            html.append("<html><body>");
            html.append("<div style='font-family: Arial, sans-serif; padding: 20px; border: 1px solid #ddd; border-radius: 10px; max-width: 600px;'>");
            html.append("<h2 style='color: #333;'>Para o seu primeiro acesso  será necessário redefinir a sua senha!</h2>");
            html.append("<p>Redefina a senha da sua conta.</p>");
            html.append("<p>Clique no botão abaixo para criar uma nova senha:</p>");
            html.append("<br/>");

            html.append("<div style='text-align: center;'>");
            html.append("<a href='" + urlLink + "' target='_blank' style='"
                    + "background-color: #007bff; "   // Azul
                    + "color: white; "
                    + "padding: 15px 30px; "
                    + "text-decoration: none; "
                    + "border-radius: 5px; "
                    + "font-size: 16px; "
                    + "font-weight: bold; "
                    + "display: inline-block;"
                    + "'>REDEFINIR MINHA SENHA</a>");
            html.append("</div>");

            html.append("<br/>");
            html.append("<p style='color: #555;'>Ou copie e cole o link abaixo no seu navegador:</p>");
            html.append("<p><a href='" + urlLink + "'>" + urlLink + "</a></p>");

            html.append("<hr style='border: none; border-top: 1px solid #eee;' />");
            html.append("<p style='font-size: 12px; color: #999;'>Se você não solicitou esta alteração, nenhuma ação é necessária.</p>");
            html.append("</div>");
            html.append("</body></html>");

            helper.setText(html.toString(), true); // true ativa o HTML

            javaMailSender.send(message);

        } catch (MessagingException e) {
            // Logar o erro é uma boa prática aqui
            e.printStackTrace();
        }
    }

    public void forgotPassword(String email) {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(remetente);
            helper.setTo(email);
            helper.setSubject("Redefinição de Senha - Match Brand");

            String token = jwtUtil.generateToken(email);

            String urlLink = "http://34.30.147.208:3005/recuperar-senha/" + token;

            StringBuilder html = new StringBuilder();
            html.append("<html><body>");
            html.append("<div style='font-family: Arial, sans-serif; padding: 20px; border: 1px solid #ddd; border-radius: 10px; max-width: 600px;'>");
            html.append("<h2 style='color: #333;'>Esqueceu sua senha?</h2>");
            html.append("<p>Recebemos uma solicitação para redefinir a senha da sua conta.</p>");
            html.append("<p>Clique no botão abaixo para criar uma nova senha:</p>");
            html.append("<br/>");

            html.append("<div style='text-align: center;'>");
            html.append("<a href='" + urlLink + "' target='_blank' style='"
                    + "background-color: #007bff; "   // Azul
                    + "color: white; "
                    + "padding: 15px 30px; "
                    + "text-decoration: none; "
                    + "border-radius: 5px; "
                    + "font-size: 16px; "
                    + "font-weight: bold; "
                    + "display: inline-block;"
                    + "'>REDEFINIR MINHA SENHA</a>");
            html.append("</div>");

            html.append("<br/>");
            html.append("<p style='color: #555;'>Ou copie e cole o link abaixo no seu navegador:</p>");
            html.append("<p><a href='" + urlLink + "'>" + urlLink + "</a></p>");

            html.append("<hr style='border: none; border-top: 1px solid #eee;' />");
            html.append("<p style='font-size: 12px; color: #999;'>Se você não solicitou esta alteração, nenhuma ação é necessária.</p>");
            html.append("</div>");
            html.append("</body></html>");

            helper.setText(html.toString(), true); // true ativa o HTML

            javaMailSender.send(message);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

}