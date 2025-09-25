package top.yclu.boot.exception.exception;
import lombok.Data;
import lombok.EqualsAndHashCode;
import top.yclu.boot.exception.enums.ErrorCode;

@EqualsAndHashCode(callSuper = false)
@Data
public class BusinessException extends RuntimeException {
    private int code;
    private String msg;

    public BusinessException(String msg) {
        super(msg);
        this.code = ErrorCode.SERVER_ERROR.getCode();
        this.msg = msg;
    }
    public BusinessException(ErrorCode errorCode) {
        this.code = errorCode.getCode();
        this.msg = errorCode.getMsg();
    }
    public BusinessException(String msg,Throwable e)  {
        super(msg);
        this.code = ErrorCode.SERVER_ERROR.getCode();
    }
}
