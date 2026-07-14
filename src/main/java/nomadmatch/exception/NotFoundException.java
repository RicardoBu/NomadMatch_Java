package nomadmatch.exception;

public class NotFoundException extends NomadMatchException{
    public NotFoundException (String recurso, Long id) {
        super(recurso + " com id " + id +  " não encontrado");
    }
}
