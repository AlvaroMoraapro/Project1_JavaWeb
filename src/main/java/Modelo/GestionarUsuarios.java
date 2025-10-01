package Modelo;

import java.util.LinkedList;

public class GestionarUsuarios {
   
    // Definir contenedora
    LinkedList<Usuario> listaUsuarios = new LinkedList<>();

    // Crear usuario
    public void agregarUsuario(Usuario usuario) {
        // Agregar a la lista
        listaUsuarios.add(usuario);
    }

    // Consultar todos los usuarios
    public LinkedList<Usuario> ListarUsuarios() {
        return listaUsuarios;
    }

    // Consultar por código (cedula)
    public Usuario buscarPorCodigo(String codigo) {
        // Recorrer la lista de usuarios
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getCedula().equals(codigo)) {
                return usuario;
            }
        }
        return null; // Si no se encuentra, retornar null
    }

    // Editar usuario
    public void editarUsuario(Usuario usuarioEditado) {
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getCedula().equals(usuarioEditado.getCedula())) {
                usuario.setNombre(usuarioEditado.getNombre());
                usuario.setEdad(usuarioEditado.getEdad());
                usuario.setCorreo(usuarioEditado.getCorreo());
                usuario.setDireccion(usuarioEditado.getDireccion());
                usuario.setTipoUsuario(usuarioEditado.getTipoUsuario());
            }
        }
    }

    // Eliminar usuario
    public void eliminarUsuario(String cedula) {
        // Recorrer la lista y eliminar el usuario por cedula
        listaUsuarios.removeIf(usuario -> usuario.getCedula().equals(cedula));
    }
}
    
    


