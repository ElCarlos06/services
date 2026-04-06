package org.example.services.kernel;

import org.springframework.http.HttpStatus;

public class ApiResponse {
    private String messege;
    private Object data;
    private boolean error;
    private HttpStatus status;

    //Mensajes De exito sin data o cuerpo we
    public ApiResponse(String messege, HttpStatus status) {
        this.messege = messege;
        this.status = status;
    }

    //Mensaje de exito co cuerpo we son diferentes
    public ApiResponse(String messege, Object data, HttpStatus status) {
        this.messege = messege;
        this.data = data;
        this.status = status;
    }

    //Mensaje de error sin cuerpo(payload).
    public ApiResponse(String messege, boolean error, HttpStatus status) {
        this.messege = messege;
        this.error = error;
        this.status = status;
    }

    //Para mensaje de error con payload
    public ApiResponse(String messege, Object data, boolean error, HttpStatus status) {
        this.messege = messege;
        this.data = data;
        this.error = error;
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessege() {
        return messege;
    }

    public Object getData() {
        return data;
    }

    public boolean isError() {
        return error;
    }
}
