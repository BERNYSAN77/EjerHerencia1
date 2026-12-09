package interfaces.autenticacion.modelo;

public class PasswordAut implements Autenticador{
    @Override
    public boolean autenticar(String usuario, String secreto) {
        if(usuario != null && !usuario.trim().isEmpty()){
            if(secreto != null && !secreto.trim().isEmpty()){
                if(secreto.length() >= 8){
                    return true;
                }
            }
        }
        return false;
    }
}
