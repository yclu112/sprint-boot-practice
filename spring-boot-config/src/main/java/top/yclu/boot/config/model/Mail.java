package top.yclu.boot.config.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Mail {
    @NotBlank
    @Email
    private String to;
    @NotBlank
    private String subject;
    @NotBlank
    private String content;
import lombok.Data;
import org.jetbrains.annotations.NotNull;

@Data
public class Mail {
    @Email
    private String from;
    @Email
    private String to;

    private String subject;

    private String content;


}
