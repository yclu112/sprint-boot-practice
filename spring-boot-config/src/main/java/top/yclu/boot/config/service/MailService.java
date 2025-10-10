package top.yclu.boot.config.service;

import org.springframework.web.multipart.MultipartFile;
import top.yclu.boot.config.enums.ResultStatus;
import top.yclu.boot.config.model.Mail;

public interface MailService {
    ResultStatus sendSimpleMail(Mail mail);
    ResultStatus sendHTMLMail(Mail mail);
    ResultStatus sendAttachmentsMail(Mail mail, MultipartFile[]files);
import jakarta.validation.Valid;
import top.yclu.boot.config.enums.ResultStatus;
import top.yclu.boot.config.model.Mail;


public interface MailService {
    ResultStatus sendSimpleMail(Mail mail);

    ResultStatus sendHTMLMail(Mail mail);
}
