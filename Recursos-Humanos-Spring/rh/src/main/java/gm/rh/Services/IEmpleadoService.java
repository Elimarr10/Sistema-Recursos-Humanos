package gm.rh.Services;

import gm.rh.Model.Empleado;

import java.util.List;

public interface IEmpleadoService {


    //Listar
    public List<Empleado> listarEmpleados();

    //buscar po id
    public Empleado buscarEmpleadoPorId(Integer idEmpleado);

    //Guardar
    public Empleado guardarEmpleado(Empleado empleado);

    //Eliminar
    public void eliminarEmpleado(Empleado empleado);

}
