import java.time.LocalDateTime;

public class Evento {
    private Long id;
    private LocalDateTime fechaCreacion;
    private String comentario;

    public Evento() {
    }

    public Evento(Long id, LocalDateTime fechaCreacion, String comentario) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.comentario = comentario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}
